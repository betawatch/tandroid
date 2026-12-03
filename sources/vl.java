// default package

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class vl extends ImageReceiver {
    public final /* synthetic */ byte K1;
    public final /* synthetic */ Object L1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vl(Object obj, byte b) {
        super(null);
        this.K1 = b;
        this.L1 = obj;
    }

    @Override // org.telegram.messenger.ImageReceiver
    public final boolean h0(Drawable drawable, String str, int i, boolean z, int i2) {
        Runnable runnable;
        byte b = this.K1;
        Object obj = this.L1;
        switch (b) {
            case 0:
                em emVar = (em) obj;
                emVar.j();
                boolean h0 = super.h0(drawable, str, i, z, i2);
                if (emVar.m && C()) {
                    emVar.m = false;
                    pl.e3(new c1(emVar, (byte) 13));
                }
                return h0;
            case 1:
                boolean h02 = super.h0(drawable, str, i, z, i2);
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
                duration.addUpdateListener(new g0(this, (byte) 20));
                duration.start();
                return h02;
            case 2:
            case 3:
            default:
                return super.h0(drawable, str, i, z, i2);
            case 4:
                if (drawable != null && i != 1) {
                    op8.t(((vg6) ((kc0) obj).I).h.animate().alpha(1.0f).translationY(0.0f), k63.k, 250L);
                }
                return super.h0(drawable, str, i, z, i2);
            case 5:
                ob8 ob8Var = (ob8) obj;
                boolean h03 = super.h0(drawable, str, i, z, i2);
                if (i == 1 && (runnable = ob8Var.c1) != null) {
                    runnable.run();
                    ob8Var.c1 = null;
                }
                return h03;
            case 6:
                boolean h04 = super.h0(drawable, str, i, z, i2);
                ((PhotoViewer) obj).u1();
                return h04;
        }
    }

    @Override // org.telegram.messenger.ImageReceiver, mm
    public final void invalidate() {
        byte b = this.K1;
        Object obj = this.L1;
        switch (b) {
            case 0:
                ((em) obj).j();
                super.invalidate();
                break;
            case 2:
                View view = ((v92) obj).b;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 7:
                super.invalidate();
                ezc ezcVar = ((dzc) obj).d0;
                int i = ezc.J1;
                ezcVar.h0();
                break;
            default:
                super.invalidate();
                break;
        }
    }

    @Override // org.telegram.messenger.ImageReceiver
    public final void s0(int[] iArr) {
        sm8 sm8Var;
        switch (this.K1) {
            case 3:
                super.s0(iArr);
                md2 md2Var = (md2) this.L1;
                int[] iArr2 = md2Var.T0;
                iArr2[0] = iArr[0];
                iArr2[1] = iArr[1];
                int M = pl.M(6.0f);
                iArr2[3] = M;
                iArr2[2] = M;
                sd2 sd2Var = md2Var.x2;
                if (sd2Var != null && (sm8Var = sd2Var.m) != null) {
                    sm8Var.b.s0(iArr2);
                    break;
                }
                break;
            default:
                super.s0(iArr);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vl(Object obj, View view, byte b) {
        super(view);
        this.K1 = b;
        this.L1 = obj;
    }
}
