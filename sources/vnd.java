// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class vnd extends TLMethod {
    public long hash;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        u6d u6dVar;
        if (i != -1718786506) {
            u6dVar = i != 1338514798 ? null : new w6d();
        } else {
            v6d v6dVar = new v6d();
            v6dVar.ids = new ArrayList<>();
            u6dVar = v6dVar;
        }
        return (u6d) TLObject.TLdeserialize("account.SavedMusicIds", u6dVar, inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "account.getSavedMusicIds";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-526557265);
        outputSerializedData.writeInt64(this.hash);
    }
}
