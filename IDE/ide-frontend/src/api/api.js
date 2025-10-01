import axios from "axios";

const API = axios.create({
  baseURL: "http://localhost:8080/api",
});

export const runCode = (language, code) =>
  API.post("/run", { language, code });

export const saveFile = (filename, code) =>
  API.post("/files/save", { filename, code });

export const openFile = (filename) =>
  API.get(`/files/open?filename=${filename}`);

export const listFiles = () => API.get("/files/list");
