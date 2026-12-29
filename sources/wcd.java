// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class wcd extends TLObject {
    public ArrayList<ksb> effects = new ArrayList<>();
    public ArrayList<TLRPC.Document> documents = new ArrayList<>();

    public static wcd a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (wcd) TLObject.TLdeserialize("messages.AvailableEffects", i != -1109696146 ? i != -772957605 ? null : new ycd() : new xcd(), inputSerializedData, i, z);
    }
}
