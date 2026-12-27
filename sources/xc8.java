// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xc8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sd8 b;
    public final /* synthetic */ k7a c;

    public /* synthetic */ xc8(sd8 sd8Var, k7a k7aVar, byte b) {
        this.a = b;
        this.b = sd8Var;
        this.c = k7aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        k7a k7aVar = this.c;
        sd8 sd8Var = this.b;
        switch (b) {
            case 0:
                sd8Var.x0(k7aVar, true);
                break;
            default:
                sd8Var.v0(k7aVar);
                break;
        }
    }
}
