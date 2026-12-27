// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class xmc extends vmc {
    private int flags;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "payments.paymentReceiptStars";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.date = inputSerializedData.readInt32(z);
        this.bot_id = inputSerializedData.readInt64(z);
        this.title = inputSerializedData.readString(z);
        this.description = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, 4)) {
            this.photo = TLRPC.WebDocument.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        this.invoice = TLRPC.TL_invoice.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.currency = inputSerializedData.readString(z);
        this.total_amount = inputSerializedData.readInt64(z);
        this.transaction_id = inputSerializedData.readString(z);
        this.users = Vector.deserialize(inputSerializedData, new qid((byte) 5), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-625215430);
        int flag = TLObject.setFlag(this.flags, 4, this.photo != null);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeInt32(this.date);
        outputSerializedData.writeInt64(this.bot_id);
        outputSerializedData.writeString(this.title);
        outputSerializedData.writeString(this.description);
        if (TLObject.hasFlag(this.flags, 4)) {
            this.photo.serializeToStream(outputSerializedData);
        }
        this.invoice.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.currency);
        outputSerializedData.writeInt64(this.total_amount);
        outputSerializedData.writeString(this.transaction_id);
        Vector.serialize(outputSerializedData, this.users);
    }
}
