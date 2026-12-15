// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class yd6 {
    public static yx5 a(long j, Object obj) {
        yx5 yx5Var = (yx5) lkc.h(j, obj);
        if (((t3) yx5Var).a) {
            return yx5Var;
        }
        int size = yx5Var.size();
        v59 j2 = ((v59) yx5Var).j(size == 0 ? 10 : size << 1);
        lkc.o(j, obj, j2);
        return j2;
    }
}
