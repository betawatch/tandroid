// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class wc1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zc1 b;

    public /* synthetic */ wc1(zc1 zc1Var, byte b) {
        this.a = b;
        this.b = zc1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zc1 zc1Var = this.b;
        switch (b) {
            case 0:
                if (zc1Var.o1) {
                    zc1Var.o1 = false;
                    zc1Var.invalidate();
                    break;
                }
                break;
            default:
                Drawable[] drawableArr = PhotoViewer.e9;
                zc1Var.setVisibility(8);
                break;
        }
    }
}
