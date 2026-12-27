// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zab implements qhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ geb b;
    public final /* synthetic */ g75 c;

    public /* synthetic */ zab(geb gebVar, g75 g75Var, byte b) {
        this.a = b;
        this.b = gebVar;
        this.c = g75Var;
    }

    @Override // qhe
    public final void a(Object obj) {
        byte b = this.a;
        g75 g75Var = this.c;
        geb gebVar = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                gebVar.e2.setLoading(bool.booleanValue());
                if (g75Var != null) {
                    g75Var.A0(bool.booleanValue());
                    break;
                }
                break;
            default:
                gebVar.e2.setLoading(bool.booleanValue());
                if (g75Var != null) {
                    g75Var.A0(bool.booleanValue());
                    break;
                }
                break;
        }
    }
}
