// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ytb extends TLObject {
    private int flags;
    public boolean offline_only;
    public iub recipients;
    public ztb schedule;
    public int shortcut_id;

    public static ytb a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (ytb) TLObject.TLdeserialize("businessAwayMessage", -283809188 != i ? null : new ytb(), inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "businessAwayMessage";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.offline_only = TLObject.hasFlag(readInt32, 1);
        this.shortcut_id = inputSerializedData.readInt32(z);
        this.schedule = ztb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        int readInt322 = inputSerializedData.readInt32(z);
        this.recipients = (iub) TLObject.TLdeserialize("businessRecipients", 554733559 != readInt322 ? null : new iub(), inputSerializedData, readInt322, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-283809188);
        int flag = TLObject.setFlag(this.flags, 1, this.offline_only);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeInt32(this.shortcut_id);
        this.schedule.serializeToStream(outputSerializedData);
        this.recipients.serializeToStream(outputSerializedData);
    }
}
