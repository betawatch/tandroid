// default package

import android.view.View;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ze8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lg8 b;

    public /* synthetic */ ze8(lg8 lg8Var, byte b) {
        this.a = b;
        this.b = lg8Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        lg8 lg8Var = this.b;
        switch (b) {
            case 0:
                lg8Var.W0 = (byte) 2;
                lg8Var.O1();
                break;
            case 1:
                lg8Var.e1();
                break;
            case 2:
                lg8Var.W0 = (byte) 3;
                lg8Var.O1();
                break;
            case 3:
                lg8Var.W0 = (byte) 1;
                lg8Var.O1();
                break;
            case 4:
                lg8Var.W0 = (byte) 4;
                lg8Var.O1();
                break;
            case 5:
                if (lg8Var.getParentActivity().checkSelfPermission("android.permission.CAMERA") == 0) {
                    qc1 qc1Var = new qc1(0);
                    qc1Var.R = new kf8(lg8Var, (byte) 0);
                    lg8Var.presentFragment(qc1Var);
                    break;
                } else {
                    lg8Var.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 22);
                    break;
                }
            case 6:
                lg8Var.f = true;
                lg8Var.P.callOnClick();
                lg8Var.f = false;
                break;
            case 7:
                lg8Var.W0 = (byte) 0;
                lg8Var.O1();
                break;
            case 8:
                lg8Var.W0 = (byte) 4;
                lg8Var.O1();
                break;
            case 9:
                lg8Var.e1();
                break;
            case 10:
                lg8Var.B1();
                break;
            case 11:
                lg8Var.A1();
                break;
            case 12:
                lg8Var.N1();
                break;
            case 13:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(lg8Var.getParentActivity());
                String M0 = on6.M0(2131743752, null);
                ee eeVar = alertDialog$Builder.a;
                eeVar.V = M0;
                eeVar.X = on6.M0(2131743753, null);
                alertDialog$Builder.j(on6.M0(2131751557, null), new bf8(lg8Var, (byte) 5));
                alertDialog$Builder.g(on6.M0(2131752564, null), null);
                lg8Var.showDialog(eeVar);
                TextView textView = (TextView) eeVar.d(-1);
                if (textView != null) {
                    m7c.X(textView, j6c.k7, null);
                    break;
                }
                break;
            case 14:
                lg8Var.N1();
                break;
            case 15:
                lg8Var.D1();
                break;
            default:
                lg8Var.f = true;
                lg8Var.P.callOnClick();
                lg8Var.f = false;
                break;
        }
    }
}
