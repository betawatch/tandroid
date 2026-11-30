// default package

import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x6b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g7b b;

    public /* synthetic */ x6b(g7b g7bVar, byte b) {
        this.a = b;
        this.b = g7bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        g7b g7bVar = this.b;
        switch (b) {
            case 0:
                frb frbVar = g7bVar.T;
                if (frbVar != null) {
                    g7bVar.T = null;
                    g7bVar.removeView(frbVar);
                    break;
                }
                break;
            default:
                e7b e7bVar = g7bVar.a0;
                if (e7bVar != null) {
                    if (e7bVar.r != null) {
                        MediaController.z().d(g7bVar.a0.r);
                        zc4.H(g7bVar.a).b(g7bVar.a0.b, false);
                        g7bVar.a0.getClass();
                    }
                    g7bVar.a0.a();
                    g7bVar.a0 = null;
                }
                g7bVar.e0.a();
                g7bVar.e0 = null;
                break;
        }
    }
}
