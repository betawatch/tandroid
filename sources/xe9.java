// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class xe9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ye9 b;

    public /* synthetic */ xe9(ye9 ye9Var, byte b) {
        this.a = b;
        this.b = ye9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ye9 ye9Var = this.b;
        switch (b) {
            case 0:
                af9 af9Var = ye9Var.b.d;
                if (af9Var != null) {
                    af9Var.postRunnable(af9Var.x);
                    break;
                }
                break;
            case 1:
                af9 af9Var2 = ye9Var.b.d;
                if (af9Var2 != null) {
                    af9Var2.postRunnable(af9Var2.x);
                    break;
                }
                break;
            default:
                cf9 cf9Var = ye9Var.b;
                af9 af9Var3 = cf9Var.d;
                af9Var3.getClass();
                af9Var3.postRunnable(new ze9(af9Var3, (byte) 1));
                cf9Var.d = null;
                break;
        }
    }
}
