package org.iesvdm.demospth2025.dao;

import lombok.extern.slf4j.Slf4j;
import org.iesvdm.demospth2025.modelo.Cliente;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

//Anotación lombok para logging (traza) de la aplicación
@Slf4j
//Un Repository es un componente y a su vez un estereotipo de Spring
//que forma parte de la 'capa de persistencia'.
@Repository
public class ClienteDAOImpl implements ClienteDAO{

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Override
    public void create(Cliente cliente) {

    }

    @Override
    public List<Cliente> getAll() {

        List<Cliente> listClientes = jdbcTemplate.query("""
                select *
                from cliente 
                """,
                //lambda RowMapper ----v
                (rs, rowNum) -> new Cliente(
                                            rs.getInt("id"),
                                            rs.getString("nombre"),
                                            rs.getString("apellido1"),
                                            rs.getString("apellido2"),
                                            rs.getString("ciudad"),
                                            rs.getInt("categoria")
                                                )
                    );

        log.info("Devueltos {} clientes", listClientes.size());

        log.debug("Devueltos {} clientes", listClientes);

        return listClientes;


    }

    @Override
    public Optional<Cliente> find(int id) {

        try {

            Cliente cliente = jdbcTemplate.queryForObject("""
                    
                            select * from cliente
                    where id = ?
                    """,
                    (rs, rowNum) -> Cliente.builder()
                                                        .id(rs.getInt("id"))
                                                        .nombre(rs.getString("nombre"))
                                                        .apellido1(rs.getString("apellido1"))
                                                        .apellido2(rs.getString("apellido1"))
                                                        .ciudad(rs.getString("ciudad"))
                                                        .categoria(rs.getInt("categoria"))
                                                        .build()
                    ,
                    id
                    );

            return Optional.of(cliente);

        } catch (EmptyResultDataAccessException e) {
            return Optional.empty();
        }

    }

    @Override
    public void update(Cliente cliente) {

    }

    @Override
    public void delete(int id) {

    }
}
