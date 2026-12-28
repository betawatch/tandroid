// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class xr4 extends u2 {
    public final /* synthetic */ byte d = 1;
    public final Iterable e;

    public xr4(dv5 dv5Var, int i) {
        super(dv5Var.size(), i);
        this.e = dv5Var;
    }

    @Override // u2
    public final Object a(int i) {
        byte b = this.d;
        Iterable iterable = this.e;
        switch (b) {
            case 0:
                return ((yr4) iterable).a[i].iterator();
            default:
                return ((dv5) iterable).get(i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xr4(yr4 yr4Var, int i) {
        super(i, 0);
        this.e = yr4Var;
    }
}
