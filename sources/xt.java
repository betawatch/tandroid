// default package

import android.view.View;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
