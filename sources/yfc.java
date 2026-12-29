// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public class yfc extends aec {
    public boolean broadcast_messages_allowed;
    public long stars;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "messageActionPaidMessagesPrice";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.broadcast_messages_allowed = TLObject.hasFlag(readInt32, 1);
        this.stars = inputSerializedData.readInt64(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-2068281992);
        int flag = TLObject.setFlag(this.flags, 1, this.broadcast_messages_allowed);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeInt64(this.stars);
    }
}
