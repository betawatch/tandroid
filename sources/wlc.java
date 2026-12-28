// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class wlc extends TLObject {
    public String platform;
    public String reason;
    public String text;

    public static wlc a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (wlc) TLObject.TLdeserialize("restrictionReason", -797791052 != i ? null : new wlc(), inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "restrictionReason";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.platform = inputSerializedData.readString(z);
        this.reason = inputSerializedData.readString(z);
        this.text = inputSerializedData.readString(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-797791052);
        outputSerializedData.writeString(this.platform);
        outputSerializedData.writeString(this.reason);
        outputSerializedData.writeString(this.text);
    }
}
