// default package

import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import org.telegram.messenger.video.VideoFramesRewinder;
import org.telegram.messenger.video.VideoPlayerRewinder;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class yd8 extends VideoPlayerRewinder {
    public final /* synthetic */ PhotoViewer a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yd8(PhotoViewer photoViewer, VideoFramesRewinder videoFramesRewinder) {
        super(videoFramesRewinder);
        this.a = photoViewer;
    }

    @Override // org.telegram.messenger.video.VideoPlayerRewinder
    public final void onRewindCanceled() {
        um4 um4Var;
        MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
        Drawable[] drawableArr = PhotoViewer.d9;
        PhotoViewer photoViewer = this.a;
        photoViewer.h1(obtain);
        photoViewer.A1.d(false);
        og8 og8Var = photoViewer.U8;
        if (og8Var == null || (um4Var = og8Var.e) == null) {
            return;
        }
        um4Var.I.d(false);
    }

    @Override // org.telegram.messenger.video.VideoPlayerRewinder
    public final void onRewindStart(boolean z) {
        um4 um4Var;
        PhotoViewer photoViewer = this.a;
        photoViewer.A1.c(false);
        boolean z2 = !z;
        photoViewer.A1.b(z2);
        photoViewer.A1.d(true);
        photoViewer.f0.invalidate();
        og8 og8Var = photoViewer.U8;
        if (og8Var == null || (um4Var = og8Var.e) == null) {
            return;
        }
        ihc ihcVar = um4Var.I;
        ihcVar.c(false);
        ihcVar.b(z2);
        ihcVar.d(true);
        sm4 sm4Var = um4Var.q;
        if (sm4Var != null) {
            sm4Var.invalidate();
        }
        mm4 mm4Var = um4Var.o;
        if (mm4Var != null) {
            mm4Var.invalidate();
        }
    }

    @Override // org.telegram.messenger.video.VideoPlayerRewinder
    public final void updateRewindProgressUi(long j, float f, boolean z) {
        um4 um4Var;
        PhotoViewer photoViewer = this.a;
        photoViewer.A1.e(Math.abs(j));
        if (z) {
            photoViewer.q3.h(false, f);
            photoViewer.r3.invalidate();
        }
        og8 og8Var = photoViewer.U8;
        if (og8Var == null || (um4Var = og8Var.e) == null) {
            return;
        }
        um4Var.I.e(0L);
        if (z) {
            um4Var.L = f;
            sm4 sm4Var = um4Var.q;
            if (sm4Var != null) {
                sm4Var.invalidate();
            }
            mm4 mm4Var = um4Var.o;
            if (mm4Var != null) {
                mm4Var.invalidate();
            }
        }
    }
}
