// default package

import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zsc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dtc b;

    public /* synthetic */ zsc(dtc dtcVar, byte b) {
        this.a = b;
        this.b = dtcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dtc dtcVar = this.b;
        switch (b) {
            case 0:
                fl1 fl1Var = dtcVar.a;
                if (fl1Var.getParent() instanceof View) {
                    ((View) fl1Var.getParent()).invalidate();
                    break;
                }
                break;
            default:
                dtcVar.p();
                break;
        }
    }
}
