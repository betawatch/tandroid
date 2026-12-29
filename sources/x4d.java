// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class x4d extends TLObject {
    public static final /* synthetic */ int a = 0;
    public String address;
    private int flags;
    public byte[] public_key;
    public long user_id;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "walletUserAddress";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        if (TLObject.hasFlag(readInt32, 1)) {
            this.user_id = inputSerializedData.readInt64(z);
        }
        this.address = inputSerializedData.readString(z);
        this.public_key = inputSerializedData.readByteArray(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-25628980);
        int flag = TLObject.setFlag(this.flags, 1, this.user_id != 0);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeInt64(this.user_id);
        }
        outputSerializedData.writeString(this.address);
        outputSerializedData.writeByteArray(this.public_key);
    }
}
