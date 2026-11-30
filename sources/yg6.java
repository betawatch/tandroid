// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yg6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ah6 b;

    public /* synthetic */ yg6(ah6 ah6Var, byte b) {
        this.a = b;
        this.b = ah6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        ah6 ah6Var = this.b;
        switch (b) {
            case 0:
                m49 m49Var = ah6Var.e;
                m49Var.getAnimatedDrawable().I(0, false, false);
                m49Var.d();
                gg6 gg6Var = ah6Var.a;
                if (gg6Var != null) {
                    gg6Var.f[0].requestFocus();
                    break;
                }
                break;
            case 1:
                ah6Var.x = false;
                while (true) {
                    xk2[] xk2VarArr = ah6Var.a.f;
                    if (i >= xk2VarArr.length) {
                        break;
                    } else {
                        xk2VarArr[i].A(0.0f);
                        i++;
                    }
                }
            case 2:
                ah6Var.postDelayed(new yg6(ah6Var, (byte) 3), 150L);
                yg6 yg6Var = ah6Var.y;
                ah6Var.removeCallbacks(yg6Var);
                ah6Var.postDelayed(yg6Var, 3000L);
                ah6Var.x = true;
                break;
            default:
                gg6 gg6Var2 = ah6Var.a;
                gg6Var2.e = false;
                gg6Var2.f[0].requestFocus();
                while (true) {
                    xk2[] xk2VarArr2 = gg6Var2.f;
                    if (i >= xk2VarArr2.length) {
                        break;
                    } else {
                        xk2VarArr2[i].A(0.0f);
                        i++;
                    }
                }
        }
    }
}
