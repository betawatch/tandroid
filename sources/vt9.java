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
import java.util.Locale;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class vt9 extends e implements m28 {
    public static final ArrayList V = new ArrayList();
    public float H;
    public gs4 I;
    public int J;
    public int K;
    public final ts9 L;
    public eg9 M;
    public int N;
    public TL_stars.StarGiftAttribute O;
    public long P;
    public sg8 Q;
    public Uri R;
    public boolean S;
    public boolean T;
    public nj6 U;
    public final long a;
    public final long b;
    public final String c;
    public final kt9 d;
    public boolean e;
    public ege f;
    public za h;
    public View n;
    public FrameLayout r;
    public vk2 s;
    public bt9 w;
    public boolean x;
    public m65 y;

    public vt9(int i, long j) {
        super(null);
        this.L = new ts9(this);
        setCurrentAccount(i);
        this.a = j;
        this.c = null;
        this.b = 0L;
        this.resourceProvider = null;
        kt9 kt9Var = new kt9(this.currentAccount, 0L, new os9(this, (byte) 0));
        this.d = kt9Var;
        kt9Var.b.clear();
        kt9Var.p();
        kt9Var.q(false);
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

    public static void v0(int i, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (TextUtils.isEmpty(tL_starGiftUnique.slug)) {
            return;
        }
        boolean p = w88.p(tL_starGiftUnique);
        ArrayList arrayList = V;
        ArrayList arrayList2 = new ArrayList(arrayList);
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            WeakReference weakReference = (WeakReference) obj;
            kt9 kt9Var = (kt9) weakReference.get();
            if (kt9Var == null) {
                arrayList.remove(weakReference);
            } else {
                ArrayList arrayList3 = kt9Var.e;
                if (kt9Var.a == i && (kt9Var.b.isEmpty() || kt9Var.k(tL_starGiftUnique.gift_id))) {
                    int i3 = 0;
                    while (true) {
                        if (i3 < arrayList3.size()) {
                            TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList3.get(i3);
                            if (!tL_starGiftUnique.slug.equals(tL_starGiftUnique2.slug)) {
                                i3++;
                            } else if (w88.p(tL_starGiftUnique2)) {
                                if (p) {
                                    arrayList3.set(i3, tL_starGiftUnique);
                                    ege egeVar = kt9Var.d;
                                    if (egeVar != null) {
                                        egeVar.a(Boolean.FALSE);
                                    }
                                } else {
                                    kt9Var.s(tL_starGiftUnique2);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public final HashSet A0() {
        HashSet hashSet = new HashSet();
        kt9 kt9Var = this.d;
        if (!kt9Var.m.isEmpty()) {
            ArrayList arrayList = kt9Var.i;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                if (!kt9Var.m.contains(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id))) {
                    hashSet.add(Long.valueOf(r4.backdrop_id));
                }
            }
        }
        return hashSet;
    }

    public final HashSet B0() {
        HashSet hashSet = new HashSet();
        kt9 kt9Var = this.d;
        if (!kt9Var.l.isEmpty()) {
            ArrayList arrayList = kt9Var.h;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj;
                TLRPC.Document document = stargiftattributemodel.document;
                if (document != null && !kt9Var.l.contains(Long.valueOf(document.id))) {
                    hashSet.add(Long.valueOf(stargiftattributemodel.document.id));
                }
            }
        }
        return hashSet;
    }

    public final HashSet C0() {
        HashSet hashSet = new HashSet();
        kt9 kt9Var = this.d;
        if (!kt9Var.n.isEmpty()) {
            ArrayList arrayList = kt9Var.j;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj;
                TLRPC.Document document = stargiftattributepattern.document;
                if (document != null && !kt9Var.n.contains(Long.valueOf(document.id))) {
                    hashSet.add(Long.valueOf(stargiftattributepattern.document.id));
                }
            }
        }
        return hashSet;
    }

    public final void D0(c65 c65Var, Runnable runnable) {
        j65 j65Var;
        this.N = m0();
        eg9 eg9Var = new eg9(c65Var, runnable, (byte) 19);
        this.M = eg9Var;
        m65 m65Var = this.y;
        eg9 eg9Var2 = new eg9(this, eg9Var, (byte) 20);
        e4f e4fVar = m65Var.G;
        m65Var.G = null;
        final dn4 dn4Var = new dn4(e4fVar, eg9Var2, (byte) 21);
        final byte b = 1;
        c65Var.T0 = true;
        final byte b2 = 0;
        c65Var.J0 = new DialogInterface.OnDismissListener() { // from class: g65
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                byte b3 = b2;
                dn4 dn4Var2 = dn4Var;
                switch (b3) {
                    case 0:
                        dn4Var2.run();
                        break;
                    default:
                        dn4Var2.run();
                        break;
                }
            }
        };
        if (m65Var.b.showDialog(c65Var, new DialogInterface.OnDismissListener() { // from class: g65
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                byte b3 = b;
                dn4 dn4Var2 = dn4Var;
                switch (b3) {
                    case 0:
                        dn4Var2.run();
                        break;
                    default:
                        dn4Var2.run();
                        break;
                }
            }
        }) == null) {
            if (this.M == eg9Var) {
                this.M = null;
            }
        } else {
            if (e4fVar == null || (j65Var = (j65) e4fVar.e) == null) {
                return;
            }
            j65Var.b(true);
        }
    }

    public final CharSequence E0(boolean z) {
        return TextUtils.concat(oo6.H(',', z ? "GiftUnlistedOnly" : "GiftUnlistedMore", this.d.g), " ", an.I2(an.m2(oo6.M0(2131749252, null), new e89(this, (byte) 23)), true));
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void F0() {
        float f;
        w65 w65Var;
        int i;
        ViewGroup.LayoutParams layoutParams;
        if (this.h == null || this.y == null) {
            return;
        }
        int h = (wi0.h(this.J) - this.J) - ((a.getCurrentActionBarHeight() - an.M(46.0f)) / 2);
        bo9 layoutManager = this.h.getLayoutManager();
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
            int round = Math.round(wi0.h(this.J) - max);
            this.y.h.setTranslationY(round - i3);
            int M = an.M(83.0f) + round;
            this.y.i.setTranslationY((an.M(7.0f) + M) - i3);
            m65 m65Var = this.y;
            int M2 = an.M(7.0f);
            w65Var = m65Var.i;
            if (w65Var.getVisibility() == 0) {
                float alpha = w65Var.getAlpha();
                float f3 = M2;
                float f4 = w65Var.s;
                if (f4 < 0.0f) {
                    f4 = w65Var.getHeight();
                }
                i2 = Math.round(((f3 + f4) - (m65Var.a << 1)) * alpha);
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
        int round2 = Math.round(wi0.h(this.J) - max2);
        this.y.h.setTranslationY(round2 - i32);
        int M3 = an.M(83.0f) + round2;
        this.y.i.setTranslationY((an.M(7.0f) + M3) - i32);
        m65 m65Var2 = this.y;
        int M22 = an.M(7.0f);
        w65Var = m65Var2.i;
        if (w65Var.getVisibility() == 0) {
        }
        i = M3 + i2;
        layoutParams = this.n.getLayoutParams();
        if (layoutParams.height == i) {
        }
    }

    public final void G0(boolean z) {
        bt9 bt9Var = this.w;
        if (bt9Var == null || this.x == z) {
            return;
        }
        this.x = z;
        bt9Var.setVisibility(0);
        this.w.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.95f).scaleY(z ? 1.0f : 0.95f).setInterpolator(c93.h).setDuration(320L).setListener(new f49((Object) this, (byte) 10)).start();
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
    public final void H0() {
        String str;
        HashSet B0;
        String str2;
        HashSet A0;
        kt9 kt9Var;
        String str3;
        HashSet C0;
        String str4;
        m65 m65Var;
        boolean z;
        o3b o3bVar = this.simpleActionBar;
        kt9 kt9Var2 = this.d;
        if (o3bVar != null) {
            int i = kt9Var2.f;
            if (i <= 0) {
                o3bVar.setSubtitle(kt9Var2.z ? null : oo6.M0(2131749873, null));
            } else {
                ArrayList arrayList = kt9Var2.b;
                ArrayList arrayList2 = tfb.v(this.currentAccount, false).H;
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
                this.simpleActionBar.setSubtitle(j > j2 ? oo6.a0(null, null, 2131749609, oo6.E(j2, ','), oo6.S(null, (int) Math.min(j, 2147483647L))) : oo6.a0(null, null, 2131749610, oo6.E(j2, ',')));
            }
        }
        vk2 vk2Var = this.s;
        if (vk2Var != null) {
            vk2Var.a(kt9Var2.o(), true);
        }
        m65 m65Var2 = this.y;
        if (m65Var2 == null) {
            return;
        }
        jt9 jt9Var = kt9Var2.r;
        int i3 = (jt9Var == jt9.b || jt9Var == jt9.c) ? R.drawable.mini_gift_sorting_price : jt9Var == jt9.e ? R.drawable.mini_gift_sorting_num : R.drawable.mini_gift_sorting_date;
        String M0 = oo6.M0(jt9Var.a, null);
        ((ImageView) m65Var2.r.c).setImageResource(i3);
        ((u65) m65Var2.r.d).setText(M0);
        ArrayList arrayList3 = kt9Var2.b;
        String M02 = oo6.M0(2131749894, null);
        int size2 = arrayList3.size();
        if (arrayList3.size() == 1) {
            long longValue = ((Long) arrayList3.get(0)).longValue();
            ArrayList arrayList4 = tfb.v(this.currentAccount, false).H;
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
            String d = m65.d(M02, size2, str, "Gift2ResaleFilterCollections");
            B0 = B0();
            if (B0.size() != 1) {
                long longValue2 = ((Long) B0.iterator().next()).longValue();
                ArrayList arrayList5 = kt9Var2.h;
                int size4 = arrayList5.size();
                int i5 = 0;
                str2 = null;
                while (i5 < size4) {
                    Object obj3 = arrayList5.get(i5);
                    i5++;
                    TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                    TLRPC.Document document = stargiftattributemodel.document;
                    kt9 kt9Var3 = kt9Var2;
                    if (document != null && document.id == longValue2) {
                        str2 = stargiftattributemodel.name;
                    }
                    kt9Var2 = kt9Var3;
                }
            } else {
                str2 = null;
            }
            kt9 kt9Var4 = kt9Var2;
            String d2 = m65.d(oo6.M0(2131749890, null), B0.size(), str2, "Gift2ResaleFilterModels");
            A0 = A0();
            if (A0.size() != 1) {
                long longValue3 = ((Long) A0.iterator().next()).longValue();
                kt9Var = kt9Var4;
                ArrayList arrayList6 = kt9Var.i;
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
                kt9Var = kt9Var4;
                str3 = null;
            }
            String d3 = m65.d(oo6.M0(2131749898, null), A0.size(), str3, "Gift2ResaleFilterBackdrops");
            C0 = C0();
            if (C0.size() != 1) {
                long longValue4 = ((Long) C0.iterator().next()).longValue();
                ArrayList arrayList7 = kt9Var.j;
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
            String d4 = m65.d(oo6.M0(2131749886, null), C0.size(), str4, "Gift2ResaleFilterSymbols");
            m65 m65Var3 = this.y;
            ((u65) m65Var3.s.d).setText(d);
            ((u65) m65Var3.t.d).setText(d2);
            ((u65) m65Var3.u.d).setText(d3);
            ((u65) m65Var3.v.d).setText(d4);
            m65Var = this.y;
            boolean m = kt9Var.m();
            z = !m;
            i65 i65Var = m65Var.h;
            if (m65Var.E != z) {
                m65Var.E = z;
                ValueAnimator valueAnimator = m65Var.F;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                float f = m65Var.w.b;
                float f2 = !m ? 1.0f : 0.0f;
                if (i65Var.isLaidOut() && i65Var.isAttachedToWindow()) {
                    m65Var.w.setVisibility(0);
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    m65Var.F = ofFloat;
                    ofFloat.addUpdateListener(new c12(m65Var, f, f2, (byte) 4));
                    ofFloat.addListener(new io4((Object) m65Var, (byte) 5));
                    ofFloat.setDuration(!m ? 300L : 180L);
                    ofFloat.setInterpolator(!m ? c93.h : c93.g);
                    ofFloat.start();
                } else {
                    m65Var.w.a(f2);
                    m65Var.w.setVisibility(!m ? 0 : 8);
                }
            }
            m65 m65Var4 = this.y;
            m65Var4.D = o0();
            m65Var4.l();
        }
        str = null;
        String d5 = m65.d(M02, size2, str, "Gift2ResaleFilterCollections");
        B0 = B0();
        if (B0.size() != 1) {
        }
        kt9 kt9Var42 = kt9Var2;
        String d22 = m65.d(oo6.M0(2131749890, null), B0.size(), str2, "Gift2ResaleFilterModels");
        A0 = A0();
        if (A0.size() != 1) {
        }
        String d32 = m65.d(oo6.M0(2131749898, null), A0.size(), str3, "Gift2ResaleFilterBackdrops");
        C0 = C0();
        if (C0.size() != 1) {
        }
        String d42 = m65.d(oo6.M0(2131749886, null), C0.size(), str4, "Gift2ResaleFilterSymbols");
        m65 m65Var32 = this.y;
        ((u65) m65Var32.s.d).setText(d5);
        ((u65) m65Var32.t.d).setText(d22);
        ((u65) m65Var32.u.d).setText(d32);
        ((u65) m65Var32.v.d).setText(d42);
        m65Var = this.y;
        boolean m2 = kt9Var.m();
        z = !m2;
        i65 i65Var2 = m65Var.h;
        if (m65Var.E != z) {
        }
        m65 m65Var42 = this.y;
        m65Var42.D = o0();
        m65Var42.l();
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [ss9] */
    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setActionBarMenuOnItemClick(new t39(this, (byte) 8));
        this.simpleActionBar.setTitle(oo6.M0(2131742485, null));
        final byte b = 0;
        tfb.v(this.currentAccount, false).U();
        FrameLayout frameLayout = new FrameLayout(context);
        hrd.h(fqd.U6, getResourceProvider(), frameLayout);
        this.fragmentView = frameLayout;
        wi0 baseSimpleGlass = getBaseSimpleGlass();
        byte b2 = 10;
        za zaVar = new za((e) this, (e) this, (xfe) new hy8(this, b2), (cge) new rs9(this), (dge) new le8(this, (byte) 28), (byte) 4);
        this.h = zaVar;
        zaVar.j3.r = false;
        zaVar.setSpanCount(3);
        this.h.i(new qm3(b2));
        this.h.l(new nj7(this, (byte) 15));
        frameLayout.addView(this.h, hyg.e(-1, -1, q28.D1));
        bt9 bt9Var = new bt9(context, new View.OnClickListener(this) { // from class: ss9
            public final /* synthetic */ vt9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                vt9 vt9Var = this.b;
                switch (b3) {
                    case 0:
                        kt9 kt9Var = vt9Var.d;
                        if (vt9Var.o0() || !TextUtils.isEmpty(kt9Var.c)) {
                            kt9Var.j();
                        } else {
                            kt9Var.t = kt9Var.g();
                            kt9Var.u = kt9Var.h();
                            kt9Var.v = true;
                        }
                        vt9Var.j0();
                        break;
                    default:
                        kt9 kt9Var2 = vt9Var.d;
                        if (kt9Var2.o()) {
                            kt9Var2.u(true, true, true);
                        } else {
                            kt9Var2.u(true, false, false);
                        }
                        vt9Var.H0();
                        break;
                }
            }
        }, this.resourceProvider);
        this.w = bt9Var;
        this.x = false;
        bt9Var.setAlpha(0.0f);
        this.w.setScaleX(0.95f);
        this.w.setScaleY(0.95f);
        this.w.setVisibility(8);
        frameLayout.addView(this.w, hyg.e(-1, -1, q28.D1));
        kt9 kt9Var = this.d;
        final byte b3 = 1;
        if (kt9Var.e.isEmpty() && !kt9Var.z && kt9Var.A) {
            G0(true);
        }
        View view = new View(context);
        this.n = view;
        frameLayout.addView(view, hyg.e(-1, 0, 48));
        baseSimpleGlass.j(frameLayout, this.h, this.simpleActionBar, this.resourceProvider);
        this.simpleActionBar.setButtonsGlass(baseSimpleGlass.d);
        View view2 = this.n;
        view2.setBackground(baseSimpleGlass.b(view2));
        this.simpleActionBar.setBackground(null);
        m65 m65Var = new m65(this, baseSimpleGlass, this.resourceProvider, this.L);
        this.y = m65Var;
        this.simpleActionBar.addView(m65Var.g, hyg.e(-2, 58, 53));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setPadding(an.M(4.0f), 0, an.M(15.0f), 0);
        linearLayout.setOrientation(0);
        vk2 vk2Var = new vk2(24, this.resourceProvider, context);
        this.s = vk2Var;
        vk2Var.b(fqd.b7, fqd.d7, fqd.e7);
        vk2Var.setDrawUnchecked(true);
        vk2Var.a(kt9Var.o(), false);
        vk2Var.setDrawBackgroundAsArc(10);
        vk2Var.setTranslationX(an.M(4.0f));
        vk2Var.setScaleX(0.8f);
        vk2Var.setScaleY(0.8f);
        linearLayout.addView(vk2Var, hyg.r(26, 26, 16));
        TextView textView = new TextView(context);
        hrd.X(textView, fqd.A6, this.resourceProvider);
        rw2.q(14.0f, 1, 2131749299, textView, null);
        linearLayout.addView(textView, hyg.t(-2, -2, 16, 9, 0, 0, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.r = frameLayout2;
        frameLayout2.setPadding(an.M(8.0f), an.M(8.0f), an.M(8.0f), an.M(8.0f));
        View view3 = this.r;
        eo0 c = baseSimpleGlass.c.c(view3, null, false);
        c.q(d0g.m(this.resourceProvider));
        c.r(an.M(8.0f));
        c.s(an.M(20.0f));
        view3.setBackground(c);
        this.r.setOnClickListener(new View.OnClickListener(this) { // from class: ss9
            public final /* synthetic */ vt9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                byte b32 = b3;
                vt9 vt9Var = this.b;
                switch (b32) {
                    case 0:
                        kt9 kt9Var2 = vt9Var.d;
                        if (vt9Var.o0() || !TextUtils.isEmpty(kt9Var2.c)) {
                            kt9Var2.j();
                        } else {
                            kt9Var2.t = kt9Var2.g();
                            kt9Var2.u = kt9Var2.h();
                            kt9Var2.v = true;
                        }
                        vt9Var.j0();
                        break;
                    default:
                        kt9 kt9Var22 = vt9Var.d;
                        if (kt9Var22.o()) {
                            kt9Var22.u(true, true, true);
                        } else {
                            kt9Var22.u(true, false, false);
                        }
                        vt9Var.H0();
                        break;
                }
            }
        });
        this.r.addView(linearLayout, hyg.c(-1.0f, -2));
        y4h.b(this.r, 0.04f, 1.5f);
        frameLayout.addView(this.r, hyg.e(-2, 56, 81));
        if (!kt9Var.g() || (!kt9Var.h() && !kt9Var.f())) {
            this.r.setVisibility(8);
        }
        int i = this.y.a;
        int M = an.M(7.0f) - i;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, an.M(83.0f) + (i << 1), 48);
        layoutParams.rightMargin = M;
        layoutParams.leftMargin = M;
        frameLayout.addView(this.y.h, layoutParams);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2, 48);
        layoutParams2.rightMargin = M;
        layoutParams2.leftMargin = M;
        frameLayout.addView(this.y.i, layoutParams2);
        gs4 gs4Var = new gs4(getParentActivity());
        this.I = gs4Var;
        frameLayout.addView(gs4Var, hyg.c(-1.0f, -1));
        onInsets(0, 0, 0, 0);
        H0();
        return frameLayout;
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = q28.L3;
        if (i == i3 && this.R != null && !tfb.v(this.currentAccount, false).H.isEmpty()) {
            Uri uri = this.R;
            this.R = null;
            h0(uri);
        }
        m65 m65Var = this.y;
        if (m65Var != null) {
            if (i == q28.E3) {
                m65Var.k();
            } else if (i == i3) {
                H0();
            }
        }
    }

    public final void h0(Uri uri) {
        HashSet t0 = t0(uri.getQueryParameter("collection"));
        if (!t0.isEmpty() && tfb.v(this.currentAccount, false).H.isEmpty()) {
            this.R = uri;
            return;
        }
        kt9 kt9Var = this.d;
        kt9Var.D = true;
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
            int f = wp7.w1(this.currentAccount).r4.x.f();
            while (arrayList.size() > f) {
                jl4.v(1, arrayList);
            }
            if (!arrayList.isEmpty()) {
                kt9Var.t(arrayList);
            }
        }
        String queryParameter = uri.getQueryParameter("sort");
        if ("date".equals(queryParameter)) {
            kt9Var.w(jt9.d);
        } else if ("price_asc".equals(queryParameter)) {
            kt9Var.w(jt9.b);
        } else if ("price_desc".equals(queryParameter)) {
            kt9Var.w(jt9.c);
        } else if ("number".equals(queryParameter)) {
            kt9Var.w(jt9.e);
        }
        String queryParameter2 = uri.getQueryParameter("currency");
        if ("stars".equals(queryParameter2)) {
            kt9Var.u(true, false, false);
        } else if ("all".equals(queryParameter2)) {
            kt9Var.u(true, true, true);
        }
        HashSet t02 = t0(uri.getQueryParameter("model"));
        HashSet t03 = t0(uri.getQueryParameter("backdrop"));
        HashSet t04 = t0(uri.getQueryParameter("symbol"));
        sg8 sg8Var = new sg8(t02, t03, t04, false, (byte) 4);
        if (!t02.isEmpty() || !t03.isEmpty() || !t04.isEmpty()) {
            this.Q = sg8Var;
        }
        kt9Var.D = false;
        if (kt9Var.E) {
            kt9Var.r();
        }
    }

    public final boolean i0(TL_stars.StarGiftAttribute starGiftAttribute) {
        boolean z;
        boolean z2;
        boolean z3 = starGiftAttribute instanceof TL_stars.starGiftAttributeModel;
        kt9 kt9Var = this.d;
        int i = 0;
        if (z3) {
            TLRPC.Document document = ((TL_stars.starGiftAttributeModel) starGiftAttribute).document;
            if (document != null) {
                ArrayList arrayList = kt9Var.h;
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
            ArrayList arrayList2 = kt9Var.h;
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                TLRPC.Document document3 = ((TL_stars.starGiftAttributeModel) obj2).document;
                if (document3 != null) {
                    long j = document3.id;
                    if (j != document.id) {
                        kt9Var.l.add(Long.valueOf(j));
                    }
                }
            }
        } else if (starGiftAttribute instanceof TL_stars.starGiftAttributeBackdrop) {
            int i3 = ((TL_stars.starGiftAttributeBackdrop) starGiftAttribute).backdrop_id;
            ArrayList arrayList3 = kt9Var.i;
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
            ArrayList arrayList4 = kt9Var.i;
            int size4 = arrayList4.size();
            while (i < size4) {
                Object obj4 = arrayList4.get(i);
                i++;
                int i5 = ((TL_stars.starGiftAttributeBackdrop) obj4).backdrop_id;
                if (i5 != i3) {
                    kt9Var.m.add(Integer.valueOf(i5));
                }
            }
        } else {
            if (!(starGiftAttribute instanceof TL_stars.starGiftAttributePattern)) {
                return false;
            }
            TLRPC.Document document4 = ((TL_stars.starGiftAttributePattern) starGiftAttribute).document;
            if (document4 != null) {
                ArrayList arrayList5 = kt9Var.j;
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
            ArrayList arrayList6 = kt9Var.j;
            int size6 = arrayList6.size();
            while (i < size6) {
                Object obj6 = arrayList6.get(i);
                i++;
                TLRPC.Document document6 = ((TL_stars.starGiftAttributePattern) obj6).document;
                if (document6 != null) {
                    long j2 = document6.id;
                    if (j2 != document4.id) {
                        kt9Var.n.add(Long.valueOf(j2));
                    }
                }
            }
        }
        kt9Var.r();
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return (getLastStoryViewer() == null || getLastStoryViewer().K0) && fr2.h(getThemedColor(fqd.U6)) > 0.699999988079071d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        this.O = null;
        this.Q = null;
        m65 m65Var = this.y;
        if (m65Var != null) {
            m65Var.j();
        }
        kt9 kt9Var = this.d;
        kt9Var.l.clear();
        kt9Var.m.clear();
        kt9Var.n.clear();
        HashSet hashSet = new HashSet(kt9Var.b);
        ArrayList arrayList = new ArrayList();
        long j = this.b;
        if (j != 0) {
            arrayList.add(Long.valueOf(j));
        }
        boolean equals = hashSet.equals(new HashSet(arrayList));
        boolean isEmpty = TextUtils.isEmpty(kt9Var.c);
        kt9Var.v(null);
        if (!equals) {
            ArrayList arrayList2 = new ArrayList();
            if (j != 0) {
                arrayList2.add(Long.valueOf(j));
            }
            kt9Var.t(arrayList2);
        } else if (isEmpty) {
            kt9Var.r();
        }
        H0();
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
            y55 y55Var = new y55();
            y55Var.a = starGift.id;
            y55Var.b = starGift.title;
            y55Var.d = starGift;
            y55Var.e = starGift.getDocument();
            y55Var.c = (int) starGift.availability_resale;
            long j = starGift.resell_min_stars;
            double d = -1.0d;
            if (j > 0) {
                double c = hl.h(j, il.a).e(il.b).c();
                if (c > 0.0d) {
                    d = c;
                }
            }
            y55Var.i = d;
            y55Var.k = starGift.is_new;
            arrayList.add(y55Var);
        }
        return arrayList;
    }

    public final void l0(ArrayList arrayList) {
        kt9 kt9Var = this.d;
        ArrayList arrayList2 = kt9Var.e;
        ArrayList arrayList3 = kt9Var.e;
        int size = arrayList2.size();
        boolean z = false;
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(p85.i(0, (TL_stars.TL_starGiftUnique) obj, false, false, false, true, false));
        }
        if (kt9Var.z || !kt9Var.A) {
            zae q = zae.q(-1, 34);
            q.v = 1;
            arrayList.add(q);
            zae q2 = zae.q(-2, 34);
            q2.v = 1;
            arrayList.add(q2);
            zae q3 = zae.q(-3, 34);
            q3.v = 1;
            arrayList.add(q3);
            if (arrayList3.isEmpty()) {
                zae q4 = zae.q(-4, 34);
                q4.v = 1;
                arrayList.add(q4);
                zae q5 = zae.q(-5, 34);
                q5.v = 1;
                arrayList.add(q5);
                zae q6 = zae.q(-6, 34);
                q6.v = 1;
                arrayList.add(q6);
                zae q7 = zae.q(-7, 34);
                q7.v = 1;
                arrayList.add(q7);
                zae q8 = zae.q(-8, 34);
                q8.v = 1;
                arrayList.add(q8);
                zae q9 = zae.q(-9, 34);
                q9.v = 1;
                arrayList.add(q9);
                zae q10 = zae.q(-10, 34);
                q10.v = 1;
                arrayList.add(q10);
                zae q11 = zae.q(-11, 34);
                q11.v = 1;
                arrayList.add(q11);
                zae q12 = zae.q(-12, 34);
                q12.v = 1;
                arrayList.add(q12);
                zae q13 = zae.q(-13, 34);
                q13.v = 1;
                arrayList.add(q13);
                zae q14 = zae.q(-14, 34);
                q14.v = 1;
                arrayList.add(q14);
                zae q15 = zae.q(-15, 34);
                q15.v = 1;
                arrayList.add(q15);
            }
        } else if (kt9Var.g > 0 && !arrayList3.isEmpty()) {
            if (this.U == null) {
                nj6 nj6Var = new nj6(getParentActivity(), null);
                this.U = nj6Var;
                hrd.X(nj6Var, fqd.u6, this.resourceProvider);
                hrd.G(this.U, fqd.Rc, this.resourceProvider);
                this.U.setTextSize(1, 14.0f);
                this.U.setGravity(17);
                this.U.setPadding(an.M(48.0f), an.M(20.0f), an.M(48.0f), an.M(20.0f));
            }
            this.U.setText(E0(false));
            arrayList.add(zae.j(-16, this.U));
        }
        bt9 bt9Var = this.w;
        if (bt9Var != null) {
            bt9Var.setUnlisted(kt9Var.g > 0 ? E0(true) : null);
        }
        if (arrayList.isEmpty() && !kt9Var.z) {
            z = true;
        }
        G0(z);
    }

    public final int m0() {
        kt9 kt9Var = this.d;
        return kt9Var.q.hashCode() + ((kt9Var.p.hashCode() + ((kt9Var.o.hashCode() + ((kt9Var.j.size() + ((kt9Var.i.size() + (kt9Var.h.size() * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final ArrayList n0() {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        ArrayList arrayList2 = tfb.v(this.currentAccount, false).H;
        int size = arrayList2.size();
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
            if ((starGift instanceof TL_stars.TL_starGift) && (starGift.availability_resale > 0 || this.d.k(starGift.id))) {
                arrayList.add(starGift);
            }
        }
        Collections.sort(arrayList, new ev7((byte) 21));
        return arrayList;
    }

    public final boolean o0() {
        kt9 kt9Var = this.d;
        HashSet hashSet = new HashSet(kt9Var.b);
        ArrayList arrayList = new ArrayList();
        long j = this.b;
        if (j != 0) {
            arrayList.add(Long.valueOf(j));
        }
        return (hashSet.equals(new HashSet(arrayList)) && kt9Var.l.isEmpty() && kt9Var.m.isEmpty() && kt9Var.n.isEmpty()) ? false : true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        m65 m65Var = this.y;
        if (m65Var == null || !m65Var.m.hasFocus()) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        m65 m65Var2 = this.y;
        if (!m65Var2.m.hasFocus()) {
            return false;
        }
        an.x1(m65Var2.m);
        m65Var2.g();
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().a(this, q28.E3);
        getNotificationCenter().a(this, q28.L3);
        tfb.v(this.currentAccount, false).m();
        tfb.v(this.currentAccount, true).m();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        this.d.i();
        this.M = null;
        this.O = null;
        this.Q = null;
        this.S = true;
        getNotificationCenter().n(this, q28.E3);
        getNotificationCenter().n(this, q28.L3);
        m65 m65Var = this.y;
        if (m65Var != null) {
            an.r(m65Var.J);
        }
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        o3b o3bVar = this.simpleActionBar;
        if (o3bVar != null && o3bVar.getOccupyStatusBar()) {
            i2 = Math.max(i2, an.m);
        }
        this.J = i2;
        this.K = Math.max(i4, an.n);
        if (this.h == null) {
            return;
        }
        int M = an.M(83.0f) + wi0.h(this.J);
        int i5 = -wi0.g(this.J);
        int i6 = -wi0.g(this.K);
        an.A3(this.h, an.M(8.67f), i5, an.M(8.67f), i6);
        this.h.setPadding(0, (an.M(10.0f) + M) - i5, 0, (an.M(56.0f) + this.K) - i6);
        FrameLayout frameLayout = this.r;
        an.A3(this.w, 0, M, 0, this.K + (frameLayout != null && frameLayout.getVisibility() == 0 ? an.M(48.0f) : 0));
        an.A3(this.r, 0, 0, 0, this.K);
        F0();
    }

    public final boolean p0() {
        int M0;
        kt9 kt9Var = this.d;
        return (kt9Var.z || kt9Var.A || !(this.h.getLayoutManager() instanceof vh6) || (M0 = ((vh6) this.h.getLayoutManager()).M0()) == -1 || M0 < kt9Var.e.size() - 1) ? false : true;
    }

    public final void q0(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, boolean z) {
        if (j == aee.h(this.currentAccount).e()) {
            this.d.s(tL_starGiftUnique);
            w51 b0 = w51.b0(this);
            TLRPC.Document document = tL_starGiftUnique.getDocument();
            String M0 = oo6.M0(2131752830, null);
            StringBuilder sb = new StringBuilder();
            sb.append(tL_starGiftUnique.title);
            sb.append(" #");
            p51 O = b0.O(document, M0, oo6.a0(null, null, 2131752831, cz6.l(tL_starGiftUnique.num, ',', sb)));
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
        us9 us9Var = new us9(bundle, tL_starGiftUnique, j);
        ww5 ww5Var = this.parentLayout;
        if (ww5Var == null || !((ActionBarLayout) ww5Var).b) {
            presentFragment(us9Var, true, z);
        } else {
            Dialog dialog = this.parentDialog;
            if ((dialog instanceof d01) && z) {
                ((d01) dialog).P0 = true;
            }
            finishFragment();
            e T = LaunchActivity.T();
            if (T != null) {
                T.presentFragment(us9Var, false, z);
            }
        }
        ege egeVar = this.f;
        if (egeVar != null) {
            egeVar.a(Boolean.valueOf(z));
        }
    }

    public final void r0(HashSet hashSet) {
        kt9 kt9Var = this.d;
        if (hashSet.equals(new HashSet(kt9Var.b))) {
            return;
        }
        this.O = null;
        this.Q = null;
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
        int f = wp7.w1(this.currentAccount).r4.x.f();
        if (arrayList.size() > f) {
            while (arrayList.size() > f) {
                jl4.v(1, arrayList);
            }
            w51.b0(this).Q(R.raw.chats_infotip, 36, oo6.H(',', "Gift2ResaleCollectionsLimit", f)).j();
        }
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            Long l = (Long) obj2;
            long longValue = l.longValue();
            if (!kt9Var.b.contains(l)) {
                this.y.x.a(longValue);
            }
        }
        kt9Var.t(arrayList);
        H0();
    }

    public final void u0(zae zaeVar) {
        Object obj = zaeVar.H;
        if (obj instanceof TL_stars.TL_starGiftUnique) {
            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj;
            hdb hdbVar = new hdb(getParentActivity(), this.currentAccount, this.a, this.resourceProvider, null);
            hdbVar.q2();
            hdbVar.g2 = this.e;
            hdbVar.Q2 = new rs9(this);
            m65 m65Var = this.y;
            if (m65Var != null) {
                m65Var.i(m65Var.m.getText().toString().trim());
            }
            hdbVar.m2(tL_starGiftUnique.slug, tL_starGiftUnique, this.d);
            hdbVar.O2 = new rs9(this);
            showDialog(hdbVar);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void w0(int i) {
        boolean z = i == 2;
        c65 c65Var = new c65(getParentActivity(), i, oo6.M0(z ? 2131749331 : 2131749312, null), oo6.M0(z ? 2131749605 : 2131749602, null), z ? A0() : C0(), new va((byte) 6, this, z), this.resourceProvider);
        k47 k47Var = new k47((Object) this, z, (Object) c65Var, (byte) 18);
        k47Var.run();
        D0(c65Var, k47Var);
    }

    public final void x0() {
        c65 c65Var = new c65(getParentActivity(), 0, oo6.M0(2131749612, null), oo6.M0(2131745398, null), new HashSet(this.d.b), new os9(this, (byte) 2), this.resourceProvider);
        int f = wp7.w1(this.currentAccount).r4.x.f();
        String H = oo6.H(',', "Gift2ResaleCollectionsLimit", f);
        c65Var.o1 = Math.max(1, f);
        c65Var.p1 = H;
        c65Var.D0(k0());
        D0(c65Var, new ps9(this, c65Var, (byte) 1));
    }

    public final void y0() {
        kt9 kt9Var = this.d;
        if (kt9Var.m()) {
            rw2.v(null, 2131749608, w51.b0(this), R.raw.info, 36);
            return;
        }
        ((Long) kt9Var.b.get(0)).getClass();
        c65 c65Var = new c65(getParentActivity(), 1, oo6.M0(2131749314, null), oo6.M0(2131749603, null), B0(), new os9(this, (byte) 1), this.resourceProvider);
        ps9 ps9Var = new ps9(this, c65Var, (byte) 0);
        ps9Var.run();
        D0(c65Var, ps9Var);
    }

    public final void z0() {
        if (getParentActivity() == null) {
            return;
        }
        m65 m65Var = this.y;
        if (m65Var != null) {
            m65Var.i(m65Var.m.getText().toString().trim());
        }
        new wce(getParentActivity(), this.currentAccount, this.a, this.d, this.resourceProvider).show();
    }

    public vt9(long j, String str, long j2, bqd bqdVar) {
        super(null);
        this.L = new ts9(this);
        this.a = j;
        this.c = str;
        this.b = j2;
        this.resourceProvider = bqdVar;
        kt9 kt9Var = new kt9(this.currentAccount, j2, new os9(this, (byte) 0));
        this.d = kt9Var;
        kt9Var.q(false);
    }
}
