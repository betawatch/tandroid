// default package

import android.text.SpannableString;
import android.text.style.CharacterStyle;
import android.widget.ImageView;
import java.util.Arrays;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wa5 implements cnc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ wa5(o61 o61Var, o61 o61Var2, jr7 jr7Var, cyb cybVar, pj4 pj4Var, eb5 eb5Var) {
        this.a = (byte) 1;
        this.b = o61Var;
        this.c = o61Var2;
        this.e = jr7Var;
        this.d = cybVar;
        this.f = pj4Var;
        this.g = eb5Var;
    }

    @Override // cnc
    public final void a(Object obj) {
        gl3 gl3Var;
        SpannableString spannableString;
        final byte b;
        SpannableString spannableString2;
        byte b2 = this.a;
        byte b3 = 1;
        Object obj2 = this.g;
        Object obj3 = this.d;
        Object obj4 = this.f;
        Object obj5 = this.e;
        Object obj6 = this.c;
        Object obj7 = this.b;
        boolean z = false;
        z = false;
        z = false;
        z = false;
        switch (b2) {
            case 0:
                as7 as7Var = (as7) obj4;
                cyb cybVar = (cyb) obj3;
                ww6 ww6Var = (ww6) obj2;
                String str = (String) obj;
                ((o61) obj7).setLoading(false);
                ((o61) obj6).setEnabled(true);
                ((ImageView) obj5).setEnabled(true);
                if (str != null) {
                    m41.d0(str, as7Var.E, cybVar);
                    ww6Var.run();
                    break;
                } else {
                    as7Var.dismiss();
                    break;
                }
            case 1:
                o61 o61Var = (o61) obj6;
                jr7 jr7Var = (jr7) obj5;
                cyb cybVar2 = (cyb) obj3;
                pj4 pj4Var = (pj4) obj4;
                eb5 eb5Var = (eb5) obj2;
                String str2 = (String) obj;
                ((o61) obj7).setLoading(false);
                o61Var.setLoading(false);
                if (str2 != null) {
                    m41.d0(str2, jr7Var.E, cybVar2);
                    pj4Var.run();
                    o61Var.setEnabled((eb5Var.n || eb5Var.o) ? false : true);
                    break;
                } else {
                    jr7Var.dismiss();
                    break;
                }
                break;
            case 2:
                LaunchActivity launchActivity = (LaunchActivity) obj7;
                u11 u11Var = (u11) obj6;
                d86 d86Var = (d86) obj5;
                ji1 ji1Var = (ji1) obj4;
                Long l = (Long) obj3;
                yd2 yd2Var = (yd2) obj2;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                String str3 = LaunchActivity.D1;
                if (tL_premium_boostsStatus != null) {
                    ji1Var.b(l.longValue(), tL_premium_boostsStatus, new wa5(launchActivity, u11Var, l, tL_premium_boostsStatus, yd2Var, d86Var, (byte) 3));
                    break;
                } else {
                    if (u11Var != null) {
                        u11Var.b();
                    }
                    if (d86Var != null) {
                        d86Var.run();
                        break;
                    }
                }
                break;
            case 3:
                LaunchActivity launchActivity2 = (LaunchActivity) obj7;
                u11 u11Var2 = (u11) obj6;
                Long l2 = (Long) obj5;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = (TL_stories.TL_premium_boostsStatus) obj4;
                yd2 yd2Var2 = (yd2) obj3;
                d86 d86Var2 = (d86) obj2;
                ii1 ii1Var = (ii1) obj;
                String str4 = LaunchActivity.D1;
                if (u11Var2 != null) {
                    u11Var2.b();
                }
                e Q = LaunchActivity.Q();
                if (Q instanceof bq6) {
                    Q = ((bq6) Q).d0();
                }
                e eVar = Q;
                if (eVar != null) {
                    cyb resourceProvider = eVar.getResourceProvider();
                    if (eVar.getLastStoryViewer() != null && eVar.getLastStoryViewer().K0) {
                        resourceProvider = eVar.getLastStoryViewer().E;
                    }
                    eb6 eb6Var = new eb6(19, launchActivity2.P, resourceProvider, launchActivity2, eVar);
                    eb6Var.m1(ii1Var);
                    if (!(eVar instanceof gw1) ? !(!(eVar instanceof om3) || (gl3Var = ((om3) eVar).H3) == null || gl3Var.getCurrentFragmetDialogId() != l2.longValue()) : ((gw1) eVar).a() == l2.longValue()) {
                        z = true;
                    }
                    eb6Var.l1(tL_premium_boostsStatus2, z);
                    eb6Var.n1(l2.longValue());
                    eb6Var.X1 = yd2Var2;
                    eVar.showDialog(eb6Var);
                    if (d86Var2 != null) {
                        try {
                            d86Var2.run();
                            break;
                        } catch (Exception e) {
                            cg4.g(e, true);
                            return;
                        }
                    }
                }
                break;
            case 4:
                final eu7 eu7Var = (eu7) obj7;
                id6 id6Var = (id6) obj6;
                String str5 = (String) obj5;
                TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) obj4;
                by2 by2Var = (by2) obj3;
                CharacterStyle characterStyle = (CharacterStyle) obj2;
                final TLRPC.User user = (TLRPC.User) obj;
                pt7 pt7Var = eu7Var.a;
                if (pt7Var.getParentActivity() != null) {
                    final TLRPC.UserFull Y1 = user != null ? eu7Var.a().Y1(user.id) : null;
                    v06 L = v06.L(pt7Var, id6Var);
                    m3a m3aVar = new m3a(pt7Var.getParentActivity(), eu7Var.b);
                    L.p = new ln1(m3aVar, b3);
                    au7 au7Var = new au7(eu7Var, user, str5, z ? (byte) 1 : (byte) 0);
                    v06 M = L.M();
                    M.b(R.drawable.ic_ab_back, ki6.M0(2131753742, null), new uo1(L, z ? (byte) 1 : (byte) 0), false);
                    M.k();
                    M.b(R.drawable.msg_addbot, ki6.M0(2131751676, null), new ij7(eu7Var, L, str5, (byte) 15), false);
                    M.b(R.drawable.menu_contact_existing, ki6.M0(2131754368, null), new da7(au7Var, (byte) 19), false);
                    if (tL_contact == null && (user == null || !by2Var.g0.containsKey(Long.valueOf(user.id)))) {
                        L.b(R.drawable.msg_contact_add, ki6.M0(2131754370, null), new j20(L, M, (byte) 7), false);
                        L.k();
                    }
                    if (user == null) {
                        spannableString = null;
                        L.b(R.drawable.menu_invit_telegram, ki6.M0(2131748828, null), new ij7(eu7Var, str5, by2Var, (byte) 16), false);
                        L.b(R.drawable.msg_calls_regular, ki6.M0(2131743077, null), new zt7(eu7Var, str5, (byte) 2), false);
                        L.b(R.drawable.msg_copy, ki6.M0(2131751719, null), new zt7(eu7Var, str5, (byte) 3), false);
                        L.k();
                        L.p(13, -1, ki6.M0(2131747475, null));
                    } else {
                        spannableString = null;
                        L.b(R.drawable.msg_discussion, ki6.M0(2131745235, null), new il7(eu7Var, user, (byte) 13), false);
                        if (wlc.D(user)) {
                            b = 1;
                        } else {
                            CharSequence M0 = ki6.M0(2131743076, null);
                            final byte b4 = z ? (byte) 1 : (byte) 0;
                            L.b(R.drawable.msg_calls, M0, new Runnable() { // from class: yt7
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b5 = b4;
                                    eu7 eu7Var2 = eu7Var;
                                    switch (b5) {
                                        case 0:
                                            pt7 pt7Var2 = eu7Var2.a;
                                            TLRPC.UserFull userFull = Y1;
                                            lvc.m(user, false, userFull != null && userFull.video_calls_available, pt7Var2.getParentActivity(), userFull, pt7Var2.getAccountInstance());
                                            break;
                                        default:
                                            pt7 pt7Var3 = eu7Var2.a;
                                            TLRPC.UserFull userFull2 = Y1;
                                            lvc.m(user, true, userFull2 != null && userFull2.video_calls_available, pt7Var3.getParentActivity(), userFull2, pt7Var3.getAccountInstance());
                                            break;
                                    }
                                }
                            }, false);
                            b = 1;
                            L.b(R.drawable.msg_videocall, ki6.M0(2131743166, null), new Runnable() { // from class: yt7
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b5 = b;
                                    eu7 eu7Var2 = eu7Var;
                                    switch (b5) {
                                        case 0:
                                            pt7 pt7Var2 = eu7Var2.a;
                                            TLRPC.UserFull userFull = Y1;
                                            lvc.m(user, false, userFull != null && userFull.video_calls_available, pt7Var2.getParentActivity(), userFull, pt7Var2.getAccountInstance());
                                            break;
                                        default:
                                            pt7 pt7Var3 = eu7Var2.a;
                                            TLRPC.UserFull userFull2 = Y1;
                                            lvc.m(user, true, userFull2 != null && userFull2.video_calls_available, pt7Var3.getParentActivity(), userFull2, pt7Var3.getAccountInstance());
                                            break;
                                    }
                                }
                            }, false);
                        }
                        L.b(R.drawable.msg_calls_regular, ki6.M0(2131743077, null), new zt7(eu7Var, str5, z ? (byte) 1 : (byte) 0), false);
                        L.b(R.drawable.msg_copy, ki6.M0(2131751719, null), new zt7(eu7Var, str5, b), false);
                        L.k();
                        L.n(user, ki6.M0(2131743101, null), new ij7(eu7Var, m3aVar, user, (byte) 14));
                    }
                    if (characterStyle instanceof qic) {
                        String url = ((qic) characterStyle).getURL();
                        if (url == null) {
                            url = "";
                        }
                        String trim = url.trim();
                        if (trim.startsWith("tel:")) {
                            trim = trim.substring(4);
                        }
                        if (trim.length() > 204) {
                            trim = trim.substring(0, uv7.h3).concat("…");
                        }
                        SpannableString spannableString3 = new SpannableString(trim);
                        spannableString3.setSpan(characterStyle, 0, spannableString3.length(), 33);
                        spannableString2 = spannableString3;
                    } else {
                        spannableString2 = spannableString;
                    }
                    eu7Var.h(m3aVar, L, id6Var, characterStyle, spannableString2);
                    break;
                }
                break;
            default:
                TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr = (TL_wallet.inputTonConnectOauthSession[]) obj5;
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) obj4;
                vy0 vy0Var = (vy0) obj3;
                of ofVar = (of) obj2;
                TL_wallet.inputTonConnectOauthSession inputtonconnectoauthsession = (TL_wallet.inputTonConnectOauthSession) obj;
                ((vy0[]) obj7)[0] = null;
                dz7.a = null;
                if (!((boolean[]) obj6)[0]) {
                    inputtonconnectoauthsessionArr[0] = inputtonconnectoauthsession;
                    if (!tL_urlAuthResultRequest.request_write_access && !tL_urlAuthResultRequest.request_phone_number) {
                        ofVar.run();
                        break;
                    } else {
                        dz7.a = vy0Var;
                        vy0Var.show();
                        break;
                    }
                } else {
                    Arrays.fill(inputtonconnectoauthsession.challenge_answer, (byte) 0);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ wa5(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.e = obj3;
        this.f = obj4;
        this.d = obj5;
        this.g = obj6;
    }
}
