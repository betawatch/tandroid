// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.widget.FrameLayout;
import java.io.File;
import java.util.ArrayList;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class vk8 extends h56 {
    public boolean T1;
    public final /* synthetic */ PhotoViewer U1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vk8(PhotoViewer photoViewer, Context context, Activity activity, int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, iu6 iu6Var, li8 li8Var, rxb rxbVar) {
        super(context, activity, i, bitmap, bitmap2, i2, arrayList, iu6Var, li8Var, rxbVar);
        this.U1 = photoViewer;
    }

    @Override // h56
    public final FrameLayout getCaptionsBulletinContainer() {
        return this.U1.f0;
    }

    @Override // h56
    public final long getCaptionsTrimEnd() {
        zj8 zj8Var = this.U1.Z7;
        if (zj8Var == null) {
            return 0L;
        }
        return (long) (zj8Var.getRightProgress() * r3.z0());
    }

    @Override // h56
    public final long getCaptionsTrimStart() {
        zj8 zj8Var = this.U1.Z7;
        if (zj8Var == null) {
            return 0L;
        }
        return (long) (zj8Var.getLeftProgress() * r3.z0());
    }

    @Override // h56
    public final File getCaptionsVideoFile() {
        int i;
        PhotoViewer photoViewer = this.U1;
        if (!photoViewer.s1 || photoViewer.d5 == null || (i = photoViewer.d2) == 1 || i == 11) {
            return null;
        }
        return new File(photoViewer.d5);
    }

    @Override // h56
    public final long getCaptionsVideoPosition() {
        mpc mpcVar = this.U1.G2;
        if (mpcVar != null) {
            return mpcVar.S();
        }
        return 0L;
    }

    @Override // h56
    public final int getPKeyboardHeight() {
        b46 b46Var = this.U1.L1;
        if (b46Var != null) {
            return b46Var.l;
        }
        return 0;
    }

    @Override // h56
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
