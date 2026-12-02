// default package

import android.view.ContextThemeWrapper;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class z10 extends yd1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ kr7 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z10(kr7 kr7Var, ContextThemeWrapper contextThemeWrapper, byte b) {
        super(contextThemeWrapper);
        this.b = b;
        this.c = kr7Var;
    }

    @Override // yd1
    public final void c(boolean z) {
        byte b = this.b;
        kr7 kr7Var = this.c;
        switch (b) {
            case 0:
                s20 s20Var = (s20) kr7Var;
                s20Var.updateColors();
                gi2 gi2Var = s20Var.D1;
                if (gi2Var != null) {
                    gi2Var.a(fo.w());
                    break;
                }
                break;
            default:
                PhotoViewer photoViewer = (PhotoViewer) kr7Var;
                a8 a8Var = photoViewer.G0;
                if (a8Var != null) {
                    a8Var.f(z);
                    photoViewer.G0.setSelectorColor(z ? 259241196 : 268435455);
                }
                rkc rkcVar = photoViewer.G2;
                if (rkcVar != null) {
                    rkcVar.s0(fo.w() || photoViewer.r);
                }
                gi2 gi2Var2 = photoViewer.x0;
                if (gi2Var2 != null) {
                    gi2Var2.a(fo.w());
                    break;
                }
                break;
        }
    }
}
