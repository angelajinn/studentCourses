import {createRouter, createWebHashHistory} from 'vue-router'
import Students from '../Students.vue';
import Courses from '../Courses.vue';
import Programs from '../Programs.vue';
import Professors from '../Professors.vue';

const router = createRouter({
  history: createWebHashHistory(),
  routes: [
      { path: "/", redirect: "/students" },
      { path: "/students", component: Students },
      { path: "/courses", component: Courses },
      { path: "/programs", component: Programs },
      { path: "/professors", component: Professors }
  ]
});

export default router;