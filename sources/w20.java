// default package

import android.view.ContextThemeWrapper;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class w20 extends ye1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ kv7 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w20(kv7 kv7Var, ContextThemeWrapper contextThemeWrapper, byte b) {
        super(contextThemeWrapper);
        this.b = b;
        this.c = kv7Var;
    }

    @Override // ye1
    public final void c(boolean z) {
        byte b = this.b;
        kv7 kv7Var = this.c;
        switch (b) {
            case 0:
                p30 p30Var = (p30) kv7Var;
                p30Var.updateColors();
                oj2 oj2Var = p30Var.D1;
                if (oj2Var != null) {
                    oj2Var.a(gp.w());
                    break;
                }
                break;
            default:
                PhotoViewer photoViewer = (PhotoViewer) kv7Var;
                c8 c8Var = photoViewer.G0;
                if (c8Var != null) {
                    c8Var.g(z);
                    photoViewer.G0.setSelectorColor(z ? 259241196 : 268435455);
                }
                mpc mpcVar = photoViewer.G2;
                if (mpcVar != null) {
                    mpcVar.s0(gp.w() || photoViewer.r);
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
