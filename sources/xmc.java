// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class xmc extends wmc {
    public ArrayList<Integer> dates;
    public long hash;
    public ArrayList<o9c> packs;
    public ArrayList<TLRPC.Document> stickers;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "messages.recentStickers";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.hash = inputSerializedData.readInt64(z);
        this.packs = Vector.deserialize(inputSerializedData, new ald((byte) 21), z);
        this.stickers = Vector.deserialize(inputSerializedData, new akd((byte) 24), z);
        this.dates = Vector.deserializeInt(inputSerializedData, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1999405994);
        outputSerializedData.writeInt64(this.hash);
        Vector.serialize(outputSerializedData, this.packs);
        Vector.serialize(outputSerializedData, this.stickers);
        Vector.serializeInt(outputSerializedData, this.dates);
    }
}
