// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class v8c extends TLObject {
    public long access_hash;
    public byte[] file_reference;
    public long id;

    public static v8c a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (v8c) TLObject.TLdeserialize("InputPhoto", i != 483901197 ? i != 1001634122 ? null : new w8c((byte) 0) : new w8c((byte) 1), inputSerializedData, i, z);
    }
}
