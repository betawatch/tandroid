// default package

import android.view.ContextThemeWrapper;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class x20 extends ve1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ zu7 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x20(zu7 zu7Var, ContextThemeWrapper contextThemeWrapper, byte b) {
        super(contextThemeWrapper);
        this.b = b;
        this.c = zu7Var;
    }

    @Override // ve1
    public final void c(boolean z) {
        byte b = this.b;
        zu7 zu7Var = this.c;
        switch (b) {
            case 0:
                q30 q30Var = (q30) zu7Var;
                q30Var.updateColors();
                cj2 cj2Var = q30Var.D1;
                if (cj2Var != null) {
                    cj2Var.a(fp.w());
                    break;
                }
                break;
            default:
                PhotoViewer photoViewer = (PhotoViewer) zu7Var;
                c8 c8Var = photoViewer.G0;
                if (c8Var != null) {
                    c8Var.g(z);
                    photoViewer.G0.setSelectorColor(z ? 259241196 : 268435455);
                }
                doc docVar = photoViewer.G2;
                if (docVar != null) {
                    docVar.s0(fp.w() || photoViewer.r);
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
