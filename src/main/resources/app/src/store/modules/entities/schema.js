import {schema} from "normalizr";

const programEntity = new schema.Entity("program");
const courseEntity = new schema.Entity("course")

export {
    programEntity,
    courseEntity
}