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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class vf3 extends LinearLayout implements xxb {
    public int E;
    public final uyb a;
    public ob6 b;
    public final tg2 c;
    public final eb9 d;
    public final yub e;
    public final yub f;
    public int h;
    public final byte n;
    public byte r;
    public Boolean s;
    public dyb w;
    public boolean x;
    public xv9 y;

    /* JADX WARN: Multi-variable type inference failed */
    public vf3(Context context, e eVar, int i) {
        super(context);
        ob6 ob6Var;
        ayb aybVar = null;
        this.b = null;
        this.h = -1;
        this.s = null;
        this.n = i;
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        addView(frameLayout, j3f.c(-2.0f, -1));
        tg2 tg2Var = new tg2(eVar.getCurrentAccount(), 0L, null, (i == 0 || i == -1) ? 0 : 1);
        this.c = tg2Var;
        uyb uybVar = new uyb(getContext(), aybVar, (byte) 5);
        this.a = uybVar;
        uybVar.setAdapter(tg2Var);
        uybVar.setSelectorDrawableColor(0);
        uybVar.setClipChildren(false);
        uybVar.setClipToPadding(false);
        uybVar.setHasFixedSize(true);
        uybVar.setItemAnimator(null);
        uybVar.setNestedScrollingEnabled(false);
        b();
        uybVar.setFocusable(false);
        uybVar.setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
        uybVar.setOnItemClickListener(new l0(this, eVar, (byte) 11));
        ro4 ro4Var = new ro4(getContext(), null);
        ro4Var.setViewType(14);
        ro4Var.setVisibility(0);
        if (i == 0 || i == -1) {
            frameLayout.addView(ro4Var, j3f.d(-1, 104.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
            frameLayout.addView(uybVar, j3f.d(-1, 104.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
        } else {
            frameLayout.addView(ro4Var, j3f.d(-1, 104.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
            frameLayout.addView(uybVar, j3f.d(-1, -2.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
        }
        uybVar.setEmptyView(ro4Var);
        uybVar.X1 = true;
        uybVar.Y1 = false;
        if (i == 0) {
            eb9 eb9Var = new eb9(R.raw.sun_outline, bm.M(28.0f), bm.M(28.0f), true, null);
            this.d = eb9Var;
            eb9Var.h = true;
            eb9Var.a0 = true;
            eb9Var.j();
            yub yubVar = new yub(context);
            this.e = yubVar;
            int i2 = eyb.c6;
            xv9 c0 = eyb.c0(eyb.v0(null, i2, false), 2, -1);
            czb M = gzb.M(i2);
            yubVar.setBackground(c0);
            gzb.j(yubVar, c0, null, M, null);
            addView(yubVar, j3f.c(-2.0f, -1));
            yub yubVar2 = new yub(context);
            this.f = yubVar2;
            yubVar2.o(R.drawable.msg_colors, ii6.M0(2131745125, null), false);
            addView(yubVar2, j3f.c(-2.0f, -1));
            yubVar.setOnClickListener(new tf3(this, eVar, r9));
            eb9Var.h = true;
            yubVar2.setOnClickListener(new x81(eVar, (byte) 28));
            if (eyb.i1()) {
                yubVar.p(ii6.M0(2131745100, null), eb9Var, true);
                yubVar.y += 2;
            } else {
                eb9Var.I(eb9Var.e[0] - 1);
                yubVar.p(ii6.M0(2131745101, null), eb9Var, true);
                yubVar.y += 2;
            }
        }
        if (!qy6.d0(eVar.getCurrentAccount()).B0.isEmpty()) {
            ArrayList arrayList = new ArrayList(qy6.d0(eVar.getCurrentAccount()).B0);
            if (i == 0) {
                f24 f24Var = new f24(eVar.getCurrentAccount());
                f24Var.e = "🎨";
                f24Var.c = lzb.d("🎨");
                f24Var.d = TLRPC.ChatTheme.ofEmoticon(f24Var.e);
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String string = sharedPreferences.getString("lastDayCustomTheme", null);
                int i3 = sharedPreferences.getInt("lastDayCustomThemeAccentId", -1);
                int i4 = 99;
                String str = "Blue";
                if (string == null || eyb.O0(string) == null) {
                    string = sharedPreferences.getString("lastDayTheme", "Blue");
                    dyb O0 = eyb.O0(string);
                    if (O0 == null) {
                        i3 = 99;
                        string = "Blue";
                    } else {
                        i3 = O0.Z;
                    }
                    sharedPreferences.edit().putString("lastDayCustomTheme", string).apply();
                } else if (i3 == -1) {
                    i3 = eyb.O0(string).g0;
                }
                if (i3 != -1) {
                    str = string;
                    i4 = i3;
                }
                String string2 = sharedPreferences.getString("lastDarkCustomTheme", null);
                int i5 = sharedPreferences.getInt("lastDarkCustomThemeAccentId", -1);
                String str2 = "Dark Blue";
                if (string2 == null || eyb.O0(string2) == null) {
                    string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                    dyb O02 = eyb.O0(string2);
                    if (O02 == null) {
                        i5 = 0;
                        string2 = "Dark Blue";
                    } else {
                        i5 = O02.Z;
                    }
                    sharedPreferences.edit().putString("lastDarkCustomTheme", string2).apply();
                } else if (i5 == -1) {
                    i5 = eyb.O0(str).g0;
                }
                if (i5 == -1) {
                    i5 = 0;
                } else {
                    str2 = string2;
                }
                e24 e24Var = new e24();
                e24Var.a = eyb.O0(str);
                e24Var.e = i4;
                f24Var.f.add(e24Var);
                f24Var.f.add(null);
                e24 e24Var2 = new e24();
                e24Var2.a = eyb.O0(str2);
                e24Var2.e = i5;
                f24Var.f.add(e24Var2);
                f24Var.f.add(null);
                f24Var.m(eVar.getCurrentAccount());
                ug2 ug2Var = new ug2(f24Var);
                ug2Var.c = eyb.i1() ? (byte) 0 : (byte) 2;
                arrayList.add(ug2Var);
            }
            tg2Var.d = arrayList;
            tg2Var.f();
        }
        a();
        c();
        updateColors();
        int i6 = this.h;
        if (i6 < 0 || (ob6Var = this.b) == null) {
            return;
        }
        ob6Var.g1(i6, bm.M(16.0f));
    }

    public final void a() {
        ArrayList arrayList;
        byte b;
        byte b2;
        this.w = eyb.I;
        this.x = eyb.i1();
        byte b3 = this.n;
        if (b3 == 0 || b3 == -1) {
            this.r = eyb.i1() ? (byte) 0 : (byte) 2;
        } else if (eyb.I.k().equals("Blue")) {
            this.r = (byte) 0;
        } else if (eyb.I.k().equals("Day")) {
            this.r = (byte) 1;
        } else if (eyb.I.k().equals("Night")) {
            this.r = (byte) 2;
        } else if (eyb.I.k().equals("Dark Blue")) {
            this.r = (byte) 3;
        } else {
            if (eyb.i1() && ((b2 = this.r) == 2 || b2 == 3)) {
                this.r = (byte) 0;
            }
            if (!eyb.i1() && ((b = this.r) == 0 || b == 1)) {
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
            uyb uybVar = this.a;
            byte b = this.n;
            if (b != 0 && b != -1) {
                int i = z ? 3 : 9;
                ob6 ob6Var = this.b;
                if (ob6Var instanceof bc5) {
                    ((bc5) ob6Var).x1(i);
                } else {
                    uybVar.setHasFixedSize(false);
                    getContext();
                    bc5 bc5Var = new bc5(i);
                    bc5Var.O = new uf3((byte) 0);
                    this.b = bc5Var;
                    uybVar.setLayoutManager(bc5Var);
                }
            } else if (this.b == null) {
                getContext();
                ob6 ob6Var2 = new ob6(0, false);
                this.b = ob6Var2;
                uybVar.setLayoutManager(ob6Var2);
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
            TLRPC.TL_theme tL_theme = ((e24) ((ug2) tg2Var.d.get(i)).a.f.get(this.r)).b;
            dyb i2 = ((ug2) tg2Var.d.get(i)).a.i(this.r);
            if (tL_theme != null) {
                if (eyb.I.a.equals(eyb.o0(tL_theme.settings.get(((e24) ((ug2) tg2Var.d.get(i)).a.f.get(this.r)).d)))) {
                    LongSparseArray longSparseArray = eyb.I.d0;
                    if (longSparseArray != null) {
                        cyb cybVar = (cyb) longSparseArray.get(tL_theme.id);
                        if (cybVar != null && cybVar.a == eyb.I.Z) {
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
                    if (eyb.I.a.equals(i2.k())) {
                        if (((e24) ((ug2) tg2Var.d.get(i)).a.f.get(this.r)).e == eyb.I.Z) {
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

    @Override // xxb
    public final void updateColors() {
        dyb dybVar;
        eb9 eb9Var;
        if (this.c != null && (dybVar = this.w) != null && (dybVar != eyb.I || this.x != eyb.i1())) {
            a();
            if (this.e != null && (eb9Var = this.d) != null) {
                if (!eb9Var.l0) {
                    this.d.I(eyb.i1() ? 0 : this.d.e[0] - 1);
                }
                this.e.p(ii6.M0(eyb.i1() ? 2131745100 : 2131745101, null), this.d, true);
                this.e.y += 2;
            }
        }
        byte b = this.n;
        if (b == 0 || b == -1) {
            eb9 eb9Var2 = this.d;
            if (eb9Var2 != null) {
                eb9Var2.setColorFilter(new PorterDuffColorFilter(eyb.v0(null, eyb.k6, false), PorterDuff.Mode.SRC_IN));
            }
            yub yubVar = this.e;
            if (yubVar != null) {
                eyb.F1(yubVar.getBackground(), eyb.v0(null, eyb.c6, false), true);
                this.e.g(-1, eyb.k6);
            }
            if (this.f != null) {
                int v0 = eyb.v0(null, eyb.X5, false);
                int v02 = eyb.v0(null, eyb.c6, false);
                xv9 xv9Var = this.y;
                if (dt8.B(xv9Var) && this.f.getBackground() == xv9Var && xv9Var.getNumberOfLayers() > 0 && (xv9Var.getDrawable(0) instanceof ColorDrawable)) {
                    ((ColorDrawable) xv9Var.getDrawable(0)).setColor(v0);
                    if (v02 != this.E) {
                        this.E = v02;
                        xv9Var.setColor(ColorStateList.valueOf(v02));
                    }
                } else {
                    yub yubVar2 = this.f;
                    xv9 d0 = eyb.d0(v0, v02);
                    this.y = d0;
                    yubVar2.setBackground(d0);
                    this.E = v02;
                }
                yub yubVar3 = this.f;
                int i = eyb.k6;
                yubVar3.g(i, i);
            }
        }
    }

    @Override // xxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
