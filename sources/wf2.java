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
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_toncenter;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wf2 implements kfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ wf2(c cVar, String str, rfc rfcVar) {
        this.a = (byte) 18;
        this.b = str;
        this.c = rfcVar;
    }

    private final void b(Object obj, Object obj2) {
        TLRPC.GroupCall groupCall;
        VoIPService sharedInstance;
        db5 db5Var = (db5) this.b;
        be2 be2Var = (be2) this.c;
        Boolean bool = (Boolean) obj;
        HashSet hashSet = (HashSet) obj2;
        be2 be2Var2 = db5Var.T2;
        if (be2Var2 == null || (groupCall = be2Var2.b) == null) {
            return;
        }
        String str = groupCall.invite_link;
        int size = hashSet.size();
        AtomicInteger atomicInteger = new AtomicInteger(0);
        HashSet hashSet2 = new HashSet();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            Long l = (Long) it.next();
            long longValue = l.longValue();
            db5Var.T2.a(longValue);
            TL_phone.inviteConferenceCallParticipant inviteconferencecallparticipant = new TL_phone.inviteConferenceCallParticipant();
            TLRPC.TL_inputGroupCall tL_inputGroupCall = new TLRPC.TL_inputGroupCall();
            inviteconferencecallparticipant.call = tL_inputGroupCall;
            TLRPC.GroupCall groupCall2 = db5Var.T2.b;
            tL_inputGroupCall.id = groupCall2.id;
            tL_inputGroupCall.access_hash = groupCall2.access_hash;
            ye7 t1 = ye7.t1(db5Var.a);
            inviteconferencecallparticipant.user_id = t1.r1(t1.Y1(l));
            inviteconferencecallparticipant.video = bool.booleanValue();
            ConnectionsManager.getInstance(db5Var.a).sendRequest(inviteconferencecallparticipant, new ys0(db5Var, longValue, hashSet2, atomicInteger, size, be2Var, str));
        }
        db5Var.E0(true);
        if (!bool.booleanValue() || (sharedInstance = VoIPService.getSharedInstance()) == null || sharedInstance.getVideoState(false) == 2 || sharedInstance.getVideoState(false) == 1) {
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
        db5Var.M1(true, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:181:0x03b8  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x03c0  */
    /* JADX WARN: Removed duplicated region for block: B:428:0x0943  */
    /* JADX WARN: Removed duplicated region for block: B:443:0x0980  */
    /* JADX WARN: Removed duplicated region for block: B:445:0x0986  */
    /* JADX WARN: Removed duplicated region for block: B:458:0x09b1  */
    @Override // kfc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        TLRPC.TL_messageMediaWebPage tL_messageMediaWebPage;
        TLRPC.TL_webPageAttributeStory tL_webPageAttributeStory;
        long j;
        boolean z;
        TLRPC.User Y1;
        TLRPC.User Y12;
        TLRPC.Chat N0;
        int i;
        long j2;
        d41 b0;
        int i2;
        JSONArray jSONArray;
        boolean z2;
        byte b = 13;
        String str = "";
        long j3 = 0;
        r10 = null;
        r10 = null;
        r10 = null;
        r10 = null;
        r10 = null;
        r10 = null;
        r10 = null;
        Object obj3 = null;
        r10 = null;
        r10 = null;
        Object v = null;
        TLRPC.TL_contacts_found tL_contacts_found = null;
        boolean z3 = true;
        r11 = 1;
        char c = 1;
        z3 = true;
        byte b2 = 0;
        switch (this.a) {
            case 0:
                gg2 gg2Var = (gg2) this.b;
                rf2 rf2Var = (rf2) this.c;
                TL_account.ChatThemes chatThemes = (TL_account.ChatThemes) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    hm.c3(new hb2(rf2Var, tL_error, b));
                    return;
                }
                ArrayList arrayList = new ArrayList();
                if (!(chatThemes instanceof TL_account.Tl_chatThemes)) {
                    if (chatThemes instanceof TL_account.TL_chatThemesNotModified) {
                        hm.c3(new hb2(gg2Var, rf2Var, (byte) 14));
                        return;
                    }
                    return;
                }
                TL_account.Tl_chatThemes tl_chatThemes = (TL_account.Tl_chatThemes) chatThemes;
                nh7 messagesStorage = gg2Var.getMessagesStorage();
                ArrayList<TLRPC.ChatTheme> arrayList2 = tl_chatThemes.themes;
                messagesStorage.getClass();
                messagesStorage.J(new sa7(messagesStorage, arrayList2, (byte) 22));
                gg2Var.getMessagesStorage().n1(tl_chatThemes.users, tl_chatThemes.chats, true, true);
                gg2Var.getMessagesController().k4(tl_chatThemes.users, false);
                gg2Var.getMessagesController().d4(tl_chatThemes.chats, false);
                ArrayList<TLRPC.ChatTheme> arrayList3 = tl_chatThemes.themes;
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
                    j04 j04Var = new j04(gg2Var.currentAccount, (TLRPC.TL_chatThemeUniqueGift) arrayList.get(i4));
                    j04Var.p(0, null);
                    j04Var.p(1, null);
                    j04Var.n(0, null);
                    j04Var.n(1, null);
                    arrayList4.add(j04Var);
                }
                hm.c3(new pc7((Object) gg2Var, (Object) tl_chatThemes, (Object) arrayList4, (Object) arrayList, (Object) rf2Var, (byte) 24));
                return;
            case 1:
                nc ncVar = (nc) this.b;
                y0 y0Var = (y0) this.c;
                TL_agent.settings settingsVar = (TL_agent.settings) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (settingsVar != null) {
                    ncVar.a(settingsVar);
                } else {
                    ncVar.getClass();
                }
                y0Var.a(tL_error2);
                return;
            case 2:
                bd bdVar = (bd) this.b;
                String str2 = (String) this.c;
                TL_agent.TL_models tL_models = (TL_agent.TL_models) obj;
                xc xcVar = bdVar.E;
                ArrayList arrayList5 = bdVar.N;
                ArrayList arrayList6 = bdVar.G;
                if (TextUtils.equals(str2, bdVar.H)) {
                    bdVar.L = -1;
                    bdVar.K = false;
                    if (tL_models != null) {
                        arrayList6.addAll(tL_models.models);
                        String str3 = tL_models.next_offset;
                        bdVar.I = str3;
                        if (!TextUtils.isEmpty(str3) && !tL_models.models.isEmpty()) {
                            z3 = false;
                        }
                        bdVar.J = z3;
                        if (TextUtils.isEmpty(str2)) {
                            arrayList5.clear();
                            arrayList5.addAll(arrayList6);
                            bdVar.O = bdVar.I;
                            bdVar.P = bdVar.J;
                        }
                    } else {
                        bdVar.J = true;
                    }
                    xcVar.c();
                    hm.c3(new c1(xcVar, (byte) 9));
                    return;
                }
                return;
            case 3:
                gu guVar = (gu) this.b;
                fu fuVar = (fu) this.c;
                Boolean bool = (Boolean) obj2;
                if (((Boolean) obj).booleanValue()) {
                    if (bool.booleanValue()) {
                        guVar.a(Boolean.TRUE);
                    }
                    fuVar.run();
                    return;
                }
                return;
            case 4:
                ap0 ap0Var = (ap0) this.b;
                TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption = (TL_stars.TL_starsGiveawayOption) this.c;
                Boolean bool2 = (Boolean) obj;
                String str4 = (String) obj2;
                ap0Var.l2.a.setLoading(false);
                if (ap0Var.getContext() != null) {
                    e S = LaunchActivity.S();
                    v36 v36Var = LaunchActivity.H1.w0;
                    if (S != null) {
                        if (!bool2.booleanValue()) {
                            if (str4 != null) {
                                ap0Var.dismiss();
                                d41.b0(S).Q(R.raw.error, 36, nd6.a0(null, null, 2131743501, str4)).j();
                                return;
                            }
                            return;
                        }
                        ap0Var.dismiss();
                        zv1 ha = zv1.ha(-ap0Var.W1.id);
                        S.presentFragment(ha);
                        S.whenFullyVisible(new x30(ha, tL_starsGiveawayOption, b));
                        if (v36Var != null) {
                            v36Var.c(true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 5:
                ((mfc) this.b).a((Boolean) obj, (gk0) obj2, (hk0) this.c);
                return;
            case 6:
                dm1 dm1Var = (dm1) this.b;
                e eVar = (e) this.c;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (updates != null) {
                    ye7.t1(dm1Var.I).Z3(updates, false);
                }
                if (tL_error3 != null) {
                    hm.c3(new vj1(eVar, tL_error3, (byte) 4));
                    return;
                }
                return;
            case 7:
                ((zv1) this.b).u9((s67) this.c, (Long) obj, (Runnable) obj2);
                return;
            case 8:
                zv1 zv1Var = (zv1) this.b;
                p pVar = (p) this.c;
                TL_account.webPagePreview webpagepreview = (TL_account.webPagePreview) obj;
                zv1Var.X5 = 0;
                if (webpagepreview != null) {
                    zv1Var.getMessagesController().k4(webpagepreview.users, false);
                    zv1Var.getMessagesController().d4(webpagepreview.chats, false);
                    TLRPC.MessageMedia messageMedia = webpagepreview.media;
                    if (messageMedia instanceof TLRPC.TL_messageMediaWebPage) {
                        tL_messageMediaWebPage = (TLRPC.TL_messageMediaWebPage) messageMedia;
                        if (tL_messageMediaWebPage != null) {
                            pVar.a(Boolean.FALSE, null);
                            return;
                        }
                        TLRPC.WebPage webPage = tL_messageMediaWebPage.webpage;
                        if (webPage == null || !"telegram_story".equals(webPage.type)) {
                            pVar.a(Boolean.valueOf(tL_messageMediaWebPage.webpage != null), tL_messageMediaWebPage.webpage);
                            return;
                        }
                        if (tL_messageMediaWebPage.webpage.attributes != null) {
                            for (int i5 = 0; i5 < tL_messageMediaWebPage.webpage.attributes.size(); i5++) {
                                if (tL_messageMediaWebPage.webpage.attributes.get(i5) instanceof TLRPC.TL_webPageAttributeStory) {
                                    tL_webPageAttributeStory = (TLRPC.TL_webPageAttributeStory) tL_messageMediaWebPage.webpage.attributes.get(i5);
                                    if (tL_webPageAttributeStory != null) {
                                        pVar.a(Boolean.FALSE, null);
                                        return;
                                    } else if (tL_webPageAttributeStory.storyItem != null) {
                                        pVar.a(Boolean.TRUE, tL_messageMediaWebPage.webpage);
                                        return;
                                    } else {
                                        zv1Var.getMessagesStorage().a.c(new bp1(zv1Var, tL_messageMediaWebPage, tL_webPageAttributeStory, pVar, (byte) 2));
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
            case 9:
                jv1 jv1Var = (jv1) this.b;
                bd2 bd2Var = (bd2) this.c;
                TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant = (TLRPC.TL_channels_channelParticipant) obj;
                zv1 zv1Var2 = jv1Var.a;
                if (tL_channels_channelParticipant != null) {
                    zv1Var2.getMessagesController().k4(tL_channels_channelParticipant.users, false);
                    zv1Var2.getMessagesController().d4(tL_channels_channelParticipant.chats, false);
                    TLRPC.ChannelParticipant channelParticipant = tL_channels_channelParticipant.participant;
                    if (channelParticipant != null) {
                        jv1Var.e(bd2Var, channelParticipant);
                        return;
                    }
                    return;
                }
                return;
            case 10:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.b;
                String str5 = (String) this.c;
                CharSequence charSequence = (CharSequence) obj;
                int i6 = ChatActivityEnterView.f8;
                chatActivityEnterView.A6 = -1;
                if (chatActivityEnterView.B6) {
                    ty1 ty1Var = chatActivityEnterView.F0;
                    Editable text = ty1Var != null ? ty1Var.getText() : null;
                    if (text == null || !str5.equals(text.toString())) {
                        chatActivityEnterView.k(false);
                        return;
                    }
                    if (charSequence == null) {
                        chatActivityEnterView.k(true);
                        return;
                    }
                    ty1 ty1Var2 = chatActivityEnterView.F0;
                    Editable text2 = ty1Var2.getText();
                    chatActivityEnterView.C0();
                    Layout layout = ty1Var2.getLayout();
                    if (layout == null || layout.getWidth() <= 0) {
                        j = 0;
                        z = false;
                    } else {
                        boolean z4 = co2.h(chatActivityEnterView.J0(brb.d6)) < 0.5d;
                        float width = layout.getWidth();
                        StaticLayout build = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), ty1Var2.getPaint(), layout.getWidth()).build();
                        int scrollY = ty1Var2.getScrollY();
                        int max = Math.max(1, (ty1Var2.getHeight() - ty1Var2.getTotalPaddingTop()) - ty1Var2.getTotalPaddingBottom());
                        float max2 = Math.max(scrollY + max, Math.min(build.getHeight(), (max << 1) + scrollY));
                        zo3 zo3Var = chatActivityEnterView.z6;
                        float f = zo3Var.E;
                        z = zo3Var.b(((scrollY * 0.9f) - f) - hm.L(4.0f), ht2.i(max2, 0.9f, width, f) + hm.L(4.0f), chatActivityEnterView.J0(brb.Pe) | (-16777216), z4);
                        if (z) {
                            j = Math.max(600L, Math.min(900L, (Math.max(layout.getLineCount(), build.getLineCount()) * 60) + 540));
                            chatActivityEnterView.F1 = SystemClock.uptimeMillis() + j;
                            chatActivityEnterView.G1 = zo3.J;
                        } else {
                            j = 0;
                        }
                    }
                    BaseInputConnection.removeComposingSpans(text2);
                    text2.replace(0, text2.length(), charSequence);
                    ty1Var2.setSelection(text2.length());
                    InputMethodManager inputMethodManager = (InputMethodManager) chatActivityEnterView.getContext().getSystemService("input_method");
                    if (inputMethodManager != null) {
                        inputMethodManager.restartInput(ty1Var2);
                    }
                    if (z) {
                        chatActivityEnterView.z6.a(j);
                        db2 G0 = chatActivityEnterView.G0();
                        if (G0 != null) {
                            if (chatActivityEnterView.L6 == null) {
                                chatActivityEnterView.L6 = new no3();
                            }
                            if (G0.n == null) {
                                G0.n = new h11((Object) chatActivityEnterView, (Object) G0, (byte) 20);
                            }
                        }
                        db2 G02 = chatActivityEnterView.G0();
                        if (G02 != null) {
                            G02.invalidate();
                        }
                        zo3 zo3Var2 = chatActivityEnterView.z6;
                        long j4 = zo3Var2.e;
                        chatActivityEnterView.F1 = j4 == 0 ? 0L : j4 + zo3Var2.a;
                        zo3Var2.H = new ow1(chatActivityEnterView, (byte) 23);
                        ty1Var2.invalidate();
                        hm.d3(new ow1(chatActivityEnterView, (byte) 24), 120 + j);
                    }
                    hm.d3(new ow1(chatActivityEnterView, (byte) 19), Math.max(0L, j - 260));
                    ey1 ey1Var = new ey1(chatActivityEnterView, z3 ? (byte) 1 : (byte) 0);
                    chatActivityEnterView.D6 = ey1Var;
                    hm.d3(ey1Var, j + 140);
                    return;
                }
                return;
            case 11:
                o22 o22Var = (o22) this.b;
                a8 a8Var = (a8) this.c;
                Long l = (Long) obj;
                ((Runnable) obj2).run();
                o22Var.d2.setStarsPrice(l.longValue());
                if (l.longValue() > 0) {
                    a8Var.setText(nd6.M0(2131747423, null));
                    a8Var.setSubtext(nd6.G((int) l.longValue(), "Stars", new Object[0]));
                    o22Var.b2.t(l.longValue());
                    return;
                } else {
                    a8Var.setText(nd6.M0(2131747425, null));
                    a8Var.setSubtext(null);
                    o22Var.b2.t(0L);
                    return;
                }
            case 12:
                ((d82) this.b).U((qj8) ((lj8) this.c), true);
                return;
            case 13:
                tl3 tl3Var = (tl3) this.b;
                TLRPC.TL_contacts_search tL_contacts_search = (TLRPC.TL_contacts_search) this.c;
                TLRPC.TL_contacts_found tL_contacts_found2 = (TLRPC.TL_contacts_found) obj;
                ArrayList arrayList7 = tl3Var.V;
                ArrayList arrayList8 = tl3Var.U;
                int i7 = tl3Var.Q;
                if (!TextUtils.equals(tL_contacts_search.q, tl3Var.h0) || TextUtils.isEmpty(tl3Var.h0)) {
                    return;
                }
                tl3Var.d0 = false;
                if (tL_contacts_found2 != null) {
                    nh7.a0(i7).n1(tL_contacts_found2.users, tL_contacts_found2.chats, true, true);
                    ye7.t1(i7).k4(tL_contacts_found2.users, false);
                    ye7.t1(i7).d4(tL_contacts_found2.chats, false);
                    tL_contacts_found = tL_contacts_found2;
                }
                HashSet hashSet = new HashSet();
                arrayList8.clear();
                if (tL_contacts_found != null) {
                    ArrayList<TLRPC.Peer> arrayList9 = tL_contacts_found.my_results;
                    int size2 = arrayList9.size();
                    int i8 = 0;
                    while (i8 < size2) {
                        TLRPC.Peer peer = arrayList9.get(i8);
                        i8++;
                        TLRPC.Peer peer2 = peer;
                        if ((peer2 instanceof TLRPC.TL_peerUser) && (Y12 = ye7.t1(i7).Y1(Long.valueOf(peer2.user_id))) != null && Y12.bot && !hashSet.contains(Long.valueOf(Y12.id))) {
                            hashSet.add(Long.valueOf(Y12.id));
                            arrayList8.add(Y12);
                        }
                    }
                }
                arrayList7.clear();
                if (tL_contacts_found != null) {
                    ArrayList<TLRPC.Peer> arrayList10 = tL_contacts_found.results;
                    int size3 = arrayList10.size();
                    int i9 = 0;
                    while (i9 < size3) {
                        TLRPC.Peer peer3 = arrayList10.get(i9);
                        i9++;
                        TLRPC.Peer peer4 = peer3;
                        if ((peer4 instanceof TLRPC.TL_peerUser) && (Y1 = ye7.t1(i7).Y1(Long.valueOf(peer4.user_id))) != null && Y1.bot && !hashSet.contains(Long.valueOf(Y1.id))) {
                            hashSet.add(Long.valueOf(Y1.id));
                            arrayList7.add(Y1);
                        }
                    }
                }
                u99 u99Var = tl3Var.d;
                if (u99Var != null) {
                    u99Var.x0(0);
                }
                tl3Var.O(true);
                return;
            case 14:
                vl3 vl3Var = (vl3) this.b;
                TLRPC.TL_contacts_search tL_contacts_search2 = (TLRPC.TL_contacts_search) this.c;
                TLRPC.TL_contacts_found tL_contacts_found3 = (TLRPC.TL_contacts_found) obj;
                ArrayList arrayList11 = vl3Var.V;
                ArrayList arrayList12 = vl3Var.U;
                ArrayList arrayList13 = vl3Var.T;
                int i10 = vl3Var.Q;
                if (!TextUtils.equals(tL_contacts_search2.q, vl3Var.e0) || TextUtils.isEmpty(vl3Var.e0)) {
                    return;
                }
                vl3Var.a0 = false;
                if (tL_contacts_found3 != null) {
                    nh7.a0(i10).n1(tL_contacts_found3.users, tL_contacts_found3.chats, true, true);
                    ye7.t1(i10).k4(tL_contacts_found3.users, false);
                    ye7.t1(i10).d4(tL_contacts_found3.chats, false);
                } else {
                    tL_contacts_found3 = null;
                }
                HashSet hashSet2 = new HashSet();
                arrayList13.clear();
                if (tL_contacts_found3 != null) {
                    ArrayList<TLRPC.Peer> arrayList14 = tL_contacts_found3.my_results;
                    int size4 = arrayList14.size();
                    int i11 = 0;
                    while (i11 < size4) {
                        TLRPC.Peer peer5 = arrayList14.get(i11);
                        i11++;
                        TLRPC.Peer peer6 = peer5;
                        long j5 = j3;
                        if (peer6 instanceof TLRPC.TL_peerChannel) {
                            int i12 = size4;
                            TLRPC.Chat N02 = ye7.t1(i10).N0(Long.valueOf(peer6.channel_id));
                            if (N02 != null && de2.V(N02) && !hashSet2.contains(Long.valueOf(N02.id))) {
                                hashSet2.add(Long.valueOf(N02.id));
                                arrayList13.add(N02);
                            }
                            size4 = i12;
                        }
                        j3 = j5;
                    }
                }
                long j6 = j3;
                arrayList12.clear();
                String lowerCase = vl3Var.e0.toLowerCase();
                String I3 = hm.I3(lowerCase);
                HashMap hashMap = ye7.t1(i10).P4;
                ae7 ae7Var = hashMap != null ? (ae7) hashMap.get(Long.valueOf(j6)) : null;
                if (ae7Var != null) {
                    ArrayList arrayList15 = ae7Var.b;
                    if (!arrayList15.isEmpty()) {
                        int size5 = arrayList15.size();
                        int i13 = 0;
                        while (i13 < size5) {
                            Object obj4 = arrayList15.get(i13);
                            i13++;
                            TLObject tLObject = (TLObject) obj4;
                            if (tLObject instanceof TLRPC.Chat) {
                                TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                                if (de2.V(chat)) {
                                    i = size5;
                                    TLRPC.Chat N03 = ye7.t1(i10).N0(Long.valueOf(chat.id));
                                    if (de2.r0(chat) && (N03 == null || de2.r0(N03))) {
                                        String lowerCase2 = chat.title.toLowerCase();
                                        String I32 = hm.I3(lowerCase2);
                                        if ((lowerCase2.startsWith(lowerCase) || mk9.t(" ", lowerCase, lowerCase2) || I32.startsWith(I3) || I32.contains(" ".concat(I3))) && !hashSet2.contains(Long.valueOf(chat.id))) {
                                            hashSet2.add(Long.valueOf(chat.id));
                                            arrayList12.add(chat);
                                        }
                                    }
                                }
                            } else {
                                i = size5;
                            }
                            size5 = i;
                        }
                    }
                }
                arrayList11.clear();
                if (tL_contacts_found3 != null) {
                    ArrayList<TLRPC.Peer> arrayList16 = tL_contacts_found3.results;
                    int size6 = arrayList16.size();
                    int i14 = 0;
                    while (i14 < size6) {
                        TLRPC.Peer peer7 = arrayList16.get(i14);
                        i14++;
                        TLRPC.Peer peer8 = peer7;
                        if ((peer8 instanceof TLRPC.TL_peerChannel) && (N0 = ye7.t1(i10).N0(Long.valueOf(peer8.channel_id))) != null && de2.V(N0) && !hashSet2.contains(Long.valueOf(N0.id))) {
                            hashSet2.add(Long.valueOf(N0.id));
                            arrayList11.add(N0);
                        }
                    }
                }
                vl3Var.O(true);
                return;
            case 15:
                CancellationToken cancellationToken = (CancellationToken) this.b;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.c;
                TLRPC.auth_Authorization auth_authorization = (TLRPC.auth_Authorization) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                if (cancellationToken.isCancellationRequested()) {
                    return;
                }
                if (auth_authorization == null || tL_error4 != null) {
                    taskCompletionSource.trySetException(new ConnectionsManager.RequestException(tL_error4));
                    return;
                } else {
                    taskCompletionSource.trySetResult(auth_authorization);
                    return;
                }
            case 16:
                gx4 gx4Var = (gx4) this.b;
                kfc kfcVar = (kfc) this.c;
                TL_payments.TL_StarGiftAuctionState tL_StarGiftAuctionState = (TL_payments.TL_StarGiftAuctionState) obj;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                LongSparseArray longSparseArray = gx4Var.e;
                if (tL_StarGiftAuctionState != null) {
                    gx4Var.getMessagesController().k4(tL_StarGiftAuctionState.users, false);
                    gx4Var.getMessagesController().d4(tL_StarGiftAuctionState.chats, false);
                    boolean booleanValue = ((Boolean) longSparseArray.get(tL_StarGiftAuctionState.gift.id, Boolean.FALSE)).booleanValue();
                    TL_stars.StarGift starGift = tL_StarGiftAuctionState.gift;
                    if (!booleanValue) {
                        longSparseArray.put(starGift.id, Boolean.TRUE);
                        gx4Var.j(tL_StarGiftAuctionState.gift.id, new kv0((Object) gx4Var, (Object) tL_StarGiftAuctionState, (Object) kfcVar, (Object) tL_error5, (byte) 9));
                        return;
                    }
                    gx4Var.f(starGift.id, tL_StarGiftAuctionState);
                }
                kfcVar.a(tL_StarGiftAuctionState, tL_error5);
                return;
            case 17:
                c61 c61Var = (c61) this.b;
                e eVar2 = (e) this.c;
                TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus = (TLRPC.TL_starsRevenueStatus) obj;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj2;
                c61Var.setLoading(false);
                if (eVar2.getContext() == null || eVar2.getParentActivity() == null) {
                    return;
                }
                if (tL_error6 != null) {
                    d41.e0(tL_error6);
                    return;
                }
                if (tL_starsRevenueStatus != null) {
                    if (!tL_starsRevenueStatus.withdrawal_enabled) {
                        b0 = d41.b0(eVar2);
                        i2 = 2131749243;
                        ht2.v(null, i2, b0, R.raw.error, 36);
                        return;
                    }
                    TL_stars.StarsAmount starsAmount = tL_starsRevenueStatus.available_balance;
                    if (starsAmount != null) {
                        j2 = Math.max(0L, starsAmount.amount);
                        if (j2 <= 0) {
                            r35.g(eVar2, j2, null);
                            return;
                        }
                        b0 = d41.b0(eVar2);
                        i2 = 2131749241;
                        ht2.v(null, i2, b0, R.raw.error, 36);
                        return;
                    }
                }
                j2 = 0;
                if (j2 <= 0) {
                }
                break;
            case 18:
                String str6 = (String) this.b;
                rfc rfcVar = (rfc) this.c;
                TL_toncenter.apiResponse apiresponse = (TL_toncenter.apiResponse) obj;
                if (apiresponse != null) {
                    try {
                        JSONObject jSONObject = new JSONObject(apiresponse.response.data);
                        if (jSONObject.has("stack")) {
                            jSONArray = jSONObject.getJSONArray("stack");
                            if (jSONObject.has("exit_code") && jSONObject.getInt("exit_code") != 0) {
                                throw new Exception("received exit code: " + jSONObject.getInt("exit_code"));
                            }
                        } else {
                            JSONObject jSONObject2 = jSONObject.getJSONObject("result");
                            if (jSONObject2.has("exit_code") && jSONObject2.getInt("exit_code") != 0) {
                                throw new Exception("received exit code: " + jSONObject2.getInt("exit_code"));
                            }
                            jSONArray = jSONObject2.getJSONArray("stack");
                        }
                        if (jSONArray.get(0) instanceof JSONArray) {
                            str = jSONArray.getJSONArray(0).getString(1);
                        } else if (jSONArray.get(0) instanceof JSONObject) {
                            str = jSONArray.getJSONObject(0).getString("value");
                        }
                        if (str.startsWith("0x")) {
                            v = Utilities.v(str.substring(2));
                        }
                    } catch (Exception e) {
                        c.n("failed to get public key of " + str6, e);
                    }
                }
                rfcVar.a(v);
                return;
            case 19:
                c cVar = (c) this.b;
                hwc hwcVar = (hwc) this.c;
                v45 v45Var = (v45) obj;
                String str7 = (String) obj2;
                if (v45Var == null) {
                    c.m("enable backup: didnt get secret phrase: ".concat(str7 == null ? "NULL_ERROR" : str7));
                    hwcVar.a(str7 != null ? str7 : "NULL_ERROR");
                    return;
                }
                v45 b3 = v45Var.b();
                ox1 ox1Var = new ox1((Object) b3, (Object) hwcVar, (byte) 27);
                c.P("enable backup: got secret phrase");
                try {
                    ConnectionsManager.getInstance(cVar.a).sendRequestTyped(new TL_wallet.getBackupHolderDcs(), new lc(b2), new nv0((Object) cVar, (Object) ox1Var, (Object) b3, (Object) WalletEngine2.secretPhraseToPublicKey(b3), (byte) 4));
                    return;
                } catch (Exception e2) {
                    c.n("failed to get public key from secret phrase", e2);
                    ox1Var.a(e2.getMessage() != null ? e2.getMessage() : "NULL_ERROR");
                    return;
                }
            case 20:
                c cVar2 = (c) this.b;
                iwc iwcVar = (iwc) this.c;
                v45 v45Var2 = (v45) obj;
                String str8 = (String) obj2;
                if (v45Var2 == null) {
                    c.m("prepare disable backup, cant get secret phrase: ".concat(str8 == null ? "NULL_ERROR" : str8));
                    iwcVar.a(null, str8 != null ? str8 : "NULL_ERROR");
                    return;
                }
                TL_update.TL_updateWalletGaslessInfo tL_updateWalletGaslessInfo = cVar2.f;
                if (tL_updateWalletGaslessInfo != null && tL_updateWalletGaslessInfo.available) {
                    TextUtils.isEmpty(tL_updateWalletGaslessInfo.relayer_address);
                }
                c.P("prepare disable backup: preparing transfer");
                cVar2.b.prepareRotateKey(v45Var2, null, new c45(cVar2, iwcVar, b2));
                return;
            case 21:
                c cVar3 = (c) this.b;
                ox1 ox1Var2 = (ox1) this.c;
                TL_wallet.WalletState walletState = (TL_wallet.WalletState) obj;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) obj2;
                if (tL_error7 == null) {
                    c.P("enable backup: server accepted request");
                    cVar3.z0(walletState);
                    ox1Var2.a(null);
                    return;
                }
                c.m("enable backup: server rejected request code=" + tL_error7.code + " error=" + tL_error7.text);
                String str9 = tL_error7.text;
                ox1Var2.a(str9 != null ? str9 : "NULL_ERROR");
                return;
            case 22:
                l45 l45Var = (l45) this.b;
                kfc kfcVar2 = (kfc) this.c;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str10 = (String) obj2;
                if (l45Var.a) {
                    return;
                }
                kfcVar2.a(wallettransaction, str10);
                return;
            case 23:
                String str11 = (String) this.b;
                jr0 jr0Var = (jr0) this.c;
                TL_toncenter.apiResponse apiresponse2 = (TL_toncenter.apiResponse) obj;
                if (((TLRPC.TL_error) obj2) == null && apiresponse2 != null && apiresponse2.response != null) {
                    try {
                        JSONArray optJSONArray = new JSONObject(apiresponse2.response.data).optJSONArray("records");
                        if (optJSONArray != null && optJSONArray.length() == 1) {
                            JSONObject jSONObject3 = optJSONArray.getJSONObject(0);
                            if (str11.equals(jSONObject3.optString("domain"))) {
                                String optString = jSONObject3.optString("dns_wallet", "");
                                if (WalletEngine2.isValidAddress(optString)) {
                                    obj3 = optString;
                                }
                            }
                        }
                    } catch (JSONException e3) {
                        fd4.g(e3, true);
                    }
                }
                jr0Var.a(obj3);
                return;
            case 24:
                TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr = (TL_wallet.inputTonConnectOauthSession[]) this.b;
                g65 g65Var = (g65) this.c;
                TL_wallet.inputTonConnectOauthSession inputtonconnectoauthsession = (TL_wallet.inputTonConnectOauthSession) obj;
                String str12 = (String) obj2;
                if (str12 == null) {
                    inputtonconnectoauthsessionArr[0] = inputtonconnectoauthsession;
                }
                g65Var.a(str12);
                return;
            case 25:
                ((v45) this.b).close();
                hm.c3(new wf4(this.c, obj, obj2, (byte) 16));
                return;
            case 26:
                ((v45) this.b).close();
                ((y55) this.c).a((o65) obj, (String) obj2);
                return;
            case 27:
                b(obj, obj2);
                return;
            case 28:
                c86 c86Var = (c86) this.b;
                TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = (TLRPC.TL_messages_requestUrlAuth) this.c;
                TLRPC.UrlAuthResult urlAuthResult = (TLRPC.UrlAuthResult) obj;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) obj2;
                c86Var.c();
                if (tL_error8 == null) {
                    zs7.b(c86Var.d, c86Var.b, tL_messages_requestUrlAuth, urlAuthResult, null, null, null, false, null);
                    return;
                } else if ("URL_EXPIRED".equalsIgnoreCase(tL_error8.text)) {
                    c86.d().I(R.raw.error, nd6.M0(2131753089, null), nd6.M0(2131753090, null)).j();
                    return;
                } else {
                    c86.d().g0(tL_error8, false);
                    return;
                }
            default:
                k78 k78Var = (k78) this.b;
                TL_phone.getGroupCallStars getgroupcallstars = (TL_phone.getGroupCallStars) this.c;
                TL_phone.groupCallStars groupcallstars = (TL_phone.groupCallStars) obj;
                ya6 ya6Var = k78Var.W;
                int i15 = k78Var.O;
                k78Var.V = false;
                TLRPC.InputGroupCall inputGroupCall = k78Var.P;
                if (inputGroupCall == null || inputGroupCall.id != getgroupcallstars.call.id) {
                    return;
                }
                if (groupcallstars != null) {
                    ye7.t1(i15).k4(groupcallstars.users, false);
                    ye7.t1(i15).d4(groupcallstars.chats, false);
                    int i16 = 0;
                    while (true) {
                        if (i16 < groupcallstars.top_donors.size()) {
                            if (!groupcallstars.top_donors.get(i16).my) {
                                i16++;
                            } else if (groupcallstars.top_donors.get(i16).stars > 0) {
                                z2 = true;
                            }
                        }
                    }
                    z2 = false;
                    long j7 = groupcallstars.total_stars;
                    if (j7 == k78Var.R && k78Var.T == z2) {
                        c = 0;
                    }
                    k78Var.R = j7;
                    k78Var.U = groupcallstars.top_donors;
                    k78Var.T = z2;
                    if (c != 0) {
                        k78Var.i();
                    }
                    k78Var.s();
                }
                if (k78Var.isAttachedToWindow()) {
                    hm.r(ya6Var);
                    hm.d3(ya6Var, 5000L);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ wf2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
