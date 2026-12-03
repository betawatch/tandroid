// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class vj6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xj6 b;

    public /* synthetic */ vj6(xj6 xj6Var, byte b) {
        this.a = b;
        this.b = xj6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        xj6 xj6Var = this.b;
        switch (b) {
            case 0:
                o79 o79Var = xj6Var.e;
                o79Var.getAnimatedDrawable().I(0, false, false);
                o79Var.d();
                dj6 dj6Var = xj6Var.a;
                if (dj6Var != null) {
                    dj6Var.f[0].requestFocus();
                    break;
                }
                break;
            case 1:
                xj6Var.x = false;
                while (true) {
                    em2[] em2VarArr = xj6Var.a.f;
                    if (i >= em2VarArr.length) {
                        break;
                    } else {
                        em2VarArr[i].B(0.0f);
                        i++;
                    }
                }
            case 2:
                xj6Var.postDelayed(new vj6(xj6Var, (byte) 3), 150L);
                vj6 vj6Var = xj6Var.y;
                xj6Var.removeCallbacks(vj6Var);
                xj6Var.postDelayed(vj6Var, 3000L);
                xj6Var.x = true;
                break;
            default:
                dj6 dj6Var2 = xj6Var.a;
                dj6Var2.e = false;
                dj6Var2.f[0].requestFocus();
                while (true) {
                    em2[] em2VarArr2 = dj6Var2.f;
                    if (i >= em2VarArr2.length) {
                        break;
                    } else {
                        em2VarArr2[i].B(0.0f);
                        i++;
                    }
                }
        }
    }
}
