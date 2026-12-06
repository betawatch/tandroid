// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class w40 extends Exception {
    public final boolean a;
    public final or4 b;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public w40(int i, int i2, int i3, int i4, or4 or4Var, boolean z, t10 t10Var) {
        super(r3.toString(), t10Var);
        StringBuilder o = gu2.o("AudioTrack init failed 0 Config(", i, ", ", i2, ", ");
        gu2.v(o, i3, ", ", i4, ") ");
        o.append(or4Var);
        o.append(z ? " (recoverable)" : "");
        this.a = z;
        this.b = or4Var;
    }
}
