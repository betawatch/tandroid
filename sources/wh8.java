// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class wh8 implements rmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xt6 b;

    public /* synthetic */ wh8(xt6 xt6Var, byte b) {
        this.a = b;
        this.b = xt6Var;
    }

    @Override // rmc
    public final void a(cj4 cj4Var) {
        byte b = this.a;
        xt6 xt6Var = this.b;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.f9;
                cj4Var.c(new dd3(xt6Var, (byte) 5));
                break;
            default:
                Drawable[] drawableArr2 = PhotoViewer.f9;
                cj4Var.c(new dd3(xt6Var, (byte) 5));
                break;
        }
    }
}
