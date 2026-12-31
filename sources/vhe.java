// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class vhe extends TLMethod {
    public long hash;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        vqd vqdVar;
        if (i != -1359565892) {
            vqdVar = i != -617358640 ? null : new xqd();
        } else {
            wqd wqdVar = new wqd();
            wqdVar.auctions = new ArrayList<>();
            wqdVar.users = new ArrayList<>();
            wqdVar.chats = new ArrayList<>();
            vqdVar = wqdVar;
        }
        return (vqd) TLObject.TLdeserialize("payments.StarGiftActiveAuctions", vqdVar, inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "payments.getStarGiftActiveAuctions";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1513074355);
        outputSerializedData.writeInt64(this.hash);
    }
}
