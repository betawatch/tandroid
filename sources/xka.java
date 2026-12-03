// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xka implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nna b;
    public final /* synthetic */ int c;

    public /* synthetic */ xka(nna nnaVar, int i, byte b) {
        this.a = b;
        this.b = nnaVar;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        nna nnaVar = this.b;
        switch (b) {
            case 0:
                nnaVar.h.scrollBy(0, i);
                break;
            case 1:
                nnaVar.h.scrollBy(0, i);
                break;
            default:
                nnaVar.h.scrollBy(0, i);
                break;
        }
    }
}
