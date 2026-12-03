// default package

import android.view.View;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
