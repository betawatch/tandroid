// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vha implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nka b;
    public final /* synthetic */ int c;

    public /* synthetic */ vha(nka nkaVar, int i, byte b) {
        this.a = b;
        this.b = nkaVar;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        nka nkaVar = this.b;
        switch (b) {
            case 0:
                nkaVar.h.scrollBy(0, i);
                break;
            case 1:
                nkaVar.h.scrollBy(0, i);
                break;
            default:
                nkaVar.h.scrollBy(0, i);
                break;
        }
    }
}
