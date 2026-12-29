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
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.FragmentContextView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.ProxyListActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class vh3 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ vh3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:238:0x05fc  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        ci9 W;
        ubf ubfVar;
        ArrayList<g8c> arrayList;
        ArrayList arrayList2;
        byte b = 7;
        byte b2 = 3;
        ArrayList arrayList3 = null;
        final byte b3 = 1;
        final byte b4 = 0;
        switch (this.a) {
            case 0:
                yh3 yh3Var = (yh3) this.b;
                f8f f8fVar = (f8f) this.c;
                yh3Var.v2 = !yh3Var.v2;
                f8fVar.O(true);
                break;
            case 1:
                oi3 oi3Var = (oi3) this.b;
                x81 x81Var = (x81) this.c;
                ni3 ni3Var = oi3Var.R1;
                eb5[] eb5VarArr = oi3Var.V1;
                for (eb5 eb5Var : eb5VarArr) {
                    if (eb5Var != null) {
                        boolean z = eb5Var.b;
                    }
                }
                oi2 oi2Var = (oi2) view;
                int intValue = ((Integer) oi2Var.getTag()).intValue();
                eb5 eb5Var2 = eb5VarArr[intValue];
                boolean z2 = eb5Var2.b;
                boolean z3 = !z2;
                if (z2 != z3) {
                    eb5Var2.b = z3;
                    eb5Var2.c = true;
                    z2 = z3;
                }
                oi2Var.c(z2, true);
                boolean z4 = eb5VarArr[intValue].b;
                ArrayList arrayList4 = x81Var.d;
                HashSet hashSet = x81Var.j;
                if (intValue == 0) {
                    x81Var.m = z4;
                } else if (intValue != 1) {
                    if (intValue == 2) {
                        arrayList3 = x81Var.e;
                        x81Var.o = z4;
                    } else if (intValue == 3) {
                        arrayList3 = x81Var.f;
                        x81Var.p = z4;
                    } else if (intValue == 4) {
                        arrayList3 = x81Var.g;
                        x81Var.q = z4;
                    } else if (intValue == 7) {
                        arrayList3 = x81Var.h;
                    }
                    if (arrayList3 != null) {
                        for (int i = 0; i < arrayList3.size(); i++) {
                            if (((w81) arrayList3.get(i)).d == intValue) {
                                if (z4) {
                                    if (!hashSet.contains(arrayList3.get(i))) {
                                        hashSet.add((w81) arrayList3.get(i));
                                        x81Var.g((w81) arrayList3.get(i), true);
                                    }
                                } else if (hashSet.contains(arrayList3.get(i))) {
                                    hashSet.remove(arrayList3.get(i));
                                    x81Var.g((w81) arrayList3.get(i), false);
                                }
                            }
                        }
                    }
                    oi3Var.Y1.d();
                    oi3Var.U1.a(ni3Var.d(), true);
                    ni3Var.c(true);
                    break;
                } else {
                    x81Var.n = z4;
                }
                arrayList3 = arrayList4;
                if (arrayList3 != null) {
                }
                oi3Var.Y1.d();
                oi3Var.U1.a(ni3Var.d(), true);
                ni3Var.c(true);
            case 2:
                an3 an3Var = (an3) this.b;
                ((h16) this.c).v();
                an3Var.presentFragment(new ProxyListActivity());
                break;
            case 3:
                ((an3) this.b).Z3((ze[]) this.c);
                break;
            case 4:
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout[]) this.b)[0].getSwipeBack().e(((int[]) this.c)[0]);
                break;
            case 5:
                an3 an3Var2 = (an3) this.b;
                an3Var2.S4((ArrayList) this.c, ex7.m1, false, false, null);
                an3Var2.finishPreviewFragment();
                break;
            case 6:
                ((an3) this.b).v4((zzf) this.c);
                break;
            case 7:
                zn3 zn3Var = (zn3) this.b;
                View.OnClickListener onClickListener = (View.OnClickListener) this.c;
                if (zn3Var.getAlpha() > 0.5f && onClickListener != null) {
                    onClickListener.onClick(view);
                    break;
                }
                break;
            case 8:
                j81 j81Var = (j81) this.b;
                e eVar = (e) this.c;
                j81Var.dismiss();
                eVar.presentFragment(new t81());
                break;
            case 9:
                f24 f24Var = (f24) this.b;
                nn nnVar = (nn) this.c;
                m8 m8Var = f24Var.z1;
                if (m8Var != null) {
                    m8Var.d(true);
                    f24Var.z1 = null;
                    SpannableString spannableString = new SpannableString(dc7.V(cn.e(f24Var.a, nnVar.getDocumentId())));
                    spannableString.setSpan(nnVar, 0, spannableString.length(), 33);
                    if (nm.g(spannableString)) {
                        new v41((FrameLayout) f24Var.b, f24Var.K0).i(fj6.M0(2131751107, null)).j();
                        break;
                    }
                }
                break;
            case 10:
                m54 m54Var = (m54) this.b;
                odb odbVar = (odb) this.c;
                u54 u54Var = m54Var.w;
                k34 k34Var = u54Var.H0;
                if (k34Var.indexOfChild(odbVar) != -1 && (W = k34Var.W(odbVar)) != null) {
                    if (W.b() == u54Var.j1) {
                        if (u54Var.l1 != null) {
                            w44 w44Var = u54Var.x1;
                            if (w44Var != null) {
                                w44Var.x(u54Var.N1.id);
                                break;
                            }
                        } else {
                            SharedPreferences.Editor edit = mk7.w1(u54Var.g1).e4.edit();
                            String str = "group_hide_stickers_" + u54Var.N1.id;
                            TLRPC.StickerSet stickerSet = u54Var.N1.stickerset;
                            edit.putLong(str, stickerSet != null ? stickerSet.id : 0L).apply();
                            u54Var.Y(false);
                            m54 m54Var2 = u54Var.C0;
                            if (m54Var2 != null) {
                                m54Var2.f();
                                break;
                            }
                        }
                    } else if (m54Var.h.get(W.b()) == u54Var.n1) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(m54Var.c);
                        alertDialog$Builder.a.V = fj6.M0(2131751986, null);
                        alertDialog$Builder.a.X = fj6.M0(2131751987, null);
                        alertDialog$Builder.j(fj6.M0(2131752022, null), new uu3(m54Var, b));
                        alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                        ze zeVar = alertDialog$Builder.a;
                        zeVar.show();
                        TextView textView = (TextView) zeVar.d(-1);
                        if (textView != null) {
                            ane.X(textView, yle.k7, null);
                            break;
                        }
                    }
                }
                break;
            case 11:
                ((jd4) this.b).c.a(Integer.valueOf(((zad) this.c).id));
                break;
            case 12:
                ne4 ne4Var = (ne4) this.b;
                je4 je4Var = (je4) this.c;
                ne4.S = view;
                le4 le4Var = ne4Var.O;
                if (le4Var != null && (ubfVar = le4Var.k) != null) {
                    ubfVar.a(je4Var.a);
                    break;
                }
                break;
            case 13:
                em4 em4Var = (em4) this.b;
                i0c suggestedFilter = ((fm4) this.c).getSuggestedFilter();
                sj7 sj7Var = new sj7();
                TLRPC.TL_textWithEntities tL_textWithEntities = suggestedFilter.filter.title;
                sj7Var.b = tL_textWithEntities.text;
                sj7Var.c = tL_textWithEntities.entities;
                sj7Var.a = 2;
                while (em4Var.e.getMessagesController().O0.get(sj7Var.a) != null) {
                    sj7Var.a++;
                }
                sj7Var.f = em4Var.e.getMessagesController().V0().size();
                sj7Var.d = -1;
                sj7Var.e = -1;
                int i2 = 0;
                while (true) {
                    h0c h0cVar = suggestedFilter.filter;
                    if (i2 >= 2) {
                        if (h0cVar.groups) {
                            int i3 = sj7Var.g;
                            int i4 = mk7.A5;
                            sj7Var.g = i3 | 4;
                        }
                        if (h0cVar.bots) {
                            int i5 = sj7Var.g;
                            int i6 = mk7.A5;
                            sj7Var.g = i5 | 16;
                        }
                        if (h0cVar.contacts) {
                            int i7 = sj7Var.g;
                            int i8 = mk7.A5;
                            sj7Var.g = i7 | 1;
                        }
                        if (h0cVar.non_contacts) {
                            int i9 = sj7Var.g;
                            int i10 = mk7.A5;
                            sj7Var.g = i9 | 2;
                        }
                        byte b5 = 8;
                        if (h0cVar.broadcasts) {
                            int i11 = sj7Var.g;
                            int i12 = mk7.A5;
                            sj7Var.g = i11 | 8;
                        }
                        if (h0cVar.exclude_archived) {
                            int i13 = sj7Var.g;
                            int i14 = mk7.A5;
                            sj7Var.g = i13 | 128;
                        }
                        if (h0cVar.exclude_read) {
                            int i15 = sj7Var.g;
                            int i16 = mk7.A5;
                            sj7Var.g = i15 | 64;
                        }
                        if (h0cVar.exclude_muted) {
                            int i17 = sj7Var.g;
                            int i18 = mk7.A5;
                            sj7Var.g = i17 | 32;
                        }
                        ik4.H0(sj7Var, sj7Var.g, sj7Var.b, sj7Var.c, sj7Var.n, sj7Var.m, sj7Var.h, sj7Var.i, sj7Var.j, true, true, true, true, true, em4Var.e, new nj4(em4Var, suggestedFilter, b5));
                        break;
                    } else {
                        if (i2 == 0) {
                            arrayList = h0cVar.include_peers;
                            arrayList2 = sj7Var.h;
                        } else {
                            arrayList = h0cVar.exclude_peers;
                            arrayList2 = sj7Var.i;
                        }
                        int size = arrayList.size();
                        int i19 = 0;
                        while (i19 < size) {
                            g8c g8cVar = arrayList.get(i19);
                            long j = g8cVar.user_id;
                            if (j == 0) {
                                long j2 = g8cVar.chat_id;
                                if (j2 == 0) {
                                    j2 = g8cVar.channel_id;
                                }
                                j = -j2;
                            }
                            i19 = zkg.f(i19, 1, j, arrayList2);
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
                    cn5 cn5Var = cn5.w;
                    if (cn5Var.c()) {
                        cn5Var.b();
                        e eVar2 = fragmentContextView.h;
                        if (eVar2 != null && fragmentContextView.F0 != null) {
                            an5 an5Var = new an5(fragmentContextView.getContext(), 1);
                            an5Var.r(true);
                            an5Var.d = 2300L;
                            an5Var.a0 = true;
                            an5Var.e = true;
                            an5Var.o(11.0f, 6.0f, 11.0f, 7.0f);
                            an5Var.y0 = -nm.M(6.0f);
                            fragmentContextView.E0 = an5Var;
                            an5Var.setPadding(nm.M(8.0f), 0, nm.M(8.0f), 0);
                            if (eVar2 instanceof yv1) {
                                an5Var.l(((yv1) eVar2).P, null);
                            }
                            an5Var.v(fj6.M0(2131744689, null));
                            an5Var.u0 = new ni(an5Var, b2);
                            fragmentContextView.F0.addView(an5Var, euh.e(-1, ex7.f2, 55));
                            an5Var.A(fragmentContextView.J, true);
                        }
                    }
                }
                fragmentContextView.G0 = currentTimeMillis;
                break;
            case 15:
                jv4 jv4Var = (jv4) this.b;
                q7 q7Var = (q7) this.c;
                int indexOf = jv4Var.K.indexOf(q7Var.getFilter());
                if (jv4Var.N != indexOf) {
                    jv4Var.N = indexOf;
                    jv4Var.f();
                    break;
                } else if (q7Var.getFilter().h) {
                    if (q7Var.a.f) {
                        lm4 filter = q7Var.getFilter();
                        jv4Var.g(filter);
                        iv4 iv4Var = jv4Var.M;
                        if (iv4Var != null) {
                            ((hm3) iv4Var).a(filter);
                            break;
                        }
                    } else {
                        q7Var.setSelectedForDelete(true);
                        break;
                    }
                }
                break;
            case 16:
                f21.u((Activity) this.b, ((dbd) this.c).url);
                break;
            case 17:
                di diVar = (di) this.b;
                dz0 dz0Var = (dz0) this.c;
                diVar.run();
                dz0Var.dismiss();
                break;
            case 18:
                ((ng2) this.c).a(Long.valueOf(((oy4) this.b).d));
                break;
            case 19:
                dz4 dz4Var = (dz4) this.b;
                dz4Var.f((rv6) this.c, false);
                dz4Var.J.p();
                break;
            case 20:
                final o15 o15Var = (o15) this.b;
                final n8 n8Var = (n8) this.c;
                if (o15Var.d) {
                    if (!n8Var.a.U) {
                        n8Var.b(true);
                        String str2 = o15Var.h;
                        ubf ubfVar2 = new ubf() { // from class: n15
                            @Override // ubf
                            public final void a(Object obj) {
                                byte b6 = b4;
                                n8 n8Var2 = n8Var;
                                o15 o15Var2 = o15Var;
                                switch (b6) {
                                    case 0:
                                        n8Var2.b(false);
                                        p15 p15Var = (p15) o15Var2;
                                        nm.i3(new al4(p15Var, (byte) 23), 200L);
                                        p15Var.r.dismiss();
                                        break;
                                    default:
                                        n8Var2.b(false);
                                        xo0.c((TLRPC.TL_error) obj, o15Var2.n, o15Var2.c, new m15(o15Var2, (byte) 1));
                                        break;
                                }
                            }
                        };
                        ubf ubfVar3 = new ubf() { // from class: n15
                            @Override // ubf
                            public final void a(Object obj) {
                                byte b6 = b3;
                                n8 n8Var2 = n8Var;
                                o15 o15Var2 = o15Var;
                                switch (b6) {
                                    case 0:
                                        n8Var2.b(false);
                                        p15 p15Var = (p15) o15Var2;
                                        nm.i3(new al4(p15Var, (byte) 23), 200L);
                                        p15Var.r.dismiss();
                                        break;
                                    default:
                                        n8Var2.b(false);
                                        xo0.c((TLRPC.TL_error) obj, o15Var2.n, o15Var2.c, new m15(o15Var2, (byte) 1));
                                        break;
                                }
                            }
                        };
                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(t9f.w0);
                        l7e l7eVar = new l7e();
                        l7eVar.slug = str2;
                        connectionsManager.sendRequest(l7eVar, new ep0(ubfVar3, ubfVar2, b4), 2);
                        break;
                    }
                } else {
                    ((p15) o15Var).r.dismiss();
                    break;
                }
                break;
            case 21:
                x25 x25Var = (x25) this.b;
                String str3 = (String) this.c;
                n25 n25Var = (n25) x25Var.a.b;
                n25Var.m.setText(str3);
                EditTextBoldCursor editTextBoldCursor = n25Var.m;
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
                n25Var.y = str3;
                n25Var.f();
                n25Var.z = null;
                n25Var.i(str3);
                nm.x1(n25Var.m);
                n25Var.g();
                break;
            case 22:
                x25 x25Var2 = (x25) this.b;
                u25 u25Var = (u25) this.c;
                be3 be3Var = x25Var2.a;
                long j3 = u25Var.a;
                n25 n25Var2 = (n25) be3Var.b;
                n25Var2.x.a(j3);
                n25Var2.j();
                nm.x1(n25Var2.m);
                n25Var2.g();
                v87 v87Var = n25Var2.f;
                v87Var.getClass();
                ArrayList arrayList5 = new ArrayList();
                arrayList5.add(Long.valueOf(j3));
                hn9 hn9Var = (hn9) v87Var.b;
                hn9Var.O = null;
                xm9 xm9Var = hn9Var.d;
                xm9Var.w(null);
                xm9Var.u(arrayList5);
                hn9Var.E0();
                break;
            case 23:
                final a45 a45Var = (a45) this.b;
                final k2d k2dVar = (k2d) this.c;
                h16 I = h16.I(a45Var.c, a45Var.K0, (View) view.getParent());
                I.b(R.drawable.profile_discuss, fj6.M0(2131745124, null), new Runnable() { // from class: s35
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b6 = b4;
                        k2d k2dVar2 = k2dVar;
                        a45 a45Var2 = a45Var;
                        switch (b6) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("user_id", k2dVar2.id);
                                yv1 yv1Var = new yv1(bundle);
                                e eVar3 = a45Var2.q1;
                                if (eVar3 == null) {
                                    e T = LaunchActivity.T();
                                    if (T != null) {
                                        ai0 ai0Var = new ai0();
                                        ai0Var.a = true;
                                        T.showAsSheet(yv1Var, ai0Var);
                                        break;
                                    }
                                } else {
                                    eVar3.presentFragment(yv1Var);
                                    break;
                                }
                                break;
                            default:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("user_id", k2dVar2.id);
                                ProfileActivity profileActivity = new ProfileActivity(bundle2, null);
                                e eVar4 = a45Var2.q1;
                                if (eVar4 == null) {
                                    e T2 = LaunchActivity.T();
                                    if (T2 != null) {
                                        ai0 ai0Var2 = new ai0();
                                        ai0Var2.a = true;
                                        T2.showAsSheet(profileActivity, ai0Var2);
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
                I.b(R.drawable.msg_openprofile, fj6.M0(2131747318, null), new Runnable() { // from class: s35
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b6 = b3;
                        k2d k2dVar2 = k2dVar;
                        a45 a45Var2 = a45Var;
                        switch (b6) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("user_id", k2dVar2.id);
                                yv1 yv1Var = new yv1(bundle);
                                e eVar3 = a45Var2.q1;
                                if (eVar3 == null) {
                                    e T = LaunchActivity.T();
                                    if (T != null) {
                                        ai0 ai0Var = new ai0();
                                        ai0Var.a = true;
                                        T.showAsSheet(yv1Var, ai0Var);
                                        break;
                                    }
                                } else {
                                    eVar3.presentFragment(yv1Var);
                                    break;
                                }
                                break;
                            default:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("user_id", k2dVar2.id);
                                ProfileActivity profileActivity = new ProfileActivity(bundle2, null);
                                e eVar4 = a45Var2.q1;
                                if (eVar4 == null) {
                                    e T2 = LaunchActivity.T();
                                    if (T2 != null) {
                                        ai0 ai0Var2 = new ai0();
                                        ai0Var2.a = true;
                                        T2.showAsSheet(profileActivity, ai0Var2);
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
                I.Z(a45Var.m1.c1((View) view.getParent(), false));
                I.c0();
                break;
            case 24:
                w61 w61Var = (w61) this.b;
                kt7 kt7Var = (kt7) this.c;
                if (!w61Var.U) {
                    kt7Var.dismiss();
                    break;
                }
                break;
            case 25:
                rc5 rc5Var = (rc5) this.b;
                ts7 ts7Var = (ts7) this.c;
                if (!rc5Var.m) {
                    ts7Var.dismiss();
                    break;
                }
                break;
            case 26:
                we5 we5Var = (we5) this.b;
                TextView textView2 = (TextView) this.c;
                og5 og5Var = (og5) we5Var.J;
                oe2 oe2Var = og5Var.S2;
                if (oe2Var != null && oe2Var.w) {
                    og5Var.x1(textView2);
                    break;
                }
                break;
            case 27:
                new bg5((LaunchActivity) this.c, (ub) this.b).show();
                break;
            case 28:
                ye5 ye5Var = (ye5) this.b;
                og5 og5Var2 = (og5) this.c;
                oe2 oe2Var2 = ye5Var.m0;
                if (oe2Var2 == null || !oe2Var2.b.rtmp_stream) {
                    th5.j0 = false;
                    og5Var2.dismiss();
                    break;
                } else {
                    h1a.f(og5Var2.a2);
                    break;
                }
            default:
                nk5 nk5Var = (nk5) this.b;
                ((ef2) this.c).run();
                nk5Var.dismiss();
                break;
        }
    }
}
