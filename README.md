# Remove Duplicates Java Example

## About

Java command-line tool that deletes files from a folder when a reference folder has files with the same names.

## Context

This repository has one Eclipse project. The tool is one Java class, [`RemoveDuplicates`](src/removeduplicates/RemoveDuplicates.java).

## The tool

The tool uses two folders:

- The folder to clean: the tool deletes files from this folder.
- The reference folder: the tool does not change this folder.

The tool finds the names of the files in the reference folder. Then it deletes each file in the folder to clean that has one of these names. For each file, the tool writes a line `rm <path>`.

With two arguments, the tool does a dry run: it writes the `rm` lines and the text `NOOP MODE`, but it does not delete files. With a third argument, the tool deletes the files. The value of the third argument has no effect.

### Build and run the tool

Before you start:

- Install JDK 8 or later, for example [Amazon Corretto](https://aws.amazon.com/corretto/) or [Eclipse Temurin](https://adoptium.net/temurin/releases/).
- Clone this repository.

1. Go to the root folder of your clone.

2. Compile the tool:

   ```sh
   javac -d out src/removeduplicates/RemoveDuplicates.java
   ```

3. Do a dry run. Change `~/folder-to-clean` and `~/reference-folder` to the paths of your folders:

   ```sh
   java -cp out removeduplicates.RemoveDuplicates ~/folder-to-clean ~/reference-folder
   ```

   Make sure that the `rm` lines show only the files that you want to delete.

4. Delete the files. The third argument, `delete`, starts the deletion:

   ```sh
   java -cp out removeduplicates.RemoveDuplicates ~/folder-to-clean ~/reference-folder delete
   ```

These steps were tested with JDK 17.

Known limitations:

- The tool deletes the files permanently. It does not move them to the Trash.
- The tool compares only the names of the files, not their contents.
- The tool examines only the files at the top level of each folder, not the files in subfolders.
- The usage message does not tell about the third argument.
- The tool also writes the path of the current folder.
