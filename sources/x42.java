// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Bundle;
import android.text.TextPaint;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class x42 extends r32 implements r18 {
    public final ly0 M;
    public boolean N;
    public long O;
    public long P;
    public long Q;
    public int R;
    public long S;
    public int T;
    public String U;
    public boolean V;
    public final r42 W;
    public final ky0 a0;
    public final g3b b0;
    public final c8 c0;
    public final c8 d0;
    public int e0;
    public boolean f0;
    public boolean g0;
    public int h0;
    public boolean i0;
    public boolean j0;
    public final o42 k0;
    public boolean l0;
    public int m0;
    public final Paint n0;
    public boolean o0;
    public int p0;

    public x42(d42 d42Var, f6c f6cVar, Context context) {
        super(d42Var, f6cVar, context);
        this.k0 = new o42(this, (byte) 2);
        this.n0 = new Paint();
        this.p0 = -1;
        g3b a = this.d.k2.C().a(0, R.drawable.ic_ab_other);
        this.b0 = a;
        a.setVisibility(8);
        a.e(R.id.menu_open_bot, R.drawable.msg_bot, on6.M0(2131752887, null));
        c8 e = a.e(R.id.menu_settings, R.drawable.msg_settings, on6.M0(2131752872, null));
        this.c0 = e;
        e.setVisibility(8);
        a.e(R.id.menu_reload_page, R.drawable.msg_retry, on6.M0(2131752886, null));
        c8 e2 = a.e(R.id.menu_add_to_home_screen_bot, R.drawable.msg_home, on6.M0(2131754383, null));
        this.d0 = e2;
        e2.setVisibility(8);
        a.e(R.id.menu_tos_bot, R.drawable.menu_intro, on6.M0(2131752869, null));
        a.e(R.id.menu_report_bot, R.drawable.msg_report, on6.M0(2131752885, null));
        a.e(R.id.menu_delete_bot, R.drawable.msg_delete, on6.M0(2131752890, null));
        ly0 ly0Var = new ly0(this, context, f6cVar, j6c.u0(j6c.b5, this.c), (byte) 1);
        this.M = ly0Var;
        ky0 ky0Var = new ky0((byte) 1, context, this);
        this.a0 = ky0Var;
        ky0Var.addView(ly0Var, zdf.c(-1.0f, -1));
        ky0Var.setScrollListener(new o42(this, (byte) 3));
        ky0Var.setScrollEndListener(new o42(this, (byte) 4));
        ky0Var.setDelegate(new p42(this));
        ky0Var.setIsKeyboardVisible(new p42(this));
        addView(ky0Var, zdf.c(-1.0f, -1));
        r42 r42Var = new r42(context, f6cVar);
        this.W = r42Var;
        addView(r42Var, zdf.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 84.0f));
        ly0Var.setWebViewProgressListener(new fx(this, (byte) 5));
        v18.e().b(this, v18.s4);
    }

    private int getCaptureColor() {
        return this.g0 ? this.h0 : j6c.u0(j6c.b5, this.c);
    }

    @Override // r32
    public final void A(boolean z) {
        if (this.j0) {
            return;
        }
        this.b0.setVisibility(z ? 0 : 8);
    }

    @Override // r32
    public final void B() {
        this.d.u(false, false);
    }

    @Override // r32
    public final void C() {
        if (this.j0) {
            return;
        }
        this.f0 = false;
        ly0 ly0Var = this.M;
        if (ly0Var.a0) {
            ly0Var.f();
            this.V = true;
        }
    }

    @Override // r32
    public final void H(boolean z) {
        if (z) {
            ky0 ky0Var = this.a0;
            float topActionBarOffsetY = ky0Var.getTopActionBarOffsetY() + (-ky0Var.getOffsetY());
            if (ky0Var.getSwipeOffsetY() != topActionBarOffsetY) {
                ky0Var.d(topActionBarOffsetY);
            }
        }
    }

    @Override // r32
    public final void I(int i) {
        ly0 ly0Var = this.M;
        if (i == -1) {
            if (ly0Var.A()) {
                return;
            }
            c0();
            return;
        }
        d42 d42Var = this.d;
        if (i == R.id.menu_open_bot) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", this.O);
            d42Var.n1.presentFragment(new zw1(bundle));
            d42Var.dismiss();
            return;
        }
        int i2 = 0;
        if (i == R.id.menu_reload_page) {
            if (ly0Var.getWebView() != null) {
                ly0Var.getWebView().animate().cancel();
                ly0Var.getWebView().animate().alpha(0.0f).start();
            }
            r42 r42Var = this.W;
            r42Var.setLoadProgress(0.0f);
            r42Var.setAlpha(1.0f);
            r42Var.setVisibility(0);
            ly0Var.setBotUser(ep7.s1(this.T).X1(Long.valueOf(this.O)));
            ly0Var.p(this.T, this.O);
            v18.f(ly0Var.Q).d(new yv0(ly0Var, (byte) 1));
            return;
        }
        if (i == R.id.menu_delete_bot) {
            ArrayList<TLRPC.TL_attachMenuBot> arrayList = l47.d0(this.T).b.bots;
            int size = arrayList.size();
            while (i2 < size) {
                TLRPC.TL_attachMenuBot tL_attachMenuBot = arrayList.get(i2);
                i2++;
                TLRPC.TL_attachMenuBot tL_attachMenuBot2 = tL_attachMenuBot;
                if (tL_attachMenuBot2.bot_id == this.O) {
                    d42Var.E0(tL_attachMenuBot2, ep7.s1(this.T).X1(Long.valueOf(this.O)));
                    return;
                }
            }
            return;
        }
        if (i == R.id.menu_settings) {
            ly0Var.getClass();
            ly0Var.T = System.currentTimeMillis();
            ly0Var.v("settings_button_pressed", null);
        } else if (i == R.id.menu_add_to_home_screen_bot) {
            l47.d0(this.T).z0(this.O, l47.i2 ? 1 : 0, null);
        } else if (i == R.id.menu_tos_bot) {
            l21.u(getContext(), on6.M0(2131752868, null));
        } else if (i == R.id.menu_report_bot) {
            or9.y0(this.T, getContext(), new d51(p31.a(getContext()), this.c), this.O);
        }
    }

    @Override // r32
    public final void M(int i, int i2) {
        d42 d42Var = this.d;
        float N0 = d42Var.N0();
        ky0 ky0Var = this.a0;
        ky0Var.e = N0;
        int i3 = d42Var.l() ? (int) (i2 / 3.5f) : (i2 / 5) << 1;
        d42Var.M = true;
        if (i3 < 0) {
            i3 = 0;
        }
        float f = i3;
        if (ky0Var.getOffsetY() != f) {
            this.N = true;
            ky0Var.setOffsetY(f);
            this.N = false;
        }
    }

    @Override // r32
    public final void T(r32 r32Var) {
        CharSequence r = muc.r(ep7.s1(this.T).X1(Long.valueOf(this.O)));
        try {
            TextPaint textPaint = new TextPaint();
            textPaint.setTextSize(cm.M(20.0f));
            r = m14.m(r, textPaint.getFontMetricsInt(), false, null, 0);
        } catch (Exception unused) {
        }
        setHeaderTitle(r);
        this.a0.setSwipeOffsetY(0.0f);
        ly0 ly0Var = this.M;
        if (ly0Var.getWebView() != null) {
            ly0Var.getWebView().scrollTo(0, 0);
        }
        e eVar = this.d.n1;
        if (eVar != null) {
            ly0Var.setParentActivity(eVar.getParentActivity());
        }
        setHeaderBackIcon(ly0Var.V ? 0 : R.drawable.ic_close_white);
    }

    @Override // r32
    public final void U() {
        if (this.M.R) {
            d0();
        }
        this.a0.setSwipeOffsetAnimationDisallowed(false);
        cm.f3(new o42(this, (byte) 0));
    }

    @Override // r32
    public final void V() {
        ky0 ky0Var = this.a0;
        ky0Var.d(ky0Var.getTopActionBarOffsetY() + (-ky0Var.getOffsetY()));
    }

    @Override // r32
    public final boolean X() {
        return false;
    }

    @Override // r32
    public final void b0(jr jrVar) {
        int captureColor = getCaptureColor();
        jrVar.a(captureColor >>> 16);
        jrVar.a(captureColor & 65535);
    }

    public final boolean c0() {
        if (!this.i0) {
            this.d.dismiss();
            return true;
        }
        TLRPC.User X1 = ep7.s1(this.T).X1(Long.valueOf(this.O));
        String m = X1 != null ? gz2.m(0, X1.first_name, X1.last_name) : null;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
        ee eeVar = alertDialog$Builder.a;
        eeVar.V = m;
        eeVar.X = on6.M0(2131752892, null);
        alertDialog$Builder.j(on6.M0(2131752891, null), new p42(this));
        alertDialog$Builder.g(on6.M0(2131752564, null), null);
        eeVar.show();
        m7c.X((TextView) eeVar.d(-1), j6c.k7, this.c);
        return false;
    }

    public final void d0() {
        if (this.j0) {
            return;
        }
        d42 d42Var = this.d;
        boolean z = d42Var.Q;
        e eVar = d42Var.n1;
        if (z) {
            return;
        }
        if (d42Var.K1 == this || d42Var.L1 == this) {
            byte b = 1;
            if (!(eVar instanceof zw1) || ((zw1) eVar).p1.J() <= cm.M(20.0f)) {
                setFocusable(true);
                d42Var.u(true, true);
            } else {
                cm.w1(eVar.getFragmentView());
                cm.g3(new o42(this, b), 250L);
            }
        }
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = v18.B1;
        ly0 ly0Var = this.M;
        if (i != i3) {
            if (i == v18.s4) {
                ly0Var.n.b(j6c.u0(j6c.b5, this.c), v18.i2);
                return;
            }
            return;
        }
        if (this.Q == ((Long) objArr[0]).longValue()) {
            ly0Var.f();
            this.V = true;
            this.d.dismiss();
        }
    }

    @Override // r32
    public final void f(Canvas canvas, RectF rectF) {
        Canvas canvas2;
        ky0 ky0Var = this.a0;
        if (ky0Var.getVisibility() != 0 || ky0Var.getAlpha() <= 0.0f) {
            canvas2 = canvas;
        } else {
            int captureColor = getCaptureColor();
            Paint paint = this.n0;
            paint.setColor(captureColor);
            paint.setAlpha((int) (ky0Var.getAlpha() * Color.alpha(captureColor)));
            float x = ky0Var.getX();
            float y = ky0Var.getY();
            canvas2 = canvas;
            canvas2.drawRect(x, y, x + ky0Var.getWidth(), y + ky0Var.getHeight(), paint);
        }
        h(canvas2, rectF, this.W, false);
    }

    @Override // r32
    public int getButtonsHideOffset() {
        return cm.M(12.0f) + ((int) this.a0.getTopActionBarOffsetY());
    }

    @Override // r32
    public int getCurrentItemTop() {
        ky0 ky0Var = this.a0;
        return (int) (ky0Var.getOffsetY() + ky0Var.getSwipeOffsetY());
    }

    @Override // r32
    public int getCustomActionBarBackground() {
        return this.m0;
    }

    public int getCustomActionBarColorKey() {
        return this.p0;
    }

    @Override // r32
    public int getCustomBackground() {
        return this.h0;
    }

    @Override // r32
    public int getFirstOffset() {
        return cm.M(56.0f) + getListTopPadding();
    }

    @Override // r32
    public int getImeMode() {
        return 2;
    }

    @Override // r32
    public int getListTopPadding() {
        return (int) this.a0.getOffsetY();
    }

    public String getStartCommand() {
        return this.U;
    }

    public nx0 getWebViewContainer() {
        return this.M;
    }

    @Override // r32
    public final void j(ArrayList arrayList) {
        arrayList.add(this.a0);
        arrayList.add(this.W);
    }

    @Override // r32
    public final int r() {
        return 1;
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.N) {
            return;
        }
        super.requestLayout();
    }

    @Override // r32
    public final boolean s() {
        if (this.M.A()) {
            return true;
        }
        c0();
        return true;
    }

    public void setAllowSwipes(boolean z) {
        this.a0.setAllowSwipes(z);
    }

    public void setCustomActionBarBackground(int i) {
        this.l0 = true;
        this.m0 = i;
    }

    public void setCustomActionBarColorKey(int i) {
        this.p0 = i;
    }

    public void setCustomActionBarColorsOverride(boolean z) {
        this.o0 = z;
    }

    public void setCustomBackground(int i) {
        this.h0 = i;
        this.g0 = true;
    }

    public void setDelegate(qw0 qw0Var) {
        this.M.setDelegate(qw0Var);
    }

    public void setMeasureOffsetY(int i) {
        this.e0 = i;
        this.a0.requestLayout();
    }

    public void setNeedCloseConfirmation(boolean z) {
        this.i0 = z;
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
    }

    @Override // r32
    public final void w() {
        v18.f(this.T).n(this, v18.B1);
        v18.e().n(this, v18.s4);
        f3b C = this.d.k2.C();
        g3b g3bVar = this.b0;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = g3bVar.b;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.d();
        }
        C.removeView(g3bVar);
        this.M.f();
        this.j0 = true;
        cm.r(this.k0);
    }

    @Override // r32
    public final boolean z() {
        c0();
        return false;
    }
}
