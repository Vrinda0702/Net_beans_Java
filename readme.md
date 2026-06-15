# NetBeans Java Projects — What to commit

What to commit
- Source code: each project's `src/` directory.
- Project build wrapper: top-level `build.xml` per project if you maintain it.
- Shared project settings: `nbproject/project.properties`.
- Hand-edited resources (icons, edited `manifest.mf`, README, etc).

Do NOT commit
- Build outputs: `*/build/`, `*/dist/`, `*/target/` (reproducible artifacts).
- Compiled binaries: `*.class`, `*.jar`, `*.war`, `*.ear`.
- NetBeans user-specific data: `nbproject/private/`.
- NetBeans-generated glue files: `nbproject/build-impl.xml`, `nbproject/genfiles.properties`.
- IDE/editor folders and files: `.idea/`, `.vscode/`, `*.iml`, `.classpath`, `.project`.
- OS/editor junk: `.DS_Store`, `Thumbs.db`, `*.log`.

Why
- Generated files and build artifacts are reproducible and bloat the repository.
- User- and machine-specific files cause noisy diffs and merge conflicts.
- Keeping only sources and shared settings makes collaboration and CI simpler.

