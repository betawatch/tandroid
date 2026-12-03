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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ze3 extends LinearLayout implements otb {
    public int E;
    public final mub a;
    public u86 b;
    public final cg2 c;
    public final k79 d;
    public final pqb e;
    public final pqb f;
    public int h;
    public final byte n;
    public byte r;
    public Boolean s;
    public vtb w;
    public boolean x;
    public eg0 y;

    /* JADX WARN: Multi-variable type inference failed */
    public ze3(Context context, e eVar, int i) {
        super(context);
        u86 u86Var;
        rtb rtbVar = null;
        this.b = null;
        this.h = -1;
        this.s = null;
        this.n = i;
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        addView(frameLayout, sye.c(-2.0f, -1));
        cg2 cg2Var = new cg2(eVar.getCurrentAccount(), 0L, null, (i == 0 || i == -1) ? 0 : 1);
        this.c = cg2Var;
        mub mubVar = new mub(getContext(), rtbVar, (byte) 5);
        this.a = mubVar;
        mubVar.setAdapter(cg2Var);
        mubVar.setSelectorDrawableColor(0);
        mubVar.setClipChildren(false);
        mubVar.setClipToPadding(false);
        mubVar.setHasFixedSize(true);
        mubVar.setItemAnimator(null);
        mubVar.setNestedScrollingEnabled(false);
        b();
        mubVar.setFocusable(false);
        mubVar.setPadding(ol.M(12.0f), 0, ol.M(12.0f), 0);
        mubVar.setOnItemClickListener(new l0(this, eVar, (byte) 11));
        kn4 kn4Var = new kn4(getContext(), null);
        kn4Var.setViewType(14);
        kn4Var.setVisibility(0);
        if (i == 0 || i == -1) {
            frameLayout.addView(kn4Var, sye.d(-1, 104.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
            frameLayout.addView(mubVar, sye.d(-1, 104.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
        } else {
            frameLayout.addView(kn4Var, sye.d(-1, 104.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
            frameLayout.addView(mubVar, sye.d(-1, -2.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
        }
        mubVar.setEmptyView(kn4Var);
        mubVar.X1 = true;
        mubVar.Y1 = false;
        if (i == 0) {
            k79 k79Var = new k79(R.raw.sun_outline, ol.M(28.0f), ol.M(28.0f), true, null);
            this.d = k79Var;
            k79Var.h = true;
            k79Var.a0 = true;
            k79Var.j();
            pqb pqbVar = new pqb(context);
            this.e = pqbVar;
            int i2 = wtb.i6;
            eg0 f0 = wtb.f0(wtb.w0(null, i2, false), 2, -1);
            qub M = uub.M(i2);
            pqbVar.setBackground(f0);
            uub.j(pqbVar, f0, null, M, null);
            addView(pqbVar, sye.c(-2.0f, -1));
            pqb pqbVar2 = new pqb(context);
            this.f = pqbVar2;
            pqbVar2.o(R.drawable.msg_colors, of6.M0(2131745206, null), false);
            addView(pqbVar2, sye.c(-2.0f, -1));
            pqbVar.setOnClickListener(new xe3(this, eVar, r9));
            k79Var.h = true;
            pqbVar2.setOnClickListener(new r91(eVar, (byte) 27));
            if (wtb.i1()) {
                pqbVar.p(of6.M0(2131745181, null), k79Var, true);
                pqbVar.x += 2;
            } else {
                k79Var.I(k79Var.e[0] - 1);
                pqbVar.p(of6.M0(2131745182, null), k79Var, true);
                pqbVar.x += 2;
            }
        }
        if (!gw6.d0(eVar.getCurrentAccount()).B0.isEmpty()) {
            ArrayList arrayList = new ArrayList(gw6.d0(eVar.getCurrentAccount()).B0);
            if (i == 0) {
                h14 h14Var = new h14(eVar.getCurrentAccount());
                h14Var.e = "🎨";
                h14Var.c = zub.d("🎨");
                h14Var.d = TLRPC.ChatTheme.ofEmoticon(h14Var.e);
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String string = sharedPreferences.getString("lastDayCustomTheme", null);
                int i3 = sharedPreferences.getInt("lastDayCustomThemeAccentId", -1);
                int i4 = 99;
                String str = "Blue";
                if (string == null || wtb.O0(string) == null) {
                    string = sharedPreferences.getString("lastDayTheme", "Blue");
                    vtb O0 = wtb.O0(string);
                    if (O0 == null) {
                        i3 = 99;
                        string = "Blue";
                    } else {
                        i3 = O0.Z;
                    }
                    sharedPreferences.edit().putString("lastDayCustomTheme", string).apply();
                } else if (i3 == -1) {
                    i3 = wtb.O0(string).g0;
                }
                if (i3 != -1) {
                    str = string;
                    i4 = i3;
                }
                String string2 = sharedPreferences.getString("lastDarkCustomTheme", null);
                int i5 = sharedPreferences.getInt("lastDarkCustomThemeAccentId", -1);
                String str2 = "Dark Blue";
                if (string2 == null || wtb.O0(string2) == null) {
                    string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                    vtb O02 = wtb.O0(string2);
                    if (O02 == null) {
                        i5 = 0;
                        string2 = "Dark Blue";
                    } else {
                        i5 = O02.Z;
                    }
                    sharedPreferences.edit().putString("lastDarkCustomTheme", string2).apply();
                } else if (i5 == -1) {
                    i5 = wtb.O0(str).g0;
                }
                if (i5 == -1) {
                    i5 = 0;
                } else {
                    str2 = string2;
                }
                g14 g14Var = new g14();
                g14Var.a = wtb.O0(str);
                g14Var.e = i4;
                h14Var.f.add(g14Var);
                h14Var.f.add(null);
                g14 g14Var2 = new g14();
                g14Var2.a = wtb.O0(str2);
                g14Var2.e = i5;
                h14Var.f.add(g14Var2);
                h14Var.f.add(null);
                h14Var.m(eVar.getCurrentAccount());
                dg2 dg2Var = new dg2(h14Var);
                dg2Var.c = wtb.i1() ? (byte) 0 : (byte) 2;
                arrayList.add(dg2Var);
            }
            cg2Var.d = arrayList;
            cg2Var.f();
        }
        a();
        c();
        updateColors();
        int i6 = this.h;
        if (i6 < 0 || (u86Var = this.b) == null) {
            return;
        }
        u86Var.g1(i6, ol.M(16.0f));
    }

    public final void a() {
        ArrayList arrayList;
        byte b;
        byte b2;
        this.w = wtb.I;
        this.x = wtb.i1();
        byte b3 = this.n;
        if (b3 == 0 || b3 == -1) {
            this.r = wtb.i1() ? (byte) 0 : (byte) 2;
        } else if (wtb.I.k().equals("Blue")) {
            this.r = (byte) 0;
        } else if (wtb.I.k().equals("Day")) {
            this.r = (byte) 1;
        } else if (wtb.I.k().equals("Night")) {
            this.r = (byte) 2;
        } else if (wtb.I.k().equals("Dark Blue")) {
            this.r = (byte) 3;
        } else {
            if (wtb.i1() && ((b2 = this.r) == 2 || b2 == 3)) {
                this.r = (byte) 0;
            }
            if (!wtb.i1() && ((b = this.r) == 0 || b == 1)) {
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
            mub mubVar = this.a;
            byte b = this.n;
            if (b != 0 && b != -1) {
                int i = z ? 3 : 9;
                u86 u86Var = this.b;
                if (u86Var instanceof l95) {
                    ((l95) u86Var).x1(i);
                } else {
                    mubVar.setHasFixedSize(false);
                    getContext();
                    l95 l95Var = new l95(i);
                    l95Var.O = new ye3((byte) 0);
                    this.b = l95Var;
                    mubVar.setLayoutManager(l95Var);
                }
            } else if (this.b == null) {
                getContext();
                u86 u86Var2 = new u86(0, false);
                this.b = u86Var2;
                mubVar.setLayoutManager(u86Var2);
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
            vtb i2 = ((dg2) cg2Var.d.get(i)).a.i(this.r);
            if (tL_theme != null) {
                if (wtb.I.a.equals(wtb.q0(tL_theme.settings.get(((g14) ((dg2) cg2Var.d.get(i)).a.f.get(this.r)).d)))) {
                    LongSparseArray longSparseArray = wtb.I.d0;
                    if (longSparseArray != null) {
                        utb utbVar = (utb) longSparseArray.get(tL_theme.id);
                        if (utbVar != null && utbVar.a == wtb.I.Z) {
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
                    if (wtb.I.a.equals(i2.k())) {
                        if (((g14) ((dg2) cg2Var.d.get(i)).a.f.get(this.r)).e == wtb.I.Z) {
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

    @Override // otb
    public final void updateColors() {
        vtb vtbVar;
        k79 k79Var;
        if (this.c != null && (vtbVar = this.w) != null && (vtbVar != wtb.I || this.x != wtb.i1())) {
            a();
            if (this.e != null && (k79Var = this.d) != null) {
                if (!k79Var.l0) {
                    this.d.I(wtb.i1() ? 0 : this.d.e[0] - 1);
                }
                this.e.p(of6.M0(wtb.i1() ? 2131745181 : 2131745182, null), this.d, true);
                this.e.x += 2;
            }
        }
        byte b = this.n;
        if (b == 0 || b == -1) {
            k79 k79Var2 = this.d;
            if (k79Var2 != null) {
                k79Var2.setColorFilter(new PorterDuffColorFilter(wtb.w0(null, wtb.q6, false), PorterDuff.Mode.SRC_IN));
            }
            pqb pqbVar = this.e;
            if (pqbVar != null) {
                wtb.F1(pqbVar.getBackground(), wtb.w0(null, wtb.i6, false), true);
                this.e.g(-1, wtb.q6);
            }
            if (this.f != null) {
                int w0 = wtb.w0(null, wtb.d6, false);
                int w02 = wtb.w0(null, wtb.i6, false);
                eg0 eg0Var = this.y;
                if (np8.A(eg0Var) && this.f.getBackground() == eg0Var && eg0Var.getNumberOfLayers() > 0 && (eg0Var.getDrawable(0) instanceof ColorDrawable)) {
                    ((ColorDrawable) eg0Var.getDrawable(0)).setColor(w0);
                    if (w02 != this.E) {
                        this.E = w02;
                        eg0Var.setColor(ColorStateList.valueOf(w02));
                    }
                } else {
                    pqb pqbVar2 = this.f;
                    eg0 g0 = wtb.g0(w0, w02);
                    this.y = g0;
                    pqbVar2.setBackground(g0);
                    this.E = w02;
                }
                pqb pqbVar3 = this.f;
                int i = wtb.q6;
                pqbVar3.g(i, i);
            }
        }
    }

    @Override // otb
    public final void addColorKeys(HashSet hashSet) {
    }
}
