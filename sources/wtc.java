// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class wtc extends zsc {
    public TLRPC.TL_chatBannedRights default_banned_rights;
    public cic peer;
    public int version;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "updateChatDefaultBannedRights";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.peer = cic.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.default_banned_rights = TLRPC.TL_chatBannedRights.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.version = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1421875280);
        this.peer.serializeToStream(outputSerializedData);
        this.default_banned_rights.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.version);
    }
}
