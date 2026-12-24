// default package

import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class vod implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wod b;

    public /* synthetic */ vod(wod wodVar, byte b) {
        this.a = b;
        this.b = wodVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wod wodVar = this.b;
        switch (b) {
            case 0:
                z zVar = wodVar.e;
                if (zVar != null) {
                    zVar.f(wodVar.w);
                    break;
                }
                break;
            default:
                z zVar2 = wodVar.e;
                if (zVar2 != null) {
                    zVar2.f(wodVar.w);
                    break;
                }
                break;
        }
    }
}
