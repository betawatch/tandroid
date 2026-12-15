// default package

import android.graphics.Point;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z29 implements xmc, ymc {
    public final /* synthetic */ g39 a;

    public /* synthetic */ z29(g39 g39Var) {
        this.a = g39Var;
    }

    @Override // ymc
    public final Boolean i(iic iicVar, View view, Integer num, Float f, Float f2) {
        boolean z;
        g39 g39Var;
        final TL_stars.SavedStarGift savedStarGift;
        k35 k35Var;
        final g39 g39Var2;
        k35 k35Var2;
        String str;
        boolean z2;
        int i;
        int i2;
        String str2;
        int i3;
        int i4;
        String M0;
        int i5;
        k35 k35Var3;
        boolean z3;
        TL_stars.SavedStarGift savedStarGift2;
        g39 g39Var3 = this.a;
        int i6 = g39Var3.b;
        mpa mpaVar = g39Var3.a;
        boolean z4 = false;
        int i7 = 0;
        if (g39Var3.e != null) {
            if (view instanceof k35) {
                Object obj = iicVar.H;
                if (obj instanceof TL_stars.SavedStarGift) {
                    k35 k35Var4 = (k35) view;
                    TL_stars.SavedStarGift savedStarGift3 = (TL_stars.SavedStarGift) obj;
                    e eVar = mpaVar.a;
                    u6b u6bVar = mpaVar.e;
                    t06 L = t06.L(eVar, view);
                    mpaVar.K = L;
                    byte b = 2;
                    if (u6bVar.h()) {
                        if (!g39Var3.d) {
                            u6bVar.d().size();
                        }
                        t06 M = L.M();
                        M.b(R.drawable.ic_ab_back, ii6.M0(2131753742, null), new uo1(L, b), false);
                        M.k();
                        ol3 ol3Var = new ol3(g39Var3.getContext(), (byte) 6);
                        LinearLayout linearLayout = new LinearLayout(g39Var3.getContext());
                        ol3Var.addView(linearLayout);
                        linearLayout.setOrientation(1);
                        boolean z5 = true;
                        M.r(ol3Var, j3f.o(-1, -2));
                        if (u6bVar.d().size() + 1 < mj7.s1(i6).n4.B.f()) {
                            c8 c8Var = new c8(0, g39Var3.c, g39Var3.getContext(), false, false);
                            c8Var.setPadding(bm.M(18.0f), 0, bm.M(18.0f), 0);
                            int i8 = eyb.y8;
                            c8Var.c(i8, eyb.z8);
                            c8Var.i(0.12f, i8);
                            c8Var.k(ii6.M0(2131750047, null), R.drawable.menu_folder_add, null);
                            c8Var.setOnClickListener(new ux4(g39Var3, L, savedStarGift3, (byte) 18));
                            linearLayout.addView(c8Var, j3f.o(-1, -2));
                        }
                        ArrayList d = u6bVar.d();
                        int size = d.size();
                        int i9 = 0;
                        LinearLayout linearLayout2 = linearLayout;
                        while (i9 < size) {
                            int i10 = i9 + 1;
                            TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) d.get(i9);
                            ArrayList arrayList = u6bVar.e(tL_starGiftCollection.collection_id).l;
                            int size2 = arrayList.size();
                            while (true) {
                                if (i7 >= size2) {
                                    k35Var3 = k35Var4;
                                    z3 = false;
                                    break;
                                }
                                Object obj2 = arrayList.get(i7);
                                i7++;
                                k35Var3 = k35Var4;
                                if (e7b.h((TL_stars.SavedStarGift) obj2, savedStarGift3)) {
                                    z3 = z5;
                                    break;
                                }
                                k35Var4 = k35Var3;
                            }
                            c8 c8Var2 = new c8(2, g39Var3.c, g39Var3.getContext(), false, false);
                            c8Var2.setChecked(z3);
                            g39 g39Var4 = g39Var3;
                            c8Var2.setPadding(bm.M(18.0f), 0, bm.M(18.0f), 0);
                            int i11 = eyb.y8;
                            c8Var2.c(i11, eyb.z8);
                            c8Var2.i(0.12f, i11);
                            if (tL_starGiftCollection.icon != null) {
                                e39 e39Var = new e39(3, i6, tL_starGiftCollection.icon);
                                ImageView imageView = c8Var2.getImageView();
                                savedStarGift2 = savedStarGift3;
                                imageView.addOnAttachStateChangeListener(new id(e39Var, z5 ? (byte) 1 : (byte) 0));
                                c8Var2.k(tL_starGiftCollection.title, 0, e39Var);
                            } else {
                                savedStarGift2 = savedStarGift3;
                                c8Var2.k(tL_starGiftCollection.title, R.drawable.msg_folders, null);
                            }
                            ArrayList arrayList2 = d;
                            LinearLayout linearLayout3 = linearLayout2;
                            TL_stars.SavedStarGift savedStarGift4 = savedStarGift2;
                            c8Var2.setOnClickListener(new pb7(g39Var4, z3, tL_starGiftCollection, savedStarGift4, L, (byte) 1));
                            linearLayout3.addView(c8Var2, j3f.o(-1, -2));
                            linearLayout2 = linearLayout3;
                            savedStarGift3 = savedStarGift4;
                            g39Var3 = g39Var4;
                            d = arrayList2;
                            size = size;
                            i9 = i10;
                            k35Var4 = k35Var3;
                            z5 = true;
                            i7 = 0;
                        }
                        g39Var = g39Var3;
                        savedStarGift = savedStarGift3;
                        k35Var = k35Var4;
                        L.b(R.drawable.msg_addfolder, ii6.M0(2131750346, null), new j20(L, M, (byte) 9), false);
                        L.k();
                    } else {
                        g39Var = g39Var3;
                        savedStarGift = savedStarGift3;
                        k35Var = k35Var4;
                    }
                    if (savedStarGift.gift instanceof TL_stars.TL_starGiftUnique) {
                        if (!mpaVar.c() || g39Var.d || (savedStarGift.unsaved && savedStarGift.pinned_to_top)) {
                            g39Var2 = g39Var;
                            k35Var2 = k35Var;
                            str = null;
                            if (mpaVar.c() && g39Var2.d) {
                                L.b(R.drawable.tabs_reorder, ii6.M0(2131749981, null), new w29(g39Var2, (byte) 1), false);
                            }
                        } else {
                            if (savedStarGift.pinned_to_top) {
                                str = null;
                                M0 = ii6.M0(2131749821, null);
                                i5 = R.drawable.msg_unpin;
                            } else {
                                str = null;
                                M0 = ii6.M0(2131750026, null);
                                i5 = R.drawable.msg_pin;
                            }
                            g39 g39Var5 = g39Var;
                            int i12 = i5;
                            g39Var2 = g39Var5;
                            k35Var2 = k35Var;
                            L.b(i12, M0, new gy8((Object) g39Var2, (Object) savedStarGift, (Object) k35Var2, (Object) view, (byte) 6), false);
                            L.l(R.drawable.tabs_reorder, ii6.M0(2131749981, str), new w29(g39Var2, (byte) 0), savedStarGift.pinned_to_top);
                        }
                        TL_stars.StarGift starGift = savedStarGift.gift;
                        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                        if (starGift.slug != null) {
                            str2 = mj7.s1(i6).P2 + "/nft/" + savedStarGift.gift.slug;
                        } else {
                            str2 = str;
                        }
                        if (t4b.D1(i6, si3.n(tL_starGiftUnique.owner_id))) {
                            if (t4b.F1(i6, tL_starGiftUnique)) {
                                i3 = R.drawable.menu_takeoff;
                                i4 = 2131749816;
                            } else {
                                i3 = R.drawable.menu_wear;
                                i4 = 2131749779;
                            }
                            final byte b2 = 0;
                            L.b(i3, ii6.M0(i4, str), new Runnable() { // from class: x29
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b3 = b2;
                                    TL_stars.SavedStarGift savedStarGift5 = savedStarGift;
                                    switch (b3) {
                                        case 0:
                                            g39 g39Var6 = g39Var2;
                                            f39 f39Var = new f39(g39Var6, g39Var6.getContext(), g39Var6.b, g39Var6.a.c, eyb.a1(g39Var6.c), (byte) 0);
                                            f39Var.j2(savedStarGift5, null);
                                            f39Var.x2(false);
                                            break;
                                        case 1:
                                            g39 g39Var7 = g39Var2;
                                            f39 f39Var2 = new f39(g39Var7, g39Var7.getContext(), g39Var7.b, g39Var7.a.c, eyb.a1(g39Var7.c), (byte) 1);
                                            f39Var2.j2(savedStarGift5, null);
                                            f39Var2.K1();
                                            break;
                                        default:
                                            g39 g39Var8 = g39Var2;
                                            f39 f39Var3 = new f39(g39Var8, g39Var8.getContext(), g39Var8.b, g39Var8.a.c, eyb.a1(g39Var8.c), (byte) 2);
                                            f39Var3.j2(savedStarGift5, null);
                                            f39Var3.X1();
                                            break;
                                    }
                                }
                            }, false);
                        }
                        L.l(R.drawable.msg_link2, ii6.M0(2131751721, str), new xz8((Object) g39Var2, (Object) str2, (byte) 7), str2 != null);
                        final byte b3 = 1;
                        L.l(R.drawable.msg_share, ii6.M0(2131745093, str), new Runnable() { // from class: x29
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b32 = b3;
                                TL_stars.SavedStarGift savedStarGift5 = savedStarGift;
                                switch (b32) {
                                    case 0:
                                        g39 g39Var6 = g39Var2;
                                        f39 f39Var = new f39(g39Var6, g39Var6.getContext(), g39Var6.b, g39Var6.a.c, eyb.a1(g39Var6.c), (byte) 0);
                                        f39Var.j2(savedStarGift5, null);
                                        f39Var.x2(false);
                                        break;
                                    case 1:
                                        g39 g39Var7 = g39Var2;
                                        f39 f39Var2 = new f39(g39Var7, g39Var7.getContext(), g39Var7.b, g39Var7.a.c, eyb.a1(g39Var7.c), (byte) 1);
                                        f39Var2.j2(savedStarGift5, null);
                                        f39Var2.K1();
                                        break;
                                    default:
                                        g39 g39Var8 = g39Var2;
                                        f39 f39Var3 = new f39(g39Var8, g39Var8.getContext(), g39Var8.b, g39Var8.a.c, eyb.a1(g39Var8.c), (byte) 2);
                                        f39Var3.j2(savedStarGift5, null);
                                        f39Var3.X1();
                                        break;
                                }
                            }
                        }, str2 != null);
                    } else {
                        g39Var2 = g39Var;
                        k35Var2 = k35Var;
                        str = null;
                        if (mpaVar.c() && g39Var2.d) {
                            L.b(R.drawable.tabs_reorder, ii6.M0(2131749981, null), new w29(g39Var2, (byte) 3), false);
                        }
                    }
                    if (t4b.D1(i6, mpaVar.c)) {
                        if (savedStarGift.unsaved) {
                            i = R.drawable.msg_message;
                            i2 = 2131749918;
                        } else {
                            i = R.drawable.menu_hide_gift;
                            i2 = 2131750136;
                        }
                        z = false;
                        L.b(i, ii6.M0(i2, str), new va8((Object) g39Var2, (Object) savedStarGift, (Object) k35Var2, (byte) 20), false);
                    } else {
                        z = false;
                    }
                    TL_stars.StarGift starGift2 = savedStarGift.gift;
                    if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                        final byte b4 = 2;
                        L.l(R.drawable.menu_transfer, ii6.M0(2131749855, str), new Runnable() { // from class: x29
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b32 = b4;
                                TL_stars.SavedStarGift savedStarGift5 = savedStarGift;
                                switch (b32) {
                                    case 0:
                                        g39 g39Var6 = g39Var2;
                                        f39 f39Var = new f39(g39Var6, g39Var6.getContext(), g39Var6.b, g39Var6.a.c, eyb.a1(g39Var6.c), (byte) 0);
                                        f39Var.j2(savedStarGift5, null);
                                        f39Var.x2(false);
                                        break;
                                    case 1:
                                        g39 g39Var7 = g39Var2;
                                        f39 f39Var2 = new f39(g39Var7, g39Var7.getContext(), g39Var7.b, g39Var7.a.c, eyb.a1(g39Var7.c), (byte) 1);
                                        f39Var2.j2(savedStarGift5, null);
                                        f39Var2.K1();
                                        break;
                                    default:
                                        g39 g39Var8 = g39Var2;
                                        f39 f39Var3 = new f39(g39Var8, g39Var8.getContext(), g39Var8.b, g39Var8.a.c, eyb.a1(g39Var8.c), (byte) 2);
                                        f39Var3.j2(savedStarGift5, null);
                                        f39Var3.X1();
                                        break;
                                }
                            }
                        }, si3.n(((TL_stars.TL_starGiftUnique) starGift2).owner_id) == glc.h(i6).e() ? true : z);
                    }
                    if (u6bVar.h() && g39Var2.d) {
                        z2 = true;
                        L.b(R.drawable.msg_removefolder, ii6.M0(2131749987, str), new va8((Object) g39Var2, (Object) savedStarGift, (Object) L, (byte) 21), true);
                        L.H();
                        L.u();
                    } else {
                        z2 = true;
                    }
                    if (L.A() > 0) {
                        L.Y(5);
                        L.u = z2;
                        L.v = z2;
                        L.S = z2;
                        Point point = bm.q;
                        int min = Math.min(point.x, point.y);
                        L.U = min - bm.M(32.0f);
                        L.V = (int) (min * 0.6f);
                        L.g0 = true;
                        L.o0 = true;
                        L.c0();
                        k35Var2.E.getImageReceiver().w0(true);
                        z4 = true;
                    }
                    z4 = z;
                }
            }
            z = false;
            z4 = z;
        }
        return Boolean.valueOf(z4);
    }

    @Override // xmc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        iic iicVar = (iic) obj;
        g39 g39Var = this.a;
        mpa mpaVar = g39Var.a;
        int i = g39Var.b;
        if (g39Var.e != null) {
            Object obj3 = iicVar.H;
            if (obj3 instanceof TL_stars.SavedStarGift) {
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj3;
                if (!g39Var.h) {
                    t4b t4bVar = new t4b(g39Var.getContext(), g39Var.b, mpaVar.c, eyb.a1(g39Var.c), null);
                    t4bVar.i3 = new w29(g39Var, (byte) 2);
                    t4bVar.L2 = new qe8((Object) g39Var, (Object) savedStarGift, (byte) 16);
                    t4bVar.j2(savedStarGift, g39Var.e);
                    t4bVar.show();
                    return;
                }
                if (g39Var.d || !(savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
                    return;
                }
                boolean z = savedStarGift.pinned_to_top;
                boolean z2 = !z;
                if (!z && savedStarGift.unsaved) {
                    savedStarGift.unsaved = false;
                    TL_stars.saveStarGift savestargift = new TL_stars.saveStarGift();
                    savestargift.stargift = g39Var.e.h(savedStarGift);
                    savestargift.unsave = savedStarGift.unsaved;
                    ConnectionsManager.getInstance(i).sendRequest(savestargift, null, 64);
                }
                if (g39Var.e.r(savedStarGift, z2, true)) {
                    m41.b0(mpaVar.a).Q(R.raw.chats_infotip, 36, ii6.H(',', "GiftsPinLimit", mj7.s1(i).n4.S1.f())).j();
                }
                if (z) {
                    return;
                }
                g39Var.f.A0(0);
            }
        }
    }
}
