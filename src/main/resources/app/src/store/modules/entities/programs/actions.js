import {programEntity} from "../schema";

export default {
    fetchPrograms(context) {
        fetch('/api/program/')
            .then(response => response.json())
            .then(data => {
                context.commit("setPrograms", data);
            });
    },
}