// default package

import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class x3d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y3d b;

    public /* synthetic */ x3d(y3d y3dVar, byte b) {
        this.a = b;
        this.b = y3dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        y3d y3dVar = this.b;
        switch (b) {
            case 0:
                z zVar = y3dVar.e;
                if (zVar != null) {
                    zVar.f(y3dVar.w);
                    break;
                }
                break;
            default:
                z zVar2 = y3dVar.e;
                if (zVar2 != null) {
                    zVar2.f(y3dVar.w);
                    break;
                }
                break;
        }
    }
}
