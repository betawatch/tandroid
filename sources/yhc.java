// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class yhc extends TLObject {
    public String id;
    public String provider_charge_id;

    public static yhc a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (yhc) TLObject.TLdeserialize("paymentCharge", -368917890 != i ? null : new yhc(), inputSerializedData, i, z);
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
