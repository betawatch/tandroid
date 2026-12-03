// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final /* synthetic */ class vm9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yn9 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;

    public /* synthetic */ vm9(yn9 yn9Var, int i, int i2, byte b) {
        this.a = b;
        this.b = yn9Var;
        this.c = i;
        this.d = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.b2(this.c, this.d);
                break;
            default:
                this.b.n4(this.c, this.d);
                break;
        }
    }
}
