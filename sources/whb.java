// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class whb extends TLObject {
    public static whb a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (whb) TLObject.TLdeserialize("BusinessAwayMessageSchedule", i != -1007487743 ? i != -910564679 ? i != -867328308 ? null : new yhb() : new xhb() : new zhb(), inputSerializedData, i, z);
    }
}
