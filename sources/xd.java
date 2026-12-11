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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class xd extends be {
    public vd k;
    public FrameLayout l;
    public FrameLayout m;
    public ValueAnimator n;
    public final /* synthetic */ ce o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xd(ce ceVar) {
        super(ceVar);
        this.o = ceVar;
    }

    @Override // be
    public final void c() {
        ValueAnimator valueAnimator = this.n;
        if (valueAnimator != null) {
            this.n = null;
            valueAnimator.cancel();
        }
    }

    @Override // be
    public final ValueAnimator e() {
        ValueAnimator valueAnimator = this.n;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float f = this.k.b;
        y0 y0Var = new y0(this, new ValueAnimator[]{r0}, (byte) 1);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
        ofFloat.addUpdateListener(new g0(y0Var, (byte) 5));
        ofFloat.setDuration(220L).setInterpolator(r63.g);
        this.n = ofFloat;
        return ofFloat;
    }

    @Override // be
    public final View f() {
        ce ceVar = this.o;
        this.k = new vd(ceVar.getContext());
        FrameLayout frameLayout = new FrameLayout(ceVar.getContext());
        this.l = frameLayout;
        this.k.addView(frameLayout, b1f.c(-1.0f, -1));
        final byte b = 0;
        this.k.setOnClickListener(new View.OnClickListener(this) { // from class: wd
            public final /* synthetic */ xd b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                xd xdVar = this.b;
                switch (b2) {
                    case 0:
                        ce ceVar2 = xdVar.o;
                        if (ceVar2.h1 && ceVar2.i1 && ceVar2.isShowing()) {
                            ceVar2.cancel();
                            break;
                        }
                        break;
                    default:
                        ce ceVar3 = xdVar.o;
                        new j7b(ceVar3.getContext(), ceVar3.P0).show();
                        break;
                }
            }
        });
        if (ceVar.X0 == null) {
            qf0 qf0Var = new qf0(djc.t0, ceVar.P0, ceVar.getContext());
            ceVar.X0 = qf0Var;
            n7f.a(qf0Var);
            final byte b2 = 1;
            ceVar.X0.setOnClickListener(new View.OnClickListener(this) { // from class: wd
                public final /* synthetic */ xd b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b22 = b2;
                    xd xdVar = this.b;
                    switch (b22) {
                        case 0:
                            ce ceVar2 = xdVar.o;
                            if (ceVar2.h1 && ceVar2.i1 && ceVar2.isShowing()) {
                                ceVar2.cancel();
                                break;
                            }
                            break;
                        default:
                            ce ceVar3 = xdVar.o;
                            new j7b(ceVar3.getContext(), ceVar3.P0).show();
                            break;
                    }
                }
            });
        }
        am.E2(ceVar.Y0);
        am.E2(ceVar.X0);
        FrameLayout frameLayout2 = new FrameLayout(ceVar.getContext());
        this.m = frameLayout2;
        frameLayout2.setClipChildren(false);
        this.m.addView(ceVar.X0, b1f.c(-2.0f, -2));
        this.l.addView(ceVar.Y0, b1f.e(-2, -2, 17));
        this.l.addView(this.m, b1f.d(-2, -2.0f, 49, 0.0f, 16.0f, 0.0f, 0.0f));
        vd vdVar = this.k;
        m0 m0Var = new m0(this, (byte) 8);
        WeakHashMap weakHashMap = qpc.a;
        ipc.i(vdVar, m0Var);
        ceVar.W0 = this.l;
        return this.k;
    }

    @Override // be
    public final float h() {
        if (this.k == null) {
            return 0.0f;
        }
        return (Color.alpha(r0.a) / 255.0f) * this.k.b;
    }

    @Override // be
    public final View i() {
        return this.l;
    }

    @Override // be
    public final View j() {
        return this.m;
    }

    @Override // be
    public final void l(Window window, boolean z) {
        if (z) {
            am.T(window);
            ce ceVar = this.o;
            Activity X = am.X(ceVar.getContext());
            if (X == null || X.getWindow() == null) {
                return;
            }
            Window window2 = X.getWindow();
            q79 q79Var = new q79(window2.getDecorView());
            int i = Build.VERSION.SDK_INT;
            kcf obdVar = i >= 35 ? new obd(window2, q79Var) : i >= 30 ? new nbd(window2, q79Var) : i >= 26 ? new mbd(window2, q79Var) : new lbd(window2, q79Var);
            boolean z2 = true;
            am.q3(window, obdVar.c() || (window2.getDecorView().getSystemUiVisibility() & TLObject.FLAG_13) != 0);
            if (!obdVar.b() && !am.P0(window2)) {
                z2 = false;
            }
            am.l3(ceVar, z2);
        }
    }

    @Override // be
    public final boolean m() {
        return Build.VERSION.SDK_INT >= 30 || !this.o.R0;
    }

    @Override // be
    public final void n(int i) {
        ce ceVar = this.o;
        ViewGroup.LayoutParams layoutParams = ceVar.Y0.getLayoutParams();
        if (layoutParams == null || layoutParams.width == i) {
            return;
        }
        layoutParams.width = i;
        ceVar.Y0.requestLayout();
    }

    @Override // be
    public final void o(View view) {
        this.o.setContentView(view, new ViewGroup.LayoutParams(-1, -1));
    }

    @Override // be
    public final void p(WindowManager.LayoutParams layoutParams, boolean z) {
        ce ceVar = this.o;
        float f = ceVar.N0 ? ceVar.O0 : 0.0f;
        vd vdVar = this.k;
        vdVar.a = vo2.o(-16777216, (int) (255.0f * f));
        vdVar.invalidate();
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
        am.m(layoutParams);
        if (i2 >= 30) {
            ksa.e(layoutParams);
        }
        ceVar.Y0.getLayoutParams().width = ceVar.e();
        if (z) {
            this.i = true;
            layoutParams.windowAnimations = R.style.DialogNoAnimation;
        }
    }

    @Override // be
    public final void q() {
        ValueAnimator valueAnimator = this.n;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float f = this.k.b;
        y0 y0Var = new y0(this, new ValueAnimator[]{r0}, (byte) 1);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 1.0f);
        ofFloat.addUpdateListener(new g0(y0Var, (byte) 5));
        ofFloat.setDuration(220L).setInterpolator(r63.g);
        this.n = ofFloat;
        ofFloat.start();
    }
}
