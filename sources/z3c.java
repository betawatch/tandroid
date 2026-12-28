// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class z3c extends p3c {
    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "inputFileBig";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.id = inputSerializedData.readInt64(z);
        this.parts = inputSerializedData.readInt32(z);
        this.name = inputSerializedData.readString(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-95482955);
        outputSerializedData.writeInt64(this.id);
        outputSerializedData.writeInt32(this.parts);
        outputSerializedData.writeString(this.name);
    }
}
