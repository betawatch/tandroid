// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public abstract class xe7 extends FrameLayout implements r28 {
    public final Rect H;
    private Path I;
    public Paint J;
    public Integer K;
    public boolean L;
    public boolean M;
    public boolean N;
    public final r17 O;
    public h8b P;
    public boolean Q;
    public float R;
    public boolean S;
    public int T;
    public ArrayList U;
    public final te7 V;
    public ho0 W;
    public final z6c a;
    private final Path a0;
    public final we7 b;
    public final RectF b0;
    public final bk2 c;
    public final qe7 d;
    public final ma8 e;
    public final ne7 f;
    public final e h;
    public float n;
    public float r;
    public float s;
    public float w;
    public k0 x;
    public ue7 y;

    public xe7(Context context, long j, long j2, e eVar, z6c z6cVar) {
        super(context);
        this.H = new Rect();
        this.L = false;
        this.M = false;
        this.N = false;
        this.O = new r17(this, (byte) 6);
        this.Q = false;
        this.R = 0.0f;
        this.S = false;
        this.V = new te7(this);
        this.a0 = new Path();
        this.b0 = new RectF();
        this.h = eVar;
        this.a = z6cVar;
        setVisibility(8);
        setWillNotDraw(false);
        setClipToOutline(true);
        this.w = (int) Math.min(cn.M(126.0f), cn.q.y * 0.22f);
        we7 we7Var = new we7(this, context, z6cVar);
        this.b = we7Var;
        bk2 bk2Var = new bk2((byte) 3, this, false);
        this.c = bk2Var;
        bk2Var.i1(1);
        qe7 qe7Var = new qe7(this);
        this.d = qe7Var;
        qe7Var.O = new re7(this);
        rh3 rh3Var = new rh3();
        rh3Var.c = (short) 150;
        rh3Var.e = (short) 150;
        rh3Var.f = (short) 150;
        rh3Var.g = (short) 150;
        rh3Var.d = (short) 150;
        rh3Var.o = k93.f;
        rh3Var.C = false;
        we7Var.setItemAnimator(rh3Var);
        we7Var.setClipToPadding(false);
        we7Var.setLayoutManager(bk2Var);
        ne7 ne7Var = new ne7(context, j, j2, new se7(this, eVar), z6cVar, h());
        this.f = ne7Var;
        ma8 ma8Var = new ma8();
        ma8Var.d = null;
        ma8Var.f = false;
        ai5 ai5Var = new ai5(ma8Var, (byte) 1);
        ma8Var.c = ne7Var;
        ne7Var.B(ai5Var);
        this.e = ma8Var;
        we7Var.setAdapter(ma8Var);
        we7Var.setTranslationY(cn.M(6.0f));
        addView(we7Var, eff.c(-1.0f, -1));
        setReversed(false);
    }

    public boolean a() {
        return true;
    }

    public final void b() {
        qe7 qe7Var;
        ne7 ne7Var;
        we7 we7Var = this.b;
        if (we7Var == null || this.c == null) {
            return;
        }
        boolean g = g();
        this.s = 0.0f;
        ma8 ma8Var = this.e;
        if (g) {
            float min = Math.min(Math.max(0.0f, we7Var.getTranslationY() + (ma8Var.f ? ma8Var.e.getTop() : getHeight())) + this.s, (1.0f - this.R) * getHeight());
            this.n = 0.0f;
            this.r = min;
        } else {
            this.n = Math.max(Math.max(0.0f, we7Var.getTranslationY() + (ma8Var.f ? ma8Var.e.getBottom() : 0)) - this.s, this.R * getHeight());
            this.r = getMeasuredHeight();
        }
        ho0 ho0Var = this.W;
        if (ho0Var != null) {
            ho0Var.setBounds(0, ((int) this.n) - cn.M(5.0f), getMeasuredWidth(), cn.M(5.0f) + ((int) this.r));
            this.a0.rewind();
            Rect rect = this.W.V.m;
            RectF rectF = this.b0;
            rectF.set(rect);
            if (we7Var == null || (qe7Var = this.d) == null || we7Var.getLayoutManager() != qe7Var || (ne7Var = this.f) == null || ne7Var.V == null) {
                this.a0.addRoundRect(rectF, cn.M(22.0f), cn.M(22.0f), Path.Direction.CW);
            } else {
                rectF.inset(cn.M(2.0f), cn.M(2.0f));
                this.a0.addRoundRect(rectF, cn.M(20.0f), cn.M(20.0f), Path.Direction.CW);
            }
            this.a0.close();
            invalidate();
        }
    }

    public final void c() {
        int i;
        qe7 qe7Var;
        ne7 ne7Var;
        we7 we7Var = this.b;
        if (we7Var == null || this.c == null) {
            return;
        }
        boolean z = (we7Var == null || (qe7Var = this.d) == null || we7Var.getLayoutManager() != qe7Var || (ne7Var = this.f) == null || ne7Var.V == null) ? false : true;
        if (this.W == null) {
            we7Var.setPadding(0, 0, 0, 0);
            return;
        }
        float f = 5.0f;
        int M = cn.M(z ? 7.0f : 5.0f);
        if (z) {
            i = cn.M(2.0f);
            f = 7.0f;
        } else {
            i = 0;
        }
        we7Var.setPadding(M, i, cn.M(f), z ? cn.M(2.0f) : 0);
    }

    public final float d() {
        if (getVisibility() != 0 || g()) {
            return 0.0f;
        }
        return getMeasuredHeight() - this.n;
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v28.r4) {
            cn.e0(this.b, new zo0((byte) 17));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float min;
        ho0 ho0Var = this.W;
        if (ho0Var != null) {
            ho0Var.draw(canvas);
            canvas.save();
            canvas.clipPath(this.a0);
            super.dispatchDraw(canvas);
            canvas.restore();
            return;
        }
        boolean g = g();
        ne7 ne7Var = this.f;
        this.s = cn.M((((ne7Var.N() || ne7Var.V != null) && (ne7Var.B0 || ne7Var.E0 != null) && ne7Var.I() == null && ne7Var.Y == null) ? 2 : 0) + 2);
        canvas.save();
        float M = cn.M(6.0f);
        float f = this.n;
        ma8 ma8Var = this.e;
        we7 we7Var = this.b;
        Rect rect = this.H;
        if (g) {
            float min2 = Math.min(Math.max(0.0f, we7Var.getTranslationY() + (ma8Var.f ? ma8Var.e.getTop() : getHeight())) + this.s, (1.0f - this.R) * getHeight());
            this.n = 0.0f;
            int measuredWidth = getMeasuredWidth();
            this.r = min2;
            rect.set(0, 0, measuredWidth, (int) min2);
            min = Math.min(M, Math.abs(getMeasuredHeight() - this.r));
            if (min > 0.0f) {
                canvas.clipRect(0, 0, getWidth(), getHeight());
                rect.top -= (int) min;
            }
        } else {
            if (we7Var.getLayoutManager() == this.d) {
                this.s += cn.M(2.0f);
                M += cn.M(2.0f);
            }
            float max = Math.max(0.0f, we7Var.getTranslationY() + (ma8Var.f ? ma8Var.e.getBottom() : 0)) - this.s;
            this.n = max;
            float max2 = Math.max(max, this.R * getHeight());
            this.n = max2;
            int measuredWidth2 = getMeasuredWidth();
            float measuredHeight = getMeasuredHeight();
            this.r = measuredHeight;
            rect.set(0, (int) max2, measuredWidth2, (int) measuredHeight);
            min = Math.min(M, Math.abs(this.n));
            if (min > 0.0f) {
                canvas.clipRect(0, 0, getWidth(), getHeight());
                rect.bottom += (int) min;
            }
        }
        if (Math.abs(f - this.n) > 0.1f) {
            i();
        }
        if (this.J == null) {
            Paint paint = new Paint(1);
            this.J = paint;
            paint.setShadowLayer(cn.M(4.0f), 0.0f, 0.0f, 503316480);
        }
        Paint paint2 = this.J;
        Integer num = this.K;
        paint2.setColor(num != null ? num.intValue() : d7c.u0(d7c.De, this.a));
        f(canvas, rect, min);
        canvas.clipRect(rect);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    public final float e() {
        if (getVisibility() == 0 && g()) {
            return this.r;
        }
        return 0.0f;
    }

    public void f(Canvas canvas, Rect rect, float f) {
        RectF rectF = cn.P;
        rectF.set(rect);
        canvas.drawRoundRect(rectF, f, f, this.J);
    }

    public final boolean g() {
        go9 layoutManager = this.b.getLayoutManager();
        bk2 bk2Var = this.c;
        return layoutManager == bk2Var && bk2Var.t;
    }

    public ne7 getAdapter() {
        return this.f;
    }

    public bi6 getCurrentLayoutManager() {
        go9 layoutManager = this.b.getLayoutManager();
        bk2 bk2Var = this.c;
        return layoutManager == bk2Var ? bk2Var : this.d;
    }

    public we7 getListView() {
        return this.b;
    }

    public bi6 getNeededLayoutManager() {
        ne7 ne7Var = this.f;
        return ((ne7Var.N() || ne7Var.V != null) && (ne7Var.B0 || ne7Var.E0 != null)) ? this.d : this.c;
    }

    public boolean h() {
        return this instanceof fl8;
    }

    public final void o(boolean z) {
        if (z) {
            boolean g = g();
            if (!this.N) {
                this.M = true;
                we7 we7Var = this.b;
                go9 layoutManager = we7Var.getLayoutManager();
                bk2 bk2Var = this.c;
                if (layoutManager == bk2Var) {
                    bk2Var.g1(0, g ? -100000 : 100000);
                }
                if (getVisibility() == 8) {
                    this.R = 1.0f;
                    we7Var.setTranslationY(g ? -(this.w + cn.M(12.0f)) : we7Var.computeVerticalScrollOffset() + this.w);
                }
            }
            setVisibility(0);
        } else {
            this.M = false;
        }
        this.N = z;
        r17 r17Var = this.O;
        cn.r(r17Var);
        h8b h8bVar = this.P;
        if (h8bVar != null) {
            h8bVar.d();
        }
        e eVar = this.h;
        cn.h3(r17Var, (eVar == null || !eVar.getFragmentBeginToShow()) ? 100L : 0L);
        if (z) {
            m();
        } else {
            j();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        v28.e().b(this, v28.r4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v28.e().n(this, v28.r4);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        b();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        c();
        super.onMeasure(i, i2);
    }

    public final void p(ue7 ue7Var) {
        this.y = ue7Var;
        we7 listView = getListView();
        k0 k0Var = new k0(this, ue7Var, (byte) 16);
        this.x = k0Var;
        listView.setOnItemClickListener(k0Var);
        getListView().setOnTouchListener(new c7(this, (byte) 9));
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.L) {
            return;
        }
        super.requestLayout();
    }

    public void setBackgroundDrawable(ho0 ho0Var) {
        this.W = ho0Var;
        ho0Var.s(cn.M(22.0f));
        this.W.r(cn.M(5.0f));
        c();
    }

    public void setDialogId(long j) {
        ne7 ne7Var = this.f;
        if (ne7Var.n != j) {
            ne7Var.n = j;
        }
    }

    public void setIgnoreLayout(boolean z) {
        this.L = z;
    }

    public void setOverrideColor(int i) {
        this.K = Integer.valueOf(i);
        invalidate();
    }

    public void setReversed(boolean z) {
        if (z != g()) {
            this.M = true;
            this.c.j1(z);
            ne7 ne7Var = this.f;
            if (ne7Var.P0 != z) {
                ne7Var.P0 = z;
                int i = ne7Var.Q0;
                if (i > 0) {
                    ne7Var.g(0);
                }
                if (i > 1) {
                    ne7Var.g(i - 1);
                }
            }
        }
    }

    public void i() {
    }

    public void j() {
    }

    public void m() {
    }

    public void k(TLRPC.BotInlineResult botInlineResult) {
    }

    public void l(boolean z) {
    }

    public void n(boolean z) {
    }
}
