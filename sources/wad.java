// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class wad extends TLObject {
    public static wad a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != -323604576) {
            tLObject = i != 2043617685 ? null : new yad();
        } else {
            xad xadVar = new xad();
            xadVar.categories = new ArrayList<>();
            xadVar.selected = new ArrayList<>();
            tLObject = xadVar;
        }
        return (wad) TLObject.TLdeserialize("feed.InterestCategories", tLObject, inputSerializedData, i, z);
    }
}
