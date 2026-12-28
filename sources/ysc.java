// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ysc extends TLObject {
    public int offset;
    public int time_ms;

    public static ysc a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (ysc) TLObject.TLdeserialize("transcriptionTimestamp", 202388210 != i ? null : new ysc(), inputSerializedData, i, z);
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
