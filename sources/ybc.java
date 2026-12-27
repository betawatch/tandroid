// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ybc extends x9c {
    public int chat_id;
    public int date;
    public int max_date;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "updateEncryptedMessagesRead";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.chat_id = inputSerializedData.readInt32(z);
        this.max_date = inputSerializedData.readInt32(z);
        this.date = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(956179895);
        outputSerializedData.writeInt32(this.chat_id);
        outputSerializedData.writeInt32(this.max_date);
        outputSerializedData.writeInt32(this.date);
    }
}
