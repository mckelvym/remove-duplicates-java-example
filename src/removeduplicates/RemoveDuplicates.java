/**
 *
 */
package removeduplicates;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

/**
 * Removes duplicate file names between two folders.
 *
 * @author mckelvym
 *
 */
public class RemoveDuplicates
{

	/**
	 * Two arguments are required:
	 *
	 *
	 * 1) a folder potentially containing files of the same name as 2) that
	 * should be removed.
	 *
	 * 2) a folder containing the reference file names that should be preserved
	 *
	 * @param args
	 */
	public static void main(final String[] args)
	{
		final String error = "Provide two folders as arguments. The first is the folder to modify and the second is the reference folder.";
		if (args.length != 2 && args.length != 3)
		{
			System.err.println(error);
			System.exit(1);
		}

		final boolean noopMode = args.length == 2;
		final File modFolder = new File(args[0]);
		final File refFolder = new File(args[1]);

		System.out.println(new File(".").getAbsolutePath());

		System.out.println("Mod: " + modFolder.getAbsolutePath());
		System.out.println("Ref: " + refFolder.getAbsolutePath());

		if (!(refFolder.isDirectory() && modFolder.isDirectory()))
		{
			System.err.println(error);
			System.exit(1);
		}

		if (noopMode)
		{
			System.out.println("NOOP MODE");
		}

		final List<String> removeThese = new ArrayList<>();
		for (final File file : refFolder.listFiles())
		{
			if (!file.isDirectory())
			{
				removeThese.add(file.getName());
			}
		}

		for (final File file : modFolder.listFiles())
		{
			if (removeThese.contains(file.getName()))
			{
				if (noopMode)
				{
					System.out.println(String.format("rm %s",
							file.getAbsolutePath()));
				}
				else if (file.delete())
				{
					System.out.println(String.format("rm %s",
							file.getAbsolutePath()));
				}
				else
				{
					System.err.println(String.format("[ERROR] rm %s",
							file.getAbsolutePath()));
				}
			}
		}
	}
}
