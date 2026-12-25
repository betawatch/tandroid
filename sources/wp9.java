// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class wp9 {
    public iq9 a;
    public iq9 b;
    public el6 c;
    public ng4[] d;
    public boolean e;
    public short f;

    public final at4 a() {
        boolean z = false;
        rjf.a("Must set register function", this.a != null);
        rjf.a("Must set unregister function", this.b != null);
        rjf.a("Must set holder", this.c != null);
        cl6 cl6Var = this.c.b;
        rjf.i(cl6Var, "Key must not be null");
        return new at4(new std(this, this.c, this.d, this.e, this.f), new f5b(this, cl6Var, z, (byte) 11), (byte) 24);
    }
}
