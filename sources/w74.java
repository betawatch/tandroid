// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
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
