// default package

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class vm extends ImageReceiver {
    public final /* synthetic */ byte Q1;
    public final /* synthetic */ Object R1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vm(Object obj, byte b) {
        super(null);
        this.Q1 = b;
        this.R1 = obj;
    }

    @Override // org.telegram.messenger.ImageReceiver
    public final boolean f0(Drawable drawable, String str, int i, boolean z, int i2) {
        Runnable runnable;
        byte b = this.Q1;
        Object obj = this.R1;
        switch (b) {
            case 0:
                en enVar = (en) obj;
                enVar.j();
                boolean f0 = super.f0(drawable, str, i, z, i2);
                if (enVar.m && B()) {
                    enVar.m = false;
                    pm.h3(new b1(enVar, (byte) 17));
                    break;
                }
                break;
            case 1:
                boolean f02 = super.f0(drawable, str, i, z, i2);
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
                duration.addUpdateListener(new f0(this, (byte) 21));
                duration.start();
                break;
            case 3:
                if (drawable != null && i != 1) {
                    qm8.u(((pe6) ((id0) obj).L).h.animate().alpha(1.0f).translationY(0.0f), q33.k, 250L);
                }
                break;
            case 4:
                f98 f98Var = (f98) obj;
                boolean f03 = super.f0(drawable, str, i, z, i2);
                if (i == 1 && (runnable = f98Var.M0) != null) {
                    runnable.run();
                    f98Var.M0 = null;
                    break;
                }
                break;
            case 5:
                boolean f04 = super.f0(drawable, str, i, z, i2);
                ((PhotoViewer) obj).v1();
                break;
            case 6:
                if (drawable != null) {
                    ((p39) obj).c();
                }
                break;
        }
        return super.f0(drawable, str, i, z, i2);
    }

    @Override // org.telegram.messenger.ImageReceiver, mn
    public final void invalidate() {
        byte b = this.Q1;
        Object obj = this.R1;
        switch (b) {
            case 0:
                ((en) obj).j();
                super.invalidate();
                break;
            case 2:
                View view = ((y72) obj).b;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 7:
                ((pkf) obj).invalidate();
                break;
            case 8:
                super.invalidate();
                u1g u1gVar = ((t1g) obj).d0;
                int i = u1g.M1;
                u1gVar.h0();
                break;
            default:
                super.invalidate();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vm(Object obj, View view, byte b) {
        super(view);
        this.Q1 = b;
        this.R1 = obj;
    }
}
