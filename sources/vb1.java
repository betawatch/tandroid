// default package

import android.app.Activity;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarLayout;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class vb1 extends vy0 {
    public final ub1 h1;
    public final /* synthetic */ fr5[] i1;
    public final /* synthetic */ yb1 j1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vb1(Activity activity, fr5[] fr5VarArr, int i, yb1 yb1Var) {
        super(activity, false);
        this.i1 = fr5VarArr;
        this.j1 = yb1Var;
        fr5VarArr[0].setFragmentStack(new ArrayList());
        ub1 ub1Var = new ub1(this, i);
        this.h1 = ub1Var;
        ub1Var.E = true;
        ((ActionBarLayout) fr5VarArr[0]).b(-1, ub1Var);
        ((ActionBarLayout) fr5VarArr[0]).d0();
        ViewGroup view = fr5VarArr[0].getView();
        int i2 = this.s0;
        view.setPadding(i2, 0, i2, 0);
        ub1Var.O = yb1Var;
        if (yb1Var.c1() != null) {
            ub1Var.c.setText(yb1Var.c1());
        }
        this.b = fr5VarArr[0].getView();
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
        fr5[] fr5VarArr = this.i1;
        fr5 fr5Var = fr5VarArr[0];
        if (fr5Var == null || fr5Var.getFragmentStack().size() <= 1) {
            super.onBackPressed();
        } else {
            ((ActionBarLayout) fr5VarArr[0]).E();
        }
    }
}
