// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.widget.FrameLayout;
import java.io.File;
import java.util.ArrayList;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class zk8 extends k56 {
    public boolean T1;
    public final /* synthetic */ PhotoViewer U1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zk8(PhotoViewer photoViewer, Context context, Activity activity, int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, lu6 lu6Var, pi8 pi8Var, ayb aybVar) {
        super(context, activity, i, bitmap, bitmap2, i2, arrayList, lu6Var, pi8Var, aybVar);
        this.U1 = photoViewer;
    }

    @Override // k56
    public final FrameLayout getCaptionsBulletinContainer() {
        return this.U1.f0;
    }

    @Override // k56
    public final long getCaptionsTrimEnd() {
        dk8 dk8Var = this.U1.Z7;
        if (dk8Var == null) {
            return 0L;
        }
        return (long) (dk8Var.getRightProgress() * r3.z0());
    }

    @Override // k56
    public final long getCaptionsTrimStart() {
        dk8 dk8Var = this.U1.Z7;
        if (dk8Var == null) {
            return 0L;
        }
        return (long) (dk8Var.getLeftProgress() * r3.z0());
    }

    @Override // k56
    public final File getCaptionsVideoFile() {
        int i;
        PhotoViewer photoViewer = this.U1;
        if (!photoViewer.s1 || photoViewer.d5 == null || (i = photoViewer.d2) == 1 || i == 11) {
            return null;
        }
        return new File(photoViewer.d5);
    }

    @Override // k56
    public final long getCaptionsVideoPosition() {
        vpc vpcVar = this.U1.G2;
        if (vpcVar != null) {
            return vpcVar.S();
        }
        return 0L;
    }

    @Override // k56
    public final int getPKeyboardHeight() {
        e46 e46Var = this.U1.L1;
        if (e46Var != null) {
            return e46Var.l;
        }
        return 0;
    }

    @Override // k56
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
