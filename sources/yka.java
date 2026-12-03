// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yka implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pna b;
    public final /* synthetic */ int c;

    public /* synthetic */ yka(pna pnaVar, int i, byte b) {
        this.a = b;
        this.b = pnaVar;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        pna pnaVar = this.b;
        switch (b) {
            case 0:
                pnaVar.h.scrollBy(0, i);
                break;
            case 1:
                pnaVar.h.scrollBy(0, i);
                break;
            default:
                pnaVar.h.scrollBy(0, i);
                break;
        }
    }
}
