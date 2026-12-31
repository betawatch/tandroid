// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ybc extends xbc {
    @Override // xbc, org.telegram.tgnet.TLObject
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
