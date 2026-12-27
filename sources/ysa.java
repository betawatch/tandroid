// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ysa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jta b;

    public /* synthetic */ ysa(jta jtaVar, byte b) {
        this.a = b;
        this.b = jtaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jta jtaVar = this.b;
        switch (b) {
            case 0:
                jtaVar.k0();
                break;
            case 1:
                f31.u(jtaVar.getParentActivity(), oo6.M0(2131752077, null));
                break;
            default:
                jtaVar.c.j3.O(true);
                break;
        }
    }
}
