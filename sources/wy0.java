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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class wy0 extends FrameLayout {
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
    public final uy0 e;
    public int f;
    public final sl h;
    public int n;
    public final sl r;
    public boolean s;
    public final tm w;
    public int x;
    public boolean y;

    public wy0(Context context, ActionBarLayout actionBarLayout) {
        super(context);
        this.a = new Paint(1);
        this.b = true;
        this.c = false;
        j63 j63Var = j63.h;
        this.h = new sl(this, 200L, j63Var, 0);
        this.r = new sl(this, 200L, j63Var, 0);
        this.w = new tm(this, 0L, 200L, j63Var);
        this.x = ygc.t0;
        this.F = new RectF();
        this.J = new HashSet();
        this.K = new HashSet();
        this.d = actionBarLayout;
        setNavigationBarColor(xtb.w0(null, xtb.a7, false));
        uy0 uy0Var = new uy0(this, this);
        this.e = uy0Var;
        knc.l(this, uy0Var);
        n();
        o(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static TextPaint getTextPaint() {
        if (N == null) {
            TextPaint textPaint = new TextPaint(1);
            N = textPaint;
            textPaint.setTypeface(ol.o());
            N.setTextSize(ol.M(17.0f));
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
        ArrayList<vy0> tabs = getTabs();
        int size = tabs.size();
        if (size == 0) {
            return;
        }
        vy0 vy0Var = (vy0) z00.g(1, tabs);
        LaunchActivity launchActivity = LaunchActivity.H1;
        ez0 ez0Var = launchActivity == null ? null : launchActivity.x0;
        if (ez0Var != null && (valueAnimator = ez0Var.d) != null) {
            valueAnimator.cancel();
            ez0Var.d = null;
        }
        if (size == 1 || ez0Var == null) {
            e(vy0Var);
        } else {
            ez0Var.f();
        }
    }

    public final ty0 c(vy0 vy0Var) {
        ArrayList<ty0> tabDrawables = getTabDrawables();
        for (int i = 0; i < tabDrawables.size(); i++) {
            if (tabDrawables.get(i).a == vy0Var) {
                return tabDrawables.get(i);
            }
        }
        return null;
    }

    public final void d(RectF rectF, float f) {
        rectF.set(ol.M(4.0f), (getHeight() - ol.M(4.0f)) - ol.M(50.0f), getWidth() - ol.M(4.0f), getHeight() - ol.M(4.0f));
        rectF.offset(0.0f, (-ol.M(8.0f)) * f);
        float S1 = ol.S1(1.0f, 0.95f, Math.abs(f));
        float centerX = rectF.centerX();
        float centerY = rectF.centerY();
        float width = rectF.width();
        float height = rectF.height();
        float f2 = (width / 2.0f) * S1;
        rectF.left = centerX - f2;
        rectF.right = centerX + f2;
        float f3 = (height / 2.0f) * S1;
        rectF.top = centerY - f3;
        rectF.bottom = centerY + f3;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        getTabs();
        ArrayList<ty0> tabDrawables = getTabDrawables();
        if (this.H > 0.0f) {
            this.a.setColor(this.h.a(this.f, false));
            super.dispatchDraw(canvas);
            int a = this.r.a(this.n, false);
            float d = this.w.d(this.s);
            if (this.b) {
                int i = 0;
                while (i < tabDrawables.size()) {
                    ty0 ty0Var = tabDrawables.get(i);
                    float c = ty0Var.c();
                    float b = ty0Var.b();
                    if (b <= 0.0f || c > 1.99f) {
                        canvas2 = canvas;
                    } else {
                        RectF rectF = this.F;
                        d(rectF, c);
                        ty0Var.w = 0.0f;
                        boolean z = d > 0.5f;
                        ty0Var.m = a;
                        ty0Var.o = z;
                        canvas2 = canvas;
                        ty0Var.a(ol.M(18.0f), b, 1.0f, canvas2, rectF);
                    }
                    i++;
                    canvas = canvas2;
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        uy0 uy0Var;
        if (!this.b || getTabs().isEmpty() || (uy0Var = this.e) == null || !uy0Var.f(motionEvent)) {
            return super.dispatchHoverEvent(motionEvent);
        }
        return true;
    }

    public final void e(vy0 vy0Var) {
        bw1 bw1Var;
        ns1 ns1Var;
        e Q = LaunchActivity.Q();
        if (Q == null || Q.getParentActivity() == null) {
            return;
        }
        boolean z = Q instanceof bw1;
        if (z && (ns1Var = (bw1Var = (bw1) Q).a0) != null) {
            ns1Var.V();
            bw1Var.a0.O0(true, false, true);
        }
        if (vy0Var.J == null) {
            new y0(this, vy0Var, (byte) 8).a(Q);
            if (vy0Var.C) {
                if (z && ((bw1) Q).a() == vy0Var.a.c) {
                    return;
                }
                this.c = true;
                ol.e3(new rv0(this, Q, bw1.ga(vy0Var.a.c), (byte) 3), 220L);
                return;
            }
            return;
        }
        e sheetFragment = this.d.getSheetFragment();
        o oVar = vy0Var.J;
        ex exVar = oVar.L;
        qy0.a(exVar);
        sheetFragment.addSheet(exVar);
        dx dxVar = exVar.c;
        exVar.h = false;
        exVar.n = false;
        ValueAnimator valueAnimator = exVar.E;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = exVar.F;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        exVar.y = 0.0f;
        exVar.x = 0.0f;
        exVar.r();
        exVar.A();
        dxVar.invalidate();
        dxVar.requestLayout();
        oVar.W(sheetFragment.getParentActivity(), sheetFragment);
        exVar.q(sheetFragment);
        exVar.o();
        h(this.x, vy0Var, false);
    }

    public final void f() {
        ArrayList<vy0> tabs = getTabs();
        ArrayList<ty0> tabDrawables = getTabDrawables();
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

    public final void g(vy0 vy0Var, qic qicVar) {
        String str;
        if (vy0Var == null) {
            qicVar.a(Boolean.TRUE);
            return;
        }
        if (!vy0Var.y) {
            h(this.x, vy0Var, true);
            qicVar.a(Boolean.TRUE);
            return;
        }
        TLRPC.User X1 = zg7.s1(vy0Var.a.a).X1(Long.valueOf(vy0Var.a.c));
        if (X1 != null) {
            str = ix2.m(0, X1.first_name, X1.last_name);
        } else {
            x5d x5dVar = vy0Var.a;
            str = x5dVar.g == 6 ? x5dVar.e : null;
        }
        boolean[] zArr = {false};
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = str;
        pdVar.U = pf6.M0(2131752890, null);
        alertDialog$Builder.j(pf6.M0(2131752889, null), new eh(this, zArr, vy0Var, qicVar, r9));
        alertDialog$Builder.g(pf6.M0(2131752562, null), new pe(zArr, (Object) qicVar, (Object) r9, (byte) 8));
        pd[] pdVarArr = {pdVar};
        pdVar.setOnDismissListener(new ry0(zArr, qicVar));
        pdVarArr[0].show();
        vub.X((TextView) pdVarArr[0].c(-1), xtb.q7, null);
    }

    public Paint getBackgroundPaint() {
        return this.a;
    }

    public int getExpandedHeight() {
        int size = getTabs().size();
        if (size == 0) {
            return 0;
        }
        return size == 1 ? ol.M(60.0f) : ol.M(68.0f);
    }

    public ArrayList<ty0> getTabDrawables() {
        int i = this.x;
        Integer valueOf = Integer.valueOf(i);
        HashMap hashMap = M;
        ArrayList<ty0> arrayList = (ArrayList) hashMap.get(valueOf);
        if (arrayList != null) {
            return arrayList;
        }
        Integer valueOf2 = Integer.valueOf(i);
        ArrayList<ty0> arrayList2 = new ArrayList<>();
        hashMap.put(valueOf2, arrayList2);
        return arrayList2;
    }

    public ArrayList<vy0> getTabs() {
        int i = this.x;
        Integer valueOf = Integer.valueOf(i);
        HashMap hashMap = L;
        ArrayList<vy0> arrayList = (ArrayList) hashMap.get(valueOf);
        if (arrayList != null) {
            return arrayList;
        }
        Integer valueOf2 = Integer.valueOf(i);
        ArrayList<vy0> arrayList2 = new ArrayList<>();
        hashMap.put(valueOf2, arrayList2);
        return arrayList2;
    }

    public final boolean h(int i, vy0 vy0Var, boolean z) {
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
        arrayList.remove(vy0Var);
        if (z) {
            vy0Var.a();
        }
        for (int i2 = 0; i2 < arrayList3.size(); i2++) {
            ty0 ty0Var = (ty0) arrayList3.get(i2);
            int indexOf = arrayList.indexOf(ty0Var.a);
            ty0Var.d = indexOf;
            if (indexOf >= 0) {
                ty0Var.c = indexOf;
            }
        }
        n();
        ol.e3(new rv0(this, arrayList3, vy0Var, (byte) 4), 320L);
        o(true);
        invalidate();
        uy0 uy0Var = this.e;
        if (uy0Var != null) {
            uy0Var.i();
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
            int v = xtb.v(i, xtb.p1((ol.B(i) > 0.721f ? 1 : (ol.B(i) == 0.721f ? 0 : -1)) < 0 ? 0.08f : 0.75f, -1));
            this.n = v;
            this.s = ol.B(v) < 0.721f;
            if (!z) {
                this.h.a(this.f, true);
                this.r.a(this.n, true);
                this.w.f(this.s, true);
            }
            invalidate();
        }
    }

    public final boolean j(float f, float f2, int i) {
        ArrayList<vy0> tabs = getTabs();
        ArrayList<ty0> tabDrawables = getTabDrawables();
        if (this.b) {
            vy0 vy0Var = tabs.isEmpty() ? null : tabs.get(0);
            ty0 c = c(vy0Var);
            if (c != null) {
                eg0 eg0Var = c.l;
                float c2 = c.c();
                RectF rectF = this.F;
                d(rectF, c2);
                byte b = 2;
                if (i == 0 || i == 2) {
                    boolean contains = eg0Var.getBounds().contains((int) (f - rectF.left), (int) (f2 - rectF.centerY()));
                    this.y = contains;
                    this.E = !contains && rectF.contains(f, f2);
                    eg0Var.setState(this.y ? new int[]{R.attr.state_pressed, R.attr.state_enabled} : new int[0]);
                } else if (i == 1 || i == 3) {
                    if (this.E && i == 1) {
                        b();
                    } else if (this.y && i == 1) {
                        g(vy0Var, new ym0(b));
                    }
                    this.y = false;
                    this.E = false;
                    eg0Var.setState(new int[0]);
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

    public final vy0 k(t87 t87Var) {
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        TLRPC.WebPage webPage;
        if (t87Var == null || (message = t87Var.k) == null || (messageMedia = message.media) == null || (webPage = messageMedia.webpage) == null) {
            return null;
        }
        return m(webPage);
    }

    public final vy0 l(x5d x5dVar) {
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
            vy0 vy0Var = (vy0) arrayList.get(i);
            if (x5dVar.equals(vy0Var.a)) {
                e(vy0Var);
                return vy0Var;
            }
        }
        return null;
    }

    public final vy0 m(TLRPC.WebPage webPage) {
        if (webPage == null) {
            return null;
        }
        ArrayList<vy0> tabs = getTabs();
        for (int i = 0; i < tabs.size(); i++) {
            vy0 vy0Var = tabs.get(i);
            o oVar = vy0Var.J;
            if (oVar != null && !oVar.e0.isEmpty()) {
                Object g = z00.g(1, vy0Var.J.e0);
                if ((g instanceof TLRPC.WebPage) && ((TLRPC.WebPage) g).id == webPage.id) {
                    e(vy0Var);
                    return vy0Var;
                }
            }
        }
        return null;
    }

    public final void n() {
        CharSequence m;
        ArrayList<vy0> tabs = getTabs();
        ArrayList<ty0> tabDrawables = getTabDrawables();
        CharSequence charSequence = null;
        for (int i = 0; i < tabDrawables.size(); i++) {
            ty0 ty0Var = tabDrawables.get(i);
            if (tabs.size() <= 1 || ty0Var.c != 0) {
                m = sx3.m(ty0Var.a.b(), getTextPaint().getFontMetricsInt(), false, null, 0);
                ty0Var.v = null;
            } else {
                m = sx3.m(pf6.G(tabs.size() - 1, "BotMoreTabs", ty0Var.a.b()), getTextPaint().getFontMetricsInt(), false, null, 0);
                if (m == null) {
                    ty0Var.v = null;
                } else {
                    ty0Var.v = new nqb(m, 17.0f, ol.o());
                }
            }
            charSequence = m;
        }
        if (tabs.isEmpty()) {
            setImportantForAccessibility(2);
            setContentDescription(pf6.a0(null, null, 2131754744, ""));
        } else {
            setImportantForAccessibility(1);
            if (charSequence == null) {
                charSequence = "";
            }
            setContentDescription(pf6.a0(null, null, 2131754744, charSequence));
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

    public void setupTab(ty0 ty0Var) {
        int a = this.r.a(this.n, false);
        float d = this.w.d(this.s);
        ty0Var.w = 0.0f;
        boolean z = d > 0.5f;
        ty0Var.m = a;
        ty0Var.o = z;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        super.verifyDrawable(drawable);
        return true;
    }
}
