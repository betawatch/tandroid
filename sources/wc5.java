// default package

import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class wc5 implements ax7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ wc5(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object[] objArr) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                c cVar = (c) obj3;
                tc5 tc5Var = (tc5) obj2;
                Runnable[] runnableArr = (Runnable[]) obj;
                if (((int[]) obj4)[0] == 2 && cVar.C() >= tc5Var.c) {
                    runnableArr[0].run();
                    break;
                }
                break;
            default:
                ex7 ex7Var = (ex7) obj3;
                ax7[] ax7VarArr = (ax7[]) obj2;
                Runnable runnable = (Runnable) obj;
                if (((bb5) obj4).d() != null) {
                    ex7Var.n(ax7VarArr[0], ex7.k4);
                    runnable.run();
                    break;
                }
                break;
        }
    }
}
