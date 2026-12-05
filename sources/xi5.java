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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class xi5 extends e implements nt7 {
    public boolean E;
    public float F;
    public ValueAnimator G;
    public final String a;
    public final String b;
    public final String c;
    public final adb d;
    public b6 e;
    public js1 f;
    public FrameLayout h;
    public ui5 n;
    public nh7 r;
    public FrameLayout s;
    public TextView w;
    public float x;
    public ValueAnimator y;

    public xi5(String str, hvb hvbVar) {
        super(null);
        setResourceProvider(hvbVar);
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
        this.d = new adb(this.currentAccount, this.c, trim);
    }

    public final int Z() {
        return a.getCurrentActionBarHeight() + (this.simpleActionBar.getOccupyStatusBar() ? pl.m : 0);
    }

    public final void a0(boolean z, boolean z2) {
        iw1 iw1Var;
        su suVar;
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
            ofFloat.addUpdateListener(new vi5(this, b));
            this.G.addListener(new wi5(this, z, b));
            this.G.setDuration(320L);
            this.G.setInterpolator(j63.h);
            this.G.start();
            return;
        }
        this.E = z;
        this.F = z ? 1.0f : 0.0f;
        this.n.setScaleX(z ? 1.0f : 0.95f);
        this.n.setScaleY(z ? 1.0f : 0.95f);
        this.h.setAlpha(z ? 1.0f : 0.0f);
        this.h.setVisibility(z ? 0 : 8);
        js1 js1Var = this.f;
        if (js1Var == null || (iw1Var = js1Var.a) == null || (suVar = iw1Var.a4) == null) {
            return;
        }
        suVar.setScaleX(pl.T1(1.0f, 0.95f, this.F));
        this.f.a.a4.setScaleY(pl.T1(1.0f, 0.95f, this.F));
    }

    public final void b0(boolean z, boolean z2) {
        this.r.animate().cancel();
        ValueAnimator valueAnimator = this.y;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        nh7 nh7Var = this.r;
        byte b = 0;
        if (!z2) {
            nh7Var.setVisibility(z ? 0 : 8);
            this.r.setTranslationY(z ? 0.0f : -pl.M(48.0f));
            this.e.setTranslationY(z ? pl.M(48.0f) : 0.0f);
            this.e.setPadding(0, 0, 0, z ? pl.M(48.0f) : 0);
            return;
        }
        nh7Var.setVisibility(0);
        ViewPropertyAnimator duration = this.r.animate().translationY(z ? 0.0f : -pl.M(48.0f)).withEndAction(new mic((byte) 22, this, z)).setDuration(320L);
        j63 j63Var = j63.h;
        duration.setInterpolator(j63Var).start();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.x, z ? 1.0f : 0.0f);
        this.y = ofFloat;
        ofFloat.addUpdateListener(new vi5(this, b));
        this.y.addListener(new wi5(this, z, b));
        this.y.setDuration(320L);
        this.y.setInterpolator(j63Var);
        this.y.start();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        nsa nsaVar = this.simpleActionBar;
        String str = this.a;
        nsaVar.setTitle(str);
        this.simpleActionBar.setActionBarMenuOnItemClick(new fp2(this, (byte) 27));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        int i = lvb.d6;
        jwb.h(i, getResourceProvider(), frameLayout);
        frameLayout.setClipChildren(false);
        b6 b6Var = new b6(context, (byte) 17);
        this.e = b6Var;
        b6Var.setClipChildren(false);
        frameLayout.addView(this.e, j0f.e(-1, -1, rt7.D1));
        pl.x3(this.e, 0, Z(), 0, 0);
        gj5.a(this.currentAccount).b(3).a();
        Bundle bundle = new Bundle();
        bundle.putInt("chatMode", 7);
        bundle.putInt("searchType", 3);
        bundle.putString("searchHashtag", str);
        js1 js1Var = new js1(context, getParentLayout(), bundle, (byte) 1);
        js1Var.h = false;
        this.f = js1Var;
        this.e.addView(js1Var, j0f.e(-1, -1, rt7.D1));
        ui5 ui5Var = new ui5(this, context, new tpa(null), this, new ti5(), this.resourceProvider);
        this.n = ui5Var;
        if (ui5Var.getSearchOptionsItem() != null) {
            jwb.s(this.n.getSearchOptionsItem(), lvb.G6, this.resourceProvider, PorterDuff.Mode.SRC_IN);
        }
        this.n.setPinnedToTop(true);
        this.n.u0.setTranslationY(0.0f);
        if (this.n.getSearchOptionsItem() != null) {
            this.n.getSearchOptionsItem().setTranslationY(0.0f);
        }
        ui5 ui5Var2 = this.n;
        adb adbVar = this.d;
        ui5Var2.Z1 = adbVar;
        moa moaVar = ui5Var2.f0;
        moaVar.s = adbVar;
        moaVar.f();
        ypa ypaVar = ui5Var2.g0;
        ypaVar.s = adbVar;
        ypaVar.f();
        this.n.m1(0, dh0.g(pl.m) + pl.M(48.0f) + Z(), pl.M(8.0f), 0);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.h = frameLayout2;
        frameLayout2.setClipChildren(false);
        this.h.addView(this.n, j0f.d(-1, -1.0f, rt7.D1, 0.0f, 0.0f, 0.0f, 49.0f));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.s = frameLayout3;
        jwb.h(i, getResourceProvider(), frameLayout3);
        TextView textView = new TextView(context);
        this.w = textView;
        textView.setTypeface(pl.o());
        this.w.setTextSize(1, 15.0f);
        jwb.X(this.w, lvb.qf, getResourceProvider());
        this.w.setText(ag6.G(adbVar.J, "FoundStories", new Object[0]));
        this.s.addView(this.w, j0f.d(-1, -2.0f, 19, 18.0f, 0.0f, 18.0f, 0.0f));
        View view = new View(context);
        jwb.h(lvb.d7, this.resourceProvider, view);
        this.s.addView(view, j0f.a(-1.0f, 1.0f / pl.p, 55));
        this.h.addView(this.s, j0f.e(-1, 49, 87));
        this.e.addView(this.h, j0f.e(-1, -1, rt7.D1));
        nh7 nh7Var = new nh7(context, this.resourceProvider);
        this.r = nh7Var;
        int themedColor = getThemedColor(i);
        int i2 = lvb.i6;
        fg0 g0 = lvb.g0(themedColor, getThemedColor(i2));
        fwb M = jwb.M(i);
        fwb M2 = jwb.M(i2);
        hvb resourceProvider = getResourceProvider();
        nh7Var.setBackground(g0);
        jwb.j(nh7Var, g0, M, M2, resourceProvider);
        this.r.setOnClickListener(new ve5(this, (byte) 8));
        b0(this.r.a(adbVar), false);
        this.r.b(gj5.a(this.currentAccount).d.m, this.b, this.c);
        frameLayout.addView(this.r, j0f.e(-1, 48, 55));
        pl.x3(this.r, 0, Z(), 0, 0);
        dh0 baseSimpleGlass = getBaseSimpleGlass();
        baseSimpleGlass.k(frameLayout, this.simpleActionBar, getResourceProvider());
        baseSimpleGlass.o = new ch0(this, frameLayout, (byte) 5);
        this.n.setPagesGlassEngine(this.glassEngine);
        nsa nsaVar2 = this.simpleActionBar;
        nsaVar2.setBackground(baseSimpleGlass.b(nsaVar2));
        a0(false, false);
        return this.fragmentView;
    }

    @Override // nt7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        js1 js1Var;
        if (i != rt7.C5) {
            if (i != rt7.K0 || (js1Var = this.f) == null || js1Var.a == null || ((Integer) objArr[0]).intValue() != this.f.a.getClassGuid()) {
                return;
            }
            int intValue = ((Integer) objArr[1]).intValue();
            nh7 nh7Var = this.r;
            if (nh7Var != null) {
                nh7Var.b(intValue, this.b, this.c);
                return;
            }
            return;
        }
        Object obj = objArr[0];
        adb adbVar = this.d;
        if (obj == adbVar) {
            nh7 nh7Var2 = this.r;
            if (nh7Var2 != null) {
                b0(nh7Var2.a(adbVar), true);
            }
            TextView textView = this.w;
            if (textView != null) {
                textView.setText(ag6.G(adbVar.J, "FoundStories", new Object[0]));
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return mo2.h(lvb.w0(null, lvb.d6, true)) > 0.699999988079071d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        ArrayList arrayList = getMessagesController().O1().I;
        adb adbVar = this.d;
        arrayList.add(adbVar);
        rt7.f(this.currentAccount).b(this, rt7.C5);
        rt7.f(this.currentAccount).b(this, rt7.K0);
        adbVar.p(18, true);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getMessagesController().O1().I.remove(this.d);
        rt7.f(this.currentAccount).n(this, rt7.C5);
        rt7.f(this.currentAccount).n(this, rt7.K0);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
