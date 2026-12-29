// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class vg1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kh1 b;

    public /* synthetic */ vg1(kh1 kh1Var, byte b) {
        this.a = b;
        this.b = kh1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kh1 kh1Var = this.b;
        switch (b) {
            case 0:
                kh1Var.i1(false);
                kh1Var.I.f();
                break;
            case 1:
                kh1Var.L0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                kh1Var.q1();
                kh1Var.M0 = null;
                break;
            default:
                kh1Var.h1();
                break;
        }
    }
}
