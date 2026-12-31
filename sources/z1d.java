// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class z1d extends TLObject {
    public int offset;
    public int time_ms;

    public static z1d a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (z1d) TLObject.TLdeserialize("transcriptionTimestamp", 202388210 != i ? null : new z1d(), inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "transcriptionTimestamp";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.offset = inputSerializedData.readInt32(z);
        this.time_ms = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(202388210);
        outputSerializedData.writeInt32(this.offset);
        outputSerializedData.writeInt32(this.time_ms);
    }
}
