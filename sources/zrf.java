// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class zrf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ csf b;

    public /* synthetic */ zrf(csf csfVar, byte b) {
        this.a = b;
        this.b = csfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        csf csfVar = this.b;
        switch (b) {
            case 0:
                csfVar.performClick();
                break;
            default:
                csfVar.h.invalidate();
                csfVar.n.invalidate();
                csfVar.e.invalidate();
                break;
        }
    }
}
