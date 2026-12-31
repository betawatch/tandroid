// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class zvf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ewf b;
    public final /* synthetic */ int c;

    public /* synthetic */ zvf(ewf ewfVar, int i, byte b) {
        this.a = b;
        this.b = ewfVar;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        ewf ewfVar = this.b;
        switch (b) {
            case 0:
                pm.h3(new zvf(ewfVar, i, (byte) 2));
                break;
            case 1:
                pm.h3(new zvf(ewfVar, i, (byte) 3));
                break;
            case 2:
                ewfVar.c(i);
                break;
            default:
                ewfVar.a(i);
                break;
        }
    }
}
