// default package

import android.widget.FrameLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zr6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hs6 b;

    public /* synthetic */ zr6(hs6 hs6Var, byte b) {
        this.a = b;
        this.b = hs6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        int i2 = 0;
        r4 = false;
        r4 = false;
        boolean z = false;
        hs6 hs6Var = this.b;
        switch (b) {
            case 0:
                hs6Var.o();
                break;
            case 1:
                hs6Var.postDelayed(new zr6(hs6Var, (byte) 2), 150L);
                zr6 zr6Var = hs6Var.W;
                hs6Var.removeCallbacks(zr6Var);
                hs6Var.postDelayed(zr6Var, 3000L);
                hs6Var.V = true;
                break;
            case 2:
                es6 es6Var = hs6Var.a;
                es6Var.e = false;
                es6Var.f[0].requestFocus();
                while (true) {
                    vo2[] vo2VarArr = es6Var.f;
                    if (i >= vo2VarArr.length) {
                        break;
                    } else {
                        vo2VarArr[i].B(0.0f);
                        i++;
                    }
                }
            case 3:
                hs6Var.postDelayed(new zr6(hs6Var, (byte) 5), 150L);
                break;
            case 4:
                fs6 fs6Var = hs6Var.U;
                hs6Var.V = false;
                int i3 = 0;
                while (true) {
                    vo2[] vo2VarArr2 = hs6Var.a.f;
                    if (i3 >= vo2VarArr2.length) {
                        if (fs6Var.getCurrentView() != hs6Var.e) {
                            fs6Var.showNext();
                            FrameLayout frameLayout = hs6Var.h;
                            if (hs6Var.f.getVisibility() != 0 && hs6Var.d0.J != 3 && !hs6Var.T) {
                                z = true;
                            }
                            an.Y3(frameLayout, z, 1.0f, true, true);
                            break;
                        }
                    } else {
                        vo2VarArr2[i3].B(0.0f);
                        i3++;
                    }
                }
                break;
            case 5:
                es6 es6Var2 = hs6Var.a;
                es6Var2.e = false;
                es6Var2.f[0].requestFocus();
                while (true) {
                    vo2[] vo2VarArr3 = es6Var2.f;
                    if (i2 >= vo2VarArr3.length) {
                        break;
                    } else {
                        vo2VarArr3[i2].B(0.0f);
                        i2++;
                    }
                }
            case 6:
                hs6Var.p(true);
                break;
            case 7:
                hs6Var.q();
                break;
            default:
                ti9 ti9Var = hs6Var.x;
                ti9Var.getAnimatedDrawable().J(0, false, false);
                ti9Var.d();
                es6 es6Var3 = hs6Var.a;
                if (es6Var3 != null && es6Var3.f != null) {
                    es6Var3.setText("");
                    es6Var3.f[0].requestFocus();
                    break;
                }
                break;
        }
    }
}
