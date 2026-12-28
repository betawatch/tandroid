// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class xrb extends TLObject {
    public int no_activity_days;
    public asb recipients;
    public int shortcut_id;

    public static xrb a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (xrb) TLObject.TLdeserialize("businessGreetingMessage", -451302485 != i ? null : new xrb(), inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "businessGreetingMessage";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.shortcut_id = inputSerializedData.readInt32(z);
        int readInt32 = inputSerializedData.readInt32(z);
        this.recipients = (asb) TLObject.TLdeserialize("businessRecipients", 554733559 != readInt32 ? null : new asb(), inputSerializedData, readInt32, z);
        this.no_activity_days = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-451302485);
        outputSerializedData.writeInt32(this.shortcut_id);
        this.recipients.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.no_activity_days);
    }
}
