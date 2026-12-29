// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ysc extends TLObject {
    public int acquired_count;
    public long bid_amount;
    public int bid_date;
    private int flags;
    public long min_bid_amount;
    public ukc peer;
    public boolean returned;

    public static ysc a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (ysc) TLObject.TLdeserialize("starGiftAuctionUserState", 787403204 != i ? null : new ysc(), inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "starGiftAuctionUserState";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.returned = TLObject.hasFlag(readInt32, 2);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.bid_amount = inputSerializedData.readInt64(z);
            this.bid_date = inputSerializedData.readInt32(z);
            this.min_bid_amount = inputSerializedData.readInt64(z);
            this.peer = ukc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        this.acquired_count = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(787403204);
        int flag = TLObject.setFlag(this.flags, 2, this.returned);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeInt64(this.bid_amount);
            outputSerializedData.writeInt32(this.bid_date);
            outputSerializedData.writeInt64(this.min_bid_amount);
            this.peer.serializeToStream(outputSerializedData);
        }
        outputSerializedData.writeInt32(this.acquired_count);
    }
}
