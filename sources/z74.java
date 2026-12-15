// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class z74 extends b84 {
    public final jc1 c;
    public final /* synthetic */ d84 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z74(d84 d84Var, long j, jc1 jc1Var) {
        super(j);
        this.d = d84Var;
        this.c = jc1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c.C(this.d);
    }

    @Override // b84
    public final String toString() {
        return super.toString() + this.c;
    }
}
