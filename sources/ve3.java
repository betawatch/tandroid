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
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.ProxyListActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ve3 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ve3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:250:0x060b  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        ub9 U;
        ArrayList<TLRPC.InputPeer> arrayList;
        ArrayList arrayList2;
        byte b = 3;
        byte b2 = 4;
        ArrayList arrayList3 = null;
        final byte b3 = 1;
        final byte b4 = 0;
        switch (this.a) {
            case 0:
                ye3 ye3Var = (ye3) this.b;
                jdc jdcVar = (jdc) this.c;
                ye3Var.w2 = !ye3Var.w2;
                jdcVar.O(true);
                break;
            case 1:
                pf3 pf3Var = (pf3) this.b;
                e71 e71Var = (e71) this.c;
                of3 of3Var = pf3Var.S1;
                k55[] k55VarArr = pf3Var.W1;
                for (k55 k55Var : k55VarArr) {
                    if (k55Var != null) {
                        boolean z = k55Var.b;
                    }
                }
                ch2 ch2Var = (ch2) view;
                int intValue = ((Integer) ch2Var.getTag()).intValue();
                k55 k55Var2 = k55VarArr[intValue];
                boolean z2 = k55Var2.b;
                boolean z3 = !z2;
                if (z2 != z3) {
                    k55Var2.b = z3;
                    k55Var2.c = true;
                    z2 = z3;
                }
                ch2Var.c(z2, true);
                boolean z4 = k55VarArr[intValue].b;
                ArrayList arrayList4 = e71Var.d;
                HashSet hashSet = e71Var.j;
                if (intValue == 0) {
                    e71Var.m = z4;
                } else if (intValue != 1) {
                    if (intValue == 2) {
                        arrayList3 = e71Var.e;
                        e71Var.o = z4;
                    } else if (intValue == 3) {
                        arrayList3 = e71Var.f;
                        e71Var.p = z4;
                    } else if (intValue == 4) {
                        arrayList3 = e71Var.g;
                        e71Var.q = z4;
                    } else if (intValue == 7) {
                        arrayList3 = e71Var.h;
                    }
                    if (arrayList3 != null) {
                        for (int i = 0; i < arrayList3.size(); i++) {
                            if (((d71) arrayList3.get(i)).d == intValue) {
                                if (z4) {
                                    if (!hashSet.contains(arrayList3.get(i))) {
                                        hashSet.add((d71) arrayList3.get(i));
                                        e71Var.g((d71) arrayList3.get(i), true);
                                    }
                                } else if (hashSet.contains(arrayList3.get(i))) {
                                    hashSet.remove(arrayList3.get(i));
                                    e71Var.g((d71) arrayList3.get(i), false);
                                }
                            }
                        }
                    }
                    pf3Var.Z1.d();
                    pf3Var.V1.a(of3Var.d(), true);
                    of3Var.c(true);
                    break;
                } else {
                    e71Var.n = z4;
                }
                arrayList3 = arrayList4;
                if (arrayList3 != null) {
                }
                pf3Var.Z1.d();
                pf3Var.V1.a(of3Var.d(), true);
                of3Var.c(true);
            case 2:
                gk3 gk3Var = (gk3) this.b;
                ((jw5) this.c).v();
                gk3Var.presentFragment(new ProxyListActivity());
                break;
            case 3:
                ((gk3) this.b).Q3((id[]) this.c);
                break;
            case 4:
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout[]) this.b)[0].getSwipeBack().e(((int[]) this.c)[0]);
                break;
            case 5:
                gk3 gk3Var2 = (gk3) this.b;
                gk3Var2.J4((ArrayList) this.c, lq7.m1, false, false, null);
                gk3Var2.finishPreviewFragment();
                break;
            case 6:
                ((gk3) this.b).m4((nj0) this.c);
                break;
            case 7:
                fl3 fl3Var = (fl3) this.b;
                View.OnClickListener onClickListener = (View.OnClickListener) this.c;
                if (fl3Var.getAlpha() > 0.5f && onClickListener != null) {
                    onClickListener.onClick(view);
                    break;
                }
                break;
            case 8:
                r61 r61Var = (r61) this.b;
                e eVar = (e) this.c;
                r61Var.dismiss();
                eVar.presentFragment(new a71());
                break;
            case 9:
                xy3 xy3Var = (xy3) this.b;
                hm hmVar = (hm) this.c;
                m8 m8Var = xy3Var.A1;
                if (m8Var != null) {
                    m8Var.d(true);
                    xy3Var.A1 = null;
                    SpannableString spannableString = new SpannableString(a77.U(wl.e(xy3Var.a, hmVar.getDocumentId())));
                    spannableString.setSpan(hmVar, 0, spannableString.length(), 33);
                    if (hl.g(spannableString)) {
                        new e31((FrameLayout) xy3Var.b, xy3Var.J0).i(xd6.M0(2131751141, null)).j();
                        break;
                    }
                }
                break;
            case 10:
                s24 s24Var = (s24) this.b;
                p7b p7bVar = (p7b) this.c;
                a34 a34Var = s24Var.w;
                i04 i04Var = a34Var.E0;
                if (i04Var.indexOfChild(p7bVar) != -1 && (U = i04Var.U(p7bVar)) != null) {
                    if (U.b() == a34Var.g1) {
                        if (a34Var.i1 != null) {
                            b24 b24Var = a34Var.u1;
                            if (b24Var != null) {
                                b24Var.y(a34Var.K1.id);
                                break;
                            }
                        } else {
                            SharedPreferences.Editor edit = ef7.s1(a34Var.d1).Z3.edit();
                            String str = "group_hide_stickers_" + a34Var.K1.id;
                            TLRPC.StickerSet stickerSet = a34Var.K1.stickerset;
                            edit.putLong(str, stickerSet != null ? stickerSet.id : 0L).apply();
                            a34Var.Y(false);
                            s24 s24Var2 = a34Var.z0;
                            if (s24Var2 != null) {
                                s24Var2.f();
                                break;
                            }
                        }
                    } else if (s24Var.h.get(U.b()) == a34Var.k1) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(s24Var.c);
                        alertDialog$Builder.a.S = xd6.M0(2131752020, null);
                        alertDialog$Builder.a.U = xd6.M0(2131752021, null);
                        alertDialog$Builder.j(xd6.M0(2131752056, null), new yu3(s24Var, b2));
                        alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                        id idVar = alertDialog$Builder.a;
                        idVar.show();
                        TextView textView = (TextView) idVar.c(-1);
                        if (textView != null) {
                            vsb.X(textView, xrb.q7, null);
                            break;
                        }
                    }
                }
                break;
            case 11:
                ((ea4) this.b).c.a(Integer.valueOf(((TL_feed.InterestCategory) this.c).id));
                break;
            case 12:
                mi4 mi4Var = (mi4) this.b;
                TLRPC.TL_dialogFilterSuggested suggestedFilter = ((ni4) this.c).getSuggestedFilter();
                ke7 ke7Var = new ke7();
                TLRPC.TL_textWithEntities tL_textWithEntities = suggestedFilter.filter.title;
                ke7Var.b = tL_textWithEntities.text;
                ke7Var.c = tL_textWithEntities.entities;
                ke7Var.a = 2;
                while (mi4Var.e.getMessagesController().J0.get(ke7Var.a) != null) {
                    ke7Var.a++;
                }
                ke7Var.f = mi4Var.e.getMessagesController().T0().size();
                ke7Var.d = -1;
                ke7Var.e = -1;
                int i2 = 0;
                while (true) {
                    TLRPC.DialogFilter dialogFilter = suggestedFilter.filter;
                    if (i2 >= 2) {
                        if (dialogFilter.groups) {
                            int i3 = ke7Var.g;
                            int i4 = ef7.s5;
                            ke7Var.g = i3 | 4;
                        }
                        if (dialogFilter.bots) {
                            int i5 = ke7Var.g;
                            int i6 = ef7.s5;
                            ke7Var.g = i5 | 16;
                        }
                        if (dialogFilter.contacts) {
                            int i7 = ke7Var.g;
                            int i8 = ef7.s5;
                            ke7Var.g = i7 | 1;
                        }
                        if (dialogFilter.non_contacts) {
                            int i9 = ke7Var.g;
                            int i10 = ef7.s5;
                            ke7Var.g = i9 | 2;
                        }
                        if (dialogFilter.broadcasts) {
                            int i11 = ke7Var.g;
                            int i12 = ef7.s5;
                            ke7Var.g = i11 | 8;
                        }
                        if (dialogFilter.exclude_archived) {
                            int i13 = ke7Var.g;
                            int i14 = ef7.s5;
                            ke7Var.g = i13 | 128;
                        }
                        if (dialogFilter.exclude_read) {
                            int i15 = ke7Var.g;
                            int i16 = ef7.s5;
                            ke7Var.g = i15 | 64;
                        }
                        if (dialogFilter.exclude_muted) {
                            int i17 = ke7Var.g;
                            int i18 = ef7.s5;
                            ke7Var.g = i17 | 32;
                        }
                        qg4.y0(ke7Var, ke7Var.g, ke7Var.b, ke7Var.c, ke7Var.n, ke7Var.m, ke7Var.h, ke7Var.i, ke7Var.j, true, true, true, true, true, mi4Var.e, new vf4(mi4Var, suggestedFilter, b2));
                        break;
                    } else {
                        if (i2 == 0) {
                            arrayList = dialogFilter.include_peers;
                            arrayList2 = ke7Var.h;
                        } else {
                            arrayList = dialogFilter.exclude_peers;
                            arrayList2 = ke7Var.i;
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
                            i19 = rse.c(i19, 1, j, arrayList2);
                        }
                        i2++;
                    }
                }
            case 13:
                FragmentContextView fragmentContextView = (FragmentContextView) this.b;
                float[] fArr = (float[]) this.c;
                float[] fArr2 = FragmentContextView.W0;
                float A = MediaController.z().A(fragmentContextView.W);
                int i20 = 0;
                while (true) {
                    if (i20 >= 3) {
                        i20 = -1;
                    } else if (A - 0.1f > fArr[i20]) {
                        i20++;
                    }
                }
                int i21 = i20 + 1;
                if (i21 >= 3) {
                    i21 = 0;
                }
                float f = fArr[i21];
                MediaController.z().o0(fragmentContextView.W, f);
                fragmentContextView.l(A, f, true);
                long currentTimeMillis = System.currentTimeMillis();
                if (fragmentContextView.B0 == null && currentTimeMillis - fragmentContextView.D0 > 300) {
                    pi5 pi5Var = pi5.w;
                    if (pi5Var.c()) {
                        pi5Var.b();
                        e eVar2 = fragmentContextView.h;
                        if (eVar2 != null && fragmentContextView.C0 != null) {
                            ni5 ni5Var = new ni5(fragmentContextView.getContext(), 1);
                            ni5Var.q(true);
                            ni5Var.d = 2300L;
                            ni5Var.U = true;
                            ni5Var.e = true;
                            ni5Var.n(11.0f, 6.0f, 11.0f, 7.0f);
                            ni5Var.v0 = -hl.M(6.0f);
                            fragmentContextView.B0 = ni5Var;
                            ni5Var.setPadding(hl.M(8.0f), 0, hl.M(8.0f), 0);
                            if (eVar2 instanceof cv1) {
                                ni5Var.l(((cv1) eVar2).L);
                            }
                            ni5Var.u(xd6.M0(2131744918, null));
                            ni5Var.r0 = new ug(ni5Var, b);
                            fragmentContextView.C0.addView(ni5Var, rwe.e(-1, lq7.f2, 55));
                            ni5Var.y(fragmentContextView.G, true);
                        }
                    }
                }
                fragmentContextView.D0 = currentTimeMillis;
                break;
            case 14:
                tr4 tr4Var = (tr4) this.b;
                q7 q7Var = (q7) this.c;
                int indexOf = tr4Var.H.indexOf(q7Var.getFilter());
                if (tr4Var.K != indexOf) {
                    tr4Var.K = indexOf;
                    tr4Var.f();
                    break;
                } else if (q7Var.getFilter().h) {
                    if (q7Var.a.f) {
                        ti4 filter = q7Var.getFilter();
                        tr4Var.g(filter);
                        sr4 sr4Var = tr4Var.J;
                        if (sr4Var != null) {
                            ((jj3) sr4Var).a(filter);
                            break;
                        }
                    } else {
                        q7Var.setSelectedForDelete(true);
                        break;
                    }
                }
                break;
            case 15:
                n01.u((Activity) this.b, ((TL_fragment.TL_collectibleInfo) this.c).url);
                break;
            case 16:
                lg lgVar = (lg) this.b;
                nx0 nx0Var = (nx0) this.c;
                lgVar.run();
                nx0Var.dismiss();
                break;
            case 17:
                ((df2) this.c).a(Long.valueOf(((nu4) this.b).d));
                break;
            case 18:
                cv4 cv4Var = (cv4) this.b;
                cv4Var.f((kq6) this.c, false);
                cv4Var.G.p();
                break;
            case 19:
                final jx4 jx4Var = (jx4) this.b;
                final n8 n8Var = (n8) this.c;
                if (jx4Var.d) {
                    if (!n8Var.a.R) {
                        n8Var.b(true);
                        String str2 = jx4Var.h;
                        ngc ngcVar = new ngc() { // from class: ix4
                            @Override // ngc
                            public final void a(Object obj) {
                                byte b5 = b4;
                                n8 n8Var2 = n8Var;
                                jx4 jx4Var2 = jx4Var;
                                switch (b5) {
                                    case 0:
                                        n8Var2.b(false);
                                        kx4 kx4Var = (kx4) jx4Var2;
                                        hl.e3(new qm4(kx4Var, (byte) 13), 200L);
                                        kx4Var.r.dismiss();
                                        break;
                                    default:
                                        n8Var2.b(false);
                                        ym0.c((TLRPC.TL_error) obj, jx4Var2.n, jx4Var2.c, new hx4(jx4Var2, (byte) 1));
                                        break;
                                }
                            }
                        };
                        ngc ngcVar2 = new ngc() { // from class: ix4
                            @Override // ngc
                            public final void a(Object obj) {
                                byte b5 = b3;
                                n8 n8Var2 = n8Var;
                                jx4 jx4Var2 = jx4Var;
                                switch (b5) {
                                    case 0:
                                        n8Var2.b(false);
                                        kx4 kx4Var = (kx4) jx4Var2;
                                        hl.e3(new qm4(kx4Var, (byte) 13), 200L);
                                        kx4Var.r.dismiss();
                                        break;
                                    default:
                                        n8Var2.b(false);
                                        ym0.c((TLRPC.TL_error) obj, jx4Var2.n, jx4Var2.c, new hx4(jx4Var2, (byte) 1));
                                        break;
                                }
                            }
                        };
                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(wec.t0);
                        TLRPC.TL_payments_applyGiftCode tL_payments_applyGiftCode = new TLRPC.TL_payments_applyGiftCode();
                        tL_payments_applyGiftCode.slug = str2;
                        connectionsManager.sendRequest(tL_payments_applyGiftCode, new hn0(ngcVar2, ngcVar, b4), 2);
                        break;
                    }
                } else {
                    ((kx4) jx4Var).r.dismiss();
                    break;
                }
                break;
            case 20:
                final ty4 ty4Var = (ty4) this.b;
                final TLRPC.User user = (TLRPC.User) this.c;
                jw5 I = jw5.I(ty4Var.c, ty4Var.J0, (View) view.getParent());
                I.b(R.drawable.profile_discuss, xd6.M0(2131745321, null), new Runnable() { // from class: ky4
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b5 = b4;
                        TLRPC.User user2 = user;
                        ty4 ty4Var2 = ty4Var;
                        switch (b5) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("user_id", user2.id);
                                cv1 cv1Var = new cv1(bundle);
                                e eVar3 = ty4Var2.r1;
                                if (eVar3 == null) {
                                    e S = LaunchActivity.S();
                                    if (S != null) {
                                        bg0 bg0Var = new bg0();
                                        bg0Var.a = true;
                                        S.showAsSheet(cv1Var, bg0Var);
                                        break;
                                    }
                                } else {
                                    eVar3.presentFragment(cv1Var);
                                    break;
                                }
                                break;
                            default:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("user_id", user2.id);
                                ProfileActivity profileActivity = new ProfileActivity(bundle2, null);
                                e eVar4 = ty4Var2.r1;
                                if (eVar4 == null) {
                                    e S2 = LaunchActivity.S();
                                    if (S2 != null) {
                                        bg0 bg0Var2 = new bg0();
                                        bg0Var2.a = true;
                                        S2.showAsSheet(profileActivity, bg0Var2);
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
                I.b(R.drawable.msg_openprofile, xd6.M0(2131747505, null), new Runnable() { // from class: ky4
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b5 = b3;
                        TLRPC.User user2 = user;
                        ty4 ty4Var2 = ty4Var;
                        switch (b5) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("user_id", user2.id);
                                cv1 cv1Var = new cv1(bundle);
                                e eVar3 = ty4Var2.r1;
                                if (eVar3 == null) {
                                    e S = LaunchActivity.S();
                                    if (S != null) {
                                        bg0 bg0Var = new bg0();
                                        bg0Var.a = true;
                                        S.showAsSheet(cv1Var, bg0Var);
                                        break;
                                    }
                                } else {
                                    eVar3.presentFragment(cv1Var);
                                    break;
                                }
                                break;
                            default:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("user_id", user2.id);
                                ProfileActivity profileActivity = new ProfileActivity(bundle2, null);
                                e eVar4 = ty4Var2.r1;
                                if (eVar4 == null) {
                                    e S2 = LaunchActivity.S();
                                    if (S2 != null) {
                                        bg0 bg0Var2 = new bg0();
                                        bg0Var2.a = true;
                                        S2.showAsSheet(profileActivity, bg0Var2);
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
                I.c0();
                break;
            case 21:
                d51 d51Var = (d51) this.b;
                wn7 wn7Var = (wn7) this.c;
                if (!d51Var.R) {
                    wn7Var.dismiss();
                    break;
                }
                break;
            case 22:
                w65 w65Var = (w65) this.b;
                fn7 fn7Var = (fn7) this.c;
                if (!w65Var.m) {
                    fn7Var.dismiss();
                    break;
                }
                break;
            case 23:
                y85 y85Var = (y85) this.b;
                TextView textView2 = (TextView) this.c;
                lb5 lb5Var = y85Var.F;
                ed2 ed2Var = lb5Var.T2;
                if (ed2Var != null && ed2Var.w) {
                    lb5Var.C1(textView2);
                    break;
                }
                break;
            case 24:
                new ya5((LaunchActivity) this.c, (tb) this.b).show();
                break;
            case 25:
                h95 h95Var = (h95) this.b;
                lb5 lb5Var2 = (lb5) this.c;
                ed2 ed2Var2 = h95Var.j0;
                if (ed2Var2 == null || !ed2Var2.b.rtmp_stream) {
                    tc5.g0 = false;
                    lb5Var2.dismiss();
                    break;
                } else {
                    av9.e(lb5Var2.b2);
                    break;
                }
                break;
            case 26:
                zf5 zf5Var = (zf5) this.b;
                ((rd2) this.c).run();
                zf5Var.dismiss();
                break;
            case 27:
                bu5 bu5Var = (bu5) this.b;
                s59 s59Var = (s59) this.c;
                if (!gk3.E4) {
                    gk3.E4 = true;
                    boolean o = xrb.I.o();
                    boolean z5 = !o;
                    wrb O0 = !o ? xrb.O0("Night") : xrb.O0("Blue");
                    xrb.o = 0;
                    xrb.u1();
                    xrb.A();
                    p59 p59Var = bu5Var.w;
                    p59Var.K(!o ? p59Var.e[0] - 1 : 0);
                    s59Var.d();
                    int[] iArr = {(s59Var.getMeasuredWidth() / 2) + r12, (s59Var.getMeasuredHeight() / 2) + r12};
                    s59Var.getLocationInWindow(iArr);
                    int i22 = iArr[0];
                    int i23 = iArr[1];
                    lq7.e().k(lq7.w4, O0, Boolean.FALSE, iArr, -1, Boolean.valueOf(z5), s59Var);
                    s59Var.setContentDescription(xd6.M0(!o ? 2131754746 : 2131754745, null));
                    break;
                }
                break;
            case 28:
                jw5 jw5Var = (jw5) this.b;
                ((hh3) this.c).run();
                if (jw5Var.O) {
                    jw5Var.v();
                    break;
                }
                break;
            default:
                jw5 jw5Var2 = (jw5) this.b;
                is6 is6Var = (is6) this.c;
                jw5Var2.v();
                is6Var.run();
                break;
        }
    }
}
