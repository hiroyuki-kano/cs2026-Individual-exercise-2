package com.example.exercise.persistence.mapper;

import com.example.exercise.persistence.entity.Todo;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface TodoMapper {

    @Select("SELECT id,description,deadline,done,created_at,updated_at FROM todos")
    List<Todo> findAll();

    @Insert("INSERT INTO todos (description,deadline,done,created_at,updated_at) VALUES (#{description},#{deadline},#{done},#{createdAt},#{updatedAt})")
    @Options(useGeneratedKeys = true, keyColumn = "id", keyProperty = "id")
    void insert(Todo todo);

    @Update("""
    <script>
    UPDATE todos SET done=#{done},updated_at=#{updatedAt}
    <if test="description != null">
        ,description=#{description}
    </if>
    <if test="deadline != null">
        ,deadline=#{deadline}
    </if>    
    WHERE id = #{id}
    </script>
    """)
    int update(Todo todo);

    @Delete("DELETE FROM todos WHERE id = #{id}")
    int delete(Integer id);
}
