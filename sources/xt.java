// default package

import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xt implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ nw b;
    public final /* synthetic */ View c;

    public /* synthetic */ xt(nw nwVar, View view) {
        this.b = nwVar;
        this.c = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        View view = this.c;
        nw nwVar = this.b;
        switch (b) {
            case 0:
                view.post(new xt(nwVar, view));
                break;
            default:
                nwVar.J.clear();
                nwVar.L.set(null);
                view.invalidate();
                break;
        }
    }

    public /* synthetic */ xt(View view, nw nwVar) {
        this.c = view;
        this.b = nwVar;
    }
}
