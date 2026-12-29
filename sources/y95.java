// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class y95 implements nbf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nbf b;

    public /* synthetic */ y95(nbf nbfVar, byte b) {
        this.a = b;
        this.b = nbfVar;
    }

    @Override // nbf
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        nbf nbfVar = this.b;
        switch (b) {
            case 0:
                nbfVar.a((pa5) obj, (String) obj2);
                break;
            default:
                nbfVar.a((Long) obj, (Boolean) obj2);
                break;
        }
    }
}
