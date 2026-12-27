// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class x16 extends yl2 {
    public final i61 s;
    public sa7 w;
    public long x;
    public volatile boolean y;

    public x16(ec3 ec3Var, kc3 kc3Var, cx4 cx4Var, int i, Object obj, i61 i61Var) {
        super(ec3Var, kc3Var, 2, cx4Var, i, obj, -9223372036854775807L, -9223372036854775807L, null);
        this.s = i61Var;
    }

    @Override // pn6
    public final void a() {
        if (this.x == 0) {
            this.s.b(this.w, -9223372036854775807L, -9223372036854775807L);
        }
        try {
            kc3 b = this.b.b(this.x);
            jlb jlbVar = this.r;
            pg3 pg3Var = new pg3(jlbVar, b.e, jlbVar.open(b));
            while (!this.y) {
                try {
                    int b2 = this.s.a.b(pg3Var, i61.s);
                    boolean z = false;
                    i4h.q(b2 != 1);
                    if (b2 == 0) {
                        z = true;
                    }
                    if (!z) {
                        break;
                    }
                } finally {
                    this.x = pg3Var.d - this.b.e;
                    this.s.a();
                }
            }
        } finally {
            lpg.a(this.r);
        }
    }

    @Override // pn6
    public final void p() {
        this.y = true;
    }
}
