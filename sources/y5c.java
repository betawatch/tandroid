// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class y5c extends TLObject {
    public long access_hash;
    public byte[] file_reference;
    public long id;

    public static y5c a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (y5c) TLObject.TLdeserialize("InputDocument", i != 448771445 ? i != 1928391342 ? null : new z5c((byte) 1) : new z5c((byte) 0), inputSerializedData, i, z);
    }
}
