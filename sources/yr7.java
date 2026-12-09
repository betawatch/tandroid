// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yr7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zs7 b;
    public final /* synthetic */ int c;

    public /* synthetic */ yr7(zs7 zs7Var, int i, byte b) {
        this.a = b;
        this.b = zs7Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        us7 us7Var;
        byte b = this.a;
        int i = this.c;
        zs7 zs7Var = this.b;
        switch (b) {
            case 0:
                zs7Var.W1(i);
                break;
            case 1:
                if (!zs7Var.h && (us7Var = zs7Var.b[i].g) != null) {
                    us7Var.post(new yr7(zs7Var, i, (byte) 2));
                    break;
                }
                break;
            case 2:
                zs7Var.B1(i);
                break;
            case 3:
                zs7Var.D1(i);
                zs7Var.B1(i);
                zs7Var.W1(i);
                break;
            default:
                zs7Var.D1(i);
                zs7Var.B1(i);
                zs7Var.e2();
                zs7Var.b2(i, false);
                break;
        }
    }
}
