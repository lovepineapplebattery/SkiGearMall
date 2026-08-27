package com.skigear.mall.config;

public final class UserContext {
    private static final ThreadLocal<LoginUser> CURRENT = new ThreadLocal<>();

    private UserContext() {
    }

    public static void set(LoginUser user) {
        CURRENT.set(user);
    }

    public static LoginUser get() {
        return CURRENT.get();
    }

    public static Long getUserId() {
        LoginUser user = get();
        return user == null ? null : user.id();
    }

    public static void clear() {
        CURRENT.remove();
    }
}
