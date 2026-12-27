// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class v6c extends TLObject {
    /* JADX WARN: Multi-variable type inference failed */
    public static v6c a(InputSerializedData inputSerializedData, int i, boolean z) {
        w6c w6cVar;
        if (i == -2103600678) {
            w6cVar = new w6c();
        } else if (i != 41187252) {
            w6cVar = null;
        } else {
            x6c x6cVar = new x6c();
            x6cVar.types = new ArrayList<>();
            w6cVar = x6cVar;
        }
        return (v6c) TLObject.TLdeserialize("SecureRequiredType", w6cVar, inputSerializedData, i, z);
    }
}
