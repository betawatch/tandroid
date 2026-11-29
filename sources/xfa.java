// default package

import android.view.View;
import android.widget.Toast;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xfa implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dha b;

    public /* synthetic */ xfa(dha dhaVar, byte b) {
        this.a = b;
        this.b = dhaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        dha dhaVar = this.b;
        switch (b) {
            case 0:
                dhaVar.Q0(true);
                break;
            case 1:
                dhaVar.Z1.a(!r6.a.q, true);
                dhaVar.W0();
                break;
            case 2:
                m8 m8Var = dhaVar.E2;
                if (m8Var != null && m8Var.isShowing()) {
                    dhaVar.E2.d(true);
                }
                dhaVar.Q0(false);
                break;
            case 3:
                m8 m8Var2 = dhaVar.E2;
                if (m8Var2 != null && m8Var2.isShowing()) {
                    dhaVar.E2.d(true);
                }
                dhaVar.Q0(true);
                break;
            case 4:
                String[] strArr = dhaVar.j2;
                if (dhaVar.P1.m() == 0) {
                    if (dhaVar.i2 || strArr[0] != null) {
                        dhaVar.dismiss();
                        PhotoViewer.r0().z(true, false);
                        if (strArr[0] != null || !dhaVar.g2) {
                            dhaVar.getContext();
                            dhaVar.G0();
                            break;
                        } else {
                            dhaVar.h2 = true;
                            Toast.makeText(dhaVar.getContext(), nd6.M0(2131748501, null), 0).show();
                            break;
                        }
                    }
                }
                break;
            case 5:
                String[] strArr2 = dhaVar.j2;
                if (dhaVar.P1.m() == 0) {
                    if (dhaVar.i2 || strArr2[0] != null) {
                        dhaVar.dismiss();
                        if (strArr2[0] != null || !dhaVar.g2) {
                            dhaVar.getContext();
                            dhaVar.G0();
                            break;
                        } else {
                            dhaVar.h2 = true;
                            Toast.makeText(dhaVar.getContext(), nd6.M0(2131748501, null), 0).show();
                            break;
                        }
                    }
                }
                break;
            default:
                String[] strArr3 = dhaVar.j2;
                if (dhaVar.P1.m() == 0) {
                    if (dhaVar.i2 || strArr3[0] != null) {
                        dhaVar.dismiss();
                        if (strArr3[0] != null || !dhaVar.g2) {
                            dhaVar.getContext();
                            dhaVar.G0();
                            break;
                        } else {
                            dhaVar.h2 = true;
                            Toast.makeText(dhaVar.getContext(), nd6.M0(2131748501, null), 0).show();
                            break;
                        }
                    }
                }
                break;
        }
    }
}
