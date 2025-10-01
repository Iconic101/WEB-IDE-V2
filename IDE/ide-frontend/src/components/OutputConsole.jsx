export default function OutputConsole({ output, error }) {
  return (
    <div className="bg-black text-green-400 p-2 rounded-xl h-40 overflow-auto">
      {output && <pre>{output}</pre>}
      {error && <pre className="text-red-400">{error}</pre>}
    </div>
  );
}