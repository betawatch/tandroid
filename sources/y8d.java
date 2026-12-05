// default package

import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class y8d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z8d b;

    public /* synthetic */ y8d(z8d z8dVar, byte b) {
        this.a = b;
        this.b = z8dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        z8d z8dVar = this.b;
        switch (b) {
            case 0:
                z zVar = z8dVar.e;
                if (zVar != null) {
                    zVar.f(z8dVar.w);
                    break;
                }
                break;
            default:
                z zVar2 = z8dVar.e;
                if (zVar2 != null) {
                    zVar2.f(z8dVar.w);
                    break;
                }
                break;
        }
    }
}
