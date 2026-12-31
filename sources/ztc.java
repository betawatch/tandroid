// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class ztc extends TLObject {
    public static ztc a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (ztc) TLObject.TLdeserialize("SecurePlainData", i != 569137759 ? i != 2103482845 ? null : new buc() : new auc(), inputSerializedData, i, z);
    }
}
