// default package

import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wj1 implements yvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ak1 b;

    public /* synthetic */ wj1(ak1 ak1Var, byte b) {
        this.a = b;
        this.b = ak1Var;
    }

    @Override // yvc
    public final void a(Object obj) {
        byte b = this.a;
        ak1 ak1Var = this.b;
        View view = (View) obj;
        switch (b) {
            case 0:
                if (view instanceof q9c) {
                    view.setBackgroundColor(j6c.u0(j6c.c5, ak1Var.b));
                    break;
                }
                break;
            default:
                if (view instanceof q9c) {
                    q9c q9cVar = (q9c) view;
                    q9cVar.setFallbackWallpaper(q9cVar.K.a.b ? null : ak1Var.w);
                    break;
                }
                break;
        }
    }
}
