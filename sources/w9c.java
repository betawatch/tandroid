// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class w9c extends TLObject {
    public static w9c a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (w9c) TLObject.TLdeserialize("InputSavedStarGift", i != -251549057 ? i != 545636920 ? i != 1764202389 ? null : new z9c() : new y9c() : new x9c(), inputSerializedData, i, z);
    }
}
