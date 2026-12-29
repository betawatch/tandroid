// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class xzc extends rvc {
    public long broadcast_id;
    public int broadcast_post;
    public long channel_id;
    private int flags;
    public int read_max_id;
    public int top_msg_id;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "updateReadChannelDiscussionInbox";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.channel_id = inputSerializedData.readInt64(z);
        this.top_msg_id = inputSerializedData.readInt32(z);
        this.read_max_id = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.broadcast_id = inputSerializedData.readInt64(z);
            this.broadcast_post = inputSerializedData.readInt32(z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-693004986);
        outputSerializedData.writeInt32(this.flags);
        outputSerializedData.writeInt64(this.channel_id);
        outputSerializedData.writeInt32(this.top_msg_id);
        outputSerializedData.writeInt32(this.read_max_id);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeInt64(this.broadcast_id);
            outputSerializedData.writeInt32(this.broadcast_post);
        }
    }
}
