import { useState } from "react";
import Editor from "@monaco-editor/react";

export default function CodeEditor({ language, code, setCode }) {
  return (
    <div className="border rounded-xl shadow-md h-full">
      <Editor
        height="70vh"
        theme="vs-dark"
        defaultLanguage={language}
        value={code}
        onChange={(value) => setCode(value)}
      />
    </div>
  );
}
