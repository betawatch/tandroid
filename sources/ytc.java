// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class ytc extends TLObject {
    public float rate;

    public static ytc a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (ytc) TLObject.TLdeserialize("StatsGraph", i != -1901828938 ? i != -1092839390 ? i != 1244130093 ? null : new auc() : new buc() : new ztc(), inputSerializedData, i, z);
    }
}
