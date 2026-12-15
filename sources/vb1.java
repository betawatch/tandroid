// default package

import android.app.Activity;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarLayout;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class vb1 extends vy0 {
    public final ub1 h1;
    public final /* synthetic */ dr5[] i1;
    public final /* synthetic */ yb1 j1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vb1(Activity activity, dr5[] dr5VarArr, int i, yb1 yb1Var) {
        super(activity, false);
        this.i1 = dr5VarArr;
        this.j1 = yb1Var;
        dr5VarArr[0].setFragmentStack(new ArrayList());
        ub1 ub1Var = new ub1(this, i);
        this.h1 = ub1Var;
        ub1Var.E = true;
        ((ActionBarLayout) dr5VarArr[0]).b(-1, ub1Var);
        ((ActionBarLayout) dr5VarArr[0]).d0();
        ViewGroup view = dr5VarArr[0].getView();
        int i2 = this.s0;
        view.setPadding(i2, 0, i2, 0);
        ub1Var.O = yb1Var;
        if (yb1Var.c1() != null) {
            ub1Var.c.setText(yb1Var.c1());
        }
        this.b = dr5VarArr[0].getView();
        this.u0 = false;
        setOnDismissListener(new o1(this, (byte) 10));
    }

    @Override // vy0
    public final boolean A() {
        return false;
    }

    @Override // vy0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        super.dismiss();
        this.i1[0] = null;
        this.j1.onDismiss();
    }

    @Override // vy0, android.app.Dialog
    public final void onBackPressed() {
        dr5[] dr5VarArr = this.i1;
        dr5 dr5Var = dr5VarArr[0];
        if (dr5Var == null || dr5Var.getFragmentStack().size() <= 1) {
            super.onBackPressed();
        } else {
            ((ActionBarLayout) dr5VarArr[0]).F();
        }
    }
}
