// default package

import java.util.function.ToLongFunction;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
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
                return ((pa7) obj).a1();
            case 1:
                return Long.parseLong((String) obj);
            case 2:
                return ((bx7) obj).e;
            case 3:
                return ((bx7) obj).e;
            case 4:
                if (((eab) obj).b == null) {
                    return 0L;
                }
                return r0.k.date;
            case 5:
                return ((s1d) obj).I;
            default:
                return ((s1d) obj).J;
        }
    }
}
