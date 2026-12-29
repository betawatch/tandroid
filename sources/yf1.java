// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class yf1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ag1 b;

    public /* synthetic */ yf1(ag1 ag1Var, byte b) {
        this.a = b;
        this.b = ag1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ag1 ag1Var = this.b;
        switch (b) {
            case 0:
                zf1 zf1Var = ag1Var.a;
                if (zf1Var != null) {
                    zf1Var.d.requestFocus();
                    nm.J3(ag1Var.a.d);
                    break;
                }
                break;
            default:
                ag1Var.h0();
                break;
        }
    }
}
