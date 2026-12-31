// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class xd7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ au2 b;
    public final /* synthetic */ int c;

    public /* synthetic */ xd7(au2 au2Var, int i, byte b) {
        this.a = b;
        this.b = au2Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        au2 au2Var = this.b;
        switch (b) {
            case 0:
                au2Var.accept(Integer.valueOf(i));
                break;
            default:
                au2Var.accept(Integer.valueOf(i));
                break;
        }
    }
}
