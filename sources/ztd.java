// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ztd extends TLObject {
    public int date;
    public int pts;
    public int qts;
    public int seq;
    public int unread_count;

    public static ztd a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (ztd) TLObject.TLdeserialize("updates.state", -1519637954 != i ? null : new ztd(), inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "updates.state";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.pts = inputSerializedData.readInt32(z);
        this.qts = inputSerializedData.readInt32(z);
        this.date = inputSerializedData.readInt32(z);
        this.seq = inputSerializedData.readInt32(z);
        this.unread_count = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1519637954);
        outputSerializedData.writeInt32(this.pts);
        outputSerializedData.writeInt32(this.qts);
        outputSerializedData.writeInt32(this.date);
        outputSerializedData.writeInt32(this.seq);
        outputSerializedData.writeInt32(this.unread_count);
    }
}
