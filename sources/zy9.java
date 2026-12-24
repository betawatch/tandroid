// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zy9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b0a b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;

    public /* synthetic */ zy9(b0a b0aVar, int i, int i2, byte b) {
        this.a = b;
        this.b = b0aVar;
        this.c = i;
        this.d = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.c2(this.c, this.d);
                break;
            default:
                this.b.o4(this.c, this.d);
                break;
        }
    }
}
