// default package

import android.view.ContextThemeWrapper;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class w20 extends ue1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ nu7 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w20(nu7 nu7Var, ContextThemeWrapper contextThemeWrapper, byte b) {
        super(contextThemeWrapper);
        this.b = b;
        this.c = nu7Var;
    }

    @Override // ue1
    public final void c(boolean z) {
        byte b = this.b;
        nu7 nu7Var = this.c;
        switch (b) {
            case 0:
                p30 p30Var = (p30) nu7Var;
                p30Var.updateColors();
                cj2 cj2Var = p30Var.D1;
                if (cj2Var != null) {
                    cj2Var.a(fp.w());
                    break;
                }
                break;
            default:
                PhotoViewer photoViewer = (PhotoViewer) nu7Var;
                c8 c8Var = photoViewer.G0;
                if (c8Var != null) {
                    c8Var.g(z);
                    photoViewer.G0.setSelectorColor(z ? 259241196 : 268435455);
                }
                tnc tncVar = photoViewer.G2;
                if (tncVar != null) {
                    tncVar.s0(fp.w() || photoViewer.r);
                }
                cj2 cj2Var2 = photoViewer.x0;
                if (cj2Var2 != null) {
                    cj2Var2.a(fp.w());
                    break;
                }
                break;
        }
    }
}
