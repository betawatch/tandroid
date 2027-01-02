// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class zw3 extends z79 {
    public String e;
    public w8d f;
    public String h;
    public boolean n;
    public final /* synthetic */ bx3 s;
    public final mw3 c = new mw3((Object) this, (byte) 2);
    public int d = -1;
    public boolean r = false;

    public zw3(bx3 bx3Var) {
        this.s = bx3Var;
    }

    @Override // z79
    public final boolean D(z89 z89Var) {
        return z89Var.f == 2;
    }

    public final Object E(int i) {
        int i2 = i - 1;
        bx3 bx3Var = this.s;
        ArrayList arrayList = bx3Var.n;
        ArrayList arrayList2 = bx3Var.h;
        if (!arrayList2.isEmpty() && TextUtils.isEmpty(this.e)) {
            if (i2 >= 0 && i2 < arrayList2.size()) {
                return arrayList2.get(i2);
            }
            i2 -= arrayList2.size();
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        if (!arrayList2.isEmpty() && TextUtils.isEmpty(this.e)) {
            i2--;
        }
        if (i2 < 0 || i2 >= arrayList.size()) {
            return null;
        }
        return arrayList.get(i2);
    }

    public final void F() {
        bx3 bx3Var = this.s;
        sx3 sx3Var = bx3Var.r;
        if (this.r) {
            return;
        }
        this.r = true;
        bx3Var.d.c(true);
        if (this.d >= 0) {
            int i = sx3.B1;
            ConnectionsManager.getInstance(sx3Var.a).cancelRequest(this.d, true);
            this.d = -1;
        }
        if (this.f == null) {
            int i2 = sx3.B1;
            TLObject g2 = rd7.w1(sx3Var.a).g2(rd7.w1(sx3Var.a).u3);
            if (g2 instanceof w8d) {
                this.f = (w8d) g2;
            }
        }
        if (this.f == null) {
            if (this.n) {
                return;
            }
            s5e s5eVar = new s5e();
            int i3 = sx3.B1;
            s5eVar.username = rd7.w1(sx3Var.a).u3;
            this.d = ConnectionsManager.getInstance(sx3Var.a).sendRequest(s5eVar, new jg(this, (byte) 22));
            return;
        }
        xae xaeVar = new xae();
        int i4 = sx3.B1;
        xaeVar.bot = rd7.w1(sx3Var.a).u1(this.f);
        String str = this.e;
        if (str == null) {
            str = "";
        }
        xaeVar.query = str;
        boolean isEmpty = TextUtils.isEmpty(this.h);
        String str2 = this.h;
        xaeVar.offset = str2 != null ? str2 : "";
        xaeVar.peer = new z2c();
        String str3 = "gif_search_" + xaeVar.query + "_" + xaeVar.offset;
        hg7.c0(sx3Var.a).P(str3, new mj1(this, isEmpty, xaeVar, str3));
    }

    public final void G(String str) {
        bx3 bx3Var = this.s;
        lx3 lx3Var = bx3Var.d;
        if (!TextUtils.equals(this.e, str)) {
            if (this.d != -1) {
                sx3 sx3Var = bx3Var.r;
                int i = sx3.B1;
                ConnectionsManager.getInstance(sx3Var.a).cancelRequest(this.d, true);
                this.d = -1;
            }
            this.r = false;
            this.h = "";
        }
        boolean isEmpty = TextUtils.isEmpty(this.e);
        this.e = str;
        mw3 mw3Var = this.c;
        pm.r(mw3Var);
        if (TextUtils.isEmpty(str)) {
            bx3Var.n.clear();
            lx3Var.c(false);
            f();
        } else {
            if (isEmpty) {
                f();
            }
            lx3Var.c(true);
            pm.i3(mw3Var, 1500L);
        }
    }

    public final void H(boolean z) {
        bx3 bx3Var = this.s;
        ArrayList arrayList = bx3Var.h;
        arrayList.clear();
        sx3 sx3Var = bx3Var.r;
        int i = sx3.B1;
        arrayList.addAll(new ArrayList(ut6.e0(sx3Var.a).m0));
        if (z) {
            f();
        }
    }

    @Override // d89
    public final int b() {
        bx3 bx3Var = this.s;
        ArrayList arrayList = bx3Var.n;
        ArrayList arrayList2 = bx3Var.h;
        int i = 0;
        int size = ((arrayList2.isEmpty() || !TextUtils.isEmpty(this.e)) ? 0 : arrayList2.size()) + 1;
        if (!arrayList.isEmpty()) {
            if (!arrayList2.isEmpty() && TextUtils.isEmpty(this.e)) {
                i = 1;
            }
            i += arrayList.size();
        }
        return size + i;
    }

    @Override // d89
    public final int d(int i) {
        bx3 bx3Var = this.s;
        ArrayList arrayList = bx3Var.h;
        if (i == 0) {
            return 0;
        }
        int i2 = i - 1;
        if (!arrayList.isEmpty() && TextUtils.isEmpty(this.e)) {
            i2 -= arrayList.size();
        }
        return (bx3Var.n.isEmpty() || arrayList.isEmpty() || !TextUtils.isEmpty(this.e) || i2 != 0) ? 2 : 1;
    }

    @Override // d89
    public final void t(z89 z89Var, int i) {
        int i2 = z89Var.f;
        View view = z89Var.a;
        if (i2 == 0) {
            view.setTag(34);
            view.setLayoutParams(new l89(-1, (int) this.s.r.q1));
            return;
        }
        if (i2 == 2) {
            ew2 ew2Var = (ew2) view;
            Object E = E(i);
            if (!(E instanceof dsb)) {
                if (E instanceof ghb) {
                    ew2Var.e((ghb) E, this.f, true, false, false, true);
                }
            } else {
                dsb dsbVar = (dsb) E;
                ew2Var.getClass();
                ew2Var.d(0, dsbVar, "gif" + dsbVar);
            }
        }
    }

    @Override // d89
    public final z89 x(ViewGroup viewGroup, int i) {
        View view;
        bx3 bx3Var = this.s;
        if (i == 0) {
            view = new View(bx3Var.getContext());
        } else if (i == 1) {
            Context context = bx3Var.getContext();
            sx3 sx3Var = bx3Var.r;
            int i2 = sx3.B1;
            n1b n1bVar = new n1b(context, false, false, sx3Var.K0, false);
            n1bVar.a(0, md6.M0(2131750757, null));
            l89 l89Var = new l89(-1, -2);
            ((ViewGroup.MarginLayoutParams) l89Var).topMargin = pm.M(2.5f);
            ((ViewGroup.MarginLayoutParams) l89Var).bottomMargin = pm.M(5.5f);
            n1bVar.setLayoutParams(l89Var);
            view = n1bVar;
        } else {
            ew2 ew2Var = new ew2(bx3Var.getContext());
            ew2Var.getPhotoImage().k0(7);
            if (ew2Var.h0 == null) {
                u51 u51Var = new u51(ew2Var, 1.0f, 3.0f);
                u51Var.e = (byte) 120;
                ew2Var.h0 = u51Var;
            }
            ew2Var.setIsKeyboard(true);
            ew2Var.setCanPreviewGif(true);
            view = ew2Var;
        }
        return new k79(view);
    }
}
