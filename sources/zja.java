// default package

import android.view.View;
import android.widget.Toast;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zja implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fla b;

    public /* synthetic */ zja(fla flaVar, byte b) {
        this.a = b;
        this.b = flaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        fla flaVar = this.b;
        switch (b) {
            case 0:
                flaVar.K0(true);
                break;
            case 1:
                flaVar.V1.a(!r6.a.q, true);
                flaVar.Q0();
                break;
            case 2:
                n8 n8Var = flaVar.A2;
                if (n8Var != null && n8Var.isShowing()) {
                    flaVar.A2.d(true);
                }
                flaVar.K0(false);
                break;
            case 3:
                n8 n8Var2 = flaVar.A2;
                if (n8Var2 != null && n8Var2.isShowing()) {
                    flaVar.A2.d(true);
                }
                flaVar.K0(true);
                break;
            case 4:
                String[] strArr = flaVar.f2;
                if (flaVar.L1.m() == 0) {
                    if (flaVar.e2 || strArr[0] != null) {
                        flaVar.dismiss();
                        PhotoViewer.r0().B(true, false);
                        if (strArr[0] != null || !flaVar.c2) {
                            flaVar.getContext();
                            flaVar.A0();
                            break;
                        } else {
                            flaVar.d2 = true;
                            Toast.makeText(flaVar.getContext(), ag6.M0(2131748522, null), 0).show();
                            break;
                        }
                    }
                }
                break;
            case 5:
                String[] strArr2 = flaVar.f2;
                if (flaVar.L1.m() == 0) {
                    if (flaVar.e2 || strArr2[0] != null) {
                        flaVar.dismiss();
                        if (strArr2[0] != null || !flaVar.c2) {
                            flaVar.getContext();
                            flaVar.A0();
                            break;
                        } else {
                            flaVar.d2 = true;
                            Toast.makeText(flaVar.getContext(), ag6.M0(2131748522, null), 0).show();
                            break;
                        }
                    }
                }
                break;
            default:
                String[] strArr3 = flaVar.f2;
                if (flaVar.L1.m() == 0) {
                    if (flaVar.e2 || strArr3[0] != null) {
                        flaVar.dismiss();
                        if (strArr3[0] != null || !flaVar.c2) {
                            flaVar.getContext();
                            flaVar.A0();
                            break;
                        } else {
                            flaVar.d2 = true;
                            Toast.makeText(flaVar.getContext(), ag6.M0(2131748522, null), 0).show();
                            break;
                        }
                    }
                }
                break;
        }
    }
}
