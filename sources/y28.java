// default package

import android.view.View;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y28 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g48 b;

    public /* synthetic */ y28(g48 g48Var, byte b) {
        this.a = b;
        this.b = g48Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        g48 g48Var = this.b;
        switch (b) {
            case 0:
                g48Var.T0 = (byte) 2;
                g48Var.F1();
                break;
            case 1:
                g48Var.V0();
                break;
            case 2:
                g48Var.T0 = (byte) 3;
                g48Var.F1();
                break;
            case 3:
                g48Var.T0 = (byte) 1;
                g48Var.F1();
                break;
            case 4:
                g48Var.T0 = (byte) 4;
                g48Var.F1();
                break;
            case 5:
                if (g48Var.getParentActivity().checkSelfPermission("android.permission.CAMERA") == 0) {
                    na1 na1Var = new na1(0);
                    na1Var.O = new bj4(g48Var, (byte) 23);
                    g48Var.presentFragment(na1Var);
                    break;
                } else {
                    g48Var.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 22);
                    break;
                }
            case 6:
                g48Var.f = true;
                g48Var.M.callOnClick();
                g48Var.f = false;
                break;
            case 7:
                g48Var.T0 = (byte) 0;
                g48Var.F1();
                break;
            case 8:
                g48Var.T0 = (byte) 4;
                g48Var.F1();
                break;
            case 9:
                g48Var.V0();
                break;
            case 10:
                g48Var.s1();
                break;
            case 11:
                g48Var.r1();
                break;
            case 12:
                g48Var.E1();
                break;
            case 13:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(g48Var.getParentActivity());
                String M0 = xd6.M0(2131743877, null);
                id idVar = alertDialog$Builder.a;
                idVar.S = M0;
                idVar.U = xd6.M0(2131743878, null);
                alertDialog$Builder.j(xd6.M0(2131751555, null), new a38(g48Var, (byte) 5));
                alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                g48Var.showDialog(idVar);
                TextView textView = (TextView) idVar.c(-1);
                if (textView != null) {
                    vsb.X(textView, xrb.q7, null);
                    break;
                }
                break;
            case 14:
                g48Var.E1();
                break;
            case 15:
                g48Var.u1();
                break;
            default:
                g48Var.f = true;
                g48Var.M.callOnClick();
                g48Var.f = false;
                break;
        }
    }
}
