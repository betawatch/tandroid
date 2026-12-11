// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class wxa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xxa b;
    public final /* synthetic */ int c;

    public /* synthetic */ wxa(xxa xxaVar, int i, byte b) {
        this.a = b;
        this.b = xxaVar;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        int i = this.c;
        xxa xxaVar = this.b;
        switch (b) {
            case 0:
                xxaVar.post(new wxa(xxaVar, i, b2));
                break;
            default:
                if (i == xxaVar.h) {
                    xxaVar.f = false;
                    xxaVar.d = true;
                    xxaVar.b();
                    break;
                }
                break;
        }
    }
}
