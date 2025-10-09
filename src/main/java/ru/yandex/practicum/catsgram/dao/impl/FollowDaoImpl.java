package ru.yandex.practicum.catsgram.dao.impl;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;
import ru.yandex.practicum.catsgram.dao.FollowDao;
import ru.yandex.practicum.catsgram.dao.UserDao;
import ru.yandex.practicum.catsgram.exception.UserNotFoundException;
import ru.yandex.practicum.catsgram.model.Post;
import ru.yandex.practicum.catsgram.model.User;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

@Component
public class FollowDaoImpl implements FollowDao {
    private final JdbcTemplate jdbcTemplate;
    private final UserDao userDao;

    public FollowDaoImpl(JdbcTemplate jdbcTemplate, UserDao userDao) {
        this.userDao = userDao;
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public List<Post> getFollowFeed(String userId, int max) {
        String sql = """
                SELECT p.id, p.description, p.photo_url, p.creation_date, p.author_id,
                       u.id AS u_id, u.username AS u_username, u.nickname AS u_nickname
                FROM cat_follow f
                JOIN cat_post p ON p.author_id = f.follower_id
                JOIN cat_user u ON u.id = p.author_id
                WHERE f.author_id = ?
                ORDER BY p.creation_date DESC
                LIMIT ?
                """;
        return jdbcTemplate.query(sql, (rs, rowNum) -> makePost(rs), userId, max);

    }

    private Post makePost(ResultSet rs) throws SQLException {

        int id = rs.getInt("id");
        User author = new User(
                rs.getString("u_id"),
                rs.getString("u_username"),
                rs.getString("u_nickname")
        );

        String description = rs.getString("description");
        String photoUrl = rs.getString("photo_url");

        LocalDate creationDate = rs.getObject("creation_date", LocalDate.class);

        return new Post(id, author, description, photoUrl, creationDate);
    }
}
