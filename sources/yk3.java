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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yk3 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ yk3(Object obj, Object obj2, byte b) {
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
        vp9 W;
        kyc kycVar;
        ArrayList<TLRPC.InputPeer> arrayList;
        ArrayList arrayList2;
        byte b = 7;
        byte b2 = 3;
        ArrayList arrayList3 = null;
        final byte b3 = 1;
        final byte b4 = 0;
        switch (this.a) {
            case 0:
                bl3 bl3Var = (bl3) this.b;
                suc sucVar = (suc) this.c;
                bl3Var.v2 = !bl3Var.v2;
                sucVar.O(true);
                break;
            case 1:
                rl3 rl3Var = (rl3) this.b;
                ha1 ha1Var = (ha1) this.c;
                ql3 ql3Var = rl3Var.R1;
                of5[] of5VarArr = rl3Var.V1;
                for (of5 of5Var : of5VarArr) {
                    if (of5Var != null) {
                        boolean z = of5Var.b;
                    }
                }
                jl2 jl2Var = (jl2) view;
                int intValue = ((Integer) jl2Var.getTag()).intValue();
                of5 of5Var2 = of5VarArr[intValue];
                boolean z2 = of5Var2.b;
                boolean z3 = !z2;
                if (z2 != z3) {
                    of5Var2.b = z3;
                    of5Var2.c = true;
                    z2 = z3;
                }
                jl2Var.c(z2, true);
                boolean z4 = of5VarArr[intValue].b;
                ArrayList arrayList4 = ha1Var.d;
                HashSet hashSet = ha1Var.j;
                if (intValue == 0) {
                    ha1Var.m = z4;
                } else if (intValue != 1) {
                    if (intValue == 2) {
                        arrayList3 = ha1Var.e;
                        ha1Var.o = z4;
                    } else if (intValue == 3) {
                        arrayList3 = ha1Var.f;
                        ha1Var.p = z4;
                    } else if (intValue == 4) {
                        arrayList3 = ha1Var.g;
                        ha1Var.q = z4;
                    } else if (intValue == 7) {
                        arrayList3 = ha1Var.h;
                    }
                    if (arrayList3 != null) {
                        for (int i = 0; i < arrayList3.size(); i++) {
                            if (((ga1) arrayList3.get(i)).d == intValue) {
                                if (z4) {
                                    if (!hashSet.contains(arrayList3.get(i))) {
                                        hashSet.add((ga1) arrayList3.get(i));
                                        ha1Var.g((ga1) arrayList3.get(i), true);
                                    }
                                } else if (hashSet.contains(arrayList3.get(i))) {
                                    hashSet.remove(arrayList3.get(i));
                                    ha1Var.g((ga1) arrayList3.get(i), false);
                                }
                            }
                        }
                    }
                    rl3Var.Y1.d();
                    rl3Var.U1.a(ql3Var.d(), true);
                    ql3Var.c(true);
                    break;
                } else {
                    ha1Var.n = z4;
                }
                arrayList3 = arrayList4;
                if (arrayList3 != null) {
                }
                rl3Var.Y1.d();
                rl3Var.U1.a(ql3Var.d(), true);
                ql3Var.c(true);
            case 2:
                gq3 gq3Var = (gq3) this.b;
                ((g76) this.c).v();
                gq3Var.presentFragment(new ProxyListActivity());
                break;
            case 3:
                ((gq3) this.b).Z3((ef[]) this.c);
                break;
            case 4:
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout[]) this.b)[0].getSwipeBack().e(((int[]) this.c)[0]);
                break;
            case 5:
                gq3 gq3Var2 = (gq3) this.b;
                gq3Var2.S4((ArrayList) this.c, j38.m1, false, false, null);
                gq3Var2.finishPreviewFragment();
                break;
            case 6:
                ((gq3) this.b).v4((im0) this.c);
                break;
            case 7:
                fr3 fr3Var = (fr3) this.b;
                View.OnClickListener onClickListener = (View.OnClickListener) this.c;
                if (fr3Var.getAlpha() > 0.5f && onClickListener != null) {
                    onClickListener.onClick(view);
                    break;
                }
                break;
            case 8:
                t91 t91Var = (t91) this.b;
                e eVar = (e) this.c;
                t91Var.dismiss();
                eVar.presentFragment(new da1());
                break;
            case 9:
                o54 o54Var = (o54) this.b;
                co coVar = (co) this.c;
                o8 o8Var = o54Var.z1;
                if (o8Var != null) {
                    o8Var.d(true);
                    o54Var.z1 = null;
                    SpannableString spannableString = new SpannableString(fi7.V(rn.e(o54Var.a, coVar.getDocumentId())));
                    spannableString.setSpan(coVar, 0, spannableString.length(), 33);
                    if (cn.g(spannableString)) {
                        new d61((FrameLayout) o54Var.b, o54Var.K0).i(xo6.M0(2131751107, null)).j();
                        break;
                    }
                }
                break;
            case 10:
                h94 h94Var = (h94) this.b;
                knb knbVar = (knb) this.c;
                p94 p94Var = h94Var.w;
                z64 z64Var = p94Var.H0;
                if (z64Var.indexOfChild(knbVar) != -1 && (W = z64Var.W(knbVar)) != null) {
                    if (W.b() == p94Var.j1) {
                        if (p94Var.l1 != null) {
                            q84 q84Var = p94Var.x1;
                            if (q84Var != null) {
                                q84Var.y(p94Var.N1.id);
                                break;
                            }
                        } else {
                            SharedPreferences.Editor edit = pq7.v1(p94Var.g1).e4.edit();
                            String str = "group_hide_stickers_" + p94Var.N1.id;
                            TLRPC.StickerSet stickerSet = p94Var.N1.stickerset;
                            edit.putLong(str, stickerSet != null ? stickerSet.id : 0L).apply();
                            p94Var.X(false);
                            h94 h94Var2 = p94Var.C0;
                            if (h94Var2 != null) {
                                h94Var2.f();
                                break;
                            }
                        }
                    } else if (h94Var.h.get(W.b()) == p94Var.n1) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(h94Var.c);
                        alertDialog$Builder.a.V = xo6.M0(2131751986, null);
                        alertDialog$Builder.a.X = xo6.M0(2131751987, null);
                        alertDialog$Builder.j(xo6.M0(2131752022, null), new ay3(h94Var, b));
                        alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                        ef efVar = alertDialog$Builder.a;
                        efVar.show();
                        TextView textView = (TextView) efVar.d(-1);
                        if (textView != null) {
                            n9c.X(textView, l8c.k7, null);
                            break;
                        }
                    }
                }
                break;
            case 11:
                ((ih4) this.b).c.a(Integer.valueOf(((TL_feed.InterestCategory) this.c).id));
                break;
            case 12:
                mi4 mi4Var = (mi4) this.b;
                ii4 ii4Var = (ii4) this.c;
                mi4.S = view;
                ki4 ki4Var = mi4Var.O;
                if (ki4Var != null && (kycVar = ki4Var.k) != null) {
                    kycVar.a(ii4Var.a);
                    break;
                }
                break;
            case 13:
                gq4 gq4Var = (gq4) this.b;
                TLRPC.TL_dialogFilterSuggested suggestedFilter = ((hq4) this.c).getSuggestedFilter();
                vp7 vp7Var = new vp7();
                TLRPC.TL_textWithEntities tL_textWithEntities = suggestedFilter.filter.title;
                vp7Var.b = tL_textWithEntities.text;
                vp7Var.c = tL_textWithEntities.entities;
                vp7Var.a = 2;
                while (gq4Var.e.getMessagesController().O0.get(vp7Var.a) != null) {
                    vp7Var.a++;
                }
                vp7Var.f = gq4Var.e.getMessagesController().U0().size();
                vp7Var.d = -1;
                vp7Var.e = -1;
                int i2 = 0;
                while (true) {
                    TLRPC.DialogFilter dialogFilter = suggestedFilter.filter;
                    if (i2 >= 2) {
                        if (dialogFilter.groups) {
                            int i3 = vp7Var.g;
                            int i4 = pq7.A5;
                            vp7Var.g = i3 | 4;
                        }
                        if (dialogFilter.bots) {
                            int i5 = vp7Var.g;
                            int i6 = pq7.A5;
                            vp7Var.g = i5 | 16;
                        }
                        if (dialogFilter.contacts) {
                            int i7 = vp7Var.g;
                            int i8 = pq7.A5;
                            vp7Var.g = i7 | 1;
                        }
                        if (dialogFilter.non_contacts) {
                            int i9 = vp7Var.g;
                            int i10 = pq7.A5;
                            vp7Var.g = i9 | 2;
                        }
                        byte b5 = 8;
                        if (dialogFilter.broadcasts) {
                            int i11 = vp7Var.g;
                            int i12 = pq7.A5;
                            vp7Var.g = i11 | 8;
                        }
                        if (dialogFilter.exclude_archived) {
                            int i13 = vp7Var.g;
                            int i14 = pq7.A5;
                            vp7Var.g = i13 | 128;
                        }
                        if (dialogFilter.exclude_read) {
                            int i15 = vp7Var.g;
                            int i16 = pq7.A5;
                            vp7Var.g = i15 | 64;
                        }
                        if (dialogFilter.exclude_muted) {
                            int i17 = vp7Var.g;
                            int i18 = pq7.A5;
                            vp7Var.g = i17 | 32;
                        }
                        go4.H0(vp7Var, vp7Var.g, vp7Var.b, vp7Var.c, vp7Var.n, vp7Var.m, vp7Var.h, vp7Var.i, vp7Var.j, true, true, true, true, true, gq4Var.e, new ln4(gq4Var, suggestedFilter, b5));
                        break;
                    } else {
                        if (i2 == 0) {
                            arrayList = dialogFilter.include_peers;
                            arrayList2 = vp7Var.h;
                        } else {
                            arrayList = dialogFilter.exclude_peers;
                            arrayList2 = vp7Var.i;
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
                            i19 = ide.f(i19, 1, j, arrayList2);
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
                    ys5 ys5Var = ys5.w;
                    if (ys5Var.c()) {
                        ys5Var.b();
                        e eVar2 = fragmentContextView.h;
                        if (eVar2 != null && fragmentContextView.F0 != null) {
                            ws5 ws5Var = new ws5(fragmentContextView.getContext(), 1);
                            ws5Var.r(true);
                            ws5Var.d = 2300L;
                            ws5Var.a0 = true;
                            ws5Var.e = true;
                            ws5Var.o(11.0f, 6.0f, 11.0f, 7.0f);
                            ws5Var.y0 = -cn.M(6.0f);
                            fragmentContextView.E0 = ws5Var;
                            ws5Var.setPadding(cn.M(8.0f), 0, cn.M(8.0f), 0);
                            if (eVar2 instanceof yx1) {
                                ws5Var.l(((yx1) eVar2).P, null);
                            }
                            ws5Var.v(xo6.M0(2131744719, null));
                            ws5Var.u0 = new pi(ws5Var, b2);
                            fragmentContextView.F0.addView(ws5Var, mgf.e(-1, j38.f2, 55));
                            ws5Var.A(fragmentContextView.J, true);
                        }
                    }
                }
                fragmentContextView.G0 = currentTimeMillis;
                break;
            case 15:
                oz4 oz4Var = (oz4) this.b;
                s7 s7Var = (s7) this.c;
                int indexOf = oz4Var.K.indexOf(s7Var.getFilter());
                if (oz4Var.N != indexOf) {
                    oz4Var.N = indexOf;
                    oz4Var.f();
                    break;
                } else if (s7Var.getFilter().h) {
                    if (s7Var.a.f) {
                        nq4 filter = s7Var.getFilter();
                        oz4Var.g(filter);
                        nz4 nz4Var = oz4Var.M;
                        if (nz4Var != null) {
                            ((kp3) nz4Var).a(filter);
                            break;
                        }
                    } else {
                        s7Var.setSelectedForDelete(true);
                        break;
                    }
                }
                break;
            case 16:
                m31.u((Activity) this.b, ((TL_fragment.TL_collectibleInfo) this.c).url);
                break;
            case 17:
                gi giVar = (gi) this.b;
                i01 i01Var = (i01) this.c;
                giVar.run();
                i01Var.dismiss();
                break;
            case 18:
                ((hj2) this.c).a(Long.valueOf(((t25) this.b).d));
                break;
            case 19:
                i35 i35Var = (i35) this.b;
                i35Var.f((q17) this.c, false);
                i35Var.J.p();
                break;
            case 20:
                final t55 t55Var = (t55) this.b;
                final p8 p8Var = (p8) this.c;
                if (t55Var.d) {
                    if (!p8Var.a.U) {
                        p8Var.b(true);
                        String str2 = t55Var.h;
                        kyc kycVar2 = new kyc() { // from class: s55
                            @Override // kyc
                            public final void a(Object obj) {
                                byte b6 = b4;
                                p8 p8Var2 = p8Var;
                                t55 t55Var2 = t55Var;
                                switch (b6) {
                                    case 0:
                                        p8Var2.b(false);
                                        u55 u55Var = (u55) t55Var2;
                                        cn.h3(new dp4(u55Var, (byte) 22), 200L);
                                        u55Var.r.dismiss();
                                        break;
                                    default:
                                        p8Var2.b(false);
                                        xp0.c((TLRPC.TL_error) obj, t55Var2.n, t55Var2.c, new r55(t55Var2, (byte) 1));
                                        break;
                                }
                            }
                        };
                        kyc kycVar3 = new kyc() { // from class: s55
                            @Override // kyc
                            public final void a(Object obj) {
                                byte b6 = b3;
                                p8 p8Var2 = p8Var;
                                t55 t55Var2 = t55Var;
                                switch (b6) {
                                    case 0:
                                        p8Var2.b(false);
                                        u55 u55Var = (u55) t55Var2;
                                        cn.h3(new dp4(u55Var, (byte) 22), 200L);
                                        u55Var.r.dismiss();
                                        break;
                                    default:
                                        p8Var2.b(false);
                                        xp0.c((TLRPC.TL_error) obj, t55Var2.n, t55Var2.c, new r55(t55Var2, (byte) 1));
                                        break;
                                }
                            }
                        };
                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(hwc.w0);
                        TLMethod_payments_applyGiftCode tLMethod_payments_applyGiftCode = new TLMethod_payments_applyGiftCode();
                        tLMethod_payments_applyGiftCode.slug = str2;
                        connectionsManager.sendRequest(tLMethod_payments_applyGiftCode, new gq0(kycVar3, kycVar2, b4), 2);
                        break;
                    }
                } else {
                    ((u55) t55Var).r.dismiss();
                    break;
                }
                break;
            case 21:
                d75 d75Var = (d75) this.b;
                String str3 = (String) this.c;
                t65 t65Var = (t65) d75Var.a.b;
                t65Var.m.setText(str3);
                EditTextBoldCursor editTextBoldCursor = t65Var.m;
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
                t65Var.y = str3;
                t65Var.f();
                t65Var.z = null;
                t65Var.i(str3);
                cn.x1(t65Var.m);
                t65Var.g();
                break;
            case 22:
                d75 d75Var2 = (d75) this.b;
                a75 a75Var = (a75) this.c;
                up4 up4Var = d75Var2.a;
                long j3 = a75Var.a;
                t65 t65Var2 = (t65) up4Var.b;
                t65Var2.x.F0(j3);
                t65Var2.j();
                cn.x1(t65Var2.m);
                t65Var2.g();
                zt9 zt9Var = t65Var2.f;
                zt9Var.getClass();
                ArrayList arrayList5 = new ArrayList();
                arrayList5.add(Long.valueOf(j3));
                zu9 zu9Var = zt9Var.a;
                zu9Var.P = null;
                zu9Var.R = null;
                pu9 pu9Var = zu9Var.d;
                pu9Var.v(null);
                pu9Var.t(arrayList5);
                zu9Var.L0();
                break;
            case 23:
                final g85 g85Var = (g85) this.b;
                final TLRPC.User user = (TLRPC.User) this.c;
                g76 I = g76.I(g85Var.c, g85Var.K0, (View) view.getParent());
                I.b(R.drawable.profile_discuss, xo6.M0(2131745154, null), new Runnable() { // from class: y75
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b6 = b4;
                        TLRPC.User user2 = user;
                        g85 g85Var2 = g85Var;
                        switch (b6) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("user_id", user2.id);
                                yx1 yx1Var = new yx1(bundle);
                                e eVar3 = g85Var2.q1;
                                if (eVar3 == null) {
                                    e T = LaunchActivity.T();
                                    if (T != null) {
                                        wi0 wi0Var = new wi0();
                                        wi0Var.a = true;
                                        T.showAsSheet(yx1Var, wi0Var);
                                        break;
                                    }
                                } else {
                                    eVar3.presentFragment(yx1Var);
                                    break;
                                }
                                break;
                            default:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("user_id", user2.id);
                                ProfileActivity profileActivity = new ProfileActivity(bundle2, null);
                                e eVar4 = g85Var2.q1;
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
                I.b(R.drawable.msg_openprofile, xo6.M0(2131747348, null), new Runnable() { // from class: y75
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b6 = b3;
                        TLRPC.User user2 = user;
                        g85 g85Var2 = g85Var;
                        switch (b6) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("user_id", user2.id);
                                yx1 yx1Var = new yx1(bundle);
                                e eVar3 = g85Var2.q1;
                                if (eVar3 == null) {
                                    e T = LaunchActivity.T();
                                    if (T != null) {
                                        wi0 wi0Var = new wi0();
                                        wi0Var.a = true;
                                        T.showAsSheet(yx1Var, wi0Var);
                                        break;
                                    }
                                } else {
                                    eVar3.presentFragment(yx1Var);
                                    break;
                                }
                                break;
                            default:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("user_id", user2.id);
                                ProfileActivity profileActivity = new ProfileActivity(bundle2, null);
                                e eVar4 = g85Var2.q1;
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
                I.Z(g85Var.m1.c1((View) view.getParent(), false));
                I.c0();
                break;
            case 24:
                f81 f81Var = (f81) this.b;
                oz7 oz7Var = (oz7) this.c;
                if (!f81Var.U) {
                    oz7Var.dismiss();
                    break;
                }
                break;
            case 25:
                bh5 bh5Var = (bh5) this.b;
                xy7 xy7Var = (xy7) this.c;
                if (!bh5Var.m) {
                    xy7Var.dismiss();
                    break;
                }
                break;
            case 26:
                kj5 kj5Var = (kj5) this.b;
                TextView textView2 = (TextView) this.c;
                yl5 yl5Var = kj5Var.I;
                fh2 fh2Var = yl5Var.S2;
                if (fh2Var != null && fh2Var.w) {
                    yl5Var.x1(textView2);
                    break;
                }
                break;
            case 27:
                new ll5((LaunchActivity) this.c, (wb) this.b).show();
                break;
            case 28:
                tj5 tj5Var = (tj5) this.b;
                yl5 yl5Var2 = (yl5) this.c;
                fh2 fh2Var2 = tj5Var.m0;
                if (fh2Var2 == null || !fh2Var2.b.rtmp_stream) {
                    fn5.j0 = false;
                    yl5Var2.dismiss();
                    break;
                } else {
                    j9a.f(yl5Var2.a2);
                    break;
                }
            default:
                iq5 iq5Var = (iq5) this.b;
                ((vh2) this.c).run();
                iq5Var.dismiss();
                break;
        }
    }
}
