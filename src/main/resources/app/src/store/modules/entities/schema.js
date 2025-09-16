import {schema} from "normalizr";

const programEntity = new schema.Entity("program");
const courseEntity = new schema.Entity("course")
const studentEntity = new schema.Entity("student")
const professorEntity = new schema.Entity("professor")

export {
    programEntity,
    courseEntity,
    studentEntity,
    professorEntity
}