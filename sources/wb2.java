// default package

import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import org.telegram.messenger.video.OldVideoPlayerRewinder;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class wb2 extends OldVideoPlayerRewinder {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ wb2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // org.telegram.messenger.video.OldVideoPlayerRewinder
    public final void onRewindCanceled() {
        zm4 zm4Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                fc2 fc2Var = (fc2) obj;
                fc2Var.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                fc2Var.bc.d(false);
                break;
            default:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                Drawable[] drawableArr = PhotoViewer.e9;
                photoViewer.h1(obtain);
                photoViewer.A1.d(false);
                wh8 wh8Var = photoViewer.V8;
                if (wh8Var != null && (zm4Var = wh8Var.e) != null) {
                    zm4Var.I.d(false);
                    break;
                }
                break;
        }
    }

    @Override // org.telegram.messenger.video.OldVideoPlayerRewinder
    public final void onRewindStart(boolean z) {
        zm4 zm4Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                fc2 fc2Var = (fc2) obj;
                qic qicVar = fc2Var.bc;
                qicVar.n = new o15(this);
                qicVar.c(false);
                fc2Var.bc.b(!z);
                fc2Var.bc.d(true);
                fc2Var.invalidate();
                break;
            default:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                photoViewer.A1.c(false);
                boolean z2 = !z;
                photoViewer.A1.b(z2);
                photoViewer.A1.d(true);
                photoViewer.f0.invalidate();
                wh8 wh8Var = photoViewer.V8;
                if (wh8Var != null && (zm4Var = wh8Var.e) != null) {
                    qic qicVar2 = zm4Var.I;
                    qicVar2.c(false);
                    qicVar2.b(z2);
                    qicVar2.d(true);
                    xm4 xm4Var = zm4Var.q;
                    if (xm4Var != null) {
                        xm4Var.invalidate();
                    }
                    rm4 rm4Var = zm4Var.o;
                    if (rm4Var != null) {
                        rm4Var.invalidate();
                        break;
                    }
                }
                break;
        }
    }

    @Override // org.telegram.messenger.video.OldVideoPlayerRewinder
    public final void updateRewindProgressUi(long j, float f, boolean z) {
        zm4 zm4Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                fc2 fc2Var = (fc2) obj;
                fc2Var.bc.e(Math.abs(j));
                if (z) {
                    fc2Var.Q5.b0 = f;
                    fc2Var.W3();
                    break;
                }
                break;
            default:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                photoViewer.A1.e(Math.abs(j));
                if (z) {
                    photoViewer.q3.h(false, f);
                    photoViewer.r3.invalidate();
                }
                wh8 wh8Var = photoViewer.V8;
                if (wh8Var != null && (zm4Var = wh8Var.e) != null) {
                    zm4Var.I.e(0L);
                    if (z) {
                        zm4Var.L = f;
                        xm4 xm4Var = zm4Var.q;
                        if (xm4Var != null) {
                            xm4Var.invalidate();
                        }
                        rm4 rm4Var = zm4Var.o;
                        if (rm4Var != null) {
                            rm4Var.invalidate();
                            break;
                        }
                    }
                }
                break;
        }
    }
}
