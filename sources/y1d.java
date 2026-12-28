// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class y1d extends TLObject {
    public byte[] signature;
    public int timestamp;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "walletOwnershipProof";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.timestamp = inputSerializedData.readInt32(z);
        this.signature = inputSerializedData.readByteArray(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1622985485);
        outputSerializedData.writeInt32(this.timestamp);
        outputSerializedData.writeByteArray(this.signature);
    }
}
