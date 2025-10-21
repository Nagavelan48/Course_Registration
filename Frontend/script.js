function showcourses(){

    fetch("http://localhost:8080/courses")
    .then((response)=>response.json())
    .then((data)=>{
        const datatable = document.getElementById("coursetable");
        data.forEach(course => {
            let row = `<tr>
            <td>${course.courseId}</td>
            <td>${course.courseName}</td>
            <td>${course.duration_in_weeks}</td>
            <td>${course.trainer}</td>`;

            datatable.innerHTML += row;
            
        });
    }
    )
}

function showenrollstudents(){
    fetch("http://localhost:8080/courseregistry")
    .then((response)=>response.json())
    .then((data)=>{

        let enrolltable = document.getElementById("enroll");

        data.forEach((registry)=>{
            let row = `<tr>
            <td>${registry.id}</td>
            <td>${registry.name}</td>
            <td>${registry.coursename}</td>
            <td>${registry.email}</td>`

            enrolltable.innerHTML += row
        })
    })
}