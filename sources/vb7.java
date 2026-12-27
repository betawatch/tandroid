// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class vb7 implements dc7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dc7 b;

    public /* synthetic */ vb7(dc7 dc7Var, byte b) {
        this.a = b;
        this.b = dc7Var;
    }

    @Override // dc7
    public final Object m(ma7 ma7Var, l97 l97Var, int i) {
        byte b = this.a;
        dc7 dc7Var = this.b;
        switch (b) {
            case 0:
                if (ma7Var != null) {
                    throw new ClassCastException();
                }
                gc7.e(null, l97Var, i, dc7Var, new qi((Object) l97Var, i, (byte) 14));
                throw null;
            default:
                return gc7.e(ma7Var, l97Var, i, dc7Var, new wg(ma7Var, l97Var, i, (byte) 9));
        }
    }
}
