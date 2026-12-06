// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class xx5 extends vz5 {
    public static final /* synthetic */ long f = wx.a.objectFieldOffset(xx5.class.getDeclaredField("_invoked$volatile"));
    private volatile /* synthetic */ int _invoked$volatile = 0;
    public final av4 e;

    public xx5(av4 av4Var) {
        this.e = av4Var;
    }

    @Override // vz5
    public final boolean k() {
        return true;
    }

    @Override // vz5
    public final void l(Throwable th) {
        if (wx.a.compareAndSwapInt(this, f, 0, 1)) {
            this.e.invoke(th);
        }
    }
}
