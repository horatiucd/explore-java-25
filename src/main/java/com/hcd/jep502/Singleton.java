package com.hcd.jep502;

public class Singleton {

    record User(int id, String name) {}

    static class UserService {

        public UserService() {
            IO.println("UserService created");
        }

        public void register(User user) {
            IO.println("Registered " + user);
        }
    }

    static UserService getInstance() {
        return USER_SERVICE_INSTANCE.orElseSet(UserService::new);
    }

    private static final StableValue<UserService> USER_SERVICE_INSTANCE = StableValue.of();
    
    void main() {
        getInstance().register(new User(1, "HCD"));
        getInstance().register(new User(2, "Andrei"));
    }
}
