// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class yid extends TLObject {
    private int flags;
    public ytc revenue_graph;
    public htc status;
    public ytc top_hours_graph;
    public double usd_rate;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "payments.starsRevenueStats";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        if (TLObject.hasFlag(readInt32, 1)) {
            this.top_hours_graph = ytc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        this.revenue_graph = ytc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        int readInt322 = inputSerializedData.readInt32(z);
        this.status = (htc) TLObject.TLdeserialize("starsRevenueStatus", -21080943 != readInt322 ? null : new htc(), inputSerializedData, readInt322, z);
        this.usd_rate = inputSerializedData.readDouble(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1814066038);
        int flag = TLObject.setFlag(this.flags, 1, this.top_hours_graph != null);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.top_hours_graph.serializeToStream(outputSerializedData);
        }
        this.revenue_graph.serializeToStream(outputSerializedData);
        this.status.serializeToStream(outputSerializedData);
        outputSerializedData.writeDouble(this.usd_rate);
    }
}
