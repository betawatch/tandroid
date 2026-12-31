// default package

import android.view.View;
import android.widget.Toast;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class wga implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bia b;

    public /* synthetic */ wga(bia biaVar, byte b) {
        this.a = b;
        this.b = biaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        bia biaVar = this.b;
        switch (b) {
            case 0:
                biaVar.L0(true);
                break;
            case 1:
                biaVar.Y1.a(!r6.a.q, true);
                biaVar.R0();
                break;
            case 2:
                o8 o8Var = biaVar.D2;
                if (o8Var != null && o8Var.isShowing()) {
                    biaVar.D2.d(true);
                }
                biaVar.L0(false);
                break;
            case 3:
                o8 o8Var2 = biaVar.D2;
                if (o8Var2 != null && o8Var2.isShowing()) {
                    biaVar.D2.d(true);
                }
                biaVar.L0(true);
                break;
            case 4:
                String[] strArr = biaVar.i2;
                if (biaVar.O1.m() == 0) {
                    if (biaVar.h2 || strArr[0] != null) {
                        biaVar.dismiss();
                        PhotoViewer.q0().A(true, false);
                        if (strArr[0] != null || !biaVar.f2) {
                            biaVar.getContext();
                            biaVar.A0();
                            break;
                        } else {
                            biaVar.g2 = true;
                            Toast.makeText(biaVar.getContext(), rf6.M0(2131748415, null), 0).show();
                            break;
                        }
                    }
                }
                break;
            case 5:
                String[] strArr2 = biaVar.i2;
                if (biaVar.O1.m() == 0) {
                    if (biaVar.h2 || strArr2[0] != null) {
                        biaVar.dismiss();
                        if (strArr2[0] != null || !biaVar.f2) {
                            biaVar.getContext();
                            biaVar.A0();
                            break;
                        } else {
                            biaVar.g2 = true;
                            Toast.makeText(biaVar.getContext(), rf6.M0(2131748415, null), 0).show();
                            break;
                        }
                    }
                }
                break;
            default:
                String[] strArr3 = biaVar.i2;
                if (biaVar.O1.m() == 0) {
                    if (biaVar.h2 || strArr3[0] != null) {
                        biaVar.dismiss();
                        if (strArr3[0] != null || !biaVar.f2) {
                            biaVar.getContext();
                            biaVar.A0();
                            break;
                        } else {
                            biaVar.g2 = true;
                            Toast.makeText(biaVar.getContext(), rf6.M0(2131748415, null), 0).show();
                            break;
                        }
                    }
                }
                break;
        }
    }
}
