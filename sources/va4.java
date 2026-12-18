// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class va4 extends xa4 {
    public final ad1 c;
    public final /* synthetic */ za4 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public va4(za4 za4Var, long j, ad1 ad1Var) {
        super(j);
        this.d = za4Var;
        this.c = ad1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c.C(this.d);
    }

    @Override // xa4
    public final String toString() {
        return super.toString() + this.c;
    }
}
