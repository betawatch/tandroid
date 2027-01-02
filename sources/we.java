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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class we extends af {
    public ue k;
    public FrameLayout l;
    public FrameLayout m;
    public ValueAnimator n;
    public final /* synthetic */ bf o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public we(bf bfVar) {
        super(bfVar);
        this.o = bfVar;
    }

    @Override // af
    public final void c() {
        ValueAnimator valueAnimator = this.n;
        if (valueAnimator != null) {
            this.n = null;
            valueAnimator.cancel();
        }
    }

    @Override // af
    public final ValueAnimator e() {
        ValueAnimator valueAnimator = this.n;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float f = this.k.b;
        x0 x0Var = new x0(this, new ValueAnimator[]{r0}, (byte) 2);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
        ofFloat.addUpdateListener(new f0(x0Var, (byte) 6));
        ofFloat.setDuration(220L).setInterpolator(q33.g);
        this.n = ofFloat;
        return ofFloat;
    }

    @Override // af
    public final View f() {
        bf bfVar = this.o;
        this.k = new ue(bfVar.getContext());
        FrameLayout frameLayout = new FrameLayout(bfVar.getContext());
        this.l = frameLayout;
        this.k.addView(frameLayout, f2i.c(-1.0f, -1));
        final byte b = 0;
        this.k.setOnClickListener(new View.OnClickListener(this) { // from class: ve
            public final /* synthetic */ we b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                we weVar = this.b;
                switch (b2) {
                    case 0:
                        bf bfVar2 = weVar.o;
                        if (bfVar2.k1 && bfVar2.l1 && bfVar2.isShowing()) {
                            bfVar2.cancel();
                            break;
                        }
                        break;
                    default:
                        bf bfVar3 = weVar.o;
                        new exa(bfVar3.getContext(), bfVar3.S0).show();
                        break;
                }
            }
        });
        if (bfVar.a1 == null) {
            ag0 ag0Var = new ag0(yhf.w0, bfVar.S0, bfVar.getContext());
            bfVar.a1 = ag0Var;
            bai.a(ag0Var);
            final byte b2 = 1;
            bfVar.a1.setOnClickListener(new View.OnClickListener(this) { // from class: ve
                public final /* synthetic */ we b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b22 = b2;
                    we weVar = this.b;
                    switch (b22) {
                        case 0:
                            bf bfVar2 = weVar.o;
                            if (bfVar2.k1 && bfVar2.l1 && bfVar2.isShowing()) {
                                bfVar2.cancel();
                                break;
                            }
                            break;
                        default:
                            bf bfVar3 = weVar.o;
                            new exa(bfVar3.getContext(), bfVar3.S0).show();
                            break;
                    }
                }
            });
        }
        pm.F2(bfVar.b1);
        pm.F2(bfVar.a1);
        FrameLayout frameLayout2 = new FrameLayout(bfVar.getContext());
        this.m = frameLayout2;
        frameLayout2.setClipChildren(false);
        this.m.addView(bfVar.a1, f2i.c(-2.0f, -2));
        this.l.addView(bfVar.b1, f2i.e(-2, -2, 17));
        this.l.addView(this.m, f2i.d(-2, -2.0f, 49, 0.0f, 16.0f, 0.0f, 0.0f));
        ue ueVar = this.k;
        l0 l0Var = new l0(this, (byte) 10);
        WeakHashMap weakHashMap = eqf.a;
        wpf.i(ueVar, l0Var);
        bfVar.Z0 = this.l;
        return this.k;
    }

    @Override // af
    public final float h() {
        if (this.k == null) {
            return 0.0f;
        }
        return (Color.alpha(r0.a) / 255.0f) * this.k.b;
    }

    @Override // af
    public final View i() {
        return this.l;
    }

    @Override // af
    public final View j() {
        return this.m;
    }

    @Override // af
    public final void l(Window window, boolean z) {
        if (z) {
            pm.T(window);
            bf bfVar = this.o;
            Activity X = pm.X(bfVar.getContext());
            if (X == null || X.getWindow() == null) {
                return;
            }
            Window window2 = X.getWindow();
            cla claVar = new cla(window2.getDecorView());
            int i = Build.VERSION.SDK_INT;
            ufi qbgVar = i >= 35 ? new qbg(window2, claVar) : i >= 30 ? new pbg(window2, claVar) : i >= 26 ? new obg(window2, claVar) : new nbg(window2, claVar);
            boolean z2 = true;
            pm.s3(window, qbgVar.c() || (window2.getDecorView().getSystemUiVisibility() & TLObject.FLAG_13) != 0);
            if (!qbgVar.b() && !pm.Q0(window2)) {
                z2 = false;
            }
            pm.n3(bfVar, z2);
        }
    }

    @Override // af
    public final boolean m() {
        return Build.VERSION.SDK_INT >= 30 || !this.o.U0;
    }

    @Override // af
    public final void n(int i) {
        bf bfVar = this.o;
        ViewGroup.LayoutParams layoutParams = bfVar.b1.getLayoutParams();
        if (layoutParams == null || layoutParams.width == i) {
            return;
        }
        layoutParams.width = i;
        bfVar.b1.requestLayout();
    }

    @Override // af
    public final void o(View view) {
        this.o.setContentView(view, new ViewGroup.LayoutParams(-1, -1));
    }

    @Override // af
    public final void p(WindowManager.LayoutParams layoutParams, boolean z) {
        bf bfVar = this.o;
        float f = bfVar.Q0 ? bfVar.R0 : 0.0f;
        ue ueVar = this.k;
        ueVar.a = im2.p(-16777216, (int) (255.0f * f));
        ueVar.invalidate();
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
        pm.m(layoutParams);
        if (i2 >= 30) {
            fia.e(layoutParams);
        }
        bfVar.b1.getLayoutParams().width = bfVar.e();
        if (z) {
            this.i = true;
            layoutParams.windowAnimations = R.style.DialogNoAnimation;
        }
    }

    @Override // af
    public final void q() {
        ValueAnimator valueAnimator = this.n;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float f = this.k.b;
        x0 x0Var = new x0(this, new ValueAnimator[]{r0}, (byte) 2);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 1.0f);
        ofFloat.addUpdateListener(new f0(x0Var, (byte) 6));
        ofFloat.setDuration(220L).setInterpolator(q33.g);
        this.n = ofFloat;
        ofFloat.start();
    }
}
