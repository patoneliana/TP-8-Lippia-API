package api.config;

import services.UserService;
import services.WorkSpaceServices;
import sun.tools.jconsole.Worker;

public enum EntityConfiguration {

    USER {
        @Override
        public Class<?> getEntityService() {
            return UserService.class;
        }
    },

    WORKSPACE {
        @Override
        public Class<?> getEntityService() {
            return WorkSpaceServices.class;
        }
    };
    AJFRADRJYJ
    public abstract Class<?> getEntityService();
}



