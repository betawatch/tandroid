// default package

import android.view.View;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class v4d extends fmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x4d b;

    public /* synthetic */ v4d(x4d x4dVar, byte b) {
        this.a = b;
        this.b = x4dVar;
    }

    @Override // emc
    public final void c() {
        View view;
        byte b = this.a;
        x4d x4dVar = this.b;
        switch (b) {
            case 0:
                if (x4dVar.o && (view = x4dVar.g) != null) {
                    view.setTranslationY(0.0f);
                    x4dVar.d.setTranslationY(0.0f);
                }
                x4dVar.d.setVisibility(8);
                x4dVar.d.setTransitioning(false);
                x4dVar.s = null;
                nz6 nz6Var = x4dVar.k;
                if (nz6Var != null) {
                    nz6Var.s(x4dVar.j);
                    x4dVar.j = null;
                    x4dVar.k = null;
                }
                ActionBarOverlayLayout actionBarOverlayLayout = x4dVar.c;
                if (actionBarOverlayLayout != null) {
                    WeakHashMap weakHashMap = lkc.a;
                    bkc.c(actionBarOverlayLayout);
                    break;
                }
                break;
            default:
                x4dVar.s = null;
                x4dVar.d.requestLayout();
                break;
        }
    }
}
