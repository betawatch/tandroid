// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class xu4 extends u2 {
    public final /* synthetic */ byte d = 1;
    public final Iterable e;

    public xu4(uz5 uz5Var, int i) {
        super(uz5Var.size(), i);
        this.e = uz5Var;
    }

    @Override // u2
    public final Object a(int i) {
        byte b = this.d;
        Iterable iterable = this.e;
        switch (b) {
            case 0:
                return ((yu4) iterable).a[i].iterator();
            default:
                return ((uz5) iterable).get(i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xu4(yu4 yu4Var, int i) {
        super(i, 0);
        this.e = yu4Var;
    }
}
