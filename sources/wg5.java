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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class wg5 extends e implements hq7 {
    public boolean E;
    public float F;
    public ValueAnimator G;
    public final String a;
    public final String b;
    public final String c;
    public final n9b d;
    public b6 e;
    public lr1 f;
    public FrameLayout h;
    public tg5 n;
    public hf7 r;
    public FrameLayout s;
    public TextView w;
    public float x;
    public ValueAnimator y;

    public wg5(String str, trb trbVar) {
        super(null);
        setResourceProvider(trbVar);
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
        this.d = new n9b(this.currentAccount, this.c, trim);
    }

    public final int Y() {
        return a.getCurrentActionBarHeight() + (this.simpleActionBar.getOccupyStatusBar() ? hl.m : 0);
    }

    public final void Z(boolean z, boolean z2) {
        jv1 jv1Var;
        fu fuVar;
        ValueAnimator valueAnimator = this.G;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (z2) {
            if (this.E == z) {
                return;
            }
            this.E = z;
            this.h.setVisibility(0);
            byte b = 1;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.F, z ? 1.0f : 0.0f);
            this.G = ofFloat;
            ofFloat.addUpdateListener(new ug5(this, b));
            this.G.addListener(new vg5(this, z, b));
            this.G.setDuration(320L);
            this.G.setInterpolator(v43.h);
            this.G.start();
            return;
        }
        this.E = z;
        this.F = z ? 1.0f : 0.0f;
        this.n.setScaleX(z ? 1.0f : 0.95f);
        this.n.setScaleY(z ? 1.0f : 0.95f);
        this.h.setAlpha(z ? 1.0f : 0.0f);
        this.h.setVisibility(z ? 0 : 8);
        lr1 lr1Var = this.f;
        if (lr1Var == null || (jv1Var = lr1Var.a) == null || (fuVar = jv1Var.a4) == null) {
            return;
        }
        fuVar.setScaleX(hl.S1(1.0f, 0.95f, this.F));
        this.f.a.a4.setScaleY(hl.S1(1.0f, 0.95f, this.F));
    }

    public final void a0(boolean z, boolean z2) {
        this.r.animate().cancel();
        ValueAnimator valueAnimator = this.y;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        hf7 hf7Var = this.r;
        byte b = 0;
        if (!z2) {
            hf7Var.setVisibility(z ? 0 : 8);
            this.r.setTranslationY(z ? 0.0f : -hl.M(48.0f));
            this.e.setTranslationY(z ? hl.M(48.0f) : 0.0f);
            this.e.setPadding(0, 0, 0, z ? hl.M(48.0f) : 0);
            return;
        }
        hf7Var.setVisibility(0);
        ViewPropertyAnimator duration = this.r.animate().translationY(z ? 0.0f : -hl.M(48.0f)).withEndAction(new vec((byte) 22, this, z)).setDuration(320L);
        v43 v43Var = v43.h;
        duration.setInterpolator(v43Var).start();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.x, z ? 1.0f : 0.0f);
        this.y = ofFloat;
        ofFloat.addUpdateListener(new ug5(this, b));
        this.y.addListener(new vg5(this, z, b));
        this.y.setDuration(320L);
        this.y.setInterpolator(v43Var);
        this.y.start();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        cpa cpaVar = this.simpleActionBar;
        String str = this.a;
        cpaVar.setTitle(str);
        this.simpleActionBar.setActionBarMenuOnItemClick(new ug2(this, (byte) 28));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        int i = xrb.d6;
        vsb.h(i, getResourceProvider(), frameLayout);
        frameLayout.setClipChildren(false);
        b6 b6Var = new b6(context, (byte) 17);
        this.e = b6Var;
        b6Var.setClipChildren(false);
        frameLayout.addView(this.e, rwe.e(-1, -1, lq7.D1));
        hl.w3(this.e, 0, Y(), 0, 0);
        fh5.a(this.currentAccount).b(3).a();
        Bundle bundle = new Bundle();
        bundle.putInt("chatMode", 7);
        bundle.putInt("searchType", 3);
        bundle.putString("searchHashtag", str);
        lr1 lr1Var = new lr1(context, getParentLayout(), bundle, (byte) 1);
        lr1Var.h = false;
        this.f = lr1Var;
        this.e.addView(lr1Var, rwe.e(-1, -1, lq7.D1));
        tg5 tg5Var = new tg5(this, context, new qma(null), this, new sg5(), this.resourceProvider);
        this.n = tg5Var;
        if (tg5Var.getSearchOptionsItem() != null) {
            vsb.s(this.n.getSearchOptionsItem(), xrb.G6, this.resourceProvider, PorterDuff.Mode.SRC_IN);
        }
        this.n.setPinnedToTop(true);
        this.n.u0.setTranslationY(0.0f);
        if (this.n.getSearchOptionsItem() != null) {
            this.n.getSearchOptionsItem().setTranslationY(0.0f);
        }
        tg5 tg5Var2 = this.n;
        n9b n9bVar = this.d;
        tg5Var2.X1 = n9bVar;
        ila ilaVar = tg5Var2.f0;
        ilaVar.s = n9bVar;
        ilaVar.f();
        vma vmaVar = tg5Var2.g0;
        vmaVar.s = n9bVar;
        vmaVar.f();
        this.n.i1(0, eg0.e(hl.m) + hl.M(48.0f) + Y(), hl.M(8.0f), 0);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.h = frameLayout2;
        frameLayout2.setClipChildren(false);
        this.h.addView(this.n, rwe.d(-1, -1.0f, lq7.D1, 0.0f, 0.0f, 0.0f, 49.0f));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.s = frameLayout3;
        vsb.h(i, getResourceProvider(), frameLayout3);
        TextView textView = new TextView(context);
        this.w = textView;
        textView.setTypeface(hl.o());
        this.w.setTextSize(1, 15.0f);
        vsb.X(this.w, xrb.qf, getResourceProvider());
        this.w.setText(xd6.G(n9bVar.J, "FoundStories", new Object[0]));
        this.s.addView(this.w, rwe.d(-1, -2.0f, 19, 18.0f, 0.0f, 18.0f, 0.0f));
        View view = new View(context);
        vsb.h(xrb.d7, this.resourceProvider, view);
        this.s.addView(view, rwe.a(-1.0f, 1.0f / hl.p, 55));
        this.h.addView(this.s, rwe.e(-1, 49, 87));
        this.e.addView(this.h, rwe.e(-1, -1, lq7.D1));
        hf7 hf7Var = new hf7(context, this.resourceProvider);
        this.r = hf7Var;
        int themedColor = getThemedColor(i);
        int i2 = xrb.i6;
        hf0 g0 = xrb.g0(themedColor, getThemedColor(i2));
        rsb M = vsb.M(i);
        rsb M2 = vsb.M(i2);
        trb resourceProvider = getResourceProvider();
        hf7Var.setBackground(g0);
        vsb.j(hf7Var, g0, M, M2, resourceProvider);
        this.r.setOnClickListener(new uc5(this, (byte) 8));
        a0(this.r.a(n9bVar), false);
        this.r.b(fh5.a(this.currentAccount).d.m, this.b, this.c);
        frameLayout.addView(this.r, rwe.e(-1, 48, 55));
        hl.w3(this.r, 0, Y(), 0, 0);
        eg0 baseSimpleGlass = getBaseSimpleGlass();
        baseSimpleGlass.i(frameLayout, this.simpleActionBar, getResourceProvider());
        baseSimpleGlass.o = new dg0(this, frameLayout, (byte) 5);
        this.n.setPagesGlassEngine(this.glassEngine);
        cpa cpaVar2 = this.simpleActionBar;
        cpaVar2.setBackground(baseSimpleGlass.a(cpaVar2));
        Z(false, false);
        return this.fragmentView;
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        lr1 lr1Var;
        if (i != lq7.A5) {
            if (i != lq7.I0 || (lr1Var = this.f) == null || lr1Var.a == null || ((Integer) objArr[0]).intValue() != this.f.a.getClassGuid()) {
                return;
            }
            int intValue = ((Integer) objArr[1]).intValue();
            hf7 hf7Var = this.r;
            if (hf7Var != null) {
                hf7Var.b(intValue, this.b, this.c);
                return;
            }
            return;
        }
        Object obj = objArr[0];
        n9b n9bVar = this.d;
        if (obj == n9bVar) {
            hf7 hf7Var2 = this.r;
            if (hf7Var2 != null) {
                a0(hf7Var2.a(n9bVar), true);
            }
            TextView textView = this.w;
            if (textView != null) {
                textView.setText(xd6.G(n9bVar.J, "FoundStories", new Object[0]));
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return fn2.h(xrb.w0(null, xrb.d6, true)) > 0.699999988079071d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        ArrayList arrayList = getMessagesController().O1().I;
        n9b n9bVar = this.d;
        arrayList.add(n9bVar);
        lq7.f(this.currentAccount).b(this, lq7.A5);
        lq7.f(this.currentAccount).b(this, lq7.I0);
        n9bVar.p(18, true);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getMessagesController().O1().I.remove(this.d);
        lq7.f(this.currentAccount).n(this, lq7.A5);
        lq7.f(this.currentAccount).n(this, lq7.I0);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
