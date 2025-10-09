package ru.yandex.practicum.catsgram.dao.impl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.rowset.SqlRowSet;
import org.springframework.stereotype.Component;
import ru.yandex.practicum.catsgram.dao.UserDao;
import ru.yandex.practicum.catsgram.model.Post;
import ru.yandex.practicum.catsgram.model.User;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.Optional;

@Component
public class UserDaoImpl implements UserDao {
    private final static Logger log = LoggerFactory.getLogger(UserDaoImpl.class);
    private final JdbcTemplate jdbcTemplate;

    public UserDaoImpl(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public Optional<User> findUserById(String id) {
        String sql = "SELECT id, username, nickname FROM cat_user WHERE id = ?";
        return jdbcTemplate.query(sql, (rs,rowNum)  -> makeUser(rs), id).stream().findFirst();

    }

    private User makeUser(ResultSet rs) throws SQLException {

        String id = rs.getString("id");
        String username = rs.getString("username");
        String nickname = rs.getString("nickname");


        return new User(id, username, nickname);
    }
}
