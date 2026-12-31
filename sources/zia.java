// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class zia implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wka b;
    public final /* synthetic */ int c;

    public /* synthetic */ zia(wka wkaVar, int i, byte b) {
        this.a = b;
        this.b = wkaVar;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        wka wkaVar = this.b;
        switch (b) {
            case 0:
                wkaVar.h.scrollBy(0, i);
                break;
            case 1:
                wkaVar.h.scrollBy(0, i);
                break;
            default:
                wkaVar.h.scrollBy(0, i);
                break;
        }
    }
}
