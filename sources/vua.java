// default package

import android.view.View;
import android.widget.Toast;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vua implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bwa b;

    public /* synthetic */ vua(bwa bwaVar, byte b) {
        this.a = b;
        this.b = bwaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        bwa bwaVar = this.b;
        switch (b) {
            case 0:
                bwaVar.L0(true);
                break;
            case 1:
                bwaVar.Y1.a(!r6.a.q, true);
                bwaVar.R0();
                break;
            case 2:
                o8 o8Var = bwaVar.D2;
                if (o8Var != null && o8Var.isShowing()) {
                    bwaVar.D2.d(true);
                }
                bwaVar.L0(false);
                break;
            case 3:
                o8 o8Var2 = bwaVar.D2;
                if (o8Var2 != null && o8Var2.isShowing()) {
                    bwaVar.D2.d(true);
                }
                bwaVar.L0(true);
                break;
            case 4:
                String[] strArr = bwaVar.i2;
                if (bwaVar.O1.m() == 0) {
                    if (bwaVar.h2 || strArr[0] != null) {
                        bwaVar.dismiss();
                        PhotoViewer.s0().B(true, false);
                        if (strArr[0] != null || !bwaVar.f2) {
                            bwaVar.getContext();
                            bwaVar.B0();
                            break;
                        } else {
                            bwaVar.g2 = true;
                            Toast.makeText(bwaVar.getContext(), oo6.M0(2131748418, null), 0).show();
                            break;
                        }
                    }
                }
                break;
            case 5:
                String[] strArr2 = bwaVar.i2;
                if (bwaVar.O1.m() == 0) {
                    if (bwaVar.h2 || strArr2[0] != null) {
                        bwaVar.dismiss();
                        if (strArr2[0] != null || !bwaVar.f2) {
                            bwaVar.getContext();
                            bwaVar.B0();
                            break;
                        } else {
                            bwaVar.g2 = true;
                            Toast.makeText(bwaVar.getContext(), oo6.M0(2131748418, null), 0).show();
                            break;
                        }
                    }
                }
                break;
            default:
                String[] strArr3 = bwaVar.i2;
                if (bwaVar.O1.m() == 0) {
                    if (bwaVar.h2 || strArr3[0] != null) {
                        bwaVar.dismiss();
                        if (strArr3[0] != null || !bwaVar.f2) {
                            bwaVar.getContext();
                            bwaVar.B0();
                            break;
                        } else {
                            bwaVar.g2 = true;
                            Toast.makeText(bwaVar.getContext(), oo6.M0(2131748418, null), 0).show();
                            break;
                        }
                    }
                }
                break;
        }
    }
}
