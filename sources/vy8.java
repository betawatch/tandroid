// default package

import android.graphics.Point;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class vy8 implements wjf, xjf {
    public final /* synthetic */ cz8 a;

    public /* synthetic */ vy8(cz8 cz8Var) {
        this.a = cz8Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v25, types: [org.telegram.messenger.ImageReceiver] */
    /* JADX WARN: Type inference failed for: r0v68, types: [wx5] */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.lang.Object, wx5] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v32 */
    /* JADX WARN: Type inference failed for: r8v3, types: [android.view.View, android.widget.ScrollView, mk3] */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v23 */
    /* JADX WARN: Type inference failed for: r9v3, types: [boolean, byte] */
    @Override // xjf
    public final Boolean f(aff affVar, View view, Integer num, Float f, Float f2) {
        ?? r6;
        cz8 cz8Var;
        etc etcVar;
        x15 x15Var;
        final cz8 cz8Var2;
        final etc etcVar2;
        x15 x15Var2;
        ?? r9;
        String str;
        byte b;
        int i;
        int i2;
        boolean z;
        String str2;
        int i3;
        int i4;
        String M0;
        int i5;
        x15 x15Var3;
        int i6;
        boolean z2;
        etc etcVar3;
        cz8 cz8Var3 = this.a;
        int i7 = cz8Var3.b;
        sja sjaVar = cz8Var3.a;
        boolean z3 = false;
        int i8 = 0;
        if (cz8Var3.e != null) {
            if (view instanceof x15) {
                Object obj = affVar.H;
                if (obj instanceof etc) {
                    x15 x15Var4 = (x15) view;
                    etc etcVar4 = (etc) obj;
                    e eVar = sjaVar.a;
                    b0b b0bVar = sjaVar.e;
                    ?? L = wx5.L(eVar, view);
                    sjaVar.N = L;
                    byte b2 = 3;
                    if (b0bVar.h()) {
                        if (!cz8Var3.d) {
                            b0bVar.d().size();
                        }
                        ?? M = L.M();
                        M.b(R.drawable.ic_ab_back, rf6.M0(2131753710, null), new po1(L, b2), false);
                        M.k();
                        ?? mk3Var = new mk3(cz8Var3.getContext(), (byte) 6);
                        LinearLayout linearLayout = new LinearLayout(cz8Var3.getContext());
                        mk3Var.addView(linearLayout);
                        linearLayout.setOrientation(1);
                        boolean z4 = true;
                        M.r(mk3Var, g2i.o(-1, -2));
                        if (b0bVar.d().size() + 1 < gg7.w1(i7).r4.G.f()) {
                            c8 c8Var = new c8(0, cz8Var3.c, cz8Var3.getContext(), false, false);
                            c8Var.setPadding(pm.M(18.0f), 0, pm.M(18.0f), 0);
                            int i9 = ave.y8;
                            c8Var.c(i9, ave.z8);
                            c8Var.i(0.12f, i9);
                            c8Var.k(rf6.M0(2131749976, null), R.drawable.menu_folder_add, null);
                            c8Var.setOnClickListener(new v05(cz8Var3, L, etcVar4, (byte) 17));
                            linearLayout.addView(c8Var, g2i.o(-1, -2));
                        }
                        ArrayList d = b0bVar.d();
                        int size = d.size();
                        int i10 = 0;
                        LinearLayout linearLayout2 = linearLayout;
                        while (i10 < size) {
                            int i11 = i10 + 1;
                            kxc kxcVar = (kxc) d.get(i10);
                            ArrayList arrayList = b0bVar.e(kxcVar.collection_id).l;
                            int size2 = arrayList.size();
                            while (true) {
                                if (i8 >= size2) {
                                    x15Var3 = x15Var4;
                                    i6 = size;
                                    z2 = false;
                                    break;
                                }
                                Object obj2 = arrayList.get(i8);
                                i8++;
                                x15Var3 = x15Var4;
                                if (l0b.h((etc) obj2, etcVar4)) {
                                    i6 = size;
                                    z2 = z4;
                                    break;
                                }
                                x15Var4 = x15Var3;
                            }
                            c8 c8Var2 = new c8(2, cz8Var3.c, cz8Var3.getContext(), false, false);
                            c8Var2.setChecked(z2);
                            cz8 cz8Var4 = cz8Var3;
                            c8Var2.setPadding(pm.M(18.0f), 0, pm.M(18.0f), 0);
                            int i12 = ave.y8;
                            c8Var2.c(i12, ave.z8);
                            c8Var2.i(0.12f, i12);
                            if (kxcVar.icon != null) {
                                az8 az8Var = new az8(3, i7, kxcVar.icon);
                                ImageView imageView = c8Var2.getImageView();
                                etcVar3 = etcVar4;
                                imageView.addOnAttachStateChangeListener(new ie(az8Var, z4 ? (byte) 1 : (byte) 0));
                                c8Var2.k(kxcVar.title, 0, az8Var);
                            } else {
                                etcVar3 = etcVar4;
                                c8Var2.k(kxcVar.title, R.drawable.msg_folders, null);
                            }
                            ArrayList arrayList2 = d;
                            int i13 = i6;
                            LinearLayout linearLayout3 = linearLayout2;
                            etc etcVar5 = etcVar3;
                            c8Var2.setOnClickListener(new l87(cz8Var4, z2, kxcVar, etcVar5, L, (byte) 1));
                            linearLayout3.addView(c8Var2, g2i.o(-1, -2));
                            cz8Var3 = cz8Var4;
                            etcVar4 = etcVar5;
                            d = arrayList2;
                            i10 = i11;
                            size = i13;
                            z4 = true;
                            i8 = 0;
                            linearLayout2 = linearLayout3;
                            x15Var4 = x15Var3;
                        }
                        cz8Var = cz8Var3;
                        etcVar = etcVar4;
                        x15Var = x15Var4;
                        L.b(R.drawable.msg_addfolder, rf6.M0(2131750275, null), new y20(L, M, (byte) 9), false);
                        L.k();
                    } else {
                        cz8Var = cz8Var3;
                        etcVar = etcVar4;
                        x15Var = x15Var4;
                    }
                    if (etcVar.gift instanceof nxc) {
                        if (!sjaVar.c() || cz8Var.d || (etcVar.unsaved && etcVar.pinned_to_top)) {
                            cz8Var2 = cz8Var;
                            etcVar2 = etcVar;
                            x15Var2 = x15Var;
                            z = true;
                            z = true;
                            z = true;
                            str = null;
                            if (sjaVar.c() && cz8Var2.d) {
                                L.b(R.drawable.tabs_reorder, rf6.M0(2131749910, null), new sy8(cz8Var2, z ? (byte) 1 : (byte) 0), false);
                            }
                        } else {
                            if (etcVar.pinned_to_top) {
                                str = null;
                                M0 = rf6.M0(2131749750, null);
                                i5 = R.drawable.msg_unpin;
                            } else {
                                str = null;
                                M0 = rf6.M0(2131749955, null);
                                i5 = R.drawable.msg_pin;
                            }
                            cz8 cz8Var5 = cz8Var;
                            int i14 = i5;
                            cz8Var2 = cz8Var5;
                            etcVar2 = etcVar;
                            x15Var2 = x15Var;
                            z = true;
                            L.b(i14, M0, new pu8((Object) cz8Var2, (Object) etcVar2, (Object) x15Var2, (Object) view, (byte) 6), false);
                            L.l(R.drawable.tabs_reorder, rf6.M0(2131749910, str), new sy8(cz8Var2, (byte) 0), etcVar2.pinned_to_top);
                        }
                        fwc fwcVar = etcVar2.gift;
                        nxc nxcVar = (nxc) fwcVar;
                        if (fwcVar.slug != null) {
                            str2 = gg7.w1(i7).S2 + "/nft/" + etcVar2.gift.slug;
                        } else {
                            str2 = str;
                        }
                        if (zxa.H1(i7, nth.n(nxcVar.owner_id))) {
                            if (zxa.J1(i7, nxcVar)) {
                                i3 = R.drawable.menu_takeoff;
                                i4 = 2131749745;
                            } else {
                                i3 = R.drawable.menu_wear;
                                i4 = 2131749708;
                            }
                            final byte b3 = 0;
                            L.b(i3, rf6.M0(i4, str), new Runnable() { // from class: ty8
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b4 = b3;
                                    etc etcVar6 = etcVar2;
                                    switch (b4) {
                                        case 0:
                                            cz8 cz8Var6 = cz8Var2;
                                            bz8 bz8Var = new bz8(cz8Var6, cz8Var6.getContext(), cz8Var6.b, cz8Var6.a.c, cz8Var6.c, (byte) 0);
                                            bz8Var.n2(etcVar6, null);
                                            bz8Var.F2(false);
                                            break;
                                        case 1:
                                            cz8 cz8Var7 = cz8Var2;
                                            bz8 bz8Var2 = new bz8(cz8Var7, cz8Var7.getContext(), cz8Var7.b, cz8Var7.a.c, cz8Var7.c, (byte) 1);
                                            bz8Var2.n2(etcVar6, null);
                                            bz8Var2.O1();
                                            break;
                                        default:
                                            cz8 cz8Var8 = cz8Var2;
                                            bz8 bz8Var3 = new bz8(cz8Var8, cz8Var8.getContext(), cz8Var8.b, cz8Var8.a.c, cz8Var8.c, (byte) 2);
                                            bz8Var3.n2(etcVar6, null);
                                            bz8Var3.b2();
                                            break;
                                    }
                                }
                            }, false);
                        }
                        L.l(R.drawable.msg_link2, rf6.M0(2131751685, str), new as8(cz8Var2, str2, (byte) 26), str2 != null ? z ? 1 : 0 : false);
                        boolean z5 = str2 != null ? z ? 1 : 0 : false;
                        String M02 = rf6.M0(2131744982, str);
                        final byte b4 = z ? (byte) 1 : (byte) 0;
                        L.l(R.drawable.msg_share, M02, new Runnable() { // from class: ty8
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b42 = b4;
                                etc etcVar6 = etcVar2;
                                switch (b42) {
                                    case 0:
                                        cz8 cz8Var6 = cz8Var2;
                                        bz8 bz8Var = new bz8(cz8Var6, cz8Var6.getContext(), cz8Var6.b, cz8Var6.a.c, cz8Var6.c, (byte) 0);
                                        bz8Var.n2(etcVar6, null);
                                        bz8Var.F2(false);
                                        break;
                                    case 1:
                                        cz8 cz8Var7 = cz8Var2;
                                        bz8 bz8Var2 = new bz8(cz8Var7, cz8Var7.getContext(), cz8Var7.b, cz8Var7.a.c, cz8Var7.c, (byte) 1);
                                        bz8Var2.n2(etcVar6, null);
                                        bz8Var2.O1();
                                        break;
                                    default:
                                        cz8 cz8Var8 = cz8Var2;
                                        bz8 bz8Var3 = new bz8(cz8Var8, cz8Var8.getContext(), cz8Var8.b, cz8Var8.a.c, cz8Var8.c, (byte) 2);
                                        bz8Var3.n2(etcVar6, null);
                                        bz8Var3.b2();
                                        break;
                                }
                            }
                        }, z5);
                        r9 = z;
                    } else {
                        cz8Var2 = cz8Var;
                        etcVar2 = etcVar;
                        x15Var2 = x15Var;
                        r9 = 1;
                        r9 = 1;
                        r9 = 1;
                        str = null;
                        if (sjaVar.c() && cz8Var2.d) {
                            L.b(R.drawable.tabs_reorder, rf6.M0(2131749910, null), new sy8(cz8Var2, (byte) 3), false);
                        }
                    }
                    if (zxa.H1(i7, sjaVar.c)) {
                        if (etcVar2.unsaved) {
                            i = R.drawable.msg_message;
                            i2 = 2131749847;
                        } else {
                            i = R.drawable.menu_hide_gift;
                            i2 = 2131750065;
                        }
                        b = 0;
                        L.b(i, rf6.M0(i2, str), new yy8(cz8Var2, etcVar2, x15Var2, b), false);
                    } else {
                        b = 0;
                    }
                    fwc fwcVar2 = etcVar2.gift;
                    if (fwcVar2 instanceof nxc) {
                        final byte b5 = 2;
                        L.l(R.drawable.menu_transfer, rf6.M0(2131749784, str), new Runnable() { // from class: ty8
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b42 = b5;
                                etc etcVar6 = etcVar2;
                                switch (b42) {
                                    case 0:
                                        cz8 cz8Var6 = cz8Var2;
                                        bz8 bz8Var = new bz8(cz8Var6, cz8Var6.getContext(), cz8Var6.b, cz8Var6.a.c, cz8Var6.c, (byte) 0);
                                        bz8Var.n2(etcVar6, null);
                                        bz8Var.F2(false);
                                        break;
                                    case 1:
                                        cz8 cz8Var7 = cz8Var2;
                                        bz8 bz8Var2 = new bz8(cz8Var7, cz8Var7.getContext(), cz8Var7.b, cz8Var7.a.c, cz8Var7.c, (byte) 1);
                                        bz8Var2.n2(etcVar6, null);
                                        bz8Var2.O1();
                                        break;
                                    default:
                                        cz8 cz8Var8 = cz8Var2;
                                        bz8 bz8Var3 = new bz8(cz8Var8, cz8Var8.getContext(), cz8Var8.b, cz8Var8.a.c, cz8Var8.c, (byte) 2);
                                        bz8Var3.n2(etcVar6, null);
                                        bz8Var3.b2();
                                        break;
                                }
                            }
                        }, nth.n(((nxc) fwcVar2).owner_id) == zhf.h(i7).e() ? r9 : b == true ? 1 : 0);
                    }
                    if (b0bVar.h() && cz8Var2.d) {
                        L.b(R.drawable.msg_removefolder, rf6.M0(2131749916, str), new yy8(cz8Var2, etcVar2, L, r9), r9);
                        L.H();
                        L.u();
                    }
                    r6 = b;
                    if (L.A() > 0) {
                        L.Y(5);
                        L.u = r9;
                        L.v = r9;
                        L.S = r9;
                        Point point = pm.q;
                        int min = Math.min(point.x, point.y);
                        L.U = min - pm.M(32.0f);
                        L.V = (int) (min * 0.6f);
                        L.g0 = r9;
                        L.o0 = r9;
                        L.c0();
                        x15Var2.H.getImageReceiver().u0(r9);
                        z3 = r9;
                    }
                    z3 = r6;
                }
            }
            r6 = 0;
            z3 = r6;
        }
        return Boolean.valueOf(z3);
    }

    @Override // wjf
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        aff affVar = (aff) obj;
        cz8 cz8Var = this.a;
        sja sjaVar = cz8Var.a;
        int i = cz8Var.b;
        if (cz8Var.e != null) {
            Object obj3 = affVar.H;
            if (obj3 instanceof etc) {
                etc etcVar = (etc) obj3;
                if (!cz8Var.h) {
                    zxa zxaVar = new zxa(cz8Var.getContext(), cz8Var.b, sjaVar.c, cz8Var.c, null);
                    zxaVar.o3 = new sy8(cz8Var, (byte) 2);
                    zxaVar.O2 = new ga8((Object) cz8Var, (Object) etcVar, (byte) 19);
                    zxaVar.n2(etcVar, cz8Var.e);
                    zxaVar.show();
                    return;
                }
                if (cz8Var.d || !(etcVar.gift instanceof nxc)) {
                    return;
                }
                boolean z = etcVar.pinned_to_top;
                boolean z2 = !z;
                if (!z && etcVar.unsaved) {
                    etcVar.unsaved = false;
                    tie tieVar = new tie();
                    tieVar.stargift = cz8Var.e.h(etcVar);
                    tieVar.unsave = etcVar.unsaved;
                    ConnectionsManager.getInstance(i).sendRequest(tieVar, null, 64);
                }
                if (cz8Var.e.r(etcVar, z2, true)) {
                    j41.b0(sjaVar.a).Q(R.raw.chats_infotip, 36, rf6.H(',', "GiftsPinLimit", gg7.w1(i).r4.b2.f())).j();
                }
                if (z) {
                    return;
                }
                cz8Var.f.B0(0);
            }
        }
    }
}
