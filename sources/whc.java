// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class whc extends TLObject {
    public String attachPath;
    public float downloadProgress;
    public float uploadProgress;

    public static whc a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (whc) TLObject.TLdeserialize("MessageExtendedMedia", i != -1386050360 ? i != -297296796 ? null : new xhc() : new yhc(), inputSerializedData, i, z);
    }
}
