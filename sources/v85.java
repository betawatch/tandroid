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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class v85 implements mkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ v85(g61 g61Var, g61 g61Var2, mp7 mp7Var, nvb nvbVar, ei4 ei4Var, d95 d95Var) {
        this.a = (byte) 1;
        this.b = g61Var;
        this.c = g61Var2;
        this.e = mp7Var;
        this.d = nvbVar;
        this.f = ei4Var;
        this.g = d95Var;
    }

    @Override // mkc
    public final void a(Object obj) {
        pk3 pk3Var;
        SpannableString spannableString;
        final byte b;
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
                dq7 dq7Var = (dq7) obj4;
                nvb nvbVar = (nvb) obj3;
                cv6 cv6Var = (cv6) obj2;
                String str = (String) obj;
                ((g61) obj7).setLoading(false);
                ((g61) obj6).setEnabled(true);
                ((ImageView) obj5).setEnabled(true);
                if (str != null) {
                    h41.d0(str, dq7Var.E, nvbVar);
                    cv6Var.run();
                    break;
                } else {
                    dq7Var.dismiss();
                    break;
                }
            case 1:
                g61 g61Var = (g61) obj6;
                mp7 mp7Var = (mp7) obj5;
                nvb nvbVar2 = (nvb) obj3;
                ei4 ei4Var = (ei4) obj4;
                d95 d95Var = (d95) obj2;
                String str2 = (String) obj;
                ((g61) obj7).setLoading(false);
                g61Var.setLoading(false);
                if (str2 != null) {
                    h41.d0(str2, mp7Var.E, nvbVar2);
                    ei4Var.run();
                    g61Var.setEnabled((d95Var.n || d95Var.o) ? false : true);
                    break;
                } else {
                    mp7Var.dismiss();
                    break;
                }
                break;
            case 2:
                LaunchActivity launchActivity = (LaunchActivity) obj7;
                p11 p11Var = (p11) obj6;
                uh5 uh5Var = (uh5) obj5;
                ei1 ei1Var = (ei1) obj4;
                Long l = (Long) obj3;
                qd2 qd2Var = (qd2) obj2;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                String str3 = LaunchActivity.C1;
                if (tL_premium_boostsStatus != null) {
                    ei1Var.b(l.longValue(), tL_premium_boostsStatus, new v85(launchActivity, p11Var, l, tL_premium_boostsStatus, qd2Var, uh5Var, (byte) 3));
                    break;
                } else {
                    if (p11Var != null) {
                        p11Var.b();
                    }
                    if (uh5Var != null) {
                        uh5Var.run();
                        break;
                    }
                }
                break;
            case 3:
                LaunchActivity launchActivity2 = (LaunchActivity) obj7;
                p11 p11Var2 = (p11) obj6;
                Long l2 = (Long) obj5;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = (TL_stories.TL_premium_boostsStatus) obj4;
                qd2 qd2Var2 = (qd2) obj3;
                uh5 uh5Var2 = (uh5) obj2;
                di1 di1Var = (di1) obj;
                String str4 = LaunchActivity.C1;
                if (p11Var2 != null) {
                    p11Var2.b();
                }
                e Q = LaunchActivity.Q();
                if (Q instanceof wn6) {
                    Q = ((wn6) Q).c0();
                }
                e eVar = Q;
                if (eVar != null) {
                    nvb resourceProvider = eVar.getResourceProvider();
                    if (eVar.getLastStoryViewer() != null && eVar.getLastStoryViewer().K0) {
                        resourceProvider = eVar.getLastStoryViewer().E;
                    }
                    z86 z86Var = new z86(19, launchActivity2.P, resourceProvider, launchActivity2, eVar);
                    z86Var.m1(di1Var);
                    if (!(eVar instanceof gw1) ? !(!(eVar instanceof xl3) || (pk3Var = ((xl3) eVar).H3) == null || pk3Var.getCurrentFragmetDialogId() != l2.longValue()) : ((gw1) eVar).a() == l2.longValue()) {
                        z = true;
                    }
                    z86Var.l1(tL_premium_boostsStatus2, z);
                    z86Var.n1(l2.longValue());
                    z86Var.X1 = qd2Var2;
                    eVar.showDialog(z86Var);
                    if (uh5Var2 != null) {
                        try {
                            uh5Var2.run();
                            break;
                        } catch (Exception e) {
                            if4.g(e, true);
                            return;
                        }
                    }
                }
                break;
            case 4:
                final hs7 hs7Var = (hs7) obj7;
                db6 db6Var = (db6) obj6;
                String str5 = (String) obj5;
                TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) obj4;
                nx2 nx2Var = (nx2) obj3;
                CharacterStyle characterStyle = (CharacterStyle) obj2;
                final TLRPC.User user = (TLRPC.User) obj;
                rr7 rr7Var = hs7Var.a;
                if (rr7Var.getParentActivity() != null) {
                    final TLRPC.UserFull Y1 = user != null ? hs7Var.a().Y1(user.id) : null;
                    sy5 L = sy5.L(rr7Var, db6Var);
                    o1a o1aVar = new o1a(rr7Var.getParentActivity(), hs7Var.b);
                    L.p = new kn1(o1aVar, b3);
                    ds7 ds7Var = new ds7(hs7Var, user, str5, z ? (byte) 1 : (byte) 0);
                    sy5 M = L.M();
                    M.b(R.drawable.ic_ab_back, fg6.M0(2131753741, null), new uo1(L, z ? (byte) 1 : (byte) 0), false);
                    M.k();
                    M.b(R.drawable.msg_addbot, fg6.M0(2131751675, null), new ci7((Object) hs7Var, (Object) L, (Object) str5, (byte) 14), false);
                    byte b4 = 15;
                    M.b(R.drawable.menu_contact_existing, fg6.M0(2131754368, null), new ub7(ds7Var, b4), false);
                    if (tL_contact == null && (user == null || !nx2Var.g0.containsKey(Long.valueOf(user.id)))) {
                        L.b(R.drawable.msg_contact_add, fg6.M0(2131754370, null), new f20(L, M, (byte) 7), false);
                        L.k();
                    }
                    if (user == null) {
                        L.b(R.drawable.menu_invit_telegram, fg6.M0(2131748854, null), new ci7(hs7Var, str5, nx2Var, b4), false);
                        L.b(R.drawable.msg_calls_regular, fg6.M0(2131743116, null), new cs7(hs7Var, str5, (byte) 2), false);
                        L.b(R.drawable.msg_copy, fg6.M0(2131751718, null), new cs7(hs7Var, str5, (byte) 3), false);
                        L.k();
                        L.p(13, -1, fg6.M0(2131747508, null));
                        spannableString = null;
                    } else {
                        spannableString = null;
                        L.b(R.drawable.msg_discussion, fg6.M0(2131745274, null), new sj7(hs7Var, user, (byte) 10), false);
                        if (ijc.D(user)) {
                            b = 1;
                        } else {
                            CharSequence M0 = fg6.M0(2131743115, null);
                            final byte b5 = z ? (byte) 1 : (byte) 0;
                            L.b(R.drawable.msg_calls, M0, new Runnable() { // from class: bs7
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b6 = b5;
                                    hs7 hs7Var2 = hs7Var;
                                    switch (b6) {
                                        case 0:
                                            rr7 rr7Var2 = hs7Var2.a;
                                            TLRPC.UserFull userFull = Y1;
                                            xsc.m(user, false, userFull != null && userFull.video_calls_available, rr7Var2.getParentActivity(), userFull, rr7Var2.getAccountInstance());
                                            break;
                                        default:
                                            rr7 rr7Var3 = hs7Var2.a;
                                            TLRPC.UserFull userFull2 = Y1;
                                            xsc.m(user, true, userFull2 != null && userFull2.video_calls_available, rr7Var3.getParentActivity(), userFull2, rr7Var3.getAccountInstance());
                                            break;
                                    }
                                }
                            }, false);
                            b = 1;
                            L.b(R.drawable.msg_videocall, fg6.M0(2131743205, null), new Runnable() { // from class: bs7
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b6 = b;
                                    hs7 hs7Var2 = hs7Var;
                                    switch (b6) {
                                        case 0:
                                            rr7 rr7Var2 = hs7Var2.a;
                                            TLRPC.UserFull userFull = Y1;
                                            xsc.m(user, false, userFull != null && userFull.video_calls_available, rr7Var2.getParentActivity(), userFull, rr7Var2.getAccountInstance());
                                            break;
                                        default:
                                            rr7 rr7Var3 = hs7Var2.a;
                                            TLRPC.UserFull userFull2 = Y1;
                                            xsc.m(user, true, userFull2 != null && userFull2.video_calls_available, rr7Var3.getParentActivity(), userFull2, rr7Var3.getAccountInstance());
                                            break;
                                    }
                                }
                            }, false);
                        }
                        L.b(R.drawable.msg_calls_regular, fg6.M0(2131743116, null), new cs7(hs7Var, str5, z ? (byte) 1 : (byte) 0), false);
                        L.b(R.drawable.msg_copy, fg6.M0(2131751718, null), new cs7(hs7Var, str5, b), false);
                        L.k();
                        L.n(user, fg6.M0(2131743140, null), new ci7((Object) hs7Var, (Object) o1aVar, (Object) user, (byte) 13));
                    }
                    if (characterStyle instanceof egc) {
                        String url = ((egc) characterStyle).getURL();
                        if (url == null) {
                            url = "";
                        }
                        String trim = url.trim();
                        if (trim.startsWith("tel:")) {
                            trim = trim.substring(4);
                        }
                        if (trim.length() > 204) {
                            trim = trim.substring(0, yt7.h3).concat("…");
                        }
                        spannableString = new SpannableString(trim);
                        spannableString.setSpan(characterStyle, 0, spannableString.length(), 33);
                    }
                    hs7Var.h(o1aVar, L, db6Var, characterStyle, spannableString);
                    break;
                }
                break;
            default:
                TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr = (TL_wallet.inputTonConnectOauthSession[]) obj5;
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) obj4;
                qy0 qy0Var = (qy0) obj3;
                hf hfVar = (hf) obj2;
                TL_wallet.inputTonConnectOauthSession inputtonconnectoauthsession = (TL_wallet.inputTonConnectOauthSession) obj;
                ((qy0[]) obj7)[0] = null;
                ix7.a = null;
                if (!((boolean[]) obj6)[0]) {
                    inputtonconnectoauthsessionArr[0] = inputtonconnectoauthsession;
                    if (!tL_urlAuthResultRequest.request_write_access && !tL_urlAuthResultRequest.request_phone_number) {
                        hfVar.run();
                        break;
                    } else {
                        ix7.a = qy0Var;
                        qy0Var.show();
                        break;
                    }
                } else {
                    Arrays.fill(inputtonconnectoauthsession.challenge_answer, (byte) 0);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ v85(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.e = obj3;
        this.f = obj4;
        this.d = obj5;
        this.g = obj6;
    }
}
