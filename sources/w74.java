// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class w74 extends y74 {
    public final gc1 c;
    public final /* synthetic */ a84 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w74(a84 a84Var, long j, gc1 gc1Var) {
        super(j);
        this.d = a84Var;
        this.c = gc1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c.C(this.d);
    }

    @Override // y74
    public final String toString() {
        return super.toString() + this.c;
    }
}
