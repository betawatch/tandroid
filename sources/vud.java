// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class vud extends tud {
    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "wallet.card";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        if (TLObject.hasFlag(readInt32, 1)) {
            this.stickers = Vector.deserialize(inputSerializedData, new isd((byte) 18), z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.bg_nft_item = bvd.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        this.address = inputSerializedData.readString(z);
        this.balance = inputSerializedData.readInt64(z);
        if (TLObject.hasFlag(this.flags, 4)) {
            this.staked_balance = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.monthly_profit = inputSerializedData.readInt64(z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(545746145);
        int i = this.flags;
        ArrayList<uud> arrayList = this.stickers;
        int flag = TLObject.setFlag(i, 1, (arrayList == null || arrayList.isEmpty()) ? false : true);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.bg_nft_item != null);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        if (TLObject.hasFlag(this.flags, 1)) {
            Vector.serialize(outputSerializedData, this.stickers);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.bg_nft_item.serializeToStream(outputSerializedData);
        }
        outputSerializedData.writeString(this.address);
        outputSerializedData.writeInt64(this.balance);
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeInt64(this.staked_balance);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            outputSerializedData.writeInt64(this.monthly_profit);
        }
    }
}
