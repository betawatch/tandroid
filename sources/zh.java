// default package

import java.util.function.ToLongFunction;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
                return ((db7) obj).a1();
            case 1:
                return Long.parseLong((String) obj);
            case 2:
                return ((rx7) obj).e;
            case 3:
                return ((rx7) obj).e;
            case 4:
                if (((sbb) obj).b == null) {
                    return 0L;
                }
                return r0.k.date;
            case 5:
                return ((q3d) obj).I;
            default:
                return ((q3d) obj).J;
        }
    }
}
