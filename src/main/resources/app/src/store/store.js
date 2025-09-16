import {createLogger, createStore} from 'vuex';

import students from "./modules/entities/students";
import courses from "./modules/entities/courses";
import programs from "./modules/entities/programs";
import professors from "./modules/entities/professors";

const debug = process.env.NODE_ENV !== 'production';

export default createStore({
  strict: debug,
  plugins: debug ? [createLogger()] : [],
  modules: {
    students,
    courses,
    programs,
    professors,
  }
});