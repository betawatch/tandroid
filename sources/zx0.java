// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zx0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jra b;

    public /* synthetic */ zx0(jra jraVar, byte b) {
        this.a = b;
        this.b = jraVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jra jraVar = this.b;
        switch (b) {
            case 0:
                jraVar.a(true);
                break;
            case 1:
                jraVar.a(true);
                break;
            case 2:
                if (!jraVar.I && jraVar.W) {
                    jraVar.c();
                    break;
                }
                break;
            default:
                jraVar.a(true);
                break;
        }
    }
}
