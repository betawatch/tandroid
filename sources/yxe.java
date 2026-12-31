// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class yxe {
    public static final ThreadLocal a = new ThreadLocal();

    public static f64 a() {
        ThreadLocal threadLocal = a;
        f64 f64Var = (f64) threadLocal.get();
        if (f64Var != null) {
            return f64Var;
        }
        lm0 lm0Var = new lm0(Thread.currentThread());
        threadLocal.set(lm0Var);
        return lm0Var;
    }
}
