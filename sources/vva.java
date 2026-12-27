// default package

import android.view.View;
import android.widget.Toast;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vva implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bxa b;

    public /* synthetic */ vva(bxa bxaVar, byte b) {
        this.a = b;
        this.b = bxaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        bxa bxaVar = this.b;
        switch (b) {
            case 0:
                bxaVar.L0(true);
                break;
            case 1:
                bxaVar.Y1.a(!r6.a.q, true);
                bxaVar.R0();
                break;
            case 2:
                o8 o8Var = bxaVar.D2;
                if (o8Var != null && o8Var.isShowing()) {
                    bxaVar.D2.d(true);
                }
                bxaVar.L0(false);
                break;
            case 3:
                o8 o8Var2 = bxaVar.D2;
                if (o8Var2 != null && o8Var2.isShowing()) {
                    bxaVar.D2.d(true);
                }
                bxaVar.L0(true);
                break;
            case 4:
                String[] strArr = bxaVar.i2;
                if (bxaVar.O1.m() == 0) {
                    if (bxaVar.h2 || strArr[0] != null) {
                        bxaVar.dismiss();
                        PhotoViewer.s0().B(true, false);
                        if (strArr[0] != null || !bxaVar.f2) {
                            bxaVar.getContext();
                            bxaVar.B0();
                            break;
                        } else {
                            bxaVar.g2 = true;
                            Toast.makeText(bxaVar.getContext(), qo6.M0(2131748418, null), 0).show();
                            break;
                        }
                    }
                }
                break;
            case 5:
                String[] strArr2 = bxaVar.i2;
                if (bxaVar.O1.m() == 0) {
                    if (bxaVar.h2 || strArr2[0] != null) {
                        bxaVar.dismiss();
                        if (strArr2[0] != null || !bxaVar.f2) {
                            bxaVar.getContext();
                            bxaVar.B0();
                            break;
                        } else {
                            bxaVar.g2 = true;
                            Toast.makeText(bxaVar.getContext(), qo6.M0(2131748418, null), 0).show();
                            break;
                        }
                    }
                }
                break;
            default:
                String[] strArr3 = bxaVar.i2;
                if (bxaVar.O1.m() == 0) {
                    if (bxaVar.h2 || strArr3[0] != null) {
                        bxaVar.dismiss();
                        if (strArr3[0] != null || !bxaVar.f2) {
                            bxaVar.getContext();
                            bxaVar.B0();
                            break;
                        } else {
                            bxaVar.g2 = true;
                            Toast.makeText(bxaVar.getContext(), qo6.M0(2131748418, null), 0).show();
                            break;
                        }
                    }
                }
                break;
        }
    }
}
