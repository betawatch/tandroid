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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class wq5 extends e implements a38 {
    public boolean H;
    public float I;
    public ValueAnimator J;
    public final String a;
    public final String b;
    public final String c;
    public final apb d;
    public b6 e;
    public au1 f;
    public FrameLayout h;
    public tq5 n;
    public nq7 r;
    public FrameLayout s;
    public TextView w;
    public float x;
    public ValueAnimator y;

    public wq5(String str, krd krdVar) {
        super(null);
        setResourceProvider(krdVar);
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
        this.d = new apb(this.currentAccount, this.c, trim);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        n4b n4bVar = this.simpleActionBar;
        String str = this.a;
        n4bVar.setTitle(str);
        this.simpleActionBar.setActionBarMenuOnItemClick(new sk2(this, (byte) 28));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        int i = ord.X5;
        qsd.h(i, getResourceProvider(), frameLayout);
        frameLayout.setClipChildren(false);
        b6 b6Var = new b6(context, (byte) 18);
        this.e = b6Var;
        b6Var.setClipChildren(false);
        frameLayout.addView(this.e, tzg.e(-1, -1, e38.D1));
        an.A3(this.e, 0, h0(), 0, 0);
        fr5.a(this.currentAccount).b(3).a();
        Bundle bundle = new Bundle();
        bundle.putInt("chatMode", 7);
        bundle.putInt("searchType", 3);
        bundle.putString("searchHashtag", str);
        au1 au1Var = new au1(context, getParentLayout(), bundle, (byte) 1);
        au1Var.h = false;
        this.f = au1Var;
        this.e.addView(au1Var, tzg.e(-1, -1, e38.D1));
        tq5 tq5Var = new tq5(this, context, new k1b(null), this, new sq5(), this.resourceProvider);
        this.n = tq5Var;
        if (tq5Var.getSearchOptionsItem() != null) {
            qsd.s(this.n.getSearchOptionsItem(), ord.A6, this.resourceProvider, PorterDuff.Mode.SRC_IN);
        }
        this.n.setPinnedToTop(true);
        this.n.i0.setTranslationY(0.0f);
        if (this.n.getSearchOptionsItem() != null) {
            this.n.getSearchOptionsItem().setTranslationY(0.0f);
        }
        tq5 tq5Var2 = this.n;
        apb apbVar = this.d;
        tq5Var2.K1 = apbVar;
        c0b c0bVar = tq5Var2.S;
        c0bVar.s = apbVar;
        c0bVar.f();
        this.n.o1(0, wi0.g(an.m) + an.M(48.0f) + h0(), an.M(8.0f), 0);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.h = frameLayout2;
        frameLayout2.setClipChildren(false);
        this.h.addView(this.n, tzg.d(-1, -1.0f, e38.D1, 0.0f, 0.0f, 0.0f, 49.0f));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.s = frameLayout3;
        qsd.h(i, getResourceProvider(), frameLayout3);
        TextView textView = new TextView(context);
        this.w = textView;
        textView.setTypeface(an.o());
        this.w.setTextSize(1, 15.0f);
        qsd.X(this.w, ord.kf, getResourceProvider());
        this.w.setText(qo6.G(apbVar.J, "FoundStories", new Object[0]));
        this.s.addView(this.w, tzg.d(-1, -2.0f, 19, 18.0f, 0.0f, 18.0f, 0.0f));
        View view = new View(context);
        qsd.h(ord.X6, this.resourceProvider, view);
        this.s.addView(view, tzg.a(-1.0f, 1.0f / an.p, 55));
        this.h.addView(this.s, tzg.e(-1, 49, 87));
        this.e.addView(this.h, tzg.e(-1, -1, e38.D1));
        nq7 nq7Var = new nq7(context, this.resourceProvider);
        this.r = nq7Var;
        int themedColor = getThemedColor(i);
        int i2 = ord.c6;
        e4a e0 = ord.e0(themedColor, getThemedColor(i2));
        msd M = qsd.M(i);
        msd M2 = qsd.M(i2);
        krd resourceProvider = getResourceProvider();
        nq7Var.setBackground(e0);
        qsd.j(nq7Var, e0, M, M2, resourceProvider);
        this.r.setOnClickListener(new t75(this, (byte) 14));
        j0(this.r.a(apbVar), false);
        this.r.b(fr5.a(this.currentAccount).d.m, this.b, this.c);
        frameLayout.addView(this.r, tzg.e(-1, 48, 55));
        an.A3(this.r, 0, h0(), 0, 0);
        wi0 baseSimpleGlass = getBaseSimpleGlass();
        baseSimpleGlass.k(frameLayout, this.simpleActionBar, getResourceProvider());
        baseSimpleGlass.p = new vi0(this, frameLayout, (byte) 5);
        this.n.setPagesGlassEngine(this.glassEngine);
        n4b n4bVar2 = this.simpleActionBar;
        n4bVar2.setBackground(baseSimpleGlass.b(n4bVar2));
        i0(false, false);
        return this.fragmentView;
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        au1 au1Var;
        if (i != e38.G5) {
            if (i != e38.K0 || (au1Var = this.f) == null || au1Var.a == null || ((Integer) objArr[0]).intValue() != this.f.a.getClassGuid()) {
                return;
            }
            int intValue = ((Integer) objArr[1]).intValue();
            nq7 nq7Var = this.r;
            if (nq7Var != null) {
                nq7Var.b(intValue, this.b, this.c);
                return;
            }
            return;
        }
        Object obj = objArr[0];
        apb apbVar = this.d;
        if (obj == apbVar) {
            nq7 nq7Var2 = this.r;
            if (nq7Var2 != null) {
                j0(nq7Var2.a(apbVar), true);
            }
            TextView textView = this.w;
            if (textView != null) {
                textView.setText(qo6.G(apbVar.J, "FoundStories", new Object[0]));
            }
        }
    }

    public final int h0() {
        return a.getCurrentActionBarHeight() + (this.simpleActionBar.getOccupyStatusBar() ? an.m : 0);
    }

    public final void i0(boolean z, boolean z2) {
        zx1 zx1Var;
        cw cwVar;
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
            ofFloat.addUpdateListener(new uq5(this, b));
            this.J.addListener(new vq5(this, z, b));
            this.J.setDuration(320L);
            this.J.setInterpolator(d93.h);
            this.J.start();
            return;
        }
        this.H = z;
        this.I = z ? 1.0f : 0.0f;
        this.n.setScaleX(z ? 1.0f : 0.95f);
        this.n.setScaleY(z ? 1.0f : 0.95f);
        this.h.setAlpha(z ? 1.0f : 0.0f);
        this.h.setVisibility(z ? 0 : 8);
        au1 au1Var = this.f;
        if (au1Var == null || (zx1Var = au1Var.a) == null || (cwVar = zx1Var.e4) == null) {
            return;
        }
        cwVar.setScaleX(an.V1(1.0f, 0.95f, this.I));
        this.f.a.e4.setScaleY(an.V1(1.0f, 0.95f, this.I));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return gr2.h(ord.v0(null, ord.X5, true)) > 0.699999988079071d;
    }

    public final void j0(boolean z, boolean z2) {
        this.r.animate().cancel();
        ValueAnimator valueAnimator = this.y;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        nq7 nq7Var = this.r;
        byte b = 0;
        if (!z2) {
            nq7Var.setVisibility(z ? 0 : 8);
            this.r.setTranslationY(z ? 0.0f : -an.M(48.0f));
            this.e.setTranslationY(z ? an.M(48.0f) : 0.0f);
            this.e.setPadding(0, 0, 0, z ? an.M(48.0f) : 0);
            return;
        }
        nq7Var.setVisibility(0);
        ViewPropertyAnimator duration = this.r.animate().translationY(z ? 0.0f : -an.M(48.0f)).withEndAction(new lfe((byte) 22, this, z)).setDuration(320L);
        d93 d93Var = d93.h;
        duration.setInterpolator(d93Var).start();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.x, z ? 1.0f : 0.0f);
        this.y = ofFloat;
        ofFloat.addUpdateListener(new uq5(this, b));
        this.y.addListener(new vq5(this, z, b));
        this.y.setDuration(320L);
        this.y.setInterpolator(d93Var);
        this.y.start();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        ArrayList arrayList = getMessagesController().S1().I;
        apb apbVar = this.d;
        arrayList.add(apbVar);
        e38.f(this.currentAccount).b(this, e38.G5);
        e38.f(this.currentAccount).b(this, e38.K0);
        apbVar.p(18, true);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getMessagesController().S1().I.remove(this.d);
        e38.f(this.currentAccount).n(this, e38.G5);
        e38.f(this.currentAccount).n(this, e38.K0);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
