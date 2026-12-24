// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v7c implements kyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ String c;

    public /* synthetic */ v7c(boolean z, String str, byte b) {
        this.a = b;
        this.b = z;
        this.c = str;
    }

    @Override // kyc
    public final void a(Object obj) {
        byte b = this.a;
        String str = this.c;
        boolean z = this.b;
        xid xidVar = (xid) obj;
        switch (b) {
            case 0:
                if (xidVar != null && z && l8c.vm.add(str)) {
                    k8c k8cVar = l8c.I;
                    j8c i = k8cVar != null ? k8cVar.i(false) : null;
                    if (i != null && str.equals(i.o)) {
                        l8c.t1(true);
                        break;
                    }
                }
                break;
            default:
                if (xidVar != null && z && l8c.vm.add(str)) {
                    k8c k8cVar2 = l8c.I;
                    g8c g8cVar = k8cVar2 != null ? k8cVar2.m0 : null;
                    if (g8cVar != null && str.equals(g8cVar.c)) {
                        l8c.t1(true);
                        break;
                    }
                }
                break;
        }
    }
}
