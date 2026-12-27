// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class x4c extends TLObject {
    public static x4c a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (x4c) TLObject.TLdeserialize("InputSecureFile", i != 859091184 ? i != 1399317950 ? null : new y4c() : new z4c(), inputSerializedData, i, z);
    }
}
