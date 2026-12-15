// default package

import java.util.function.ToLongFunction;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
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
                return ((bb7) obj).a1();
            case 1:
                return Long.parseLong((String) obj);
            case 2:
                return ((px7) obj).e;
            case 3:
                return ((px7) obj).e;
            case 4:
                if (((qbb) obj).b == null) {
                    return 0L;
                }
                return r0.k.date;
            case 5:
                return ((o3d) obj).I;
            default:
                return ((o3d) obj).J;
        }
    }
}
