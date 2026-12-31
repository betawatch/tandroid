// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public class y9c extends r9c {
    public myb address;
    public int flags;
    public lyb geo;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "mediaAreaGeoPoint";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.coordinates = s9c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.geo = lyb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        if (TLObject.hasFlag(this.flags, 1)) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.address = (myb) TLObject.TLdeserialize("geoPointAddress", -565420653 != readInt32 ? null : new myb(), inputSerializedData, readInt32, z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-891992787);
        outputSerializedData.writeInt32(this.flags);
        this.coordinates.serializeToStream(outputSerializedData);
        this.geo.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.address.serializeToStream(outputSerializedData);
        }
    }
}
