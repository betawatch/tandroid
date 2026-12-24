// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ze1 implements kyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jvb b;

    public /* synthetic */ ze1(jvb jvbVar, byte b) {
        this.a = b;
        this.b = jvbVar;
    }

    @Override // kyc
    public final void a(Object obj) {
        byte b = this.a;
        jvb jvbVar = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                jvbVar.setPeriod(num.intValue());
                kyc kycVar = jvbVar.E1;
                if (kycVar != null) {
                    kycVar.a(num);
                    break;
                }
                break;
            default:
                kyc kycVar2 = jvbVar.F1;
                if (kycVar2 != null) {
                    kycVar2.a(num);
                    break;
                }
                break;
        }
    }
}
