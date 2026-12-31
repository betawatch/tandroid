// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class x7i {
    public static final oi9 a(Throwable th) {
        th.getClass();
        return new oi9(th);
    }

    public static final void b(Object obj) {
        if (obj instanceof oi9) {
            throw ((oi9) obj).a;
        }
    }
}
