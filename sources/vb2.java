// default package

import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import org.telegram.messenger.video.OldVideoPlayerRewinder;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class vb2 extends OldVideoPlayerRewinder {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ vb2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // org.telegram.messenger.video.OldVideoPlayerRewinder
    public final void onRewindCanceled() {
        um4 um4Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ec2 ec2Var = (ec2) obj;
                ec2Var.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                ec2Var.bc.d(false);
                break;
            default:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                Drawable[] drawableArr = PhotoViewer.d9;
                photoViewer.h1(obtain);
                photoViewer.A1.d(false);
                og8 og8Var = photoViewer.U8;
                if (og8Var != null && (um4Var = og8Var.e) != null) {
                    um4Var.I.d(false);
                    break;
                }
                break;
        }
    }

    @Override // org.telegram.messenger.video.OldVideoPlayerRewinder
    public final void onRewindStart(boolean z) {
        um4 um4Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ec2 ec2Var = (ec2) obj;
                ihc ihcVar = ec2Var.bc;
                ihcVar.n = new t05(this);
                ihcVar.c(false);
                ec2Var.bc.b(!z);
                ec2Var.bc.d(true);
                ec2Var.invalidate();
                break;
            default:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                photoViewer.A1.c(false);
                boolean z2 = !z;
                photoViewer.A1.b(z2);
                photoViewer.A1.d(true);
                photoViewer.f0.invalidate();
                og8 og8Var = photoViewer.U8;
                if (og8Var != null && (um4Var = og8Var.e) != null) {
                    ihc ihcVar2 = um4Var.I;
                    ihcVar2.c(false);
                    ihcVar2.b(z2);
                    ihcVar2.d(true);
                    sm4 sm4Var = um4Var.q;
                    if (sm4Var != null) {
                        sm4Var.invalidate();
                    }
                    mm4 mm4Var = um4Var.o;
                    if (mm4Var != null) {
                        mm4Var.invalidate();
                        break;
                    }
                }
                break;
        }
    }

    @Override // org.telegram.messenger.video.OldVideoPlayerRewinder
    public final void updateRewindProgressUi(long j, float f, boolean z) {
        um4 um4Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ec2 ec2Var = (ec2) obj;
                ec2Var.bc.e(Math.abs(j));
                if (z) {
                    ec2Var.Q5.b0 = f;
                    ec2Var.W3();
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
                og8 og8Var = photoViewer.U8;
                if (og8Var != null && (um4Var = og8Var.e) != null) {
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
                            break;
                        }
                    }
                }
                break;
        }
    }
}
