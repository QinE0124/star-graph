package cn.itcast.star.graph.core.utils;

import cn.itcast.star.graph.core.pojo.User;

public class UserUtils {

    private static final ThreadLocal<User> threadLocal = new ThreadLocal<>();

    public static void set(User user) {
        threadLocal.set(user);
    }

    public static User get() {
        return threadLocal.get();
    }

    public static void remove() {
        threadLocal.remove();
    }
}
