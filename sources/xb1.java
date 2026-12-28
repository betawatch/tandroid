// default package

import android.app.Activity;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarLayout;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class xb1 extends dz0 {
    public final wb1 k1;
    public final /* synthetic */ jr5[] l1;
    public final /* synthetic */ ac1 m1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xb1(Activity activity, jr5[] jr5VarArr, int i, ac1 ac1Var) {
        super(activity, false);
        this.l1 = jr5VarArr;
        this.m1 = ac1Var;
        jr5VarArr[0].setFragmentStack(new ArrayList());
        wb1 wb1Var = new wb1(this, i);
        this.k1 = wb1Var;
        wb1Var.H = true;
        ((ActionBarLayout) jr5VarArr[0]).b(-1, wb1Var);
        ((ActionBarLayout) jr5VarArr[0]).e0();
        ViewGroup view = jr5VarArr[0].getView();
        int i2 = this.v0;
        view.setPadding(i2, 0, i2, 0);
        wb1Var.R = ac1Var;
        if (ac1Var.B0() != null) {
            wb1Var.c.setText(ac1Var.B0());
        }
        this.b = jr5VarArr[0].getView();
        this.x0 = false;
        setOnDismissListener(new n1(this, (byte) 10));
    }

    @Override // dz0, android.app.Dialog, android.content.DialogInterface, zh0
    public final void dismiss() {
        super.dismiss();
        this.l1[0] = null;
        this.m1.onDismiss();
    }

    @Override // dz0, android.app.Dialog
    public final void onBackPressed() {
        jr5[] jr5VarArr = this.l1;
        jr5 jr5Var = jr5VarArr[0];
        if (jr5Var == null || jr5Var.getFragmentStack().size() <= 1) {
            super.onBackPressed();
        } else {
            ((ActionBarLayout) jr5VarArr[0]).F();
        }
    }

    @Override // dz0
    public final boolean z() {
        return false;
    }
}
