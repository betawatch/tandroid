// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.widget.FrameLayout;
import java.io.File;
import java.util.ArrayList;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class zi8 extends i36 {
    public boolean S1;
    public final /* synthetic */ PhotoViewer T1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zi8(PhotoViewer photoViewer, Context context, Activity activity, int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, us6 us6Var, og8 og8Var, nvb nvbVar) {
        super(context, activity, i, bitmap, bitmap2, i2, arrayList, us6Var, og8Var, nvbVar);
        this.T1 = photoViewer;
    }

    @Override // i36
    public final FrameLayout getCaptionsBulletinContainer() {
        return this.T1.f0;
    }

    @Override // i36
    public final long getCaptionsTrimEnd() {
        ci8 ci8Var = this.T1.Y7;
        if (ci8Var == null) {
            return 0L;
        }
        return (long) (ci8Var.getRightProgress() * r3.z0());
    }

    @Override // i36
    public final long getCaptionsTrimStart() {
        ci8 ci8Var = this.T1.Y7;
        if (ci8Var == null) {
            return 0L;
        }
        return (long) (ci8Var.getLeftProgress() * r3.z0());
    }

    @Override // i36
    public final File getCaptionsVideoFile() {
        int i;
        PhotoViewer photoViewer = this.T1;
        if (!photoViewer.s1 || photoViewer.d5 == null || (i = photoViewer.d2) == 1 || i == 11) {
            return null;
        }
        return new File(photoViewer.d5);
    }

    @Override // i36
    public final long getCaptionsVideoPosition() {
        inc incVar = this.T1.G2;
        if (incVar != null) {
            return incVar.S();
        }
        return 0L;
    }

    @Override // i36
    public final int getPKeyboardHeight() {
        c26 c26Var = this.T1.L1;
        if (c26Var != null) {
            return c26Var.l;
        }
        return 0;
    }

    @Override // i36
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
