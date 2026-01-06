package web.dao;

import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;
import web.model.User;


import javax.persistence.*;
import java.util.List;

@Component
@Repository
public class UserDaoImpl implements UserDao{
    @PersistenceContext
    private EntityManager entityManager;
//    public UserDaoImpl() {
//        emf = Persistence.createEntityManagerFactory("web");
//    }
//    private static int USER_ID;
//    private final List<User> users = new ArrayList<>();
//    {
//        users.add(new User(++USER_ID, "A"));
//        users.add(new User(++USER_ID, "B"));
//        users.add(new User(++USER_ID, "C"));
//        users.add(new User(++USER_ID, "D"));
//    }
    @Override
    public List<User> getUsers() {
//        EntityManager em = emf.createEntityManager();
//        TypedQuery<User> query = em.createQuery("SELECT u FROM User u", User.class);
//        List<User> users = query.getResultList();
        return entityManager
                .createQuery("select u from User u", User.class)
                .getResultList();
    }
    @Override
    public User getUser (int id) {
//        EntityManager em = emf.createEntityManager();
        User user = entityManager.find(User.class, id);
        return user;
//        em.detach(user);
//        return users.stream().filter(user -> user.getId() == id).findAny().orElse(null);
    }
    @Override
    public void saveUser (User user) {
//        EntityManager em = emf.createEntityManager();
        entityManager.persist(user);
//        user.setId(++USER_ID);
//        users.add(user);
    }
    @Override
    public void updateUser (User user) {
//        EntityManager em = emf.createEntityManager();
        entityManager.merge(user);
    }
//    public void updateUser (int id, User updatedUser) { // Трегулов использовал в сессион специальный метод и для сейв, и для апдейт
//        User userToBeUpdated = getUser(id);
//        userToBeUpdated.setName(updatedUser.getName());
//    }
    @Override
    public void deleteUser (int id) { // Трегулов делал через sql запрос
//        EntityManager em = emf.createEntityManager();
        entityManager.remove(entityManager.find(User.class, id));
//        users.removeIf(user -> user.getId() == id);
    }
}
