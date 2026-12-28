// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class w50 extends Exception {
    public final boolean a;
    public final dt4 b;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public w50(int i, int i2, int i3, int i4, dt4 dt4Var, boolean z, r20 r20Var) {
        super(r3.toString(), r20Var);
        StringBuilder p = du2.p("AudioTrack init failed 0 Config(", i, ", ", i2, ", ");
        du2.w(p, i3, ", ", i4, ") ");
        p.append(dt4Var);
        p.append(z ? " (recoverable)" : "");
        this.a = z;
        this.b = dt4Var;
    }
}
