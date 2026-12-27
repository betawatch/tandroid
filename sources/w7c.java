// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class w7c extends TLObject {
    public static w7c a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (w7c) TLObject.TLdeserialize("SecurePasswordKdfAlgo", i != -2042159726 ? i != -1141711456 ? i != 4883767 ? null : new z7c() : new x7c() : new y7c(), inputSerializedData, i, z);
    }
}
