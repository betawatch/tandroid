// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class yhd extends TLMethod {
    public int date;
    public int flags;
    public int pts;
    public int pts_limit;
    public int pts_total_limit;
    public int qts;
    public int qts_limit;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject xocVar;
        switch (i) {
            case -1215313344:
                xocVar = new xoc();
                break;
            case 130363219:
                xocVar = new zoc();
                break;
            case 1258196845:
                xocVar = new apc();
                break;
            case 1567990072:
                xocVar = new yoc();
                break;
            default:
                xocVar = null;
                break;
        }
        return (woc) TLObject.TLdeserialize("updates.Difference", xocVar, inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "updates.getDifference";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(432207715);
        outputSerializedData.writeInt32(this.flags);
        outputSerializedData.writeInt32(this.pts);
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeInt32(this.pts_limit);
        }
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeInt32(this.pts_total_limit);
        }
        outputSerializedData.writeInt32(this.date);
        outputSerializedData.writeInt32(this.qts);
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeInt32(this.qts_limit);
        }
    }
}
