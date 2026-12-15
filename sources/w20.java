// default package

import android.view.ContextThemeWrapper;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class w20 extends ye1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ov7 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w20(ov7 ov7Var, ContextThemeWrapper contextThemeWrapper, byte b) {
        super(contextThemeWrapper);
        this.b = b;
        this.c = ov7Var;
    }

    @Override // ye1
    public final void c(boolean z) {
        byte b = this.b;
        ov7 ov7Var = this.c;
        switch (b) {
            case 0:
                p30 p30Var = (p30) ov7Var;
                p30Var.updateColors();
                oj2 oj2Var = p30Var.D1;
                if (oj2Var != null) {
                    oj2Var.a(gp.w());
                    break;
                }
                break;
            default:
                PhotoViewer photoViewer = (PhotoViewer) ov7Var;
                c8 c8Var = photoViewer.G0;
                if (c8Var != null) {
                    c8Var.g(z);
                    photoViewer.G0.setSelectorColor(z ? 259241196 : 268435455);
                }
                vpc vpcVar = photoViewer.G2;
                if (vpcVar != null) {
                    vpcVar.s0(gp.w() || photoViewer.r);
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
