// default package

import java.util.function.ToLongFunction;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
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
                return ((xa7) obj).a1();
            case 1:
                return Long.parseLong((String) obj);
            case 2:
                return ((lx7) obj).e;
            case 3:
                return ((lx7) obj).e;
            case 4:
                if (((mbb) obj).b == null) {
                    return 0L;
                }
                return r0.k.date;
            case 5:
                return ((d3d) obj).I;
            default:
                return ((d3d) obj).J;
        }
    }
}
