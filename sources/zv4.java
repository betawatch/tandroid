// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class zv4 extends u2 {
    public final /* synthetic */ byte d = 0;
    public final Iterable e;

    public zv4(x06 x06Var, int i) {
        super(x06Var.size(), i);
        this.e = x06Var;
    }

    @Override // u2
    public final Object a(int i) {
        byte b = this.d;
        Iterable iterable = this.e;
        switch (b) {
            case 0:
                return ((aw4) iterable).a[i].iterator();
            default:
                return ((x06) iterable).get(i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zv4(aw4 aw4Var, int i) {
        super(i, 0);
        this.e = aw4Var;
    }
}
