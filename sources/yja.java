// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yja implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ aka b;

    public /* synthetic */ yja(aka akaVar, byte b) {
        this.a = b;
        this.b = akaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        aka akaVar = this.b;
        switch (b) {
            case 0:
                akaVar.post(new yja(akaVar, b2));
                break;
            default:
                akaVar.c0.N0 = true;
                akaVar.I.clear();
                akaVar.J.clear();
                akaVar.K.clear();
                akaVar.invalidate();
                break;
        }
    }
}
