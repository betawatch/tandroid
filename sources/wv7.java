// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class wv7 implements bz8 {
    public static final l07 c = new l07((byte) 24);
    public static final er2 d = new er2(6);
    public zd3 a;
    public volatile bz8 b;

    public wv7(l07 l07Var, bz8 bz8Var) {
        this.a = l07Var;
        this.b = bz8Var;
    }

    public final void a(zd3 zd3Var) {
        bz8 bz8Var;
        bz8 bz8Var2;
        bz8 bz8Var3 = this.b;
        er2 er2Var = d;
        if (bz8Var3 != er2Var) {
            zd3Var.g(bz8Var3);
            return;
        }
        synchronized (this) {
            bz8Var = this.b;
            if (bz8Var != er2Var) {
                bz8Var2 = bz8Var;
            } else {
                this.a = new wn6(this.a, zd3Var, (byte) 11);
                bz8Var2 = null;
            }
        }
        if (bz8Var2 != null) {
            zd3Var.g(bz8Var);
        }
    }

    @Override // bz8
    public final Object get() {
        return this.b.get();
    }
}
