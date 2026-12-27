// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xs6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zs6 b;

    public /* synthetic */ xs6(zs6 zs6Var, byte b) {
        this.a = b;
        this.b = zs6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        zs6 zs6Var = this.b;
        switch (b) {
            case 0:
                ti9 ti9Var = zs6Var.e;
                ti9Var.getAnimatedDrawable().J(0, false, false);
                ti9Var.d();
                es6 es6Var = zs6Var.a;
                if (es6Var != null) {
                    es6Var.f[0].requestFocus();
                    break;
                }
                break;
            case 1:
                zs6Var.x = false;
                while (true) {
                    vo2[] vo2VarArr = zs6Var.a.f;
                    if (i >= vo2VarArr.length) {
                        break;
                    } else {
                        vo2VarArr[i].B(0.0f);
                        i++;
                    }
                }
            case 2:
                zs6Var.postDelayed(new xs6(zs6Var, (byte) 3), 150L);
                xs6 xs6Var = zs6Var.y;
                zs6Var.removeCallbacks(xs6Var);
                zs6Var.postDelayed(xs6Var, 3000L);
                zs6Var.x = true;
                break;
            default:
                es6 es6Var2 = zs6Var.a;
                es6Var2.e = false;
                es6Var2.f[0].requestFocus();
                while (true) {
                    vo2[] vo2VarArr2 = es6Var2.f;
                    if (i >= vo2VarArr2.length) {
                        break;
                    } else {
                        vo2VarArr2[i].B(0.0f);
                        i++;
                    }
                }
        }
    }
}
