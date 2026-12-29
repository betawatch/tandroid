// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class z7d extends TLObject {
    public ArrayList<k2d> users = new ArrayList<>();

    public static z7d a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (z7d) TLObject.TLdeserialize("aicompose.Tones", i != -1040948989 ? i != 1822232318 ? null : new a8d() : new b8d(), inputSerializedData, i, z);
    }
}
