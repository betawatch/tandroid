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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ze extends df {
    public xe k;
    public FrameLayout l;
    public FrameLayout m;
    public ValueAnimator n;
    public final /* synthetic */ ef o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ze(ef efVar) {
        super(efVar);
        this.o = efVar;
    }

    @Override // df
    public final void c() {
        ValueAnimator valueAnimator = this.n;
        if (valueAnimator != null) {
            this.n = null;
            valueAnimator.cancel();
        }
    }

    @Override // df
    public final ValueAnimator e() {
        ValueAnimator valueAnimator = this.n;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float f = this.k.b;
        x0 x0Var = new x0(this, new ValueAnimator[]{r0}, (byte) 2);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
        ofFloat.addUpdateListener(new f0(x0Var, (byte) 6));
        ofFloat.setDuration(220L).setInterpolator(m93.g);
        this.n = ofFloat;
        return ofFloat;
    }

    @Override // df
    public final View f() {
        ef efVar = this.o;
        this.k = new xe(efVar.getContext());
        FrameLayout frameLayout = new FrameLayout(efVar.getContext());
        this.l = frameLayout;
        this.k.addView(frameLayout, mgf.c(-1.0f, -1));
        final byte b = 0;
        this.k.setOnClickListener(new View.OnClickListener(this) { // from class: ye
            public final /* synthetic */ ze b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                ze zeVar = this.b;
                switch (b2) {
                    case 0:
                        ef efVar2 = zeVar.o;
                        if (efVar2.k1 && efVar2.l1 && efVar2.isShowing()) {
                            efVar2.cancel();
                            break;
                        }
                        break;
                    default:
                        ef efVar3 = zeVar.o;
                        new tib(efVar3.getContext(), efVar3.S0).show();
                        break;
                }
            }
        });
        if (efVar.a1 == null) {
            dh0 dh0Var = new dh0(hwc.w0, efVar.S0, efVar.getContext());
            efVar.a1 = dh0Var;
            anf.a(dh0Var);
            final byte b2 = 1;
            efVar.a1.setOnClickListener(new View.OnClickListener(this) { // from class: ye
                public final /* synthetic */ ze b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b22 = b2;
                    ze zeVar = this.b;
                    switch (b22) {
                        case 0:
                            ef efVar2 = zeVar.o;
                            if (efVar2.k1 && efVar2.l1 && efVar2.isShowing()) {
                                efVar2.cancel();
                                break;
                            }
                            break;
                        default:
                            ef efVar3 = zeVar.o;
                            new tib(efVar3.getContext(), efVar3.S0).show();
                            break;
                    }
                }
            });
        }
        cn.F2(efVar.b1);
        cn.F2(efVar.a1);
        FrameLayout frameLayout2 = new FrameLayout(efVar.getContext());
        this.m = frameLayout2;
        frameLayout2.setClipChildren(false);
        this.m.addView(efVar.a1, mgf.c(-2.0f, -2));
        this.l.addView(efVar.b1, mgf.e(-2, -2, 17));
        this.l.addView(this.m, mgf.d(-2, -2.0f, 49, 0.0f, 16.0f, 0.0f, 0.0f));
        xe xeVar = this.k;
        l0 l0Var = new l0(this, (byte) 10);
        WeakHashMap weakHashMap = m4d.a;
        e4d.i(xeVar, l0Var);
        efVar.Z0 = this.l;
        return this.k;
    }

    @Override // df
    public final float h() {
        if (this.k == null) {
            return 0.0f;
        }
        return (Color.alpha(r0.a) / 255.0f) * this.k.b;
    }

    @Override // df
    public final View i() {
        return this.l;
    }

    @Override // df
    public final View j() {
        return this.m;
    }

    @Override // df
    public final void l(Window window, boolean z) {
        if (z) {
            cn.T(window);
            ef efVar = this.o;
            Activity X = cn.X(efVar.getContext());
            if (X == null || X.getWindow() == null) {
                return;
            }
            Window window2 = X.getWindow();
            eg9 eg9Var = new eg9(window2.getDecorView());
            int i = Build.VERSION.SDK_INT;
            bsf vqdVar = i >= 35 ? new vqd(window2, eg9Var) : i >= 30 ? new uqd(window2, eg9Var) : i >= 26 ? new tqd(window2, eg9Var) : new sqd(window2, eg9Var);
            boolean z2 = true;
            cn.r3(window, vqdVar.c() || (window2.getDecorView().getSystemUiVisibility() & TLObject.FLAG_13) != 0);
            if (!vqdVar.b() && !cn.Q0(window2)) {
                z2 = false;
            }
            cn.m3(efVar, z2);
        }
    }

    @Override // df
    public final boolean m() {
        return Build.VERSION.SDK_INT >= 30 || !this.o.U0;
    }

    @Override // df
    public final void n(int i) {
        ef efVar = this.o;
        ViewGroup.LayoutParams layoutParams = efVar.b1.getLayoutParams();
        if (layoutParams == null || layoutParams.width == i) {
            return;
        }
        layoutParams.width = i;
        efVar.b1.requestLayout();
    }

    @Override // df
    public final void o(View view) {
        this.o.setContentView(view, new ViewGroup.LayoutParams(-1, -1));
    }

    @Override // df
    public final void p(WindowManager.LayoutParams layoutParams, boolean z) {
        ef efVar = this.o;
        float f = efVar.Q0 ? efVar.R0 : 0.0f;
        xe xeVar = this.k;
        xeVar.a = or2.p(-16777216, (int) (255.0f * f));
        xeVar.invalidate();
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
        cn.m(layoutParams);
        if (i2 >= 30) {
            g3b.e(layoutParams);
        }
        efVar.b1.getLayoutParams().width = efVar.e();
        if (z) {
            this.i = true;
            layoutParams.windowAnimations = R.style.DialogNoAnimation;
        }
    }

    @Override // df
    public final void q() {
        ValueAnimator valueAnimator = this.n;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float f = this.k.b;
        x0 x0Var = new x0(this, new ValueAnimator[]{r0}, (byte) 2);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 1.0f);
        ofFloat.addUpdateListener(new f0(x0Var, (byte) 6));
        ofFloat.setDuration(220L).setInterpolator(m93.g);
        this.n = ofFloat;
        ofFloat.start();
    }
}
