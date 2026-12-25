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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class wi3 extends LinearLayout implements w6c {
    public int H;
    public final t7c a;
    public bi6 b;
    public final yi2 c;
    public final vi9 d;
    public final w3c e;
    public final w3c f;
    public int h;
    public final byte n;
    public byte r;
    public Boolean s;
    public c7c w;
    public boolean x;
    public k3a y;

    /* JADX WARN: Multi-variable type inference failed */
    public wi3(Context context, e eVar, int i) {
        super(context);
        bi6 bi6Var;
        z6c z6cVar = null;
        this.b = null;
        this.h = -1;
        this.s = null;
        this.n = i;
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        addView(frameLayout, eff.c(-2.0f, -1));
        yi2 yi2Var = new yi2(eVar.getCurrentAccount(), 0L, null, (i == 0 || i == -1) ? 0 : 1);
        this.c = yi2Var;
        t7c t7cVar = new t7c(getContext(), z6cVar, (byte) 5);
        this.a = t7cVar;
        t7cVar.setAdapter(yi2Var);
        t7cVar.setSelectorDrawableColor(0);
        t7cVar.setClipChildren(false);
        t7cVar.setClipToPadding(false);
        t7cVar.setHasFixedSize(true);
        t7cVar.setItemAnimator(null);
        t7cVar.setNestedScrollingEnabled(false);
        b();
        t7cVar.setFocusable(false);
        t7cVar.setPadding(cn.M(12.0f), 0, cn.M(12.0f), 0);
        t7cVar.setOnItemClickListener(new k0(this, eVar, (byte) 11));
        nt4 nt4Var = new nt4(getContext(), null);
        nt4Var.setViewType(14);
        nt4Var.setVisibility(0);
        if (i == 0 || i == -1) {
            frameLayout.addView(nt4Var, eff.d(-1, 104.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
            frameLayout.addView(t7cVar, eff.d(-1, 104.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
        } else {
            frameLayout.addView(nt4Var, eff.d(-1, 104.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
            frameLayout.addView(t7cVar, eff.d(-1, -2.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
        }
        t7cVar.setEmptyView(nt4Var);
        t7cVar.a2 = true;
        t7cVar.b2 = false;
        if (i == 0) {
            vi9 vi9Var = new vi9(R.raw.sun_outline, cn.M(28.0f), cn.M(28.0f), true, null);
            this.d = vi9Var;
            vi9Var.h = true;
            vi9Var.d0 = true;
            vi9Var.j();
            w3c w3cVar = new w3c(context);
            this.e = w3cVar;
            int i2 = d7c.c6;
            k3a d0 = d7c.d0(d7c.v0(null, i2, false), 2, -1);
            b8c M = f8c.M(i2);
            w3cVar.setBackground(d0);
            f8c.j(w3cVar, d0, null, M, null);
            addView(w3cVar, eff.c(-2.0f, -1));
            w3c w3cVar2 = new w3c(context);
            this.f = w3cVar2;
            w3cVar2.o(R.drawable.msg_colors, uo6.M0(2131745047, null), false);
            addView(w3cVar2, eff.c(-2.0f, -1));
            w3cVar.setOnClickListener(new ui3(this, eVar, r9));
            vi9Var.h = true;
            w3cVar2.setOnClickListener(new x91(eVar, (byte) 29));
            if (d7c.j1()) {
                w3cVar.p(uo6.M0(2131745022, null), vi9Var, true);
                w3cVar.y += 2;
            } else {
                vi9Var.I(vi9Var.e[0] - 1);
                w3cVar.p(uo6.M0(2131745023, null), vi9Var, true);
                w3cVar.y += 2;
            }
        }
        if (!i57.e0(eVar.getCurrentAccount()).E0.isEmpty()) {
            ArrayList arrayList = new ArrayList(i57.e0(eVar.getCurrentAccount()).E0);
            if (i == 0) {
                f64 f64Var = new f64(eVar.getCurrentAccount());
                f64Var.e = "🎨";
                f64Var.c = k8c.d("🎨");
                f64Var.d = TLRPC.ChatTheme.ofEmoticon(f64Var.e);
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String string = sharedPreferences.getString("lastDayCustomTheme", null);
                int i3 = sharedPreferences.getInt("lastDayCustomThemeAccentId", -1);
                int i4 = 99;
                String str = "Blue";
                if (string == null || d7c.Q0(string) == null) {
                    string = sharedPreferences.getString("lastDayTheme", "Blue");
                    c7c Q0 = d7c.Q0(string);
                    if (Q0 == null) {
                        i3 = 99;
                        string = "Blue";
                    } else {
                        i3 = Q0.c0;
                    }
                    sharedPreferences.edit().putString("lastDayCustomTheme", string).apply();
                } else if (i3 == -1) {
                    i3 = d7c.Q0(string).j0;
                }
                if (i3 != -1) {
                    str = string;
                    i4 = i3;
                }
                String string2 = sharedPreferences.getString("lastDarkCustomTheme", null);
                int i5 = sharedPreferences.getInt("lastDarkCustomThemeAccentId", -1);
                String str2 = "Dark Blue";
                if (string2 == null || d7c.Q0(string2) == null) {
                    string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                    c7c Q02 = d7c.Q0(string2);
                    if (Q02 == null) {
                        i5 = 0;
                        string2 = "Dark Blue";
                    } else {
                        i5 = Q02.c0;
                    }
                    sharedPreferences.edit().putString("lastDarkCustomTheme", string2).apply();
                } else if (i5 == -1) {
                    i5 = d7c.Q0(str).j0;
                }
                if (i5 == -1) {
                    i5 = 0;
                } else {
                    str2 = string2;
                }
                e64 e64Var = new e64();
                e64Var.a = d7c.Q0(str);
                e64Var.e = i4;
                f64Var.f.add(e64Var);
                f64Var.f.add(null);
                e64 e64Var2 = new e64();
                e64Var2.a = d7c.Q0(str2);
                e64Var2.e = i5;
                f64Var.f.add(e64Var2);
                f64Var.f.add(null);
                f64Var.n(eVar.getCurrentAccount());
                zi2 zi2Var = new zi2(f64Var);
                zi2Var.c = d7c.j1() ? (byte) 0 : (byte) 2;
                arrayList.add(zi2Var);
            }
            yi2Var.d = arrayList;
            yi2Var.f();
        }
        a();
        c();
        updateColors();
        int i6 = this.h;
        if (i6 < 0 || (bi6Var = this.b) == null) {
            return;
        }
        bi6Var.g1(i6, cn.M(16.0f));
    }

    public final void a() {
        ArrayList arrayList;
        byte b;
        byte b2;
        this.w = d7c.I;
        this.x = d7c.j1();
        byte b3 = this.n;
        if (b3 == 0 || b3 == -1) {
            this.r = d7c.j1() ? (byte) 0 : (byte) 2;
        } else if (d7c.I.k().equals("Blue")) {
            this.r = (byte) 0;
        } else if (d7c.I.k().equals("Day")) {
            this.r = (byte) 1;
        } else if (d7c.I.k().equals("Night")) {
            this.r = (byte) 2;
        } else if (d7c.I.k().equals("Dark Blue")) {
            this.r = (byte) 3;
        } else {
            if (d7c.j1() && ((b2 = this.r) == 2 || b2 == 3)) {
                this.r = (byte) 0;
            }
            if (!d7c.j1() && ((b = this.r) == 0 || b == 1)) {
                this.r = (byte) 2;
            }
        }
        yi2 yi2Var = this.c;
        if (yi2Var.d != null) {
            int i = 0;
            while (true) {
                int size = yi2Var.d.size();
                arrayList = yi2Var.d;
                if (i >= size) {
                    break;
                }
                ((zi2) arrayList.get(i)).c = this.r;
                i++;
            }
            yi2Var.m(0, arrayList.size());
        }
        c();
    }

    public final void b() {
        Point point = cn.q;
        boolean z = point.y > point.x;
        Boolean bool = this.s;
        if (bool == null || bool.booleanValue() != z) {
            t7c t7cVar = this.a;
            byte b = this.n;
            if (b != 0 && b != -1) {
                int i = z ? 3 : 9;
                bi6 bi6Var = this.b;
                if (bi6Var instanceof wh5) {
                    ((wh5) bi6Var).x1(i);
                } else {
                    t7cVar.setHasFixedSize(false);
                    getContext();
                    wh5 wh5Var = new wh5(i);
                    wh5Var.O = new vi3((byte) 0);
                    this.b = wh5Var;
                    t7cVar.setLayoutManager(wh5Var);
                }
            } else if (this.b == null) {
                getContext();
                bi6 bi6Var2 = new bi6(0, false);
                this.b = bi6Var2;
                t7cVar.setLayoutManager(bi6Var2);
            }
            this.s = Boolean.valueOf(z);
        }
    }

    public final void c() {
        yi2 yi2Var = this.c;
        if (yi2Var.d == null) {
            return;
        }
        this.h = -1;
        int i = 0;
        while (true) {
            if (i >= yi2Var.d.size()) {
                break;
            }
            TLRPC.TL_theme tL_theme = ((e64) ((zi2) yi2Var.d.get(i)).a.f.get(this.r)).b;
            c7c j = ((zi2) yi2Var.d.get(i)).a.j(this.r);
            if (tL_theme != null) {
                if (d7c.I.a.equals(d7c.p0(tL_theme.settings.get(((e64) ((zi2) yi2Var.d.get(i)).a.f.get(this.r)).d)))) {
                    LongSparseArray longSparseArray = d7c.I.g0;
                    if (longSparseArray != null) {
                        b7c b7cVar = (b7c) longSparseArray.get(tL_theme.id);
                        if (b7cVar != null && b7cVar.a == d7c.I.c0) {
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
                if (j != null) {
                    if (d7c.I.a.equals(j.k())) {
                        if (((e64) ((zi2) yi2Var.d.get(i)).a.f.get(this.r)).e == d7c.I.c0) {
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
            this.h = yi2Var.d.size() - 1;
        }
        int i2 = 0;
        while (i2 < yi2Var.d.size()) {
            ((zi2) yi2Var.d.get(i2)).d = i2 == this.h;
            i2++;
        }
        yi2Var.E(this.h);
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

    @Override // w6c
    public final void updateColors() {
        c7c c7cVar;
        vi9 vi9Var;
        if (this.c != null && (c7cVar = this.w) != null && (c7cVar != d7c.I || this.x != d7c.j1())) {
            a();
            if (this.e != null && (vi9Var = this.d) != null) {
                if (!vi9Var.m0) {
                    this.d.I(d7c.j1() ? 0 : this.d.e[0] - 1);
                }
                this.e.p(uo6.M0(d7c.j1() ? 2131745022 : 2131745023, null), this.d, true);
                this.e.y += 2;
            }
        }
        byte b = this.n;
        if (b == 0 || b == -1) {
            vi9 vi9Var2 = this.d;
            if (vi9Var2 != null) {
                vi9Var2.setColorFilter(new PorterDuffColorFilter(d7c.v0(null, d7c.k6, false), PorterDuff.Mode.SRC_IN));
            }
            w3c w3cVar = this.e;
            if (w3cVar != null) {
                d7c.G1(w3cVar.getBackground(), d7c.v0(null, d7c.c6, false), true);
                this.e.g(-1, d7c.k6);
            }
            if (this.f != null) {
                int v0 = d7c.v0(null, d7c.X5, false);
                int v02 = d7c.v0(null, d7c.c6, false);
                k3a k3aVar = this.y;
                if (k09.B(k3aVar) && this.f.getBackground() == k3aVar && k3aVar.getNumberOfLayers() > 0 && (k3aVar.getDrawable(0) instanceof ColorDrawable)) {
                    ((ColorDrawable) k3aVar.getDrawable(0)).setColor(v0);
                    if (v02 != this.H) {
                        this.H = v02;
                        k3aVar.setColor(ColorStateList.valueOf(v02));
                    }
                } else {
                    w3c w3cVar2 = this.f;
                    k3a e0 = d7c.e0(v0, v02);
                    this.y = e0;
                    w3cVar2.setBackground(e0);
                    this.H = v02;
                }
                w3c w3cVar3 = this.f;
                int i = d7c.k6;
                w3cVar3.g(i, i);
            }
        }
    }

    @Override // w6c
    public final void addColorKeys(HashSet hashSet) {
    }
}
