// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class y06 extends el2 {
    public final o51 s;
    public yk2 w;
    public long x;
    public volatile boolean y;

    public y06(ib3 ib3Var, ob3 ob3Var, ew4 ew4Var, int i, Object obj, o51 o51Var) {
        super(ib3Var, ob3Var, 2, ew4Var, i, obj, -9223372036854775807L, -9223372036854775807L, null);
        this.s = o51Var;
    }

    @Override // nm6
    public final void a() {
        if (this.x == 0) {
            this.s.b(this.w, -9223372036854775807L, -9223372036854775807L);
        }
        try {
            ob3 b = this.b.b(this.x);
            sjb sjbVar = this.r;
            tf3 tf3Var = new tf3(sjbVar, b.e, sjbVar.open(b));
            while (!this.y) {
                try {
                    int b2 = this.s.a.b(tf3Var, o51.s);
                    boolean z = false;
                    nif.q(b2 != 1);
                    if (b2 == 0) {
                        z = true;
                    }
                    if (!z) {
                        break;
                    }
                } finally {
                    this.x = tf3Var.d - this.b.e;
                    this.s.a();
                }
            }
        } finally {
            o3f.a(this.r);
        }
    }

    @Override // nm6
    public final void g() {
        this.y = true;
    }
}
