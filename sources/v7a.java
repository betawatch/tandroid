// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v7a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w7a b;

    public /* synthetic */ v7a(w7a w7aVar, byte b) {
        this.a = b;
        this.b = w7aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        w7a w7aVar = this.b;
        switch (b) {
            case 0:
                w7aVar.dismiss();
                break;
            default:
                w7aVar.b();
                break;
        }
    }
}
