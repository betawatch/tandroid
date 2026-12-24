// default package

import java.util.function.ToLongFunction;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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
                return ((fc7) obj).d1();
            case 1:
                return Long.parseLong((String) obj);
            case 2:
                return ((uy7) obj).e;
            case 3:
                return ((uy7) obj).e;
            case 4:
                if (((mdb) obj).b == null) {
                    return 0L;
                }
                return r0.k.date;
            case 5:
                return ((w6d) obj).I;
            default:
                return ((w6d) obj).J;
        }
    }
}
