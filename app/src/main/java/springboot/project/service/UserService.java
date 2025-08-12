
package springboot.project.service;

import springboot.project.bean.UserConfig;

public class UserService {
    private final UserConfig userConfig;

    public UserService(UserConfig userConfig) {
        this.userConfig = userConfig;
    }

    public UserConfig getUserConfig() {
        return userConfig;
    }
}