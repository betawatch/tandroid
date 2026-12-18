// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vr6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yr6 b;

    public /* synthetic */ vr6(yr6 yr6Var, byte b) {
        this.a = b;
        this.b = yr6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        yr6 yr6Var = this.b;
        switch (b) {
            case 0:
                ei9 ei9Var = yr6Var.e;
                ei9Var.getAnimatedDrawable().J(0, false, false);
                ei9Var.d();
                dr6 dr6Var = yr6Var.a;
                if (dr6Var != null) {
                    dr6Var.f[0].requestFocus();
                    break;
                }
                break;
            case 1:
                yr6Var.x = false;
                while (true) {
                    co2[] co2VarArr = yr6Var.a.f;
                    if (i >= co2VarArr.length) {
                        break;
                    } else {
                        co2VarArr[i].B(0.0f);
                        i++;
                    }
                }
            case 2:
                yr6Var.postDelayed(new vr6(yr6Var, (byte) 3), 150L);
                vr6 vr6Var = yr6Var.y;
                yr6Var.removeCallbacks(vr6Var);
                yr6Var.postDelayed(vr6Var, 3000L);
                yr6Var.x = true;
                break;
            default:
                dr6 dr6Var2 = yr6Var.a;
                dr6Var2.e = false;
                dr6Var2.f[0].requestFocus();
                while (true) {
                    co2[] co2VarArr2 = dr6Var2.f;
                    if (i >= co2VarArr2.length) {
                        break;
                    } else {
                        co2VarArr2[i].B(0.0f);
                        i++;
                    }
                }
        }
    }
}
