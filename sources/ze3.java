// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ColorDrawable;
import android.util.LongSparseArray;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class ze3 extends LinearLayout implements ptb {
    public int E;
    public final nub a;
    public v86 b;
    public final cg2 c;
    public final l79 d;
    public final qqb e;
    public final qqb f;
    public int h;
    public final byte n;
    public byte r;
    public Boolean s;
    public wtb w;
    public boolean x;
    public eg0 y;

    /* JADX WARN: Multi-variable type inference failed */
    public ze3(Context context, e eVar, int i) {
        super(context);
        v86 v86Var;
        stb stbVar = null;
        this.b = null;
        this.h = -1;
        this.s = null;
        this.n = i;
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        addView(frameLayout, tye.c(-2.0f, -1));
        cg2 cg2Var = new cg2(eVar.getCurrentAccount(), 0L, null, (i == 0 || i == -1) ? 0 : 1);
        this.c = cg2Var;
        nub nubVar = new nub(getContext(), stbVar, (byte) 5);
        this.a = nubVar;
        nubVar.setAdapter(cg2Var);
        nubVar.setSelectorDrawableColor(0);
        nubVar.setClipChildren(false);
        nubVar.setClipToPadding(false);
        nubVar.setHasFixedSize(true);
        nubVar.setItemAnimator(null);
        nubVar.setNestedScrollingEnabled(false);
        b();
        nubVar.setFocusable(false);
        nubVar.setPadding(ol.M(12.0f), 0, ol.M(12.0f), 0);
        nubVar.setOnItemClickListener(new l0(this, eVar, (byte) 11));
        ln4 ln4Var = new ln4(getContext(), null);
        ln4Var.setViewType(14);
        ln4Var.setVisibility(0);
        if (i == 0 || i == -1) {
            frameLayout.addView(ln4Var, tye.d(-1, 104.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
            frameLayout.addView(nubVar, tye.d(-1, 104.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
        } else {
            frameLayout.addView(ln4Var, tye.d(-1, 104.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
            frameLayout.addView(nubVar, tye.d(-1, -2.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
        }
        nubVar.setEmptyView(ln4Var);
        nubVar.X1 = true;
        nubVar.Y1 = false;
        if (i == 0) {
            l79 l79Var = new l79(R.raw.sun_outline, ol.M(28.0f), ol.M(28.0f), true, null);
            this.d = l79Var;
            l79Var.h = true;
            l79Var.a0 = true;
            l79Var.j();
            qqb qqbVar = new qqb(context);
            this.e = qqbVar;
            int i2 = xtb.i6;
            eg0 f0 = xtb.f0(xtb.w0(null, i2, false), 2, -1);
            rub M = vub.M(i2);
            qqbVar.setBackground(f0);
            vub.j(qqbVar, f0, null, M, null);
            addView(qqbVar, tye.c(-2.0f, -1));
            qqb qqbVar2 = new qqb(context);
            this.f = qqbVar2;
            qqbVar2.o(R.drawable.msg_colors, pf6.M0(2131745206, null), false);
            addView(qqbVar2, tye.c(-2.0f, -1));
            qqbVar.setOnClickListener(new xe3(this, eVar, r9));
            l79Var.h = true;
            qqbVar2.setOnClickListener(new r91(eVar, (byte) 27));
            if (xtb.i1()) {
                qqbVar.p(pf6.M0(2131745181, null), l79Var, true);
                qqbVar.x += 2;
            } else {
                l79Var.H(l79Var.e[0] - 1);
                qqbVar.p(pf6.M0(2131745182, null), l79Var, true);
                qqbVar.x += 2;
            }
        }
        if (!hw6.d0(eVar.getCurrentAccount()).B0.isEmpty()) {
            ArrayList arrayList = new ArrayList(hw6.d0(eVar.getCurrentAccount()).B0);
            if (i == 0) {
                h14 h14Var = new h14(eVar.getCurrentAccount());
                h14Var.e = "🎨";
                h14Var.c = avb.d("🎨");
                h14Var.d = TLRPC.ChatTheme.ofEmoticon(h14Var.e);
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String string = sharedPreferences.getString("lastDayCustomTheme", null);
                int i3 = sharedPreferences.getInt("lastDayCustomThemeAccentId", -1);
                int i4 = 99;
                String str = "Blue";
                if (string == null || xtb.O0(string) == null) {
                    string = sharedPreferences.getString("lastDayTheme", "Blue");
                    wtb O0 = xtb.O0(string);
                    if (O0 == null) {
                        i3 = 99;
                        string = "Blue";
                    } else {
                        i3 = O0.Z;
                    }
                    sharedPreferences.edit().putString("lastDayCustomTheme", string).apply();
                } else if (i3 == -1) {
                    i3 = xtb.O0(string).g0;
                }
                if (i3 != -1) {
                    str = string;
                    i4 = i3;
                }
                String string2 = sharedPreferences.getString("lastDarkCustomTheme", null);
                int i5 = sharedPreferences.getInt("lastDarkCustomThemeAccentId", -1);
                String str2 = "Dark Blue";
                if (string2 == null || xtb.O0(string2) == null) {
                    string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                    wtb O02 = xtb.O0(string2);
                    if (O02 == null) {
                        i5 = 0;
                        string2 = "Dark Blue";
                    } else {
                        i5 = O02.Z;
                    }
                    sharedPreferences.edit().putString("lastDarkCustomTheme", string2).apply();
                } else if (i5 == -1) {
                    i5 = xtb.O0(str).g0;
                }
                if (i5 == -1) {
                    i5 = 0;
                } else {
                    str2 = string2;
                }
                g14 g14Var = new g14();
                g14Var.a = xtb.O0(str);
                g14Var.e = i4;
                h14Var.f.add(g14Var);
                h14Var.f.add(null);
                g14 g14Var2 = new g14();
                g14Var2.a = xtb.O0(str2);
                g14Var2.e = i5;
                h14Var.f.add(g14Var2);
                h14Var.f.add(null);
                h14Var.m(eVar.getCurrentAccount());
                dg2 dg2Var = new dg2(h14Var);
                dg2Var.c = xtb.i1() ? (byte) 0 : (byte) 2;
                arrayList.add(dg2Var);
            }
            cg2Var.d = arrayList;
            cg2Var.f();
        }
        a();
        c();
        updateColors();
        int i6 = this.h;
        if (i6 < 0 || (v86Var = this.b) == null) {
            return;
        }
        v86Var.g1(i6, ol.M(16.0f));
    }

    public final void a() {
        ArrayList arrayList;
        byte b;
        byte b2;
        this.w = xtb.I;
        this.x = xtb.i1();
        byte b3 = this.n;
        if (b3 == 0 || b3 == -1) {
            this.r = xtb.i1() ? (byte) 0 : (byte) 2;
        } else if (xtb.I.k().equals("Blue")) {
            this.r = (byte) 0;
        } else if (xtb.I.k().equals("Day")) {
            this.r = (byte) 1;
        } else if (xtb.I.k().equals("Night")) {
            this.r = (byte) 2;
        } else if (xtb.I.k().equals("Dark Blue")) {
            this.r = (byte) 3;
        } else {
            if (xtb.i1() && ((b2 = this.r) == 2 || b2 == 3)) {
                this.r = (byte) 0;
            }
            if (!xtb.i1() && ((b = this.r) == 0 || b == 1)) {
                this.r = (byte) 2;
            }
        }
        cg2 cg2Var = this.c;
        if (cg2Var.d != null) {
            int i = 0;
            while (true) {
                int size = cg2Var.d.size();
                arrayList = cg2Var.d;
                if (i >= size) {
                    break;
                }
                ((dg2) arrayList.get(i)).c = this.r;
                i++;
            }
            cg2Var.m(0, arrayList.size());
        }
        c();
    }

    public final void b() {
        Point point = ol.q;
        boolean z = point.y > point.x;
        Boolean bool = this.s;
        if (bool == null || bool.booleanValue() != z) {
            nub nubVar = this.a;
            byte b = this.n;
            if (b != 0 && b != -1) {
                int i = z ? 3 : 9;
                v86 v86Var = this.b;
                if (v86Var instanceof m95) {
                    ((m95) v86Var).x1(i);
                } else {
                    nubVar.setHasFixedSize(false);
                    getContext();
                    m95 m95Var = new m95(i);
                    m95Var.O = new ye3((byte) 0);
                    this.b = m95Var;
                    nubVar.setLayoutManager(m95Var);
                }
            } else if (this.b == null) {
                getContext();
                v86 v86Var2 = new v86(0, false);
                this.b = v86Var2;
                nubVar.setLayoutManager(v86Var2);
            }
            this.s = Boolean.valueOf(z);
        }
    }

    public final void c() {
        cg2 cg2Var = this.c;
        if (cg2Var.d == null) {
            return;
        }
        this.h = -1;
        int i = 0;
        while (true) {
            if (i >= cg2Var.d.size()) {
                break;
            }
            TLRPC.TL_theme tL_theme = ((g14) ((dg2) cg2Var.d.get(i)).a.f.get(this.r)).b;
            wtb i2 = ((dg2) cg2Var.d.get(i)).a.i(this.r);
            if (tL_theme != null) {
                if (xtb.I.a.equals(xtb.q0(tL_theme.settings.get(((g14) ((dg2) cg2Var.d.get(i)).a.f.get(this.r)).d)))) {
                    LongSparseArray longSparseArray = xtb.I.d0;
                    if (longSparseArray != null) {
                        vtb vtbVar = (vtb) longSparseArray.get(tL_theme.id);
                        if (vtbVar != null && vtbVar.a == xtb.I.Z) {
                            this.h = i;
                            break;
                        }
                    } else {
                        this.h = i;
                        break;
                    }
                } else {
                    continue;
                }
                i++;
            } else {
                if (i2 != null) {
                    if (xtb.I.a.equals(i2.k())) {
                        if (((g14) ((dg2) cg2Var.d.get(i)).a.f.get(this.r)).e == xtb.I.Z) {
                            this.h = i;
                            break;
                        }
                    } else {
                        continue;
                    }
                } else {
                    continue;
                }
                i++;
            }
        }
        if (this.h == -1 && this.n != 3) {
            this.h = cg2Var.d.size() - 1;
        }
        int i3 = 0;
        while (i3 < cg2Var.d.size()) {
            ((dg2) cg2Var.d.get(i3)).d = i3 == this.h;
            i3++;
        }
        cg2Var.E(this.h);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        b();
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        super.setBackgroundColor(i);
        updateColors();
    }

    @Override // ptb
    public final void updateColors() {
        wtb wtbVar;
        l79 l79Var;
        if (this.c != null && (wtbVar = this.w) != null && (wtbVar != xtb.I || this.x != xtb.i1())) {
            a();
            if (this.e != null && (l79Var = this.d) != null) {
                if (!l79Var.l0) {
                    this.d.H(xtb.i1() ? 0 : this.d.e[0] - 1);
                }
                this.e.p(pf6.M0(xtb.i1() ? 2131745181 : 2131745182, null), this.d, true);
                this.e.x += 2;
            }
        }
        byte b = this.n;
        if (b == 0 || b == -1) {
            l79 l79Var2 = this.d;
            if (l79Var2 != null) {
                l79Var2.setColorFilter(new PorterDuffColorFilter(xtb.w0(null, xtb.q6, false), PorterDuff.Mode.SRC_IN));
            }
            qqb qqbVar = this.e;
            if (qqbVar != null) {
                xtb.F1(qqbVar.getBackground(), xtb.w0(null, xtb.i6, false), true);
                this.e.g(-1, xtb.q6);
            }
            if (this.f != null) {
                int w0 = xtb.w0(null, xtb.d6, false);
                int w02 = xtb.w0(null, xtb.i6, false);
                eg0 eg0Var = this.y;
                if (op8.A(eg0Var) && this.f.getBackground() == eg0Var && eg0Var.getNumberOfLayers() > 0 && (eg0Var.getDrawable(0) instanceof ColorDrawable)) {
                    ((ColorDrawable) eg0Var.getDrawable(0)).setColor(w0);
                    if (w02 != this.E) {
                        this.E = w02;
                        eg0Var.setColor(ColorStateList.valueOf(w02));
                    }
                } else {
                    qqb qqbVar2 = this.f;
                    eg0 g0 = xtb.g0(w0, w02);
                    this.y = g0;
                    qqbVar2.setBackground(g0);
                    this.E = w02;
                }
                qqb qqbVar3 = this.f;
                int i = xtb.q6;
                qqbVar3.g(i, i);
            }
        }
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
    }
}
