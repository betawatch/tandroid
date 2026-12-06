// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class vb6 {
    public static xv5 a(long j, Object obj) {
        xv5 xv5Var = (xv5) zhc.h(j, obj);
        if (((t3) xv5Var).a) {
            return xv5Var;
        }
        int size = xv5Var.size();
        p39 j2 = ((p39) xv5Var).j(size == 0 ? 10 : size << 1);
        zhc.o(j, obj, j2);
        return j2;
    }
}
