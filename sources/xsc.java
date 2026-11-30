// default package

import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xsc implements et3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dtc b;

    public /* synthetic */ xsc(dtc dtcVar, byte b) {
        this.a = b;
        this.b = dtcVar;
    }

    @Override // et3
    public final void a(pta ptaVar, float f, float f2) {
        byte b = this.a;
        dtc dtcVar = this.b;
        switch (b) {
            case 0:
                dtcVar.C = f;
                dtcVar.a.invalidate();
                break;
            case 1:
                dtcVar.c0 = f;
                fl1 fl1Var = dtcVar.a;
                fl1Var.invalidate();
                if (fl1Var.getParent() instanceof View) {
                    ((View) fl1Var.getParent()).invalidate();
                    break;
                }
                break;
            default:
                dtcVar.a0 = f;
                fl1 fl1Var2 = dtcVar.a;
                fl1Var2.invalidate();
                if (fl1Var2.getParent() instanceof View) {
                    ((View) fl1Var2.getParent()).invalidate();
                    break;
                }
                break;
        }
    }
}
