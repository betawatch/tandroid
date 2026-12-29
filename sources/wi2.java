// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class wi2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xi2 b;

    public /* synthetic */ wi2(xi2 xi2Var, byte b) {
        this.a = b;
        this.b = xi2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xi2 xi2Var = this.b;
        switch (b) {
            case 0:
                xa xaVar = xi2Var.a;
                if (xaVar != null) {
                    xaVar.j3.O(true);
                    break;
                }
                break;
            default:
                xa xaVar2 = xi2Var.a;
                if (xaVar2 != null) {
                    xaVar2.j3.O(true);
                    break;
                }
                break;
        }
    }
}
