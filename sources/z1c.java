// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class z1c extends TLObject {
    public static z1c a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (z1c) TLObject.TLdeserialize("EmojiList", i != 1209970170 ? i != 2048790993 ? null : new a2c() : new b2c(), inputSerializedData, i, z);
    }
}
