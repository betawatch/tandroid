// default package

import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class xi1 implements mkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bj1 b;

    public /* synthetic */ xi1(bj1 bj1Var, byte b) {
        this.a = b;
        this.b = bj1Var;
    }

    @Override // mkc
    public final void a(Object obj) {
        byte b = this.a;
        bj1 bj1Var = this.b;
        View view = (View) obj;
        switch (b) {
            case 0:
                if (view instanceof uyb) {
                    view.setBackgroundColor(svb.w0(svb.i5, bj1Var.b));
                    break;
                }
                break;
            default:
                if (view instanceof uyb) {
                    uyb uybVar = (uyb) view;
                    uybVar.setFallbackWallpaper(uybVar.H.a.b ? null : bj1Var.w);
                    break;
                }
                break;
        }
    }
}
