// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class vi2 implements ss9 {
    public final ss9 a;
    public final boolean b;
    public boolean c;
    public final /* synthetic */ wi2 d;

    public vi2(wi2 wi2Var, ss9 ss9Var, boolean z) {
        this.d = wi2Var;
        this.a = ss9Var;
        this.b = z;
    }

    @Override // ss9
    public final int a() {
        int a = this.a.a();
        if (this.d.s != Long.MIN_VALUE) {
            a |= 1;
        }
        return this.b ? (a & (-3)) | 4 : a;
    }

    @Override // ss9
    public final void e() {
        this.a.e();
    }

    @Override // ss9
    public final boolean j() {
        return !this.d.c() && this.a.j();
    }

    @Override // ss9
    public final int n(long j) {
        if (this.d.c()) {
            return -3;
        }
        return this.a.n(j);
    }

    @Override // ss9
    public final int o(nf3 nf3Var, d93 d93Var, int i) {
        wi2 wi2Var = this.d;
        if (wi2Var.c()) {
            return -3;
        }
        boolean z = wi2Var.x;
        ss9 ss9Var = this.a;
        if (z) {
            int o = ss9Var.o(nf3Var, d93Var, i);
            if (o != -5) {
                return o;
            }
            wi2.j(nf3Var, wi2Var.r, wi2Var.s);
            return -5;
        }
        if (this.c) {
            d93Var.setFlags(4);
            return -4;
        }
        long t = wi2Var.t();
        int o2 = ss9Var.o(nf3Var, d93Var, i);
        if (wi2Var.n != -9223372036854775807L && o2 != -3) {
            wi2Var.n = -9223372036854775807L;
        }
        if (o2 == -5) {
            wi2.j(nf3Var, wi2Var.r, wi2Var.s);
            return -5;
        }
        long j = wi2Var.s;
        if (j == Long.MIN_VALUE || ((o2 != -4 || d93Var.e < j) && !(o2 == -3 && t == Long.MIN_VALUE && !d93Var.d))) {
            return o2;
        }
        d93Var.clear();
        d93Var.setFlags(4);
        this.c = true;
        return -4;
    }
}
