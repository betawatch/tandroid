// default package

import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class x9d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y9d b;

    public /* synthetic */ x9d(y9d y9dVar, byte b) {
        this.a = b;
        this.b = y9dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        y9d y9dVar = this.b;
        switch (b) {
            case 0:
                z zVar = y9dVar.e;
                if (zVar != null) {
                    zVar.f(y9dVar.w);
                    break;
                }
                break;
            default:
                z zVar2 = y9dVar.e;
                if (zVar2 != null) {
                    zVar2.f(y9dVar.w);
                    break;
                }
                break;
        }
    }
}
