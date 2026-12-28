// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class vcc extends ucc {
    @Override // ucc, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z) & (-5);
        this.flags = readInt32;
        this.comment_encrypted = TLObject.hasFlag(readInt32, 2);
        this.amount = inputSerializedData.readInt64(z);
        this.peer_address = inputSerializedData.readString(z);
        this.transaction_id = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.comment = inputSerializedData.readString(z);
        }
    }
}
