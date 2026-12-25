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
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tlgen.TLMethod_payments_getResaleStarGifts;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public class zt9 extends e implements r28 {
    public static final ArrayList V = new ArrayList();
    public float H;
    public ns4 I;
    public int J;
    public int K;
    public final ys9 L;
    public jg9 M;
    public int N;
    public final ArrayList O;
    public TL_stars.StarGiftAttribute P;
    public long Q;
    public xg8 R;
    public Uri S;
    public boolean T;
    public tj6 U;
    public final long a;
    public final long b;
    public final String c;
    public final ot9 d;
    public boolean e;
    public cxc f;
    public za h;
    public View n;
    public FrameLayout r;
    public dl2 s;
    public gt9 w;
    public boolean x;
    public q65 y;

    public zt9(int i, long j) {
        super(null);
        this.L = new ys9(this);
        this.O = new ArrayList();
        setCurrentAccount(i);
        this.a = j;
        this.c = null;
        this.b = 0L;
        this.resourceProvider = null;
        ot9 ot9Var = new ot9(this.currentAccount, 0L, new vs9(this, (byte) 2));
        this.d = ot9Var;
        ot9Var.b.clear();
        ot9Var.p();
        ot9Var.q(false);
    }

    public static double F0(long j) {
        if (j <= 0) {
            return -1.0d;
        }
        double c = jl.h(j, kl.a).e(kl.b).c();
        if (c > 0.0d) {
            return c;
        }
        return -1.0d;
    }

    public static String s0(String str) {
        return str.replace('_', ' ').trim().toLowerCase(Locale.ROOT);
    }

    public static HashSet t0(String str) {
        HashSet hashSet = new HashSet();
        if (!TextUtils.isEmpty(str)) {
            for (String str2 : str.split(",")) {
                String s0 = s0(str2);
                if (!s0.isEmpty()) {
                    hashSet.add(s0);
                }
            }
        }
        return hashSet;
    }

    public static void w0(int i, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (TextUtils.isEmpty(tL_starGiftUnique.slug)) {
            return;
        }
        boolean p = b98.p(tL_starGiftUnique);
        ArrayList arrayList = V;
        ArrayList arrayList2 = new ArrayList(arrayList);
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            WeakReference weakReference = (WeakReference) obj;
            ot9 ot9Var = (ot9) weakReference.get();
            if (ot9Var == null) {
                arrayList.remove(weakReference);
            } else {
                ArrayList arrayList3 = ot9Var.e;
                if (ot9Var.a == i && (ot9Var.b.isEmpty() || ot9Var.k(tL_starGiftUnique.gift_id))) {
                    int i3 = 0;
                    while (true) {
                        if (i3 < arrayList3.size()) {
                            TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList3.get(i3);
                            if (!tL_starGiftUnique.slug.equals(tL_starGiftUnique2.slug)) {
                                i3++;
                            } else if (b98.p(tL_starGiftUnique2)) {
                                if (p) {
                                    arrayList3.set(i3, tL_starGiftUnique);
                                    cxc cxcVar = ot9Var.d;
                                    if (cxcVar != null) {
                                        cxcVar.a(Boolean.FALSE);
                                    }
                                } else {
                                    ot9Var.s(tL_starGiftUnique2);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public final void A0() {
        if (getParentActivity() == null) {
            return;
        }
        q65 q65Var = this.y;
        if (q65Var != null) {
            q65Var.i(q65Var.m.getText().toString().trim());
        }
        new vtc(getParentActivity(), this.currentAccount, this.a, this.d, this.resourceProvider).show();
    }

    public final HashSet B0() {
        HashSet hashSet = new HashSet();
        ot9 ot9Var = this.d;
        if (!ot9Var.m.isEmpty()) {
            ArrayList arrayList = ot9Var.i;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                if (!ot9Var.m.contains(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id))) {
                    hashSet.add(Long.valueOf(r4.backdrop_id));
                }
            }
        }
        return hashSet;
    }

    public final HashSet C0() {
        HashSet hashSet = new HashSet();
        ot9 ot9Var = this.d;
        if (!ot9Var.l.isEmpty()) {
            ArrayList arrayList = ot9Var.h;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj;
                TLRPC.Document document = stargiftattributemodel.document;
                if (document != null && !ot9Var.l.contains(Long.valueOf(document.id))) {
                    hashSet.add(Long.valueOf(stargiftattributemodel.document.id));
                }
            }
        }
        return hashSet;
    }

    public final HashSet D0() {
        HashSet hashSet = new HashSet();
        ot9 ot9Var = this.d;
        if (!ot9Var.n.isEmpty()) {
            ArrayList arrayList = ot9Var.j;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj;
                TLRPC.Document document = stargiftattributepattern.document;
                if (document != null && !ot9Var.n.contains(Long.valueOf(document.id))) {
                    hashSet.add(Long.valueOf(stargiftattributepattern.document.id));
                }
            }
        }
        return hashSet;
    }

    public final void E0(g65 g65Var, Runnable runnable) {
        n65 n65Var;
        this.N = m0();
        jg9 jg9Var = new jg9(g65Var, runnable, (byte) 20);
        this.M = jg9Var;
        q65 q65Var = this.y;
        byte b = 21;
        jg9 jg9Var2 = new jg9(this, jg9Var, b);
        fld fldVar = q65Var.G;
        q65Var.G = null;
        final jn4 jn4Var = new jn4(fldVar, jg9Var2, b);
        final byte b2 = 1;
        g65Var.T0 = true;
        final byte b3 = 0;
        g65Var.J0 = new DialogInterface.OnDismissListener() { // from class: k65
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                byte b4 = b3;
                jn4 jn4Var2 = jn4Var;
                switch (b4) {
                    case 0:
                        jn4Var2.run();
                        break;
                    default:
                        jn4Var2.run();
                        break;
                }
            }
        };
        if (q65Var.b.showDialog(g65Var, new DialogInterface.OnDismissListener() { // from class: k65
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                byte b4 = b2;
                jn4 jn4Var2 = jn4Var;
                switch (b4) {
                    case 0:
                        jn4Var2.run();
                        break;
                    default:
                        jn4Var2.run();
                        break;
                }
            }
        }) == null) {
            if (this.M == jg9Var) {
                this.M = null;
            }
        } else {
            if (fldVar == null || (n65Var = (n65) fldVar.e) == null) {
                return;
            }
            n65Var.b(true);
        }
    }

    public final CharSequence G0(boolean z) {
        return TextUtils.concat(uo6.H(',', z ? "GiftUnlistedOnly" : "GiftUnlistedMore", this.d.g), " ", cn.H2(cn.m2(uo6.M0(2131749252, null), new s69(this, (byte) 25)), true));
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void H0() {
        float f;
        a75 a75Var;
        int i;
        ViewGroup.LayoutParams layoutParams;
        if (this.h == null || this.y == null) {
            return;
        }
        int h = (zi0.h(this.J) - this.J) - ((a.getCurrentActionBarHeight() - cn.M(46.0f)) / 2);
        go9 layoutManager = this.h.getLayoutManager();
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
            int round = Math.round(zi0.h(this.J) - max);
            this.y.h.setTranslationY(round - i3);
            int M = cn.M(83.0f) + round;
            this.y.i.setTranslationY((cn.M(7.0f) + M) - i3);
            q65 q65Var = this.y;
            int M2 = cn.M(7.0f);
            a75Var = q65Var.i;
            if (a75Var.getVisibility() == 0) {
                float alpha = a75Var.getAlpha();
                float f3 = M2;
                float f4 = a75Var.s;
                if (f4 < 0.0f) {
                    f4 = a75Var.getHeight();
                }
                i2 = Math.round(((f3 + f4) - (q65Var.a << 1)) * alpha);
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
        int round2 = Math.round(zi0.h(this.J) - max2);
        this.y.h.setTranslationY(round2 - i32);
        int M3 = cn.M(83.0f) + round2;
        this.y.i.setTranslationY((cn.M(7.0f) + M3) - i32);
        q65 q65Var2 = this.y;
        int M22 = cn.M(7.0f);
        a75Var = q65Var2.i;
        if (a75Var.getVisibility() == 0) {
        }
        i = M3 + i2;
        layoutParams = this.n.getLayoutParams();
        if (layoutParams.height == i) {
        }
    }

    public final void I0(boolean z) {
        gt9 gt9Var = this.w;
        if (gt9Var == null || this.x == z) {
            return;
        }
        this.x = z;
        gt9Var.setVisibility(0);
        this.w.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.95f).scaleY(z ? 1.0f : 0.95f).setInterpolator(k93.h).setDuration(320L).setListener(new wp4((byte) 26, this, z)).start();
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x023a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void J0() {
        String str;
        HashSet C0;
        String str2;
        HashSet B0;
        ot9 ot9Var;
        String str3;
        HashSet D0;
        String str4;
        q65 q65Var;
        boolean z;
        v3b v3bVar = this.simpleActionBar;
        ot9 ot9Var2 = this.d;
        if (v3bVar != null) {
            int i = ot9Var2.f;
            if (i <= 0) {
                v3bVar.setSubtitle(ot9Var2.z ? null : uo6.M0(2131749873, null));
            } else {
                ArrayList arrayList = ot9Var2.b;
                ArrayList arrayList2 = zfb.v(this.currentAccount, false).H;
                int size = arrayList2.size();
                long j = 0;
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                    if (arrayList.isEmpty() || arrayList.contains(Long.valueOf(starGift.id))) {
                        j += starGift.availability_resale;
                    }
                }
                long j2 = i;
                this.simpleActionBar.setSubtitle(j > j2 ? uo6.a0(null, null, 2131749609, uo6.E(j2, ','), uo6.S(null, (int) Math.min(j, 2147483647L))) : uo6.a0(null, null, 2131749610, uo6.E(j2, ',')));
            }
        }
        dl2 dl2Var = this.s;
        if (dl2Var != null) {
            dl2Var.a(ot9Var2.o(), true);
        }
        q65 q65Var2 = this.y;
        if (q65Var2 == null) {
            return;
        }
        nt9 nt9Var = ot9Var2.r;
        int i3 = (nt9Var == nt9.b || nt9Var == nt9.c) ? R.drawable.mini_gift_sorting_price : nt9Var == nt9.e ? R.drawable.mini_gift_sorting_num : R.drawable.mini_gift_sorting_date;
        String M0 = uo6.M0(nt9Var.a, null);
        ((ImageView) q65Var2.r.c).setImageResource(i3);
        ((y65) q65Var2.r.d).setText(M0);
        ArrayList arrayList3 = ot9Var2.b;
        String M02 = uo6.M0(2131749894, null);
        int size2 = arrayList3.size();
        if (arrayList3.size() == 1) {
            long longValue = ((Long) arrayList3.get(0)).longValue();
            ArrayList arrayList4 = zfb.v(this.currentAccount, false).H;
            int size3 = arrayList4.size();
            int i4 = 0;
            while (true) {
                if (i4 < size3) {
                    Object obj2 = arrayList4.get(i4);
                    i4++;
                    TL_stars.StarGift starGift2 = (TL_stars.StarGift) obj2;
                    if (starGift2.id == longValue && !TextUtils.isEmpty(starGift2.title)) {
                        str = starGift2.title;
                        break;
                    }
                } else if (longValue == this.b) {
                    str = this.c;
                }
            }
            String d = q65.d(M02, size2, str, "Gift2ResaleFilterCollections");
            C0 = C0();
            if (C0.size() != 1) {
                long longValue2 = ((Long) C0.iterator().next()).longValue();
                ArrayList arrayList5 = ot9Var2.h;
                int size4 = arrayList5.size();
                int i5 = 0;
                str2 = null;
                while (i5 < size4) {
                    Object obj3 = arrayList5.get(i5);
                    i5++;
                    TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                    TLRPC.Document document = stargiftattributemodel.document;
                    ot9 ot9Var3 = ot9Var2;
                    if (document != null && document.id == longValue2) {
                        str2 = stargiftattributemodel.name;
                    }
                    ot9Var2 = ot9Var3;
                }
            } else {
                str2 = null;
            }
            ot9 ot9Var4 = ot9Var2;
            String d2 = q65.d(uo6.M0(2131749890, null), C0.size(), str2, "Gift2ResaleFilterModels");
            B0 = B0();
            if (B0.size() != 1) {
                long longValue3 = ((Long) B0.iterator().next()).longValue();
                ot9Var = ot9Var4;
                ArrayList arrayList6 = ot9Var.i;
                int size5 = arrayList6.size();
                int i6 = 0;
                str3 = null;
                while (i6 < size5) {
                    Object obj4 = arrayList6.get(i6);
                    i6++;
                    TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                    if (stargiftattributebackdrop.backdrop_id == longValue3) {
                        str3 = stargiftattributebackdrop.name;
                    }
                }
            } else {
                ot9Var = ot9Var4;
                str3 = null;
            }
            String d3 = q65.d(uo6.M0(2131749898, null), B0.size(), str3, "Gift2ResaleFilterBackdrops");
            D0 = D0();
            if (D0.size() != 1) {
                long longValue4 = ((Long) D0.iterator().next()).longValue();
                ArrayList arrayList7 = ot9Var.j;
                int size6 = arrayList7.size();
                str4 = null;
                int i7 = 0;
                while (i7 < size6) {
                    Object obj5 = arrayList7.get(i7);
                    i7++;
                    TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                    TLRPC.Document document2 = stargiftattributepattern.document;
                    if (document2 != null && document2.id == longValue4) {
                        str4 = stargiftattributepattern.name;
                    }
                }
            } else {
                str4 = null;
            }
            String d4 = q65.d(uo6.M0(2131749886, null), D0.size(), str4, "Gift2ResaleFilterSymbols");
            q65 q65Var3 = this.y;
            ((y65) q65Var3.s.d).setText(d);
            ((y65) q65Var3.t.d).setText(d2);
            ((y65) q65Var3.u.d).setText(d3);
            ((y65) q65Var3.v.d).setText(d4);
            q65Var = this.y;
            boolean m = ot9Var.m();
            z = !m;
            m65 m65Var = q65Var.h;
            if (q65Var.E != z) {
                q65Var.E = z;
                ValueAnimator valueAnimator = q65Var.F;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                float f = q65Var.w.b;
                float f2 = !m ? 1.0f : 0.0f;
                if (m65Var.isLaidOut() && m65Var.isAttachedToWindow()) {
                    q65Var.w.setVisibility(0);
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    q65Var.F = ofFloat;
                    ofFloat.addUpdateListener(new i12(q65Var, f, f2, (byte) 4));
                    ofFloat.addListener(new qo4((Object) q65Var, (byte) 5));
                    ofFloat.setDuration(!m ? 300L : 180L);
                    ofFloat.setInterpolator(!m ? k93.h : k93.g);
                    ofFloat.start();
                } else {
                    q65Var.w.a(f2);
                    q65Var.w.setVisibility(!m ? 0 : 8);
                }
            }
            q65 q65Var4 = this.y;
            q65Var4.D = o0();
            q65Var4.l();
        }
        str = null;
        String d5 = q65.d(M02, size2, str, "Gift2ResaleFilterCollections");
        C0 = C0();
        if (C0.size() != 1) {
        }
        ot9 ot9Var42 = ot9Var2;
        String d22 = q65.d(uo6.M0(2131749890, null), C0.size(), str2, "Gift2ResaleFilterModels");
        B0 = B0();
        if (B0.size() != 1) {
        }
        String d32 = q65.d(uo6.M0(2131749898, null), B0.size(), str3, "Gift2ResaleFilterBackdrops");
        D0 = D0();
        if (D0.size() != 1) {
        }
        String d42 = q65.d(uo6.M0(2131749886, null), D0.size(), str4, "Gift2ResaleFilterSymbols");
        q65 q65Var32 = this.y;
        ((y65) q65Var32.s.d).setText(d5);
        ((y65) q65Var32.t.d).setText(d22);
        ((y65) q65Var32.u.d).setText(d32);
        ((y65) q65Var32.v.d).setText(d42);
        q65Var = this.y;
        boolean m2 = ot9Var.m();
        z = !m2;
        m65 m65Var2 = q65Var.h;
        if (q65Var.E != z) {
        }
        q65 q65Var42 = this.y;
        q65Var42.D = o0();
        q65Var42.l();
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [xs9] */
    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setActionBarMenuOnItemClick(new y39(this, (byte) 8));
        this.simpleActionBar.setTitle(uo6.M0(2131742485, null));
        final byte b = 0;
        zfb.v(this.currentAccount, false).U();
        FrameLayout frameLayout = new FrameLayout(context);
        f8c.h(d7c.U6, getResourceProvider(), frameLayout);
        this.fragmentView = frameLayout;
        zi0 baseSimpleGlass = getBaseSimpleGlass();
        byte b2 = 10;
        za zaVar = new za((e) this, (e) this, (vwc) new my8(this, b2), (axc) new us9(this), (bxc) new qe8(this, (byte) 28), (byte) 4);
        this.h = zaVar;
        zaVar.j3.r = false;
        zaVar.setSpanCount(3);
        this.h.i(new wm3(b2));
        this.h.l(new wj7(this, (byte) 15));
        frameLayout.addView(this.h, eff.e(-1, -1, v28.D1));
        gt9 gt9Var = new gt9(context, new View.OnClickListener(this) { // from class: xs9
            public final /* synthetic */ zt9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                zt9 zt9Var = this.b;
                switch (b3) {
                    case 0:
                        ot9 ot9Var = zt9Var.d;
                        if (zt9Var.o0() || !TextUtils.isEmpty(ot9Var.c)) {
                            ot9Var.j();
                        } else {
                            ot9Var.t = ot9Var.g();
                            ot9Var.u = ot9Var.h();
                            ot9Var.v = true;
                        }
                        zt9Var.j0();
                        break;
                    default:
                        ot9 ot9Var2 = zt9Var.d;
                        if (ot9Var2.o()) {
                            ot9Var2.u(true, true, true);
                        } else {
                            ot9Var2.u(true, false, false);
                        }
                        zt9Var.J0();
                        break;
                }
            }
        }, this.resourceProvider);
        this.w = gt9Var;
        this.x = false;
        gt9Var.setAlpha(0.0f);
        this.w.setScaleX(0.95f);
        this.w.setScaleY(0.95f);
        this.w.setVisibility(8);
        frameLayout.addView(this.w, eff.e(-1, -1, v28.D1));
        ot9 ot9Var = this.d;
        final byte b3 = 1;
        if (ot9Var.e.isEmpty() && !ot9Var.z && ot9Var.A) {
            I0(true);
        }
        View view = new View(context);
        this.n = view;
        frameLayout.addView(view, eff.e(-1, 0, 48));
        baseSimpleGlass.j(frameLayout, this.h, this.simpleActionBar, this.resourceProvider);
        this.simpleActionBar.setButtonsGlass(baseSimpleGlass.d);
        View view2 = this.n;
        view2.setBackground(baseSimpleGlass.b(view2));
        this.simpleActionBar.setBackground(null);
        q65 q65Var = new q65(this, baseSimpleGlass, this.resourceProvider, this.L);
        this.y = q65Var;
        this.simpleActionBar.addView(q65Var.g, eff.e(-2, 58, 53));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setPadding(cn.M(4.0f), 0, cn.M(15.0f), 0);
        linearLayout.setOrientation(0);
        dl2 dl2Var = new dl2(24, this.resourceProvider, context);
        this.s = dl2Var;
        dl2Var.b(d7c.b7, d7c.d7, d7c.e7);
        dl2Var.setDrawUnchecked(true);
        dl2Var.a(ot9Var.o(), false);
        dl2Var.setDrawBackgroundAsArc(10);
        dl2Var.setTranslationX(cn.M(4.0f));
        dl2Var.setScaleX(0.8f);
        dl2Var.setScaleY(0.8f);
        linearLayout.addView(dl2Var, eff.r(26, 26, 16));
        TextView textView = new TextView(context);
        f8c.X(textView, d7c.A6, this.resourceProvider);
        yw2.q(14.0f, 1, 2131749299, textView, null);
        linearLayout.addView(textView, eff.t(-2, -2, 16, 9, 0, 0, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.r = frameLayout2;
        frameLayout2.setPadding(cn.M(8.0f), cn.M(8.0f), cn.M(8.0f), cn.M(8.0f));
        View view3 = this.r;
        ho0 c = baseSimpleGlass.c.c(view3, null, false);
        c.q(che.m(this.resourceProvider));
        c.r(cn.M(8.0f));
        c.s(cn.M(20.0f));
        view3.setBackground(c);
        this.r.setOnClickListener(new View.OnClickListener(this) { // from class: xs9
            public final /* synthetic */ zt9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                byte b32 = b3;
                zt9 zt9Var = this.b;
                switch (b32) {
                    case 0:
                        ot9 ot9Var2 = zt9Var.d;
                        if (zt9Var.o0() || !TextUtils.isEmpty(ot9Var2.c)) {
                            ot9Var2.j();
                        } else {
                            ot9Var2.t = ot9Var2.g();
                            ot9Var2.u = ot9Var2.h();
                            ot9Var2.v = true;
                        }
                        zt9Var.j0();
                        break;
                    default:
                        ot9 ot9Var22 = zt9Var.d;
                        if (ot9Var22.o()) {
                            ot9Var22.u(true, true, true);
                        } else {
                            ot9Var22.u(true, false, false);
                        }
                        zt9Var.J0();
                        break;
                }
            }
        });
        this.r.addView(linearLayout, eff.c(-1.0f, -2));
        slf.b(this.r, 0.04f, 1.5f);
        frameLayout.addView(this.r, eff.e(-2, 56, 81));
        if (!ot9Var.g() || (!ot9Var.h() && !ot9Var.f())) {
            this.r.setVisibility(8);
        }
        int i = this.y.a;
        int M = cn.M(7.0f) - i;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, cn.M(83.0f) + (i << 1), 48);
        layoutParams.rightMargin = M;
        layoutParams.leftMargin = M;
        frameLayout.addView(this.y.h, layoutParams);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2, 48);
        layoutParams2.rightMargin = M;
        layoutParams2.leftMargin = M;
        frameLayout.addView(this.y.i, layoutParams2);
        ns4 ns4Var = new ns4(getParentActivity());
        this.I = ns4Var;
        frameLayout.addView(ns4Var, eff.c(-1.0f, -1));
        onInsets(0, 0, 0, 0);
        J0();
        return frameLayout;
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = v28.L3;
        if (i == i3 && this.S != null && !zfb.v(this.currentAccount, false).H.isEmpty()) {
            Uri uri = this.S;
            this.S = null;
            g0(uri);
        }
        q65 q65Var = this.y;
        if (q65Var != null) {
            if (i == v28.E3) {
                q65Var.k();
            } else if (i == i3) {
                J0();
            }
        }
    }

    public final void g0(Uri uri) {
        HashSet t0 = t0(uri.getQueryParameter("collection"));
        if (!t0.isEmpty() && zfb.v(this.currentAccount, false).H.isEmpty()) {
            this.S = uri;
            return;
        }
        ot9 ot9Var = this.d;
        ot9Var.D = true;
        if (!t0.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            ArrayList n0 = n0();
            int size = n0.size();
            int i = 0;
            while (i < size) {
                Object obj = n0.get(i);
                i++;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                String str = starGift.title;
                if (str != null && t0.contains(s0(str))) {
                    arrayList.add(Long.valueOf(starGift.id));
                }
            }
            int f = cq7.w1(this.currentAccount).r4.x.f();
            while (arrayList.size() > f) {
                pl4.v(1, arrayList);
            }
            if (!arrayList.isEmpty()) {
                ot9Var.t(arrayList);
            }
        }
        String queryParameter = uri.getQueryParameter("sort");
        if ("date".equals(queryParameter)) {
            ot9Var.w(nt9.d);
        } else if ("price_asc".equals(queryParameter)) {
            ot9Var.w(nt9.b);
        } else if ("price_desc".equals(queryParameter)) {
            ot9Var.w(nt9.c);
        } else if ("number".equals(queryParameter)) {
            ot9Var.w(nt9.e);
        }
        String queryParameter2 = uri.getQueryParameter("currency");
        if ("stars".equals(queryParameter2)) {
            ot9Var.u(true, false, false);
        } else if ("all".equals(queryParameter2)) {
            ot9Var.u(true, true, true);
        }
        HashSet t02 = t0(uri.getQueryParameter("model"));
        HashSet t03 = t0(uri.getQueryParameter("backdrop"));
        HashSet t04 = t0(uri.getQueryParameter("symbol"));
        xg8 xg8Var = new xg8(t02, t03, t04, false, (byte) 4);
        if (!t02.isEmpty() || !t03.isEmpty() || !t04.isEmpty()) {
            this.R = xg8Var;
        }
        ot9Var.D = false;
        if (ot9Var.E) {
            ot9Var.r();
        }
    }

    public final boolean h0(TL_stars.StarGiftAttribute starGiftAttribute) {
        boolean z;
        boolean z2;
        boolean z3 = starGiftAttribute instanceof TL_stars.starGiftAttributeModel;
        ot9 ot9Var = this.d;
        int i = 0;
        if (z3) {
            TLRPC.Document document = ((TL_stars.starGiftAttributeModel) starGiftAttribute).document;
            if (document != null) {
                ArrayList arrayList = ot9Var.h;
                int size = arrayList.size();
                z2 = false;
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    TLRPC.Document document2 = ((TL_stars.starGiftAttributeModel) obj).document;
                    z2 |= document2 != null && document2.id == document.id;
                }
            } else {
                z2 = false;
            }
            if (!z2) {
                return false;
            }
            ArrayList arrayList2 = ot9Var.h;
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                TLRPC.Document document3 = ((TL_stars.starGiftAttributeModel) obj2).document;
                if (document3 != null) {
                    long j = document3.id;
                    if (j != document.id) {
                        ot9Var.l.add(Long.valueOf(j));
                    }
                }
            }
        } else if (starGiftAttribute instanceof TL_stars.starGiftAttributeBackdrop) {
            int i3 = ((TL_stars.starGiftAttributeBackdrop) starGiftAttribute).backdrop_id;
            ArrayList arrayList3 = ot9Var.i;
            int size3 = arrayList3.size();
            boolean z4 = false;
            int i4 = 0;
            while (i4 < size3) {
                Object obj3 = arrayList3.get(i4);
                i4++;
                z4 |= ((TL_stars.starGiftAttributeBackdrop) obj3).backdrop_id == i3;
            }
            if (!z4) {
                return false;
            }
            ArrayList arrayList4 = ot9Var.i;
            int size4 = arrayList4.size();
            while (i < size4) {
                Object obj4 = arrayList4.get(i);
                i++;
                int i5 = ((TL_stars.starGiftAttributeBackdrop) obj4).backdrop_id;
                if (i5 != i3) {
                    ot9Var.m.add(Integer.valueOf(i5));
                }
            }
        } else {
            if (!(starGiftAttribute instanceof TL_stars.starGiftAttributePattern)) {
                return false;
            }
            TLRPC.Document document4 = ((TL_stars.starGiftAttributePattern) starGiftAttribute).document;
            if (document4 != null) {
                ArrayList arrayList5 = ot9Var.j;
                int size5 = arrayList5.size();
                z = false;
                int i6 = 0;
                while (i6 < size5) {
                    Object obj5 = arrayList5.get(i6);
                    i6++;
                    TLRPC.Document document5 = ((TL_stars.starGiftAttributePattern) obj5).document;
                    z |= document5 != null && document5.id == document4.id;
                }
            } else {
                z = false;
            }
            if (!z) {
                return false;
            }
            ArrayList arrayList6 = ot9Var.j;
            int size6 = arrayList6.size();
            while (i < size6) {
                Object obj6 = arrayList6.get(i);
                i++;
                TLRPC.Document document6 = ((TL_stars.starGiftAttributePattern) obj6).document;
                if (document6 != null) {
                    long j2 = document6.id;
                    if (j2 != document4.id) {
                        ot9Var.n.add(Long.valueOf(j2));
                    }
                }
            }
        }
        ot9Var.r();
        return true;
    }

    public final void i0() {
        ArrayList arrayList = this.O;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            getConnectionsManager().cancelRequest(((Integer) obj).intValue(), true);
        }
        arrayList.clear();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return (getLastStoryViewer() == null || getLastStoryViewer().K0) && mr2.h(getThemedColor(d7c.U6)) > 0.699999988079071d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        this.P = null;
        this.R = null;
        q65 q65Var = this.y;
        if (q65Var != null) {
            q65Var.j();
        }
        ot9 ot9Var = this.d;
        ot9Var.l.clear();
        ot9Var.m.clear();
        ot9Var.n.clear();
        HashSet hashSet = new HashSet(ot9Var.b);
        ArrayList arrayList = new ArrayList();
        long j = this.b;
        if (j != 0) {
            arrayList.add(Long.valueOf(j));
        }
        boolean equals = hashSet.equals(new HashSet(arrayList));
        boolean isEmpty = TextUtils.isEmpty(ot9Var.c);
        ot9Var.v(null);
        if (!equals) {
            ArrayList arrayList2 = new ArrayList();
            if (j != 0) {
                arrayList2.add(Long.valueOf(j));
            }
            ot9Var.t(arrayList2);
        } else if (isEmpty) {
            ot9Var.r();
        }
        J0();
    }

    public final ArrayList k0() {
        ArrayList arrayList = new ArrayList();
        ArrayList n0 = n0();
        int size = n0.size();
        int i = 0;
        while (i < size) {
            Object obj = n0.get(i);
            i++;
            TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
            c65 c65Var = new c65();
            c65Var.a = starGift.id;
            c65Var.b = starGift.title;
            c65Var.d = starGift;
            c65Var.e = starGift.getDocument();
            c65Var.c = (int) starGift.availability_resale;
            c65Var.i = F0(starGift.resell_min_stars);
            c65Var.k = starGift.is_new;
            arrayList.add(c65Var);
        }
        return arrayList;
    }

    public final void l0(ArrayList arrayList) {
        ot9 ot9Var = this.d;
        ArrayList arrayList2 = ot9Var.e;
        ArrayList arrayList3 = ot9Var.e;
        int size = arrayList2.size();
        boolean z = false;
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(t85.i(0, (TL_stars.TL_starGiftUnique) obj, false, false, false, true, false));
        }
        if (ot9Var.z || !ot9Var.A) {
            yrc q = yrc.q(-1, 34);
            q.v = 1;
            arrayList.add(q);
            yrc q2 = yrc.q(-2, 34);
            q2.v = 1;
            arrayList.add(q2);
            yrc q3 = yrc.q(-3, 34);
            q3.v = 1;
            arrayList.add(q3);
            if (arrayList3.isEmpty()) {
                yrc q4 = yrc.q(-4, 34);
                q4.v = 1;
                arrayList.add(q4);
                yrc q5 = yrc.q(-5, 34);
                q5.v = 1;
                arrayList.add(q5);
                yrc q6 = yrc.q(-6, 34);
                q6.v = 1;
                arrayList.add(q6);
                yrc q7 = yrc.q(-7, 34);
                q7.v = 1;
                arrayList.add(q7);
                yrc q8 = yrc.q(-8, 34);
                q8.v = 1;
                arrayList.add(q8);
                yrc q9 = yrc.q(-9, 34);
                q9.v = 1;
                arrayList.add(q9);
                yrc q10 = yrc.q(-10, 34);
                q10.v = 1;
                arrayList.add(q10);
                yrc q11 = yrc.q(-11, 34);
                q11.v = 1;
                arrayList.add(q11);
                yrc q12 = yrc.q(-12, 34);
                q12.v = 1;
                arrayList.add(q12);
                yrc q13 = yrc.q(-13, 34);
                q13.v = 1;
                arrayList.add(q13);
                yrc q14 = yrc.q(-14, 34);
                q14.v = 1;
                arrayList.add(q14);
                yrc q15 = yrc.q(-15, 34);
                q15.v = 1;
                arrayList.add(q15);
            }
        } else if (ot9Var.g > 0 && !arrayList3.isEmpty()) {
            if (this.U == null) {
                tj6 tj6Var = new tj6(getParentActivity(), null);
                this.U = tj6Var;
                f8c.X(tj6Var, d7c.u6, this.resourceProvider);
                f8c.G(this.U, d7c.Rc, this.resourceProvider);
                this.U.setTextSize(1, 14.0f);
                this.U.setGravity(17);
                this.U.setPadding(cn.M(48.0f), cn.M(20.0f), cn.M(48.0f), cn.M(20.0f));
            }
            this.U.setText(G0(false));
            arrayList.add(yrc.j(-16, this.U));
        }
        gt9 gt9Var = this.w;
        if (gt9Var != null) {
            gt9Var.setUnlisted(ot9Var.g > 0 ? G0(true) : null);
        }
        if (arrayList.isEmpty() && !ot9Var.z) {
            z = true;
        }
        I0(z);
    }

    public final int m0() {
        ot9 ot9Var = this.d;
        return ot9Var.q.hashCode() + ((ot9Var.p.hashCode() + ((ot9Var.o.hashCode() + ((ot9Var.j.size() + ((ot9Var.i.size() + (ot9Var.h.size() * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final ArrayList n0() {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        ArrayList arrayList2 = zfb.v(this.currentAccount, false).H;
        int size = arrayList2.size();
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
            if ((starGift instanceof TL_stars.TL_starGift) && (starGift.availability_resale > 0 || this.d.k(starGift.id))) {
                arrayList.add(starGift);
            }
        }
        Collections.sort(arrayList, new iv7((byte) 21));
        return arrayList;
    }

    public final boolean o0() {
        ot9 ot9Var = this.d;
        HashSet hashSet = new HashSet(ot9Var.b);
        ArrayList arrayList = new ArrayList();
        long j = this.b;
        if (j != 0) {
            arrayList.add(Long.valueOf(j));
        }
        return (hashSet.equals(new HashSet(arrayList)) && ot9Var.l.isEmpty() && ot9Var.m.isEmpty() && ot9Var.n.isEmpty()) ? false : true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        q65 q65Var = this.y;
        if (q65Var == null || !q65Var.m.hasFocus()) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        q65 q65Var2 = this.y;
        if (!q65Var2.m.hasFocus()) {
            return false;
        }
        cn.x1(q65Var2.m);
        q65Var2.g();
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().a(this, v28.E3);
        getNotificationCenter().a(this, v28.L3);
        zfb.v(this.currentAccount, false).m();
        zfb.v(this.currentAccount, true).m();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        this.d.i();
        i0();
        this.M = null;
        this.P = null;
        this.R = null;
        this.T = true;
        getNotificationCenter().n(this, v28.E3);
        getNotificationCenter().n(this, v28.L3);
        q65 q65Var = this.y;
        if (q65Var != null) {
            cn.r(q65Var.J);
        }
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        v3b v3bVar = this.simpleActionBar;
        if (v3bVar != null && v3bVar.getOccupyStatusBar()) {
            i2 = Math.max(i2, cn.m);
        }
        this.J = i2;
        this.K = Math.max(i4, cn.n);
        if (this.h == null) {
            return;
        }
        int M = cn.M(83.0f) + zi0.h(this.J);
        int i5 = -zi0.g(this.J);
        int i6 = -zi0.g(this.K);
        cn.z3(this.h, cn.M(8.67f), i5, cn.M(8.67f), i6);
        this.h.setPadding(0, (cn.M(10.0f) + M) - i5, 0, (cn.M(56.0f) + this.K) - i6);
        cn.z3(this.w, 0, M, 0, 0);
        cn.z3(this.r, 0, 0, 0, this.K);
        H0();
    }

    public final boolean p0() {
        int M0;
        ot9 ot9Var = this.d;
        return (ot9Var.z || ot9Var.A || !(this.h.getLayoutManager() instanceof bi6) || (M0 = ((bi6) this.h.getLayoutManager()).M0()) == -1 || M0 < ot9Var.e.size() - 1) ? false : true;
    }

    public final void q0(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, boolean z) {
        if (j == yuc.h(this.currentAccount).e()) {
            this.d.s(tL_starGiftUnique);
            b61 b0 = b61.b0(this);
            TLRPC.Document document = tL_starGiftUnique.getDocument();
            String M0 = uo6.M0(2131752830, null);
            StringBuilder sb = new StringBuilder();
            sb.append(tL_starGiftUnique.title);
            sb.append(" #");
            u51 O = b0.O(document, M0, uo6.a0(null, null, 2131752831, jz6.l(tL_starGiftUnique.num, ',', sb)));
            O.s = false;
            O.j();
            this.I.c(true);
            return;
        }
        Bundle bundle = new Bundle();
        if (j >= 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        zs9 zs9Var = new zs9(bundle, tL_starGiftUnique, j);
        dx5 dx5Var = this.parentLayout;
        if (dx5Var == null || !((ActionBarLayout) dx5Var).b) {
            presentFragment(zs9Var, true, z);
        } else {
            Dialog dialog = this.parentDialog;
            if ((dialog instanceof h01) && z) {
                ((h01) dialog).P0 = true;
            }
            finishFragment();
            e T = LaunchActivity.T();
            if (T != null) {
                T.presentFragment(zs9Var, false, z);
            }
        }
        cxc cxcVar = this.f;
        if (cxcVar != null) {
            cxcVar.a(Boolean.valueOf(z));
        }
    }

    public final void r0(HashSet hashSet) {
        ot9 ot9Var = this.d;
        if (hashSet.equals(new HashSet(ot9Var.b))) {
            return;
        }
        this.P = null;
        this.R = null;
        ArrayList n0 = n0();
        ArrayList arrayList = new ArrayList();
        int size = n0.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = n0.get(i2);
            i2++;
            TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
            if (hashSet.contains(Long.valueOf(starGift.id))) {
                arrayList.add(Long.valueOf(starGift.id));
            }
        }
        if (n0.size() > 1 && arrayList.size() == n0.size()) {
            arrayList.clear();
        }
        int f = cq7.w1(this.currentAccount).r4.x.f();
        if (arrayList.size() > f) {
            while (arrayList.size() > f) {
                pl4.v(1, arrayList);
            }
            b61.b0(this).Q(R.raw.chats_infotip, 36, uo6.H(',', "Gift2ResaleCollectionsLimit", f)).j();
        }
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            Long l = (Long) obj2;
            long longValue = l.longValue();
            if (!ot9Var.b.contains(l)) {
                this.y.x.F0(longValue);
            }
        }
        ot9Var.t(arrayList);
        J0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(yrc yrcVar) {
        Object obj = yrcVar.H;
        if (obj instanceof TL_stars.TL_starGiftUnique) {
            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj;
            ndb ndbVar = new ndb(getParentActivity(), this.currentAccount, this.a, this.resourceProvider, null);
            ndbVar.q2();
            ndbVar.g2 = this.e;
            ndbVar.Q2 = new us9(this);
            q65 q65Var = this.y;
            if (q65Var != null) {
                q65Var.i(q65Var.m.getText().toString().trim());
            }
            ndbVar.m2(tL_starGiftUnique.slug, tL_starGiftUnique, this.d);
            ndbVar.O2 = new us9(this);
            showDialog(ndbVar);
        }
    }

    public final void x0(int i) {
        boolean z = i == 2;
        g65 g65Var = new g65(getParentActivity(), i, uo6.M0(z ? 2131749331 : 2131749312, null), uo6.M0(z ? 2131749605 : 2131749602, null), z ? B0() : D0(), new va((byte) 6, this, z), this.resourceProvider);
        r47 r47Var = new r47((Object) this, z, (Object) g65Var, (byte) 18);
        r47Var.run();
        E0(g65Var, r47Var);
    }

    public final void y0() {
        g65 g65Var = new g65(getParentActivity(), 0, uo6.M0(2131749612, null), uo6.M0(2131745398, null), new HashSet(this.d.b), new vs9(this, (byte) 1), this.resourceProvider);
        int f = cq7.w1(this.currentAccount).r4.x.f();
        String H = uo6.H(',', "Gift2ResaleCollectionsLimit", f);
        g65Var.p1 = Math.max(1, f);
        g65Var.q1 = H;
        g65Var.F0(k0());
        E0(g65Var, new jg9(this, g65Var, (byte) 19));
    }

    public final void z0() {
        ot9 ot9Var = this.d;
        if (ot9Var.m()) {
            yw2.v(null, 2131749608, b61.b0(this), R.raw.info, 36);
            return;
        }
        long longValue = ((Long) ot9Var.b.get(0)).longValue();
        g65 g65Var = new g65(getParentActivity(), 1, uo6.M0(2131749314, null), uo6.M0(2131749603, null), C0(), new vs9(this, (byte) 0), this.resourceProvider);
        HashMap hashMap = new HashMap();
        boolean[] zArr = new boolean[1];
        ig9 ig9Var = new ig9((Object) this, (Object) hashMap, (Object) g65Var, (byte) 4);
        TLMethod_payments_getResaleStarGifts tLMethod_payments_getResaleStarGifts = new TLMethod_payments_getResaleStarGifts();
        tLMethod_payments_getResaleStarGifts.gift_id = longValue;
        tLMethod_payments_getResaleStarGifts.offset = "";
        tLMethod_payments_getResaleStarGifts.limit = 100;
        tLMethod_payments_getResaleStarGifts.sort_by_price = true;
        ot9Var.x(tLMethod_payments_getResaleStarGifts);
        this.O.add(Integer.valueOf(getConnectionsManager().sendRequest(tLMethod_payments_getResaleStarGifts, new vw0((Object) hashMap, (Object) zArr, (Object) g65Var, (Object) ig9Var, (byte) 18))));
        g65Var.o1 = new pr1(this, zArr, g65Var, longValue, hashMap, (byte) 1);
        ig9Var.run();
        E0(g65Var, ig9Var);
    }

    public zt9(long j, String str, long j2, z6c z6cVar) {
        super(null);
        this.L = new ys9(this);
        this.O = new ArrayList();
        this.a = j;
        this.c = str;
        this.b = j2;
        this.resourceProvider = z6cVar;
        ot9 ot9Var = new ot9(this.currentAccount, j2, new vs9(this, (byte) 2));
        this.d = ot9Var;
        ot9Var.q(false);
    }
}
