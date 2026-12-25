// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class xe1 implements cxc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kub b;

    public /* synthetic */ xe1(kub kubVar, byte b) {
        this.a = b;
        this.b = kubVar;
    }

    @Override // cxc
    public final void a(Object obj) {
        byte b = this.a;
        kub kubVar = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                kubVar.setPeriod(num.intValue());
                cxc cxcVar = kubVar.E1;
                if (cxcVar != null) {
                    cxcVar.a(num);
                    break;
                }
                break;
            default:
                cxc cxcVar2 = kubVar.F1;
                if (cxcVar2 != null) {
                    cxcVar2.a(num);
                    break;
                }
                break;
        }
    }
}
