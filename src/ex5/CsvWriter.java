package ex5;


import java.io.PrintStream;

// replace with interface (dependency inversion)
// separating the output stream from the logic to allow for better testing (if we would want to write to file, for ex.)

public class CsvWriter {
	private final PrintStream out;

	public CsvWriter(PrintStream out) {
		this.out = out;
	}

	public CsvWriter()
	{
		this(System.out);
	}

	public void write(String[][] lines) {
		for (int i = 0; i < lines.length; i++)
			writeLine(lines[i]);
	}

	private void writeLine(String[] fields) {
		if (fields.length == 0)
			out.println();
		else {
			writeField(fields[0]);

			for (int i = 1; i < fields.length; i++) {
				out.print(",");
				writeField(fields[i]);
			}
			out.println();
		}
	}

	private void writeField(String field) {
		if (field.indexOf(',') != -1 || field.indexOf('\"') != -1)
			writeQuoted(field);
		else
			out.print(field);
	}

	private void writeQuoted(String field) {
		out.print('\"');
		for (int i = 0; i < field.length(); i++) {
			char c = field.charAt(i);
			if (c == '\"')
				out.print("\"\"");
			else
				out.print(c);
		}
		out.print('\"');
	}
}