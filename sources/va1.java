// default package

import android.app.Activity;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarLayout;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class va1 extends yx0 {
    public final ua1 h1;
    public final /* synthetic */ wn5[] i1;
    public final /* synthetic */ ya1 j1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public va1(Activity activity, wn5[] wn5VarArr, int i, ya1 ya1Var) {
        super(activity, false);
        this.i1 = wn5VarArr;
        this.j1 = ya1Var;
        wn5VarArr[0].setFragmentStack(new ArrayList());
        ua1 ua1Var = new ua1(this, i);
        this.h1 = ua1Var;
        ua1Var.E = true;
        ((ActionBarLayout) wn5VarArr[0]).b(-1, ua1Var);
        ((ActionBarLayout) wn5VarArr[0]).e0();
        ViewGroup view = wn5VarArr[0].getView();
        int i2 = this.s0;
        view.setPadding(i2, 0, i2, 0);
        ua1Var.O = ya1Var;
        if (ya1Var.V() != null) {
            ua1Var.c.setText(ya1Var.V());
        }
        this.b = wn5VarArr[0].getView();
        this.u0 = false;
        setOnDismissListener(new o1(this, (byte) 10));
    }

    @Override // yx0
    public final boolean A() {
        return false;
    }

    @Override // yx0, android.app.Dialog, android.content.DialogInterface, kg0
    public final void dismiss() {
        super.dismiss();
        this.i1[0] = null;
        this.j1.onDismiss();
    }

    @Override // yx0, android.app.Dialog
    public final void onBackPressed() {
        wn5[] wn5VarArr = this.i1;
        wn5 wn5Var = wn5VarArr[0];
        if (wn5Var == null || wn5Var.getFragmentStack().size() <= 1) {
            super.onBackPressed();
        } else {
            ((ActionBarLayout) wn5VarArr[0]).G();
        }
    }
}
