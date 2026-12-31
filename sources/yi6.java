// default package

import android.widget.FrameLayout;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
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
                yi6 yi6Var = ej6Var.W;
                ej6Var.removeCallbacks(yi6Var);
                ej6Var.postDelayed(yi6Var, 3000L);
                ej6Var.V = true;
                break;
            case 2:
                cj6 cj6Var = ej6Var.a;
                cj6Var.e = false;
                cj6Var.f[0].requestFocus();
                while (true) {
                    vk2[] vk2VarArr = cj6Var.f;
                    if (i >= vk2VarArr.length) {
                        break;
                    } else {
                        vk2VarArr[i].B(0.0f);
                        i++;
                    }
                }
            case 3:
                ej6Var.postDelayed(new yi6(ej6Var, (byte) 5), 150L);
                break;
            case 4:
                dj6 dj6Var = ej6Var.U;
                ej6Var.V = false;
                int i3 = 0;
                while (true) {
                    vk2[] vk2VarArr2 = ej6Var.a.f;
                    if (i3 >= vk2VarArr2.length) {
                        if (dj6Var.getCurrentView() != ej6Var.e) {
                            dj6Var.showNext();
                            FrameLayout frameLayout = ej6Var.h;
                            if (ej6Var.f.getVisibility() != 0 && ej6Var.d0.J != 3 && !ej6Var.T) {
                                z = true;
                            }
                            pm.Y3(frameLayout, z, 1.0f, true, true);
                            break;
                        }
                    } else {
                        vk2VarArr2[i3].B(0.0f);
                        i3++;
                    }
                }
                break;
            case 5:
                cj6 cj6Var2 = ej6Var.a;
                cj6Var2.e = false;
                cj6Var2.f[0].requestFocus();
                while (true) {
                    vk2[] vk2VarArr3 = cj6Var2.f;
                    if (i2 >= vk2VarArr3.length) {
                        break;
                    } else {
                        vk2VarArr3[i2].B(0.0f);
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
                d79 d79Var = ej6Var.x;
                d79Var.getAnimatedDrawable().J(0, false, false);
                d79Var.d();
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
