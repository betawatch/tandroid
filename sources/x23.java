// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class x23 {
    public final w23 a;
    public long b;
    public boolean c;
    public final dd2 d = new dd2(this, (byte) 21);

    public x23(w23 w23Var) {
        this.a = w23Var;
    }

    public final void a(long j) {
        if (this.c && this.b == j) {
            return;
        }
        this.b = j;
        if (j <= 0) {
            b();
            return;
        }
        this.c = true;
        dd2 dd2Var = this.d;
        cn.r(dd2Var);
        cn.h3(dd2Var, 1000L);
    }

    public final void b() {
        this.c = false;
        cn.r(this.d);
    }
}
