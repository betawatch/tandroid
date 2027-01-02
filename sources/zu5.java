// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class zu5 extends zw5 {
    public static final /* synthetic */ long f = iy.a.objectFieldOffset(zu5.class.getDeclaredField("_invoked$volatile"));
    private volatile /* synthetic */ int _invoked$volatile = 0;
    public final ns4 e;

    public zu5(ns4 ns4Var) {
        this.e = ns4Var;
    }

    @Override // zw5
    public final boolean k() {
        return true;
    }

    @Override // zw5
    public final void l(Throwable th) {
        if (iy.a.compareAndSwapInt(this, f, 0, 1)) {
            this.e.invoke(th);
        }
    }
}
