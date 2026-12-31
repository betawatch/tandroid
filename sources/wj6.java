// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class wj6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yj6 b;

    public /* synthetic */ wj6(yj6 yj6Var, byte b) {
        this.a = b;
        this.b = yj6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        yj6 yj6Var = this.b;
        switch (b) {
            case 0:
                d79 d79Var = yj6Var.e;
                d79Var.getAnimatedDrawable().J(0, false, false);
                d79Var.d();
                cj6 cj6Var = yj6Var.a;
                if (cj6Var != null) {
                    cj6Var.f[0].requestFocus();
                    break;
                }
                break;
            case 1:
                yj6Var.x = false;
                while (true) {
                    vk2[] vk2VarArr = yj6Var.a.f;
                    if (i >= vk2VarArr.length) {
                        break;
                    } else {
                        vk2VarArr[i].B(0.0f);
                        i++;
                    }
                }
            case 2:
                yj6Var.postDelayed(new wj6(yj6Var, (byte) 3), 150L);
                wj6 wj6Var = yj6Var.y;
                yj6Var.removeCallbacks(wj6Var);
                yj6Var.postDelayed(wj6Var, 3000L);
                yj6Var.x = true;
                break;
            default:
                cj6 cj6Var2 = yj6Var.a;
                cj6Var2.e = false;
                cj6Var2.f[0].requestFocus();
                while (true) {
                    vk2[] vk2VarArr2 = cj6Var2.f;
                    if (i >= vk2VarArr2.length) {
                        break;
                    } else {
                        vk2VarArr2[i].B(0.0f);
                        i++;
                    }
                }
        }
    }
}
