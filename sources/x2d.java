// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class x2d extends a2d {
    public TLRPC.TL_chatBannedRights default_banned_rights;
    public bnc peer;
    public int version;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "updateChatDefaultBannedRights";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.peer = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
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
