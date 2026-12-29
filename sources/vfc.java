// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class vfc extends aec {
    public boolean expired;
    public boolean new_value;
    public boolean prev_value;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "messageActionNoForwardsRequest";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.expired = TLObject.hasFlag(readInt32, 1);
        this.prev_value = inputSerializedData.readBool(z);
        this.new_value = inputSerializedData.readBool(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1042781114);
        int flag = TLObject.setFlag(this.flags, 1, this.expired);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeBool(this.prev_value);
        outputSerializedData.writeBool(this.new_value);
    }
}
