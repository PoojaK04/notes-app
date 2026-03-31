const API = "http://localhost:8080/notes"; 

function focusInput() {
    document.getElementById("content").focus();
}

// function loadNotes() {
//     fetch(API)
//     .then(res => res.json())
//     .then(data => {

//         const list = document.getElementById("notesList");
//         list.innerHTML = "";

//         data.forEach(note => {

//             const div = document.createElement("div");
//             div.className = "note-card";

//             const content = document.createElement("p");
//             content.textContent = note.content;

//             const favBtn = document.createElement("button");
//             favBtn.textContent = note.favorite ? "⭐" : "☆";

//             const editBtn = document.createElement("button");
//             editBtn.textContent = "✏️";

//             const deleteBtn = document.createElement("button");
//             deleteBtn.textContent = "🗑️";

//             // ✅ attach events properly (NO onclick string)
//             favBtn.addEventListener("click", () => toggleFavorite(note.id));
//             editBtn.addEventListener("click", () => editNote(note.id));
//             deleteBtn.addEventListener("click", () => deleteNote(note.id));

//             div.appendChild(content);
//             div.appendChild(favBtn);
//             div.appendChild(editBtn);
//             div.appendChild(deleteBtn);

//             list.appendChild(div);
//         });
//     })
//     .catch(err => console.error("ERROR:", err));
// }

function loadNotes() {
    fetch(API)
    .then(res => res.json())
    .then(data => {

        // ✅ VERY IMPORTANT FIX
        if (!Array.isArray(data)) {
            console.error("Backend error:", data);
            return;
        }

        const list = document.getElementById("notesList");
        list.innerHTML = "";

        data.forEach(note => {
            const div = document.createElement("div");
            div.className = "note-card";

            div.innerHTML = `
                <p>${note.content}</p>
                <button onclick="toggleFavorite('${note.id}')">
                    ${note.favorite === true ? "⭐" : "☆"}
                </button>
                <button onclick="editNote('${note.id}')">✏️</button>
                <button onclick="deleteNote('${note.id}')">🗑️</button>
            `;

            list.appendChild(div);
        });
    })
    .catch(err => console.error("FETCH ERROR:", err));
}
// Add note
function addNote() {
    const content = document.getElementById("content").value;

    if (!content.trim()) {
        alert("Write something!");
        return;
    }

    fetch(API, {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify({
            title: "Note",
            content: content,
            favorite: false
        })
    })
    .then(() => {
        document.getElementById("content").value = "";
        loadNotes();
    })
    .catch(err => console.error("Error adding note:", err));
}

// Delete note
function deleteNote(id) {
    fetch(`${API}/${id}`, {
        method: "DELETE"
    })
    .then(() => loadNotes());
}

// ⭐ Toggle favorite
function toggleFavorite(id) {

    fetch(`${API}/${id}`)
    .then(res => res.json())
    .then(note => {

        return fetch(`${API}/${id}`, {
            method: "PUT",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify({
                id: id,
                title: note.title,
                content: note.content,
                favorite: !note.favorite,
                color: note.color
            })
        });

    })
    .then(() => loadNotes());
}


function editNote(id) {

    const newContent = prompt("Edit your note:");

    if (!newContent || !newContent.trim()) return;

    fetch(`${API}/${id}`)
    .then(res => res.json())
    .then(note => {

        return fetch(`${API}/${id}`, {
            method: "PUT",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify({
                id: id,
                title: note.title,
                content: newContent,
                favorite: note.favorite,
                color: note.color
            })
        });

    })
    .then(() => loadNotes());
}
loadNotes();