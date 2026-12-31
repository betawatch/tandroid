// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class wqd extends vqd {
    public ArrayList<gwc> auctions;
    public ArrayList<iqb> chats;
    public ArrayList<s8d> users;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "payments.starGiftActiveAuctions";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.auctions = Vector.deserialize(inputSerializedData, new ppd((byte) 10), z);
        this.users = Vector.deserialize(inputSerializedData, new une((byte) 10), z);
        this.chats = Vector.deserialize(inputSerializedData, new zgc((byte) 27), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1359565892);
        Vector.serialize(outputSerializedData, this.auctions);
        Vector.serialize(outputSerializedData, this.users);
        Vector.serialize(outputSerializedData, this.chats);
    }
}
