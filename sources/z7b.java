// default package

import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.text.SpannableStringBuilder;
import android.text.style.ImageSpan;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class z7b extends yde {
    public LinearLayout H;
    public w7b e;
    public String[] f;
    public y7b h;
    public y7b[] n;
    public String[] r;
    public String s;
    public byte w;
    public final Runnable x;
    public boolean y;

    public z7b(String str) {
        this.n = new y7b[0];
        this.r = new String[0];
        this.x = new v7b(this, (byte) 0);
        this.s = str;
    }

    public static boolean m0(String str, ArrayList arrayList) {
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            String str2 = (String) obj;
            if (str2.equalsIgnoreCase(str) || tt3.i(str2, str)) {
                return true;
            }
        }
        return false;
    }

    @Override // yde, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        y7b y7bVar = new y7b(context, null, qo6.M0(2131744789, null), false, true);
        this.h = y7bVar;
        y7bVar.setOnClickListener(new x7b(this, (byte) 0));
        n0(context);
        this.fragmentView = super.createView(context);
        this.a.z1();
        this.a.setSectionsDrawBackground(true);
        DictationAsr.p(this.x);
        du3.k();
        o0();
        p0();
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final oo9 getListViewForSimpleGlass() {
        return this.a;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [krd, w7b] */
    @Override // org.telegram.ui.ActionBar.e
    public final krd getResourceProvider() {
        w7b w7bVar = this.e;
        if (w7bVar != null) {
            return w7bVar;
        }
        final krd resourceProvider = super.getResourceProvider();
        ?? r1 = new krd() { // from class: w7b
            @Override // krd
            public final boolean a() {
                return ord.I.o();
            }

            @Override // krd
            public final ColorFilter b() {
                return ord.p3;
            }

            @Override // krd
            public final Paint c(String str) {
                return ord.W0(str);
            }

            @Override // krd
            public final era d() {
                return ord.X;
            }

            @Override // krd
            public final boolean e() {
                return pxa.B0;
            }

            @Override // krd
            public final int f(int i) {
                return h(i);
            }

            @Override // krd
            public final boolean g() {
                return false;
            }

            @Override // krd
            public final Drawable getDrawable(String str) {
                return null;
            }

            @Override // krd
            public final int h(int i) {
                z7b z7bVar = z7b.this;
                boolean q0 = z7bVar.q0();
                krd krdVar = resourceProvider;
                return (q0 && i == ord.H6) ? ord.u0(ord.xi, krdVar) : (z7bVar.q0() && i == ord.F6) ? gr2.f(0.28f, ord.u0(ord.xi, krdVar), -1) : ord.u0(i, krdVar);
            }

            @Override // krd
            public final int j(int i) {
                return h(i);
            }

            @Override // krd
            public final void i(int i, int i2) {
            }
        };
        this.e = r1;
        return r1;
    }

    @Override // yde
    public final void h0(ArrayList arrayList, wde wdeVar) {
        LinearLayout linearLayout = this.H;
        int i = 0;
        byte b = 1;
        if (linearLayout == null) {
            linearLayout = new LinearLayout(getParentActivity());
            linearLayout.setOrientation(1);
            linearLayout.setPadding(an.M(21.0f), an.M(16.0f), an.M(21.0f), an.M(13.0f));
            FrameLayout l0 = l0(R.drawable.speech_row_lock, qo6.M0(2131744773, null), qo6.M0(2131744774, null));
            LinearLayout linearLayout2 = (LinearLayout) l0.getChildAt(1);
            TextView textView = new TextView(getParentActivity());
            textView.setTextSize(1, 14.0f);
            int i2 = ord.k6;
            int u0 = ord.u0(i2, getResourceProvider());
            textView.setTextColor(u0);
            SpannableStringBuilder append = new SpannableStringBuilder(qo6.M0(2131744767, null)).append((CharSequence) " >");
            hr2 hr2Var = new hr2(R.drawable.msg_arrowright, 0);
            hr2Var.a(i2);
            hr2Var.c(an.M(16.0f));
            hr2Var.I = an.M(10.0f);
            hr2Var.r = -an.M(4.5f);
            hr2Var.s = an.M(1.0f);
            append.setSpan(hr2Var, append.length() - 1, append.length(), 33);
            textView.setText(append);
            textView.setPadding(an.M(6.75f), an.M(3.0f), an.M(5.0f), an.M(3.0f));
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(-1);
            gradientDrawable.setCornerRadius(an.M(8.0f));
            textView.setBackground(new RippleDrawable(ColorStateList.valueOf(ord.q1(0.14f, u0)), null, gradientDrawable));
            textView.setOnClickListener(new x7b(this, b));
            linearLayout2.addView(textView, tzg.s(-2, -2, 3, -6.75f, -1.0f, 0.0f, 0.0f));
            linearLayout.addView(l0(R.drawable.speech_row_mic, qo6.M0(2131744754, null), qo6.M0(2131744775, null)));
            linearLayout.addView(l0(R.drawable.speech_row_captions, qo6.M0(2131744788, null), qo6.M0(2131744776, null)), tzg.k(0.0f, 16.0f, 0.0f, 0.0f, -1, -2));
            linearLayout.addView(l0, tzg.k(0.0f, 16.0f, 0.0f, 0.0f, -1, -2));
            linearLayout.setBackgroundColor(ord.u0(ord.X5, getResourceProvider()));
            this.H = linearLayout;
        }
        arrayList.add(lce.j(12, linearLayout));
        arrayList.add(lce.E(null));
        lce i3 = lce.i(6, qo6.M0(2131744762, null));
        i3.N(kq7.g1().getBoolean("asr_live_text", true));
        arrayList.add(i3);
        arrayList.add(lce.E(qo6.M0(2131744761, null)));
        boolean T = DictationAsr.T(this.currentAccount);
        wdeVar.V();
        arrayList.add(lce.u(3, qo6.M0(2131744731, null)));
        lce y = lce.y(10, qo6.M0(2131744729, null));
        y.N(T);
        arrayList.add(y);
        SpannableStringBuilder append2 = new SpannableStringBuilder(qo6.M0(2131744733, null)).append((CharSequence) "  *");
        y19 y19Var = a29.d().f;
        if (y19Var != null) {
            on onVar = new on(an.M(18.0f), an.M(18.0f), y19Var);
            onVar.setBounds(0, 0, an.M(18.0f), an.M(18.0f));
            append2.setSpan(new ImageSpan(onVar, 2), append2.length() - 1, append2.length(), 33);
        }
        lce y2 = lce.y(11, append2);
        y2.N(!T);
        arrayList.add(y2);
        wdeVar.U();
        arrayList.add(lce.E(qo6.M0(2131744730, null)));
        wdeVar.V();
        arrayList.add(lce.u(2, qo6.M0(2131744770, null)));
        y7b y7bVar = this.h;
        if (y7bVar != null) {
            arrayList.add(lce.j(1, y7bVar));
        }
        while (true) {
            y7b[] y7bVarArr = this.n;
            if (i >= y7bVarArr.length) {
                break;
            }
            y7b y7bVar2 = y7bVarArr[i];
            if (y7bVar2 != null) {
                arrayList.add(lce.j(i + 100, y7bVar2));
            }
            i++;
        }
        boolean z = a41.a;
        this.y = DictationAsr.s();
        y7b[] y7bVarArr2 = this.n;
        if (y7bVarArr2.length > 0 && y7bVarArr2[y7bVarArr2.length - 1] != null) {
            y7b y7bVar3 = y7bVarArr2[y7bVarArr2.length - 1];
            if (!y7bVar3.K) {
                y7bVar3.K = true;
                y7bVar3.requestLayout();
                y7bVar3.invalidate();
            }
        }
        if (this.y) {
            lce e = lce.e(4, qo6.M0(2131744787, null));
            e.s = true;
            arrayList.add(e);
        }
        lce e2 = lce.e(5, qo6.M0(2131744786, null));
        e2.s = true;
        arrayList.add(e2);
        wdeVar.U();
        arrayList.add(lce.E(null));
        lce i4 = lce.i(8, "Show Detected Languages");
        i4.N(DictationAsr.Y());
        arrayList.add(i4);
        arrayList.add(lce.E(null));
        lce i5 = lce.i(13, qo6.M0(2131744756, null));
        i5.N(DictationAsr.X());
        arrayList.add(i5);
        arrayList.add(lce.E(qo6.M0(2131744755, null)));
        r0();
    }

    @Override // yde
    public final CharSequence i0() {
        return qo6.M0(2131744757, null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // yde
    public final void j0(lce lceVar, View view) {
        boolean z;
        int i = lceVar.d;
        byte b = 1;
        if (i != 4) {
            if (i == 5) {
                LinkedHashSet linkedHashSet = tle.l;
                kq7.g1().edit().putInt("videoCaptionsEpoch", kq7.g1().getInt("videoCaptionsEpoch", 0) + 1).apply();
                jrb.M = null;
                jrb.N = null;
                tle.l.clear();
                nb2.d();
                int i2 = 0;
                while (i2 < 4) {
                    if (mfe.h(i2).o()) {
                        boolean z2 = i2 == this.currentAccount;
                        at7 b0 = at7.b0(i2);
                        b0.a.b(new vq7(b0, new va((byte) 7, this, z2), (byte) 3));
                    }
                    i2++;
                }
                return;
            }
            if (i == 6) {
                kq7.g1().edit().putBoolean("asr_live_text", !kq7.g1().getBoolean("asr_live_text", true)).apply();
            } else if (i == 8) {
                kq7.g1().edit().putBoolean("asr_show_detected", !DictationAsr.Y()).apply();
            } else if (i != 13) {
                if (i == 10) {
                    z = true;
                } else if (i != 11) {
                    return;
                } else {
                    z = false;
                }
                if (!z && !mfe.h(this.currentAccount).p()) {
                    q51 J = x51.b0(this).J(R.raw.star_premium_2, an.X2(qo6.M0(2131744732, null)), qo6.M0(2131743009, null), 2750, false, new v7b(this, b));
                    u41 u41Var = J.e;
                    if (u41Var instanceof x41) {
                        ((x41) u41Var).b.setMaxLines(5);
                    }
                    J.j();
                    return;
                }
                if (z == DictationAsr.T(this.currentAccount)) {
                    return;
                }
                if (mfe.h(this.currentAccount).p()) {
                    kq7.g1().edit().putBoolean("asr_local_premium", z).apply();
                }
                for (int i3 = 0; i3 < 4; i3++) {
                    if (mfe.h(i3).o()) {
                        e38.f(i3).k(e38.G1, new Object[0]);
                    }
                }
            } else {
                boolean X = DictationAsr.X();
                boolean z3 = !X;
                if (z3 != DictationAsr.X()) {
                    kq7.g1().edit().putBoolean("asr_paragraphs", z3).apply();
                    if (!X && DictationAsr.s()) {
                        DictationAsr.H(true);
                    }
                    if (X) {
                        for (ys3 ys3Var : DictationAsr.k0()) {
                            synchronized (ys3Var) {
                                DictationAsr.u0(ys3Var);
                            }
                        }
                    }
                }
            }
        } else {
            DictationAsr.A();
        }
        this.a.j3.O(true);
    }

    @Override // yde
    public final boolean k0(lce lceVar, View view) {
        return false;
    }

    public final FrameLayout l0(int i, String str, String str2) {
        Activity parentActivity = getParentActivity();
        FrameLayout frameLayout = new FrameLayout(parentActivity);
        ImageView imageView = new ImageView(parentActivity);
        imageView.setImageResource(i);
        int i2 = ord.A6;
        imageView.setColorFilter(new PorterDuffColorFilter(ord.u0(i2, getResourceProvider()), PorterDuff.Mode.SRC_IN));
        frameLayout.addView(imageView, tzg.d(26, 26.0f, 51, -1.0f, 5.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        linearLayout.setOrientation(1);
        TextView textView = new TextView(parentActivity);
        textView.setTypeface(an.o());
        textView.setTextSize(1, 15.0f);
        textView.setTextColor(ord.u0(i2, getResourceProvider()));
        textView.setText(str);
        linearLayout.addView(textView);
        pj6 pj6Var = new pj6(parentActivity, getResourceProvider());
        pj6Var.setTextSize(1, 14.0f);
        pj6Var.setTextColor(ord.u0(ord.v6, getResourceProvider()));
        pj6Var.setLineSpacing(an.M(1.5f), 1.0f);
        pj6Var.setText(str2);
        linearLayout.addView(pj6Var, tzg.k(0.0f, 2.0f, 0.0f, 0.0f, -1, -2));
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        frameLayout.setClipChildren(false);
        frameLayout.addView(linearLayout, tzg.d(-1, -2.0f, 48, 41.0f, 0.0f, 0.0f, 0.0f));
        return frameLayout;
    }

    public final void n0(Context context) {
        String[] c0 = DictationAsr.c0();
        this.f = c0;
        ArrayList arrayList = new ArrayList(c0.length);
        int i = this.currentAccount;
        HashMap hashMap = tt3.a;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        tt3.d(linkedHashMap, i);
        tt3.b(linkedHashMap);
        tt3.e(linkedHashMap);
        if (context != null) {
            tt3.c(linkedHashMap, context);
        }
        ArrayList arrayList2 = new ArrayList(linkedHashMap.values());
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            String str = (String) obj;
            int length = c0.length;
            int i3 = 0;
            while (true) {
                if (i3 < length) {
                    String str2 = c0[i3];
                    if (tt3.i(str2, str) && !m0(str2, arrayList)) {
                        arrayList.add(str2);
                        break;
                    }
                    i3++;
                }
            }
        }
        for (String str3 : c0) {
            if (!m0(str3, arrayList)) {
                arrayList.add(str3);
            }
        }
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        this.r = strArr;
        this.n = new y7b[strArr.length];
        HashSet hashSet = new HashSet();
        int i4 = 0;
        while (i4 < strArr.length) {
            boolean add = hashSet.add(DictationAsr.j0(strArr[i4]));
            boolean z = i4 < strArr.length - 1;
            String t = nt3.t(strArr[i4]);
            y7b[] y7bVarArr = this.n;
            String str4 = strArr[i4];
            Context context2 = context;
            y7b y7bVar = new y7b(context2, str4, t != null ? t : str4, add, z);
            y7bVarArr[i4] = y7bVar;
            y7bVar.z0 = new tja((Object) this, (Object) y7bVar, (byte) 26);
            y7bVar.A0 = new v7b(this, (byte) 2);
            y7bVar.setOnClickListener(new n69(this, y7bVar, (byte) 16));
            i4++;
            context = context2;
        }
    }

    public final void o0() {
        int i;
        int J1;
        if (this.s == null || this.a == null) {
            return;
        }
        int i2 = 0;
        while (true) {
            String[] strArr = this.r;
            if (i2 >= strArr.length) {
                i2 = -1;
                break;
            } else if (tt3.i(strArr[i2], this.s)) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 < 0 || (J1 = this.a.J1((i = i2 + 100))) < 0) {
            return;
        }
        this.s = null;
        boolean z = this.a.getLayoutManager() instanceof xh6;
        za zaVar = this.a;
        if (z) {
            ((xh6) zaVar.getLayoutManager()).g1(J1, an.M(120.0f));
        } else {
            zaVar.B0(J1);
        }
        an.i3(new xr7(this, i, (byte) 23), 200L);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        DictationAsr.t0(this.x);
        super.onFragmentDestroy();
    }

    public final void p0() {
        za zaVar;
        int J1;
        byte b = this.w;
        if (b == 0 || (zaVar = this.a) == null || (J1 = zaVar.J1(b)) < 0) {
            return;
        }
        this.w = (byte) 0;
        boolean z = this.a.getLayoutManager() instanceof xh6;
        za zaVar2 = this.a;
        if (z) {
            ((xh6) zaVar2.getLayoutManager()).g1(J1, an.M(120.0f));
        } else {
            zaVar2.B0(J1);
        }
        an.i3(new dz1(this, b, (byte) 6), 200L);
    }

    public final boolean q0() {
        return an.B(ord.u0(ord.X5, super.getResourceProvider())) < 0.5f;
    }

    public final void r0() {
        y7b y7bVar = this.h;
        if (y7bVar != null) {
            y7bVar.f();
        }
        for (y7b y7bVar2 : this.n) {
            if (y7bVar2 != null) {
                y7bVar2.f();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public z7b() {
        this.n = new y7b[0];
        this.r = new String[0];
        this.x = new v7b(this, (byte) 0);
    }
}
