// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class z8c extends TLObject {
    public static z8c a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject c9cVar;
        switch (i) {
            case -822614104:
                c9cVar = new c9c();
                break;
            case -607231095:
                c9cVar = new e9c();
                break;
            case -259174037:
                c9cVar = new d9c();
                break;
            case 910391095:
                c9cVar = new a9c();
                break;
            case 2029777832:
                c9cVar = new b9c();
                break;
            default:
                c9cVar = null;
                break;
        }
        return (z8c) TLObject.TLdeserialize("StarGiftAttributeRarity", c9cVar, inputSerializedData, i, z);
    }
}
