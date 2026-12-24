// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.Color;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import java.util.WeakHashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class yd extends ce {
    public wd k;
    public FrameLayout l;
    public FrameLayout m;
    public ValueAnimator n;
    public final /* synthetic */ de o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yd(de deVar) {
        super(deVar);
        this.o = deVar;
    }

    @Override // ce
    public final void c() {
        ValueAnimator valueAnimator = this.n;
        if (valueAnimator != null) {
            this.n = null;
            valueAnimator.cancel();
        }
    }

    @Override // ce
    public final ValueAnimator e() {
        ValueAnimator valueAnimator = this.n;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float f = this.k.b;
        y0 y0Var = new y0(this, new ValueAnimator[]{r0}, (byte) 1);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
        ofFloat.addUpdateListener(new g0(y0Var, (byte) 5));
        ofFloat.setDuration(220L).setInterpolator(a73.g);
        this.n = ofFloat;
        return ofFloat;
    }

    @Override // ce
    public final View f() {
        de deVar = this.o;
        this.k = new wd(deVar.getContext());
        FrameLayout frameLayout = new FrameLayout(deVar.getContext());
        this.l = frameLayout;
        this.k.addView(frameLayout, o6f.c(-1.0f, -1));
        final byte b = 0;
        this.k.setOnClickListener(new View.OnClickListener(this) { // from class: xd
            public final /* synthetic */ yd b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                yd ydVar = this.b;
                switch (b2) {
                    case 0:
                        de deVar2 = ydVar.o;
                        if (deVar2.h1 && deVar2.i1 && deVar2.isShowing()) {
                            deVar2.cancel();
                            break;
                        }
                        break;
                    default:
                        de deVar3 = ydVar.o;
                        new vab(deVar3.getContext(), deVar3.P0).show();
                        break;
                }
            }
        });
        if (deVar.X0 == null) {
            rf0 rf0Var = new rf0(znc.t0, deVar.P0, deVar.getContext());
            deVar.X0 = rf0Var;
            cdf.a(rf0Var);
            final byte b2 = 1;
            deVar.X0.setOnClickListener(new View.OnClickListener(this) { // from class: xd
                public final /* synthetic */ yd b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b22 = b2;
                    yd ydVar = this.b;
                    switch (b22) {
                        case 0:
                            de deVar2 = ydVar.o;
                            if (deVar2.h1 && deVar2.i1 && deVar2.isShowing()) {
                                deVar2.cancel();
                                break;
                            }
                            break;
                        default:
                            de deVar3 = ydVar.o;
                            new vab(deVar3.getContext(), deVar3.P0).show();
                            break;
                    }
                }
            });
        }
        bm.F2(deVar.Y0);
        bm.F2(deVar.X0);
        FrameLayout frameLayout2 = new FrameLayout(deVar.getContext());
        this.m = frameLayout2;
        frameLayout2.setClipChildren(false);
        this.m.addView(deVar.X0, o6f.c(-2.0f, -2));
        this.l.addView(deVar.Y0, o6f.e(-2, -2, 17));
        this.l.addView(this.m, o6f.d(-2, -2.0f, 49, 0.0f, 16.0f, 0.0f, 0.0f));
        wd wdVar = this.k;
        m0 m0Var = new m0(this, (byte) 8);
        WeakHashMap weakHashMap = cvc.a;
        uuc.i(wdVar, m0Var);
        deVar.W0 = this.l;
        return this.k;
    }

    @Override // ce
    public final float h() {
        if (this.k == null) {
            return 0.0f;
        }
        return (Color.alpha(r0.a) / 255.0f) * this.k.b;
    }

    @Override // ce
    public final View i() {
        return this.l;
    }

    @Override // ce
    public final View j() {
        return this.m;
    }

    @Override // ce
    public final void l(Window window, boolean z) {
        if (z) {
            bm.T(window);
            de deVar = this.o;
            Activity X = bm.X(deVar.getContext());
            if (X == null || X.getWindow() == null) {
                return;
            }
            Window window2 = X.getWindow();
            wh8 wh8Var = new wh8(window2.getDecorView());
            int i = Build.VERSION.SDK_INT;
            xhf fhdVar = i >= 35 ? new fhd(window2, wh8Var) : i >= 30 ? new ehd(window2, wh8Var) : i >= 26 ? new dhd(window2, wh8Var) : new chd(window2, wh8Var);
            boolean z2 = true;
            bm.r3(window, fhdVar.c() || (window2.getDecorView().getSystemUiVisibility() & TLObject.FLAG_13) != 0);
            if (!fhdVar.b() && !bm.Q0(window2)) {
                z2 = false;
            }
            bm.m3(deVar, z2);
        }
    }

    @Override // ce
    public final boolean m() {
        return Build.VERSION.SDK_INT >= 30 || !this.o.R0;
    }

    @Override // ce
    public final void n(int i) {
        de deVar = this.o;
        ViewGroup.LayoutParams layoutParams = deVar.Y0.getLayoutParams();
        if (layoutParams == null || layoutParams.width == i) {
            return;
        }
        layoutParams.width = i;
        deVar.Y0.requestLayout();
    }

    @Override // ce
    public final void o(View view) {
        this.o.setContentView(view, new ViewGroup.LayoutParams(-1, -1));
    }

    @Override // ce
    public final void p(WindowManager.LayoutParams layoutParams, boolean z) {
        de deVar = this.o;
        float f = deVar.N0 ? deVar.O0 : 0.0f;
        wd wdVar = this.k;
        wdVar.a = fp2.p(-16777216, (int) (255.0f * f));
        wdVar.invalidate();
        layoutParams.width = -1;
        layoutParams.height = -1;
        int i = layoutParams.flags & (-3);
        layoutParams.flags = i;
        layoutParams.dimAmount = z ? 0.0f : f;
        layoutParams.flags = (-2147483392) | i;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 30) {
            layoutParams.flags = i | (-2147417856);
        }
        bm.m(layoutParams);
        if (i2 >= 30) {
            qva.e(layoutParams);
        }
        deVar.Y0.getLayoutParams().width = deVar.e();
        if (z) {
            this.i = true;
            layoutParams.windowAnimations = R.style.DialogNoAnimation;
        }
    }

    @Override // ce
    public final void q() {
        ValueAnimator valueAnimator = this.n;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float f = this.k.b;
        y0 y0Var = new y0(this, new ValueAnimator[]{r0}, (byte) 1);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 1.0f);
        ofFloat.addUpdateListener(new g0(y0Var, (byte) 5));
        ofFloat.setDuration(220L).setInterpolator(a73.g);
        this.n = ofFloat;
        ofFloat.start();
    }
}
