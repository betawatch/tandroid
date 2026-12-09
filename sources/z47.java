// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class z47 implements h57 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h57 b;

    public /* synthetic */ z47(h57 h57Var, byte b) {
        this.a = b;
        this.b = h57Var;
    }

    @Override // h57
    public final Object n(q37 q37Var, p27 p27Var, int i) {
        byte b = this.a;
        h57 h57Var = this.b;
        switch (b) {
            case 0:
                if (q37Var != null) {
                    throw new ClassCastException();
                }
                k57.e(null, p27Var, i, h57Var, new qh((Object) p27Var, i, (byte) 14));
                throw null;
            default:
                return k57.e(q37Var, p27Var, i, h57Var, new wf(q37Var, p27Var, i, (byte) 9));
        }
    }
}
