// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class w6c extends TLObject {
    public double _long;
    public int accuracy_radius;
    public int flags;
    public double lat;

    public static w6c a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (w6c) TLObject.TLdeserialize("InputGeoPoint", i != -457104426 ? i != 1210199983 ? null : new x6c((byte) 0) : new x6c((byte) 1), inputSerializedData, i, z);
    }
}
