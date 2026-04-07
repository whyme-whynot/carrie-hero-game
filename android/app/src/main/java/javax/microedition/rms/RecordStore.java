package javax.microedition.rms;

/**
 * J2ME RecordStore stub for Android porting.
 *
 * Phase 2: Will be replaced by an Android implementation backed by
 *          Context.getFilesDir() using DataInputStream/DataOutputStream,
 *          preserving the existing serialization format in rpg.b.
 */
public class RecordStore {

    public static RecordStore openRecordStore(String recordStoreName, boolean createIfNecessary)
            throws RecordStoreException {
        // Phase 2: open or create a file in Context.getFilesDir()
        return new RecordStore();
    }

    public static void deleteRecordStore(String recordStoreName)
            throws RecordStoreException {
        // Phase 2: delete the backing file
    }

    public void closeRecordStore() throws RecordStoreException {
        // Phase 2: flush and close
    }

    public int addRecord(byte[] data, int offset, int numBytes)
            throws RecordStoreException {
        // Phase 2: append record and return its ID
        return 1;
    }

    public void setRecord(int recordId, byte[] newData, int offset, int numBytes)
            throws RecordStoreException {
        // Phase 2: overwrite record at recordId
    }

    public byte[] getRecord(int recordId)
            throws RecordStoreException {
        // Phase 2: read record bytes by ID
        return new byte[0];
    }

    public int getNumRecords() throws RecordStoreException {
        return 0;
    }

    public int getNextRecordID() throws RecordStoreException {
        return 1;
    }
}
