// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class wm1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ny9 b;

    public /* synthetic */ wm1(ny9 ny9Var, byte b) {
        this.a = b;
        this.b = ny9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ny9 ny9Var = this.b;
        switch (b) {
            case 0:
                if (!ny9Var.Q) {
                    ny9Var.Q = true;
                    ny9Var.a(new wm1(ny9Var, (byte) 2), false);
                    ny9Var.s.invalidate();
                    break;
                }
                break;
            case 1:
                ny9Var.dismiss();
                break;
            case 2:
                ny9Var.getClass();
                pm.h3(new wm1(ny9Var, (byte) 4));
                break;
            case 3:
                pm.h3(new wm1(ny9Var, (byte) 5));
                break;
            case 4:
                ny9Var.c();
                break;
            default:
                ny9Var.b();
                break;
        }
    }
}
