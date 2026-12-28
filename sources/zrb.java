// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class zrb extends TLObject {
    public String address;
    public int flags;
    public t0c geo_point;

    public static zrb a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (zrb) TLObject.TLdeserialize("businessLocation", -1403249929 != i ? null : new zrb(), inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "businessLocation";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        if (TLObject.hasFlag(readInt32, 1)) {
            this.geo_point = t0c.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        this.address = inputSerializedData.readString(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1403249929);
        outputSerializedData.writeInt32(this.flags);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.geo_point.serializeToStream(outputSerializedData);
        }
        outputSerializedData.writeString(this.address);
    }
}
