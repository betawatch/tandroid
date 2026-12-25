// default package

import android.app.Activity;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.SpannableString;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_feed;
import org.telegram.tgnet.tl.TL_fragment;
import org.telegram.tlgen.TLMethod_payments_applyGiftCode;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.FragmentContextView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.ProxyListActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class wk3 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ wk3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:238:0x05fa  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        vo9 W;
        cxc cxcVar;
        ArrayList<TLRPC.InputPeer> arrayList;
        ArrayList arrayList2;
        byte b = 7;
        byte b2 = 3;
        ArrayList arrayList3 = null;
        final byte b3 = 1;
        final byte b4 = 0;
        switch (this.a) {
            case 0:
                zk3 zk3Var = (zk3) this.b;
                jtc jtcVar = (jtc) this.c;
                zk3Var.v2 = !zk3Var.v2;
                jtcVar.O(true);
                break;
            case 1:
                pl3 pl3Var = (pl3) this.b;
                fa1 fa1Var = (fa1) this.c;
                ol3 ol3Var = pl3Var.R1;
                kf5[] kf5VarArr = pl3Var.V1;
                for (kf5 kf5Var : kf5VarArr) {
                    if (kf5Var != null) {
                        boolean z = kf5Var.b;
                    }
                }
                hl2 hl2Var = (hl2) view;
                int intValue = ((Integer) hl2Var.getTag()).intValue();
                kf5 kf5Var2 = kf5VarArr[intValue];
                boolean z2 = kf5Var2.b;
                boolean z3 = !z2;
                if (z2 != z3) {
                    kf5Var2.b = z3;
                    kf5Var2.c = true;
                    z2 = z3;
                }
                hl2Var.c(z2, true);
                boolean z4 = kf5VarArr[intValue].b;
                ArrayList arrayList4 = fa1Var.d;
                HashSet hashSet = fa1Var.j;
                if (intValue == 0) {
                    fa1Var.m = z4;
                } else if (intValue != 1) {
                    if (intValue == 2) {
                        arrayList3 = fa1Var.e;
                        fa1Var.o = z4;
                    } else if (intValue == 3) {
                        arrayList3 = fa1Var.f;
                        fa1Var.p = z4;
                    } else if (intValue == 4) {
                        arrayList3 = fa1Var.g;
                        fa1Var.q = z4;
                    } else if (intValue == 7) {
                        arrayList3 = fa1Var.h;
                    }
                    if (arrayList3 != null) {
                        for (int i = 0; i < arrayList3.size(); i++) {
                            if (((ea1) arrayList3.get(i)).d == intValue) {
                                if (z4) {
                                    if (!hashSet.contains(arrayList3.get(i))) {
                                        hashSet.add((ea1) arrayList3.get(i));
                                        fa1Var.g((ea1) arrayList3.get(i), true);
                                    }
                                } else if (hashSet.contains(arrayList3.get(i))) {
                                    hashSet.remove(arrayList3.get(i));
                                    fa1Var.g((ea1) arrayList3.get(i), false);
                                }
                            }
                        }
                    }
                    pl3Var.Y1.d();
                    pl3Var.U1.a(ol3Var.d(), true);
                    ol3Var.c(true);
                    break;
                } else {
                    fa1Var.n = z4;
                }
                arrayList3 = arrayList4;
                if (arrayList3 != null) {
                }
                pl3Var.Y1.d();
                pl3Var.U1.a(ol3Var.d(), true);
                ol3Var.c(true);
            case 2:
                eq3 eq3Var = (eq3) this.b;
                ((d76) this.c).v();
                eq3Var.presentFragment(new ProxyListActivity());
                break;
            case 3:
                ((eq3) this.b).Z3((ef[]) this.c);
                break;
            case 4:
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout[]) this.b)[0].getSwipeBack().e(((int[]) this.c)[0]);
                break;
            case 5:
                eq3 eq3Var2 = (eq3) this.b;
                eq3Var2.S4((ArrayList) this.c, v28.m1, false, false, null);
                eq3Var2.finishPreviewFragment();
                break;
            case 6:
                ((eq3) this.b).v4((im0) this.c);
                break;
            case 7:
                dr3 dr3Var = (dr3) this.b;
                View.OnClickListener onClickListener = (View.OnClickListener) this.c;
                if (dr3Var.getAlpha() > 0.5f && onClickListener != null) {
                    onClickListener.onClick(view);
                    break;
                }
                break;
            case 8:
                r91 r91Var = (r91) this.b;
                e eVar = (e) this.c;
                r91Var.dismiss();
                eVar.presentFragment(new ba1());
                break;
            case 9:
                m54 m54Var = (m54) this.b;
                co coVar = (co) this.c;
                o8 o8Var = m54Var.z1;
                if (o8Var != null) {
                    o8Var.d(true);
                    m54Var.z1 = null;
                    SpannableString spannableString = new SpannableString(qh7.V(rn.e(m54Var.a, coVar.getDocumentId())));
                    spannableString.setSpan(coVar, 0, spannableString.length(), 33);
                    if (cn.g(spannableString)) {
                        new b61((FrameLayout) m54Var.b, m54Var.K0).i(uo6.M0(2131751107, null)).j();
                        break;
                    }
                }
                break;
            case 10:
                f94 f94Var = (f94) this.b;
                lmb lmbVar = (lmb) this.c;
                n94 n94Var = f94Var.w;
                x64 x64Var = n94Var.H0;
                if (x64Var.indexOfChild(lmbVar) != -1 && (W = x64Var.W(lmbVar)) != null) {
                    if (W.b() == n94Var.j1) {
                        if (n94Var.l1 != null) {
                            o84 o84Var = n94Var.x1;
                            if (o84Var != null) {
                                o84Var.y(n94Var.N1.id);
                                break;
                            }
                        } else {
                            SharedPreferences.Editor edit = cq7.w1(n94Var.g1).e4.edit();
                            String str = "group_hide_stickers_" + n94Var.N1.id;
                            TLRPC.StickerSet stickerSet = n94Var.N1.stickerset;
                            edit.putLong(str, stickerSet != null ? stickerSet.id : 0L).apply();
                            n94Var.X(false);
                            f94 f94Var2 = n94Var.C0;
                            if (f94Var2 != null) {
                                f94Var2.f();
                                break;
                            }
                        }
                    } else if (f94Var.h.get(W.b()) == n94Var.n1) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(f94Var.c);
                        alertDialog$Builder.a.V = uo6.M0(2131751986, null);
                        alertDialog$Builder.a.X = uo6.M0(2131751987, null);
                        alertDialog$Builder.j(uo6.M0(2131752022, null), new yx3(f94Var, b));
                        alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                        ef efVar = alertDialog$Builder.a;
                        efVar.show();
                        TextView textView = (TextView) efVar.d(-1);
                        if (textView != null) {
                            f8c.X(textView, d7c.k7, null);
                            break;
                        }
                    }
                }
                break;
            case 11:
                ((gh4) this.b).c.a(Integer.valueOf(((TL_feed.InterestCategory) this.c).id));
                break;
            case 12:
                ki4 ki4Var = (ki4) this.b;
                gi4 gi4Var = (gi4) this.c;
                ki4.S = view;
                ii4 ii4Var = ki4Var.O;
                if (ii4Var != null && (cxcVar = ii4Var.k) != null) {
                    cxcVar.a(gi4Var.a);
                    break;
                }
                break;
            case 13:
                eq4 eq4Var = (eq4) this.b;
                TLRPC.TL_dialogFilterSuggested suggestedFilter = ((fq4) this.c).getSuggestedFilter();
                ip7 ip7Var = new ip7();
                TLRPC.TL_textWithEntities tL_textWithEntities = suggestedFilter.filter.title;
                ip7Var.b = tL_textWithEntities.text;
                ip7Var.c = tL_textWithEntities.entities;
                ip7Var.a = 2;
                while (eq4Var.e.getMessagesController().O0.get(ip7Var.a) != null) {
                    ip7Var.a++;
                }
                ip7Var.f = eq4Var.e.getMessagesController().V0().size();
                ip7Var.d = -1;
                ip7Var.e = -1;
                int i2 = 0;
                while (true) {
                    TLRPC.DialogFilter dialogFilter = suggestedFilter.filter;
                    if (i2 >= 2) {
                        if (dialogFilter.groups) {
                            int i3 = ip7Var.g;
                            int i4 = cq7.A5;
                            ip7Var.g = i3 | 4;
                        }
                        if (dialogFilter.bots) {
                            int i5 = ip7Var.g;
                            int i6 = cq7.A5;
                            ip7Var.g = i5 | 16;
                        }
                        if (dialogFilter.contacts) {
                            int i7 = ip7Var.g;
                            int i8 = cq7.A5;
                            ip7Var.g = i7 | 1;
                        }
                        if (dialogFilter.non_contacts) {
                            int i9 = ip7Var.g;
                            int i10 = cq7.A5;
                            ip7Var.g = i9 | 2;
                        }
                        byte b5 = 8;
                        if (dialogFilter.broadcasts) {
                            int i11 = ip7Var.g;
                            int i12 = cq7.A5;
                            ip7Var.g = i11 | 8;
                        }
                        if (dialogFilter.exclude_archived) {
                            int i13 = ip7Var.g;
                            int i14 = cq7.A5;
                            ip7Var.g = i13 | 128;
                        }
                        if (dialogFilter.exclude_read) {
                            int i15 = ip7Var.g;
                            int i16 = cq7.A5;
                            ip7Var.g = i15 | 64;
                        }
                        if (dialogFilter.exclude_muted) {
                            int i17 = ip7Var.g;
                            int i18 = cq7.A5;
                            ip7Var.g = i17 | 32;
                        }
                        eo4.H0(ip7Var, ip7Var.g, ip7Var.b, ip7Var.c, ip7Var.n, ip7Var.m, ip7Var.h, ip7Var.i, ip7Var.j, true, true, true, true, true, eq4Var.e, new jn4(eq4Var, suggestedFilter, b5));
                        break;
                    } else {
                        if (i2 == 0) {
                            arrayList = dialogFilter.include_peers;
                            arrayList2 = ip7Var.h;
                        } else {
                            arrayList = dialogFilter.exclude_peers;
                            arrayList2 = ip7Var.i;
                        }
                        int size = arrayList.size();
                        int i19 = 0;
                        while (i19 < size) {
                            TLRPC.InputPeer inputPeer = arrayList.get(i19);
                            long j = inputPeer.user_id;
                            if (j == 0) {
                                long j2 = inputPeer.chat_id;
                                if (j2 == 0) {
                                    j2 = inputPeer.channel_id;
                                }
                                j = -j2;
                            }
                            i19 = u9e.f(i19, 1, j, arrayList2);
                        }
                        i2++;
                    }
                }
            case 14:
                FragmentContextView fragmentContextView = (FragmentContextView) this.b;
                float[] fArr = (float[]) this.c;
                float[] fArr2 = FragmentContextView.Z0;
                float y = MediaController.x().y(fragmentContextView.c0);
                int i20 = 0;
                while (true) {
                    if (i20 >= 3) {
                        i20 = -1;
                    } else if (y - 0.1f > fArr[i20]) {
                        i20++;
                    }
                }
                int i21 = i20 + 1;
                if (i21 >= 3) {
                    i21 = 0;
                }
                float f = fArr[i21];
                MediaController.x().k0(fragmentContextView.c0, f);
                fragmentContextView.l(y, f, true);
                long currentTimeMillis = System.currentTimeMillis();
                if (fragmentContextView.E0 == null && currentTimeMillis - fragmentContextView.G0 > 300) {
                    us5 us5Var = us5.w;
                    if (us5Var.c()) {
                        us5Var.b();
                        e eVar2 = fragmentContextView.h;
                        if (eVar2 != null && fragmentContextView.F0 != null) {
                            ss5 ss5Var = new ss5(fragmentContextView.getContext(), 1);
                            ss5Var.r(true);
                            ss5Var.d = 2300L;
                            ss5Var.a0 = true;
                            ss5Var.e = true;
                            ss5Var.o(11.0f, 6.0f, 11.0f, 7.0f);
                            ss5Var.y0 = -cn.M(6.0f);
                            fragmentContextView.E0 = ss5Var;
                            ss5Var.setPadding(cn.M(8.0f), 0, cn.M(8.0f), 0);
                            if (eVar2 instanceof wx1) {
                                ss5Var.l(((wx1) eVar2).P, null);
                            }
                            ss5Var.v(uo6.M0(2131744722, null));
                            ss5Var.u0 = new pi(ss5Var, b2);
                            fragmentContextView.F0.addView(ss5Var, eff.e(-1, v28.f2, 55));
                            ss5Var.A(fragmentContextView.J, true);
                        }
                    }
                }
                fragmentContextView.G0 = currentTimeMillis;
                break;
            case 15:
                mz4 mz4Var = (mz4) this.b;
                s7 s7Var = (s7) this.c;
                int indexOf = mz4Var.K.indexOf(s7Var.getFilter());
                if (mz4Var.N != indexOf) {
                    mz4Var.N = indexOf;
                    mz4Var.f();
                    break;
                } else if (s7Var.getFilter().h) {
                    if (s7Var.a.f) {
                        lq4 filter = s7Var.getFilter();
                        mz4Var.g(filter);
                        lz4 lz4Var = mz4Var.M;
                        if (lz4Var != null) {
                            ((ip3) lz4Var).a(filter);
                            break;
                        }
                    } else {
                        s7Var.setSelectedForDelete(true);
                        break;
                    }
                }
                break;
            case 16:
                k31.u((Activity) this.b, ((TL_fragment.TL_collectibleInfo) this.c).url);
                break;
            case 17:
                gi giVar = (gi) this.b;
                h01 h01Var = (h01) this.c;
                giVar.run();
                h01Var.dismiss();
                break;
            case 18:
                ((fj2) this.c).a(Long.valueOf(((r25) this.b).d));
                break;
            case 19:
                g35 g35Var = (g35) this.b;
                g35Var.f((b17) this.c, false);
                g35Var.J.p();
                break;
            case 20:
                final r55 r55Var = (r55) this.b;
                final p8 p8Var = (p8) this.c;
                if (r55Var.d) {
                    if (!p8Var.a.U) {
                        p8Var.b(true);
                        String str2 = r55Var.h;
                        cxc cxcVar2 = new cxc() { // from class: q55
                            @Override // cxc
                            public final void a(Object obj) {
                                byte b6 = b4;
                                p8 p8Var2 = p8Var;
                                r55 r55Var2 = r55Var;
                                switch (b6) {
                                    case 0:
                                        p8Var2.b(false);
                                        s55 s55Var = (s55) r55Var2;
                                        cn.h3(new yo4(s55Var, (byte) 23), 200L);
                                        s55Var.r.dismiss();
                                        break;
                                    default:
                                        p8Var2.b(false);
                                        wp0.c((TLRPC.TL_error) obj, r55Var2.n, r55Var2.c, new p55(r55Var2, (byte) 1));
                                        break;
                                }
                            }
                        };
                        cxc cxcVar3 = new cxc() { // from class: q55
                            @Override // cxc
                            public final void a(Object obj) {
                                byte b6 = b3;
                                p8 p8Var2 = p8Var;
                                r55 r55Var2 = r55Var;
                                switch (b6) {
                                    case 0:
                                        p8Var2.b(false);
                                        s55 s55Var = (s55) r55Var2;
                                        cn.h3(new yo4(s55Var, (byte) 23), 200L);
                                        s55Var.r.dismiss();
                                        break;
                                    default:
                                        p8Var2.b(false);
                                        wp0.c((TLRPC.TL_error) obj, r55Var2.n, r55Var2.c, new p55(r55Var2, (byte) 1));
                                        break;
                                }
                            }
                        };
                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(yuc.w0);
                        TLMethod_payments_applyGiftCode tLMethod_payments_applyGiftCode = new TLMethod_payments_applyGiftCode();
                        tLMethod_payments_applyGiftCode.slug = str2;
                        connectionsManager.sendRequest(tLMethod_payments_applyGiftCode, new fq0(cxcVar3, cxcVar2, b4), 2);
                        break;
                    }
                } else {
                    ((s55) r55Var).r.dismiss();
                    break;
                }
                break;
            case 21:
                a75 a75Var = (a75) this.b;
                String str3 = (String) this.c;
                q65 q65Var = (q65) a75Var.a.b;
                q65Var.m.setText(str3);
                EditTextBoldCursor editTextBoldCursor = q65Var.m;
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
                q65Var.y = str3;
                q65Var.f();
                q65Var.z = null;
                q65Var.i(str3);
                cn.x1(q65Var.m);
                q65Var.g();
                break;
            case 22:
                a75 a75Var2 = (a75) this.b;
                x65 x65Var = (x65) this.c;
                sp4 sp4Var = a75Var2.a;
                long j3 = x65Var.a;
                q65 q65Var2 = (q65) sp4Var.b;
                q65Var2.x.F0(j3);
                q65Var2.j();
                cn.x1(q65Var2.m);
                q65Var2.g();
                ys9 ys9Var = q65Var2.f;
                ys9Var.getClass();
                ArrayList arrayList5 = new ArrayList();
                arrayList5.add(Long.valueOf(j3));
                zt9 zt9Var = ys9Var.a;
                zt9Var.P = null;
                zt9Var.R = null;
                ot9 ot9Var = zt9Var.d;
                ot9Var.v(null);
                ot9Var.t(arrayList5);
                zt9Var.J0();
                break;
            case 23:
                final e85 e85Var = (e85) this.b;
                final TLRPC.User user = (TLRPC.User) this.c;
                d76 I = d76.I(e85Var.c, e85Var.K0, (View) view.getParent());
                I.b(R.drawable.profile_discuss, uo6.M0(2131745157, null), new Runnable() { // from class: v75
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b6 = b4;
                        TLRPC.User user2 = user;
                        e85 e85Var2 = e85Var;
                        switch (b6) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("user_id", user2.id);
                                wx1 wx1Var = new wx1(bundle);
                                e eVar3 = e85Var2.q1;
                                if (eVar3 == null) {
                                    e T = LaunchActivity.T();
                                    if (T != null) {
                                        wi0 wi0Var = new wi0();
                                        wi0Var.a = true;
                                        T.showAsSheet(wx1Var, wi0Var);
                                        break;
                                    }
                                } else {
                                    eVar3.presentFragment(wx1Var);
                                    break;
                                }
                                break;
                            default:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("user_id", user2.id);
                                ProfileActivity profileActivity = new ProfileActivity(bundle2, null);
                                e eVar4 = e85Var2.q1;
                                if (eVar4 == null) {
                                    e T2 = LaunchActivity.T();
                                    if (T2 != null) {
                                        wi0 wi0Var2 = new wi0();
                                        wi0Var2.a = true;
                                        T2.showAsSheet(profileActivity, wi0Var2);
                                        break;
                                    }
                                } else {
                                    eVar4.presentFragment(profileActivity);
                                    break;
                                }
                                break;
                        }
                    }
                }, false);
                I.b(R.drawable.msg_openprofile, uo6.M0(2131747351, null), new Runnable() { // from class: v75
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b6 = b3;
                        TLRPC.User user2 = user;
                        e85 e85Var2 = e85Var;
                        switch (b6) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("user_id", user2.id);
                                wx1 wx1Var = new wx1(bundle);
                                e eVar3 = e85Var2.q1;
                                if (eVar3 == null) {
                                    e T = LaunchActivity.T();
                                    if (T != null) {
                                        wi0 wi0Var = new wi0();
                                        wi0Var.a = true;
                                        T.showAsSheet(wx1Var, wi0Var);
                                        break;
                                    }
                                } else {
                                    eVar3.presentFragment(wx1Var);
                                    break;
                                }
                                break;
                            default:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("user_id", user2.id);
                                ProfileActivity profileActivity = new ProfileActivity(bundle2, null);
                                e eVar4 = e85Var2.q1;
                                if (eVar4 == null) {
                                    e T2 = LaunchActivity.T();
                                    if (T2 != null) {
                                        wi0 wi0Var2 = new wi0();
                                        wi0Var2.a = true;
                                        T2.showAsSheet(profileActivity, wi0Var2);
                                        break;
                                    }
                                } else {
                                    eVar4.presentFragment(profileActivity);
                                    break;
                                }
                                break;
                        }
                    }
                }, false);
                I.Z(e85Var.m1.c1((View) view.getParent(), false));
                I.c0();
                break;
            case 24:
                d81 d81Var = (d81) this.b;
                az7 az7Var = (az7) this.c;
                if (!d81Var.U) {
                    az7Var.dismiss();
                    break;
                }
                break;
            case 25:
                xg5 xg5Var = (xg5) this.b;
                jy7 jy7Var = (jy7) this.c;
                if (!xg5Var.m) {
                    jy7Var.dismiss();
                    break;
                }
                break;
            case 26:
                gj5 gj5Var = (gj5) this.b;
                TextView textView2 = (TextView) this.c;
                ul5 ul5Var = gj5Var.I;
                dh2 dh2Var = ul5Var.S2;
                if (dh2Var != null && dh2Var.w) {
                    ul5Var.x1(textView2);
                    break;
                }
                break;
            case 27:
                new hl5((LaunchActivity) this.c, (wb) this.b).show();
                break;
            case 28:
                pj5 pj5Var = (pj5) this.b;
                ul5 ul5Var2 = (ul5) this.c;
                dh2 dh2Var2 = pj5Var.m0;
                if (dh2Var2 == null || !dh2Var2.b.rtmp_stream) {
                    bn5.j0 = false;
                    ul5Var2.dismiss();
                    break;
                } else {
                    j8a.f(ul5Var2.a2);
                    break;
                }
            default:
                eq5 eq5Var = (eq5) this.b;
                ((th2) this.c).run();
                eq5Var.dismiss();
                break;
        }
    }
}
