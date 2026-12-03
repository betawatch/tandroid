// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z9b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nab b;

    public /* synthetic */ z9b(nab nabVar, byte b) {
        this.a = b;
        this.b = nabVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nab nabVar = this.b;
        switch (b) {
            case 0:
                nabVar.j1.f();
                break;
            case 1:
                nabVar.j1.f();
                break;
            case 2:
                nabVar.dismiss();
                iw6.d0(nabVar.a).i2(nabVar.getContext(), nabVar.I1, 1, nabVar.B1, false, false);
                break;
            case 3:
                ah7.s1(nabVar.a).I3("stickers", nabVar.B1, 1, null);
                break;
            default:
                nabVar.dismiss();
                iw6.d0(nabVar.a).i2(nabVar.getContext(), nabVar.I1, 1, nabVar.B1, false, false);
                break;
        }
    }
}
