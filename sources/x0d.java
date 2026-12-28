// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class x0d extends TLObject {
    public String address;
    public long balance;
    private int flags;
    public byte[] public_key;
    public byte[] state_init;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "userWallet";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.address = inputSerializedData.readString(z);
        this.balance = inputSerializedData.readInt64(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.public_key = inputSerializedData.readByteArray(z);
            this.state_init = inputSerializedData.readByteArray(z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1162684215);
        int flag = TLObject.setFlag(this.flags, 1, this.public_key != null);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeString(this.address);
        outputSerializedData.writeInt64(this.balance);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeByteArray(this.public_key);
            outputSerializedData.writeByteArray(this.state_init);
        }
    }
}
