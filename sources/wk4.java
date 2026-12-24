// default package

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.ContactsActivity;
import org.telegram.ui.LanguageSelectActivity;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.ProxyListActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wk4 implements ph9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ wk4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0, types: [byte] */
    /* JADX WARN: Type inference failed for: r13v1, types: [int] */
    /* JADX WARN: Type inference failed for: r13v2, types: [int] */
    /* JADX WARN: Type inference failed for: r1v121, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v10, types: [java.util.ArrayList] */
    @Override // ph9
    public final void e(int i, View view) {
        om3 om3Var;
        vj7 vj7Var;
        int i2;
        int i3;
        String str;
        kd kdVar;
        int i4;
        List list;
        int i5;
        int i6;
        boolean z;
        boolean z2;
        jw8 jw8Var;
        TLRPC.Document document;
        qa9 qa9Var;
        byte b = this.a;
        int i7 = 3;
        byte b2 = 10;
        boolean z3 = true;
        ?? r13 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                yk4 yk4Var = (yk4) obj;
                uv2 uv2Var = yk4Var.p1;
                ArrayList arrayList = ((yk4) yk4Var.j1.e).q1;
                vj7 vj7Var2 = i < arrayList.size() ? (vj7) arrayList.get(i) : null;
                boolean z4 = view instanceof ly0 ? ((ly0) view).e : false;
                om3 om3Var2 = (om3) ((ui2) uv2Var.b).b;
                ArrayList arrayList2 = om3Var2.K2;
                ArrayList z0 = yk4.z0(om3Var2, vj7Var2, arrayList2, true, false);
                if (!z4) {
                    int size = z0.size() + (vj7Var2 != null ? vj7Var2.h.size() : 0);
                    if ((size > om3Var2.getMessagesController().n4.q1.f() && !om3Var2.getUserConfig().p()) || size > om3Var2.getMessagesController().n4.r1.f()) {
                        Context context = om3Var2.fragmentView.getContext();
                        i2 = ((e) om3Var2).currentAccount;
                        om3Var2.showDialog(new qb6(4, i2, null, context, om3Var2));
                        yk4Var.dismiss();
                        return;
                    }
                }
                if (vj7Var2 != null) {
                    LongSparseIntArray longSparseIntArray = vj7Var2.j;
                    if (z4) {
                        for (int i8 = 0; i8 < arrayList2.size(); i8++) {
                            vj7Var2.i.add((Long) arrayList2.get(i8));
                            vj7Var2.h.remove(arrayList2.get(i8));
                        }
                        vj7 vj7Var3 = vj7Var2;
                        kj4.A0(vj7Var3, vj7Var2.g, vj7Var2.b, vj7Var2.c, vj7Var2.n, vj7Var2.m, vj7Var2.h, vj7Var2.i, longSparseIntArray, false, false, true, true, false, om3Var2, null);
                        long longValue = arrayList2.size() == 1 ? ((Long) arrayList2.get(0)).longValue() : 0L;
                        UndoView w3 = om3Var2.w3();
                        if (w3 != null) {
                            w3.k(longValue, 21, Integer.valueOf(arrayList2.size()), vj7Var3, null, null);
                        }
                        om3Var = om3Var2;
                    } else {
                        if (z0.isEmpty()) {
                            vj7Var = vj7Var2;
                        } else {
                            for (int i9 = 0; i9 < z0.size(); i9++) {
                                vj7Var2.i.remove(z0.get(i9));
                            }
                            vj7Var2.h.addAll(z0);
                            vj7Var = vj7Var2;
                            kj4.A0(vj7Var, vj7Var2.g, vj7Var2.b, vj7Var2.c, vj7Var2.n, vj7Var2.m, vj7Var2.h, vj7Var2.i, longSparseIntArray, false, false, true, true, false, om3Var2, null);
                        }
                        om3Var = om3Var2;
                        long longValue2 = z0.size() == 1 ? ((Long) z0.get(0)).longValue() : 0L;
                        UndoView w32 = om3Var.w3();
                        if (w32 != null) {
                            w32.k(longValue2, 20, Integer.valueOf(z0.size()), vj7Var, null, null);
                        }
                    }
                } else {
                    om3Var = om3Var2;
                    om3Var.presentFragment(new kj4(null, z0));
                }
                om3Var.A3(true);
                yk4Var.dismiss();
                return;
            case 1:
                hp4 hp4Var = (hp4) obj;
                Runnable runnable = ((zo4) hp4Var.F.get(i)).c;
                if (runnable != null) {
                    runnable.run();
                    hp4Var.c(false);
                    return;
                }
                return;
            case 2:
                mr4 mr4Var = (mr4) obj;
                ArrayList arrayList3 = mr4Var.X1;
                ArrayList arrayList4 = mr4Var.Z1;
                if (!(view instanceof xj5) || (i3 = (i - 1) - mr4Var.i2) < 0 || i3 >= arrayList3.size()) {
                    return;
                }
                long n = qi3.n((TLRPC.Peer) arrayList3.get(i3));
                if (!arrayList4.contains(Long.valueOf(n))) {
                    arrayList4.add(Long.valueOf(n));
                    ((xj5) view).c(true, true);
                } else {
                    if (mr4Var.Y1.contains(Long.valueOf(n))) {
                        int i10 = -mr4Var.t2;
                        mr4Var.t2 = i10;
                        bm.E3(i10, view, null);
                        cy0.E.a();
                        ArrayList arrayList5 = new ArrayList();
                        e eVar = mr4Var.n1;
                        if (n >= 0) {
                            arrayList5.add(eVar.getMessagesController().Z1(Long.valueOf(n)));
                            str = "beep boop.";
                        } else {
                            TLRPC.Chat M0 = eVar.getMessagesController().M0(Long.valueOf(-n));
                            String M02 = bf2.V(M0) ? wi6.M0(2131750627, null) : wi6.M0(2131750628, null);
                            arrayList5.add(M0);
                            str = M02;
                        }
                        if (mr4Var.u2 != n || System.currentTimeMillis() - mr4Var.v2 > 1500) {
                            mr4Var.u2 = n;
                            mr4Var.v2 = System.currentTimeMillis();
                            b41 g = new j41(mr4Var.b2, null).g(str, arrayList5);
                            g.j = 1500;
                            g.j();
                            return;
                        }
                        return;
                    }
                    arrayList4.remove(Long.valueOf(n));
                    ((xj5) view).c(false, true);
                }
                mr4Var.Y0(true);
                mr4Var.Z0();
                mr4Var.U0(false);
                return;
            case 3:
                i15 i15Var = (i15) obj;
                ?? r3 = i15Var.j1;
                HashSet hashSet = i15Var.k1;
                if (i15Var.K1 || (view instanceof d15)) {
                    return;
                }
                if (i != 0) {
                    e15 e15Var = (e15) r3.get(i - 1);
                    if (!hashSet.remove(Long.valueOf(e15Var.a))) {
                        if (hashSet.size() >= i15Var.n1) {
                            bm.E3(-3.0f, view, null);
                            try {
                                view.performHapticFeedback(3);
                            } catch (Throwable unused) {
                            }
                            String str2 = i15Var.o1;
                            if (str2 == null || (kdVar = i15Var.E1) == null) {
                                return;
                            }
                            new j41(kdVar, i15Var.H0).Q(R.raw.chats_infotip, 36, str2).j();
                            return;
                        }
                        hashSet.add(Long.valueOf(e15Var.a));
                    }
                } else {
                    if (i15Var.n1 != Integer.MAX_VALUE) {
                        return;
                    }
                    boolean z02 = i15Var.z0();
                    int size2 = r3.size();
                    while (r13 < size2) {
                        Object obj2 = r3.get(r13);
                        r13++;
                        Long valueOf = Long.valueOf(((e15) obj2).a);
                        if (z02) {
                            hashSet.remove(valueOf);
                        } else {
                            hashSet.add(valueOf);
                        }
                    }
                }
                i15Var.D0();
                return;
            case 4:
                zj5 zj5Var = (zj5) obj;
                if (zj5Var.getParentActivity() != null) {
                    if (i == zj5Var.n || i == 0) {
                        if (zj5Var.f != null) {
                            try {
                                ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", zj5Var.f.link));
                                j41.j(zj5Var).j();
                                return;
                            } catch (Exception e) {
                                zf4.g(e, true);
                                return;
                            }
                        }
                        return;
                    }
                    if (i != zj5Var.s) {
                        if (i == zj5Var.r) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(zj5Var.getParentActivity());
                            alertDialog$Builder.a.U = wi6.M0(2131745615, null);
                            alertDialog$Builder.a.S = wi6.M0(2131745612, null);
                            alertDialog$Builder.j(wi6.M0(2131745613, null), new c45(zj5Var, b2));
                            alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                            zj5Var.showDialog(alertDialog$Builder.a);
                            return;
                        }
                        return;
                    }
                    if (zj5Var.f != null) {
                        try {
                            Intent intent = new Intent("android.intent.action.SEND");
                            intent.setType("text/plain");
                            intent.putExtra("android.intent.extra.TEXT", zj5Var.f.link);
                            zj5Var.getParentActivity().startActivityForResult(Intent.createChooser(intent, wi6.M0(2131748782, null)), 500);
                            return;
                        } catch (Exception e2) {
                            zf4.g(e2, true);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 5:
                ((kk5) obj).f0(i, view);
                return;
            case 6:
                pk5 pk5Var = (pk5) obj;
                if (i == pk5Var.Y1) {
                    pk5Var.W1.a.W0(true);
                    pk5Var.dismiss();
                    return;
                } else {
                    if (view instanceof xq6) {
                        xq6 xq6Var = (xq6) view;
                        if (pk5Var.V1.contains(Long.valueOf(xq6Var.getUserId()))) {
                            return;
                        }
                        pk5Var.W1.a.a1(xq6Var.getUserId(), true);
                        return;
                    }
                    return;
                }
            case 7:
                ((gz5) obj).e0(i, view);
                return;
            case 8:
                sm8 sm8Var = (sm8) obj;
                b68 b68Var = (b68) b68.a().get(i);
                sm8Var.V0.setTypeface(b68Var.a);
                hh8 e3 = hh8.e(sm8Var.r1);
                String str3 = b68Var.a;
                e3.j = str3;
                e3.a.edit().putString("typeface", str3).apply();
                e74 e74Var = sm8Var.t0;
                if (e74Var instanceof hyb) {
                    ((hyb) e74Var).setTypeface(b68Var);
                }
                sm8Var.w0(false);
                return;
            case 9:
                ((LanguageSelectActivity) obj).i0(i, view);
                return;
            case 10:
                qb6 qb6Var = (qb6) obj;
                HashSet hashSet2 = qb6Var.p2;
                if (view instanceof nb) {
                    nb nbVar = (nb) view;
                    TLRPC.Chat currentChannel = nbVar.getCurrentChannel();
                    if (hashSet2.contains(currentChannel)) {
                        hashSet2.remove(currentChannel);
                    } else {
                        hashSet2.add(currentChannel);
                    }
                    nbVar.r.a(hashSet2.contains(currentChannel), true);
                    qb6Var.r1();
                    return;
                }
                if (view instanceof xj5) {
                    if (qb6Var.P1 || !((i4 = qb6Var.Y1) == 11 || i4 == 34)) {
                        xj5 xj5Var = (xj5) view;
                        Object object = xj5Var.getObject();
                        if (!xj5Var.P) {
                            if (hashSet2.contains(object)) {
                                hashSet2.remove(object);
                            } else {
                                hashSet2.add(object);
                            }
                            xj5Var.c(hashSet2.contains(object), true);
                            qb6Var.r1();
                            return;
                        }
                        if (object instanceof TLRPC.User) {
                            long j = ((TLRPC.User) object).id;
                            int i11 = -qb6Var.L2;
                            qb6Var.L2 = i11;
                            bm.E3(i11, xj5Var, null);
                            cy0.E.a();
                            String l = j >= 0 ? moc.l(pk7.u1(qb6Var.a).Z1(Long.valueOf(j))) : "";
                            boolean P3 = pk7.u1(qb6Var.a).P3();
                            ViewGroup viewGroup = qb6Var.b;
                            (P3 ? new j41((FrameLayout) viewGroup, qb6Var.H0).Q(R.raw.star_premium_2, 36, bm.W2(wi6.a0(null, null, 2131743237, l))) : new j41((FrameLayout) viewGroup, qb6Var.H0).K(R.raw.star_premium_2, bm.W2(wi6.a0(null, null, 2131743237, l)), wi6.M0(2131743236, null), new ab6(qb6Var, r13))).j();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 11:
            case 12:
                ((e87) obj).h(view);
                return;
            case 13:
                ((fe7) obj).onBackPressed();
                return;
            case 14:
                pe7 pe7Var = (pe7) obj;
                int i12 = pe7Var.J;
                if (i < i12 || i >= pe7Var.K) {
                    return;
                }
                fc7 fc7Var = (fc7) pe7Var.y.get(i - i12);
                if (fc7Var.G4()) {
                    if (pe7Var.d0(fc7Var)) {
                        return;
                    }
                    pe7Var.getOrCreateStoryViewer().J(pe7Var.getParentActivity(), fc7Var.l, gib.a(pe7Var.f));
                    return;
                }
                long E0 = fc7.E0(fc7Var.k);
                Bundle bundle = new Bundle();
                if (qi3.D(E0)) {
                    bundle.putLong("user_id", E0);
                } else {
                    bundle.putLong("chat_id", -E0);
                }
                bundle.putInt("message_id", fc7Var.i1());
                bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                if (pe7Var.getMessagesController().C(bundle, pe7Var, null, null)) {
                    pe7Var.presentFragment(new zv1(bundle));
                    return;
                }
                return;
            case 15:
                k58 k58Var = (k58) obj;
                k58Var.j3.accept(Integer.valueOf(k58Var.i3.b(i)));
                hh8 hh8Var = k58Var.i3;
                hh8Var.c.put(Integer.valueOf(hh8Var.f), Integer.valueOf(hh8Var.b(i)));
                hh8Var.e = true;
                return;
            case 16:
                bnb bnbVar = (bnb) obj;
                b68 b68Var2 = (b68) b68.a().get(i);
                bnbVar.M0.setTypeface(b68Var2.a);
                hh8 e4 = hh8.e(bnbVar.i1);
                String str4 = b68Var2.a;
                e4.j = str4;
                e4.a.edit().putString("typeface", str4).apply();
                e74 e74Var2 = bnbVar.k0;
                if (e74Var2 instanceof hyb) {
                    ((hyb) e74Var2).setTypeface(b68Var2);
                }
                bnbVar.J0(false);
                return;
            case 17:
                ((PasscodeActivity) obj).t0(i, view);
                return;
            case 18:
                ne8 ne8Var = (ne8) obj;
                ne8Var.a(i, true);
                zd8 zd8Var = ne8Var.h;
                if (zd8Var != null) {
                    zd8Var.a(Integer.valueOf(i));
                    return;
                }
                return;
            case 19:
                rj8 rj8Var = (rj8) obj;
                ArrayList arrayList6 = rj8Var.n;
                ArrayList arrayList7 = rj8Var.f;
                mv6 mv6Var = rj8Var.K;
                if (mv6Var == null) {
                    boolean isEmpty = arrayList7.isEmpty();
                    list = arrayList7;
                    if (isEmpty) {
                        if (i < arrayList6.size()) {
                            String str5 = (String) arrayList6.get(i);
                            qj8 qj8Var = rj8Var.u0;
                            if (qj8Var != null) {
                                qj8Var.B(str5);
                                return;
                            }
                            rj8Var.Q.getSearchField().setText(str5);
                            rj8Var.Q.getSearchField().setSelection(str5.length());
                            rj8Var.g0(rj8Var.Q.getSearchField());
                            return;
                        }
                        if (i == arrayList6.size() + 1) {
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(rj8Var.getParentActivity());
                            alertDialog$Builder2.a.S = wi6.M0(2131752012, null);
                            alertDialog$Builder2.a.U = wi6.M0(2131752017, null);
                            alertDialog$Builder2.j(wi6.M0(2131752055, null), new kj8(rj8Var, r13));
                            alertDialog$Builder2.g(wi6.M0(2131752564, null), null);
                            de deVar = alertDialog$Builder2.a;
                            rj8Var.showDialog(deVar);
                            TextView textView = (TextView) deVar.d(-1);
                            if (textView != null) {
                                r1c.X(textView, p0c.k7, null);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                } else {
                    px4 px4Var = mv6Var.f;
                    list = px4Var != null ? new iy4(Collections.EMPTY_LIST, px4Var.e, mv6Var.g) : new ArrayList(mv6Var.e);
                }
                if (i < 0 || i >= list.size()) {
                    return;
                }
                t7 t7Var = rj8Var.Q;
                if (t7Var != null) {
                    bm.x1(t7Var.getSearchField());
                }
                if (rj8Var.Z) {
                    rj8Var.f0(view, list.get(i));
                    return;
                }
                byte b3 = rj8Var.U;
                if (b3 == 1 || b3 == 3) {
                    i5 = 1;
                } else {
                    if (b3 != 2) {
                        if (b3 == 10) {
                            i5 = 10;
                        } else if (rj8Var.V == null) {
                            i7 = 4;
                        } else {
                            i5 = 0;
                        }
                    }
                    i5 = i7;
                }
                PhotoViewer.s0().U1(null, rj8Var, null);
                PhotoViewer s0 = PhotoViewer.s0();
                int i13 = rj8Var.I;
                boolean z5 = rj8Var.J;
                s0.h = i13;
                s0.n = z5;
                PhotoViewer.s0().p1(list, i, i5, rj8Var.m0, rj8Var.y0, rj8Var.V);
                return;
            case 20:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                Drawable[] drawableArr = PhotoViewer.f9;
                if (!photoViewer.g7.isEmpty() && (i6 = photoViewer.O4) >= 0 && i6 < photoViewer.g7.size()) {
                    Object obj3 = photoViewer.g7.get(photoViewer.O4);
                    if (obj3 instanceof pv6) {
                        ((pv6) obj3).s = photoViewer.l0();
                    }
                }
                photoViewer.j5 = true;
                int indexOf = photoViewer.g7.indexOf(view.getTag());
                if (indexOf >= 0) {
                    photoViewer.O4 = -1;
                    photoViewer.L1(indexOf);
                }
                photoViewer.j5 = false;
                return;
            case 21:
                js8 js8Var = (js8) obj;
                boolean[] zArr = js8Var.x;
                if (i == js8Var.p0) {
                    js8Var.h0();
                    return;
                }
                if (view instanceof kxb) {
                    kxb kxbVar = (kxb) view;
                    boolean z6 = js8Var.M;
                    nrb nrbVar = js8Var.R;
                    if (nrbVar != null) {
                        nrbVar.f();
                    }
                    if (js8Var.J) {
                        int i14 = -js8Var.P;
                        js8Var.P = i14;
                        bm.E3(i14, kxbVar, null);
                        cy0.E.a();
                        return;
                    }
                    if (i == js8Var.s0) {
                        z = !js8Var.H;
                        js8Var.H = z;
                    } else {
                        int i15 = js8Var.v0;
                        if (i == i15) {
                            z = !js8Var.I;
                            js8Var.I = z;
                        } else {
                            if (i == js8Var.w0) {
                                z2 = !js8Var.K;
                                js8Var.K = z2;
                                js8Var.w0();
                                int i16 = js8Var.v0;
                                if (i16 >= 0 && i15 < 0) {
                                    js8Var.b.i(i16);
                                } else if (i15 >= 0 && i16 < 0) {
                                    js8Var.b.s(i15);
                                }
                            } else if (i == js8Var.t0) {
                                boolean z7 = js8Var.L;
                                z2 = !z7;
                                js8Var.L = z2;
                                if (!z7 && js8Var.M) {
                                    int i17 = js8Var.k0;
                                    js8Var.M = false;
                                    js8Var.w0();
                                    cj9 N = js8Var.c.N(js8Var.u0);
                                    if (N != null) {
                                        ((kxb) N.a).setChecked(false);
                                    } else {
                                        js8Var.b.g(js8Var.u0);
                                    }
                                    js8Var.b.q(i17, 2);
                                }
                            } else {
                                if (js8Var.O != 0) {
                                    return;
                                }
                                z = !js8Var.M;
                                js8Var.M = z;
                                int i18 = js8Var.k0;
                                js8Var.w0();
                                boolean z8 = js8Var.M;
                                hs8 hs8Var = js8Var.b;
                                if (z8) {
                                    hs8Var.p(js8Var.k0, 2);
                                } else {
                                    hs8Var.q(i18, 2);
                                }
                                if (js8Var.M && js8Var.L) {
                                    js8Var.L = false;
                                    cj9 N2 = js8Var.c.N(js8Var.t0);
                                    if (N2 != null) {
                                        ((kxb) N2.a).setChecked(false);
                                    } else {
                                        js8Var.b.g(js8Var.t0);
                                    }
                                }
                                if (js8Var.M) {
                                    int i19 = 0;
                                    boolean z9 = false;
                                    while (i19 < zArr.length) {
                                        if (z9) {
                                            zArr[i19] = false;
                                        } else if (zArr[i19]) {
                                            z9 = true;
                                        }
                                        i19++;
                                        z9 = z9;
                                    }
                                }
                            }
                            z = z2;
                        }
                    }
                    if (js8Var.N && !js8Var.M) {
                        js8Var.c.getChildCount();
                        js8Var.h.a();
                    }
                    for (int i20 = js8Var.o0; i20 < js8Var.o0 + js8Var.E; i20++) {
                        cj9 N3 = js8Var.c.N(i20);
                        if (N3 != null) {
                            View view2 = N3.a;
                            if (view2 instanceof ms8) {
                                ms8 ms8Var = (ms8) view2;
                                ms8Var.n(js8Var.M, true);
                                ms8Var.r.a(zArr[i20 - js8Var.o0], z6);
                                if (ms8Var.getTop() > bm.M(40.0f) && i == js8Var.u0 && !js8Var.N) {
                                    js8Var.h.c(ms8Var.getCheckBox());
                                    js8Var.N = true;
                                }
                            }
                        }
                    }
                    kxbVar.setChecked(z);
                    js8Var.k0();
                    return;
                }
                return;
            case 22:
                ((PremiumPreviewFragment) obj).u0(i, view);
                return;
            case 23:
                hw8 hw8Var = (hw8) obj;
                PremiumPreviewFragment premiumPreviewFragment = hw8Var.n;
                ArrayList arrayList8 = premiumPreviewFragment.d;
                ew8 ew8Var = hw8Var.e;
                if (view.isEnabled() && (view instanceof uw8)) {
                    uw8 uw8Var = (uw8) view;
                    premiumPreviewFragment.e = arrayList8.indexOf(uw8Var.getTier());
                    premiumPreviewFragment.z0(true);
                    uw8Var.c(true, true);
                    for (int i21 = 0; i21 < ew8Var.getChildCount(); i21++) {
                        View childAt = ew8Var.getChildAt(i21);
                        if (childAt instanceof uw8) {
                            uw8 uw8Var2 = (uw8) childAt;
                            if (uw8Var2.getTier() != uw8Var.getTier()) {
                                uw8Var2.c(false, true);
                            }
                        }
                    }
                    for (int i22 = 0; i22 < ew8Var.getHiddenChildCount(); i22++) {
                        View Z = ew8Var.Z(i22);
                        if (Z instanceof uw8) {
                            uw8 uw8Var3 = (uw8) Z;
                            if (uw8Var3.getTier() != uw8Var.getTier()) {
                                uw8Var3.c(false, true);
                            }
                        }
                    }
                    for (int i23 = 0; i23 < ew8Var.getCachedChildCount(); i23++) {
                        View S = ew8Var.S(i23);
                        if (S instanceof uw8) {
                            uw8 uw8Var4 = (uw8) S;
                            if (uw8Var4.getTier() != uw8Var.getTier()) {
                                uw8Var4.c(false, true);
                            }
                        }
                    }
                    for (int i24 = 0; i24 < ew8Var.getAttachedScrapChildCount(); i24++) {
                        View R = ew8Var.R(i24);
                        if (R instanceof uw8) {
                            uw8 uw8Var5 = (uw8) R;
                            if (uw8Var5.getTier() != uw8Var.getTier()) {
                                uw8Var5.c(false, true);
                            }
                        }
                    }
                    FrameLayout frameLayout = premiumPreviewFragment.K;
                    if (premiumPreviewFragment.getUserConfig().p() && ((jw8Var = premiumPreviewFragment.f) == null || jw8Var.a.months >= ((jw8) arrayList8.get(premiumPreviewFragment.e)).a.months || premiumPreviewFragment.q0)) {
                        z3 = false;
                    }
                    bm.V3(frameLayout, z3);
                    return;
                }
                return;
            case 24:
                fv8 fv8Var = (fv8) obj;
                if (view != null) {
                    fv8Var.H1(view, true);
                    fv8Var.l3 = false;
                    fv8Var.C0(0, view.getTop() - ((fv8Var.getMeasuredHeight() - view.getMeasuredHeight()) / 2), bm.H);
                    return;
                }
                return;
            case 25:
                ((PrivacyControlActivity) obj).I0(i, view);
                return;
            case 26:
                iy8 iy8Var = (iy8) obj;
                ?? r1 = iy8Var.E;
                if (i == iy8Var.x) {
                    de deVar2 = dk.L(iy8Var.getParentActivity(), wi6.M0(2131747506, null), wi6.M0(2131747507, null), wi6.M0(2131751554, null), new ft6((Object) iy8Var, (byte) 15), null).a;
                    deVar2.show();
                    deVar2.i();
                    return;
                }
                if (i != iy8Var.f) {
                    if (i < iy8Var.r || i >= iy8Var.s) {
                        return;
                    }
                    if (r1 != 1) {
                        throw null;
                    }
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("user_id", iy8Var.getMessagesController().z0.keyAt(i - iy8Var.r));
                    iy8Var.presentFragment(new ProfileActivity(bundle2, null));
                    return;
                }
                if (r1 != 1) {
                    Bundle j2 = xu2.j("isNeverShare", true);
                    if (r1 == 2) {
                        j2.putInt("chatAddType", 2);
                    }
                    pj5 pj5Var = new pj5(j2);
                    pj5Var.x = new gy8(iy8Var);
                    iy8Var.presentFragment(pj5Var);
                    return;
                }
                vi3 vi3Var = new vi3(null);
                vi3Var.d = new Paint();
                vi3Var.f = new ui3[2];
                vi3Var.x = true;
                Bundle bundle3 = new Bundle();
                bundle3.putBoolean("onlySelect", true);
                bundle3.putBoolean("checkCanWrite", false);
                bundle3.putBoolean("resetDelegate", false);
                bundle3.putInt("dialogsType", 9);
                om3 om3Var3 = new om3(bundle3);
                vi3Var.a = om3Var3;
                om3Var3.E2 = new ri3(vi3Var);
                om3Var3.onFragmentCreate();
                Bundle bundle4 = new Bundle();
                bundle4.putBoolean("onlyUsers", true);
                bundle4.putBoolean("destroyAfterSelect", true);
                bundle4.putBoolean("returnAsResult", true);
                bundle4.putBoolean("disableSections", true);
                bundle4.putBoolean("needFinishFragment", false);
                bundle4.putBoolean("resetDelegate", false);
                bundle4.putBoolean("allowSelf", false);
                ContactsActivity contactsActivity = new ContactsActivity(bundle4);
                vi3Var.b = contactsActivity;
                contactsActivity.V = new ri3(vi3Var);
                contactsActivity.onFragmentCreate();
                iy8Var.presentFragment(vi3Var);
                return;
            case 27:
                RectF rectF = ProfileActivity.g7;
                ((ProfileActivity) obj).M2(i);
                return;
            case 28:
                ((ProxyListActivity) obj).g0(i, view);
                return;
            default:
                pa9 pa9Var = (pa9) obj;
                if (!(view instanceof y99) || (document = ((y99) view).e) == null) {
                    return;
                }
                long j3 = document.id;
                if (j3 != 0) {
                    sa9 sa9Var = pa9Var.a;
                    if (sa9Var.d != null) {
                        if (!sa9Var.getUserConfig().p() && ((qa9Var = sa9Var.h) == null || !qa9Var.I.contains(Long.valueOf(j3)))) {
                            hb9 hb9Var = sa9Var.d;
                            hb9Var.getClass();
                            hb9Var.d1(0, wi6.M0(2131746067, null), wi6.M0(2131746065, null));
                            hb9Var.i0();
                            return;
                        }
                        hb9 hb9Var2 = sa9Var.d;
                        hb9Var2.getClass();
                        String str6 = "c:" + j3;
                        HashMap hashMap = hb9Var2.K;
                        if (!hashMap.containsKey(str6)) {
                            qm l2 = qm.l(hb9Var2.b, 2, document);
                            l2.b(hb9Var2);
                            hashMap.put(str6, l2);
                        }
                        if (!str6.startsWith("c:")) {
                            str6 = str6.replace("️", "");
                        }
                        ArrayList arrayList9 = hb9Var2.J;
                        int indexOf2 = arrayList9.indexOf(str6);
                        if (indexOf2 >= 0) {
                            arrayList9.remove(indexOf2);
                        } else {
                            if (arrayList9.size() >= 6) {
                                arrayList9.remove(0);
                            }
                            arrayList9.add(str6);
                        }
                        hb9Var2.c();
                        hb9Var2.i0();
                        qa9 qa9Var2 = sa9Var.h;
                        if (qa9Var2 != null) {
                            ArrayList a = qa9Var2.a();
                            a.remove(Long.valueOf(j3));
                            a.add(0, Long.valueOf(j3));
                            while (a.size() > 21) {
                                ho4.v(1, a);
                            }
                            StringBuilder sb = new StringBuilder();
                            for (int i25 = 0; i25 < a.size(); i25++) {
                                if (i25 > 0) {
                                    sb.append(',');
                                }
                                sb.append(a.get(i25));
                            }
                            pk7.u1(qa9Var2.a).a4.edit().putString("qrAppliedEmoji", sb.toString()).apply();
                            qa9Var2.K = true;
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
