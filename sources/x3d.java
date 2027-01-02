// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class x3d extends e2d {
    private int flags;
    public urb peer;
    public ylc saved_peer_id;
    public boolean unread;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "updateDialogUnreadMark";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.unread = TLObject.hasFlag(readInt32, 1);
        this.peer = urb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.saved_peer_id = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1235684802);
        int flag = TLObject.setFlag(this.flags, 1, this.unread);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.saved_peer_id != null);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        this.peer.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.saved_peer_id.serializeToStream(outputSerializedData);
        }
    }
}
