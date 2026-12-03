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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vj4 implements ac9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ vj4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ac9
    public final void c(int i, View view) {
        gg7 gg7Var;
        int i2;
        int i3;
        String str;
        int i4;
        List list;
        int i5;
        int i6;
        boolean z;
        boolean z2;
        ar8 ar8Var;
        TLRPC.Document document;
        a59 a59Var;
        v89 v89Var;
        byte b = this.a;
        byte b2 = 9;
        r14 = false;
        r14 = false;
        boolean z3 = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                wj4 wj4Var = (wj4) obj;
                ev2 ev2Var = wj4Var.p1;
                ArrayList arrayList = ((wj4) wj4Var.j1.e).q1;
                gg7 gg7Var2 = i < arrayList.size() ? (gg7) arrayList.get(i) : null;
                boolean z4 = view instanceof fy0 ? ((fy0) view).e : false;
                sl3 sl3Var = (sl3) ((fp2) ev2Var.b).b;
                ArrayList arrayList2 = sl3Var.K2;
                ArrayList y0 = wj4.y0(sl3Var, gg7Var2, arrayList2, true, false);
                if (!z4) {
                    int size = y0.size() + (gg7Var2 != null ? gg7Var2.h.size() : 0);
                    if ((size > sl3Var.getMessagesController().n4.l1.f() && !sl3Var.getUserConfig().p()) || size > sl3Var.getMessagesController().n4.m1.f()) {
                        Context context = sl3Var.fragmentView.getContext();
                        i2 = ((e) sl3Var).currentAccount;
                        sl3Var.showDialog(new k86(4, i2, null, context, sl3Var));
                        wj4Var.dismiss();
                        return;
                    }
                }
                if (gg7Var2 != null) {
                    LongSparseIntArray longSparseIntArray = gg7Var2.j;
                    if (z4) {
                        for (int i7 = 0; i7 < arrayList2.size(); i7++) {
                            gg7Var2.i.add((Long) arrayList2.get(i7));
                            gg7Var2.h.remove(arrayList2.get(i7));
                        }
                        gg7 gg7Var3 = gg7Var2;
                        hi4.z0(gg7Var3, gg7Var2.g, gg7Var2.b, gg7Var2.c, gg7Var2.n, gg7Var2.m, gg7Var2.h, gg7Var2.i, longSparseIntArray, false, false, true, true, false, sl3Var, null);
                        long longValue = arrayList2.size() == 1 ? ((Long) arrayList2.get(0)).longValue() : 0L;
                        UndoView w3 = sl3Var.w3();
                        if (w3 != null) {
                            w3.k(longValue, 21, Integer.valueOf(arrayList2.size()), gg7Var3, null, null);
                        }
                        sl3Var = sl3Var;
                    } else {
                        gg7 gg7Var4 = gg7Var2;
                        if (y0.isEmpty()) {
                            gg7Var = gg7Var4;
                        } else {
                            for (int i8 = 0; i8 < y0.size(); i8++) {
                                gg7Var4.i.remove(y0.get(i8));
                            }
                            gg7Var4.h.addAll(y0);
                            gg7Var = gg7Var4;
                            hi4.z0(gg7Var, gg7Var4.g, gg7Var4.b, gg7Var4.c, gg7Var4.n, gg7Var4.m, gg7Var4.h, gg7Var4.i, longSparseIntArray, false, false, true, true, false, sl3Var, null);
                        }
                        sl3Var = sl3Var;
                        long longValue2 = y0.size() == 1 ? ((Long) y0.get(0)).longValue() : 0L;
                        gg7 gg7Var5 = gg7Var;
                        UndoView w32 = sl3Var.w3();
                        if (w32 != null) {
                            w32.k(longValue2, 20, Integer.valueOf(y0.size()), gg7Var5, null, null);
                        }
                    }
                } else {
                    sl3Var.presentFragment(new hi4(null, y0));
                }
                sl3Var.A3(true);
                wj4Var.dismiss();
                return;
            case 1:
                fo4 fo4Var = (fo4) obj;
                Runnable runnable = ((wn4) fo4Var.F.get(i)).c;
                if (runnable != null) {
                    runnable.run();
                    fo4Var.c(false);
                    return;
                }
                return;
            case 2:
                jq4 jq4Var = (jq4) obj;
                ArrayList arrayList3 = jq4Var.X1;
                ArrayList arrayList4 = jq4Var.Z1;
                if (!(view instanceof wg5) || (i3 = (i - 1) - jq4Var.i2) < 0 || i3 >= arrayList3.size()) {
                    return;
                }
                long n = vh3.n((TLRPC.Peer) arrayList3.get(i3));
                if (!arrayList4.contains(Long.valueOf(n))) {
                    arrayList4.add(Long.valueOf(n));
                    ((wg5) view).c(true, true);
                } else {
                    if (jq4Var.Y1.contains(Long.valueOf(n))) {
                        int i9 = -jq4Var.t2;
                        jq4Var.t2 = i9;
                        pl.C3(i9, view, null);
                        wx0.E.a();
                        ArrayList arrayList5 = new ArrayList();
                        e eVar = jq4Var.n1;
                        if (n >= 0) {
                            arrayList5.add(eVar.getMessagesController().X1(Long.valueOf(n)));
                            str = "beep boop.";
                        } else {
                            TLRPC.Chat M0 = eVar.getMessagesController().M0(Long.valueOf(-n));
                            String M02 = oe2.V(M0) ? qf6.M0(2131750628, null) : qf6.M0(2131750629, null);
                            arrayList5.add(M0);
                            str = M02;
                        }
                        if (jq4Var.u2 != n || System.currentTimeMillis() - jq4Var.v2 > 1500) {
                            jq4Var.u2 = n;
                            jq4Var.v2 = System.currentTimeMillis();
                            u31 g = new c41(jq4Var.b2, null).g(str, arrayList5);
                            g.j = 1500;
                            g.j();
                            return;
                        }
                        return;
                    }
                    arrayList4.remove(Long.valueOf(n));
                    ((wg5) view).c(false, true);
                }
                jq4Var.X0(true);
                jq4Var.Y0();
                jq4Var.T0(false);
                return;
            case 3:
                yg5 yg5Var = (yg5) obj;
                if (yg5Var.getParentActivity() != null) {
                    if (i == yg5Var.n || i == 0) {
                        if (yg5Var.f != null) {
                            try {
                                ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", yg5Var.f.link));
                                c41.j(yg5Var).j();
                                return;
                            } catch (Exception e) {
                                ve4.g(e, true);
                                return;
                            }
                        }
                        return;
                    }
                    if (i != yg5Var.s) {
                        if (i == yg5Var.r) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(yg5Var.getParentActivity());
                            alertDialog$Builder.a.U = qf6.M0(2131745738, null);
                            alertDialog$Builder.a.S = qf6.M0(2131745735, null);
                            alertDialog$Builder.j(qf6.M0(2131745736, null), new p35(yg5Var, b2));
                            alertDialog$Builder.g(qf6.M0(2131752562, null), null);
                            yg5Var.showDialog(alertDialog$Builder.a);
                            return;
                        }
                        return;
                    }
                    if (yg5Var.f != null) {
                        try {
                            Intent intent = new Intent("android.intent.action.SEND");
                            intent.setType("text/plain");
                            intent.putExtra("android.intent.extra.TEXT", yg5Var.f.link);
                            yg5Var.getParentActivity().startActivityForResult(Intent.createChooser(intent, qf6.M0(2131748856, null)), 500);
                            return;
                        } catch (Exception e2) {
                            ve4.g(e2, true);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 4:
                ((ih5) obj).f0(i, view);
                return;
            case 5:
                nh5 nh5Var = (nh5) obj;
                if (i == nh5Var.Y1) {
                    nh5Var.W1.a.V0(true);
                    nh5Var.dismiss();
                    return;
                } else {
                    if (view instanceof mn6) {
                        mn6 mn6Var = (mn6) view;
                        if (nh5Var.V1.contains(Long.valueOf(mn6Var.getUserId()))) {
                            return;
                        }
                        nh5Var.W1.a.Z0(mn6Var.getUserId(), true);
                        return;
                    }
                    return;
                }
            case 6:
                ((ew5) obj).e0(i, view);
                return;
            case 7:
                kh8 kh8Var = (kh8) obj;
                u08 u08Var = (u08) u08.a().get(i);
                kh8Var.o1.setTypeface(u08Var.a);
                ac8 e3 = ac8.e(kh8Var.J1);
                String str2 = u08Var.a;
                e3.j = str2;
                e3.a.edit().putString("typeface", str2).apply();
                k64 k64Var = kh8Var.M0;
                if (k64Var instanceof qrb) {
                    ((qrb) k64Var).setTypeface(u08Var);
                }
                kh8Var.D0(false);
                return;
            case 8:
                ((LanguageSelectActivity) obj).i0(i, view);
                return;
            case 9:
                k86 k86Var = (k86) obj;
                HashSet hashSet = k86Var.p2;
                if (view instanceof kb) {
                    kb kbVar = (kb) view;
                    TLRPC.Chat currentChannel = kbVar.getCurrentChannel();
                    if (hashSet.contains(currentChannel)) {
                        hashSet.remove(currentChannel);
                    } else {
                        hashSet.add(currentChannel);
                    }
                    kbVar.r.a(hashSet.contains(currentChannel), true);
                    k86Var.q1();
                    return;
                }
                if (view instanceof wg5) {
                    if (k86Var.P1 || !((i4 = k86Var.Y1) == 11 || i4 == 34)) {
                        wg5 wg5Var = (wg5) view;
                        Object object = wg5Var.getObject();
                        if (!wg5Var.P) {
                            if (hashSet.contains(object)) {
                                hashSet.remove(object);
                            } else {
                                hashSet.add(object);
                            }
                            wg5Var.c(hashSet.contains(object), true);
                            k86Var.q1();
                            return;
                        }
                        if (object instanceof TLRPC.User) {
                            long j = ((TLRPC.User) object).id;
                            int i10 = -k86Var.L2;
                            k86Var.L2 = i10;
                            pl.C3(i10, wg5Var, null);
                            wx0.E.a();
                            String l = j >= 0 ? mhc.l(ah7.s1(k86Var.a).X1(Long.valueOf(j))) : "";
                            boolean N3 = ah7.s1(k86Var.a).N3();
                            ViewGroup viewGroup = k86Var.b;
                            (N3 ? new c41((FrameLayout) viewGroup, k86Var.H0).Q(R.raw.star_premium_2, 36, pl.U2(qf6.a0(null, null, 2131743399, l))) : new c41((FrameLayout) viewGroup, k86Var.H0).K(R.raw.star_premium_2, pl.U2(qf6.a0(null, null, 2131743399, l)), qf6.M0(2131743398, null), new u76(k86Var, r14))).j();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 10:
            case 11:
                ((s47) obj).h(view);
                return;
            case 12:
                ((ua7) obj).onBackPressed();
                return;
            case 13:
                db7 db7Var = (db7) obj;
                int i11 = db7Var.J;
                if (i < i11 || i >= db7Var.K) {
                    return;
                }
                u87 u87Var = (u87) db7Var.y.get(i - i11);
                if (u87Var.x4()) {
                    if (db7Var.d0(u87Var)) {
                        return;
                    }
                    db7Var.getOrCreateStoryViewer().J(db7Var.getParentActivity(), u87Var.l, fcb.a(db7Var.f));
                    return;
                }
                long B0 = u87.B0(u87Var.k);
                Bundle bundle = new Bundle();
                if (vh3.D(B0)) {
                    bundle.putLong("user_id", B0);
                } else {
                    bundle.putLong("chat_id", -B0);
                }
                bundle.putInt("message_id", u87Var.f1());
                bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                if (db7Var.getMessagesController().C(bundle, db7Var, null, null)) {
                    db7Var.presentFragment(new cw1(bundle));
                    return;
                }
                return;
            case 14:
                e08 e08Var = (e08) obj;
                e08Var.j3.accept(Integer.valueOf(e08Var.i3.b(i)));
                ac8 ac8Var = e08Var.i3;
                ac8Var.c.put(Integer.valueOf(ac8Var.f), Integer.valueOf(ac8Var.b(i)));
                ac8Var.e = true;
                return;
            case 15:
                sgb sgbVar = (sgb) obj;
                u08 u08Var2 = (u08) u08.a().get(i);
                sgbVar.f1.setTypeface(u08Var2.a);
                ac8 e4 = ac8.e(sgbVar.z1);
                String str3 = u08Var2.a;
                e4.j = str3;
                e4.a.edit().putString("typeface", str3).apply();
                k64 k64Var2 = sgbVar.D0;
                if (k64Var2 instanceof qrb) {
                    ((qrb) k64Var2).setTypeface(u08Var2);
                }
                sgbVar.Q0(false);
                return;
            case 16:
                ((PasscodeActivity) obj).s0(i, view);
                return;
            case 17:
                g98 g98Var = (g98) obj;
                g98Var.a(i, true);
                s88 s88Var = g98Var.h;
                if (s88Var != null) {
                    s88Var.a(Integer.valueOf(i));
                    return;
                }
                return;
            case 18:
                ke8 ke8Var = (ke8) obj;
                ArrayList arrayList6 = ke8Var.n;
                ArrayList arrayList7 = ke8Var.f;
                cs6 cs6Var = ke8Var.K;
                if (cs6Var == null) {
                    boolean isEmpty = arrayList7.isEmpty();
                    list = arrayList7;
                    if (isEmpty) {
                        if (i < arrayList6.size()) {
                            String str4 = (String) arrayList6.get(i);
                            je8 je8Var = ke8Var.u0;
                            if (je8Var != null) {
                                je8Var.v(str4);
                                return;
                            }
                            ke8Var.Q.getSearchField().setText(str4);
                            ke8Var.Q.getSearchField().setSelection(str4.length());
                            ke8Var.g0(ke8Var.Q.getSearchField());
                            return;
                        }
                        if (i == arrayList6.size() + 1) {
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(ke8Var.getParentActivity());
                            alertDialog$Builder2.a.S = qf6.M0(2131752013, null);
                            alertDialog$Builder2.a.U = qf6.M0(2131752018, null);
                            alertDialog$Builder2.j(qf6.M0(2131752056, null), new de8(ke8Var, r14));
                            alertDialog$Builder2.g(qf6.M0(2131752562, null), null);
                            qd qdVar = alertDialog$Builder2.a;
                            ke8Var.showDialog(qdVar);
                            TextView textView = (TextView) qdVar.c(-1);
                            if (textView != null) {
                                uub.X(textView, wtb.q7, null);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                } else {
                    cw4 cw4Var = cs6Var.f;
                    list = cw4Var != null ? new uw4(Collections.EMPTY_LIST, cw4Var.e, cs6Var.g) : new ArrayList(cs6Var.e);
                }
                if (i < 0 || i >= list.size()) {
                    return;
                }
                r7 r7Var = ke8Var.Q;
                if (r7Var != null) {
                    pl.v1(r7Var.getSearchField());
                }
                if (ke8Var.Z) {
                    ke8Var.f0(view, list.get(i));
                    return;
                }
                byte b3 = ke8Var.U;
                if (b3 != 1) {
                    i5 = 3;
                    if (b3 != 3) {
                        if (b3 != 2) {
                            i5 = 10;
                            if (b3 != 10) {
                                i5 = ke8Var.V == null ? (byte) 4 : (byte) 0;
                            }
                        }
                        PhotoViewer.r0().T1(null, ke8Var, null);
                        PhotoViewer r0 = PhotoViewer.r0();
                        int i12 = ke8Var.I;
                        boolean z5 = ke8Var.J;
                        r0.h = i12;
                        r0.n = z5;
                        PhotoViewer.r0().o1(list, i, i5, ke8Var.m0, ke8Var.y0, ke8Var.V);
                        return;
                    }
                }
                i5 = 1;
                PhotoViewer.r0().T1(null, ke8Var, null);
                PhotoViewer r02 = PhotoViewer.r0();
                int i122 = ke8Var.I;
                boolean z52 = ke8Var.J;
                r02.h = i122;
                r02.n = z52;
                PhotoViewer.r0().o1(list, i, i5, ke8Var.m0, ke8Var.y0, ke8Var.V);
                return;
            case 19:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                Drawable[] drawableArr = PhotoViewer.e9;
                if (!photoViewer.g7.isEmpty() && (i6 = photoViewer.O4) >= 0 && i6 < photoViewer.g7.size()) {
                    Object obj2 = photoViewer.g7.get(photoViewer.O4);
                    if (obj2 instanceof fs6) {
                        ((fs6) obj2).s = photoViewer.l0();
                    }
                }
                photoViewer.j5 = true;
                int indexOf = photoViewer.g7.indexOf(view.getTag());
                if (indexOf >= 0) {
                    photoViewer.O4 = -1;
                    photoViewer.K1(indexOf);
                }
                photoViewer.j5 = false;
                return;
            case 20:
                cn8 cn8Var = (cn8) obj;
                boolean[] zArr = cn8Var.x;
                if (i == cn8Var.p0) {
                    cn8Var.h0();
                    return;
                }
                if (view instanceof uqb) {
                    uqb uqbVar = (uqb) view;
                    boolean z6 = cn8Var.M;
                    wkb wkbVar = cn8Var.R;
                    if (wkbVar != null) {
                        wkbVar.f();
                    }
                    if (cn8Var.J) {
                        int i13 = -cn8Var.P;
                        cn8Var.P = i13;
                        pl.C3(i13, uqbVar, null);
                        wx0.E.a();
                        return;
                    }
                    if (i == cn8Var.s0) {
                        z = !cn8Var.H;
                        cn8Var.H = z;
                    } else {
                        int i14 = cn8Var.v0;
                        if (i == i14) {
                            z = !cn8Var.I;
                            cn8Var.I = z;
                        } else {
                            if (i == cn8Var.w0) {
                                z2 = !cn8Var.K;
                                cn8Var.K = z2;
                                cn8Var.v0();
                                int i15 = cn8Var.v0;
                                if (i15 >= 0 && i14 < 0) {
                                    cn8Var.b.i(i15);
                                } else if (i14 >= 0 && i15 < 0) {
                                    cn8Var.b.s(i14);
                                }
                            } else if (i == cn8Var.t0) {
                                boolean z7 = cn8Var.L;
                                z2 = !z7;
                                cn8Var.L = z2;
                                if (!z7 && cn8Var.M) {
                                    int i16 = cn8Var.k0;
                                    cn8Var.M = false;
                                    cn8Var.v0();
                                    pd9 L = cn8Var.c.L(cn8Var.u0);
                                    if (L != null) {
                                        ((uqb) L.a).setChecked(false);
                                    } else {
                                        cn8Var.b.g(cn8Var.u0);
                                    }
                                    cn8Var.b.q(i16, 2);
                                }
                            } else {
                                if (cn8Var.O != 0) {
                                    return;
                                }
                                z = !cn8Var.M;
                                cn8Var.M = z;
                                int i17 = cn8Var.k0;
                                cn8Var.v0();
                                boolean z8 = cn8Var.M;
                                an8 an8Var = cn8Var.b;
                                if (z8) {
                                    an8Var.p(cn8Var.k0, 2);
                                } else {
                                    an8Var.q(i17, 2);
                                }
                                if (cn8Var.M && cn8Var.L) {
                                    cn8Var.L = false;
                                    pd9 L2 = cn8Var.c.L(cn8Var.t0);
                                    if (L2 != null) {
                                        ((uqb) L2.a).setChecked(false);
                                    } else {
                                        cn8Var.b.g(cn8Var.t0);
                                    }
                                }
                                if (cn8Var.M) {
                                    int i18 = 0;
                                    boolean z9 = false;
                                    while (i18 < zArr.length) {
                                        if (z9) {
                                            zArr[i18] = false;
                                        } else if (zArr[i18]) {
                                            z9 = true;
                                        }
                                        i18++;
                                        z9 = z9;
                                    }
                                }
                            }
                            z = z2;
                        }
                    }
                    if (cn8Var.N && !cn8Var.M) {
                        cn8Var.c.getChildCount();
                        cn8Var.h.a();
                    }
                    for (int i19 = cn8Var.o0; i19 < cn8Var.o0 + cn8Var.E; i19++) {
                        pd9 L3 = cn8Var.c.L(i19);
                        if (L3 != null) {
                            View view2 = L3.a;
                            if (view2 instanceof fn8) {
                                fn8 fn8Var = (fn8) view2;
                                fn8Var.n(cn8Var.M, true);
                                fn8Var.r.a(zArr[i19 - cn8Var.o0], z6);
                                if (fn8Var.getTop() > pl.M(40.0f) && i == cn8Var.u0 && !cn8Var.N) {
                                    cn8Var.h.c(fn8Var.getCheckBox());
                                    cn8Var.N = true;
                                }
                            }
                        }
                    }
                    uqbVar.setChecked(z);
                    cn8Var.k0();
                    return;
                }
                return;
            case 21:
                ((PremiumPreviewFragment) obj).t0(i, view);
                return;
            case 22:
                yq8 yq8Var = (yq8) obj;
                PremiumPreviewFragment premiumPreviewFragment = yq8Var.n;
                ArrayList arrayList8 = premiumPreviewFragment.d;
                vq8 vq8Var = yq8Var.e;
                if (view.isEnabled() && (view instanceof lr8)) {
                    lr8 lr8Var = (lr8) view;
                    premiumPreviewFragment.e = arrayList8.indexOf(lr8Var.getTier());
                    premiumPreviewFragment.y0(true);
                    lr8Var.c(true, true);
                    for (int i20 = 0; i20 < vq8Var.getChildCount(); i20++) {
                        View childAt = vq8Var.getChildAt(i20);
                        if (childAt instanceof lr8) {
                            lr8 lr8Var2 = (lr8) childAt;
                            if (lr8Var2.getTier() != lr8Var.getTier()) {
                                lr8Var2.c(false, true);
                            }
                        }
                    }
                    for (int i21 = 0; i21 < vq8Var.getHiddenChildCount(); i21++) {
                        View X = vq8Var.X(i21);
                        if (X instanceof lr8) {
                            lr8 lr8Var3 = (lr8) X;
                            if (lr8Var3.getTier() != lr8Var.getTier()) {
                                lr8Var3.c(false, true);
                            }
                        }
                    }
                    for (int i22 = 0; i22 < vq8Var.getCachedChildCount(); i22++) {
                        View Q = vq8Var.Q(i22);
                        if (Q instanceof lr8) {
                            lr8 lr8Var4 = (lr8) Q;
                            if (lr8Var4.getTier() != lr8Var.getTier()) {
                                lr8Var4.c(false, true);
                            }
                        }
                    }
                    for (int i23 = 0; i23 < vq8Var.getAttachedScrapChildCount(); i23++) {
                        View P = vq8Var.P(i23);
                        if (P instanceof lr8) {
                            lr8 lr8Var5 = (lr8) P;
                            if (lr8Var5.getTier() != lr8Var.getTier()) {
                                lr8Var5.c(false, true);
                            }
                        }
                    }
                    FrameLayout frameLayout = premiumPreviewFragment.K;
                    if (!premiumPreviewFragment.getUserConfig().p() || ((ar8Var = premiumPreviewFragment.f) != null && ar8Var.a.months < ((ar8) arrayList8.get(premiumPreviewFragment.e)).a.months && !premiumPreviewFragment.q0)) {
                        z3 = true;
                    }
                    pl.T3(frameLayout, z3);
                    return;
                }
                return;
            case 23:
                xp8 xp8Var = (xp8) obj;
                if (view != null) {
                    xp8Var.G1(view, true);
                    xp8Var.l3 = false;
                    xp8Var.A0(0, view.getTop() - ((xp8Var.getMeasuredHeight() - view.getMeasuredHeight()) / 2), pl.H);
                    return;
                }
                return;
            case 24:
                ((PrivacyControlActivity) obj).H0(i, view);
                return;
            case 25:
                dt8 dt8Var = (dt8) obj;
                boolean z10 = dt8Var.E;
                if (i == dt8Var.x) {
                    qd qdVar2 = rj.L(dt8Var.getParentActivity(), qf6.M0(2131747627, null), qf6.M0(2131747628, null), qf6.M0(2131751555, null), new sk6((Object) dt8Var, (byte) 16), null).a;
                    qdVar2.show();
                    qdVar2.h();
                    return;
                }
                if (i != dt8Var.f) {
                    if (i < dt8Var.r || i >= dt8Var.s) {
                        return;
                    }
                    if (z10 != 1) {
                        throw null;
                    }
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("user_id", dt8Var.getMessagesController().z0.keyAt(i - dt8Var.r));
                    dt8Var.presentFragment(new ProfileActivity(bundle2, null));
                    return;
                }
                if (z10 != 1) {
                    Bundle k = zt2.k("isNeverShare", true);
                    if (z10 == 2) {
                        k.putInt("chatAddType", 2);
                    }
                    ng5 ng5Var = new ng5(k);
                    ng5Var.x = new at8(dt8Var);
                    dt8Var.presentFragment(ng5Var);
                    return;
                }
                ai3 ai3Var = new ai3(null);
                ai3Var.d = new Paint();
                ai3Var.f = new zh3[2];
                ai3Var.x = true;
                Bundle bundle3 = new Bundle();
                bundle3.putBoolean("onlySelect", true);
                bundle3.putBoolean("checkCanWrite", false);
                bundle3.putBoolean("resetDelegate", false);
                bundle3.putInt("dialogsType", 9);
                sl3 sl3Var2 = new sl3(bundle3);
                ai3Var.a = sl3Var2;
                sl3Var2.E2 = new wh3(ai3Var);
                sl3Var2.onFragmentCreate();
                Bundle bundle4 = new Bundle();
                bundle4.putBoolean("onlyUsers", true);
                bundle4.putBoolean("destroyAfterSelect", true);
                bundle4.putBoolean("returnAsResult", true);
                bundle4.putBoolean("disableSections", true);
                bundle4.putBoolean("needFinishFragment", false);
                bundle4.putBoolean("resetDelegate", false);
                bundle4.putBoolean("allowSelf", false);
                ContactsActivity contactsActivity = new ContactsActivity(bundle4);
                ai3Var.b = contactsActivity;
                contactsActivity.V = new wh3(ai3Var);
                contactsActivity.onFragmentCreate();
                dt8Var.presentFragment(ai3Var);
                return;
            case 26:
                RectF rectF = ProfileActivity.a7;
                ((ProfileActivity) obj).z2(i);
                return;
            case 27:
                ((ProxyListActivity) obj).g0(i, view);
                return;
            case 28:
                z49 z49Var = (z49) obj;
                if (!(view instanceof g49) || (document = ((g49) view).e) == null) {
                    return;
                }
                long j2 = document.id;
                if (j2 != 0) {
                    c59 c59Var = z49Var.a;
                    if (c59Var.d != null) {
                        if (!c59Var.getUserConfig().p() && ((a59Var = c59Var.h) == null || !a59Var.I.contains(Long.valueOf(j2)))) {
                            q59 q59Var = c59Var.d;
                            q59Var.getClass();
                            q59Var.d1(0, qf6.M0(2131746189, null), qf6.M0(2131746187, null));
                            q59Var.i0();
                            return;
                        }
                        q59 q59Var2 = c59Var.d;
                        q59Var2.getClass();
                        String str5 = "c:" + j2;
                        HashMap hashMap = q59Var2.K;
                        if (!hashMap.containsKey(str5)) {
                            em l2 = em.l(q59Var2.b, 2, document);
                            l2.b(q59Var2);
                            hashMap.put(str5, l2);
                        }
                        if (!str5.startsWith("c:")) {
                            str5 = str5.replace("️", "");
                        }
                        ArrayList arrayList9 = q59Var2.J;
                        int indexOf2 = arrayList9.indexOf(str5);
                        if (indexOf2 >= 0) {
                            arrayList9.remove(indexOf2);
                        } else {
                            if (arrayList9.size() >= 6) {
                                arrayList9.remove(0);
                            }
                            arrayList9.add(str5);
                        }
                        q59Var2.c();
                        q59Var2.i0();
                        a59 a59Var2 = c59Var.h;
                        if (a59Var2 != null) {
                            ArrayList a = a59Var2.a();
                            a.remove(Long.valueOf(j2));
                            a.add(0, Long.valueOf(j2));
                            while (a.size() > 21) {
                                en4.v(1, a);
                            }
                            StringBuilder sb = new StringBuilder();
                            for (int i24 = 0; i24 < a.size(); i24++) {
                                if (i24 > 0) {
                                    sb.append(',');
                                }
                                sb.append(a.get(i24));
                            }
                            ah7.s1(a59Var2.a).a4.edit().putString("qrAppliedEmoji", sb.toString()).apply();
                            a59Var2.K = true;
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                y89 y89Var = (y89) obj;
                ArrayList arrayList10 = y89Var.n;
                int d = y89Var.f.d(i);
                if (d == 0) {
                    x89 x89Var = y89Var.F;
                    if (x89Var != null) {
                        x89Var.k(u87.C1(((TLRPC.MessagePeerReaction) arrayList10.get(i)).peer_id), (TLRPC.MessagePeerReaction) arrayList10.get(i));
                        return;
                    }
                    return;
                }
                if (d != 1 || (v89Var = y89Var.H) == null) {
                    return;
                }
                v89Var.d(y89Var.J);
                return;
        }
    }
}
