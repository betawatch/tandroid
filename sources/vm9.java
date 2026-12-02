// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
