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
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class z12 extends t02 implements fq7 {
    public final qx0 M;
    public boolean N;
    public long O;
    public long P;
    public long Q;
    public int R;
    public long S;
    public int T;
    public String U;
    public boolean V;
    public final t12 W;
    public final px0 a0;
    public final zja b0;
    public final c8 c0;
    public final c8 d0;
    public int e0;
    public boolean f0;
    public boolean g0;
    public int h0;
    public boolean i0;
    public boolean j0;
    public final q12 k0;
    public boolean l0;
    public int m0;
    public final Paint n0;
    public boolean o0;
    public int p0;

    public z12(f12 f12Var, ave aveVar, Context context) {
        super(f12Var, aveVar, context);
        this.k0 = new q12(this, (byte) 2);
        this.n0 = new Paint();
        this.p0 = -1;
        zja a = this.d.k2.E().a(0, R.drawable.ic_ab_other);
        this.b0 = a;
        a.setVisibility(8);
        a.e(R.id.menu_open_bot, R.drawable.msg_bot, md6.M0(2131752855, null));
        c8 e = a.e(R.id.menu_settings, R.drawable.msg_settings, md6.M0(2131752840, null));
        this.c0 = e;
        e.setVisibility(8);
        a.e(R.id.menu_reload_page, R.drawable.msg_retry, md6.M0(2131752854, null));
        c8 e2 = a.e(R.id.menu_add_to_home_screen_bot, R.drawable.msg_home, md6.M0(2131754383, null));
        this.d0 = e2;
        e2.setVisibility(8);
        a.e(R.id.menu_tos_bot, R.drawable.menu_intro, md6.M0(2131752837, null));
        a.e(R.id.menu_report_bot, R.drawable.msg_report, md6.M0(2131752853, null));
        a.e(R.id.menu_delete_bot, R.drawable.msg_delete, md6.M0(2131752858, null));
        qx0 qx0Var = new qx0(this, context, aveVar, eve.u0(eve.b5, this.c), (byte) 1);
        this.M = qx0Var;
        px0 px0Var = new px0((byte) 1, context, this);
        this.a0 = px0Var;
        px0Var.addView(qx0Var, f2i.c(-1.0f, -1));
        px0Var.setScrollListener(new q12(this, (byte) 3));
        px0Var.setScrollEndListener(new q12(this, (byte) 4));
        px0Var.setDelegate(new r12(this));
        px0Var.setIsKeyboardVisible(new r12(this));
        addView(px0Var, f2i.c(-1.0f, -1));
        t12 t12Var = new t12(context, aveVar);
        this.W = t12Var;
        addView(t12Var, f2i.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 84.0f));
        qx0Var.setWebViewProgressListener(new lx(this, (byte) 5));
        jq7.e().b(this, jq7.w4);
    }

    private int getCaptureColor() {
        return this.g0 ? this.h0 : eve.u0(eve.b5, this.c);
    }

    @Override // t02
    public final void A(boolean z) {
        if (this.j0) {
            return;
        }
        this.b0.setVisibility(z ? 0 : 8);
    }

    @Override // t02
    public final void B() {
        this.d.u(false, false);
    }

    @Override // t02
    public final void C() {
        if (this.j0) {
            return;
        }
        this.f0 = false;
        qx0 qx0Var = this.M;
        if (qx0Var.a0) {
            qx0Var.f();
            this.V = true;
        }
    }

    @Override // t02
    public final void H(boolean z) {
        if (z) {
            px0 px0Var = this.a0;
            float topActionBarOffsetY = px0Var.getTopActionBarOffsetY() + (-px0Var.getOffsetY());
            if (px0Var.getSwipeOffsetY() != topActionBarOffsetY) {
                px0Var.d(topActionBarOffsetY);
            }
        }
    }

    @Override // t02
    public final void I(int i) {
        qx0 qx0Var = this.M;
        if (i == -1) {
            if (qx0Var.A()) {
                return;
            }
            c0();
            return;
        }
        f12 f12Var = this.d;
        if (i == R.id.menu_open_bot) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", this.O);
            f12Var.n1.presentFragment(new ku1(bundle));
            f12Var.dismiss();
            return;
        }
        int i2 = 0;
        if (i == R.id.menu_reload_page) {
            if (qx0Var.getWebView() != null) {
                qx0Var.getWebView().animate().cancel();
                qx0Var.getWebView().animate().alpha(0.0f).start();
            }
            t12 t12Var = this.W;
            t12Var.setLoadProgress(0.0f);
            t12Var.setAlpha(1.0f);
            t12Var.setVisibility(0);
            qx0Var.setBotUser(rd7.w1(this.T).b2(Long.valueOf(this.O)));
            qx0Var.p(this.T, this.O);
            jq7.f(qx0Var.Q).d(new dv0(qx0Var, (byte) 1));
            return;
        }
        if (i == R.id.menu_delete_bot) {
            ArrayList<efb> arrayList = ut6.e0(this.T).b.bots;
            int size = arrayList.size();
            while (i2 < size) {
                efb efbVar = arrayList.get(i2);
                i2++;
                efb efbVar2 = efbVar;
                if (efbVar2.bot_id == this.O) {
                    f12Var.E0(efbVar2, rd7.w1(this.T).b2(Long.valueOf(this.O)));
                    return;
                }
            }
            return;
        }
        if (i == R.id.menu_settings) {
            qx0Var.getClass();
            qx0Var.T = System.currentTimeMillis();
            qx0Var.v("settings_button_pressed", null);
        } else if (i == R.id.menu_add_to_home_screen_bot) {
            ut6.e0(this.T).A0(this.O, ut6.i2 ? 1 : 0, null);
        } else if (i == R.id.menu_tos_bot) {
            i4h.u(getContext(), md6.M0(2131752836, null));
        } else if (i == R.id.menu_report_bot) {
            ic9.A0(this.T, getContext(), new d41(r21.a(getContext()), this.c), this.O);
        }
    }

    @Override // t02
    public final void M(int i, int i2) {
        f12 f12Var = this.d;
        float N0 = f12Var.N0();
        px0 px0Var = this.a0;
        px0Var.e = N0;
        int i3 = f12Var.l() ? (int) (i2 / 3.5f) : (i2 / 5) << 1;
        f12Var.M = true;
        if (i3 < 0) {
            i3 = 0;
        }
        float f = i3;
        if (px0Var.getOffsetY() != f) {
            this.N = true;
            px0Var.setOffsetY(f);
            this.N = false;
        }
    }

    @Override // t02
    public final void T(t02 t02Var) {
        CharSequence r = hif.r(rd7.w1(this.T).b2(Long.valueOf(this.O)));
        try {
            TextPaint textPaint = new TextPaint();
            textPaint.setTextSize(pm.M(20.0f));
            r = lw3.m(r, textPaint.getFontMetricsInt(), false, null, 0);
        } catch (Exception unused) {
        }
        setHeaderTitle(r);
        this.a0.setSwipeOffsetY(0.0f);
        qx0 qx0Var = this.M;
        if (qx0Var.getWebView() != null) {
            qx0Var.getWebView().scrollTo(0, 0);
        }
        e eVar = this.d.n1;
        if (eVar != null) {
            qx0Var.setParentActivity(eVar.getParentActivity());
        }
        setHeaderBackIcon(qx0Var.V ? 0 : R.drawable.ic_close_white);
    }

    @Override // t02
    public final void U() {
        if (this.M.R) {
            d0();
        }
        this.a0.setSwipeOffsetAnimationDisallowed(false);
        pm.h3(new q12(this, (byte) 0));
    }

    @Override // t02
    public final void V() {
        px0 px0Var = this.a0;
        px0Var.d(px0Var.getTopActionBarOffsetY() + (-px0Var.getOffsetY()));
    }

    @Override // t02
    public final boolean X() {
        return false;
    }

    @Override // t02
    public final void b0(wr wrVar) {
        int captureColor = getCaptureColor();
        wrVar.a(captureColor >>> 16);
        wrVar.a(captureColor & 65535);
    }

    public final boolean c0() {
        if (!this.i0) {
            this.d.dismiss();
            return true;
        }
        w8d b2 = rd7.w1(this.T).b2(Long.valueOf(this.O));
        String m = b2 != null ? wu2.m(0, b2.first_name, b2.last_name) : null;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = m;
        bfVar.X = md6.M0(2131752860, null);
        alertDialog$Builder.j(md6.M0(2131752859, null), new r12(this));
        alertDialog$Builder.g(md6.M0(2131752532, null), null);
        bfVar.show();
        fwe.X((TextView) bfVar.d(-1), eve.k7, this.c);
        return false;
    }

    public final void d0() {
        if (this.j0) {
            return;
        }
        f12 f12Var = this.d;
        boolean z = f12Var.Q;
        e eVar = f12Var.n1;
        if (z) {
            return;
        }
        if (f12Var.K1 == this || f12Var.L1 == this) {
            byte b = 1;
            if (!(eVar instanceof ku1) || ((ku1) eVar).q1.J() <= pm.M(20.0f)) {
                setFocusable(true);
                f12Var.u(true, true);
            } else {
                pm.x1(eVar.getFragmentView());
                pm.i3(new q12(this, b), 250L);
            }
        }
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = jq7.B1;
        qx0 qx0Var = this.M;
        if (i != i3) {
            if (i == jq7.w4) {
                qx0Var.n.b(eve.u0(eve.b5, this.c), jq7.i2);
                return;
            }
            return;
        }
        if (this.Q == ((Long) objArr[0]).longValue()) {
            qx0Var.f();
            this.V = true;
            this.d.dismiss();
        }
    }

    @Override // t02
    public final void f(Canvas canvas, RectF rectF) {
        Canvas canvas2;
        px0 px0Var = this.a0;
        if (px0Var.getVisibility() != 0 || px0Var.getAlpha() <= 0.0f) {
            canvas2 = canvas;
        } else {
            int captureColor = getCaptureColor();
            Paint paint = this.n0;
            paint.setColor(captureColor);
            paint.setAlpha((int) (px0Var.getAlpha() * Color.alpha(captureColor)));
            float x = px0Var.getX();
            float y = px0Var.getY();
            canvas2 = canvas;
            canvas2.drawRect(x, y, x + px0Var.getWidth(), y + px0Var.getHeight(), paint);
        }
        h(canvas2, rectF, this.W, false);
    }

    @Override // t02
    public int getButtonsHideOffset() {
        return pm.M(12.0f) + ((int) this.a0.getTopActionBarOffsetY());
    }

    @Override // t02
    public int getCurrentItemTop() {
        px0 px0Var = this.a0;
        return (int) (px0Var.getOffsetY() + px0Var.getSwipeOffsetY());
    }

    @Override // t02
    public int getCustomActionBarBackground() {
        return this.m0;
    }

    public int getCustomActionBarColorKey() {
        return this.p0;
    }

    @Override // t02
    public int getCustomBackground() {
        return this.h0;
    }

    @Override // t02
    public int getFirstOffset() {
        return pm.M(56.0f) + getListTopPadding();
    }

    @Override // t02
    public int getImeMode() {
        return 2;
    }

    @Override // t02
    public int getListTopPadding() {
        return (int) this.a0.getOffsetY();
    }

    public String getStartCommand() {
        return this.U;
    }

    public sw0 getWebViewContainer() {
        return this.M;
    }

    @Override // t02
    public final void j(ArrayList arrayList) {
        arrayList.add(this.a0);
        arrayList.add(this.W);
    }

    @Override // t02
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

    @Override // t02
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

    public void setDelegate(wv0 wv0Var) {
        this.M.setDelegate(wv0Var);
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

    @Override // t02
    public final void w() {
        jq7.f(this.T).n(this, jq7.B1);
        jq7.e().n(this, jq7.w4);
        yja E = this.d.k2.E();
        zja zjaVar = this.b0;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = zjaVar.b;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.d();
        }
        E.removeView(zjaVar);
        this.M.f();
        this.j0 = true;
        pm.r(this.k0);
    }

    @Override // t02
    public final boolean z() {
        c0();
        return false;
    }
}
