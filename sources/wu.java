// default package

import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class wu implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ gx b;
    public final /* synthetic */ View c;

    public /* synthetic */ wu(gx gxVar, View view) {
        this.b = gxVar;
        this.c = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        View view = this.c;
        gx gxVar = this.b;
        switch (b) {
            case 0:
                view.post(new wu(gxVar, view));
                break;
            default:
                gxVar.M.clear();
                gxVar.O.set(null);
                view.invalidate();
                break;
        }
    }

    public /* synthetic */ wu(View view, gx gxVar) {
        this.c = view;
        this.b = gxVar;
    }
}
