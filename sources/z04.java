// default package

import android.app.Activity;
import android.content.Context;
import android.view.OrientationEventListener;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class z04 extends OrientationEventListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z04(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.OrientationEventListener
    public final void onOrientationChanged(int i) {
        Activity activity;
        nr8 nr8Var;
        Activity activity2;
        byte b;
        byte b2 = this.a;
        Object obj = this.b;
        switch (b2) {
            case 0:
                f14 f14Var = (f14) obj;
                vjd vjdVar = f14Var.l1;
                if (f14Var.y1 != null && vjdVar.getVisibility() == 0 && (activity = f14Var.r1) != null && vjdVar.a0 && f14Var.F1) {
                    if (i >= 240 && i <= 300) {
                        f14Var.G1 = true;
                        break;
                    } else if (f14Var.G1 && i > 0) {
                        if (i >= 330 || i <= 30) {
                            activity.setRequestedOrientation(f14Var.E1);
                            f14Var.F1 = false;
                            f14Var.G1 = false;
                            break;
                        }
                    }
                }
                break;
            default:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                if (photoViewer.Z3 != null && (nr8Var = photoViewer.C2) != null && nr8Var.getVisibility() == 0 && (activity2 = photoViewer.H) != null && (b = photoViewer.b4) != 0) {
                    if (b != 1) {
                        if (i > 0 && (i >= 330 || i <= 30)) {
                            photoViewer.c4 = true;
                            break;
                        } else if (photoViewer.c4 && i >= 240 && i <= 300) {
                            activity2.setRequestedOrientation(photoViewer.a4);
                            photoViewer.b4 = (byte) 0;
                            photoViewer.c4 = false;
                            break;
                        }
                    } else if (i >= 240 && i <= 300) {
                        photoViewer.c4 = true;
                        break;
                    } else if (photoViewer.c4 && i > 0) {
                        if (i >= 330 || i <= 30) {
                            activity2.setRequestedOrientation(photoViewer.a4);
                            photoViewer.b4 = (byte) 0;
                            photoViewer.c4 = false;
                            break;
                        }
                    }
                }
                break;
        }
    }
}
