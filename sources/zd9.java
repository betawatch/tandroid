// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class zd9 {
    public le9 a;
    public le9 b;
    public eb6 c;
    public ha4[] d;
    public boolean e;
    public short f;

    public final ap4 a() {
        w1f.a("Must set register function", this.a != null);
        w1f.a("Must set unregister function", this.b != null);
        w1f.a("Must set holder", this.c != null);
        cb6 cb6Var = this.c.b;
        w1f.i(cb6Var, "Key must not be null");
        return new ap4((Object) new qcd(this, this.c, this.d, this.e, this.f), (Object) new whb(this, cb6Var, (byte) 9), (byte) 22);
    }
}
