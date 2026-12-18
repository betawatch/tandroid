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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class zd extends de {
    public xd k;
    public FrameLayout l;
    public FrameLayout m;
    public ValueAnimator n;
    public final /* synthetic */ ee o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zd(ee eeVar) {
        super(eeVar);
        this.o = eeVar;
    }

    @Override // de
    public final void c() {
        ValueAnimator valueAnimator = this.n;
        if (valueAnimator != null) {
            this.n = null;
            valueAnimator.cancel();
        }
    }

    @Override // de
    public final ValueAnimator e() {
        ValueAnimator valueAnimator = this.n;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float f = this.k.b;
        x0 x0Var = new x0(this, new ValueAnimator[]{r0}, (byte) 1);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
        ofFloat.addUpdateListener(new f0(x0Var, (byte) 5));
        ofFloat.setDuration(220L).setInterpolator(i83.g);
        this.n = ofFloat;
        return ofFloat;
    }

    @Override // de
    public final View f() {
        ee eeVar = this.o;
        this.k = new xd(eeVar.getContext());
        FrameLayout frameLayout = new FrameLayout(eeVar.getContext());
        this.l = frameLayout;
        this.k.addView(frameLayout, zdf.c(-1.0f, -1));
        final byte b = 0;
        this.k.setOnClickListener(new View.OnClickListener(this) { // from class: yd
            public final /* synthetic */ zd b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                zd zdVar = this.b;
                switch (b2) {
                    case 0:
                        ee eeVar2 = zdVar.o;
                        if (eeVar2.k1 && eeVar2.l1 && eeVar2.isShowing()) {
                            eeVar2.cancel();
                            break;
                        }
                        break;
                    default:
                        ee eeVar3 = zdVar.o;
                        new vgb(eeVar3.getContext(), eeVar3.S0).show();
                        break;
                }
            }
        });
        if (eeVar.a1 == null) {
            cg0 cg0Var = new cg0(ztc.w0, eeVar.S0, eeVar.getContext());
            eeVar.a1 = cg0Var;
            nkf.a(cg0Var);
            final byte b2 = 1;
            eeVar.a1.setOnClickListener(new View.OnClickListener(this) { // from class: yd
                public final /* synthetic */ zd b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b22 = b2;
                    zd zdVar = this.b;
                    switch (b22) {
                        case 0:
                            ee eeVar2 = zdVar.o;
                            if (eeVar2.k1 && eeVar2.l1 && eeVar2.isShowing()) {
                                eeVar2.cancel();
                                break;
                            }
                            break;
                        default:
                            ee eeVar3 = zdVar.o;
                            new vgb(eeVar3.getContext(), eeVar3.S0).show();
                            break;
                    }
                }
            });
        }
        cm.E2(eeVar.b1);
        cm.E2(eeVar.a1);
        FrameLayout frameLayout2 = new FrameLayout(eeVar.getContext());
        this.m = frameLayout2;
        frameLayout2.setClipChildren(false);
        this.m.addView(eeVar.a1, zdf.c(-2.0f, -2));
        this.l.addView(eeVar.b1, zdf.e(-2, -2, 17));
        this.l.addView(this.m, zdf.d(-2, -2.0f, 49, 0.0f, 16.0f, 0.0f, 0.0f));
        xd xdVar = this.k;
        l0 l0Var = new l0(this, (byte) 8);
        WeakHashMap weakHashMap = c2d.a;
        u1d.i(xdVar, l0Var);
        eeVar.Z0 = this.l;
        return this.k;
    }

    @Override // de
    public final float h() {
        if (this.k == null) {
            return 0.0f;
        }
        return (Color.alpha(r0.a) / 255.0f) * this.k.b;
    }

    @Override // de
    public final View i() {
        return this.l;
    }

    @Override // de
    public final View j() {
        return this.m;
    }

    @Override // de
    public final void l(Window window, boolean z) {
        if (z) {
            cm.T(window);
            ee eeVar = this.o;
            Activity X = cm.X(eeVar.getContext());
            if (X == null || X.getWindow() == null) {
                return;
            }
            Window window2 = X.getWindow();
            kf8 kf8Var = new kf8(window2.getDecorView());
            int i = Build.VERSION.SDK_INT;
            opf godVar = i >= 35 ? new god(window2, kf8Var) : i >= 30 ? new fod(window2, kf8Var) : i >= 26 ? new eod(window2, kf8Var) : new dod(window2, kf8Var);
            boolean z2 = true;
            cm.q3(window, godVar.c() || (window2.getDecorView().getSystemUiVisibility() & TLObject.FLAG_13) != 0);
            if (!godVar.b() && !cm.P0(window2)) {
                z2 = false;
            }
            cm.l3(eeVar, z2);
        }
    }

    @Override // de
    public final boolean m() {
        return Build.VERSION.SDK_INT >= 30 || !this.o.U0;
    }

    @Override // de
    public final void n(int i) {
        ee eeVar = this.o;
        ViewGroup.LayoutParams layoutParams = eeVar.b1.getLayoutParams();
        if (layoutParams == null || layoutParams.width == i) {
            return;
        }
        layoutParams.width = i;
        eeVar.b1.requestLayout();
    }

    @Override // de
    public final void o(View view) {
        this.o.setContentView(view, new ViewGroup.LayoutParams(-1, -1));
    }

    @Override // de
    public final void p(WindowManager.LayoutParams layoutParams, boolean z) {
        ee eeVar = this.o;
        float f = eeVar.Q0 ? eeVar.R0 : 0.0f;
        xd xdVar = this.k;
        xdVar.a = lq2.o(-16777216, (int) (255.0f * f));
        xdVar.invalidate();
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
        cm.m(layoutParams);
        if (i2 >= 30) {
            s1b.e(layoutParams);
        }
        eeVar.b1.getLayoutParams().width = eeVar.e();
        if (z) {
            this.i = true;
            layoutParams.windowAnimations = R.style.DialogNoAnimation;
        }
    }

    @Override // de
    public final void q() {
        ValueAnimator valueAnimator = this.n;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float f = this.k.b;
        x0 x0Var = new x0(this, new ValueAnimator[]{r0}, (byte) 1);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 1.0f);
        ofFloat.addUpdateListener(new f0(x0Var, (byte) 5));
        ofFloat.setDuration(220L).setInterpolator(i83.g);
        this.n = ofFloat;
        ofFloat.start();
    }
}
