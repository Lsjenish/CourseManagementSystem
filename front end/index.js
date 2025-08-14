function showCourses(){
    fetch("http://localhost:8080/courses")
    .then((res) => res.json())
    .then((data) => {
        const dataTable = document.getElementById("courseTable")
        data.forEach(course => {
            var row = `<tr>
            <td>${course.courseId}</td>
            <td>${course.courseName}</td>
            <td>${course.trainer}</td>
            <td>${course.durationInWeaks}</td>
            </tr>`
            dataTable.innerHTML += row;
        })
    })
}

function showEnrolled(){
    fetch("http://localhost:8080/courses/enrolled")
    .then((res) => res.json())
    .then((student) => {
        const dataTable = document.getElementById("courseTable")
        student.forEach(student => {
            var row = `<tr>
                <td>${student.id}</td>
                <td>${student.name}</td>
                <td>${student.emailId}</td>
                <td>${student.courseName}</td>
            </tr>`

            dataTable.innerHTML += row;
        })

    })
}