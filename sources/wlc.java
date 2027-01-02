// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class wlc extends TLObject {
    public String email;
    public int flags;
    public String name;
    public String phone;
    public voc shipping_address;

    public static wlc a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (wlc) TLObject.TLdeserialize("paymentRequestedInfo", -1868808300 != i ? null : new wlc(), inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "paymentRequestedInfo";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        if (TLObject.hasFlag(readInt32, 1)) {
            this.name = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.phone = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.email = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            int readInt322 = inputSerializedData.readInt32(z);
            this.shipping_address = (voc) TLObject.TLdeserialize("postAddress", 512535275 != readInt322 ? null : new voc(), inputSerializedData, readInt322, z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1868808300);
        int flag = TLObject.setFlag(this.flags, 1, this.name != null);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.phone != null);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 4, this.email != null);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 8, this.shipping_address != null);
        this.flags = flag4;
        outputSerializedData.writeInt32(flag4);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.name);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeString(this.phone);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeString(this.email);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.shipping_address.serializeToStream(outputSerializedData);
        }
    }
}
