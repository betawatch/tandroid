// default package

import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class zd9 extends e implements fq7 {
    public static final ArrayList T = new ArrayList();
    public float H;
    public gk4 I;
    public int J;
    public int K;
    public final i88 L;
    public u09 M;
    public int N;
    public lu6 O;
    public Uri P;
    public boolean Q;
    public boolean R;
    public x76 S;
    public final long a;
    public final long b;
    public final String c;
    public final pd9 d;
    public boolean e;
    public xjf f;
    public za h;
    public View n;
    public FrameLayout r;
    public cg2 s;
    public id9 w;
    public boolean x;
    public cy4 y;

    public zd9(int i, long j) {
        super(null);
        this.L = new i88(this, (byte) 14);
        setCurrentAccount(i);
        this.a = j;
        this.c = null;
        this.b = 0L;
        this.resourceProvider = null;
        pd9 pd9Var = new pd9(this.currentAccount, 0L, new wc9(this, (byte) 0));
        this.d = pd9Var;
        pd9Var.b.clear();
        pd9Var.q();
        pd9Var.r(false);
    }

    public static String r0(String str) {
        return str.replace('_', ' ').trim().toLowerCase(Locale.ROOT);
    }

    public static HashSet s0(String str) {
        HashSet hashSet = new HashSet();
        if (!TextUtils.isEmpty(str)) {
            for (String str2 : str.split(",")) {
                String r0 = r0(str2);
                if (!r0.isEmpty()) {
                    hashSet.add(r0);
                }
            }
        }
        return hashSet;
    }

    public static void u0(int i, kxc kxcVar) {
        if (TextUtils.isEmpty(kxcVar.slug)) {
            return;
        }
        boolean p = ww7.p(kxcVar);
        ArrayList arrayList = T;
        ArrayList arrayList2 = new ArrayList(arrayList);
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            WeakReference weakReference = (WeakReference) obj;
            pd9 pd9Var = (pd9) weakReference.get();
            if (pd9Var == null) {
                arrayList.remove(weakReference);
            } else {
                ArrayList arrayList3 = pd9Var.b;
                ArrayList arrayList4 = pd9Var.e;
                if (pd9Var.a == i && (arrayList3.isEmpty() || arrayList3.contains(Long.valueOf(kxcVar.gift_id)))) {
                    int i3 = 0;
                    while (true) {
                        if (i3 < arrayList4.size()) {
                            kxc kxcVar2 = (kxc) arrayList4.get(i3);
                            if (!kxcVar.slug.equals(kxcVar2.slug)) {
                                i3++;
                            } else if (ww7.p(kxcVar2)) {
                                if (p) {
                                    arrayList4.set(i3, kxcVar);
                                    xjf xjfVar = pd9Var.d;
                                    if (xjfVar != null) {
                                        xjfVar.a(Boolean.FALSE);
                                    }
                                } else {
                                    pd9Var.t(kxcVar2);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public final void A0(sx4 sx4Var, Runnable runnable) {
        zx4 zx4Var;
        this.N = j0();
        u09 u09Var = new u09(sx4Var, runnable, (byte) 24);
        this.M = u09Var;
        cy4 cy4Var = this.y;
        u09 u09Var2 = new u09(this, u09Var, (byte) 25);
        m7g m7gVar = cy4Var.G;
        cy4Var.G = null;
        final of4 of4Var = new of4(m7gVar, u09Var2, (byte) 21);
        final byte b = 1;
        sx4Var.T0 = true;
        final byte b2 = 0;
        sx4Var.J0 = new DialogInterface.OnDismissListener() { // from class: wx4
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                byte b3 = b2;
                of4 of4Var2 = of4Var;
                switch (b3) {
                    case 0:
                        of4Var2.run();
                        break;
                    default:
                        of4Var2.run();
                        break;
                }
            }
        };
        if (cy4Var.b.showDialog(sx4Var, new DialogInterface.OnDismissListener() { // from class: wx4
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                byte b3 = b;
                of4 of4Var2 = of4Var;
                switch (b3) {
                    case 0:
                        of4Var2.run();
                        break;
                    default:
                        of4Var2.run();
                        break;
                }
            }
        }) == null) {
            if (this.M == u09Var) {
                this.M = null;
            }
        } else {
            if (m7gVar == null || (zx4Var = (zx4) m7gVar.e) == null) {
                return;
            }
            zx4Var.b(true);
        }
    }

    public final CharSequence B0(boolean z) {
        return TextUtils.concat(md6.H(',', z ? "GiftUnlistedOnly" : "GiftUnlistedMore", this.d.g), " ", pm.I2(pm.m2(md6.M0(2131749252, null), new xs8(this, (byte) 24)), true));
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C0() {
        float f;
        my4 my4Var;
        int i;
        ViewGroup.LayoutParams layoutParams;
        if (this.h == null || this.y == null) {
            return;
        }
        int h = (wh0.h(this.J) - this.J) - ((a.getCurrentActionBarHeight() - pm.M(46.0f)) / 2);
        k89 layoutManager = this.h.getLayoutManager();
        int i2 = 0;
        View m = layoutManager == null ? null : layoutManager.m(0);
        if (this.h.j3.H.size() != 0) {
            za zaVar = this.h;
            if (m != null) {
                f = zaVar.getPaddingTop() - m.getTop();
            } else if (zaVar.getChildCount() > 0) {
                f = h;
            }
            float f2 = h;
            float max = Math.max(0.0f, Math.min(f2, f));
            this.H = max;
            this.simpleActionBar.setTranslationY(-max);
            float min = 1.0f - Math.min(1.0f, max / (f2 * 0.7f));
            this.simpleActionBar.setAlpha(min);
            this.simpleActionBar.setVisibility(min > 0.0f ? 4 : 0);
            int i3 = this.y.a;
            int round = Math.round(wh0.h(this.J) - max);
            this.y.h.setTranslationY(round - i3);
            int M = pm.M(83.0f) + round;
            this.y.i.setTranslationY((pm.M(7.0f) + M) - i3);
            cy4 cy4Var = this.y;
            int M2 = pm.M(7.0f);
            my4Var = cy4Var.i;
            if (my4Var.getVisibility() == 0) {
                float alpha = my4Var.getAlpha();
                float f3 = M2;
                float f4 = my4Var.s;
                if (f4 < 0.0f) {
                    f4 = my4Var.getHeight();
                }
                i2 = Math.round(((f3 + f4) - (cy4Var.a << 1)) * alpha);
            }
            i = M + i2;
            layoutParams = this.n.getLayoutParams();
            if (layoutParams.height == i) {
                layoutParams.height = i;
                View view = this.n;
                view.setBottom(view.getTop() + i);
                this.n.requestLayout();
                return;
            }
            return;
        }
        f = 0.0f;
        float f22 = h;
        float max2 = Math.max(0.0f, Math.min(f22, f));
        this.H = max2;
        this.simpleActionBar.setTranslationY(-max2);
        float min2 = 1.0f - Math.min(1.0f, max2 / (f22 * 0.7f));
        this.simpleActionBar.setAlpha(min2);
        this.simpleActionBar.setVisibility(min2 > 0.0f ? 4 : 0);
        int i32 = this.y.a;
        int round2 = Math.round(wh0.h(this.J) - max2);
        this.y.h.setTranslationY(round2 - i32);
        int M3 = pm.M(83.0f) + round2;
        this.y.i.setTranslationY((pm.M(7.0f) + M3) - i32);
        cy4 cy4Var2 = this.y;
        int M22 = pm.M(7.0f);
        my4Var = cy4Var2.i;
        if (my4Var.getVisibility() == 0) {
        }
        i = M3 + i2;
        layoutParams = this.n.getLayoutParams();
        if (layoutParams.height == i) {
        }
    }

    public final void D0(boolean z) {
        id9 id9Var = this.w;
        if (id9Var == null || this.x == z) {
            return;
        }
        this.x = z;
        id9Var.setVisibility(0);
        this.w.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.95f).scaleY(z ? 1.0f : 0.95f).setInterpolator(q33.h).setDuration(320L).setListener(new yp8((Object) this, (byte) 11)).start();
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0240  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void E0() {
        String str;
        HashSet hashSet;
        String str2;
        HashSet z0;
        pd9 pd9Var;
        String str3;
        HashSet hashSet2;
        String str4;
        cy4 cy4Var;
        boolean z;
        sja sjaVar = this.simpleActionBar;
        pd9 pd9Var2 = this.d;
        if (sjaVar != null) {
            int i = pd9Var2.f;
            if (i <= 0) {
                sjaVar.setSubtitle(pd9Var2.A ? null : md6.M0(2131749873, null));
            } else {
                ArrayList arrayList = pd9Var2.b;
                ArrayList arrayList2 = nva.v(this.currentAccount, false).H;
                int size = arrayList2.size();
                long j = 0;
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    cwc cwcVar = (cwc) obj;
                    if (arrayList.isEmpty() || arrayList.contains(Long.valueOf(cwcVar.id))) {
                        j += cwcVar.availability_resale;
                    }
                }
                long j2 = i;
                this.simpleActionBar.setSubtitle(j > j2 ? md6.a0(null, null, 2131749609, md6.E(j2, ','), md6.S(null, (int) Math.min(j, 2147483647L))) : md6.a0(null, null, 2131749610, md6.E(j2, ',')));
            }
        }
        cg2 cg2Var = this.s;
        if (cg2Var != null) {
            cg2Var.a(pd9Var2.p(), true);
        }
        cy4 cy4Var2 = this.y;
        if (cy4Var2 == null) {
            return;
        }
        od9 od9Var = pd9Var2.s;
        int i3 = (od9Var == od9.b || od9Var == od9.c) ? R.drawable.mini_gift_sorting_price : od9Var == od9.e ? R.drawable.mini_gift_sorting_num : R.drawable.mini_gift_sorting_date;
        String M0 = md6.M0(od9Var.a, null);
        ((ImageView) cy4Var2.r.c).setImageResource(i3);
        ((ky4) cy4Var2.r.d).setText(M0);
        ArrayList arrayList3 = pd9Var2.b;
        String M02 = md6.M0(2131749894, null);
        int size2 = arrayList3.size();
        if (arrayList3.size() == 1) {
            long longValue = ((Long) arrayList3.get(0)).longValue();
            ArrayList arrayList4 = nva.v(this.currentAccount, false).H;
            int size3 = arrayList4.size();
            int i4 = 0;
            while (true) {
                if (i4 < size3) {
                    Object obj2 = arrayList4.get(i4);
                    i4++;
                    cwc cwcVar2 = (cwc) obj2;
                    if (cwcVar2.id == longValue && !TextUtils.isEmpty(cwcVar2.title)) {
                        str = cwcVar2.title;
                        break;
                    }
                } else if (longValue == this.b) {
                    str = this.c;
                }
            }
            String d = cy4.d(M02, size2, str, "Gift2ResaleFilterCollections");
            hashSet = new HashSet(pd9Var2.m);
            if (hashSet.size() != 1) {
                long longValue2 = ((Long) hashSet.iterator().next()).longValue();
                ArrayList arrayList5 = pd9Var2.h;
                int size4 = arrayList5.size();
                int i5 = 0;
                str2 = null;
                while (i5 < size4) {
                    Object obj3 = arrayList5.get(i5);
                    i5++;
                    swc swcVar = (swc) obj3;
                    dsb dsbVar = swcVar.document;
                    pd9 pd9Var3 = pd9Var2;
                    if (dsbVar != null && dsbVar.id == longValue2) {
                        str2 = swcVar.name;
                    }
                    pd9Var2 = pd9Var3;
                }
            } else {
                str2 = null;
            }
            pd9 pd9Var4 = pd9Var2;
            String d2 = cy4.d(md6.M0(2131749890, null), hashSet.size(), str2, "Gift2ResaleFilterModels");
            z0 = z0();
            if (z0.size() != 1) {
                long longValue3 = ((Long) z0.iterator().next()).longValue();
                pd9Var = pd9Var4;
                ArrayList arrayList6 = pd9Var.i;
                int size5 = arrayList6.size();
                int i6 = 0;
                str3 = null;
                while (i6 < size5) {
                    Object obj4 = arrayList6.get(i6);
                    i6++;
                    qwc qwcVar = (qwc) obj4;
                    if (qwcVar.backdrop_id == longValue3) {
                        str3 = qwcVar.name;
                    }
                }
            } else {
                pd9Var = pd9Var4;
                str3 = null;
            }
            String d3 = cy4.d(md6.M0(2131749898, null), z0.size(), str3, "Gift2ResaleFilterBackdrops");
            hashSet2 = new HashSet(pd9Var.o);
            if (hashSet2.size() != 1) {
                long longValue4 = ((Long) hashSet2.iterator().next()).longValue();
                ArrayList arrayList7 = pd9Var.j;
                int size6 = arrayList7.size();
                str4 = null;
                int i7 = 0;
                while (i7 < size6) {
                    Object obj5 = arrayList7.get(i7);
                    i7++;
                    wwc wwcVar = (wwc) obj5;
                    dsb dsbVar2 = wwcVar.document;
                    if (dsbVar2 != null && dsbVar2.id == longValue4) {
                        str4 = wwcVar.name;
                    }
                }
            } else {
                str4 = null;
            }
            String d4 = cy4.d(md6.M0(2131749886, null), hashSet2.size(), str4, "Gift2ResaleFilterSymbols");
            cy4 cy4Var3 = this.y;
            ((ky4) cy4Var3.s.d).setText(d);
            ((ky4) cy4Var3.t.d).setText(d2);
            ((ky4) cy4Var3.u.d).setText(d3);
            ((ky4) cy4Var3.v.d).setText(d4);
            cy4Var = this.y;
            boolean n = pd9Var.n();
            z = !n;
            yx4 yx4Var = cy4Var.h;
            if (cy4Var.E != z) {
                cy4Var.E = z;
                ValueAnimator valueAnimator = cy4Var.F;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                float f = cy4Var.w.b;
                float f2 = !n ? 1.0f : 0.0f;
                if (yx4Var.isLaidOut() && yx4Var.isAttachedToWindow()) {
                    cy4Var.w.setVisibility(0);
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    cy4Var.F = ofFloat;
                    ofFloat.addUpdateListener(new ux1(cy4Var, f, f2, (byte) 4));
                    ofFloat.addListener(new xe4((Object) cy4Var, (byte) 6));
                    ofFloat.setDuration(!n ? 300L : 180L);
                    ofFloat.setInterpolator(!n ? q33.h : q33.g);
                    ofFloat.start();
                } else {
                    cy4Var.w.a(f2);
                    cy4Var.w.setVisibility(!n ? 0 : 8);
                }
            }
            cy4 cy4Var4 = this.y;
            cy4Var4.D = l0();
            cy4Var4.l();
        }
        str = null;
        String d5 = cy4.d(M02, size2, str, "Gift2ResaleFilterCollections");
        hashSet = new HashSet(pd9Var2.m);
        if (hashSet.size() != 1) {
        }
        pd9 pd9Var42 = pd9Var2;
        String d22 = cy4.d(md6.M0(2131749890, null), hashSet.size(), str2, "Gift2ResaleFilterModels");
        z0 = z0();
        if (z0.size() != 1) {
        }
        String d32 = cy4.d(md6.M0(2131749898, null), z0.size(), str3, "Gift2ResaleFilterBackdrops");
        hashSet2 = new HashSet(pd9Var.o);
        if (hashSet2.size() != 1) {
        }
        String d42 = cy4.d(md6.M0(2131749886, null), hashSet2.size(), str4, "Gift2ResaleFilterSymbols");
        cy4 cy4Var32 = this.y;
        ((ky4) cy4Var32.s.d).setText(d5);
        ((ky4) cy4Var32.t.d).setText(d22);
        ((ky4) cy4Var32.u.d).setText(d32);
        ((ky4) cy4Var32.v.d).setText(d42);
        cy4Var = this.y;
        boolean n2 = pd9Var.n();
        z = !n2;
        yx4 yx4Var2 = cy4Var.h;
        if (cy4Var.E != z) {
        }
        cy4 cy4Var42 = this.y;
        cy4Var42.D = l0();
        cy4Var42.l();
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [ad9] */
    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setActionBarMenuOnItemClick(new yk8(this, (byte) 15));
        this.simpleActionBar.setTitle(md6.M0(2131742386, null));
        final byte b = 0;
        nva.v(this.currentAccount, false).U();
        FrameLayout frameLayout = new FrameLayout(context);
        fwe.h(eve.U6, getResourceProvider(), frameLayout);
        this.fragmentView = frameLayout;
        wh0 baseSimpleGlass = getBaseSimpleGlass();
        za zaVar = new za((e) this, (e) this, (qjf) new uk8(this, (byte) 10), (vjf) new zc9(this), (wjf) new r28(this, (byte) 27), (byte) 4);
        this.h = zaVar;
        zaVar.j3.r = false;
        zaVar.setSpanCount(3);
        this.h.i(new ah3((byte) 11));
        this.h.l(new d67(this, (byte) 17));
        frameLayout.addView(this.h, f2i.e(-1, -1, jq7.D1));
        id9 id9Var = new id9(context, new View.OnClickListener(this) { // from class: ad9
            public final /* synthetic */ zd9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                zd9 zd9Var = this.b;
                switch (b2) {
                    case 0:
                        pd9 pd9Var = zd9Var.d;
                        if (zd9Var.l0() || !TextUtils.isEmpty(pd9Var.c)) {
                            pd9Var.j();
                        } else {
                            pd9Var.u = pd9Var.g();
                            pd9Var.v = pd9Var.h();
                            pd9Var.w = true;
                        }
                        zd9Var.g0();
                        break;
                    default:
                        pd9 pd9Var2 = zd9Var.d;
                        if (pd9Var2.p()) {
                            pd9Var2.v(true, true, true);
                        } else {
                            pd9Var2.v(true, false, false);
                        }
                        zd9Var.E0();
                        break;
                }
            }
        }, this.resourceProvider);
        this.w = id9Var;
        this.x = false;
        id9Var.setAlpha(0.0f);
        this.w.setScaleX(0.95f);
        this.w.setScaleY(0.95f);
        this.w.setVisibility(8);
        frameLayout.addView(this.w, f2i.e(-1, -1, jq7.D1));
        pd9 pd9Var = this.d;
        final byte b2 = 1;
        if (pd9Var.e.isEmpty() && !pd9Var.A && pd9Var.B) {
            D0(true);
        }
        View view = new View(context);
        this.n = view;
        frameLayout.addView(view, f2i.e(-1, 0, 48));
        baseSimpleGlass.j(frameLayout, this.h, this.simpleActionBar, this.resourceProvider);
        this.simpleActionBar.setButtonsGlass(baseSimpleGlass.d);
        View view2 = this.n;
        view2.setBackground(baseSimpleGlass.b(view2));
        this.simpleActionBar.setBackground(null);
        cy4 cy4Var = new cy4(this, baseSimpleGlass, this.resourceProvider, this.L);
        this.y = cy4Var;
        this.simpleActionBar.addView(cy4Var.g, f2i.e(-2, 58, 53));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setPadding(pm.M(4.0f), 0, pm.M(15.0f), 0);
        linearLayout.setOrientation(0);
        cg2 cg2Var = new cg2(24, this.resourceProvider, context);
        this.s = cg2Var;
        cg2Var.b(eve.b7, eve.d7, eve.e7);
        cg2Var.setDrawUnchecked(true);
        cg2Var.a(pd9Var.p(), false);
        cg2Var.setDrawBackgroundAsArc(10);
        cg2Var.setTranslationX(pm.M(4.0f));
        cg2Var.setScaleX(0.8f);
        cg2Var.setScaleY(0.8f);
        linearLayout.addView(cg2Var, f2i.r(26, 26, 16));
        TextView textView = new TextView(context);
        fwe.X(textView, eve.A6, this.resourceProvider);
        s98.l(14.0f, 1, 2131749299, textView, null);
        linearLayout.addView(textView, f2i.t(-2, -2, 16, 9, 0, 0, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.r = frameLayout2;
        frameLayout2.setPadding(pm.M(8.0f), pm.M(8.0f), pm.M(8.0f), pm.M(8.0f));
        View view3 = this.r;
        zm0 c = baseSimpleGlass.c.c(view3, null, false);
        c.q(n3h.m(this.resourceProvider));
        c.r(pm.M(8.0f));
        c.s(pm.M(20.0f));
        view3.setBackground(c);
        this.r.setOnClickListener(new View.OnClickListener(this) { // from class: ad9
            public final /* synthetic */ zd9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                byte b22 = b2;
                zd9 zd9Var = this.b;
                switch (b22) {
                    case 0:
                        pd9 pd9Var2 = zd9Var.d;
                        if (zd9Var.l0() || !TextUtils.isEmpty(pd9Var2.c)) {
                            pd9Var2.j();
                        } else {
                            pd9Var2.u = pd9Var2.g();
                            pd9Var2.v = pd9Var2.h();
                            pd9Var2.w = true;
                        }
                        zd9Var.g0();
                        break;
                    default:
                        pd9 pd9Var22 = zd9Var.d;
                        if (pd9Var22.p()) {
                            pd9Var22.v(true, true, true);
                        } else {
                            pd9Var22.v(true, false, false);
                        }
                        zd9Var.E0();
                        break;
                }
            }
        });
        this.r.addView(linearLayout, f2i.c(-1.0f, -2));
        bai.b(this.r, 0.04f, 1.5f);
        frameLayout.addView(this.r, f2i.e(-2, 56, 81));
        if (!pd9Var.g() || (!pd9Var.h() && !pd9Var.f())) {
            this.r.setVisibility(8);
        }
        int i = this.y.a;
        int M = pm.M(7.0f) - i;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, pm.M(83.0f) + (i << 1), 48);
        layoutParams.rightMargin = M;
        layoutParams.leftMargin = M;
        frameLayout.addView(this.y.h, layoutParams);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2, 48);
        layoutParams2.rightMargin = M;
        layoutParams2.leftMargin = M;
        frameLayout.addView(this.y.i, layoutParams2);
        gk4 gk4Var = new gk4(getParentActivity());
        this.I = gk4Var;
        frameLayout.addView(gk4Var, f2i.c(-1.0f, -1));
        onInsets(0, 0, 0, 0);
        E0();
        return frameLayout;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = jq7.L3;
        if (i == i3 && this.P != null && !nva.v(this.currentAccount, false).H.isEmpty()) {
            Uri uri = this.P;
            this.P = null;
            e0(uri);
        }
        cy4 cy4Var = this.y;
        if (cy4Var != null) {
            if (i == jq7.E3) {
                cy4Var.k();
            } else if (i == i3) {
                E0();
            }
        }
    }

    public final void e0(Uri uri) {
        HashSet s0 = s0(uri.getQueryParameter("collection"));
        if (!s0.isEmpty() && nva.v(this.currentAccount, false).H.isEmpty()) {
            this.P = uri;
            return;
        }
        pd9 pd9Var = this.d;
        pd9Var.E = true;
        if (!s0.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            ArrayList k0 = k0();
            int size = k0.size();
            int i = 0;
            while (i < size) {
                Object obj = k0.get(i);
                i++;
                cwc cwcVar = (cwc) obj;
                String str = cwcVar.title;
                if (str != null && s0.contains(r0(str))) {
                    arrayList.add(Long.valueOf(cwcVar.id));
                }
            }
            int f = rd7.w1(this.currentAccount).r4.x.f();
            while (arrayList.size() > f) {
                vd4.w(1, arrayList);
            }
            if (!arrayList.isEmpty()) {
                pd9Var.u(arrayList);
            }
        }
        String queryParameter = uri.getQueryParameter("sort");
        if ("date".equals(queryParameter)) {
            pd9Var.x(od9.d);
        } else if ("price_asc".equals(queryParameter)) {
            pd9Var.x(od9.b);
        } else if ("price_desc".equals(queryParameter)) {
            pd9Var.x(od9.c);
        } else if ("number".equals(queryParameter)) {
            pd9Var.x(od9.e);
        }
        String queryParameter2 = uri.getQueryParameter("currency");
        if ("stars".equals(queryParameter2)) {
            pd9Var.v(true, false, false);
        } else if ("all".equals(queryParameter2)) {
            pd9Var.v(true, true, true);
        }
        HashSet s02 = s0(uri.getQueryParameter("model"));
        HashSet s03 = s0(uri.getQueryParameter("backdrop"));
        HashSet s04 = s0(uri.getQueryParameter("symbol"));
        lu6 lu6Var = new lu6(s02, s03, s04, false, (byte) 13);
        if (!s02.isEmpty() || !s03.isEmpty() || !s04.isEmpty()) {
            this.O = lu6Var;
        }
        pd9Var.E = false;
        if (pd9Var.F) {
            pd9Var.s();
        }
    }

    public final void g0() {
        this.O = null;
        cy4 cy4Var = this.y;
        if (cy4Var != null) {
            cy4Var.j();
        }
        pd9 pd9Var = this.d;
        pd9Var.m.clear();
        pd9Var.n.clear();
        pd9Var.o.clear();
        HashSet hashSet = new HashSet(pd9Var.b);
        ArrayList arrayList = new ArrayList();
        long j = this.b;
        if (j != 0) {
            arrayList.add(Long.valueOf(j));
        }
        boolean equals = hashSet.equals(new HashSet(arrayList));
        boolean isEmpty = TextUtils.isEmpty(pd9Var.c);
        pd9Var.w(null);
        if (!equals) {
            ArrayList arrayList2 = new ArrayList();
            if (j != 0) {
                arrayList2.add(Long.valueOf(j));
            }
            pd9Var.u(arrayList2);
        } else if (isEmpty) {
            pd9Var.s();
        }
        E0();
    }

    public final ArrayList h0() {
        ArrayList arrayList = new ArrayList();
        ArrayList k0 = k0();
        int size = k0.size();
        int i = 0;
        while (i < size) {
            Object obj = k0.get(i);
            i++;
            cwc cwcVar = (cwc) obj;
            px4 px4Var = new px4();
            px4Var.a = cwcVar.id;
            px4Var.b = cwcVar.title;
            px4Var.d = cwcVar;
            px4Var.e = vci.b(cwcVar);
            px4Var.c = (int) cwcVar.availability_resale;
            long j = cwcVar.resell_min_stars;
            double d = -1.0d;
            if (j > 0) {
                double c = wk.h(j, xk.a).e(xk.b).c();
                if (c > 0.0d) {
                    d = c;
                }
            }
            px4Var.i = d;
            px4Var.k = cwcVar.is_new;
            arrayList.add(px4Var);
        }
        return arrayList;
    }

    public final void i0(ArrayList arrayList) {
        pd9 pd9Var = this.d;
        ArrayList arrayList2 = pd9Var.e;
        ArrayList arrayList3 = pd9Var.e;
        int size = arrayList2.size();
        boolean z = false;
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(a05.i(0, (kxc) obj, false, false, false, true, false));
        }
        if (pd9Var.A || !pd9Var.B) {
            zef q = zef.q(-1, 34);
            q.v = 1;
            arrayList.add(q);
            zef q2 = zef.q(-2, 34);
            q2.v = 1;
            arrayList.add(q2);
            zef q3 = zef.q(-3, 34);
            q3.v = 1;
            arrayList.add(q3);
            if (arrayList3.isEmpty()) {
                zef q4 = zef.q(-4, 34);
                q4.v = 1;
                arrayList.add(q4);
                zef q5 = zef.q(-5, 34);
                q5.v = 1;
                arrayList.add(q5);
                zef q6 = zef.q(-6, 34);
                q6.v = 1;
                arrayList.add(q6);
                zef q7 = zef.q(-7, 34);
                q7.v = 1;
                arrayList.add(q7);
                zef q8 = zef.q(-8, 34);
                q8.v = 1;
                arrayList.add(q8);
                zef q9 = zef.q(-9, 34);
                q9.v = 1;
                arrayList.add(q9);
                zef q10 = zef.q(-10, 34);
                q10.v = 1;
                arrayList.add(q10);
                zef q11 = zef.q(-11, 34);
                q11.v = 1;
                arrayList.add(q11);
                zef q12 = zef.q(-12, 34);
                q12.v = 1;
                arrayList.add(q12);
                zef q13 = zef.q(-13, 34);
                q13.v = 1;
                arrayList.add(q13);
                zef q14 = zef.q(-14, 34);
                q14.v = 1;
                arrayList.add(q14);
                zef q15 = zef.q(-15, 34);
                q15.v = 1;
                arrayList.add(q15);
            }
        } else if (pd9Var.g > 0 && !arrayList3.isEmpty()) {
            if (this.S == null) {
                x76 x76Var = new x76(getParentActivity(), null);
                this.S = x76Var;
                fwe.X(x76Var, eve.u6, this.resourceProvider);
                fwe.G(this.S, eve.Rc, this.resourceProvider);
                this.S.setTextSize(1, 14.0f);
                this.S.setGravity(17);
                this.S.setPadding(pm.M(48.0f), pm.M(20.0f), pm.M(48.0f), pm.M(20.0f));
            }
            this.S.setText(B0(false));
            arrayList.add(zef.j(-16, this.S));
        }
        id9 id9Var = this.w;
        if (id9Var != null) {
            id9Var.setUnlisted(pd9Var.g > 0 ? B0(true) : null);
        }
        if (arrayList.isEmpty() && !pd9Var.A) {
            z = true;
        }
        D0(z);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return (getLastStoryViewer() == null || getLastStoryViewer().K0) && im2.h(getThemedColor(eve.U6)) > 0.699999988079071d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final int j0() {
        pd9 pd9Var = this.d;
        return pd9Var.r.hashCode() + ((pd9Var.q.hashCode() + ((pd9Var.p.hashCode() + ((pd9Var.j.size() + ((pd9Var.i.size() + (pd9Var.h.size() * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final ArrayList k0() {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        ArrayList arrayList2 = nva.v(this.currentAccount, false).H;
        int size = arrayList2.size();
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            cwc cwcVar = (cwc) obj;
            if (cwcVar instanceof jxc) {
                if (cwcVar.availability_resale <= 0) {
                    if (this.d.b.contains(Long.valueOf(cwcVar.id))) {
                    }
                }
                arrayList.add(cwcVar);
            }
        }
        Collections.sort(arrayList, new pe7((byte) 25));
        return arrayList;
    }

    public final boolean l0() {
        pd9 pd9Var = this.d;
        HashSet hashSet = new HashSet(pd9Var.b);
        ArrayList arrayList = new ArrayList();
        long j = this.b;
        if (j != 0) {
            arrayList.add(Long.valueOf(j));
        }
        return (hashSet.equals(new HashSet(arrayList)) && pd9Var.m.isEmpty() && pd9Var.n.isEmpty() && pd9Var.o.isEmpty()) ? false : true;
    }

    public final boolean m0() {
        int M0;
        pd9 pd9Var = this.d;
        return (pd9Var.A || pd9Var.B || !(this.h.getLayoutManager() instanceof h66) || (M0 = ((h66) this.h.getLayoutManager()).M0()) == -1 || M0 < pd9Var.e.size() - 1) ? false : true;
    }

    public final void n0(kxc kxcVar, long j, boolean z) {
        if (j == yhf.h(this.currentAccount).e()) {
            this.d.t(kxcVar);
            d41 b0 = d41.b0(this);
            dsb b = vci.b(kxcVar);
            String M0 = md6.M0(2131752830, null);
            StringBuilder sb = new StringBuilder();
            sb.append(kxcVar.title);
            sb.append(" #");
            w31 M = b0.M(b, M0, md6.a0(null, null, 2131752831, tm6.n(kxcVar.num, ',', sb)));
            M.s = false;
            M.j();
            this.I.c(true);
            return;
        }
        Bundle bundle = new Bundle();
        if (j >= 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        bd9 bd9Var = new bd9(bundle, kxcVar, j);
        hm5 hm5Var = this.parentLayout;
        if (hm5Var == null || !((ActionBarLayout) hm5Var).b) {
            presentFragment(bd9Var, true, z);
        } else {
            Dialog dialog = this.parentDialog;
            if ((dialog instanceof ny0) && z) {
                ((ny0) dialog).P0 = true;
            }
            finishFragment();
            e T2 = LaunchActivity.T();
            if (T2 != null) {
                T2.presentFragment(bd9Var, false, z);
            }
        }
        xjf xjfVar = this.f;
        if (xjfVar != null) {
            xjfVar.a(Boolean.valueOf(z));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        cy4 cy4Var = this.y;
        if (cy4Var == null || !cy4Var.m.hasFocus()) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        cy4 cy4Var2 = this.y;
        if (!cy4Var2.m.hasFocus()) {
            return false;
        }
        pm.x1(cy4Var2.m);
        cy4Var2.g();
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().a(this, jq7.E3);
        getNotificationCenter().a(this, jq7.L3);
        nva.v(this.currentAccount, false).m();
        nva.v(this.currentAccount, true).m();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        this.d.i();
        this.M = null;
        this.O = null;
        this.Q = true;
        getNotificationCenter().n(this, jq7.E3);
        getNotificationCenter().n(this, jq7.L3);
        cy4 cy4Var = this.y;
        if (cy4Var != null) {
            pm.r(cy4Var.J);
        }
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        sja sjaVar = this.simpleActionBar;
        if (sjaVar != null && sjaVar.getOccupyStatusBar()) {
            i2 = Math.max(i2, pm.m);
        }
        this.J = i2;
        this.K = Math.max(i4, pm.n);
        if (this.h == null) {
            return;
        }
        int M = pm.M(83.0f) + wh0.h(this.J);
        int i5 = -wh0.g(this.J);
        int i6 = -wh0.g(this.K);
        pm.A3(this.h, pm.M(8.67f), i5, pm.M(8.67f), i6);
        this.h.setPadding(0, (pm.M(10.0f) + M) - i5, 0, (pm.M(56.0f) + this.K) - i6);
        FrameLayout frameLayout = this.r;
        pm.A3(this.w, 0, M, 0, this.K + (frameLayout != null && frameLayout.getVisibility() == 0 ? pm.M(48.0f) : 0));
        pm.A3(this.r, 0, 0, 0, this.K);
        C0();
    }

    public final void p0(HashSet hashSet) {
        pd9 pd9Var = this.d;
        if (hashSet.equals(new HashSet(pd9Var.b))) {
            return;
        }
        this.O = null;
        ArrayList k0 = k0();
        ArrayList arrayList = new ArrayList();
        int size = k0.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = k0.get(i2);
            i2++;
            cwc cwcVar = (cwc) obj;
            if (hashSet.contains(Long.valueOf(cwcVar.id))) {
                arrayList.add(Long.valueOf(cwcVar.id));
            }
        }
        if (k0.size() > 1 && arrayList.size() == k0.size()) {
            arrayList.clear();
        }
        int f = rd7.w1(this.currentAccount).r4.x.f();
        if (arrayList.size() > f) {
            while (arrayList.size() > f) {
                vd4.w(1, arrayList);
            }
            d41.b0(this).Q(R.raw.chats_infotip, 36, md6.H(',', "Gift2ResaleCollectionsLimit", f)).j();
        }
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            Long l = (Long) obj2;
            long longValue = l.longValue();
            if (!pd9Var.b.contains(l)) {
                this.y.x.a(longValue);
            }
        }
        pd9Var.u(arrayList);
        E0();
    }

    public final void t0(zef zefVar) {
        Object obj = zefVar.H;
        if (obj instanceof kxc) {
            kxc kxcVar = (kxc) obj;
            bta btaVar = new bta(getParentActivity(), this.currentAccount, this.a, this.resourceProvider, null);
            btaVar.r2();
            btaVar.g2 = this.e;
            btaVar.Q2 = new zc9(this);
            cy4 cy4Var = this.y;
            if (cy4Var != null) {
                cy4Var.i(cy4Var.m.getText().toString().trim());
            }
            btaVar.p2(kxcVar.slug, kxcVar, this.d);
            btaVar.O2 = new zc9(this);
            showDialog(btaVar);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(int i) {
        boolean z = i == 2;
        sx4 sx4Var = new sx4(getParentActivity(), i, md6.M0(z ? 2131749331 : 2131749312, null), md6.M0(z ? 2131749605 : 2131749602, null), z ? z0() : new HashSet(this.d.o), new va(this, z, (byte) 6), this.resourceProvider);
        pq6 pq6Var = new pq6((Object) this, z, (Object) sx4Var, (byte) 18);
        pq6Var.run();
        A0(sx4Var, pq6Var);
    }

    public final void w0() {
        sx4 sx4Var = new sx4(getParentActivity(), 0, md6.M0(2131749612, null), md6.M0(2131745365, null), new HashSet(this.d.b), new wc9(this, (byte) 2), this.resourceProvider);
        int f = rd7.w1(this.currentAccount).r4.x.f();
        String H = md6.H(',', "Gift2ResaleCollectionsLimit", f);
        sx4Var.o1 = Math.max(1, f);
        sx4Var.p1 = H;
        sx4Var.D0(h0());
        A0(sx4Var, new xc9(this, sx4Var, (byte) 1));
    }

    public final void x0() {
        pd9 pd9Var = this.d;
        if (pd9Var.n()) {
            sr2.u(null, 2131749608, d41.b0(this), R.raw.info, 36);
            return;
        }
        ((Long) pd9Var.b.get(0)).getClass();
        sx4 sx4Var = new sx4(getParentActivity(), 1, md6.M0(2131749314, null), md6.M0(2131749603, null), new HashSet(pd9Var.m), new wc9(this, (byte) 1), this.resourceProvider);
        xc9 xc9Var = new xc9(this, sx4Var, (byte) 0);
        xc9Var.run();
        A0(sx4Var, xc9Var);
    }

    public final void y0() {
        if (getParentActivity() == null) {
            return;
        }
        cy4 cy4Var = this.y;
        if (cy4Var != null) {
            cy4Var.i(cy4Var.m.getText().toString().trim());
        }
        new tgf(getParentActivity(), this.currentAccount, this.a, this.d, this.resourceProvider).show();
    }

    public final HashSet z0() {
        HashSet hashSet = new HashSet();
        Iterator it = this.d.n.iterator();
        while (it.hasNext()) {
            hashSet.add(Long.valueOf(((Integer) it.next()).intValue()));
        }
        return hashSet;
    }

    public zd9(long j, String str, long j2, ave aveVar) {
        super(null);
        this.L = new i88(this, (byte) 14);
        this.a = j;
        this.c = str;
        this.b = j2;
        this.resourceProvider = aveVar;
        pd9 pd9Var = new pd9(this.currentAccount, j2, new wc9(this, (byte) 0));
        this.d = pd9Var;
        pd9Var.r(false);
    }
}
