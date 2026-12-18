// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class yp5 extends e implements r18 {
    public boolean H;
    public float I;
    public ValueAnimator J;
    public final String a;
    public final String b;
    public final String c;
    public final jnb d;
    public b6 e;
    public kt1 f;
    public FrameLayout h;
    public vp5 n;
    public hp7 r;
    public FrameLayout s;
    public TextView w;
    public float x;
    public ValueAnimator y;

    public yp5(String str, f6c f6cVar) {
        super(null);
        setResourceProvider(f6cVar);
        String str2 = "";
        String trim = (str == null ? "" : str).trim();
        if (!trim.startsWith("#") && !trim.startsWith("$")) {
            trim = "#".concat(trim);
        }
        int indexOf = trim.indexOf("@");
        if (indexOf > 0) {
            String substring = trim.substring(0, indexOf);
            this.b = substring;
            this.c = trim.substring(indexOf + 1);
            trim = substring;
        } else {
            this.b = trim;
            this.c = null;
        }
        if (!TextUtils.isEmpty(this.c)) {
            str2 = "@" + this.c;
        }
        this.a = trim.concat(str2);
        this.d = new jnb(this.currentAccount, this.c, trim);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        z2b z2bVar = this.simpleActionBar;
        String str = this.a;
        z2bVar.setTitle(str);
        this.simpleActionBar.setActionBarMenuOnItemClick(new xj2(this, (byte) 28));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        int i = j6c.X5;
        m7c.h(i, getResourceProvider(), frameLayout);
        frameLayout.setClipChildren(false);
        b6 b6Var = new b6(context, (byte) 17);
        this.e = b6Var;
        b6Var.setClipChildren(false);
        frameLayout.addView(this.e, zdf.e(-1, -1, v18.D1));
        cm.y3(this.e, 0, g0(), 0, 0);
        hq5.a(this.currentAccount).b(3).a();
        Bundle bundle = new Bundle();
        bundle.putInt("chatMode", 7);
        bundle.putInt("searchType", 3);
        bundle.putString("searchHashtag", str);
        kt1 kt1Var = new kt1(context, getParentLayout(), bundle, (byte) 1);
        kt1Var.h = false;
        this.f = kt1Var;
        this.e.addView(kt1Var, zdf.e(-1, -1, v18.D1));
        vp5 vp5Var = new vp5(this, context, new e0b(null), this, new up5(), this.resourceProvider);
        this.n = vp5Var;
        if (vp5Var.getSearchOptionsItem() != null) {
            m7c.s(this.n.getSearchOptionsItem(), j6c.A6, this.resourceProvider, PorterDuff.Mode.SRC_IN);
        }
        this.n.setPinnedToTop(true);
        this.n.i0.setTranslationY(0.0f);
        if (this.n.getSearchOptionsItem() != null) {
            this.n.getSearchOptionsItem().setTranslationY(0.0f);
        }
        vp5 vp5Var2 = this.n;
        jnb jnbVar = this.d;
        vp5Var2.I1 = jnbVar;
        tya tyaVar = vp5Var2.S;
        tyaVar.s = jnbVar;
        tyaVar.f();
        this.n.n1(0, zh0.g(cm.m) + cm.M(48.0f) + g0(), cm.M(8.0f), 0);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.h = frameLayout2;
        frameLayout2.setClipChildren(false);
        this.h.addView(this.n, zdf.d(-1, -1.0f, v18.D1, 0.0f, 0.0f, 0.0f, 49.0f));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.s = frameLayout3;
        m7c.h(i, getResourceProvider(), frameLayout3);
        TextView textView = new TextView(context);
        this.w = textView;
        textView.setTypeface(cm.o());
        this.w.setTextSize(1, 15.0f);
        m7c.X(this.w, j6c.kf, getResourceProvider());
        this.w.setText(on6.G(jnbVar.J, "FoundStories", new Object[0]));
        this.s.addView(this.w, zdf.d(-1, -2.0f, 19, 18.0f, 0.0f, 18.0f, 0.0f));
        View view = new View(context);
        m7c.h(j6c.X6, this.resourceProvider, view);
        this.s.addView(view, zdf.a(-1.0f, 1.0f / cm.p, 55));
        this.h.addView(this.s, zdf.e(-1, 49, 87));
        this.e.addView(this.h, zdf.e(-1, -1, v18.D1));
        hp7 hp7Var = new hp7(context, this.resourceProvider);
        this.r = hp7Var;
        int themedColor = getThemedColor(i);
        int i2 = j6c.c6;
        w2a d0 = j6c.d0(themedColor, getThemedColor(i2));
        i7c M = m7c.M(i);
        i7c M2 = m7c.M(i2);
        f6c resourceProvider = getResourceProvider();
        hp7Var.setBackground(d0);
        m7c.j(hp7Var, d0, M, M2, resourceProvider);
        this.r.setOnClickListener(new ck5(this, (byte) 12));
        i0(this.r.a(jnbVar), false);
        this.r.b(hq5.a(this.currentAccount).d.m, this.b, this.c);
        frameLayout.addView(this.r, zdf.e(-1, 48, 55));
        cm.y3(this.r, 0, g0(), 0, 0);
        zh0 baseSimpleGlass = getBaseSimpleGlass();
        baseSimpleGlass.k(frameLayout, this.simpleActionBar, getResourceProvider());
        baseSimpleGlass.p = new yh0(this, frameLayout, (byte) 5);
        this.n.setPagesGlassEngine(this.glassEngine);
        z2b z2bVar2 = this.simpleActionBar;
        z2bVar2.setBackground(baseSimpleGlass.b(z2bVar2));
        h0(false, false);
        return this.fragmentView;
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        kt1 kt1Var;
        if (i != v18.C5) {
            if (i != v18.K0 || (kt1Var = this.f) == null || kt1Var.a == null || ((Integer) objArr[0]).intValue() != this.f.a.getClassGuid()) {
                return;
            }
            int intValue = ((Integer) objArr[1]).intValue();
            hp7 hp7Var = this.r;
            if (hp7Var != null) {
                hp7Var.b(intValue, this.b, this.c);
                return;
            }
            return;
        }
        Object obj = objArr[0];
        jnb jnbVar = this.d;
        if (obj == jnbVar) {
            hp7 hp7Var2 = this.r;
            if (hp7Var2 != null) {
                i0(hp7Var2.a(jnbVar), true);
            }
            TextView textView = this.w;
            if (textView != null) {
                textView.setText(on6.G(jnbVar.J, "FoundStories", new Object[0]));
            }
        }
    }

    public final int g0() {
        return a.getCurrentActionBarHeight() + (this.simpleActionBar.getOccupyStatusBar() ? cm.m : 0);
    }

    public final void h0(boolean z, boolean z2) {
        hx1 hx1Var;
        ev evVar;
        ValueAnimator valueAnimator = this.J;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (z2) {
            if (this.H == z) {
                return;
            }
            this.H = z;
            this.h.setVisibility(0);
            byte b = 1;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.I, z ? 1.0f : 0.0f);
            this.J = ofFloat;
            ofFloat.addUpdateListener(new wp5(this, b));
            this.J.addListener(new xp5(this, z, b));
            this.J.setDuration(320L);
            this.J.setInterpolator(i83.h);
            this.J.start();
            return;
        }
        this.H = z;
        this.I = z ? 1.0f : 0.0f;
        this.n.setScaleX(z ? 1.0f : 0.95f);
        this.n.setScaleY(z ? 1.0f : 0.95f);
        this.h.setAlpha(z ? 1.0f : 0.0f);
        this.h.setVisibility(z ? 0 : 8);
        kt1 kt1Var = this.f;
        if (kt1Var == null || (hx1Var = kt1Var.a) == null || (evVar = hx1Var.d4) == null) {
            return;
        }
        evVar.setScaleX(cm.U1(1.0f, 0.95f, this.I));
        this.f.a.d4.setScaleY(cm.U1(1.0f, 0.95f, this.I));
    }

    public final void i0(boolean z, boolean z2) {
        this.r.animate().cancel();
        ValueAnimator valueAnimator = this.y;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        hp7 hp7Var = this.r;
        byte b = 0;
        if (!z2) {
            hp7Var.setVisibility(z ? 0 : 8);
            this.r.setTranslationY(z ? 0.0f : -cm.M(48.0f));
            this.e.setTranslationY(z ? cm.M(48.0f) : 0.0f);
            this.e.setPadding(0, 0, 0, z ? cm.M(48.0f) : 0);
            return;
        }
        hp7Var.setVisibility(0);
        ViewPropertyAnimator duration = this.r.animate().translationY(z ? 0.0f : -cm.M(48.0f)).withEndAction(new ytc((byte) 22, this, z)).setDuration(320L);
        i83 i83Var = i83.h;
        duration.setInterpolator(i83Var).start();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.x, z ? 1.0f : 0.0f);
        this.y = ofFloat;
        ofFloat.addUpdateListener(new wp5(this, b));
        this.y.addListener(new xp5(this, z, b));
        this.y.setDuration(320L);
        this.y.setInterpolator(i83Var);
        this.y.start();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return lq2.h(j6c.v0(null, j6c.X5, true)) > 0.699999988079071d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        ArrayList arrayList = getMessagesController().O1().I;
        jnb jnbVar = this.d;
        arrayList.add(jnbVar);
        v18.f(this.currentAccount).b(this, v18.C5);
        v18.f(this.currentAccount).b(this, v18.K0);
        jnbVar.p(18, true);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getMessagesController().O1().I.remove(this.d);
        v18.f(this.currentAccount).n(this, v18.C5);
        v18.f(this.currentAccount).n(this, v18.K0);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
