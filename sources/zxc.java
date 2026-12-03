// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zxc implements tu3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fyc b;

    public /* synthetic */ zxc(fyc fycVar, byte b) {
        this.a = b;
        this.b = fycVar;
    }

    @Override // tu3
    public final void a(nva nvaVar, float f, float f2) {
        byte b = this.a;
        fyc fycVar = this.b;
        switch (b) {
            case 0:
                fycVar.c.setScaleX(f);
                fycVar.c.setScaleY(f);
                break;
            default:
                fycVar.Q = f2;
                break;
        }
    }
}
