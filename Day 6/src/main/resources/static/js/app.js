const sectionTitles = {
  overview: "Overview",
  assignments: "Assignments",
  submissions: "My submissions"
};

function showSection(name) {
  document.querySelectorAll(".page-section").forEach((section) => {
    section.classList.toggle("active", section.id === `${name}-section`);
  });
  document.querySelectorAll(".nav-link").forEach((link) => {
    link.classList.toggle("active", link.dataset.section === name);
  });
  document.querySelector("#current-page").textContent = sectionTitles[name] || "Overview";
  window.scrollTo({ top: 0, behavior: "smooth" });
}

document.querySelectorAll("[data-section]").forEach((button) => {
  button.addEventListener("click", () => showSection(button.dataset.section));
});

document.querySelectorAll("[data-go-section]").forEach((button) => {
  button.addEventListener("click", () => showSection(button.dataset.goSection));
});

const dialog = document.querySelector("#submit-dialog");
const assignmentId = document.querySelector("#assignment-id");
const assignmentTitle = document.querySelector("#selected-assignment-title");
const fileInput = document.querySelector("#file-input");
const uploadTitle = document.querySelector("#upload-title");
const uploadHelp = document.querySelector("#upload-help");
const uploadZone = document.querySelector("#upload-zone");

document.querySelectorAll(".mini-submit").forEach((button) => {
  button.addEventListener("click", () => {
    assignmentId.value = button.dataset.assignmentId;
    assignmentTitle.textContent = button.dataset.assignmentTitle;
    fileInput.value = "";
    uploadTitle.innerHTML = 'Drop your file here or <span>browse</span>';
    uploadHelp.textContent = "PDF, DOC, DOCX, PPT, PPTX or ZIP · Max 10 MB";
    uploadZone.classList.remove("has-file", "invalid-file");
    dialog.showModal();
  });
});

document.querySelectorAll(".dialog-close, .dialog-cancel").forEach((button) => {
  button.addEventListener("click", () => dialog.close());
});

dialog.addEventListener("click", (event) => {
  if (event.target === dialog) dialog.close();
});

fileInput.addEventListener("change", () => {
  const file = fileInput.files[0];
  if (!file) return;

  const extension = file.name.split(".").pop().toLowerCase();
  const allowed = ["pdf", "doc", "docx", "ppt", "pptx", "zip"];
  const isValid = allowed.includes(extension) && file.size <= 10 * 1024 * 1024;
  uploadZone.classList.toggle("invalid-file", !isValid);
  uploadZone.classList.toggle("has-file", isValid);

  if (!isValid) {
    uploadTitle.textContent = "That file can't be uploaded";
    uploadHelp.textContent = file.size > 10 * 1024 * 1024
      ? "Please choose a file smaller than 10 MB."
      : "Choose a PDF, Word, PowerPoint, or ZIP file.";
    fileInput.value = "";
    return;
  }

  uploadTitle.textContent = file.name;
  uploadHelp.textContent = `${(file.size / (1024 * 1024)).toFixed(2)} MB · Ready to submit`;
});

document.querySelectorAll(".filter-button").forEach((button) => {
  button.addEventListener("click", () => {
    document.querySelectorAll(".filter-button").forEach((filter) => filter.classList.remove("active"));
    button.classList.add("active");
    let visibleCount = 0;
    document.querySelectorAll(".all-assignments .assignment-card").forEach((card) => {
      const visible = button.dataset.filter === "all" || card.dataset.assignmentState === button.dataset.filter;
      card.hidden = !visible;
      if (visible) visibleCount += 1;
    });
    document.querySelector(".no-filter-results").hidden = visibleCount > 0;
  });
});
