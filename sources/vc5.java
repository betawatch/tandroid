// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class vc5 implements rvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rvc b;

    public /* synthetic */ vc5(rvc rvcVar, byte b) {
        this.a = b;
        this.b = rvcVar;
    }

    @Override // rvc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        rvc rvcVar = this.b;
        switch (b) {
            case 0:
                rvcVar.a((pd5) obj, (String) obj2);
                break;
            default:
                rvcVar.a((Long) obj, (Boolean) obj2);
                break;
        }
    }
}
