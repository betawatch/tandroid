// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class zpc extends TLObject {
    public static final /* synthetic */ int a = 0;
    public long bid_amount;
    public int date;
    private int flags;
    public int gift_num;
    public TLRPC.TL_textWithEntities message;
    public boolean name_hidden;
    public cic peer;
    public int pos;
    public int round;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "starGiftAuctionAcquiredGift";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.name_hidden = TLObject.hasFlag(readInt32, 1);
        this.peer = cic.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.date = inputSerializedData.readInt32(z);
        this.bid_amount = inputSerializedData.readInt64(z);
        this.round = inputSerializedData.readInt32(z);
        this.pos = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.message = TLRPC.TL_textWithEntities.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.gift_num = inputSerializedData.readInt32(z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1118831432);
        int flag = TLObject.setFlag(this.flags, 1, this.name_hidden);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.message != null);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.date);
        outputSerializedData.writeInt64(this.bid_amount);
        outputSerializedData.writeInt32(this.round);
        outputSerializedData.writeInt32(this.pos);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.message.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeInt32(this.gift_num);
        }
    }
}
