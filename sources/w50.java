// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class w50 extends Exception {
    public final boolean a;
    public final et4 b;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public w50(int i, int i2, int i3, int i4, et4 et4Var, boolean z, r20 r20Var) {
        super(r3.toString(), r20Var);
        StringBuilder p = eu2.p("AudioTrack init failed 0 Config(", i, ", ", i2, ", ");
        eu2.w(p, i3, ", ", i4, ") ");
        p.append(et4Var);
        p.append(z ? " (recoverable)" : "");
        this.a = z;
        this.b = et4Var;
    }
}
