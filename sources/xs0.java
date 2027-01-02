// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.Arrays;
import java.util.Locale;
import org.json.JSONObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class xs0 extends FrameLayout implements v9g, jk5 {
    public boolean H;
    public boolean I;
    public boolean J;
    public final int a;
    public final long b;
    public final ave c;
    public final pk6 d;
    public final w9g e;
    public final je f;
    public final wb h;
    public final FrameLayout n;
    public final e61 r;
    public final int s;
    public r9g w;
    public final Rect x;
    public int y;

    public xs0(Context context, int i, long j, ave aveVar, pk6 pk6Var) {
        super(context);
        this.x = new Rect();
        this.I = true;
        this.a = i;
        this.b = j;
        this.c = aveVar;
        this.d = pk6Var;
        this.e = new w9g(this, pm.p);
        this.s = eve.u0(eve.X5, aveVar);
        je jeVar = new je(context, pk6Var);
        this.f = jeVar;
        jeVar.setFillViewport(true);
        jeVar.setVerticalScrollBarEnabled(false);
        jeVar.setOverScrollMode(2);
        wb wbVar = new wb((byte) 3, context, this);
        this.h = wbVar;
        jeVar.addView(wbVar, new FrameLayout.LayoutParams(-1, -2));
        addView(jeVar, f2i.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.n = frameLayout;
        e61 g = dja.g(24, aveVar, context, true);
        this.r = g;
        g.setOnClickListener(new j1(this, (byte) 24));
        frameLayout.addView(g, f2i.d(-1, 48.0f, jq7.D1, 16.0f, 12.0f, 16.0f, 12.0f));
        addView(frameLayout, f2i.e(-1, -2, 80));
        j();
    }

    public final void a() {
        g();
        r9g r9gVar = this.w;
        if (r9gVar != null) {
            i9g g = l9g.g(r9gVar);
            if (g != null) {
                g.p = null;
            }
            r9g r9gVar2 = this.w;
            i9g g2 = l9g.g(r9gVar2);
            if (g2 != null && g2.o) {
                l9g.i();
                g2.p = null;
                l9g.a.remove(g2.a);
                r9gVar2.n();
                r9gVar2.f = null;
                r9gVar2.g = null;
                r9gVar2.d = null;
                l9g.E();
            }
            this.w = null;
        }
        this.e.r();
    }

    @Override // jk5
    public final void b(lcb lcbVar, RectF rectF) {
        lcbVar.b = true;
    }

    @Override // v9g
    public final void c(boolean z) {
        this.f.requestDisallowInterceptTouchEvent(z);
    }

    @Override // jk5
    public final void e(Canvas canvas, RectF rectF) {
        canvas.drawColor(this.s);
        if (canvas.isHardwareAccelerated()) {
            canvas.save();
            wb wbVar = this.h;
            int left = wbVar.getLeft();
            je jeVar = this.f;
            canvas.translate(left - jeVar.getScrollX(), wbVar.getTop() - jeVar.getScrollY());
            this.e.c(canvas, wbVar.getWidth());
            canvas.restore();
        }
    }

    public final void f() {
        String d;
        if (this.J || this.w == null || !this.H || !this.I || getWidth() <= 0 || getHeight() <= 0) {
            return;
        }
        this.J = true;
        this.w.m(getWidth());
        h();
        r9g r9gVar = this.w;
        int[] iArr = cag.a;
        ave aveVar = this.c;
        boolean a = aveVar != null ? aveVar.a() : eve.I.o();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("colorScheme", a ? "dark" : "light");
            JSONObject u = xx0.u(aveVar, true);
            if (u != null) {
                jSONObject.put("params", u);
            }
            JSONObject f = cag.f();
            f.put("padding", "8px 16px");
            jSONObject.put("text", f);
            d = jSONObject.toString();
        } catch (Exception e) {
            xc4.g(e, true);
            d = cag.d(a);
        }
        r9gVar.k(d);
        r9g r9gVar2 = this.w;
        w9g w9gVar = this.e;
        w9gVar.b(r9gVar2);
        w9gVar.q(true);
        i9g g = l9g.g(this.w);
        if (g != null) {
            g.p = this;
        }
        l9g.u(this.w);
        wb wbVar = this.h;
        wbVar.requestLayout();
        wbVar.invalidate();
    }

    public final void g() {
        if (this.J) {
            this.J = false;
            w9g w9gVar = this.e;
            w9gVar.q(false);
            w9gVar.r();
            r9g r9gVar = this.w;
            if (r9gVar != null) {
                l9g.r(r9gVar);
            }
        }
    }

    public View getBottomBar() {
        return this.n;
    }

    public View getWidgetView() {
        return this.h;
    }

    public final void h() {
        if (this.w == null || getHeight() <= 0) {
            return;
        }
        float f = pm.p;
        float M = pm.M(72.0f);
        r9g r9gVar = this.w;
        Rect rect = this.x;
        float f2 = rect.top / f;
        float f3 = rect.bottom / f;
        float f4 = rect.left / f;
        float f5 = rect.right / f;
        float f6 = this.y / f;
        float f7 = M / f;
        float height = getHeight() / f;
        synchronized (r9gVar) {
            String format = String.format(Locale.US, "{\"device\":{\"top\":%.2f,\"right\":%.2f,\"bottom\":%.2f,\"left\":%.2f},\"content\":{\"top\":%.2f,\"right\":0,\"bottom\":%.2f,\"left\":0,\"cornerLeft\":0,\"cornerRight\":0},\"viewportHeight\":%.2f}", Float.valueOf(f2), Float.valueOf(f5), Float.valueOf(f3), Float.valueOf(f4), Float.valueOf(f6), Float.valueOf(f7), Float.valueOf(height));
            if (format.equals(r9gVar.w)) {
                return;
            }
            r9gVar.w = format;
            r9gVar.x = true;
            pm.h3(new q9g(r9gVar, (byte) 1));
        }
    }

    @Override // v9g
    public final void i() {
        this.h.invalidate();
        this.d.x();
    }

    public final void j() {
        String M0;
        pk6 pk6Var = this.d;
        ws0 ws0Var = (ws0) pk6Var.b;
        ws0 ws0Var2 = (ws0) pk6Var.b;
        krb U0 = ws0Var.getMessagesController().U0(ws0Var.a);
        if (U0 == null || U0.top_message == 0 || ws0Var2.k0()) {
            M0 = md6.M0(2131744323, null);
        } else {
            w8d b2 = ws0Var2.getMessagesController().b2(Long.valueOf(ws0Var2.a));
            M0 = (b2 == null || !b2.bot_has_main_app) ? md6.M0(2131752955, null) : md6.M0(2131746239, null);
        }
        this.r.i(M0, false, true);
    }

    @Override // v9g
    public final void k() {
        this.h.requestLayout();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.H = true;
        f();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.H = false;
        g();
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        r9g r9gVar = this.w;
        if (r9gVar != null && this.J) {
            r9gVar.m(i);
            h();
        }
        pm.h3(new lz(this, (byte) 28));
    }

    public void setActive(boolean z) {
        if (this.I == z) {
            return;
        }
        this.I = z;
        if (z) {
            f();
        } else {
            g();
        }
    }

    public void setChromeTop(int i) {
        if (this.y == i) {
            return;
        }
        this.y = i;
        h();
    }

    public void setWidget(ohb ohbVar) {
        r9g r9gVar;
        ConcurrentHashMap concurrentHashMap = l9g.a;
        if (ohbVar == null || ohbVar.payload == null) {
            r9gVar = null;
        } else {
            StringBuilder sb = new StringBuilder("tg-widget:profile/");
            int i = this.a;
            sb.append(i);
            sb.append("/");
            long j = this.b;
            sb.append(j);
            sb.append("/");
            sb.append(Arrays.hashCode(ohbVar.payload));
            sb.append("/");
            sb.append(ohbVar.can_query ? 1 : 0);
            sb.append(ohbVar.background_query ? 1 : 0);
            String sb2 = sb.toString();
            ConcurrentHashMap concurrentHashMap2 = l9g.a;
            i9g i9gVar = (i9g) concurrentHashMap2.get(sb2);
            if (i9gVar == null) {
                i9g i9gVar2 = new i9g(sb2, i, j, ohbVar);
                concurrentHashMap2.put(sb2, i9gVar2);
                hg7 c0 = hg7.c0(i9gVar2.b);
                c0.a.b(new i2g(c0, i9gVar2, (byte) 17));
            } else {
                i9gVar.s = ohbVar.public_data_hash;
                l9g.a(i9gVar, l9g.C(ohbVar.chat_data), l9g.C(ohbVar.public_data));
            }
            r9gVar = l9g.h(sb2);
        }
        if (r9gVar == this.w) {
            return;
        }
        a();
        this.w = r9gVar;
        f();
    }

    @Override // v9g
    public final void d() {
    }

    @Override // v9g
    public void setCursor(String str) {
    }
}
