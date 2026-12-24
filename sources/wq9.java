// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class wq9 {
    public ir9 a;
    public ir9 b;
    public gl6 c;
    public pg4[] d;
    public boolean e;
    public short f;

    public final ct4 a() {
        boolean z = false;
        zkf.a("Must set register function", this.a != null);
        zkf.a("Must set unregister function", this.b != null);
        zkf.a("Must set holder", this.c != null);
        el6 el6Var = this.c.b;
        zkf.i(el6Var, "Key must not be null");
        return new ct4(new bvd(this, this.c, this.d, this.e, this.f), new e6b(this, el6Var, z, (byte) 11), (byte) 24);
    }
}
