// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class vc9 {
    public hd9 a;
    public hd9 b;
    public ga6 c;
    public l94[] d;
    public boolean e;
    public short f;

    public final wn4 a() {
        boolean z = false;
        r0f.a("Must set register function", this.a != null);
        r0f.a("Must set unregister function", this.b != null);
        r0f.a("Must set holder", this.c != null);
        ea6 ea6Var = this.c.b;
        r0f.i(ea6Var, "Key must not be null");
        return new wn4((Object) new nbd(this, this.c, this.d, this.e, this.f), (Object) new gbb(this, ea6Var, z, (byte) 10), (byte) 23);
    }
}
