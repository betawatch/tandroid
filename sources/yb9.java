// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class yb9 {
    public kc9 a;
    public kc9 b;
    public y96 c;
    public da4[] d;
    public boolean e;
    public short f;

    public final do4 a() {
        hze.a("Must set register function", this.a != null);
        hze.a("Must set unregister function", this.b != null);
        hze.a("Must set holder", this.c != null);
        w96 w96Var = this.c.b;
        hze.i(w96Var, "Key must not be null");
        return new do4((Object) new had(this, this.c, this.d, this.e, this.f), (Object) new ufb(this, w96Var, (byte) 9), (byte) 22);
    }
}
