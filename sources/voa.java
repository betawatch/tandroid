// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class voa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nra b;
    public final /* synthetic */ int c;

    public /* synthetic */ voa(nra nraVar, int i, byte b) {
        this.a = b;
        this.b = nraVar;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        nra nraVar = this.b;
        switch (b) {
            case 0:
                nraVar.h.scrollBy(0, i);
                break;
            case 1:
                nraVar.h.scrollBy(0, i);
                break;
            default:
                nraVar.h.scrollBy(0, i);
                break;
        }
    }
}
