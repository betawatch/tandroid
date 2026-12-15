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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class vf3 extends LinearLayout implements zxb {
    public int E;
    public final wyb a;
    public qb6 b;
    public final tg2 c;
    public final gb9 d;
    public final avb e;
    public final avb f;
    public int h;
    public final byte n;
    public byte r;
    public Boolean s;
    public fyb w;
    public boolean x;
    public zv9 y;

    /* JADX WARN: Multi-variable type inference failed */
    public vf3(Context context, e eVar, int i) {
        super(context);
        qb6 qb6Var;
        cyb cybVar = null;
        this.b = null;
        this.h = -1;
        this.s = null;
        this.n = i;
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        addView(frameLayout, l3f.c(-2.0f, -1));
        tg2 tg2Var = new tg2(eVar.getCurrentAccount(), 0L, null, (i == 0 || i == -1) ? 0 : 1);
        this.c = tg2Var;
        wyb wybVar = new wyb(getContext(), cybVar, (byte) 5);
        this.a = wybVar;
        wybVar.setAdapter(tg2Var);
        wybVar.setSelectorDrawableColor(0);
        wybVar.setClipChildren(false);
        wybVar.setClipToPadding(false);
        wybVar.setHasFixedSize(true);
        wybVar.setItemAnimator(null);
        wybVar.setNestedScrollingEnabled(false);
        b();
        wybVar.setFocusable(false);
        wybVar.setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
        wybVar.setOnItemClickListener(new l0(this, eVar, (byte) 11));
        ro4 ro4Var = new ro4(getContext(), null);
        ro4Var.setViewType(14);
        ro4Var.setVisibility(0);
        if (i == 0 || i == -1) {
            frameLayout.addView(ro4Var, l3f.d(-1, 104.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
            frameLayout.addView(wybVar, l3f.d(-1, 104.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
        } else {
            frameLayout.addView(ro4Var, l3f.d(-1, 104.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
            frameLayout.addView(wybVar, l3f.d(-1, -2.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
        }
        wybVar.setEmptyView(ro4Var);
        wybVar.X1 = true;
        wybVar.Y1 = false;
        if (i == 0) {
            gb9 gb9Var = new gb9(R.raw.sun_outline, bm.M(28.0f), bm.M(28.0f), true, null);
            this.d = gb9Var;
            gb9Var.h = true;
            gb9Var.a0 = true;
            gb9Var.j();
            avb avbVar = new avb(context);
            this.e = avbVar;
            int i2 = gyb.c6;
            zv9 c0 = gyb.c0(gyb.v0(null, i2, false), 2, -1);
            ezb M = izb.M(i2);
            avbVar.setBackground(c0);
            izb.j(avbVar, c0, null, M, null);
            addView(avbVar, l3f.c(-2.0f, -1));
            avb avbVar2 = new avb(context);
            this.f = avbVar2;
            avbVar2.o(R.drawable.msg_colors, ki6.M0(2131745125, null), false);
            addView(avbVar2, l3f.c(-2.0f, -1));
            avbVar.setOnClickListener(new tf3(this, eVar, r9));
            gb9Var.h = true;
            avbVar2.setOnClickListener(new x81(eVar, (byte) 28));
            if (gyb.i1()) {
                avbVar.p(ki6.M0(2131745100, null), gb9Var, true);
                avbVar.y += 2;
            } else {
                gb9Var.I(gb9Var.e[0] - 1);
                avbVar.p(ki6.M0(2131745101, null), gb9Var, true);
                avbVar.y += 2;
            }
        }
        if (!sy6.d0(eVar.getCurrentAccount()).B0.isEmpty()) {
            ArrayList arrayList = new ArrayList(sy6.d0(eVar.getCurrentAccount()).B0);
            if (i == 0) {
                f24 f24Var = new f24(eVar.getCurrentAccount());
                f24Var.e = "🎨";
                f24Var.c = nzb.d("🎨");
                f24Var.d = TLRPC.ChatTheme.ofEmoticon(f24Var.e);
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String string = sharedPreferences.getString("lastDayCustomTheme", null);
                int i3 = sharedPreferences.getInt("lastDayCustomThemeAccentId", -1);
                int i4 = 99;
                String str = "Blue";
                if (string == null || gyb.O0(string) == null) {
                    string = sharedPreferences.getString("lastDayTheme", "Blue");
                    fyb O0 = gyb.O0(string);
                    if (O0 == null) {
                        i3 = 99;
                        string = "Blue";
                    } else {
                        i3 = O0.Z;
                    }
                    sharedPreferences.edit().putString("lastDayCustomTheme", string).apply();
                } else if (i3 == -1) {
                    i3 = gyb.O0(string).g0;
                }
                if (i3 != -1) {
                    str = string;
                    i4 = i3;
                }
                String string2 = sharedPreferences.getString("lastDarkCustomTheme", null);
                int i5 = sharedPreferences.getInt("lastDarkCustomThemeAccentId", -1);
                String str2 = "Dark Blue";
                if (string2 == null || gyb.O0(string2) == null) {
                    string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                    fyb O02 = gyb.O0(string2);
                    if (O02 == null) {
                        i5 = 0;
                        string2 = "Dark Blue";
                    } else {
                        i5 = O02.Z;
                    }
                    sharedPreferences.edit().putString("lastDarkCustomTheme", string2).apply();
                } else if (i5 == -1) {
                    i5 = gyb.O0(str).g0;
                }
                if (i5 == -1) {
                    i5 = 0;
                } else {
                    str2 = string2;
                }
                e24 e24Var = new e24();
                e24Var.a = gyb.O0(str);
                e24Var.e = i4;
                f24Var.f.add(e24Var);
                f24Var.f.add(null);
                e24 e24Var2 = new e24();
                e24Var2.a = gyb.O0(str2);
                e24Var2.e = i5;
                f24Var.f.add(e24Var2);
                f24Var.f.add(null);
                f24Var.m(eVar.getCurrentAccount());
                ug2 ug2Var = new ug2(f24Var);
                ug2Var.c = gyb.i1() ? (byte) 0 : (byte) 2;
                arrayList.add(ug2Var);
            }
            tg2Var.d = arrayList;
            tg2Var.f();
        }
        a();
        c();
        updateColors();
        int i6 = this.h;
        if (i6 < 0 || (qb6Var = this.b) == null) {
            return;
        }
        qb6Var.g1(i6, bm.M(16.0f));
    }

    public final void a() {
        ArrayList arrayList;
        byte b;
        byte b2;
        this.w = gyb.I;
        this.x = gyb.i1();
        byte b3 = this.n;
        if (b3 == 0 || b3 == -1) {
            this.r = gyb.i1() ? (byte) 0 : (byte) 2;
        } else if (gyb.I.k().equals("Blue")) {
            this.r = (byte) 0;
        } else if (gyb.I.k().equals("Day")) {
            this.r = (byte) 1;
        } else if (gyb.I.k().equals("Night")) {
            this.r = (byte) 2;
        } else if (gyb.I.k().equals("Dark Blue")) {
            this.r = (byte) 3;
        } else {
            if (gyb.i1() && ((b2 = this.r) == 2 || b2 == 3)) {
                this.r = (byte) 0;
            }
            if (!gyb.i1() && ((b = this.r) == 0 || b == 1)) {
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
            wyb wybVar = this.a;
            byte b = this.n;
            if (b != 0 && b != -1) {
                int i = z ? 3 : 9;
                qb6 qb6Var = this.b;
                if (qb6Var instanceof dc5) {
                    ((dc5) qb6Var).x1(i);
                } else {
                    wybVar.setHasFixedSize(false);
                    getContext();
                    dc5 dc5Var = new dc5(i);
                    dc5Var.O = new uf3((byte) 0);
                    this.b = dc5Var;
                    wybVar.setLayoutManager(dc5Var);
                }
            } else if (this.b == null) {
                getContext();
                qb6 qb6Var2 = new qb6(0, false);
                this.b = qb6Var2;
                wybVar.setLayoutManager(qb6Var2);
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
            fyb i2 = ((ug2) tg2Var.d.get(i)).a.i(this.r);
            if (tL_theme != null) {
                if (gyb.I.a.equals(gyb.o0(tL_theme.settings.get(((e24) ((ug2) tg2Var.d.get(i)).a.f.get(this.r)).d)))) {
                    LongSparseArray longSparseArray = gyb.I.d0;
                    if (longSparseArray != null) {
                        eyb eybVar = (eyb) longSparseArray.get(tL_theme.id);
                        if (eybVar != null && eybVar.a == gyb.I.Z) {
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
                    if (gyb.I.a.equals(i2.k())) {
                        if (((e24) ((ug2) tg2Var.d.get(i)).a.f.get(this.r)).e == gyb.I.Z) {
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

    @Override // zxb
    public final void updateColors() {
        fyb fybVar;
        gb9 gb9Var;
        if (this.c != null && (fybVar = this.w) != null && (fybVar != gyb.I || this.x != gyb.i1())) {
            a();
            if (this.e != null && (gb9Var = this.d) != null) {
                if (!gb9Var.l0) {
                    this.d.I(gyb.i1() ? 0 : this.d.e[0] - 1);
                }
                this.e.p(ki6.M0(gyb.i1() ? 2131745100 : 2131745101, null), this.d, true);
                this.e.y += 2;
            }
        }
        byte b = this.n;
        if (b == 0 || b == -1) {
            gb9 gb9Var2 = this.d;
            if (gb9Var2 != null) {
                gb9Var2.setColorFilter(new PorterDuffColorFilter(gyb.v0(null, gyb.k6, false), PorterDuff.Mode.SRC_IN));
            }
            avb avbVar = this.e;
            if (avbVar != null) {
                gyb.F1(avbVar.getBackground(), gyb.v0(null, gyb.c6, false), true);
                this.e.g(-1, gyb.k6);
            }
            if (this.f != null) {
                int v0 = gyb.v0(null, gyb.X5, false);
                int v02 = gyb.v0(null, gyb.c6, false);
                zv9 zv9Var = this.y;
                if (ft8.B(zv9Var) && this.f.getBackground() == zv9Var && zv9Var.getNumberOfLayers() > 0 && (zv9Var.getDrawable(0) instanceof ColorDrawable)) {
                    ((ColorDrawable) zv9Var.getDrawable(0)).setColor(v0);
                    if (v02 != this.E) {
                        this.E = v02;
                        zv9Var.setColor(ColorStateList.valueOf(v02));
                    }
                } else {
                    avb avbVar2 = this.f;
                    zv9 d0 = gyb.d0(v0, v02);
                    this.y = d0;
                    avbVar2.setBackground(d0);
                    this.E = v02;
                }
                avb avbVar3 = this.f;
                int i = gyb.k6;
                avbVar3.g(i, i);
            }
        }
    }

    @Override // zxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
