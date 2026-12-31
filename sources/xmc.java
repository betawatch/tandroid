// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class xmc extends TLObject {
    public String id;
    public String provider_charge_id;

    public static xmc a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (xmc) TLObject.TLdeserialize("paymentCharge", -368917890 != i ? null : new xmc(), inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "paymentCharge";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.id = inputSerializedData.readString(z);
        this.provider_charge_id = inputSerializedData.readString(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-368917890);
        outputSerializedData.writeString(this.id);
        outputSerializedData.writeString(this.provider_charge_id);
    }
}
