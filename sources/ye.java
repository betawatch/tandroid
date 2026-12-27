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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ye extends cf {
    public we k;
    public FrameLayout l;
    public FrameLayout m;
    public ValueAnimator n;
    public final /* synthetic */ df o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ye(df dfVar) {
        super(dfVar);
        this.o = dfVar;
    }

    @Override // cf
    public final void c() {
        ValueAnimator valueAnimator = this.n;
        if (valueAnimator != null) {
            this.n = null;
            valueAnimator.cancel();
        }
    }

    @Override // cf
    public final ValueAnimator e() {
        ValueAnimator valueAnimator = this.n;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float f = this.k.b;
        x0 x0Var = new x0(this, new ValueAnimator[]{r0}, (byte) 2);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
        ofFloat.addUpdateListener(new f0(x0Var, (byte) 6));
        ofFloat.setDuration(220L).setInterpolator(d93.g);
        this.n = ofFloat;
        return ofFloat;
    }

    @Override // cf
    public final View f() {
        df dfVar = this.o;
        this.k = new we(dfVar.getContext());
        FrameLayout frameLayout = new FrameLayout(dfVar.getContext());
        this.l = frameLayout;
        this.k.addView(frameLayout, tzg.c(-1.0f, -1));
        final byte b = 0;
        this.k.setOnClickListener(new View.OnClickListener(this) { // from class: xe
            public final /* synthetic */ ye b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                ye yeVar = this.b;
                switch (b2) {
                    case 0:
                        df dfVar2 = yeVar.o;
                        if (dfVar2.k1 && dfVar2.l1 && dfVar2.isShowing()) {
                            dfVar2.cancel();
                            break;
                        }
                        break;
                    default:
                        df dfVar3 = yeVar.o;
                        new mib(dfVar3.getContext(), dfVar3.S0).show();
                        break;
                }
            }
        });
        if (dfVar.a1 == null) {
            ah0 ah0Var = new ah0(mfe.w0, dfVar.S0, dfVar.getContext());
            dfVar.a1 = ah0Var;
            m6h.a(ah0Var);
            final byte b2 = 1;
            dfVar.a1.setOnClickListener(new View.OnClickListener(this) { // from class: xe
                public final /* synthetic */ ye b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b22 = b2;
                    ye yeVar = this.b;
                    switch (b22) {
                        case 0:
                            df dfVar2 = yeVar.o;
                            if (dfVar2.k1 && dfVar2.l1 && dfVar2.isShowing()) {
                                dfVar2.cancel();
                                break;
                            }
                            break;
                        default:
                            df dfVar3 = yeVar.o;
                            new mib(dfVar3.getContext(), dfVar3.S0).show();
                            break;
                    }
                }
            });
        }
        an.F2(dfVar.b1);
        an.F2(dfVar.a1);
        FrameLayout frameLayout2 = new FrameLayout(dfVar.getContext());
        this.m = frameLayout2;
        frameLayout2.setClipChildren(false);
        this.m.addView(dfVar.a1, tzg.c(-2.0f, -2));
        this.l.addView(dfVar.b1, tzg.e(-2, -2, 17));
        this.l.addView(this.m, tzg.d(-2, -2.0f, 49, 0.0f, 16.0f, 0.0f, 0.0f));
        we weVar = this.k;
        l0 l0Var = new l0(this, (byte) 10);
        WeakHashMap weakHashMap = sne.a;
        kne.i(weVar, l0Var);
        dfVar.Z0 = this.l;
        return this.k;
    }

    @Override // cf
    public final float h() {
        if (this.k == null) {
            return 0.0f;
        }
        return (Color.alpha(r0.a) / 255.0f) * this.k.b;
    }

    @Override // cf
    public final View i() {
        return this.l;
    }

    @Override // cf
    public final View j() {
        return this.m;
    }

    @Override // cf
    public final void l(Window window, boolean z) {
        if (z) {
            an.T(window);
            df dfVar = this.o;
            Activity X = an.X(dfVar.getContext());
            if (X == null || X.getWindow() == null) {
                return;
            }
            Window window2 = X.getWindow();
            g9a g9aVar = new g9a(window2.getDecorView());
            int i = Build.VERSION.SDK_INT;
            mbh aafVar = i >= 35 ? new aaf(window2, g9aVar) : i >= 30 ? new z9f(window2, g9aVar) : i >= 26 ? new y9f(window2, g9aVar) : new x9f(window2, g9aVar);
            boolean z2 = true;
            an.s3(window, aafVar.c() || (window2.getDecorView().getSystemUiVisibility() & TLObject.FLAG_13) != 0);
            if (!aafVar.b() && !an.Q0(window2)) {
                z2 = false;
            }
            an.n3(dfVar, z2);
        }
    }

    @Override // cf
    public final boolean m() {
        return Build.VERSION.SDK_INT >= 30 || !this.o.U0;
    }

    @Override // cf
    public final void n(int i) {
        df dfVar = this.o;
        ViewGroup.LayoutParams layoutParams = dfVar.b1.getLayoutParams();
        if (layoutParams == null || layoutParams.width == i) {
            return;
        }
        layoutParams.width = i;
        dfVar.b1.requestLayout();
    }

    @Override // cf
    public final void o(View view) {
        this.o.setContentView(view, new ViewGroup.LayoutParams(-1, -1));
    }

    @Override // cf
    public final void p(WindowManager.LayoutParams layoutParams, boolean z) {
        df dfVar = this.o;
        float f = dfVar.Q0 ? dfVar.R0 : 0.0f;
        we weVar = this.k;
        weVar.a = gr2.p(-16777216, (int) (255.0f * f));
        weVar.invalidate();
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
        an.m(layoutParams);
        if (i2 >= 30) {
            y2b.e(layoutParams);
        }
        dfVar.b1.getLayoutParams().width = dfVar.e();
        if (z) {
            this.i = true;
            layoutParams.windowAnimations = R.style.DialogNoAnimation;
        }
    }

    @Override // cf
    public final void q() {
        ValueAnimator valueAnimator = this.n;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float f = this.k.b;
        x0 x0Var = new x0(this, new ValueAnimator[]{r0}, (byte) 2);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 1.0f);
        ofFloat.addUpdateListener(new f0(x0Var, (byte) 6));
        ofFloat.setDuration(220L).setInterpolator(d93.g);
        this.n = ofFloat;
        ofFloat.start();
    }
}
