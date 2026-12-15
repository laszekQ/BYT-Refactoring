package ex2;

import java.util.*;

public class Configuration {
	public int interval;

	public int duration;

	public int departure;

	/*
	Extract Method
	the logic for extracting every property value is repeated multiple times, which makes the method look bigger and
	harder to read through, when it's possible to move the extraction logic to a separate method.

	also, the exceptions string should be a combined string, because right now we are supposed to duplicate the same
	message for every new parameter.

	it is also possible to extract the extractParameter calls into a separate method if load method will do
	anything else in the future
	 */
	public void load(Properties props) throws ConfigurationException {
		interval = extractParameter(props, "interval");
		duration = extractParameter(props, "duration");
		departure = extractParameter(props, "departure");
	}

	private int extractParameter(Properties prop, String propertyName) throws ConfigurationException
	{
		String valueString = prop.getProperty(propertyName);

		if (valueString == null) {
			throw new ConfigurationException(propertyName + " offset");
		}
		int value = Integer.parseInt(valueString);
		if (value <= 0) {
			throw new ConfigurationException(propertyName + " > 0");
		}

		if (interval != 0 && (value % interval) != 0) {
			throw new ConfigurationException(propertyName + " % interval");
		}
		return value;
	}
}
