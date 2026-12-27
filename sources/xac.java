// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class xac extends p8c {
    public TLRPC.GroupCall call;
    private int flags;
    public boolean live_story;
    public TLRPC.Peer peer;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "updateGroupCall";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.live_story = TLObject.hasFlag(readInt32, 4);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.peer = TLRPC.Peer.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        this.call = TLRPC.GroupCall.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1658710304);
        int flag = TLObject.setFlag(this.flags, 4, this.live_story);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.peer != null);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.peer.serializeToStream(outputSerializedData);
        }
        this.call.serializeToStream(outputSerializedData);
    }
}
