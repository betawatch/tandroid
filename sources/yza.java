// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class yza implements d8f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c3b b;
    public final /* synthetic */ f35 c;

    public /* synthetic */ yza(c3b c3bVar, f35 f35Var, byte b) {
        this.a = b;
        this.b = c3bVar;
        this.c = f35Var;
    }

    @Override // d8f
    public final void a(Object obj) {
        byte b = this.a;
        f35 f35Var = this.c;
        c3b c3bVar = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                c3bVar.e2.setLoading(bool.booleanValue());
                if (f35Var != null) {
                    f35Var.A0(bool.booleanValue());
                    break;
                }
                break;
            default:
                c3bVar.e2.setLoading(bool.booleanValue());
                if (f35Var != null) {
                    f35Var.A0(bool.booleanValue());
                    break;
                }
                break;
        }
    }
}
