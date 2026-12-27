// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class ylc extends TLObject {
    public static ylc a(InputSerializedData inputSerializedData, int i, boolean z) {
        ylc ylcVar;
        if (i != -1103615738) {
            ylcVar = i != -958657434 ? null : new amc();
        } else {
            zlc zlcVar = new zlc();
            zlcVar.sets = new ArrayList<>();
            zlcVar.unread = new ArrayList<>();
            ylcVar = zlcVar;
        }
        return (ylc) TLObject.TLdeserialize("messages.FeaturedStickers", ylcVar, inputSerializedData, i, z);
    }
}
