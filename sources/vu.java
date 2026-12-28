// default package

import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vu implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ kx b;
    public final /* synthetic */ View c;

    public /* synthetic */ vu(kx kxVar, View view) {
        this.b = kxVar;
        this.c = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        View view = this.c;
        kx kxVar = this.b;
        switch (b) {
            case 0:
                view.post(new vu(kxVar, view));
                break;
            default:
                kxVar.M.clear();
                kxVar.O.set(null);
                view.invalidate();
                break;
        }
    }

    public /* synthetic */ vu(View view, kx kxVar) {
        this.c = view;
        this.b = kxVar;
    }
}
