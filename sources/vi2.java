// default package

import android.os.SystemClock;
import android.text.Editable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.InputMethodManager;
import com.google.android.gms.tasks.CancellationToken;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_agent;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vi2 implements jhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ vi2(c cVar, String str, qhe qheVar) {
        this.a = (byte) 17;
        this.b = str;
        this.c = qheVar;
    }

    private final void b(Object obj, Object obj2) {
        boolean z;
        tl8 tl8Var = (tl8) this.b;
        dgd dgdVar = (dgd) this.c;
        gpc gpcVar = (gpc) obj;
        am6 am6Var = tl8Var.c0;
        int i = tl8Var.R;
        tl8Var.b0 = false;
        TLRPC.InputGroupCall inputGroupCall = tl8Var.S;
        if (inputGroupCall == null || inputGroupCall.id != dgdVar.call.id) {
            return;
        }
        if (gpcVar != null) {
            kq7.w1(i).q4(gpcVar.users, false);
            kq7.w1(i).j4(gpcVar.chats, false);
            int i2 = 0;
            while (true) {
                if (i2 >= gpcVar.top_donors.size()) {
                    break;
                }
                if (!gpcVar.top_donors.get(i2).my) {
                    i2++;
                } else if (gpcVar.top_donors.get(i2).stars > 0) {
                    z = true;
                }
            }
            z = false;
            long j = gpcVar.total_stars;
            boolean z2 = (j == tl8Var.U && tl8Var.W == z) ? false : true;
            tl8Var.U = j;
            tl8Var.a0 = gpcVar.top_donors;
            tl8Var.W = z;
            if (z2) {
                tl8Var.i();
            }
            tl8Var.s();
        }
        if (tl8Var.isAttachedToWindow()) {
            an.r(am6Var);
            an.i3(am6Var, 5000L);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0435  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x043d  */
    /* JADX WARN: Removed duplicated region for block: B:422:0x08d3  */
    /* JADX WARN: Removed duplicated region for block: B:424:0x08d8  */
    /* JADX WARN: Removed duplicated region for block: B:463:0x09bb  */
    /* JADX WARN: Removed duplicated region for block: B:478:0x09f8  */
    /* JADX WARN: Removed duplicated region for block: B:480:0x09ff  */
    /* JADX WARN: Removed duplicated region for block: B:493:0x0a2a  */
    @Override // jhe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        TLRPC.TL_messageMediaWebPage tL_messageMediaWebPage;
        TLRPC.TL_webPageAttributeStory tL_webPageAttributeStory;
        boolean z;
        long j;
        InputMethodManager inputMethodManager;
        TLRPC.TL_contacts_found tL_contacts_found;
        TLRPC.User b2;
        TLRPC.User b22;
        TLRPC.Chat O0;
        TLRPC.Chat O02;
        long j2;
        x51 b0;
        int i;
        JSONArray jSONArray;
        l2c l2cVar;
        TLRPC.GroupCall groupCall;
        VoIPService sharedInstance;
        byte b = 9;
        String str = "";
        byte b3 = 15;
        long j3 = 0;
        boolean z2 = true;
        z2 = true;
        byte[] bArr = null;
        int i2 = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        switch (this.a) {
            case 0:
                fj2 fj2Var = (fj2) this.b;
                pi2 pi2Var = (pi2) this.c;
                wgc wgcVar = (wgc) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    an.h3(new ce2(pi2Var, tL_error, (byte) 12));
                    return;
                }
                ArrayList arrayList = new ArrayList();
                if (!(wgcVar instanceof xgc)) {
                    if (wgcVar instanceof ygc) {
                        an.h3(new ce2(fj2Var, pi2Var, (byte) 13));
                        return;
                    }
                    return;
                }
                xgc xgcVar = (xgc) wgcVar;
                at7 messagesStorage = fj2Var.getMessagesStorage();
                ArrayList<TLRPC.ChatTheme> arrayList2 = xgcVar.themes;
                messagesStorage.getClass();
                messagesStorage.K(new vq7(messagesStorage, arrayList2, b));
                fj2Var.getMessagesStorage().r1(xgcVar.users, xgcVar.chats, true, true);
                fj2Var.getMessagesController().q4(xgcVar.users, false);
                fj2Var.getMessagesController().j4(xgcVar.chats, false);
                ArrayList<TLRPC.ChatTheme> arrayList3 = xgcVar.themes;
                int size = arrayList3.size();
                int i3 = 0;
                while (i3 < size) {
                    TLRPC.ChatTheme chatTheme = arrayList3.get(i3);
                    i3++;
                    TLRPC.ChatTheme chatTheme2 = chatTheme;
                    if (chatTheme2 instanceof TLRPC.TL_chatThemeUniqueGift) {
                        arrayList.add((TLRPC.TL_chatThemeUniqueGift) chatTheme2);
                    }
                }
                ArrayList arrayList4 = new ArrayList(arrayList.size());
                for (int i4 = 0; i4 < arrayList.size(); i4++) {
                    b64 b64Var = new b64(fj2Var.currentAccount, (TLRPC.TL_chatThemeUniqueGift) arrayList.get(i4));
                    b64Var.q(0, null);
                    b64Var.q(1, null);
                    b64Var.o(0, null);
                    b64Var.o(1, null);
                    arrayList4.add(b64Var);
                }
                an.h3(new yn7((Object) fj2Var, (Object) xgcVar, (Object) arrayList4, (Object) arrayList, (Object) pi2Var, (byte) 24));
                return;
            case 1:
                qc qcVar = (qc) this.b;
                x0 x0Var = (x0) this.c;
                TL_agent.settings settingsVar = (TL_agent.settings) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (settingsVar != null) {
                    qcVar.a(settingsVar);
                } else {
                    qcVar.getClass();
                }
                x0Var.a(tL_error2);
                return;
            case 2:
                fd fdVar = (fd) this.b;
                String str2 = (String) this.c;
                cic cicVar = (cic) obj;
                bd bdVar = fdVar.H;
                ArrayList arrayList5 = fdVar.Q;
                ArrayList arrayList6 = fdVar.J;
                if (TextUtils.equals(str2, fdVar.K)) {
                    fdVar.O = -1;
                    fdVar.N = false;
                    if (cicVar != null) {
                        arrayList6.addAll(cicVar.models);
                        String str3 = cicVar.next_offset;
                        fdVar.L = str3;
                        if (!TextUtils.isEmpty(str3) && !cicVar.models.isEmpty()) {
                            z2 = false;
                        }
                        fdVar.M = z2;
                        if (TextUtils.isEmpty(str2)) {
                            arrayList5.clear();
                            arrayList5.addAll(arrayList6);
                            fdVar.R = fdVar.L;
                            fdVar.S = fdVar.M;
                        }
                    } else {
                        fdVar.M = true;
                    }
                    bdVar.c();
                    an.h3(new b1(bdVar, b));
                    return;
                }
                return;
            case 3:
                vo7 vo7Var = (vo7) this.b;
                ev evVar = (ev) this.c;
                Boolean bool = (Boolean) obj2;
                if (((Boolean) obj).booleanValue()) {
                    if (bool.booleanValue()) {
                        vo7Var.a(Boolean.TRUE);
                    }
                    evVar.run();
                    return;
                }
                return;
            case 4:
                vq0 vq0Var = (vq0) this.b;
                TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption = (TL_stars.TL_starsGiveawayOption) this.c;
                Boolean bool2 = (Boolean) obj;
                String str4 = (String) obj2;
                vq0Var.k2.a.setLoading(false);
                if (vq0Var.getContext() != null) {
                    e T = LaunchActivity.T();
                    ve6 ve6Var = LaunchActivity.N1.z0;
                    if (T != null) {
                        if (!bool2.booleanValue()) {
                            if (str4 != null) {
                                vq0Var.dismiss();
                                x51.b0(T).Q(R.raw.error, 36, qo6.a0(null, null, 2131743327, str4)).j();
                                return;
                            }
                            return;
                        }
                        vq0Var.dismiss();
                        rx1 ra = rx1.ra(-vq0Var.V1.id);
                        T.presentFragment(ra);
                        T.whenFullyVisible(new y20(ra, tL_starsGiveawayOption, b3));
                        if (ve6Var != null) {
                            ve6Var.c(true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 5:
                ((lhe) this.b).a((Boolean) obj, (yl0) obj2, (zl0) this.c);
                return;
            case 6:
                ((rx1) this.b).E9((vh7) this.c, (Long) obj, (Runnable) obj2);
                return;
            case 7:
                rx1 rx1Var = (rx1) this.b;
                o oVar = (o) this.c;
                TL_account.webPagePreview webpagepreview = (TL_account.webPagePreview) obj;
                rx1Var.c6 = 0;
                if (webpagepreview != null) {
                    rx1Var.getMessagesController().q4(webpagepreview.users, false);
                    rx1Var.getMessagesController().j4(webpagepreview.chats, false);
                    TLRPC.MessageMedia messageMedia = webpagepreview.media;
                    if (messageMedia instanceof TLRPC.TL_messageMediaWebPage) {
                        tL_messageMediaWebPage = (TLRPC.TL_messageMediaWebPage) messageMedia;
                        if (tL_messageMediaWebPage != null) {
                            oVar.a(Boolean.FALSE, null);
                            return;
                        }
                        TLRPC.WebPage webPage = tL_messageMediaWebPage.webpage;
                        if (webPage == null || !"telegram_story".equals(webPage.type)) {
                            oVar.a(Boolean.valueOf(tL_messageMediaWebPage.webpage != null), tL_messageMediaWebPage.webpage);
                            return;
                        }
                        if (tL_messageMediaWebPage.webpage.attributes != null) {
                            for (int i5 = 0; i5 < tL_messageMediaWebPage.webpage.attributes.size(); i5++) {
                                if (tL_messageMediaWebPage.webpage.attributes.get(i5) instanceof TLRPC.TL_webPageAttributeStory) {
                                    tL_webPageAttributeStory = (TLRPC.TL_webPageAttributeStory) tL_messageMediaWebPage.webpage.attributes.get(i5);
                                    if (tL_webPageAttributeStory != null) {
                                        oVar.a(Boolean.FALSE, null);
                                        return;
                                    } else if (tL_webPageAttributeStory.storyItem != null) {
                                        oVar.a(Boolean.TRUE, tL_messageMediaWebPage.webpage);
                                        return;
                                    } else {
                                        rx1Var.getMessagesStorage().a.b(new xq1(rx1Var, tL_messageMediaWebPage, tL_webPageAttributeStory, oVar, (byte) 2));
                                        return;
                                    }
                                }
                            }
                        }
                        tL_webPageAttributeStory = null;
                        if (tL_webPageAttributeStory != null) {
                        }
                    }
                }
                tL_messageMediaWebPage = null;
                if (tL_messageMediaWebPage != null) {
                }
                break;
            case 8:
                bx1 bx1Var = (bx1) this.b;
                wf2 wf2Var = (wf2) this.c;
                TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant = (TLRPC.TL_channels_channelParticipant) obj;
                rx1 rx1Var2 = bx1Var.a;
                if (tL_channels_channelParticipant != null) {
                    rx1Var2.getMessagesController().q4(tL_channels_channelParticipant.users, false);
                    rx1Var2.getMessagesController().j4(tL_channels_channelParticipant.chats, false);
                    TLRPC.ChannelParticipant channelParticipant = tL_channels_channelParticipant.participant;
                    if (channelParticipant != null) {
                        bx1Var.d(wf2Var, channelParticipant);
                        return;
                    }
                    return;
                }
                return;
            case 9:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.b;
                String str5 = (String) this.c;
                CharSequence charSequence = (CharSequence) obj;
                float f = ChatActivityEnterView.s9;
                chatActivityEnterView.C6 = -1;
                if (chatActivityEnterView.D6) {
                    p02 p02Var = chatActivityEnterView.I0;
                    Editable text = p02Var != null ? p02Var.getText() : null;
                    if (text == null || !str5.equals(text.toString())) {
                        chatActivityEnterView.m(false);
                        return;
                    }
                    if (charSequence == null) {
                        chatActivityEnterView.m(true);
                        return;
                    }
                    p02 p02Var2 = chatActivityEnterView.I0;
                    Editable text2 = p02Var2.getText();
                    chatActivityEnterView.E0();
                    Layout layout = p02Var2.getLayout();
                    if (layout == null || layout.getWidth() <= 0) {
                        z = false;
                    } else {
                        boolean z3 = gr2.h(chatActivityEnterView.M0(ord.X5)) < 0.5d;
                        float width = layout.getWidth();
                        StaticLayout build = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), p02Var2.getPaint(), layout.getWidth()).build();
                        int scrollY = p02Var2.getScrollY();
                        int max = Math.max(1, (p02Var2.getHeight() - p02Var2.getTotalPaddingTop()) - p02Var2.getTotalPaddingBottom());
                        float max2 = Math.max(scrollY + max, Math.min(build.getHeight(), (max << 1) + scrollY));
                        fu3 fu3Var = chatActivityEnterView.B6;
                        float f2 = fu3Var.E;
                        z = fu3Var.b(((scrollY * 0.9f) - f2) - an.M(4.0f), sw2.i(max2, 0.9f, width, f2) + an.M(4.0f), chatActivityEnterView.M0(ord.Je) | (-16777216), z3);
                        if (z) {
                            j = Math.max(600L, Math.min(900L, (Math.max(layout.getLineCount(), build.getLineCount()) * 60) + 540));
                            chatActivityEnterView.I1 = SystemClock.uptimeMillis() + j;
                            chatActivityEnterView.J1 = fu3.J;
                            BaseInputConnection.removeComposingSpans(text2);
                            text2.replace(0, text2.length(), charSequence);
                            p02Var2.setSelection(text2.length());
                            inputMethodManager = (InputMethodManager) chatActivityEnterView.getContext().getSystemService("input_method");
                            if (inputMethodManager != null) {
                                inputMethodManager.restartInput(p02Var2);
                            }
                            if (z) {
                                chatActivityEnterView.B6.a(j);
                                wd2 I0 = chatActivityEnterView.I0();
                                if (I0 != null) {
                                    if (chatActivityEnterView.N6 == null) {
                                        chatActivityEnterView.N6 = new rt3();
                                    }
                                    if (I0.n == null) {
                                        I0.n = new a31((Object) chatActivityEnterView, (Object) I0, (byte) 20);
                                    }
                                }
                                wd2 I02 = chatActivityEnterView.I0();
                                if (I02 != null) {
                                    I02.invalidate();
                                }
                                fu3 fu3Var2 = chatActivityEnterView.B6;
                                long j4 = fu3Var2.e;
                                chatActivityEnterView.I1 = j4 == 0 ? 0L : j4 + fu3Var2.a;
                                fu3Var2.H = new fy1(chatActivityEnterView, (byte) 26);
                                p02Var2.invalidate();
                                an.i3(new fy1(chatActivityEnterView, (byte) 27), 120 + j);
                            }
                            an.i3(new fy1(chatActivityEnterView, (byte) 22), Math.max(0L, j - 260));
                            zz1 zz1Var = new zz1(chatActivityEnterView, z2 ? (byte) 1 : (byte) 0);
                            chatActivityEnterView.F6 = zz1Var;
                            an.i3(zz1Var, j + 140);
                            return;
                        }
                    }
                    j = 0;
                    BaseInputConnection.removeComposingSpans(text2);
                    text2.replace(0, text2.length(), charSequence);
                    p02Var2.setSelection(text2.length());
                    inputMethodManager = (InputMethodManager) chatActivityEnterView.getContext().getSystemService("input_method");
                    if (inputMethodManager != null) {
                    }
                    if (z) {
                    }
                    an.i3(new fy1(chatActivityEnterView, (byte) 22), Math.max(0L, j - 260));
                    zz1 zz1Var2 = new zz1(chatActivityEnterView, z2 ? (byte) 1 : (byte) 0);
                    chatActivityEnterView.F6 = zz1Var2;
                    an.i3(zz1Var2, j + 140);
                    return;
                }
                return;
            case 10:
                t42 t42Var = (t42) this.b;
                c8 c8Var = (c8) this.c;
                Long l = (Long) obj;
                ((Runnable) obj2).run();
                t42Var.s1.setStarsPrice(l.longValue());
                if (l.longValue() > 0) {
                    c8Var.setText(qo6.M0(2131747293, null));
                    c8Var.setSubtext(qo6.G((int) l.longValue(), "Stars", new Object[0]));
                    t42Var.p1.t(l.longValue());
                    return;
                } else {
                    c8Var.setText(qo6.M0(2131747295, null));
                    c8Var.setSubtext(null);
                    t42Var.p1.t(0L);
                    return;
                }
            case 11:
                ((oa2) this.b).k0((ay8) ((vx8) this.c), true);
                return;
            case 12:
                rq3 rq3Var = (rq3) this.b;
                o1d o1dVar = (o1d) this.c;
                TLRPC.TL_contacts_found tL_contacts_found2 = (TLRPC.TL_contacts_found) obj;
                ArrayList arrayList7 = rq3Var.Y;
                ArrayList arrayList8 = rq3Var.X;
                int i6 = rq3Var.T;
                if (!TextUtils.equals(o1dVar.q, rq3Var.k0) || TextUtils.isEmpty(rq3Var.k0)) {
                    return;
                }
                rq3Var.g0 = false;
                if (tL_contacts_found2 != null) {
                    at7.b0(i6).r1(tL_contacts_found2.users, tL_contacts_found2.chats, true, true);
                    kq7.w1(i6).q4(tL_contacts_found2.users, false);
                    kq7.w1(i6).j4(tL_contacts_found2.chats, false);
                    tL_contacts_found = tL_contacts_found2;
                } else {
                    tL_contacts_found = null;
                }
                HashSet hashSet = new HashSet();
                arrayList8.clear();
                if (tL_contacts_found != null) {
                    ArrayList<TLRPC.Peer> arrayList9 = tL_contacts_found.my_results;
                    int size2 = arrayList9.size();
                    int i7 = 0;
                    while (i7 < size2) {
                        TLRPC.Peer peer = arrayList9.get(i7);
                        i7++;
                        TLRPC.Peer peer2 = peer;
                        if ((peer2 instanceof TLRPC.TL_peerUser) && (b22 = kq7.w1(i6).b2(Long.valueOf(peer2.user_id))) != null && b22.bot && !hashSet.contains(Long.valueOf(b22.id))) {
                            hashSet.add(Long.valueOf(b22.id));
                            arrayList8.add(b22);
                        }
                    }
                }
                arrayList7.clear();
                if (tL_contacts_found != null) {
                    ArrayList<TLRPC.Peer> arrayList10 = tL_contacts_found.results;
                    int size3 = arrayList10.size();
                    int i8 = 0;
                    while (i8 < size3) {
                        TLRPC.Peer peer3 = arrayList10.get(i8);
                        i8++;
                        TLRPC.Peer peer4 = peer3;
                        if ((peer4 instanceof TLRPC.TL_peerUser) && (b2 = kq7.w1(i6).b2(Long.valueOf(peer4.user_id))) != null && b2.bot && !hashSet.contains(Long.valueOf(b2.id))) {
                            hashSet.add(Long.valueOf(b2.id));
                            arrayList7.add(b2);
                        }
                    }
                }
                oo9 oo9Var = rq3Var.d;
                if (oo9Var != null) {
                    oo9Var.B0(0);
                }
                rq3Var.O(true);
                return;
            case 13:
                tq3 tq3Var = (tq3) this.b;
                o1d o1dVar2 = (o1d) this.c;
                TLRPC.TL_contacts_found tL_contacts_found3 = (TLRPC.TL_contacts_found) obj;
                ArrayList arrayList11 = tq3Var.Y;
                ArrayList arrayList12 = tq3Var.X;
                ArrayList arrayList13 = tq3Var.W;
                int i9 = tq3Var.T;
                if (!TextUtils.equals(o1dVar2.q, tq3Var.h0) || TextUtils.isEmpty(tq3Var.h0)) {
                    return;
                }
                tq3Var.d0 = false;
                if (tL_contacts_found3 != null) {
                    at7.b0(i9).r1(tL_contacts_found3.users, tL_contacts_found3.chats, true, true);
                    kq7.w1(i9).q4(tL_contacts_found3.users, false);
                    kq7.w1(i9).j4(tL_contacts_found3.chats, false);
                } else {
                    tL_contacts_found3 = null;
                }
                HashSet hashSet2 = new HashSet();
                arrayList13.clear();
                if (tL_contacts_found3 != null) {
                    ArrayList<TLRPC.Peer> arrayList14 = tL_contacts_found3.my_results;
                    int size4 = arrayList14.size();
                    int i10 = 0;
                    while (i10 < size4) {
                        TLRPC.Peer peer5 = arrayList14.get(i10);
                        i10++;
                        TLRPC.Peer peer6 = peer5;
                        long j5 = j3;
                        if ((peer6 instanceof TLRPC.TL_peerChannel) && (O02 = kq7.w1(i9).O0(Long.valueOf(peer6.channel_id))) != null && yg2.V(O02) && !hashSet2.contains(Long.valueOf(O02.id))) {
                            hashSet2.add(Long.valueOf(O02.id));
                            arrayList13.add(O02);
                        }
                        j3 = j5;
                    }
                }
                long j6 = j3;
                arrayList12.clear();
                String lowerCase = tq3Var.h0.toLowerCase();
                String N3 = an.N3(lowerCase);
                HashMap hashMap = kq7.w1(i9).W4;
                lp7 lp7Var = hashMap == null ? null : (lp7) hashMap.get(Long.valueOf(j6));
                if (lp7Var != null) {
                    ArrayList arrayList15 = lp7Var.b;
                    if (!arrayList15.isEmpty()) {
                        int size5 = arrayList15.size();
                        int i11 = 0;
                        while (i11 < size5) {
                            Object obj3 = arrayList15.get(i11);
                            i11++;
                            TLObject tLObject = (TLObject) obj3;
                            if (tLObject instanceof TLRPC.Chat) {
                                TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                                if (yg2.V(chat)) {
                                    TLRPC.Chat O03 = kq7.w1(i9).O0(Long.valueOf(chat.id));
                                    if (yg2.r0(chat) && (O03 == null || yg2.r0(O03))) {
                                        String lowerCase2 = chat.title.toLowerCase();
                                        String N32 = an.N3(lowerCase2);
                                        if (lowerCase2.startsWith(lowerCase) || de9.s(" ", lowerCase, lowerCase2) || N32.startsWith(N3) || N32.contains(" ".concat(N3))) {
                                            if (!hashSet2.contains(Long.valueOf(chat.id))) {
                                                hashSet2.add(Long.valueOf(chat.id));
                                                arrayList12.add(chat);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                arrayList11.clear();
                if (tL_contacts_found3 != null) {
                    ArrayList<TLRPC.Peer> arrayList16 = tL_contacts_found3.results;
                    int size6 = arrayList16.size();
                    int i12 = 0;
                    while (i12 < size6) {
                        TLRPC.Peer peer7 = arrayList16.get(i12);
                        i12++;
                        TLRPC.Peer peer8 = peer7;
                        if ((peer8 instanceof TLRPC.TL_peerChannel) && (O0 = kq7.w1(i9).O0(Long.valueOf(peer8.channel_id))) != null && yg2.V(O0) && !hashSet2.contains(Long.valueOf(O0.id))) {
                            hashSet2.add(Long.valueOf(O0.id));
                            arrayList11.add(O0);
                        }
                    }
                }
                tq3Var.O(true);
                return;
            case 14:
                CancellationToken cancellationToken = (CancellationToken) this.b;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.c;
                TLRPC.auth_Authorization auth_authorization = (TLRPC.auth_Authorization) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (cancellationToken.isCancellationRequested()) {
                    return;
                }
                if (auth_authorization == null || tL_error3 != null) {
                    taskCompletionSource.trySetException(new ConnectionsManager.RequestException(tL_error3));
                    return;
                } else {
                    taskCompletionSource.trySetResult(auth_authorization);
                    return;
                }
            case 15:
                h55 h55Var = (h55) this.b;
                jhe jheVar = (jhe) this.c;
                TL_payments.TL_StarGiftAuctionState tL_StarGiftAuctionState = (TL_payments.TL_StarGiftAuctionState) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                LongSparseArray longSparseArray = h55Var.e;
                if (tL_StarGiftAuctionState != null) {
                    h55Var.getMessagesController().q4(tL_StarGiftAuctionState.users, false);
                    h55Var.getMessagesController().j4(tL_StarGiftAuctionState.chats, false);
                    boolean booleanValue = ((Boolean) longSparseArray.get(tL_StarGiftAuctionState.gift.id, Boolean.FALSE)).booleanValue();
                    TL_stars.StarGift starGift = tL_StarGiftAuctionState.gift;
                    if (!booleanValue) {
                        longSparseArray.put(starGift.id, Boolean.TRUE);
                        h55Var.j(tL_StarGiftAuctionState.gift.id, new bx0((Object) h55Var, (Object) tL_StarGiftAuctionState, (Object) jheVar, (Object) tL_error4, (byte) 9));
                        return;
                    }
                    h55Var.f(starGift.id, tL_StarGiftAuctionState);
                }
                jheVar.a(tL_StarGiftAuctionState, tL_error4);
                return;
            case 16:
                z71 z71Var = (z71) this.b;
                e eVar = (e) this.c;
                TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus = (TLRPC.TL_starsRevenueStatus) obj;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                z71Var.setLoading(false);
                if (eVar.getContext() == null || eVar.getParentActivity() == null) {
                    return;
                }
                if (tL_error5 != null) {
                    x51.e0(tL_error5);
                    return;
                }
                if (tL_starsRevenueStatus != null) {
                    if (!tL_starsRevenueStatus.withdrawal_enabled) {
                        b0 = x51.b0(eVar);
                        i = 2131749163;
                        sw2.v(null, i, b0, R.raw.error, 36);
                        return;
                    }
                    TL_stars.StarsAmount starsAmount = tL_starsRevenueStatus.available_balance;
                    if (starsAmount != null) {
                        j2 = Math.max(0L, starsAmount.amount);
                        if (j2 <= 0) {
                            nd5.g(eVar, j2, null);
                            return;
                        }
                        b0 = x51.b0(eVar);
                        i = 2131749161;
                        sw2.v(null, i, b0, R.raw.error, 36);
                        return;
                    }
                }
                j2 = 0;
                if (j2 <= 0) {
                }
                break;
            case 17:
                String str6 = (String) this.b;
                qhe qheVar = (qhe) this.c;
                cqc cqcVar = (cqc) obj;
                if (cqcVar != null) {
                    try {
                        JSONObject c = d6h.c(cqcVar.response.data);
                        if (c.has("stack")) {
                            jSONArray = c.getJSONArray("stack");
                            if (c.has("exit_code") && c.getInt("exit_code") != 0) {
                                throw new Exception("received exit code: " + c.getInt("exit_code"));
                            }
                        } else {
                            JSONObject jSONObject = c.getJSONObject("result");
                            if (jSONObject.has("exit_code") && jSONObject.getInt("exit_code") != 0) {
                                throw new Exception("received exit code: " + jSONObject.getInt("exit_code"));
                            }
                            jSONArray = jSONObject.getJSONArray("stack");
                        }
                        if (jSONArray.get(0) instanceof JSONArray) {
                            str = jSONArray.getJSONArray(0).getString(1);
                        } else if (jSONArray.get(0) instanceof JSONObject) {
                            str = jSONArray.getJSONObject(0).getString("value");
                        }
                        if (str.startsWith("0x")) {
                            bArr = Utilities.v(str.substring(2));
                        }
                    } catch (Exception e) {
                        c.p("failed to get public key of " + str6, e);
                    }
                }
                qheVar.a(bArr);
                return;
            case 18:
                c cVar = (c) this.b;
                zze zzeVar = (zze) this.c;
                re5 re5Var = (re5) obj;
                String str7 = (String) obj2;
                if (re5Var == null) {
                    c.o("enable backup: didnt get secret phrase: ".concat(str7 == null ? "NULL_ERROR" : str7));
                    zzeVar.a(str7 != null ? str7 : "NULL_ERROR");
                    return;
                }
                re5 b4 = re5Var.b();
                pw1 pw1Var = new pw1(b4, zzeVar, (byte) 29);
                c.V("enable backup: got secret phrase");
                try {
                    ConnectionsManager.getInstance(cVar.a).sendRequestTyped(new bkd(), new oc(objArr == true ? 1 : 0), new ex0((Object) cVar, (Object) pw1Var, (Object) b4, (Object) WalletEngine2.secretPhraseToPublicKey(b4), (byte) 4));
                    return;
                } catch (Exception e2) {
                    c.p("failed to get public key from secret phrase", e2);
                    pw1Var.a(e2.getMessage() != null ? e2.getMessage() : "NULL_ERROR");
                    return;
                }
            case 19:
                c cVar2 = (c) this.b;
                a0f a0fVar = (a0f) this.c;
                re5 re5Var2 = (re5) obj;
                String str8 = (String) obj2;
                if (re5Var2 == null) {
                    c.o("prepare disable backup, cant get secret phrase: ".concat(str8 == null ? "NULL_ERROR" : str8));
                    a0fVar.a(null, str8 != null ? str8 : "NULL_ERROR");
                    return;
                }
                ufc ufcVar = cVar2.f;
                if (ufcVar != null && ufcVar.available) {
                    TextUtils.isEmpty(ufcVar.relayer_address);
                }
                c.V("prepare disable backup: preparing transfer");
                cVar2.b.prepareRotateKey(re5Var2, null, new zd5(cVar2, a0fVar, objArr2 == true ? 1 : 0));
                return;
            case 20:
                c cVar3 = (c) this.b;
                pw1 pw1Var2 = (pw1) this.c;
                TL_wallet.WalletState walletState = (TL_wallet.WalletState) obj;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj2;
                if (tL_error6 == null) {
                    c.V("enable backup: server accepted request");
                    cVar3.G0(walletState);
                    pw1Var2.a(null);
                    return;
                }
                c.o("enable backup: server rejected request code=" + tL_error6.code + " error=" + tL_error6.text);
                String str9 = tL_error6.text;
                pw1Var2.a(str9 != null ? str9 : "NULL_ERROR");
                return;
            case 21:
                he5 he5Var = (he5) this.b;
                jhe jheVar2 = (jhe) this.c;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str10 = (String) obj2;
                if (he5Var.a) {
                    return;
                }
                jheVar2.a(wallettransaction, str10);
                return;
            case 22:
                String str11 = (String) this.b;
                dt0 dt0Var = (dt0) this.c;
                cqc cqcVar2 = (cqc) obj;
                if (((TLRPC.TL_error) obj2) == null && cqcVar2 != null && (l2cVar = cqcVar2.response) != null) {
                    try {
                        JSONArray optJSONArray = d6h.c(l2cVar.data).optJSONArray("records");
                        if (optJSONArray != null && optJSONArray.length() == 1) {
                            JSONObject jSONObject2 = optJSONArray.getJSONObject(0);
                            if (str11.equals(jSONObject2.optString("domain"))) {
                                String optString = jSONObject2.optString("dns_wallet", "");
                                if (WalletEngine2.isValidAddress(optString)) {
                                    bArr = optString;
                                }
                            }
                        }
                    } catch (JSONException e3) {
                        mk4.g(e3, true);
                    }
                }
                dt0Var.a(bArr);
                return;
            case 23:
                k5c[] k5cVarArr = (k5c[]) this.b;
                lg5 lg5Var = (lg5) this.c;
                k5c k5cVar = (k5c) obj;
                String str12 = (String) obj2;
                if (str12 == null) {
                    k5cVarArr[0] = k5cVar;
                }
                lg5Var.a(str12);
                return;
            case 24:
                ((re5) this.b).close();
                an.h3(new jn4((vi2) this.c, (k5c) obj, (String) obj2, b3));
                return;
            case 25:
                ((re5) this.b).close();
                ((dg5) this.c).a((tg5) obj, (String) obj2);
                return;
            case 26:
                pl5 pl5Var = (pl5) this.b;
                wg2 wg2Var = (wg2) this.c;
                Boolean bool3 = (Boolean) obj;
                HashSet hashSet3 = (HashSet) obj2;
                wg2 wg2Var2 = pl5Var.S2;
                if (wg2Var2 == null || (groupCall = wg2Var2.b) == null) {
                    return;
                }
                String str13 = groupCall.invite_link;
                int size7 = hashSet3.size();
                AtomicInteger atomicInteger = new AtomicInteger(0);
                HashSet hashSet4 = new HashSet();
                Iterator it = hashSet3.iterator();
                while (it.hasNext()) {
                    Long l2 = (Long) it.next();
                    long longValue = l2.longValue();
                    pl5Var.S2.a(longValue);
                    hgd hgdVar = new hgd();
                    TLRPC.TL_inputGroupCall tL_inputGroupCall = new TLRPC.TL_inputGroupCall();
                    hgdVar.call = tL_inputGroupCall;
                    TLRPC.GroupCall groupCall2 = pl5Var.S2.b;
                    tL_inputGroupCall.id = groupCall2.id;
                    tL_inputGroupCall.access_hash = groupCall2.access_hash;
                    kq7 w1 = kq7.w1(pl5Var.a);
                    hgdVar.user_id = w1.u1(w1.b2(l2));
                    hgdVar.video = bool3.booleanValue();
                    ConnectionsManager.getInstance(pl5Var.a).sendRequest(hgdVar, new pu0(pl5Var, longValue, hashSet4, atomicInteger, size7, wg2Var, str13));
                }
                pl5Var.z0(true);
                if (!bool3.booleanValue() || (sharedInstance = VoIPService.getSharedInstance()) == null || sharedInstance.getVideoState(false) == 2 || sharedInstance.getVideoState(false) == 1) {
                    return;
                }
                sharedInstance.createCaptureDevice(false);
                if (!sharedInstance.isFrontFaceCamera()) {
                    sharedInstance.switchCamera();
                }
                sharedInstance.requestVideoCall(false);
                sharedInstance.setVideoState(false, 2);
                sharedInstance.setMicMute(false, false, true);
                sharedInstance.switchToSpeaker();
                pl5Var.H1(true, true);
                return;
            case 27:
                ej6 ej6Var = (ej6) this.b;
                jad jadVar = (jad) this.c;
                TLRPC.UrlAuthResult urlAuthResult = (TLRPC.UrlAuthResult) obj;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) obj2;
                ej6Var.c();
                if (tL_error7 == null) {
                    o68.b(ej6Var.d, ej6Var.b, jadVar, urlAuthResult, null, null, null, false, null);
                    return;
                } else if ("URL_EXPIRED".equalsIgnoreCase(tL_error7.text)) {
                    ej6.d().I(R.raw.error, qo6.M0(2131753083, null), qo6.M0(2131753084, null)).j();
                    return;
                } else {
                    ej6.d().g0(tL_error7, false);
                    return;
                }
            case 28:
                b(obj, obj2);
                return;
            default:
                kq7 kq7Var = (kq7) this.b;
                jhe jheVar3 = (jhe) this.c;
                glc glcVar = (glc) obj;
                Object obj4 = (TLRPC.TL_error) obj2;
                if (glcVar == null) {
                    jheVar3.a(null, obj4);
                    return;
                }
                ArrayList arrayList17 = new ArrayList(glcVar.chats.size());
                kq7Var.j4(glcVar.chats, true);
                ArrayList<TLRPC.Chat> arrayList18 = glcVar.chats;
                int size8 = arrayList18.size();
                while (i2 < size8) {
                    TLRPC.Chat chat2 = arrayList18.get(i2);
                    i2++;
                    TLRPC.Chat chat3 = chat2;
                    if (chat3.creator && !yg2.p0(chat3) && !yg2.Y(chat3)) {
                        arrayList17.add(chat3);
                    }
                }
                jheVar3.a(arrayList17, null);
                return;
        }
    }

    public /* synthetic */ vi2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
