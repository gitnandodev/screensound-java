# Audio Models — Java Practice 🎧

✨ Overview  
Small personal Java practice project that models audio-related entities. Designed for learning object modeling, package organization and basic encapsulation.

🎯 Purpose  
This repository is for personal study and experimentation only. Not intended for production or external distribution.

📁 Project structure
- `src/` — source code (e.g. `src/br/com/nandodev/models/`)
- `test/` — tests (optional)
- `README.md` — this file

🧩 Key classes
- `Audio` — base model (common audio properties)
- `PodCasts` — extends `Audio`, stores `host` and `description` (simple getters/constructors)

▶️ How to run (IntelliJ)
1. Open the project in IntelliJ IDEA.
2. Locate the class with `main` (if present) and click ▶️ Run.
3. Run unit tests from the IDE test runner (if any).

🛠️ Build / Run (terminal example)
\```bash
# compile
javac -d out src/br/com/nandodev/**/*.java

# run (replace with your main class)
java -cp out br.com.nandodev.Main
\```

📐 Conventions & tips
- Package root: `br.com.nandodev`
- Keep classes small and single-responsibility.
- Use descriptive names for fields and methods; prefer immutability where practical.

⚠️ Notes
- Code may be minimal or incomplete by design — focused on practice and learning.
- No guarantees of stability or completeness.

📄 License
Optional for personal projects. Add a `LICENSE` if you want to apply a specific license (e.g. MIT).

✅ Final
Short, clear and aesthetic README focused on describing the project purpose and structure for personal practice.
