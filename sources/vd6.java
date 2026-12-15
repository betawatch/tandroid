// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class vd6 {
    public static vx5 a(long j, Object obj) {
        vx5 vx5Var = (vx5) ckc.h(j, obj);
        if (((t3) vx5Var).a) {
            return vx5Var;
        }
        int size = vx5Var.size();
        r59 j2 = ((r59) vx5Var).j(size == 0 ? 10 : size << 1);
        ckc.o(j, obj, j2);
        return j2;
    }
}
