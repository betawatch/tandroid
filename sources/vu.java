// default package

import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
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
