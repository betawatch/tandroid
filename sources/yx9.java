// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class yx9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ az9 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;

    public /* synthetic */ yx9(az9 az9Var, int i, int i2, byte b) {
        this.a = b;
        this.b = az9Var;
        this.c = i;
        this.d = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.d2(this.c, this.d);
                break;
            default:
                this.b.p4(this.c, this.d);
                break;
        }
    }
}
