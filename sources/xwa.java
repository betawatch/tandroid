// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xwa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ywa b;
    public final /* synthetic */ int c;

    public /* synthetic */ xwa(ywa ywaVar, int i, byte b) {
        this.a = b;
        this.b = ywaVar;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        int i = this.c;
        ywa ywaVar = this.b;
        switch (b) {
            case 0:
                ywaVar.post(new xwa(ywaVar, i, b2));
                break;
            default:
                if (i == ywaVar.h) {
                    ywaVar.f = false;
                    ywaVar.d = true;
                    ywaVar.b();
                    break;
                }
                break;
        }
    }
}
