// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class vf9 implements ap7 {
    public final int a;
    public final nza b;
    public final of9 c;
    public tf9 d;
    public boolean e;

    public vf9(int i, long j) {
        this.a = i;
        nza nzaVar = new nza(i, 0L, false);
        this.b = nzaVar;
        nzaVar.p = j;
        of9 of9Var = new of9(i, j, new sj7(this, (byte) 28));
        of9Var.y = true;
        this.c = of9Var;
    }

    public final void a() {
        if (this.e) {
            return;
        }
        ep7.f(this.a).b(this, ep7.I3);
        this.b.a();
        this.c.o(false);
        this.e = true;
    }

    public final void b() {
        if (this.e) {
            ep7.f(this.a).n(this, ep7.I3);
            this.b.f();
            this.c.i();
            this.e = false;
        }
    }

    @Override // ap7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        tf9 tf9Var;
        if (i == ep7.I3 && objArr[1] == this.b && (tf9Var = this.d) != null) {
            tf9Var.run();
        }
    }
}
