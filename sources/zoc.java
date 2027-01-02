// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class zoc extends TLObject {
    public static final /* synthetic */ int a = 0;
    public long amount;
    public String currency;
    private int flags;
    public int months;
    public String store_product;
    public int store_quantity;
    public int users;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "premiumGiftCodeOption";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.users = inputSerializedData.readInt32(z);
        this.months = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.store_product = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.store_quantity = inputSerializedData.readInt32(z);
        }
        this.currency = inputSerializedData.readString(z);
        this.amount = inputSerializedData.readInt64(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(629052971);
        int flag = TLObject.setFlag(this.flags, 1, this.store_product != null);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeInt32(this.users);
        outputSerializedData.writeInt32(this.months);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.store_product);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeInt32(this.store_quantity);
        }
        outputSerializedData.writeString(this.currency);
        outputSerializedData.writeInt64(this.amount);
    }
}
