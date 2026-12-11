// default package

import android.view.View;
import android.widget.Toast;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class zka implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gma b;

    public /* synthetic */ zka(gma gmaVar, byte b) {
        this.a = b;
        this.b = gmaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        gma gmaVar = this.b;
        switch (b) {
            case 0:
                gmaVar.K0(true);
                break;
            case 1:
                gmaVar.V1.a(!r6.a.q, true);
                gmaVar.Q0();
                break;
            case 2:
                o8 o8Var = gmaVar.A2;
                if (o8Var != null && o8Var.isShowing()) {
                    gmaVar.A2.d(true);
                }
                gmaVar.K0(false);
                break;
            case 3:
                o8 o8Var2 = gmaVar.A2;
                if (o8Var2 != null && o8Var2.isShowing()) {
                    gmaVar.A2.d(true);
                }
                gmaVar.K0(true);
                break;
            case 4:
                String[] strArr = gmaVar.f2;
                if (gmaVar.L1.m() == 0) {
                    if (gmaVar.e2 || strArr[0] != null) {
                        gmaVar.dismiss();
                        PhotoViewer.r0().A(true, false);
                        if (strArr[0] != null || !gmaVar.c2) {
                            gmaVar.getContext();
                            gmaVar.A0();
                            break;
                        } else {
                            gmaVar.d2 = true;
                            Toast.makeText(gmaVar.getContext(), jh6.M0(2131748506, null), 0).show();
                            break;
                        }
                    }
                }
                break;
            case 5:
                String[] strArr2 = gmaVar.f2;
                if (gmaVar.L1.m() == 0) {
                    if (gmaVar.e2 || strArr2[0] != null) {
                        gmaVar.dismiss();
                        if (strArr2[0] != null || !gmaVar.c2) {
                            gmaVar.getContext();
                            gmaVar.A0();
                            break;
                        } else {
                            gmaVar.d2 = true;
                            Toast.makeText(gmaVar.getContext(), jh6.M0(2131748506, null), 0).show();
                            break;
                        }
                    }
                }
                break;
            default:
                String[] strArr3 = gmaVar.f2;
                if (gmaVar.L1.m() == 0) {
                    if (gmaVar.e2 || strArr3[0] != null) {
                        gmaVar.dismiss();
                        if (strArr3[0] != null || !gmaVar.c2) {
                            gmaVar.getContext();
                            gmaVar.A0();
                            break;
                        } else {
                            gmaVar.d2 = true;
                            Toast.makeText(gmaVar.getContext(), jh6.M0(2131748506, null), 0).show();
                            break;
                        }
                    }
                }
                break;
        }
    }
}
