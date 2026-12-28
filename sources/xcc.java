// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class xcc extends ibc {
    public int schedule_date;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "messageActionGroupCallScheduled";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.call = h4c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.schedule_date = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1281329567);
        this.call.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.schedule_date);
    }
}
