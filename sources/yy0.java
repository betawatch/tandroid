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
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.l;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class yy0 extends FrameLayout {
    public static final HashMap O = new HashMap();
    public static final HashMap P = new HashMap();
    public static TextPaint Q;
    public boolean H;
    public final RectF I;
    public ValueAnimator J;
    public float K;
    public int L;
    public final HashSet M;
    public final HashSet N;
    public final Paint a;
    public boolean b;
    public boolean c;
    public final ActionBarLayout d;
    public final wy0 e;
    public int f;
    public final tm h;
    public int n;
    public final tm r;
    public boolean s;
    public final un w;
    public int x;
    public boolean y;

    public yy0(Context context, ActionBarLayout actionBarLayout) {
        super(context);
        this.a = new Paint(1);
        this.b = true;
        this.c = false;
        q33 q33Var = q33.h;
        this.h = new tm(this, 200L, q33Var, 0);
        this.r = new tm(this, 200L, q33Var, 0);
        this.w = new un(this, 0L, 200L, q33Var);
        this.x = yhf.w0;
        this.I = new RectF();
        this.M = new HashSet();
        this.N = new HashSet();
        this.d = actionBarLayout;
        setNavigationBarColor(eve.v0(null, eve.U6, false));
        wy0 wy0Var = new wy0(this, this);
        this.e = wy0Var;
        eqf.l(this, wy0Var);
        n();
        o(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static TextPaint getTextPaint() {
        if (Q == null) {
            TextPaint textPaint = new TextPaint(1);
            Q = textPaint;
            textPaint.setTypeface(pm.o());
            Q.setTextSize(pm.M(17.0f));
        }
        return Q;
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
        ArrayList<xy0> tabs = getTabs();
        int size = tabs.size();
        if (size == 0) {
            return;
        }
        xy0 xy0Var = (xy0) b50.g(1, tabs);
        LaunchActivity launchActivity = LaunchActivity.N1;
        hz0 hz0Var = launchActivity == null ? null : launchActivity.A0;
        if (hz0Var != null && (valueAnimator = hz0Var.d) != null) {
            valueAnimator.cancel();
            hz0Var.d = null;
        }
        if (size == 1 || hz0Var == null) {
            e(xy0Var);
        } else {
            hz0Var.f();
        }
    }

    public final vy0 c(xy0 xy0Var) {
        ArrayList<vy0> tabDrawables = getTabDrawables();
        for (int i = 0; i < tabDrawables.size(); i++) {
            if (tabDrawables.get(i).a == xy0Var) {
                return tabDrawables.get(i);
            }
        }
        return null;
    }

    public final void d(RectF rectF, float f) {
        rectF.set(pm.M(4.0f), (getHeight() - pm.M(4.0f)) - pm.M(50.0f), getWidth() - pm.M(4.0f), getHeight() - pm.M(4.0f));
        rectF.offset(0.0f, (-pm.M(8.0f)) * f);
        float V1 = pm.V1(1.0f, 0.95f, Math.abs(f));
        float centerX = rectF.centerX();
        float centerY = rectF.centerY();
        float width = rectF.width();
        float height = rectF.height();
        float f2 = (width / 2.0f) * V1;
        rectF.left = centerX - f2;
        rectF.right = centerX + f2;
        float f3 = (height / 2.0f) * V1;
        rectF.top = centerY - f3;
        rectF.bottom = centerY + f3;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        getTabs();
        ArrayList<vy0> tabDrawables = getTabDrawables();
        if (this.K > 0.0f) {
            this.a.setColor(this.h.a(this.f, false));
            super.dispatchDraw(canvas);
            int a = this.r.a(this.n, false);
            float e = this.w.e(this.s);
            if (this.b) {
                int i = 0;
                while (i < tabDrawables.size()) {
                    vy0 vy0Var = tabDrawables.get(i);
                    float c = vy0Var.c();
                    float b = vy0Var.b();
                    if (b <= 0.0f || c > 1.99f) {
                        canvas2 = canvas;
                    } else {
                        RectF rectF = this.I;
                        d(rectF, c);
                        vy0Var.w = 0.0f;
                        boolean z = e > 0.5f;
                        vy0Var.m = a;
                        vy0Var.o = z;
                        canvas2 = canvas;
                        vy0Var.a(pm.M(18.0f), b, 1.0f, canvas2, rectF);
                    }
                    i++;
                    canvas = canvas2;
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        wy0 wy0Var;
        if (!this.b || getTabs().isEmpty() || (wy0Var = this.e) == null || !wy0Var.f(motionEvent)) {
            return super.dispatchHoverEvent(motionEvent);
        }
        return true;
    }

    public final void e(xy0 xy0Var) {
        ku1 ku1Var;
        pr1 pr1Var;
        e R = LaunchActivity.R();
        if (R == null || R.getParentActivity() == null) {
            return;
        }
        boolean z = R instanceof ku1;
        if (z && (pr1Var = (ku1Var = (ku1) R).e0) != null) {
            pr1Var.W();
            ku1Var.e0.Q0();
        }
        if (xy0Var.J == null) {
            new x0(this, xy0Var, (byte) 10).a(R);
            if (xy0Var.C) {
                if (z && ((ku1) R).a() == xy0Var.a.c) {
                    return;
                }
                this.c = true;
                pm.i3(new vv0(this, R, ku1.ra(xy0Var.a.c), (byte) 3), 220L);
                return;
            }
            return;
        }
        e sheetFragment = this.d.getSheetFragment();
        l lVar = xy0Var.J;
        wx wxVar = lVar.O;
        sy0.a(wxVar);
        sheetFragment.addSheet(wxVar);
        vx vxVar = wxVar.c;
        wxVar.h = false;
        wxVar.n = false;
        ValueAnimator valueAnimator = wxVar.H;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = wxVar.I;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        wxVar.y = 0.0f;
        wxVar.x = 0.0f;
        wxVar.r();
        wxVar.A();
        vxVar.invalidate();
        vxVar.requestLayout();
        lVar.W(sheetFragment.getParentActivity(), sheetFragment);
        wxVar.q(sheetFragment);
        wxVar.o();
        h(this.x, xy0Var, false);
    }

    public final void f() {
        ArrayList<xy0> tabs = getTabs();
        ArrayList<vy0> tabDrawables = getTabDrawables();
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

    public final void g(xy0 xy0Var, xjf xjfVar) {
        String str;
        if (xy0Var == null) {
            xjfVar.a(Boolean.TRUE);
            return;
        }
        if (!xy0Var.y) {
            h(this.x, xy0Var, true);
            xjfVar.a(Boolean.TRUE);
            return;
        }
        w8d b2 = rd7.w1(xy0Var.a.a).b2(Long.valueOf(xy0Var.a.c));
        if (b2 != null) {
            str = wu2.m(0, b2.first_name, b2.last_name);
        } else {
            g8g g8gVar = xy0Var.a;
            str = g8gVar.g == 6 ? g8gVar.e : null;
        }
        boolean[] zArr = {false};
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = str;
        bfVar.X = md6.M0(2131752860, null);
        alertDialog$Builder.j(md6.M0(2131752859, null), new ti(this, zArr, xy0Var, xjfVar, r9));
        alertDialog$Builder.g(md6.M0(2131752532, null), new eg(zArr, (Object) xjfVar, (Object) r9, (byte) 8));
        bf[] bfVarArr = {bfVar};
        bfVar.setOnDismissListener(new ty0(zArr, xjfVar));
        bfVarArr[0].show();
        fwe.X((TextView) bfVarArr[0].d(-1), eve.k7, null);
    }

    public Paint getBackgroundPaint() {
        return this.a;
    }

    public int getExpandedHeight() {
        int size = getTabs().size();
        if (size == 0) {
            return 0;
        }
        return size == 1 ? pm.M(60.0f) : pm.M(68.0f);
    }

    public ArrayList<vy0> getTabDrawables() {
        int i = this.x;
        Integer valueOf = Integer.valueOf(i);
        HashMap hashMap = P;
        ArrayList<vy0> arrayList = (ArrayList) hashMap.get(valueOf);
        if (arrayList != null) {
            return arrayList;
        }
        Integer valueOf2 = Integer.valueOf(i);
        ArrayList<vy0> arrayList2 = new ArrayList<>();
        hashMap.put(valueOf2, arrayList2);
        return arrayList2;
    }

    public ArrayList<xy0> getTabs() {
        int i = this.x;
        Integer valueOf = Integer.valueOf(i);
        HashMap hashMap = O;
        ArrayList<xy0> arrayList = (ArrayList) hashMap.get(valueOf);
        if (arrayList != null) {
            return arrayList;
        }
        Integer valueOf2 = Integer.valueOf(i);
        ArrayList<xy0> arrayList2 = new ArrayList<>();
        hashMap.put(valueOf2, arrayList2);
        return arrayList2;
    }

    public final boolean h(int i, xy0 xy0Var, boolean z) {
        Integer valueOf = Integer.valueOf(i);
        HashMap hashMap = O;
        ArrayList arrayList = (ArrayList) hashMap.get(valueOf);
        if (arrayList == null) {
            Integer valueOf2 = Integer.valueOf(i);
            ArrayList arrayList2 = new ArrayList();
            hashMap.put(valueOf2, arrayList2);
            arrayList = arrayList2;
        }
        Integer valueOf3 = Integer.valueOf(i);
        HashMap hashMap2 = P;
        ArrayList arrayList3 = (ArrayList) hashMap2.get(valueOf3);
        if (arrayList3 == null) {
            Integer valueOf4 = Integer.valueOf(i);
            arrayList3 = new ArrayList();
            hashMap2.put(valueOf4, arrayList3);
        }
        arrayList.remove(xy0Var);
        if (z) {
            xy0Var.a();
        }
        for (int i2 = 0; i2 < arrayList3.size(); i2++) {
            vy0 vy0Var = (vy0) arrayList3.get(i2);
            int indexOf = arrayList.indexOf(vy0Var.a);
            vy0Var.d = indexOf;
            if (indexOf >= 0) {
                vy0Var.c = indexOf;
            }
        }
        n();
        pm.i3(new vv0(this, arrayList3, xy0Var, (byte) 4), 320L);
        o(true);
        invalidate();
        wy0 wy0Var = this.e;
        if (wy0Var != null) {
            wy0Var.i();
        }
        return arrayList.isEmpty();
    }

    public final void i(int i, boolean z) {
        if (i != this.f) {
            ActionBarLayout actionBarLayout = this.d;
            if (!actionBarLayout.U || actionBarLayout.a0) {
                z = false;
            }
            this.f = i;
            int s = eve.s(i, eve.q1((pm.B(i) > 0.721f ? 1 : (pm.B(i) == 0.721f ? 0 : -1)) < 0 ? 0.08f : 0.75f, -1));
            this.n = s;
            this.s = pm.B(s) < 0.721f;
            if (!z) {
                this.h.a(this.f, true);
                this.r.a(this.n, true);
                this.w.g(this.s, true);
            }
            invalidate();
        }
    }

    public final boolean j(float f, float f2, int i) {
        ArrayList<xy0> tabs = getTabs();
        ArrayList<vy0> tabDrawables = getTabDrawables();
        if (this.b) {
            xy0 xy0Var = tabs.isEmpty() ? null : tabs.get(0);
            vy0 c = c(xy0Var);
            if (c != null) {
                km9 km9Var = c.l;
                float c2 = c.c();
                RectF rectF = this.I;
                d(rectF, c2);
                byte b = 2;
                if (i == 0 || i == 2) {
                    boolean contains = km9Var.getBounds().contains((int) (f - rectF.left), (int) (f2 - rectF.centerY()));
                    this.y = contains;
                    this.H = !contains && rectF.contains(f, f2);
                    km9Var.setState(this.y ? new int[]{R.attr.state_pressed, R.attr.state_enabled} : new int[0]);
                } else if (i == 1 || i == 3) {
                    if (this.H && i == 1) {
                        b();
                    } else if (this.y && i == 1) {
                        g(xy0Var, new rn0(b));
                    }
                    this.y = false;
                    this.H = false;
                    km9Var.setState(new int[0]);
                }
                for (int i2 = 0; i2 < tabDrawables.size(); i2++) {
                    if (tabDrawables.get(i2) != c) {
                        tabDrawables.get(i2).l.setState(new int[0]);
                    }
                }
            } else {
                this.H = false;
                this.y = false;
            }
        } else {
            this.H = false;
            this.y = false;
        }
        return this.H || this.y;
    }

    public final xy0 k(n57 n57Var) {
        a9c a9cVar;
        fec fecVar;
        xcd xcdVar;
        if (n57Var == null || (a9cVar = n57Var.k) == null || (fecVar = a9cVar.media) == null || (xcdVar = fecVar.webpage) == null) {
            return null;
        }
        return l(xcdVar);
    }

    public final xy0 l(xcd xcdVar) {
        if (xcdVar == null) {
            return null;
        }
        ArrayList<xy0> tabs = getTabs();
        for (int i = 0; i < tabs.size(); i++) {
            xy0 xy0Var = tabs.get(i);
            l lVar = xy0Var.J;
            if (lVar != null && !lVar.h0.isEmpty()) {
                Object g = b50.g(1, xy0Var.J.h0);
                if ((g instanceof xcd) && ((xcd) g).id == xcdVar.id) {
                    e(xy0Var);
                    return xy0Var;
                }
            }
        }
        return null;
    }

    public final xy0 m(g8g g8gVar) {
        Integer valueOf = Integer.valueOf(this.x);
        HashMap hashMap = O;
        ArrayList arrayList = (ArrayList) hashMap.get(valueOf);
        if (arrayList == null) {
            Integer valueOf2 = Integer.valueOf(this.x);
            ArrayList arrayList2 = new ArrayList();
            hashMap.put(valueOf2, arrayList2);
            arrayList = arrayList2;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            xy0 xy0Var = (xy0) arrayList.get(i);
            if (g8gVar.equals(xy0Var.a)) {
                e(xy0Var);
                return xy0Var;
            }
        }
        return null;
    }

    public final void n() {
        CharSequence m;
        ArrayList<xy0> tabs = getTabs();
        ArrayList<vy0> tabDrawables = getTabDrawables();
        CharSequence charSequence = null;
        for (int i = 0; i < tabDrawables.size(); i++) {
            vy0 vy0Var = tabDrawables.get(i);
            if (tabs.size() <= 1 || vy0Var.c != 0) {
                m = lw3.m(vy0Var.a.b(), getTextPaint().getFontMetricsInt(), false, null, 0);
                vy0Var.v = null;
            } else {
                m = lw3.m(md6.G(tabs.size() - 1, "BotMoreTabs", vy0Var.a.b()), getTextPaint().getFontMetricsInt(), false, null, 0);
                if (m == null) {
                    vy0Var.v = null;
                } else {
                    vy0Var.v = new tre(m, 17.0f, pm.o());
                }
            }
            charSequence = m;
        }
        if (tabs.isEmpty()) {
            setImportantForAccessibility(2);
            setContentDescription(md6.a0(null, null, 2131754744, ""));
        } else {
            setImportantForAccessibility(1);
            if (charSequence == null) {
                charSequence = "";
            }
            setContentDescription(md6.a0(null, null, 2131754744, charSequence));
        }
    }

    public final void o(boolean z) {
        if (this.L != getExpandedHeight()) {
            ValueAnimator valueAnimator = this.J;
            if (valueAnimator != null) {
                this.J = null;
                valueAnimator.cancel();
            }
            this.L = getExpandedHeight();
            Iterator it = this.N.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
            if (z) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.K, this.L);
                this.J = ofFloat;
                ofFloat.addUpdateListener(new f0(this, (byte) 22));
                this.J.addListener(new g0(this, (byte) 29));
                this.J.setDuration(250L);
                this.J.setInterpolator(kb.w);
                this.J.start();
            } else {
                this.K = this.L;
                invalidate();
            }
            Object parent = getParent();
            if (parent instanceof View) {
                WeakHashMap weakHashMap = eqf.a;
                upf.c((View) parent);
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

    public void setupTab(vy0 vy0Var) {
        int a = this.r.a(this.n, false);
        float e = this.w.e(this.s);
        vy0Var.w = 0.0f;
        boolean z = e > 0.5f;
        vy0Var.m = a;
        vy0Var.o = z;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        super.verifyDrawable(drawable);
        return true;
    }
}
