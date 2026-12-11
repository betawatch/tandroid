// default package

import java.util.function.ToLongFunction;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class yh implements ToLongFunction {
    public final /* synthetic */ byte a;

    public /* synthetic */ yh(byte b) {
        this.a = b;
    }

    @Override // java.util.function.ToLongFunction
    public final long applyAsLong(Object obj) {
        switch (this.a) {
            case 0:
                return ((ca7) obj).a1();
            case 1:
                return Long.parseLong((String) obj);
            case 2:
                return ((ow7) obj).e;
            case 3:
                return ((ow7) obj).e;
            case 4:
                if (((z9b) obj).b == null) {
                    return 0L;
                }
                return r0.k.date;
            case 5:
                return ((j1d) obj).I;
            default:
                return ((j1d) obj).J;
        }
    }
}
