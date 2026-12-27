// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class ydd extends TLMethod {
    public int collection_id;
    public boolean exclude_hosted;
    public boolean exclude_saved;
    public boolean exclude_unique;
    public boolean exclude_unlimited;
    public boolean exclude_unsaved;
    public boolean exclude_unupgradable;
    public boolean exclude_upgradable;
    public int flags;
    public int limit;
    public String offset;
    public TLRPC.InputPeer peer;
    public boolean peer_color_available;
    public boolean sort_by_value;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_stars.TL_payments_savedStarGifts.TLdeserialize(inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "payments.getSavedStarGifts";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1558583959);
        int flag = TLObject.setFlag(this.flags, 1, this.exclude_unsaved);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.exclude_saved);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 4, this.exclude_unlimited);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 16, this.exclude_unique);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, 32, this.sort_by_value);
        this.flags = flag5;
        int flag6 = TLObject.setFlag(flag5, 128, this.exclude_upgradable);
        this.flags = flag6;
        int flag7 = TLObject.setFlag(flag6, 256, this.exclude_unupgradable);
        this.flags = flag7;
        int flag8 = TLObject.setFlag(flag7, 512, this.peer_color_available);
        this.flags = flag8;
        int flag9 = TLObject.setFlag(flag8, 1024, this.exclude_hosted);
        this.flags = flag9;
        outputSerializedData.writeInt32(flag9);
        this.peer.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 64)) {
            outputSerializedData.writeInt32(this.collection_id);
        }
        outputSerializedData.writeString(this.offset);
        outputSerializedData.writeInt32(this.limit);
    }
}
