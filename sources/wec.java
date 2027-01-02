// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.VectorLegacy;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class wec extends fec {
    public boolean shipping_address_requested;
    public String start_param;
    public scd webPhoto;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "messageMediaInvoice";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.shipping_address_requested = TLObject.hasFlag(readInt32, 2);
        this.test = TLObject.hasFlag(this.flags, 8);
        this.title = inputSerializedData.readString(z);
        this.description = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.webPhoto = scd.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.receipt_msg_id = inputSerializedData.readInt32(z);
        }
        this.currency = inputSerializedData.readString(z);
        this.total_amount = inputSerializedData.readInt64(z);
        this.start_param = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, 16)) {
            this.extended_media = VectorLegacy.ofSingle(zdc.a(inputSerializedData, inputSerializedData.readInt32(z), z));
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-156940077);
        int flag = TLObject.setFlag(this.flags, 2, this.shipping_address_requested);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 8, this.test);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 1, this.webPhoto != null);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 16, !this.extended_media.isEmpty());
        this.flags = flag4;
        outputSerializedData.writeInt32(flag4);
        outputSerializedData.writeString(this.title);
        outputSerializedData.writeString(this.description);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.webPhoto.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeInt32(this.receipt_msg_id);
        }
        outputSerializedData.writeString(this.currency);
        outputSerializedData.writeInt64(this.total_amount);
        outputSerializedData.writeString(this.start_param);
        if (TLObject.hasFlag(this.flags, 16)) {
            this.extended_media.get(0).serializeToStream(outputSerializedData);
        }
    }
}
