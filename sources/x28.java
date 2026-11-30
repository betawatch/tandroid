// default package

import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x28 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g48 b;

    public /* synthetic */ x28(g48 g48Var, byte b) {
        this.a = b;
        this.b = g48Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewGroup viewGroup;
        byte b = this.a;
        int i = 0;
        g48 g48Var = this.b;
        switch (b) {
            case 0:
                ViewGroup[] viewGroupArr = g48Var.a0;
                if (viewGroupArr == null || (viewGroup = viewGroupArr[0]) == null || viewGroup.getVisibility() != 0) {
                    return;
                }
                g48Var.Z[0].requestFocus();
                hl.F3(g48Var.Z[0]);
                return;
            case 1:
                g48Var.presentFragment(g48Var.i1, true);
                g48Var.i1 = null;
                return;
            case 2:
                EditTextBoldCursor[] editTextBoldCursorArr = g48Var.b0;
                if (editTextBoldCursorArr != null) {
                    g48Var.K1(editTextBoldCursorArr[0]);
                    return;
                }
                return;
            case 3:
                hl.F3(g48Var.Z[2]);
                return;
            case 4:
                g48Var.z1();
                return;
            case 5:
                break;
            default:
                g48Var.finishFragment();
                return;
        }
        while (i < g48Var.d0.getChildCount()) {
            View childAt = g48Var.d0.getChildAt(i);
            if (childAt instanceof f48) {
                g48Var.d0.removeView(childAt);
                i--;
            }
            i++;
        }
        g48Var.z1();
        g48Var.r1.clear();
        g48Var.q1.clear();
        g48Var.E.values.clear();
        g48Var.T1();
    }
}
