// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class yhc extends whc {
    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "contacts.contacts";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.contacts = Vector.deserialize(inputSerializedData, new xhc((byte) 0), z);
        this.saved_count = inputSerializedData.readInt32(z);
        this.users = Vector.deserialize(inputSerializedData, new qid((byte) 5), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-353862078);
        Vector.serialize(outputSerializedData, this.contacts);
        outputSerializedData.writeInt32(this.saved_count);
        Vector.serialize(outputSerializedData, this.users);
    }
}
