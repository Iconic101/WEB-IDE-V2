import { useState } from "react";
import CodeEditor from "./components/editor";
import OutputConsole from "./components/OutputConsole";
import FileExplorer from "./components/FileExplorer";
import { runCode, saveFile } from "./api/api";

export default function App() {
  const [language, setLanguage] = useState("python");
  const [code, setCode] = useState("print('Hello IDE')");
  const [output, setOutput] = useState("");
  const [error, setError] = useState("");
  const [filename, setFilename] = useState("untitled.py");

  const handleRun = async () => {
    try {
      const res = await runCode(language, code);
      setOutput(res.data.stdout);
      setError(res.data.stderr);
    } catch (err) {
      setError("Error running code");
    }
  };

  const handleSave = async () => {
    await saveFile(filename, code);
    alert("File saved!");
  };

  return (
    <div className="p-4 grid grid-cols-4 gap-4 h-screen">
      {/* Sidebar: File Explorer */}
      <div className="col-span-1">
        <FileExplorer setFilename={setFilename} setCode={setCode} />
      </div>

      {/* Main: Editor + Controls */}
      <div className="col-span-3 flex flex-col">
        <div className="flex items-center gap-2 mb-2">
          <select
            value={language}
            onChange={(e) => setLanguage(e.target.value)}
            className="border p-1 rounded"
          >
            <option value="python">Python</option>
            <option value="javascript">JavaScript</option>
            <option value="java">Java</option>
          </select>

          <input
            type="text"
            value={filename}
            onChange={(e) => setFilename(e.target.value)}
            className="border p-1 rounded"
          />

          <button onClick={handleRun} className="bg-green-500 px-3 py-1 rounded text-white">
            Run
          </button>
          <button onClick={handleSave} className="bg-blue-500 px-3 py-1 rounded text-white">
            Save
          </button>
        </div>

        <CodeEditor language={language} code={code} setCode={setCode} />

        <div className="mt-2">
          <OutputConsole output={output} error={error} />
        </div>
      </div>
    </div>
  );
}
