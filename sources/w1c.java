// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class w1c extends TLObject {
    public y9c data;
    public long peer;
    public double time;
    public String type;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "inputAppEvent";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.time = inputSerializedData.readDouble(z);
        this.type = inputSerializedData.readString(z);
        this.peer = inputSerializedData.readInt64(z);
        this.data = y9c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(488313413);
        outputSerializedData.writeDouble(this.time);
        outputSerializedData.writeString(this.type);
        outputSerializedData.writeInt64(this.peer);
        this.data.serializeToStream(outputSerializedData);
    }
}
