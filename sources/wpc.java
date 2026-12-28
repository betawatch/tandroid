// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class wpc extends vpc {
    @Override // vpc, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        if (TLObject.hasFlag(readInt32, 1)) {
            long readInt64 = inputSerializedData.readInt64(z);
            tic ticVar = new tic();
            ticVar.user_id = readInt64;
            this.sender_id = ticVar;
        }
        long readInt642 = inputSerializedData.readInt64(z);
        tic ticVar2 = new tic();
        ticVar2.user_id = readInt642;
        this.recipient_id = ticVar2;
        this.date = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.message = TLRPC.TL_textWithEntities.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
    }
}
