// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.widget.FrameLayout;
import java.io.File;
import java.util.ArrayList;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class yk8 extends j56 {
    public boolean T1;
    public final /* synthetic */ PhotoViewer U1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yk8(PhotoViewer photoViewer, Context context, Activity activity, int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, ku6 ku6Var, oi8 oi8Var, yxb yxbVar) {
        super(context, activity, i, bitmap, bitmap2, i2, arrayList, ku6Var, oi8Var, yxbVar);
        this.U1 = photoViewer;
    }

    @Override // j56
    public final FrameLayout getCaptionsBulletinContainer() {
        return this.U1.f0;
    }

    @Override // j56
    public final long getCaptionsTrimEnd() {
        ck8 ck8Var = this.U1.Z7;
        if (ck8Var == null) {
            return 0L;
        }
        return (long) (ck8Var.getRightProgress() * r3.z0());
    }

    @Override // j56
    public final long getCaptionsTrimStart() {
        ck8 ck8Var = this.U1.Z7;
        if (ck8Var == null) {
            return 0L;
        }
        return (long) (ck8Var.getLeftProgress() * r3.z0());
    }

    @Override // j56
    public final File getCaptionsVideoFile() {
        int i;
        PhotoViewer photoViewer = this.U1;
        if (!photoViewer.s1 || photoViewer.d5 == null || (i = photoViewer.d2) == 1 || i == 11) {
            return null;
        }
        return new File(photoViewer.d5);
    }

    @Override // j56
    public final long getCaptionsVideoPosition() {
        tpc tpcVar = this.U1.G2;
        if (tpcVar != null) {
            return tpcVar.S();
        }
        return 0L;
    }

    @Override // j56
    public final int getPKeyboardHeight() {
        d46 d46Var = this.U1.L1;
        if (d46Var != null) {
            return d46Var.l;
        }
        return 0;
    }

    @Override // j56
    public final void k0(boolean z) {
        PhotoViewer photoViewer = this.U1;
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
