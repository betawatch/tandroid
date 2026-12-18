// default package

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import j$.util.Objects;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public class y93 implements f6c {
    public final HashSet a = new HashSet();
    public final SparseIntArray b;
    public final Paint c;
    public vpa d;
    public PorterDuffColorFilter e;
    public sf7 f;

    public y93() {
        SparseIntArray sparseIntArray = new SparseIntArray();
        this.b = sparseIntArray;
        Paint paint = new Paint();
        this.c = paint;
        sparseIntArray.put(j6c.Hj, -1214008894);
        sparseIntArray.put(j6c.Ij, -1946157057);
        sparseIntArray.put(j6c.Jj, 452984831);
        sparseIntArray.put(j6c.Kj, -665229191);
        sparseIntArray.put(j6c.Lj, -667862461);
        sparseIntArray.put(j6c.Mj, -665229191);
        sparseIntArray.put(j6c.xj, -1);
        sparseIntArray.put(j6c.D5, -1);
        sparseIntArray.put(j6c.k7, -2406842);
        sparseIntArray.put(j6c.B5, -10177041);
        sparseIntArray.put(j6c.bg, lq2.f(0.2f, -16777216, -1));
        int i = j6c.J5;
        sparseIntArray.put(i, lq2.f(0.5f, -16777216, -1));
        sparseIntArray.put(j6c.K5, lq2.f(0.5f, -16777216, -1));
        int i2 = j6c.I5;
        sparseIntArray.put(i2, lq2.o(-1, 17));
        sparseIntArray.put(j6c.y8, -1);
        sparseIntArray.put(j6c.z8, -1);
        sparseIntArray.put(j6c.j7, -1152913);
        sparseIntArray.put(j6c.c6, 385875967);
        int i3 = j6c.C5;
        sparseIntArray.put(i3, 436207615);
        sparseIntArray.put(j6c.Ef, -1);
        sparseIntArray.put(j6c.Ji, -1711276033);
        sparseIntArray.put(j6c.B6, lq2.f(0.5f, -16777216, -1));
        sparseIntArray.put(j6c.n5, lq2.f(0.5f, -16777216, -1));
        sparseIntArray.put(j6c.rj, lq2.f(0.2f, -16777216, -1));
        sparseIntArray.put(j6c.d5, -592138);
        sparseIntArray.put(j6c.l5, -8553091);
        sparseIntArray.put(j6c.p6, -1);
        sparseIntArray.put(j6c.Ff, 1946157055);
        sparseIntArray.put(j6c.Hf, 1946157055);
        sparseIntArray.put(j6c.gg, -1);
        sparseIntArray.put(j6c.vi, -1);
        sparseIntArray.put(j6c.m8, -1);
        sparseIntArray.put(j6c.ag, -1);
        sparseIntArray.put(j6c.uf, lq2.o(-1, 30));
        sparseIntArray.put(j6c.tf, -14670806);
        sparseIntArray.put(j6c.s8, -1);
        sparseIntArray.put(i, lq2.f(0.5f, -16777216, -1));
        sparseIntArray.put(i2, lq2.o(-1, 17));
        sparseIntArray.put(j6c.s6, lq2.o(-1, v18.K1));
        sparseIntArray.put(j6c.Le, -14606046);
        sparseIntArray.put(j6c.Ke, -1);
        sparseIntArray.put(j6c.Uf, -1221292);
        sparseIntArray.put(j6c.Pf, -1);
        sparseIntArray.put(j6c.Vf, -15033089);
        sparseIntArray.put(j6c.Qf, -1);
        sparseIntArray.put(j6c.Yf, 2030043135);
        sparseIntArray.put(j6c.Xf, -10638868);
        sparseIntArray.put(j6c.He, -1);
        sparseIntArray.put(j6c.Ge, j6c.p1(0.6f, -1));
        sparseIntArray.put(j6c.fg, -1515107571);
        sparseIntArray.put(j6c.Sc, -5316609);
        sparseIntArray.put(j6c.Fe, -1);
        sparseIntArray.put(j6c.Ie, j6c.p1(0.9f, -1));
        sparseIntArray.put(j6c.Fl, j6c.p1(0.8f, -1));
        sparseIntArray.put(j6c.De, -14670806);
        sparseIntArray.put(j6c.b5, -14737633);
        sparseIntArray.put(j6c.c5, -16777216);
        sparseIntArray.put(j6c.G5, -15393241);
        sparseIntArray.put(j6c.X5, -15198183);
        sparseIntArray.put(j6c.Hl, -15198183);
        sparseIntArray.put(j6c.Ll, -1);
        sparseIntArray.put(j6c.A6, -1);
        sparseIntArray.put(j6c.xf, -8553090);
        sparseIntArray.put(j6c.b6, -10177027);
        sparseIntArray.put(j6c.Bf, 181267199);
        sparseIntArray.put(j6c.vf, lq2.o(-1, v18.I1));
        sparseIntArray.put(j6c.yf, -2130706433);
        sparseIntArray.put(j6c.zf, lq2.o(-1, v18.I1));
        sparseIntArray.put(j6c.Af, -1);
        sparseIntArray.put(j6c.Cf, -10177041);
        sparseIntArray.put(j6c.wf, lq2.o(-16777216, 30));
        sparseIntArray.put(j6c.Df, lq2.o(-1, v18.I1));
        int i4 = j6c.X6;
        sparseIntArray.put(i4, -16777216);
        sparseIntArray.put(j6c.ig, -15033089);
        sparseIntArray.put(j6c.O5, -1);
        sparseIntArray.put(j6c.Y6, -14079703);
        sparseIntArray.put(j6c.Z6, -8158332);
        sparseIntArray.put(j6c.U6, -16777216);
        sparseIntArray.put(j6c.F6, -15033089);
        sparseIntArray.put(j6c.f6, -10177041);
        sparseIntArray.put(j6c.e6, -10177041);
        sparseIntArray.put(j6c.u6, lq2.f(0.3f, -1, -16777216));
        sparseIntArray.put(j6c.oj, -14605274);
        sparseIntArray.put(j6c.pj, -7616267);
        sparseIntArray.put(j6c.qj, -1);
        sparseIntArray.put(j6c.B8, -233499371);
        sparseIntArray.put(j6c.Gf, -1);
        sparseIntArray.put(j6c.v6, -8355712);
        sparseIntArray.put(j6c.Wg, -1);
        sparseIntArray.put(j6c.Og, -14538189);
        sparseIntArray.put(j6c.u5, -14538189);
        sparseIntArray.put(j6c.T8, -9316522);
        sparseIntArray.put(j6c.R8, -1446156);
        sparseIntArray.put(j6c.Wc, -2110438831);
        sparseIntArray.put(j6c.G6, -10263709);
        sparseIntArray.put(j6c.H6, -15033089);
        sparseIntArray.put(j6c.v5, -15033089);
        sparseIntArray.put(j6c.y5, -15033089);
        sparseIntArray.put(j6c.h5, -15033089);
        sparseIntArray.put(j6c.fk, -832444);
        sparseIntArray.put(j6c.c7, -12692893);
        int i5 = j6c.d7;
        sparseIntArray.put(i5, -10329502);
        sparseIntArray.put(j6c.w5, -1);
        sparseIntArray.put(i3, 436207615);
        sparseIntArray.put(j6c.Li, -13816531);
        sparseIntArray.put(j6c.Mi, -1);
        sparseIntArray.put(j6c.Ki, -657931);
        sparseIntArray.put(j6c.D7, -1);
        sparseIntArray.put(j6c.Gi, -8553091);
        sparseIntArray.put(j6c.Hi, -10177041);
        sparseIntArray.put(j6c.A8, -232841441);
        sparseIntArray.put(j6c.n8, 385875967);
        sparseIntArray.put(j6c.g7, -12500671);
        sparseIntArray.put(j6c.f7, -13133079);
        sparseIntArray.put(j6c.h7, -1);
        sparseIntArray.put(j6c.xi, -15033089);
        sparseIntArray.put(j6c.e5, -10177041);
        sparseIntArray.put(j6c.L5, -1);
        sparseIntArray.put(j6c.Rc, -12147733);
        sparseIntArray.put(j6c.k5, -8553091);
        sparseIntArray.put(j6c.dj, -592138);
        sparseIntArray.put(j6c.fj, -14737633);
        sparseIntArray.put(j6c.gj, -12632257);
        sparseIntArray.put(j6c.ej, -8796932);
        sparseIntArray.put(j6c.sj, 1140850687);
        sparseIntArray.put(j6c.lb, lq2.f(0.4f, -16777216, -1));
        sparseIntArray.put(j6c.ob, 0);
        sparseIntArray.put(j6c.pb, 0);
        sparseIntArray.put(j6c.qb, 0);
        sparseIntArray.put(j6c.xe, lq2.o(-1, 75));
        sparseIntArray.put(j6c.b7, -10177041);
        sparseIntArray.put(i5, -12237499);
        sparseIntArray.put(j6c.e7, -1);
        sparseIntArray.put(j6c.E7, -10703370);
        sparseIntArray.put(j6c.F7, -12547121);
        sparseIntArray.put(j6c.El, -1);
        sparseIntArray.put(j6c.Cl, -1207959553);
        sparseIntArray.put(j6c.Dl, 352321535);
        sparseIntArray.put(j6c.Bj, -8553091);
        sparseIntArray.put(j6c.Ej, -11292689);
        sparseIntArray.put(j6c.Cj, -12829636);
        sparseIntArray.put(j6c.Dj, -11184811);
        sparseIntArray.put(j6c.Il, -15198183);
        l();
        paint.setColor(i(i4));
    }

    @Override // f6c
    public final boolean a() {
        return j6c.I.o();
    }

    @Override // f6c
    public final ColorFilter b() {
        PorterDuffColorFilter porterDuffColorFilter = this.e;
        if (porterDuffColorFilter != null) {
            return porterDuffColorFilter;
        }
        PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(i(j6c.A6), PorterDuff.Mode.SRC_IN);
        this.e = porterDuffColorFilter2;
        return porterDuffColorFilter2;
    }

    @Override // f6c
    public final Paint c(String str) {
        int i;
        if (str.equals("paintDivider")) {
            return this.c;
        }
        int i2 = j6c.a;
        i = 2;
        switch (str) {
            case "paintChatMessageBackgroundSelected":
                i = 3;
                break;
            case "paintChatActionBackground":
                i = 1;
                break;
            case "paintChatActionBackgroundSelected":
                break;
            default:
                i = 0;
                break;
        }
        return i != 0 ? d().c(i) : j6c.U0(str);
    }

    @Override // f6c
    public final vpa d() {
        if (this.d == null) {
            vpa vpaVar = new vpa();
            this.d = vpaVar;
            vpaVar.i(1).c.a(lq2.f(0.1f, -16777216, -1));
            vpa vpaVar2 = this.d;
            vpaVar2.i(2).c.a(lq2.f(0.2f, -16777216, -1));
            this.d.i(3).c.a(TLObject.FLAG_30);
        }
        return this.d;
    }

    @Override // f6c
    public final boolean e() {
        return hwa.C0;
    }

    @Override // f6c
    public final int f(int i) {
        return i(i);
    }

    @Override // f6c
    public final boolean g() {
        return false;
    }

    @Override // f6c
    public final Drawable getDrawable(String str) {
        if (!Objects.equals(str, "drawableMsgOutMedia")) {
            return null;
        }
        sf7 sf7Var = this.f;
        if (sf7Var != null) {
            return sf7Var;
        }
        sf7 sf7Var2 = new sf7(1, true, false, this);
        this.f = sf7Var2;
        return sf7Var2;
    }

    @Override // f6c
    public final int i(int i) {
        SparseIntArray sparseIntArray = this.b;
        int indexOfKey = sparseIntArray.indexOfKey(i);
        if (indexOfKey >= 0) {
            return sparseIntArray.valueAt(indexOfKey);
        }
        Integer valueOf = Integer.valueOf(i);
        HashSet hashSet = this.a;
        if (!hashSet.contains(valueOf)) {
            hashSet.add(Integer.valueOf(i));
        }
        return j6c.t0(i);
    }

    @Override // f6c
    public final int k(int i) {
        return i(i);
    }

    @Override // f6c
    public final f6c h() {
        return this;
    }

    public void l() {
    }

    @Override // f6c
    public final void j(int i, int i2) {
    }
}
