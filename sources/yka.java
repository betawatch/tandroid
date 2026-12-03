// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class yka implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ona b;
    public final /* synthetic */ int c;

    public /* synthetic */ yka(ona onaVar, int i, byte b) {
        this.a = b;
        this.b = onaVar;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        ona onaVar = this.b;
        switch (b) {
            case 0:
                onaVar.h.scrollBy(0, i);
                break;
            case 1:
                onaVar.h.scrollBy(0, i);
                break;
            default:
                onaVar.h.scrollBy(0, i);
                break;
        }
    }
}
