// default package

import java.util.function.ToLongFunction;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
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
                return ((hh7) obj).d1();
            case 1:
                return Long.parseLong((String) obj);
            case 2:
                return ((n48) obj).e;
            case 3:
                return ((n48) obj).e;
            case 4:
                if (((dkb) obj).b == null) {
                    return 0L;
                }
                return r0.k.date;
            case 5:
                return ((fye) obj).I;
            default:
                return ((fye) obj).J;
        }
    }
}
