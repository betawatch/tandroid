// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class ztb extends TLObject {
    public static ztb a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (ztb) TLObject.TLdeserialize("BusinessAwayMessageSchedule", i != -1007487743 ? i != -910564679 ? i != -867328308 ? null : new bub() : new aub() : new cub(), inputSerializedData, i, z);
    }
}
