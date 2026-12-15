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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class vf3 extends LinearLayout implements vxb {
    public int E;
    public final syb a;
    public nb6 b;
    public final tg2 c;
    public final db9 d;
    public final wub e;
    public final wub f;
    public int h;
    public final byte n;
    public byte r;
    public Boolean s;
    public byb w;
    public boolean x;
    public wv9 y;

    /* JADX WARN: Multi-variable type inference failed */
    public vf3(Context context, e eVar, int i) {
        super(context);
        nb6 nb6Var;
        yxb yxbVar = null;
        this.b = null;
        this.h = -1;
        this.s = null;
        this.n = i;
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        addView(frameLayout, h3f.c(-2.0f, -1));
        tg2 tg2Var = new tg2(eVar.getCurrentAccount(), 0L, null, (i == 0 || i == -1) ? 0 : 1);
        this.c = tg2Var;
        syb sybVar = new syb(getContext(), yxbVar, (byte) 5);
        this.a = sybVar;
        sybVar.setAdapter(tg2Var);
        sybVar.setSelectorDrawableColor(0);
        sybVar.setClipChildren(false);
        sybVar.setClipToPadding(false);
        sybVar.setHasFixedSize(true);
        sybVar.setItemAnimator(null);
        sybVar.setNestedScrollingEnabled(false);
        b();
        sybVar.setFocusable(false);
        sybVar.setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
        sybVar.setOnItemClickListener(new l0(this, eVar, (byte) 11));
        qo4 qo4Var = new qo4(getContext(), null);
        qo4Var.setViewType(14);
        qo4Var.setVisibility(0);
        if (i == 0 || i == -1) {
            frameLayout.addView(qo4Var, h3f.d(-1, 104.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
            frameLayout.addView(sybVar, h3f.d(-1, 104.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
        } else {
            frameLayout.addView(qo4Var, h3f.d(-1, 104.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
            frameLayout.addView(sybVar, h3f.d(-1, -2.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
        }
        sybVar.setEmptyView(qo4Var);
        sybVar.X1 = true;
        sybVar.Y1 = false;
        if (i == 0) {
            db9 db9Var = new db9(R.raw.sun_outline, bm.M(28.0f), bm.M(28.0f), true, null);
            this.d = db9Var;
            db9Var.h = true;
            db9Var.a0 = true;
            db9Var.j();
            wub wubVar = new wub(context);
            this.e = wubVar;
            int i2 = cyb.c6;
            wv9 c0 = cyb.c0(cyb.v0(null, i2, false), 2, -1);
            azb M = ezb.M(i2);
            wubVar.setBackground(c0);
            ezb.j(wubVar, c0, null, M, null);
            addView(wubVar, h3f.c(-2.0f, -1));
            wub wubVar2 = new wub(context);
            this.f = wubVar2;
            wubVar2.o(R.drawable.msg_colors, hi6.M0(2131745125, null), false);
            addView(wubVar2, h3f.c(-2.0f, -1));
            wubVar.setOnClickListener(new tf3(this, eVar, r9));
            db9Var.h = true;
            wubVar2.setOnClickListener(new x81(eVar, (byte) 28));
            if (cyb.i1()) {
                wubVar.p(hi6.M0(2131745100, null), db9Var, true);
                wubVar.y += 2;
            } else {
                db9Var.I(db9Var.e[0] - 1);
                wubVar.p(hi6.M0(2131745101, null), db9Var, true);
                wubVar.y += 2;
            }
        }
        if (!py6.d0(eVar.getCurrentAccount()).B0.isEmpty()) {
            ArrayList arrayList = new ArrayList(py6.d0(eVar.getCurrentAccount()).B0);
            if (i == 0) {
                e24 e24Var = new e24(eVar.getCurrentAccount());
                e24Var.e = "🎨";
                e24Var.c = jzb.d("🎨");
                e24Var.d = TLRPC.ChatTheme.ofEmoticon(e24Var.e);
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String string = sharedPreferences.getString("lastDayCustomTheme", null);
                int i3 = sharedPreferences.getInt("lastDayCustomThemeAccentId", -1);
                int i4 = 99;
                String str = "Blue";
                if (string == null || cyb.O0(string) == null) {
                    string = sharedPreferences.getString("lastDayTheme", "Blue");
                    byb O0 = cyb.O0(string);
                    if (O0 == null) {
                        i3 = 99;
                        string = "Blue";
                    } else {
                        i3 = O0.Z;
                    }
                    sharedPreferences.edit().putString("lastDayCustomTheme", string).apply();
                } else if (i3 == -1) {
                    i3 = cyb.O0(string).g0;
                }
                if (i3 != -1) {
                    str = string;
                    i4 = i3;
                }
                String string2 = sharedPreferences.getString("lastDarkCustomTheme", null);
                int i5 = sharedPreferences.getInt("lastDarkCustomThemeAccentId", -1);
                String str2 = "Dark Blue";
                if (string2 == null || cyb.O0(string2) == null) {
                    string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                    byb O02 = cyb.O0(string2);
                    if (O02 == null) {
                        i5 = 0;
                        string2 = "Dark Blue";
                    } else {
                        i5 = O02.Z;
                    }
                    sharedPreferences.edit().putString("lastDarkCustomTheme", string2).apply();
                } else if (i5 == -1) {
                    i5 = cyb.O0(str).g0;
                }
                if (i5 == -1) {
                    i5 = 0;
                } else {
                    str2 = string2;
                }
                d24 d24Var = new d24();
                d24Var.a = cyb.O0(str);
                d24Var.e = i4;
                e24Var.f.add(d24Var);
                e24Var.f.add(null);
                d24 d24Var2 = new d24();
                d24Var2.a = cyb.O0(str2);
                d24Var2.e = i5;
                e24Var.f.add(d24Var2);
                e24Var.f.add(null);
                e24Var.m(eVar.getCurrentAccount());
                ug2 ug2Var = new ug2(e24Var);
                ug2Var.c = cyb.i1() ? (byte) 0 : (byte) 2;
                arrayList.add(ug2Var);
            }
            tg2Var.d = arrayList;
            tg2Var.f();
        }
        a();
        c();
        updateColors();
        int i6 = this.h;
        if (i6 < 0 || (nb6Var = this.b) == null) {
            return;
        }
        nb6Var.g1(i6, bm.M(16.0f));
    }

    public final void a() {
        ArrayList arrayList;
        byte b;
        byte b2;
        this.w = cyb.I;
        this.x = cyb.i1();
        byte b3 = this.n;
        if (b3 == 0 || b3 == -1) {
            this.r = cyb.i1() ? (byte) 0 : (byte) 2;
        } else if (cyb.I.k().equals("Blue")) {
            this.r = (byte) 0;
        } else if (cyb.I.k().equals("Day")) {
            this.r = (byte) 1;
        } else if (cyb.I.k().equals("Night")) {
            this.r = (byte) 2;
        } else if (cyb.I.k().equals("Dark Blue")) {
            this.r = (byte) 3;
        } else {
            if (cyb.i1() && ((b2 = this.r) == 2 || b2 == 3)) {
                this.r = (byte) 0;
            }
            if (!cyb.i1() && ((b = this.r) == 0 || b == 1)) {
                this.r = (byte) 2;
            }
        }
        tg2 tg2Var = this.c;
        if (tg2Var.d != null) {
            int i = 0;
            while (true) {
                int size = tg2Var.d.size();
                arrayList = tg2Var.d;
                if (i >= size) {
                    break;
                }
                ((ug2) arrayList.get(i)).c = this.r;
                i++;
            }
            tg2Var.m(0, arrayList.size());
        }
        c();
    }

    public final void b() {
        Point point = bm.q;
        boolean z = point.y > point.x;
        Boolean bool = this.s;
        if (bool == null || bool.booleanValue() != z) {
            syb sybVar = this.a;
            byte b = this.n;
            if (b != 0 && b != -1) {
                int i = z ? 3 : 9;
                nb6 nb6Var = this.b;
                if (nb6Var instanceof ac5) {
                    ((ac5) nb6Var).x1(i);
                } else {
                    sybVar.setHasFixedSize(false);
                    getContext();
                    ac5 ac5Var = new ac5(i);
                    ac5Var.O = new uf3((byte) 0);
                    this.b = ac5Var;
                    sybVar.setLayoutManager(ac5Var);
                }
            } else if (this.b == null) {
                getContext();
                nb6 nb6Var2 = new nb6(0, false);
                this.b = nb6Var2;
                sybVar.setLayoutManager(nb6Var2);
            }
            this.s = Boolean.valueOf(z);
        }
    }

    public final void c() {
        tg2 tg2Var = this.c;
        if (tg2Var.d == null) {
            return;
        }
        this.h = -1;
        int i = 0;
        while (true) {
            if (i >= tg2Var.d.size()) {
                break;
            }
            TLRPC.TL_theme tL_theme = ((d24) ((ug2) tg2Var.d.get(i)).a.f.get(this.r)).b;
            byb i2 = ((ug2) tg2Var.d.get(i)).a.i(this.r);
            if (tL_theme != null) {
                if (cyb.I.a.equals(cyb.o0(tL_theme.settings.get(((d24) ((ug2) tg2Var.d.get(i)).a.f.get(this.r)).d)))) {
                    LongSparseArray longSparseArray = cyb.I.d0;
                    if (longSparseArray != null) {
                        ayb aybVar = (ayb) longSparseArray.get(tL_theme.id);
                        if (aybVar != null && aybVar.a == cyb.I.Z) {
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
                    if (cyb.I.a.equals(i2.k())) {
                        if (((d24) ((ug2) tg2Var.d.get(i)).a.f.get(this.r)).e == cyb.I.Z) {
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
            this.h = tg2Var.d.size() - 1;
        }
        int i3 = 0;
        while (i3 < tg2Var.d.size()) {
            ((ug2) tg2Var.d.get(i3)).d = i3 == this.h;
            i3++;
        }
        tg2Var.E(this.h);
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

    @Override // vxb
    public final void updateColors() {
        byb bybVar;
        db9 db9Var;
        if (this.c != null && (bybVar = this.w) != null && (bybVar != cyb.I || this.x != cyb.i1())) {
            a();
            if (this.e != null && (db9Var = this.d) != null) {
                if (!db9Var.l0) {
                    this.d.I(cyb.i1() ? 0 : this.d.e[0] - 1);
                }
                this.e.p(hi6.M0(cyb.i1() ? 2131745100 : 2131745101, null), this.d, true);
                this.e.y += 2;
            }
        }
        byte b = this.n;
        if (b == 0 || b == -1) {
            db9 db9Var2 = this.d;
            if (db9Var2 != null) {
                db9Var2.setColorFilter(new PorterDuffColorFilter(cyb.v0(null, cyb.k6, false), PorterDuff.Mode.SRC_IN));
            }
            wub wubVar = this.e;
            if (wubVar != null) {
                cyb.F1(wubVar.getBackground(), cyb.v0(null, cyb.c6, false), true);
                this.e.g(-1, cyb.k6);
            }
            if (this.f != null) {
                int v0 = cyb.v0(null, cyb.X5, false);
                int v02 = cyb.v0(null, cyb.c6, false);
                wv9 wv9Var = this.y;
                if (ct8.B(wv9Var) && this.f.getBackground() == wv9Var && wv9Var.getNumberOfLayers() > 0 && (wv9Var.getDrawable(0) instanceof ColorDrawable)) {
                    ((ColorDrawable) wv9Var.getDrawable(0)).setColor(v0);
                    if (v02 != this.E) {
                        this.E = v02;
                        wv9Var.setColor(ColorStateList.valueOf(v02));
                    }
                } else {
                    wub wubVar2 = this.f;
                    wv9 d0 = cyb.d0(v0, v02);
                    this.y = d0;
                    wubVar2.setBackground(d0);
                    this.E = v02;
                }
                wub wubVar3 = this.f;
                int i = cyb.k6;
                wubVar3.g(i, i);
            }
        }
    }

    @Override // vxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
