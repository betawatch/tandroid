// default package

import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import org.telegram.messenger.video.VideoFramesRewinder;
import org.telegram.messenger.video.VideoPlayerRewinder;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ws8 extends VideoPlayerRewinder {
    public final /* synthetic */ PhotoViewer a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ws8(PhotoViewer photoViewer, VideoFramesRewinder videoFramesRewinder) {
        super(videoFramesRewinder);
        this.a = photoViewer;
    }

    @Override // org.telegram.messenger.video.VideoPlayerRewinder
    public final void onRewindCanceled() {
        su4 su4Var;
        MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
        Drawable[] drawableArr = PhotoViewer.i9;
        PhotoViewer photoViewer = this.a;
        photoViewer.i1(obtain);
        photoViewer.D1.d(false);
        lv8 lv8Var = photoViewer.Z8;
        if (lv8Var == null || (su4Var = lv8Var.e) == null) {
            return;
        }
        su4Var.J.d(false);
    }

    @Override // org.telegram.messenger.video.VideoPlayerRewinder
    public final void onRewindStart(boolean z) {
        su4 su4Var;
        PhotoViewer photoViewer = this.a;
        photoViewer.D1.c(false);
        boolean z2 = !z;
        photoViewer.D1.b(z2);
        photoViewer.D1.d(true);
        photoViewer.i0.invalidate();
        lv8 lv8Var = photoViewer.Z8;
        if (lv8Var == null || (su4Var = lv8Var.e) == null) {
            return;
        }
        t0d t0dVar = su4Var.J;
        t0dVar.c(false);
        t0dVar.b(z2);
        t0dVar.d(true);
        dd ddVar = su4Var.r;
        if (ddVar != null) {
            ddVar.invalidate();
        }
        lu4 lu4Var = su4Var.p;
        if (lu4Var != null) {
            lu4Var.invalidate();
        }
    }

    @Override // org.telegram.messenger.video.VideoPlayerRewinder
    public final void updateRewindProgressUi(long j, float f, boolean z) {
        su4 su4Var;
        PhotoViewer photoViewer = this.a;
        photoViewer.D1.e(Math.abs(j));
        if (z) {
            photoViewer.t3.h(false, f);
            photoViewer.u3.invalidate();
        }
        lv8 lv8Var = photoViewer.Z8;
        if (lv8Var == null || (su4Var = lv8Var.e) == null) {
            return;
        }
        su4Var.J.e(0L);
        if (z) {
            su4Var.M = f;
            dd ddVar = su4Var.r;
            if (ddVar != null) {
                ddVar.invalidate();
            }
            lu4 lu4Var = su4Var.p;
            if (lu4Var != null) {
                lu4Var.invalidate();
            }
        }
    }
}
