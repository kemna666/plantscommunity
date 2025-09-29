package com.plantscommunity.plants_backend.repository;


import com.plantscommunity.plants_backend.entity.Article;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.util.Streamable;
import java.util.List;
import java.util.stream.Stream;

//文章访问接口
@Repository
public interface ArticleRepository extends JpaRepository<Article, Long> {
    //获取文章列表
    @Query("select a from Article a")
    List<Article> getArticleList();
    //根据用户名获取文章列表
    @Query("select a from Article a where a.author = ?1")
    List<Article> getArticleListByUsername(String username);
    //增加浏览量
    @Modifying
    @Query("update Article a set a.views = a.views + 1 where a.id = ?1")
    void addViews(Long id);
    //增加点
    @Modifying
    @Query("update Article a set a.likes = a.likes + 1 where a.id = ?1")
    void addLikes(Long id);
    //减少点
    @Modifying
    @Query("update Article a set a.likes = a.likes - 1 where a.id = ?1")
    void minusLikes(Long id);
    //增加收藏
    @Modifying
    @Query("update Article a set a.collections = a.collections + 1 where a.id = ?1")
    void addCollections(Long id);
    //减少收藏
    @Modifying
    @Query("update Article a set a.collections = a.collections - 1 where a.id = ?1")
    void minusCollections(Long id);
    //增加评论
    @Modifying
    @Query("update Article a set a.comments = a.comments + 1 where a.id = ?1")
    void addComments(Long id);
    //减少评论
    @Modifying
    @Query("update Article a set a.comments = a.comments - 1 where a.id = ?1")
    void minusComments(Long id);
    // 分页查询所有文章，按发布时间倒序
    @Query("select a from Article a")
    Page<Article> findAllByOrderByCreateTimeDesc(Pageable pageable);
    // 分页查询用户的文章，按发布时间倒序
    @Query("select a from Article a where a.authorId = ?1")
    Page<Article> findByAuthorIdOrderByCreateTimeDesc(Long authorId, Pageable pageable);
    List<Article> findByAuthorId(Long authorId);
    //删除
    @Modifying
    @Query("delete from Article a where a.id = ?1 AND a.id=?2")
    void deleteById(Long id, Long authorId);
    //数文章数
    @Query("select count(a) from Article a")
    long count();
    //保存文章
}