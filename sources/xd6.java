// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class xd6 {
    public static xx5 a(long j, Object obj) {
        xx5 xx5Var = (xx5) jkc.h(j, obj);
        if (((t3) xx5Var).a) {
            return xx5Var;
        }
        int size = xx5Var.size();
        u59 j2 = ((u59) xx5Var).j(size == 0 ? 10 : size << 1);
        jkc.o(j, obj, j2);
        return j2;
    }
}
