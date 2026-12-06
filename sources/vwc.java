// default package

import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class vwc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ axc b;

    public /* synthetic */ vwc(axc axcVar, byte b) {
        this.a = b;
        this.b = axcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        axc axcVar = this.b;
        switch (b) {
            case 0:
                km1 km1Var = axcVar.a;
                if (km1Var.getParent() instanceof View) {
                    ((View) km1Var.getParent()).invalidate();
                    break;
                }
                break;
            default:
                axcVar.p();
                break;
        }
    }
}
