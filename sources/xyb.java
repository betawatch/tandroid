// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class xyb {
    public static final ThreadLocal a = new ThreadLocal();

    public static e74 a() {
        ThreadLocal threadLocal = a;
        e74 e74Var = (e74) threadLocal.get();
        if (e74Var != null) {
            return e74Var;
        }
        ul0 ul0Var = new ul0(Thread.currentThread());
        threadLocal.set(ul0Var);
        return ul0Var;
    }
}
