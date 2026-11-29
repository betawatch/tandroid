// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class yuc implements zt3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ evc b;

    public /* synthetic */ yuc(evc evcVar, byte b) {
        this.a = b;
        this.b = evcVar;
    }

    @Override // zt3
    public final void a(qsa qsaVar, float f, float f2) {
        byte b = this.a;
        evc evcVar = this.b;
        switch (b) {
            case 0:
                evcVar.c.setScaleX(f);
                evcVar.c.setScaleY(f);
                break;
            default:
                evcVar.Q = f2;
                break;
        }
    }
}
