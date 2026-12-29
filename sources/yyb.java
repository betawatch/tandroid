// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class yyb extends TLObject {
    public static yyb a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (yyb) TLObject.TLdeserialize("ChatReactions", i != -352570692 ? i != 1385335754 ? i != 1713193015 ? null : new bzb() : new zyb() : new azb(), inputSerializedData, i, z);
    }
}
