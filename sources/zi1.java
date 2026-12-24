// default package

import android.view.View;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zi1 implements cqc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dj1 b;

    public /* synthetic */ zi1(dj1 dj1Var, byte b) {
        this.a = b;
        this.b = dj1Var;
    }

    @Override // cqc
    public final void a(Object obj) {
        byte b = this.a;
        dj1 dj1Var = this.b;
        View view = (View) obj;
        switch (b) {
            case 0:
                if (view instanceof v3c) {
                    view.setBackgroundColor(p0c.u0(p0c.c5, dj1Var.b));
                    break;
                }
                break;
            default:
                if (view instanceof v3c) {
                    v3c v3cVar = (v3c) view;
                    v3cVar.setFallbackWallpaper(v3cVar.H.a.b ? null : dj1Var.w);
                    break;
                }
                break;
        }
    }
}
