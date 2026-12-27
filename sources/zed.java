// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class zed extends TLMethod {
    public byte[] block;
    public TLRPC.InputGroupCall call;
    public int flags;
    public String invite_hash;
    public TLRPC.InputPeer join_as;
    public boolean muted;
    public e1c params;
    public byte[] public_key;
    public boolean video_stopped;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.Updates.TLdeserialize(inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "phone.joinGroupCall";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1883951017);
        int flag = TLObject.setFlag(this.flags, 1, this.muted);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 4, this.video_stopped);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 2, this.invite_hash != null);
        this.flags = flag3;
        outputSerializedData.writeInt32(flag3);
        this.call.serializeToStream(outputSerializedData);
        this.join_as.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeString(this.invite_hash);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            outputSerializedData.writeBytes(this.public_key);
            outputSerializedData.writeByteArray(this.block);
        }
        this.params.serializeToStream(outputSerializedData);
    }
}
