// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class yr4 extends u2 {
    public final /* synthetic */ byte d = 1;
    public final Iterable e;

    public yr4(fv5 fv5Var, int i) {
        super(fv5Var.size(), i);
        this.e = fv5Var;
    }

    @Override // u2
    public final Object a(int i) {
        byte b = this.d;
        Iterable iterable = this.e;
        switch (b) {
            case 0:
                return ((zr4) iterable).a[i].iterator();
            default:
                return ((fv5) iterable).get(i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yr4(zr4 zr4Var, int i) {
        super(i, 0);
        this.e = zr4Var;
    }
}
