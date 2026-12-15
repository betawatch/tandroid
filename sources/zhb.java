// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zhb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fib b;

    public /* synthetic */ zhb(fib fibVar, byte b) {
        this.a = b;
        this.b = fibVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fib fibVar = this.b;
        switch (b) {
            case 0:
                fibVar.b();
                break;
            case 1:
                bm.f3(new zhb(fibVar, (byte) 0));
                break;
            case 2:
                fibVar.dismiss();
                break;
            default:
                kq9 kq9Var = fibVar.I;
                if (kq9Var != null) {
                    kq9Var.a(null);
                    fibVar.I = null;
                }
                fibVar.dismiss();
                break;
        }
    }
}
