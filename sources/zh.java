// default package

import java.util.function.ToLongFunction;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zh implements ToLongFunction {
    public final /* synthetic */ byte a;

    public /* synthetic */ zh(byte b) {
        this.a = b;
    }

    @Override // java.util.function.ToLongFunction
    public final long applyAsLong(Object obj) {
        switch (this.a) {
            case 0:
                return ((ab7) obj).a1();
            case 1:
                return Long.parseLong((String) obj);
            case 2:
                return ((ox7) obj).e;
            case 3:
                return ((ox7) obj).e;
            case 4:
                if (((pbb) obj).b == null) {
                    return 0L;
                }
                return r0.k.date;
            case 5:
                return ((m3d) obj).I;
            default:
                return ((m3d) obj).J;
        }
    }
}
