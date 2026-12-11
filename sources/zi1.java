// default package

import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class zi1 implements xkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dj1 b;

    public /* synthetic */ zi1(dj1 dj1Var, byte b) {
        this.a = b;
        this.b = dj1Var;
    }

    @Override // xkc
    public final void a(Object obj) {
        byte b = this.a;
        dj1 dj1Var = this.b;
        View view = (View) obj;
        switch (b) {
            case 0:
                if (view instanceof jzb) {
                    view.setBackgroundColor(jwb.w0(jwb.i5, dj1Var.b));
                    break;
                }
                break;
            default:
                if (view instanceof jzb) {
                    jzb jzbVar = (jzb) view;
                    jzbVar.setFallbackWallpaper(jzbVar.H.a.b ? null : dj1Var.w);
                    break;
                }
                break;
        }
    }
}
