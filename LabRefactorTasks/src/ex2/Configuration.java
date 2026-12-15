package ex2;

import java.util.Properties;

public class Configuration {
    public int interval;
    public int duration;
    public int departure;

    public void load(Properties props) throws ConfigurationException {
        interval = readPositive(props, "interval", "monitor interval");
        duration = readPositive(props, "duration", "duration");
        requireMultiple(duration, interval, "duration");
        departure = readPositive(props, "departure", "departure offset");
        requireMultiple(departure, interval, "departure");
    }

    private int readPositive(Properties props, String key, String missingMessage)
            throws ConfigurationException {
        String raw = props.getProperty(key);
        if (raw == null) {
            throw new ConfigurationException(missingMessage);
        }
        int result = Integer.parseInt(raw);
        if (result <= 0) {
            throw new ConfigurationException(key.equals("interval") ? "monitor interval > 0" : key + " > 0");
        }
        return result;
    }

    private void requireMultiple(int value, int interval, String name)
            throws ConfigurationException {
        if (value % interval != 0) {
            throw new ConfigurationException(name + " % interval");
        }
    }
}
