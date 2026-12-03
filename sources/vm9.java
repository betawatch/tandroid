// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final /* synthetic */ class vm9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xn9 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;

    public /* synthetic */ vm9(xn9 xn9Var, int i, int i2, byte b) {
        this.a = b;
        this.b = xn9Var;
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
