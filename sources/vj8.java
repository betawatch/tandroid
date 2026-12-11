// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.widget.FrameLayout;
import java.io.File;
import java.util.ArrayList;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class vj8 extends l46 {
    public boolean S1;
    public final /* synthetic */ PhotoViewer T1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vj8(PhotoViewer photoViewer, Context context, Activity activity, int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, nt6 nt6Var, kh8 kh8Var, ewb ewbVar) {
        super(context, activity, i, bitmap, bitmap2, i2, arrayList, nt6Var, kh8Var, ewbVar);
        this.T1 = photoViewer;
    }

    @Override // l46
    public final FrameLayout getCaptionsBulletinContainer() {
        return this.T1.f0;
    }

    @Override // l46
    public final long getCaptionsTrimEnd() {
        yi8 yi8Var = this.T1.Z7;
        if (yi8Var == null) {
            return 0L;
        }
        return (long) (yi8Var.getRightProgress() * r3.z0());
    }

    @Override // l46
    public final long getCaptionsTrimStart() {
        yi8 yi8Var = this.T1.Z7;
        if (yi8Var == null) {
            return 0L;
        }
        return (long) (yi8Var.getLeftProgress() * r3.z0());
    }

    @Override // l46
    public final File getCaptionsVideoFile() {
        int i;
        PhotoViewer photoViewer = this.T1;
        if (!photoViewer.s1 || photoViewer.d5 == null || (i = photoViewer.d2) == 1 || i == 11) {
            return null;
        }
        return new File(photoViewer.d5);
    }

    @Override // l46
    public final long getCaptionsVideoPosition() {
        tnc tncVar = this.T1.G2;
        if (tncVar != null) {
            return tncVar.S();
        }
        return 0L;
    }

    @Override // l46
    public final int getPKeyboardHeight() {
        f36 f36Var = this.T1.L1;
        if (f36Var != null) {
            return f36Var.l;
        }
        return 0;
    }

    @Override // l46
    public final void k0(boolean z) {
        PhotoViewer photoViewer = this.T1;
        if (photoViewer.G2 != null) {
            photoViewer.H2 = false;
            photoViewer.m();
            if (z) {
                photoViewer.G2.f0();
            } else {
                if (photoViewer.T0()) {
                    return;
                }
                photoViewer.G2.g0();
            }
        }
    }
}
