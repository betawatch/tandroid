// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class vb4 extends xb4 {
    public final td1 c;
    public final /* synthetic */ zb4 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vb4(zb4 zb4Var, long j, td1 td1Var) {
        super(j);
        this.d = zb4Var;
        this.c = td1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c.C(this.d);
    }

    @Override // xb4
    public final String toString() {
        return super.toString() + this.c;
    }
}
