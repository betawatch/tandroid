// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xlb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lmb b;

    public /* synthetic */ xlb(lmb lmbVar, byte b) {
        this.a = b;
        this.b = lmbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        lmb lmbVar = this.b;
        switch (b) {
            case 0:
                lmbVar.m1.f();
                break;
            case 1:
                lmbVar.m1.f();
                break;
            case 2:
                lmbVar.dismiss();
                l47.d0(lmbVar.a).i2(lmbVar.getContext(), lmbVar.L1, 1, lmbVar.E1, false, false);
                break;
            case 3:
                ep7.s1(lmbVar.a).I3("stickers", lmbVar.E1, 1, null);
                break;
            default:
                lmbVar.dismiss();
                l47.d0(lmbVar.a).i2(lmbVar.getContext(), lmbVar.L1, 1, lmbVar.E1, false, false);
                break;
        }
    }
}
