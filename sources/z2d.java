// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class z2d extends TLObject {
    public bqb high;
    public bqb low;
    public bqb medium;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "account.autoDownloadSettings";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.low = bqb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.medium = bqb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.high = bqb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1674235686);
        this.low.serializeToStream(outputSerializedData);
        this.medium.serializeToStream(outputSerializedData);
        this.high.serializeToStream(outputSerializedData);
    }
}
