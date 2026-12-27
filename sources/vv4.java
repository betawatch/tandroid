// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class vv4 extends u2 {
    public final /* synthetic */ byte d = 1;
    public final Iterable e;

    public vv4(t06 t06Var, int i) {
        super(t06Var.size(), i);
        this.e = t06Var;
    }

    @Override // u2
    public final Object a(int i) {
        byte b = this.d;
        Iterable iterable = this.e;
        switch (b) {
            case 0:
                return ((wv4) iterable).a[i].iterator();
            default:
                return ((t06) iterable).get(i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vv4(wv4 wv4Var, int i) {
        super(i, 0);
        this.e = wv4Var;
    }
}
