// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class zc6 {
    public static zw5 a(long j, Object obj) {
        zw5 zw5Var = (zw5) jic.h(j, obj);
        if (((t3) zw5Var).a) {
            return zw5Var;
        }
        int size = zw5Var.size();
        p49 j2 = ((p49) zw5Var).j(size == 0 ? 10 : size << 1);
        jic.o(j, obj, j2);
        return j2;
    }
}
