// default package

import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class wg5 implements m28 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ wg5(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object[] objArr) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                c cVar = (c) obj3;
                tg5 tg5Var = (tg5) obj2;
                Runnable[] runnableArr = (Runnable[]) obj;
                if (((int[]) obj4)[0] == 2 && cVar.C() >= tg5Var.c) {
                    runnableArr[0].run();
                    break;
                }
                break;
            default:
                q28 q28Var = (q28) obj3;
                m28[] m28VarArr = (m28[]) obj2;
                Runnable runnable = (Runnable) obj;
                if (((bf5) obj4).d() != null) {
                    q28Var.n(m28VarArr[0], q28.k4);
                    runnable.run();
                    break;
                }
                break;
        }
    }
}
