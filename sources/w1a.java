// default package

import android.app.Activity;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Locale;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class w1a extends FrameLayout {
    public float a;
    public final boolean b;
    public final boolean c;
    public boolean d;
    public int e;
    public final yl4 f;
    public final pta h;
    public final qm n;
    public final /* synthetic */ SecretMediaViewer r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w1a(SecretMediaViewer secretMediaViewer, Activity activity) {
        super(activity);
        this.r = secretMediaViewer;
        this.a = 1.0f;
        this.b = true;
        this.c = true;
        yl4 yl4Var = new yl4(0.0f);
        this.f = yl4Var;
        pta ptaVar = new pta(yl4Var);
        ptaVar.m = dp1.j(0.0f, 750.0f, 1.0f);
        ptaVar.b(new h10(this, (byte) 16));
        this.h = ptaVar;
        this.n = new qm("progress", (byte) 15);
        setWillNotDraw(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f.a = 0.0f;
        this.e = 0;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        SecretMediaViewer secretMediaViewer = this.r;
        secretMediaViewer.P.h(false, secretMediaViewer.E != null ? r1.S() / secretMediaViewer.E.U() : 0.0f);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        Locale locale;
        String format;
        this.d = true;
        SecretMediaViewer secretMediaViewer = this.r;
        ((FrameLayout.LayoutParams) secretMediaViewer.R.getLayoutParams()).rightMargin = hl.M(12.0f);
        this.d = false;
        super.onMeasure(i, i2);
        if8 if8Var = secretMediaViewer.E;
        long j = 0;
        if (if8Var != null) {
            long U = if8Var.U();
            if (U != -9223372036854775807L) {
                j = U;
            }
        }
        long j2 = j / 1000;
        long j3 = j2 / 60;
        if (j3 > 60) {
            locale = Locale.ROOT;
            format = String.format(locale, "%02d:%02d:%02d", Long.valueOf(j3 / 60), Long.valueOf(j3 % 60), Long.valueOf(j2 % 60));
        } else {
            locale = Locale.ROOT;
            format = String.format(locale, "%02d:%02d", Long.valueOf(j3), Long.valueOf(j2 % 60));
        }
        int ceil = (int) Math.ceil(secretMediaViewer.R.getPaint().measureText(String.format(locale, "%1$s / %1$s", format)));
        pta ptaVar = this.h;
        ptaVar.d();
        int i3 = this.e;
        yl4 yl4Var = this.f;
        if (i3 != 0) {
            float f = ceil;
            if (yl4Var.a != f) {
                ptaVar.m.i = f;
                ptaVar.h();
                this.e = ceil;
            }
        }
        rjc rjcVar = secretMediaViewer.P;
        int y = uv6.y(16.0f, getMeasuredWidth(), ceil);
        int measuredHeight = getMeasuredHeight();
        rjcVar.h = y;
        rjcVar.i = measuredHeight;
        View view = rjcVar.v;
        if (view != null) {
            view.invalidate();
        }
        yl4Var.a = ceil;
        this.e = ceil;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.a < 1.0f) {
            return false;
        }
        SecretMediaViewer secretMediaViewer = this.r;
        if (secretMediaViewer.P.e(motionEvent.getX() - hl.M(2.0f), motionEvent.getY(), motionEvent.getAction())) {
            getParent().requestDisallowInterceptTouchEvent(true);
            secretMediaViewer.Q.invalidate();
        }
        return true;
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.d) {
            return;
        }
        super.requestLayout();
    }
}
