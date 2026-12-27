// default package

import java.util.function.ToLongFunction;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zi implements ToLongFunction {
    public final /* synthetic */ byte a;

    public /* synthetic */ zi(byte b) {
        this.a = b;
    }

    @Override // java.util.function.ToLongFunction
    public final long applyAsLong(Object obj) {
        switch (this.a) {
            case 0:
                return ((vh7) obj).d1();
            case 1:
                return Long.parseLong((String) obj);
            case 2:
                return ((b58) obj).e;
            case 3:
                return ((b58) obj).e;
            case 4:
                if (((clb) obj).b == null) {
                    return 0L;
                }
                return r0.k.date;
            case 5:
                return ((tze) obj).I;
            default:
                return ((tze) obj).J;
        }
    }
}
