// default package

import android.view.ContextThemeWrapper;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class w20 extends ye1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ nv7 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w20(nv7 nv7Var, ContextThemeWrapper contextThemeWrapper, byte b) {
        super(contextThemeWrapper);
        this.b = b;
        this.c = nv7Var;
    }

    @Override // ye1
    public final void c(boolean z) {
        byte b = this.b;
        nv7 nv7Var = this.c;
        switch (b) {
            case 0:
                p30 p30Var = (p30) nv7Var;
                p30Var.updateColors();
                oj2 oj2Var = p30Var.D1;
                if (oj2Var != null) {
                    oj2Var.a(gp.w());
                    break;
                }
                break;
            default:
                PhotoViewer photoViewer = (PhotoViewer) nv7Var;
                c8 c8Var = photoViewer.G0;
                if (c8Var != null) {
                    c8Var.g(z);
                    photoViewer.G0.setSelectorColor(z ? 259241196 : 268435455);
                }
                tpc tpcVar = photoViewer.G2;
                if (tpcVar != null) {
                    tpcVar.s0(gp.w() || photoViewer.r);
                }
                oj2 oj2Var2 = photoViewer.x0;
                if (oj2Var2 != null) {
                    oj2Var2.a(gp.w());
                    break;
                }
                break;
        }
    }
}
