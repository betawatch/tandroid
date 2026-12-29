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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class vf3 extends LinearLayout implements rle {
    public int H;
    public final ome a;
    public xb6 b;
    public final gg2 c;
    public final ic9 d;
    public final pie e;
    public final pie f;
    public int h;
    public final byte n;
    public byte r;
    public Boolean s;
    public xle w;
    public boolean x;
    public qw9 y;

    /* JADX WARN: Multi-variable type inference failed */
    public vf3(Context context, e eVar, int i) {
        super(context);
        xb6 xb6Var;
        ule uleVar = null;
        this.b = null;
        this.h = -1;
        this.s = null;
        this.n = i;
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        addView(frameLayout, euh.c(-2.0f, -1));
        gg2 gg2Var = new gg2(eVar.getCurrentAccount(), 0L, null, (i == 0 || i == -1) ? 0 : 1);
        this.c = gg2Var;
        ome omeVar = new ome(getContext(), uleVar, (byte) 5);
        this.a = omeVar;
        omeVar.setAdapter(gg2Var);
        omeVar.setSelectorDrawableColor(0);
        omeVar.setClipChildren(false);
        omeVar.setClipToPadding(false);
        omeVar.setHasFixedSize(true);
        omeVar.setItemAnimator(null);
        omeVar.setNestedScrollingEnabled(false);
        b();
        omeVar.setFocusable(false);
        omeVar.setPadding(nm.M(12.0f), 0, nm.M(12.0f), 0);
        omeVar.setOnItemClickListener(new k0(this, eVar, (byte) 11));
        lp4 lp4Var = new lp4(getContext(), null);
        lp4Var.setViewType(14);
        lp4Var.setVisibility(0);
        if (i == 0 || i == -1) {
            frameLayout.addView(lp4Var, euh.d(-1, 104.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
            frameLayout.addView(omeVar, euh.d(-1, 104.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
        } else {
            frameLayout.addView(lp4Var, euh.d(-1, 104.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
            frameLayout.addView(omeVar, euh.d(-1, -2.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
        }
        omeVar.setEmptyView(lp4Var);
        omeVar.a2 = true;
        omeVar.b2 = false;
        if (i == 0) {
            ic9 ic9Var = new ic9(R.raw.sun_outline, nm.M(28.0f), nm.M(28.0f), true, null);
            this.d = ic9Var;
            ic9Var.h = true;
            ic9Var.d0 = true;
            ic9Var.j();
            pie pieVar = new pie(context);
            this.e = pieVar;
            int i2 = yle.c6;
            qw9 d0 = yle.d0(yle.v0(null, i2, false), 2, -1);
            wme M = ane.M(i2);
            pieVar.setBackground(d0);
            ane.j(pieVar, d0, null, M, null);
            addView(pieVar, euh.c(-2.0f, -1));
            pie pieVar2 = new pie(context);
            this.f = pieVar2;
            pieVar2.o(R.drawable.msg_colors, fj6.M0(2131745014, null), false);
            addView(pieVar2, euh.c(-2.0f, -1));
            pieVar.setOnClickListener(new tf3(this, eVar, r9));
            ic9Var.h = true;
            pieVar2.setOnClickListener(new p81(eVar, (byte) 29));
            if (yle.j1()) {
                pieVar.p(fj6.M0(2131744989, null), ic9Var, true);
                pieVar.y += 2;
            } else {
                ic9Var.I(ic9Var.e[0] - 1);
                pieVar.p(fj6.M0(2131744990, null), ic9Var, true);
                pieVar.y += 2;
            }
        }
        if (!zz6.e0(eVar.getCurrentAccount()).E0.isEmpty()) {
            ArrayList arrayList = new ArrayList(zz6.e0(eVar.getCurrentAccount()).E0);
            if (i == 0) {
                y24 y24Var = new y24(eVar.getCurrentAccount());
                y24Var.e = "🎨";
                y24Var.c = fne.d("🎨");
                y24Var.d = b3i.a(y24Var.e);
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String string = sharedPreferences.getString("lastDayCustomTheme", null);
                int i3 = sharedPreferences.getInt("lastDayCustomThemeAccentId", -1);
                int i4 = 99;
                String str = "Blue";
                if (string == null || yle.Q0(string) == null) {
                    string = sharedPreferences.getString("lastDayTheme", "Blue");
                    xle Q0 = yle.Q0(string);
                    if (Q0 == null) {
                        i3 = 99;
                        string = "Blue";
                    } else {
                        i3 = Q0.c0;
                    }
                    sharedPreferences.edit().putString("lastDayCustomTheme", string).apply();
                } else if (i3 == -1) {
                    i3 = yle.Q0(string).j0;
                }
                if (i3 != -1) {
                    str = string;
                    i4 = i3;
                }
                String string2 = sharedPreferences.getString("lastDarkCustomTheme", null);
                int i5 = sharedPreferences.getInt("lastDarkCustomThemeAccentId", -1);
                String str2 = "Dark Blue";
                if (string2 == null || yle.Q0(string2) == null) {
                    string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                    xle Q02 = yle.Q0(string2);
                    if (Q02 == null) {
                        i5 = 0;
                        string2 = "Dark Blue";
                    } else {
                        i5 = Q02.c0;
                    }
                    sharedPreferences.edit().putString("lastDarkCustomTheme", string2).apply();
                } else if (i5 == -1) {
                    i5 = yle.Q0(str).j0;
                }
                if (i5 == -1) {
                    i5 = 0;
                } else {
                    str2 = string2;
                }
                x24 x24Var = new x24();
                x24Var.a = yle.Q0(str);
                x24Var.e = i4;
                y24Var.f.add(x24Var);
                y24Var.f.add(null);
                x24 x24Var2 = new x24();
                x24Var2.a = yle.Q0(str2);
                x24Var2.e = i5;
                y24Var.f.add(x24Var2);
                y24Var.f.add(null);
                y24Var.n(eVar.getCurrentAccount());
                hg2 hg2Var = new hg2(y24Var);
                hg2Var.c = yle.j1() ? (byte) 0 : (byte) 2;
                arrayList.add(hg2Var);
            }
            gg2Var.d = arrayList;
            gg2Var.f();
        }
        a();
        c();
        updateColors();
        int i6 = this.h;
        if (i6 < 0 || (xb6Var = this.b) == null) {
            return;
        }
        xb6Var.g1(i6, nm.M(16.0f));
    }

    public final void a() {
        ArrayList arrayList;
        byte b;
        byte b2;
        this.w = yle.I;
        this.x = yle.j1();
        byte b3 = this.n;
        if (b3 == 0 || b3 == -1) {
            this.r = yle.j1() ? (byte) 0 : (byte) 2;
        } else if (yle.I.k().equals("Blue")) {
            this.r = (byte) 0;
        } else if (yle.I.k().equals("Day")) {
            this.r = (byte) 1;
        } else if (yle.I.k().equals("Night")) {
            this.r = (byte) 2;
        } else if (yle.I.k().equals("Dark Blue")) {
            this.r = (byte) 3;
        } else {
            if (yle.j1() && ((b2 = this.r) == 2 || b2 == 3)) {
                this.r = (byte) 0;
            }
            if (!yle.j1() && ((b = this.r) == 0 || b == 1)) {
                this.r = (byte) 2;
            }
        }
        gg2 gg2Var = this.c;
        if (gg2Var.d != null) {
            int i = 0;
            while (true) {
                int size = gg2Var.d.size();
                arrayList = gg2Var.d;
                if (i >= size) {
                    break;
                }
                ((hg2) arrayList.get(i)).c = this.r;
                i++;
            }
            gg2Var.m(0, arrayList.size());
        }
        c();
    }

    public final void b() {
        Point point = nm.q;
        boolean z = point.y > point.x;
        Boolean bool = this.s;
        if (bool == null || bool.booleanValue() != z) {
            ome omeVar = this.a;
            byte b = this.n;
            if (b != 0 && b != -1) {
                int i = z ? 3 : 9;
                xb6 xb6Var = this.b;
                if (xb6Var instanceof pd5) {
                    ((pd5) xb6Var).x1(i);
                } else {
                    omeVar.setHasFixedSize(false);
                    getContext();
                    pd5 pd5Var = new pd5(i);
                    pd5Var.O = new uf3((byte) 0);
                    this.b = pd5Var;
                    omeVar.setLayoutManager(pd5Var);
                }
            } else if (this.b == null) {
                getContext();
                xb6 xb6Var2 = new xb6(0, false);
                this.b = xb6Var2;
                omeVar.setLayoutManager(xb6Var2);
            }
            this.s = Boolean.valueOf(z);
        }
    }

    public final void c() {
        gg2 gg2Var = this.c;
        if (gg2Var.d == null) {
            return;
        }
        this.h = -1;
        int i = 0;
        while (true) {
            if (i >= gg2Var.d.size()) {
                break;
            }
            TLRPC.TL_theme tL_theme = ((x24) ((hg2) gg2Var.d.get(i)).a.f.get(this.r)).b;
            xle j = ((hg2) gg2Var.d.get(i)).a.j(this.r);
            if (tL_theme != null) {
                if (yle.I.a.equals(yle.p0(tL_theme.settings.get(((x24) ((hg2) gg2Var.d.get(i)).a.f.get(this.r)).d)))) {
                    LongSparseArray longSparseArray = yle.I.g0;
                    if (longSparseArray != null) {
                        wle wleVar = (wle) longSparseArray.get(tL_theme.id);
                        if (wleVar != null && wleVar.a == yle.I.c0) {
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
                    if (yle.I.a.equals(j.k())) {
                        if (((x24) ((hg2) gg2Var.d.get(i)).a.f.get(this.r)).e == yle.I.c0) {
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
            this.h = gg2Var.d.size() - 1;
        }
        int i2 = 0;
        while (i2 < gg2Var.d.size()) {
            ((hg2) gg2Var.d.get(i2)).d = i2 == this.h;
            i2++;
        }
        gg2Var.E(this.h);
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

    @Override // rle
    public final void updateColors() {
        xle xleVar;
        ic9 ic9Var;
        if (this.c != null && (xleVar = this.w) != null && (xleVar != yle.I || this.x != yle.j1())) {
            a();
            if (this.e != null && (ic9Var = this.d) != null) {
                if (!ic9Var.m0) {
                    this.d.I(yle.j1() ? 0 : this.d.e[0] - 1);
                }
                this.e.p(fj6.M0(yle.j1() ? 2131744989 : 2131744990, null), this.d, true);
                this.e.y += 2;
            }
        }
        byte b = this.n;
        if (b == 0 || b == -1) {
            ic9 ic9Var2 = this.d;
            if (ic9Var2 != null) {
                ic9Var2.setColorFilter(new PorterDuffColorFilter(yle.v0(null, yle.k6, false), PorterDuff.Mode.SRC_IN));
            }
            pie pieVar = this.e;
            if (pieVar != null) {
                yle.G1(pieVar.getBackground(), yle.v0(null, yle.c6, false), true);
                this.e.g(-1, yle.k6);
            }
            if (this.f != null) {
                int v0 = yle.v0(null, yle.X5, false);
                int v02 = yle.v0(null, yle.c6, false);
                qw9 qw9Var = this.y;
                if (nu8.B(qw9Var) && this.f.getBackground() == qw9Var && qw9Var.getNumberOfLayers() > 0 && (qw9Var.getDrawable(0) instanceof ColorDrawable)) {
                    ((ColorDrawable) qw9Var.getDrawable(0)).setColor(v0);
                    if (v02 != this.H) {
                        this.H = v02;
                        qw9Var.setColor(ColorStateList.valueOf(v02));
                    }
                } else {
                    pie pieVar2 = this.f;
                    qw9 e0 = yle.e0(v0, v02);
                    this.y = e0;
                    pieVar2.setBackground(e0);
                    this.H = v02;
                }
                pie pieVar3 = this.f;
                int i = yle.k6;
                pieVar3.g(i, i);
            }
        }
    }

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
    }
}
