// default package

import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class wpf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ aqf b;

    public /* synthetic */ wpf(aqf aqfVar, byte b) {
        this.a = b;
        this.b = aqfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        aqf aqfVar = this.b;
        switch (b) {
            case 0:
                xh2 xh2Var = aqfVar.a;
                if (xh2Var.getParent() instanceof View) {
                    ((View) xh2Var.getParent()).invalidate();
                    break;
                }
                break;
            default:
                aqfVar.v();
                break;
        }
    }
}
