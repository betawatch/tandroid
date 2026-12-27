// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class zxc extends TLMethod {
    public long allow_paid_stars;
    public int flags;
    public String hashtag;
    public int limit;
    public int offset_id;
    public TLRPC.InputPeer offset_peer;
    public int offset_rate;
    public String query;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.messages_Messages.TLdeserialize(inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "channels.searchPosts";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-221973939);
        int flag = TLObject.setFlag(this.flags, 1, this.hashtag != null);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.query != null);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.hashtag);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeString(this.query);
        }
        outputSerializedData.writeInt32(this.offset_rate);
        this.offset_peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.offset_id);
        outputSerializedData.writeInt32(this.limit);
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeInt64(this.allow_paid_stars);
        }
    }
}
