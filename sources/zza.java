// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class zza implements xkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d3b b;
    public final /* synthetic */ j15 c;

    public /* synthetic */ zza(d3b d3bVar, j15 j15Var, byte b) {
        this.a = b;
        this.b = d3bVar;
        this.c = j15Var;
    }

    @Override // xkc
    public final void a(Object obj) {
        byte b = this.a;
        j15 j15Var = this.c;
        d3b d3bVar = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                d3bVar.b2.setLoading(bool.booleanValue());
                if (j15Var != null) {
                    j15Var.A0(bool.booleanValue());
                    break;
                }
                break;
            default:
                d3bVar.b2.setLoading(bool.booleanValue());
                if (j15Var != null) {
                    j15Var.A0(bool.booleanValue());
                    break;
                }
                break;
        }
    }
}
