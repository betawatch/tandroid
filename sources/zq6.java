// default package

import android.widget.FrameLayout;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zq6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fr6 b;

    public /* synthetic */ zq6(fr6 fr6Var, byte b) {
        this.a = b;
        this.b = fr6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        int i2 = 0;
        r4 = false;
        r4 = false;
        boolean z = false;
        fr6 fr6Var = this.b;
        switch (b) {
            case 0:
                fr6Var.o();
                break;
            case 1:
                fr6Var.postDelayed(new zq6(fr6Var, (byte) 2), 150L);
                zq6 zq6Var = fr6Var.W;
                fr6Var.removeCallbacks(zq6Var);
                fr6Var.postDelayed(zq6Var, 3000L);
                fr6Var.V = true;
                break;
            case 2:
                dr6 dr6Var = fr6Var.a;
                dr6Var.e = false;
                dr6Var.f[0].requestFocus();
                while (true) {
                    co2[] co2VarArr = dr6Var.f;
                    if (i >= co2VarArr.length) {
                        break;
                    } else {
                        co2VarArr[i].B(0.0f);
                        i++;
                    }
                }
            case 3:
                fr6Var.postDelayed(new zq6(fr6Var, (byte) 5), 150L);
                break;
            case 4:
                er6 er6Var = fr6Var.U;
                fr6Var.V = false;
                int i3 = 0;
                while (true) {
                    co2[] co2VarArr2 = fr6Var.a.f;
                    if (i3 >= co2VarArr2.length) {
                        if (er6Var.getCurrentView() != fr6Var.e) {
                            er6Var.showNext();
                            FrameLayout frameLayout = fr6Var.h;
                            if (fr6Var.f.getVisibility() != 0 && fr6Var.d0.J != 3 && !fr6Var.T) {
                                z = true;
                            }
                            cm.W3(frameLayout, z, 1.0f, true, true);
                            break;
                        }
                    } else {
                        co2VarArr2[i3].B(0.0f);
                        i3++;
                    }
                }
                break;
            case 5:
                dr6 dr6Var2 = fr6Var.a;
                dr6Var2.e = false;
                dr6Var2.f[0].requestFocus();
                while (true) {
                    co2[] co2VarArr3 = dr6Var2.f;
                    if (i2 >= co2VarArr3.length) {
                        break;
                    } else {
                        co2VarArr3[i2].B(0.0f);
                        i2++;
                    }
                }
            case 6:
                fr6Var.p(true);
                break;
            case 7:
                fr6Var.q();
                break;
            default:
                ei9 ei9Var = fr6Var.x;
                ei9Var.getAnimatedDrawable().J(0, false, false);
                ei9Var.d();
                dr6 dr6Var3 = fr6Var.a;
                if (dr6Var3 != null && dr6Var3.f != null) {
                    dr6Var3.setText("");
                    dr6Var3.f[0].requestFocus();
                    break;
                }
                break;
        }
    }
}
