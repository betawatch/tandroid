// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ywd extends TLMethod {
    public long hash;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        cfd cfdVar;
        if (i != -1041683259) {
            cfdVar = i != -67704655 ? null : new efd();
        } else {
            dfd dfdVar = new dfd();
            dfdVar.ringtones = new ArrayList<>();
            cfdVar = dfdVar;
        }
        return (cfd) TLObject.TLdeserialize("account.SavedRingtones", cfdVar, inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "account.getSavedRingtones";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-510647672);
        outputSerializedData.writeInt64(this.hash);
    }
}
