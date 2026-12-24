// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wwc implements kyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bxc b;

    public /* synthetic */ wwc(bxc bxcVar, byte b) {
        this.a = b;
        this.b = bxcVar;
    }

    @Override // kyc
    public final void a(Object obj) {
        byte b = this.a;
        bxc bxcVar = this.b;
        switch (b) {
            case 0:
                ((Boolean) obj).getClass();
                bxcVar.dismiss();
                break;
            default:
                bxcVar.h2 = (String) obj;
                l3b l3bVar = bxcVar.o2;
                cn.r(l3bVar);
                cn.h3(l3bVar, 350L);
                break;
        }
    }
}
