// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class ymc extends TLObject {
    public static ymc a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (ymc) TLObject.TLdeserialize("payments.PaymentResult", i != -666824391 ? i != 1314881805 ? null : new zmc() : new anc(), inputSerializedData, i, z);
    }
}
