// default package

import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.WeakHashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.o;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class xy0 extends FrameLayout {
    public static final HashMap L = new HashMap();
    public static final HashMap M = new HashMap();
    public static TextPaint N;
    public boolean E;
    public final RectF F;
    public ValueAnimator G;
    public float H;
    public int I;
    public final HashSet J;
    public final HashSet K;
    public final Paint a;
    public boolean b;
    public boolean c;
    public final ActionBarLayout d;
    public final vy0 e;
    public int f;
    public final tl h;
    public int n;
    public final tl r;
    public boolean s;
    public final um w;
    public int x;
    public boolean y;

    public xy0(Context context, ActionBarLayout actionBarLayout) {
        super(context);
        this.a = new Paint(1);
        this.b = true;
        this.c = false;
        k63 k63Var = k63.h;
        this.h = new tl(this, 200L, k63Var, 0);
        this.r = new tl(this, 200L, k63Var, 0);
        this.w = new um(this, 0L, 200L, k63Var);
        this.x = ygc.t0;
        this.F = new RectF();
        this.J = new HashSet();
        this.K = new HashSet();
        this.d = actionBarLayout;
        setNavigationBarColor(wtb.w0(null, wtb.a7, false));
        vy0 vy0Var = new vy0(this, this);
        this.e = vy0Var;
        knc.l(this, vy0Var);
        n();
        o(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static TextPaint getTextPaint() {
        if (N == null) {
            TextPaint textPaint = new TextPaint(1);
            N = textPaint;
            textPaint.setTypeface(pl.o());
            N.setTextSize(pl.M(17.0f));
        }
        return N;
    }

    public static String p(String str) {
        if (str == null) {
            return null;
        }
        int indexOf = str.indexOf(35);
        return indexOf >= 0 ? str.substring(0, indexOf + 1) : str;
    }

    public final void b() {
        ValueAnimator valueAnimator;
        ArrayList<wy0> tabs = getTabs();
        int size = tabs.size();
        if (size == 0) {
            return;
        }
        wy0 wy0Var = (wy0) a10.g(1, tabs);
        LaunchActivity launchActivity = LaunchActivity.H1;
        fz0 fz0Var = launchActivity == null ? null : launchActivity.x0;
        if (fz0Var != null && (valueAnimator = fz0Var.d) != null) {
            valueAnimator.cancel();
            fz0Var.d = null;
        }
        if (size == 1 || fz0Var == null) {
            e(wy0Var);
        } else {
            fz0Var.f();
        }
    }

    public final uy0 c(wy0 wy0Var) {
        ArrayList<uy0> tabDrawables = getTabDrawables();
        for (int i = 0; i < tabDrawables.size(); i++) {
            if (tabDrawables.get(i).a == wy0Var) {
                return tabDrawables.get(i);
            }
        }
        return null;
    }

    public final void d(RectF rectF, float f) {
        rectF.set(pl.M(4.0f), (getHeight() - pl.M(4.0f)) - pl.M(50.0f), getWidth() - pl.M(4.0f), getHeight() - pl.M(4.0f));
        rectF.offset(0.0f, (-pl.M(8.0f)) * f);
        float T1 = pl.T1(1.0f, 0.95f, Math.abs(f));
        float centerX = rectF.centerX();
        float centerY = rectF.centerY();
        float width = rectF.width();
        float height = rectF.height();
        float f2 = (width / 2.0f) * T1;
        rectF.left = centerX - f2;
        rectF.right = centerX + f2;
        float f3 = (height / 2.0f) * T1;
        rectF.top = centerY - f3;
        rectF.bottom = centerY + f3;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        getTabs();
        ArrayList<uy0> tabDrawables = getTabDrawables();
        if (this.H > 0.0f) {
            this.a.setColor(this.h.a(this.f, false));
            super.dispatchDraw(canvas);
            int a = this.r.a(this.n, false);
            float d = this.w.d(this.s);
            if (this.b) {
                int i = 0;
                while (i < tabDrawables.size()) {
                    uy0 uy0Var = tabDrawables.get(i);
                    float c = uy0Var.c();
                    float b = uy0Var.b();
                    if (b <= 0.0f || c > 1.99f) {
                        canvas2 = canvas;
                    } else {
                        RectF rectF = this.F;
                        d(rectF, c);
                        uy0Var.w = 0.0f;
                        boolean z = d > 0.5f;
                        uy0Var.m = a;
                        uy0Var.o = z;
                        canvas2 = canvas;
                        uy0Var.a(pl.M(18.0f), b, 1.0f, canvas2, rectF);
                    }
                    i++;
                    canvas = canvas2;
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        vy0 vy0Var;
        if (!this.b || getTabs().isEmpty() || (vy0Var = this.e) == null || !vy0Var.f(motionEvent)) {
            return super.dispatchHoverEvent(motionEvent);
        }
        return true;
    }

    public final void e(wy0 wy0Var) {
        cw1 cw1Var;
        os1 os1Var;
        e Q = LaunchActivity.Q();
        if (Q == null || Q.getParentActivity() == null) {
            return;
        }
        boolean z = Q instanceof cw1;
        if (z && (os1Var = (cw1Var = (cw1) Q).a0) != null) {
            os1Var.V();
            cw1Var.a0.N0(true, false, true);
        }
        if (wy0Var.J == null) {
            new y0(this, wy0Var, (byte) 8).a(Q);
            if (wy0Var.C) {
                if (z && ((cw1) Q).a() == wy0Var.a.c) {
                    return;
                }
                this.c = true;
                pl.f3(new sv0(this, Q, cw1.ga(wy0Var.a.c), (byte) 3), 220L);
                return;
            }
            return;
        }
        e sheetFragment = this.d.getSheetFragment();
        o oVar = wy0Var.J;
        fx fxVar = oVar.L;
        ry0.a(fxVar);
        sheetFragment.addSheet(fxVar);
        ex exVar = fxVar.c;
        fxVar.h = false;
        fxVar.n = false;
        ValueAnimator valueAnimator = fxVar.E;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = fxVar.F;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        fxVar.y = 0.0f;
        fxVar.x = 0.0f;
        fxVar.r();
        fxVar.A();
        exVar.invalidate();
        exVar.requestLayout();
        oVar.W(sheetFragment.getParentActivity(), sheetFragment);
        fxVar.q(sheetFragment);
        fxVar.o();
        h(this.x, wy0Var, false);
    }

    public final void f() {
        ArrayList<wy0> tabs = getTabs();
        ArrayList<uy0> tabDrawables = getTabDrawables();
        for (int i = 0; i < tabs.size(); i++) {
            tabs.get(i).a();
        }
        tabs.clear();
        for (int i2 = 0; i2 < tabDrawables.size(); i2++) {
            tabDrawables.get(i2).d = -1;
        }
        n();
        o(true);
        invalidate();
        tabs.isEmpty();
    }

    public final void g(wy0 wy0Var, qic qicVar) {
        String str;
        if (wy0Var == null) {
            qicVar.a(Boolean.TRUE);
            return;
        }
        if (!wy0Var.y) {
            h(this.x, wy0Var, true);
            qicVar.a(Boolean.TRUE);
            return;
        }
        TLRPC.User X1 = ah7.s1(wy0Var.a.a).X1(Long.valueOf(wy0Var.a.c));
        if (X1 != null) {
            str = jx2.m(0, X1.first_name, X1.last_name);
        } else {
            x5d x5dVar = wy0Var.a;
            str = x5dVar.g == 6 ? x5dVar.e : null;
        }
        boolean[] zArr = {false};
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = str;
        qdVar.U = qf6.M0(2131752890, null);
        alertDialog$Builder.j(qf6.M0(2131752889, null), new fh(this, zArr, wy0Var, qicVar, r9));
        alertDialog$Builder.g(qf6.M0(2131752562, null), new qe(zArr, (Object) qicVar, (Object) r9, (byte) 8));
        qd[] qdVarArr = {qdVar};
        qdVar.setOnDismissListener(new sy0(zArr, qicVar));
        qdVarArr[0].show();
        uub.X((TextView) qdVarArr[0].c(-1), wtb.q7, null);
    }

    public Paint getBackgroundPaint() {
        return this.a;
    }

    public int getExpandedHeight() {
        int size = getTabs().size();
        if (size == 0) {
            return 0;
        }
        return size == 1 ? pl.M(60.0f) : pl.M(68.0f);
    }

    public ArrayList<uy0> getTabDrawables() {
        int i = this.x;
        Integer valueOf = Integer.valueOf(i);
        HashMap hashMap = M;
        ArrayList<uy0> arrayList = (ArrayList) hashMap.get(valueOf);
        if (arrayList != null) {
            return arrayList;
        }
        Integer valueOf2 = Integer.valueOf(i);
        ArrayList<uy0> arrayList2 = new ArrayList<>();
        hashMap.put(valueOf2, arrayList2);
        return arrayList2;
    }

    public ArrayList<wy0> getTabs() {
        int i = this.x;
        Integer valueOf = Integer.valueOf(i);
        HashMap hashMap = L;
        ArrayList<wy0> arrayList = (ArrayList) hashMap.get(valueOf);
        if (arrayList != null) {
            return arrayList;
        }
        Integer valueOf2 = Integer.valueOf(i);
        ArrayList<wy0> arrayList2 = new ArrayList<>();
        hashMap.put(valueOf2, arrayList2);
        return arrayList2;
    }

    public final boolean h(int i, wy0 wy0Var, boolean z) {
        Integer valueOf = Integer.valueOf(i);
        HashMap hashMap = L;
        ArrayList arrayList = (ArrayList) hashMap.get(valueOf);
        if (arrayList == null) {
            Integer valueOf2 = Integer.valueOf(i);
            ArrayList arrayList2 = new ArrayList();
            hashMap.put(valueOf2, arrayList2);
            arrayList = arrayList2;
        }
        Integer valueOf3 = Integer.valueOf(i);
        HashMap hashMap2 = M;
        ArrayList arrayList3 = (ArrayList) hashMap2.get(valueOf3);
        if (arrayList3 == null) {
            Integer valueOf4 = Integer.valueOf(i);
            arrayList3 = new ArrayList();
            hashMap2.put(valueOf4, arrayList3);
        }
        arrayList.remove(wy0Var);
        if (z) {
            wy0Var.a();
        }
        for (int i2 = 0; i2 < arrayList3.size(); i2++) {
            uy0 uy0Var = (uy0) arrayList3.get(i2);
            int indexOf = arrayList.indexOf(uy0Var.a);
            uy0Var.d = indexOf;
            if (indexOf >= 0) {
                uy0Var.c = indexOf;
            }
        }
        n();
        pl.f3(new sv0(this, arrayList3, wy0Var, (byte) 4), 320L);
        o(true);
        invalidate();
        vy0 vy0Var = this.e;
        if (vy0Var != null) {
            vy0Var.i();
        }
        return arrayList.isEmpty();
    }

    public final void i(int i, boolean z) {
        if (i != this.f) {
            ActionBarLayout actionBarLayout = this.d;
            if (!actionBarLayout.R || actionBarLayout.U) {
                z = false;
            }
            this.f = i;
            int v = wtb.v(i, wtb.p1((pl.B(i) > 0.721f ? 1 : (pl.B(i) == 0.721f ? 0 : -1)) < 0 ? 0.08f : 0.75f, -1));
            this.n = v;
            this.s = pl.B(v) < 0.721f;
            if (!z) {
                this.h.a(this.f, true);
                this.r.a(this.n, true);
                this.w.f(this.s, true);
            }
            invalidate();
        }
    }

    public final boolean j(float f, float f2, int i) {
        ArrayList<wy0> tabs = getTabs();
        ArrayList<uy0> tabDrawables = getTabDrawables();
        if (this.b) {
            wy0 wy0Var = tabs.isEmpty() ? null : tabs.get(0);
            uy0 c = c(wy0Var);
            if (c != null) {
                fg0 fg0Var = c.l;
                float c2 = c.c();
                RectF rectF = this.F;
                d(rectF, c2);
                byte b = 2;
                if (i == 0 || i == 2) {
                    boolean contains = fg0Var.getBounds().contains((int) (f - rectF.left), (int) (f2 - rectF.centerY()));
                    this.y = contains;
                    this.E = !contains && rectF.contains(f, f2);
                    fg0Var.setState(this.y ? new int[]{R.attr.state_pressed, R.attr.state_enabled} : new int[0]);
                } else if (i == 1 || i == 3) {
                    if (this.E && i == 1) {
                        b();
                    } else if (this.y && i == 1) {
                        g(wy0Var, new zm0(b));
                    }
                    this.y = false;
                    this.E = false;
                    fg0Var.setState(new int[0]);
                }
                for (int i2 = 0; i2 < tabDrawables.size(); i2++) {
                    if (tabDrawables.get(i2) != c) {
                        tabDrawables.get(i2).l.setState(new int[0]);
                    }
                }
            } else {
                this.E = false;
                this.y = false;
            }
        } else {
            this.E = false;
            this.y = false;
        }
        return this.E || this.y;
    }

    public final wy0 k(u87 u87Var) {
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        TLRPC.WebPage webPage;
        if (u87Var == null || (message = u87Var.k) == null || (messageMedia = message.media) == null || (webPage = messageMedia.webpage) == null) {
            return null;
        }
        return m(webPage);
    }

    public final wy0 l(x5d x5dVar) {
        Integer valueOf = Integer.valueOf(this.x);
        HashMap hashMap = L;
        ArrayList arrayList = (ArrayList) hashMap.get(valueOf);
        if (arrayList == null) {
            Integer valueOf2 = Integer.valueOf(this.x);
            ArrayList arrayList2 = new ArrayList();
            hashMap.put(valueOf2, arrayList2);
            arrayList = arrayList2;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            wy0 wy0Var = (wy0) arrayList.get(i);
            if (x5dVar.equals(wy0Var.a)) {
                e(wy0Var);
                return wy0Var;
            }
        }
        return null;
    }

    public final wy0 m(TLRPC.WebPage webPage) {
        if (webPage == null) {
            return null;
        }
        ArrayList<wy0> tabs = getTabs();
        for (int i = 0; i < tabs.size(); i++) {
            wy0 wy0Var = tabs.get(i);
            o oVar = wy0Var.J;
            if (oVar != null && !oVar.e0.isEmpty()) {
                Object g = a10.g(1, wy0Var.J.e0);
                if ((g instanceof TLRPC.WebPage) && ((TLRPC.WebPage) g).id == webPage.id) {
                    e(wy0Var);
                    return wy0Var;
                }
            }
        }
        return null;
    }

    public final void n() {
        CharSequence m;
        ArrayList<wy0> tabs = getTabs();
        ArrayList<uy0> tabDrawables = getTabDrawables();
        CharSequence charSequence = null;
        for (int i = 0; i < tabDrawables.size(); i++) {
            uy0 uy0Var = tabDrawables.get(i);
            if (tabs.size() <= 1 || uy0Var.c != 0) {
                m = tx3.m(uy0Var.a.b(), getTextPaint().getFontMetricsInt(), false, null, 0);
                uy0Var.v = null;
            } else {
                m = tx3.m(qf6.G(tabs.size() - 1, "BotMoreTabs", uy0Var.a.b()), getTextPaint().getFontMetricsInt(), false, null, 0);
                if (m == null) {
                    uy0Var.v = null;
                } else {
                    uy0Var.v = new nqb(m, 17.0f, pl.o());
                }
            }
            charSequence = m;
        }
        if (tabs.isEmpty()) {
            setImportantForAccessibility(2);
            setContentDescription(qf6.a0(null, null, 2131754744, ""));
        } else {
            setImportantForAccessibility(1);
            if (charSequence == null) {
                charSequence = "";
            }
            setContentDescription(qf6.a0(null, null, 2131754744, charSequence));
        }
    }

    public final void o(boolean z) {
        if (this.I != getExpandedHeight()) {
            ValueAnimator valueAnimator = this.G;
            if (valueAnimator != null) {
                this.G = null;
                valueAnimator.cancel();
            }
            this.I = getExpandedHeight();
            Iterator it = this.K.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
            if (z) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.H, this.I);
                this.G = ofFloat;
                ofFloat.addUpdateListener(new g0(this, (byte) 21));
                this.G.addListener(new h0(this, (byte) 28));
                this.G.setDuration(250L);
                this.G.setInterpolator(hb.w);
                this.G.start();
            } else {
                this.H = this.I;
                invalidate();
            }
            Object parent = getParent();
            if (parent instanceof View) {
                WeakHashMap weakHashMap = knc.a;
                anc.c((View) parent);
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return j(motionEvent.getX(), motionEvent.getY(), motionEvent.getAction()) || super.onTouchEvent(motionEvent);
    }

    public void setCurrentAccount(int i) {
        if (this.x != i) {
            this.x = i;
            o(false);
            invalidate();
        }
    }

    public void setNavigationBarColor(int i) {
        i(i, true);
    }

    public void setupTab(uy0 uy0Var) {
        int a = this.r.a(this.n, false);
        float d = this.w.d(this.s);
        uy0Var.w = 0.0f;
        boolean z = d > 0.5f;
        uy0Var.m = a;
        uy0Var.o = z;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        super.verifyDrawable(drawable);
        return true;
    }
}
