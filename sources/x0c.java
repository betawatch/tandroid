// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class x0c extends TLObject {
    public static x0c a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (x0c) TLObject.TLdeserialize("ChatReactions", i != -352570692 ? i != 1385335754 ? i != 1713193015 ? null : new a1c() : new y0c() : new z0c(), inputSerializedData, i, z);
    }
}
