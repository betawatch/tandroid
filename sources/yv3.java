// default package

import android.app.Activity;
import android.content.Context;
import android.view.OrientationEventListener;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class yv3 extends OrientationEventListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yv3(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.OrientationEventListener
    public final void onOrientationChanged(int i) {
        Activity activity;
        qe8 qe8Var;
        Activity activity2;
        byte b;
        byte b2 = this.a;
        Object obj = this.b;
        switch (b2) {
            case 0:
                ew3 ew3Var = (ew3) obj;
                i7g i7gVar = ew3Var.l1;
                if (ew3Var.y1 != null && i7gVar.getVisibility() == 0 && (activity = ew3Var.r1) != null && i7gVar.a0 && ew3Var.F1) {
                    if (i >= 240 && i <= 300) {
                        ew3Var.G1 = true;
                        break;
                    } else if (ew3Var.G1 && i > 0) {
                        if (i >= 330 || i <= 30) {
                            activity.setRequestedOrientation(ew3Var.E1);
                            ew3Var.F1 = false;
                            ew3Var.G1 = false;
                            break;
                        }
                    }
                }
                break;
            default:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                if (photoViewer.Z3 != null && (qe8Var = photoViewer.C2) != null && qe8Var.getVisibility() == 0 && (activity2 = photoViewer.H) != null && (b = photoViewer.b4) != 0) {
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
