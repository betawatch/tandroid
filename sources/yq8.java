// default package

import android.graphics.drawable.Drawable;
import android.view.WindowManager;
import java.util.AbstractList;
import org.telegram.messenger.MediaController;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yq8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PhotoViewer b;
    public final /* synthetic */ du8 c;

    public /* synthetic */ yq8(PhotoViewer photoViewer, du8 du8Var, byte b) {
        this.a = b;
        this.b = photoViewer;
        this.c = du8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        rza rzaVar;
        AbstractList abstractList;
        AbstractList abstractList2;
        byte b = this.a;
        du8 du8Var = this.c;
        PhotoViewer photoViewer = this.b;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.i9;
                photoViewer.l0.setImageBitmap(null);
                if (du8Var != null && !cn.S1() && (rzaVar = du8Var.m) != null) {
                    rzaVar.setImageBitmap(null);
                }
                try {
                    if (photoViewer.k0.getParent() != null) {
                        ((WindowManager) photoViewer.H.getSystemService("window")).removeView(photoViewer.k0);
                        photoViewer.b1();
                        break;
                    }
                } catch (Exception e) {
                    tk4.g(e, true);
                    return;
                }
                break;
            case 1:
                Drawable[] drawableArr2 = PhotoViewer.i9;
                photoViewer.r4 = null;
                photoViewer.i0.setLayerType(0, null);
                photoViewer.p4 = (byte) 0;
                photoViewer.I0();
                photoViewer.d1(du8Var);
                MediaController.x().D0();
                if (photoViewer.F7 && !photoViewer.G7 && (abstractList = photoViewer.j7) != null && !(abstractList instanceof j35)) {
                    for (Object obj : abstractList) {
                        if (obj instanceof a27) {
                            ((a27) obj).g();
                        }
                    }
                    break;
                }
                break;
            default:
                Drawable[] drawableArr3 = PhotoViewer.i9;
                photoViewer.r4 = null;
                yt8 yt8Var = photoViewer.i0;
                if (yt8Var != null) {
                    yt8Var.setLayerType(0, null);
                    photoViewer.p4 = (byte) 0;
                    photoViewer.d1(du8Var);
                    photoViewer.i0.setScaleX(1.0f);
                    photoViewer.i0.setScaleY(1.0f);
                    MediaController.x().D0();
                    if (photoViewer.F7 && !photoViewer.G7 && (abstractList2 = photoViewer.j7) != null && !(abstractList2 instanceof j35)) {
                        for (Object obj2 : abstractList2) {
                            if (obj2 instanceof a27) {
                                ((a27) obj2).g();
                            }
                        }
                        break;
                    }
                }
                break;
        }
    }
}
