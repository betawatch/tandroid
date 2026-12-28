// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class xbd extends TLObject {
    public static xbd a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != -1103615738) {
            tLObject = i != -958657434 ? null : new zbd();
        } else {
            ybd ybdVar = new ybd();
            ybdVar.sets = new ArrayList<>();
            ybdVar.unread = new ArrayList<>();
            tLObject = ybdVar;
        }
        return (xbd) TLObject.TLdeserialize("messages.FeaturedStickers", tLObject, inputSerializedData, i, z);
    }
}
