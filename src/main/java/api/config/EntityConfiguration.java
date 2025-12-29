package api.config;

import services.AllProjectServices;
import services.ProjectServices;
//import services.UserService;
import services.WorkSpaceServices;
import sun.tools.jconsole.Worker;

public enum EntityConfiguration {

//    USER {
//        @Override
//        public Class<?> getEntityService() {
//            return UserService.class;
//        }
//    },

    PROJECT {
        @Override
        public Class<?> getEntityService() {
            return ProjectServices.class;
        }
    },
    ALLPROJECT {
        @Override
        public Class<?> getEntityService() {
            return  AllProjectServices.class;
        }
    },
    WORKSPACE {
        @Override
        public Class<?> getEntityService() {
            return WorkSpaceServices.class;
        }
    };
    public abstract Class<?> getEntityService();
}



