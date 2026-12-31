// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class x27 implements f37 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f37 b;

    public /* synthetic */ x27(f37 f37Var, byte b) {
        this.a = b;
        this.b = f37Var;
    }

    @Override // f37
    public final Object m(n17 n17Var, l07 l07Var, int i) {
        byte b = this.a;
        f37 f37Var = this.b;
        switch (b) {
            case 0:
                if (n17Var != null) {
                    throw new ClassCastException();
                }
                i37.e(null, l07Var, i, f37Var, new qi((Object) l07Var, i, (byte) 14));
                throw null;
            default:
                return i37.e(n17Var, l07Var, i, f37Var, new ug(n17Var, l07Var, i, (byte) 9));
        }
    }
}
