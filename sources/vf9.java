// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class vf9 {
    public hg9 a;
    public hg9 b;
    public jc6 c;
    public ab4[] d;
    public boolean e;
    public short f;

    public final cq4 a() {
        n4f.a("Must set register function", this.a != null);
        n4f.a("Must set unregister function", this.b != null);
        n4f.a("Must set holder", this.c != null);
        hc6 hc6Var = this.c.b;
        n4f.i(hc6Var, "Key must not be null");
        return new cq4((Object) new efd(this, this.c, this.d, this.e, this.f), (Object) new wqb(this, hc6Var, (byte) 7), (byte) 22);
    }
}
