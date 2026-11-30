// default package

import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z28 implements View.OnTouchListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g48 b;

    public /* synthetic */ z28(g48 g48Var, byte b) {
        this.a = b;
        this.b = g48Var;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        byte b = this.a;
        byte b2 = 2;
        byte b3 = 3;
        g48 g48Var = this.b;
        switch (b) {
            case 0:
                if (g48Var.getParentActivity() != null) {
                    if (motionEvent.getAction() == 1) {
                        vy2 vy2Var = new vy2(null, false);
                        vy2Var.r = new yo6(g48Var, view, (byte) 14);
                        g48Var.presentFragment(vy2Var);
                    }
                    break;
                }
                break;
            case 1:
                if (g48Var.getParentActivity() != null) {
                    if (motionEvent.getAction() == 1) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(g48Var.getParentActivity());
                        String M0 = xd6.M0(2131747185, null);
                        id idVar = alertDialog$Builder.a;
                        idVar.S = M0;
                        alertDialog$Builder.e(new CharSequence[]{xd6.M0(2131747227, null), xd6.M0(2131747288, null)}, new r20(g48Var, b3));
                        alertDialog$Builder.j(xd6.M0(2131752562, null), null);
                        g48Var.showDialog(idVar);
                    }
                    break;
                }
                break;
            case 2:
                if (g48Var.getParentActivity() != null) {
                    if (motionEvent.getAction() == 1) {
                        vy2 vy2Var2 = new vy2(null, false);
                        vy2Var2.r = new a38(g48Var, b2);
                        g48Var.presentFragment(vy2Var2);
                    }
                    break;
                }
                break;
            default:
                if (g48Var.getParentActivity() != null) {
                    if (motionEvent.getAction() == 1) {
                        vy2 vy2Var3 = new vy2(null, false);
                        vy2Var3.r = new a38(g48Var, b3);
                        g48Var.presentFragment(vy2Var3);
                    }
                    break;
                }
                break;
        }
        return true;
    }
}
