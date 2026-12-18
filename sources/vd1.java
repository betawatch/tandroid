// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vd1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yd1 b;

    public /* synthetic */ vd1(yd1 yd1Var, byte b) {
        this.a = b;
        this.b = yd1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yd1 yd1Var = this.b;
        switch (b) {
            case 0:
                if (yd1Var.r1) {
                    yd1Var.r1 = false;
                    yd1Var.invalidate();
                    break;
                }
                break;
            default:
                Drawable[] drawableArr = PhotoViewer.i9;
                yd1Var.setVisibility(8);
                break;
        }
    }
}
