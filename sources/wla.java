// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wla implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yla b;

    public /* synthetic */ wla(yla ylaVar, byte b) {
        this.a = b;
        this.b = ylaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        yla ylaVar = this.b;
        switch (b) {
            case 0:
                ylaVar.post(new wla(ylaVar, b2));
                break;
            default:
                ylaVar.c0.N0 = true;
                ylaVar.I.clear();
                ylaVar.J.clear();
                ylaVar.K.clear();
                ylaVar.invalidate();
                break;
        }
    }
}
