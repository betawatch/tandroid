// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class whe extends TLMethod {
    public long gift_id;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        yqd yqdVar;
        if (2103169520 != i) {
            yqdVar = null;
        } else {
            yqdVar = new yqd();
            yqdVar.gifts = new ArrayList<>();
            yqdVar.users = new ArrayList<>();
            yqdVar.chats = new ArrayList<>();
        }
        return (yqd) TLObject.TLdeserialize("payments.starGiftAuctionAcquiredGifts", yqdVar, inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "payments.getStarGiftAuctionAcquiredGifts";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1805831148);
        outputSerializedData.writeInt64(this.gift_id);
    }
}
