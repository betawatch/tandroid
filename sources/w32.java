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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class w32 extends p22 implements nv7 {
    public final xx0 J;
    public boolean K;
    public long L;
    public long M;
    public long N;
    public int O;
    public long P;
    public int Q;
    public String R;
    public boolean S;
    public final q32 T;
    public final wx0 U;
    public final iva V;
    public final c8 W;
    public final c8 a0;
    public int b0;
    public boolean c0;
    public boolean d0;
    public int e0;
    public boolean f0;
    public boolean g0;
    public final m32 h0;
    public boolean i0;
    public int j0;
    public final Paint k0;
    public boolean l0;
    public int m0;

    public w32(b32 b32Var, yxb yxbVar, Context context) {
        super(b32Var, yxbVar, context);
        this.h0 = new m32(this, (byte) 2);
        this.k0 = new Paint();
        this.m0 = -1;
        iva a = this.d.h2.D().a(0, R.drawable.ic_ab_other);
        this.V = a;
        a.setVisibility(8);
        a.e(R.id.menu_open_bot, R.drawable.msg_bot, hi6.M0(2131752887, null));
        c8 e = a.e(R.id.menu_settings, R.drawable.msg_settings, hi6.M0(2131752872, null));
        this.W = e;
        e.setVisibility(8);
        a.e(R.id.menu_reload_page, R.drawable.msg_retry, hi6.M0(2131752886, null));
        c8 e2 = a.e(R.id.menu_add_to_home_screen_bot, R.drawable.msg_home, hi6.M0(2131754383, null));
        this.a0 = e2;
        e2.setVisibility(8);
        a.e(R.id.menu_tos_bot, R.drawable.menu_intro, hi6.M0(2131752869, null));
        a.e(R.id.menu_report_bot, R.drawable.msg_report, hi6.M0(2131752885, null));
        a.e(R.id.menu_delete_bot, R.drawable.msg_delete, hi6.M0(2131752890, null));
        xx0 xx0Var = new xx0(this, context, yxbVar, cyb.u0(cyb.b5, this.c), (byte) 1);
        this.J = xx0Var;
        wx0 wx0Var = new wx0((byte) 1, context, this);
        this.U = wx0Var;
        wx0Var.addView(xx0Var, h3f.c(-1.0f, -1));
        wx0Var.setScrollListener(new m32(this, (byte) 3));
        wx0Var.setScrollEndListener(new m32(this, (byte) 4));
        wx0Var.setDelegate(new n32(this));
        wx0Var.setIsKeyboardVisible(new n32(this));
        addView(wx0Var, h3f.c(-1.0f, -1));
        q32 q32Var = new q32(context, yxbVar);
        this.T = q32Var;
        addView(q32Var, h3f.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 84.0f));
        xx0Var.setWebViewProgressListener(new dx(this, (byte) 5));
        rv7.e().b(this, rv7.s4);
    }

    private int getCaptureColor() {
        return this.d0 ? this.e0 : cyb.u0(cyb.b5, this.c);
    }

    @Override // p22
    public final boolean A() {
        d0();
        return false;
    }

    @Override // p22
    public final void B(boolean z) {
        if (this.g0) {
            return;
        }
        this.V.setVisibility(z ? 0 : 8);
    }

    @Override // p22
    public final void C() {
        this.d.v(false, false);
    }

    @Override // p22
    public final void D() {
        if (this.g0) {
            return;
        }
        this.c0 = false;
        xx0 xx0Var = this.J;
        if (xx0Var.U) {
            xx0Var.f();
            this.S = true;
        }
    }

    @Override // p22
    public final void J(boolean z) {
        if (z) {
            wx0 wx0Var = this.U;
            float topActionBarOffsetY = wx0Var.getTopActionBarOffsetY() + (-wx0Var.getOffsetY());
            if (wx0Var.getSwipeOffsetY() != topActionBarOffsetY) {
                wx0Var.d(topActionBarOffsetY);
            }
        }
    }

    @Override // p22
    public final void K(int i) {
        xx0 xx0Var = this.J;
        if (i == -1) {
            if (xx0Var.A()) {
                return;
            }
            d0();
            return;
        }
        b32 b32Var = this.d;
        if (i == R.id.menu_open_bot) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", this.L);
            b32Var.k1.presentFragment(new gw1(bundle));
            b32Var.dismiss();
            return;
        }
        int i2 = 0;
        if (i == R.id.menu_reload_page) {
            if (xx0Var.getWebView() != null) {
                xx0Var.getWebView().animate().cancel();
                xx0Var.getWebView().animate().alpha(0.0f).start();
            }
            q32 q32Var = this.T;
            q32Var.setLoadProgress(0.0f);
            q32Var.setAlpha(1.0f);
            q32Var.setVisibility(0);
            xx0Var.setBotUser(lj7.s1(this.Q).X1(Long.valueOf(this.L)));
            xx0Var.p(this.Q, this.L);
            rv7.f(xx0Var.N).d(new kv0(xx0Var, (byte) 1));
            return;
        }
        if (i == R.id.menu_delete_bot) {
            ArrayList<TLRPC.TL_attachMenuBot> arrayList = py6.d0(this.Q).b.bots;
            int size = arrayList.size();
            while (i2 < size) {
                TLRPC.TL_attachMenuBot tL_attachMenuBot = arrayList.get(i2);
                i2++;
                TLRPC.TL_attachMenuBot tL_attachMenuBot2 = tL_attachMenuBot;
                if (tL_attachMenuBot2.bot_id == this.L) {
                    b32Var.E0(tL_attachMenuBot2, lj7.s1(this.Q).X1(Long.valueOf(this.L)));
                    return;
                }
            }
            return;
        }
        if (i == R.id.menu_settings) {
            xx0Var.getClass();
            xx0Var.Q = System.currentTimeMillis();
            xx0Var.v("settings_button_pressed", null);
        } else if (i == R.id.menu_add_to_home_screen_bot) {
            py6.d0(this.Q).z0(this.L, py6.f2 ? 1 : 0, null);
        } else if (i == R.id.menu_tos_bot) {
            v11.u(getContext(), hi6.M0(2131752868, null));
        } else if (i == R.id.menu_report_bot) {
            ok9.z0(this.Q, getContext(), new m41(x21.a(getContext()), this.c), this.L);
        }
    }

    @Override // p22
    public final void O(int i, int i2) {
        b32 b32Var = this.d;
        float N0 = b32Var.N0();
        wx0 wx0Var = this.U;
        wx0Var.e = N0;
        int i3 = b32Var.l() ? (int) (i2 / 3.5f) : (i2 / 5) << 1;
        b32Var.J = true;
        if (i3 < 0) {
            i3 = 0;
        }
        float f = i3;
        if (wx0Var.getOffsetY() != f) {
            this.K = true;
            wx0Var.setOffsetY(f);
            this.K = false;
        }
    }

    @Override // p22
    public final void U(p22 p22Var) {
        CharSequence r = rlc.r(lj7.s1(this.Q).X1(Long.valueOf(this.L)));
        try {
            TextPaint textPaint = new TextPaint();
            textPaint.setTextSize(bm.M(20.0f));
            r = qy3.m(r, textPaint.getFontMetricsInt(), false, null, 0);
        } catch (Exception unused) {
        }
        setHeaderTitle(r);
        this.U.setSwipeOffsetY(0.0f);
        xx0 xx0Var = this.J;
        if (xx0Var.getWebView() != null) {
            xx0Var.getWebView().scrollTo(0, 0);
        }
        e eVar = this.d.k1;
        if (eVar != null) {
            xx0Var.setParentActivity(eVar.getParentActivity());
        }
        setHeaderBackIcon(xx0Var.S ? 0 : R.drawable.ic_close_white);
    }

    @Override // p22
    public final void V() {
        if (this.J.O) {
            e0();
        }
        this.U.setSwipeOffsetAnimationDisallowed(false);
        bm.f3(new m32(this, (byte) 0));
    }

    @Override // p22
    public final void W() {
        wx0 wx0Var = this.U;
        wx0Var.d(wx0Var.getTopActionBarOffsetY() + (-wx0Var.getOffsetY()));
    }

    @Override // p22
    public final boolean Y() {
        return false;
    }

    @Override // p22
    public final void c0(ir irVar) {
        int captureColor = getCaptureColor();
        irVar.a(captureColor >>> 16);
        irVar.a(captureColor & 65535);
    }

    public final boolean d0() {
        if (!this.f0) {
            this.d.dismiss();
            return true;
        }
        TLRPC.User X1 = lj7.s1(this.Q).X1(Long.valueOf(this.L));
        String m = X1 != null ? by2.m(0, X1.first_name, X1.last_name) : null;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
        de deVar = alertDialog$Builder.a;
        deVar.S = m;
        deVar.U = hi6.M0(2131752892, null);
        alertDialog$Builder.j(hi6.M0(2131752891, null), new n32(this));
        alertDialog$Builder.g(hi6.M0(2131752564, null), null);
        deVar.show();
        ezb.X((TextView) deVar.d(-1), cyb.k7, this.c);
        return false;
    }

    @Override // nv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = rv7.B1;
        xx0 xx0Var = this.J;
        if (i != i3) {
            if (i == rv7.s4) {
                xx0Var.n.b(cyb.u0(cyb.b5, this.c), rv7.i2);
                return;
            }
            return;
        }
        if (this.N == ((Long) objArr[0]).longValue()) {
            xx0Var.f();
            this.S = true;
            this.d.dismiss();
        }
    }

    public final void e0() {
        if (this.g0) {
            return;
        }
        b32 b32Var = this.d;
        boolean z = b32Var.N;
        e eVar = b32Var.k1;
        if (z) {
            return;
        }
        if (b32Var.H1 == this || b32Var.I1 == this) {
            byte b = 1;
            if (!(eVar instanceof gw1) || ((gw1) eVar).m1.J() <= bm.M(20.0f)) {
                setFocusable(true);
                b32Var.v(true, true);
            } else {
                bm.w1(eVar.getFragmentView());
                bm.g3(new m32(this, b), 250L);
            }
        }
    }

    @Override // p22
    public final void f(Canvas canvas, RectF rectF) {
        Canvas canvas2;
        wx0 wx0Var = this.U;
        if (wx0Var.getVisibility() != 0 || wx0Var.getAlpha() <= 0.0f) {
            canvas2 = canvas;
        } else {
            int captureColor = getCaptureColor();
            Paint paint = this.k0;
            paint.setColor(captureColor);
            paint.setAlpha((int) (wx0Var.getAlpha() * Color.alpha(captureColor)));
            float x = wx0Var.getX();
            float y = wx0Var.getY();
            canvas2 = canvas;
            canvas2.drawRect(x, y, x + wx0Var.getWidth(), y + wx0Var.getHeight(), paint);
        }
        h(canvas2, rectF, this.T, false);
    }

    @Override // p22
    public int getButtonsHideOffset() {
        return bm.M(12.0f) + ((int) this.U.getTopActionBarOffsetY());
    }

    @Override // p22
    public int getCurrentItemTop() {
        wx0 wx0Var = this.U;
        return (int) (wx0Var.getOffsetY() + wx0Var.getSwipeOffsetY());
    }

    @Override // p22
    public int getCustomActionBarBackground() {
        return this.j0;
    }

    public int getCustomActionBarColorKey() {
        return this.m0;
    }

    @Override // p22
    public int getCustomBackground() {
        return this.e0;
    }

    @Override // p22
    public int getFirstOffset() {
        return bm.M(56.0f) + getListTopPadding();
    }

    @Override // p22
    public int getImeMode() {
        return 2;
    }

    @Override // p22
    public int getListTopPadding() {
        return (int) this.U.getOffsetY();
    }

    public String getStartCommand() {
        return this.R;
    }

    public zw0 getWebViewContainer() {
        return this.J;
    }

    @Override // p22
    public final void j(ArrayList arrayList) {
        arrayList.add(this.U);
        arrayList.add(this.T);
    }

    @Override // p22
    public final int r() {
        return 1;
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.K) {
            return;
        }
        super.requestLayout();
    }

    @Override // p22
    public final boolean s() {
        if (this.J.A()) {
            return true;
        }
        d0();
        return true;
    }

    public void setAllowSwipes(boolean z) {
        this.U.setAllowSwipes(z);
    }

    public void setCustomActionBarBackground(int i) {
        this.i0 = true;
        this.j0 = i;
    }

    public void setCustomActionBarColorKey(int i) {
        this.m0 = i;
    }

    public void setCustomActionBarColorsOverride(boolean z) {
        this.l0 = z;
    }

    public void setCustomBackground(int i) {
        this.e0 = i;
        this.d0 = true;
    }

    public void setDelegate(cw0 cw0Var) {
        this.J.setDelegate(cw0Var);
    }

    public void setMeasureOffsetY(int i) {
        this.b0 = i;
        this.U.requestLayout();
    }

    public void setNeedCloseConfirmation(boolean z) {
        this.f0 = z;
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
    }

    @Override // p22
    public final void x() {
        rv7.f(this.Q).n(this, rv7.B1);
        rv7.e().n(this, rv7.s4);
        hva D = this.d.h2.D();
        iva ivaVar = this.V;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = ivaVar.b;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.d();
        }
        D.removeView(ivaVar);
        this.J.f();
        this.g0 = true;
        bm.r(this.h0);
    }
}
