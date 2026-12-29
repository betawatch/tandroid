// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class yye implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rze b;

    public /* synthetic */ yye(rze rzeVar, byte b) {
        this.a = b;
        this.b = rzeVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rze rzeVar = this.b;
        switch (b) {
            case 0:
                if (rzeVar.i()) {
                    rzeVar.j();
                    break;
                }
                break;
            default:
                hze hzeVar = rzeVar.N;
                hzeVar.I1(true);
                fze fzeVar = rzeVar.y;
                fzeVar.I1(true);
                rzeVar.Q.a(true, true);
                nm.a4(fzeVar);
                nm.a4(hzeVar);
                break;
        }
    }
}
