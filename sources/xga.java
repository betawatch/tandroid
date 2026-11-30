// default package

import android.view.View;
import android.widget.Toast;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xga implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dia b;

    public /* synthetic */ xga(dia diaVar, byte b) {
        this.a = b;
        this.b = diaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        dia diaVar = this.b;
        switch (b) {
            case 0:
                diaVar.Q0(true);
                break;
            case 1:
                diaVar.Z1.a(!r6.a.q, true);
                diaVar.W0();
                break;
            case 2:
                m8 m8Var = diaVar.E2;
                if (m8Var != null && m8Var.isShowing()) {
                    diaVar.E2.d(true);
                }
                diaVar.Q0(false);
                break;
            case 3:
                m8 m8Var2 = diaVar.E2;
                if (m8Var2 != null && m8Var2.isShowing()) {
                    diaVar.E2.d(true);
                }
                diaVar.Q0(true);
                break;
            case 4:
                String[] strArr = diaVar.j2;
                if (diaVar.P1.m() == 0) {
                    if (diaVar.i2 || strArr[0] != null) {
                        diaVar.dismiss();
                        PhotoViewer.r0().z(true, false);
                        if (strArr[0] != null || !diaVar.g2) {
                            diaVar.getContext();
                            diaVar.G0();
                            break;
                        } else {
                            diaVar.h2 = true;
                            Toast.makeText(diaVar.getContext(), xd6.M0(2131748525, null), 0).show();
                            break;
                        }
                    }
                }
                break;
            case 5:
                String[] strArr2 = diaVar.j2;
                if (diaVar.P1.m() == 0) {
                    if (diaVar.i2 || strArr2[0] != null) {
                        diaVar.dismiss();
                        if (strArr2[0] != null || !diaVar.g2) {
                            diaVar.getContext();
                            diaVar.G0();
                            break;
                        } else {
                            diaVar.h2 = true;
                            Toast.makeText(diaVar.getContext(), xd6.M0(2131748525, null), 0).show();
                            break;
                        }
                    }
                }
                break;
            default:
                String[] strArr3 = diaVar.j2;
                if (diaVar.P1.m() == 0) {
                    if (diaVar.i2 || strArr3[0] != null) {
                        diaVar.dismiss();
                        if (strArr3[0] != null || !diaVar.g2) {
                            diaVar.getContext();
                            diaVar.G0();
                            break;
                        } else {
                            diaVar.h2 = true;
                            Toast.makeText(diaVar.getContext(), xd6.M0(2131748525, null), 0).show();
                            break;
                        }
                    }
                }
                break;
        }
    }
}
