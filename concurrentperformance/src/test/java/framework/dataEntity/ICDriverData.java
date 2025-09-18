package framework.dataEntity;

public class ICDriverData {
    public int sequence;
    public String moduleName, objectName, objectId, actionName, timePeriod, fileName, dataSetId, frequency, version, timeSlot, executeOn;
    public boolean skipOnFailure, isExecute;

    public ICDriverData(int sequence,
                        String moduleName,
                        String objectName,
                        String objectId,
                        String actionName,
                        String fileName,
                        String timePeriod,
                        String frequency,
                        String version,
                        boolean skipForFailure,
                        boolean isExecute,
                        String timeSlot,
                        String executeOn) {
        this.sequence = sequence;
        this.moduleName = moduleName;
        this.objectName = objectName;
        this.objectId = objectId;
        this.actionName = actionName;
        this.timePeriod = timePeriod;
        this.fileName = fileName;
        this.frequency = frequency;
        this.version = version;
        this.skipOnFailure = skipForFailure;
        this.isExecute = isExecute;
        this.executeOn = executeOn;
        this.timeSlot = timeSlot;
    }

    public void setDataSetId(String id) {
        this.dataSetId = id;
    }

}
