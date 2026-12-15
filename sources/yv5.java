// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class yv5 extends bk2 {
    public final x41 s;
    public vj2 w;
    public long x;
    public volatile boolean y;

    public yv5(ca3 ca3Var, ia3 ia3Var, fs4 fs4Var, int i, Object obj, x41 x41Var) {
        super(ca3Var, ia3Var, 2, fs4Var, i, obj, -9223372036854775807L, -9223372036854775807L, null);
        this.s = x41Var;
    }

    @Override // eh6
    public final void a() {
        if (this.x == 0) {
            this.s.b(this.w, -9223372036854775807L, -9223372036854775807L);
        }
        try {
            ia3 b = this.b.b(this.x);
            ubb ubbVar = this.r;
            yd3 yd3Var = new yd3(ubbVar, b.e, ubbVar.open(b));
            while (!this.y) {
                try {
                    int b2 = this.s.a.b(yd3Var, x41.s);
                    boolean z = false;
                    a7f.p(b2 != 1);
                    if (b2 == 0) {
                        z = true;
                    }
                    if (!z) {
                        break;
                    }
                } finally {
                    this.x = yd3Var.d - this.b.e;
                    this.s.a();
                }
            }
        } finally {
            gse.a(this.r);
        }
    }

    @Override // eh6
    public final void c() {
        this.y = true;
    }
}
