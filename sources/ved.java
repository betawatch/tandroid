// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class ved extends TLObject {
    public static ved a(InputSerializedData inputSerializedData, int i, boolean z) {
        ved vedVar;
        if (i != -1963942446) {
            vedVar = i != 223655517 ? null : new xed();
        } else {
            wed wedVar = new wed();
            wedVar.sets = new ArrayList<>();
            vedVar = wedVar;
        }
        return (ved) TLObject.TLdeserialize("messages.FoundStickerSets", vedVar, inputSerializedData, i, z);
    }
}
