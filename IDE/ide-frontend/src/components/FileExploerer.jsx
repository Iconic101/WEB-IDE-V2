import { useEffect, useState } from "react";
import { listFiles, openFile } from "../api/api";

export default function FileExplorer({ setFilename, setCode }) {
  const [files, setFiles] = useState([]);

  useEffect(() => {
    listFiles().then((res) => setFiles(res.data));
  }, []);

  const handleOpen = async (filename) => {
    const res = await openFile(filename);
    setFilename(filename);
    setCode(res.data.code);
  };

  return (
    <div className="p-2 border rounded-xl shadow-md">
      <h2 className="font-bold mb-2">Files</h2>
      <ul>
        {files.map((file) => (
          <li
            key={file}
            className="cursor-pointer hover:underline"
            onClick={() => handleOpen(file)}
          >
            {file}
          </li>
        ))}
      </ul>
    </div>
  );
}
