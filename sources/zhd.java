// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class zhd extends TLObject {
    public static zhd a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (zhd) TLObject.TLdeserialize("payments.PaymentResult", i != -666824391 ? i != 1314881805 ? null : new aid() : new bid(), inputSerializedData, i, z);
    }
}
