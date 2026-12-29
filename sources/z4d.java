// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class z4d extends TLObject {
    public long access_hash;
    public ArrayList<u0c> attributes = new ArrayList<>();
    public String mime_type;
    public int size;
    public String url;

    public static z4d TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return (z4d) TLObject.TLdeserialize("WebDocument", i != -971322408 ? i != -104284986 ? i != 475467473 ? null : new a5d() : new b5d() : new TLRPC.TL_webDocument_layer81(), inputSerializedData, i, z);
    }
}
