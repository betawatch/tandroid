// default package

import android.widget.FrameLayout;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yi6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ej6 b;

    public /* synthetic */ yi6(ej6 ej6Var, byte b) {
        this.a = b;
        this.b = ej6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        int i2 = 0;
        r4 = false;
        r4 = false;
        boolean z = false;
        ej6 ej6Var = this.b;
        switch (b) {
            case 0:
                ej6Var.o();
                break;
            case 1:
                ej6Var.postDelayed(new yi6(ej6Var, (byte) 2), 150L);
                yi6 yi6Var = ej6Var.T;
                ej6Var.removeCallbacks(yi6Var);
                ej6Var.postDelayed(yi6Var, 3000L);
                ej6Var.S = true;
                break;
            case 2:
                cj6 cj6Var = ej6Var.a;
                cj6Var.e = false;
                cj6Var.f[0].requestFocus();
                while (true) {
                    em2[] em2VarArr = cj6Var.f;
                    if (i >= em2VarArr.length) {
                        break;
                    } else {
                        em2VarArr[i].B(0.0f);
                        i++;
                    }
                }
            case 3:
                ej6Var.postDelayed(new yi6(ej6Var, (byte) 5), 150L);
                break;
            case 4:
                dj6 dj6Var = ej6Var.R;
                ej6Var.S = false;
                int i3 = 0;
                while (true) {
                    em2[] em2VarArr2 = ej6Var.a.f;
                    if (i3 >= em2VarArr2.length) {
                        if (dj6Var.getCurrentView() != ej6Var.e) {
                            dj6Var.showNext();
                            FrameLayout frameLayout = ej6Var.h;
                            if (ej6Var.f.getVisibility() != 0 && ej6Var.a0.G != 3 && !ej6Var.Q) {
                                z = true;
                            }
                            ol.U3(frameLayout, z, 1.0f, true, true);
                            break;
                        }
                    } else {
                        em2VarArr2[i3].B(0.0f);
                        i3++;
                    }
                }
                break;
            case 5:
                cj6 cj6Var2 = ej6Var.a;
                cj6Var2.e = false;
                cj6Var2.f[0].requestFocus();
                while (true) {
                    em2[] em2VarArr3 = cj6Var2.f;
                    if (i2 >= em2VarArr3.length) {
                        break;
                    } else {
                        em2VarArr3[i2].B(0.0f);
                        i2++;
                    }
                }
            case 6:
                ej6Var.p(true);
                break;
            case 7:
                ej6Var.q();
                break;
            default:
                n79 n79Var = ej6Var.x;
                n79Var.getAnimatedDrawable().J(0, false, false);
                n79Var.d();
                cj6 cj6Var3 = ej6Var.a;
                if (cj6Var3 != null && cj6Var3.f != null) {
                    cj6Var3.setText("");
                    cj6Var3.f[0].requestFocus();
                    break;
                }
                break;
        }
    }
}
