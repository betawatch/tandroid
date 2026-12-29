// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class y6c extends TLObject {
    public long access_hash;
    public long id;
    public int msg_id;
    public String slug;

    public static y6c a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (y6c) TLObject.TLdeserialize("InputGroupCall", i != -1945083841 ? i != -659913713 ? i != -33127873 ? null : new b7c() : new z6c() : new a7c(), inputSerializedData, i, z);
    }
}
