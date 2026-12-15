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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xg2 implements vmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ xg2(c cVar, String str, cnc cncVar) {
        this.a = (byte) 15;
        this.b = str;
        this.c = cncVar;
    }

    private final void b(Object obj, Object obj2) {
        boolean z;
        vd8 vd8Var = (vd8) this.b;
        TL_phone.getGroupCallStars getgroupcallstars = (TL_phone.getGroupCallStars) this.c;
        TL_phone.groupCallStars groupcallstars = (TL_phone.groupCallStars) obj;
        tf6 tf6Var = vd8Var.W;
        int i = vd8Var.O;
        vd8Var.V = false;
        TLRPC.InputGroupCall inputGroupCall = vd8Var.P;
        if (inputGroupCall == null || inputGroupCall.id != getgroupcallstars.call.id) {
            return;
        }
        if (groupcallstars != null) {
            oj7.s1(i).k4(groupcallstars.users, false);
            oj7.s1(i).d4(groupcallstars.chats, false);
            int i2 = 0;
            while (true) {
                if (i2 >= groupcallstars.top_donors.size()) {
                    break;
                }
                if (!groupcallstars.top_donors.get(i2).my) {
                    i2++;
                } else if (groupcallstars.top_donors.get(i2).stars > 0) {
                    z = true;
                }
            }
            z = false;
            long j = groupcallstars.total_stars;
            boolean z2 = (j == vd8Var.R && vd8Var.T == z) ? false : true;
            vd8Var.R = j;
            vd8Var.U = groupcallstars.top_donors;
            vd8Var.T = z;
            if (z2) {
                vd8Var.i();
            }
            vd8Var.s();
        }
        if (vd8Var.isAttachedToWindow()) {
            bm.r(tf6Var);
            bm.g3(tf6Var, 5000L);
        }
    }

    private final void c(Object obj, Object obj2) {
        int i;
        oj7 oj7Var = (oj7) this.b;
        zq2 zq2Var = (zq2) this.c;
        TLRPC.Updates updates = (TLRPC.Updates) obj;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
        if (updates == null) {
            if (zq2Var != null) {
                bm.f3(new df7(zq2Var, tL_error, (byte) 11));
                return;
            }
            return;
        }
        ArrayList<TLRPC.Update> arrayList = updates.updates;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                i = 0;
                break;
            }
            TLRPC.Update update = arrayList.get(i2);
            i2++;
            TLRPC.Update update2 = update;
            if (update2 instanceof TL_update.TL_updateNewMessage) {
                TLRPC.MessageAction messageAction = ((TL_update.TL_updateNewMessage) update2).message.action;
                if (messageAction instanceof TLRPC.TL_messageActionNoForwardsRequest) {
                    i = 2;
                    break;
                } else if (messageAction instanceof TLRPC.TL_messageActionNoForwardsToggle) {
                    i = 1;
                    break;
                }
            }
        }
        oj7Var.Z3(updates, false);
        bm.f3(new sf4((Object) oj7Var, (Object) zq2Var, i, (byte) 10));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0457  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x045f  */
    /* JADX WARN: Removed duplicated region for block: B:429:0x08f6  */
    /* JADX WARN: Removed duplicated region for block: B:432:0x08fd  */
    /* JADX WARN: Removed duplicated region for block: B:471:0x09dc  */
    /* JADX WARN: Removed duplicated region for block: B:486:0x0a19  */
    /* JADX WARN: Removed duplicated region for block: B:488:0x0a20  */
    /* JADX WARN: Removed duplicated region for block: B:501:0x0a4b  */
    @Override // vmc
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
        TLRPC.User X1;
        TLRPC.User X12;
        TLRPC.Chat M0;
        TLRPC.Chat M02;
        long j2;
        m41 b0;
        int i;
        JSONArray jSONArray;
        TLRPC.GroupCall groupCall;
        VoIPService sharedInstance;
        String str = "";
        byte b = 13;
        long j3 = 0;
        char c = 1;
        byte[] bArr = null;
        ArrayList<TLRPC.Chat> arrayList = null;
        r11 = null;
        r11 = null;
        r11 = null;
        r11 = null;
        r11 = null;
        r11 = null;
        r11 = null;
        Object obj3 = null;
        bArr = null;
        bArr = null;
        int i2 = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        switch (this.a) {
            case 0:
                hh2 hh2Var = (hh2) this.b;
                sg2 sg2Var = (sg2) this.c;
                TL_account.ChatThemes chatThemes = (TL_account.ChatThemes) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    bm.f3(new kc2(sg2Var, tL_error, (byte) 10));
                    return;
                }
                ArrayList arrayList2 = new ArrayList();
                if (!(chatThemes instanceof TL_account.Tl_chatThemes)) {
                    if (chatThemes instanceof TL_account.TL_chatThemesNotModified) {
                        bm.f3(new kc2(hh2Var, sg2Var, (byte) 11));
                        return;
                    }
                    return;
                }
                TL_account.Tl_chatThemes tl_chatThemes = (TL_account.Tl_chatThemes) chatThemes;
                cm7 messagesStorage = hh2Var.getMessagesStorage();
                ArrayList<TLRPC.ChatTheme> arrayList3 = tl_chatThemes.themes;
                messagesStorage.getClass();
                messagesStorage.J(new df7(messagesStorage, arrayList3, (byte) 28));
                hh2Var.getMessagesStorage().q1(tl_chatThemes.users, tl_chatThemes.chats, true, true);
                hh2Var.getMessagesController().k4(tl_chatThemes.users, false);
                hh2Var.getMessagesController().d4(tl_chatThemes.chats, false);
                ArrayList<TLRPC.ChatTheme> arrayList4 = tl_chatThemes.themes;
                int size = arrayList4.size();
                int i3 = 0;
                while (i3 < size) {
                    TLRPC.ChatTheme chatTheme = arrayList4.get(i3);
                    i3++;
                    TLRPC.ChatTheme chatTheme2 = chatTheme;
                    if (chatTheme2 instanceof TLRPC.TL_chatThemeUniqueGift) {
                        arrayList2.add((TLRPC.TL_chatThemeUniqueGift) chatTheme2);
                    }
                }
                ArrayList arrayList5 = new ArrayList(arrayList2.size());
                for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                    f24 f24Var = new f24(hh2Var.currentAccount, (TLRPC.TL_chatThemeUniqueGift) arrayList2.get(i4));
                    f24Var.p(0, null);
                    f24Var.p(1, null);
                    f24Var.n(0, null);
                    f24Var.n(1, null);
                    arrayList5.add(f24Var);
                }
                bm.f3(new yg7((Object) hh2Var, (Object) tl_chatThemes, (Object) arrayList5, (Object) arrayList2, (Object) sg2Var, (byte) 24));
                return;
            case 1:
                rd rdVar = (rd) this.b;
                eu euVar = (eu) this.c;
                Boolean bool = (Boolean) obj2;
                if (((Boolean) obj).booleanValue()) {
                    if (bool.booleanValue()) {
                        rdVar.a(Boolean.TRUE);
                    }
                    euVar.run();
                    return;
                }
                return;
            case 2:
                jp0 jp0Var = (jp0) this.b;
                TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption = (TL_stars.TL_starsGiveawayOption) this.c;
                Boolean bool2 = (Boolean) obj;
                String str2 = (String) obj2;
                jp0Var.h2.a.setLoading(false);
                if (jp0Var.getContext() != null) {
                    e S = LaunchActivity.S();
                    q86 q86Var = LaunchActivity.I1.w0;
                    if (S != null) {
                        if (!bool2.booleanValue()) {
                            if (str2 != null) {
                                jp0Var.dismiss();
                                m41.b0(S).Q(R.raw.error, 36, ki6.a0(null, null, 2131743436, str2)).j();
                                return;
                            }
                            return;
                        }
                        jp0Var.dismiss();
                        gw1 da = gw1.da(-jp0Var.S1.id);
                        S.presentFragment(da);
                        S.whenFullyVisible(new d40(da, tL_starsGiveawayOption, b));
                        if (q86Var != null) {
                            q86Var.c(true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 3:
                ((xmc) this.b).a((Boolean) obj, (qk0) obj2, (rk0) this.c);
                return;
            case 4:
                ((gw1) this.b).q9((db7) this.c, (Long) obj, (Runnable) obj2);
                return;
            case 5:
                gw1 gw1Var = (gw1) this.b;
                p pVar = (p) this.c;
                TL_account.webPagePreview webpagepreview = (TL_account.webPagePreview) obj;
                gw1Var.X5 = 0;
                if (webpagepreview != null) {
                    gw1Var.getMessagesController().k4(webpagepreview.users, false);
                    gw1Var.getMessagesController().d4(webpagepreview.chats, false);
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
                                        gw1Var.getMessagesStorage().a.b(new kp1(gw1Var, tL_messageMediaWebPage, tL_webPageAttributeStory, pVar, (byte) 2));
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
            case 6:
                qv1 qv1Var = (qv1) this.b;
                yd2 yd2Var = (yd2) this.c;
                TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant = (TLRPC.TL_channels_channelParticipant) obj;
                gw1 gw1Var2 = qv1Var.a;
                if (tL_channels_channelParticipant != null) {
                    gw1Var2.getMessagesController().k4(tL_channels_channelParticipant.users, false);
                    gw1Var2.getMessagesController().d4(tL_channels_channelParticipant.chats, false);
                    TLRPC.ChannelParticipant channelParticipant = tL_channels_channelParticipant.participant;
                    if (channelParticipant != null) {
                        qv1Var.d(yd2Var, channelParticipant);
                        return;
                    }
                    return;
                }
                return;
            case 7:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.b;
                String str3 = (String) this.c;
                CharSequence charSequence = (CharSequence) obj;
                int i6 = ChatActivityEnterView.U7;
                chatActivityEnterView.z6 = -1;
                if (chatActivityEnterView.A6) {
                    az1 az1Var = chatActivityEnterView.F0;
                    Editable text = az1Var != null ? az1Var.getText() : null;
                    if (text == null || !str3.equals(text.toString())) {
                        chatActivityEnterView.k(false);
                        return;
                    }
                    if (charSequence == null) {
                        chatActivityEnterView.k(true);
                        return;
                    }
                    az1 az1Var2 = chatActivityEnterView.F0;
                    Editable text2 = az1Var2.getText();
                    chatActivityEnterView.B0();
                    Layout layout = az1Var2.getLayout();
                    if (layout == null || layout.getWidth() <= 0) {
                        z = false;
                    } else {
                        boolean z2 = hp2.h(chatActivityEnterView.I0(gyb.X5)) < 0.5d;
                        float width = layout.getWidth();
                        StaticLayout build = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), az1Var2.getPaint(), layout.getWidth()).build();
                        int scrollY = az1Var2.getScrollY();
                        int max = Math.max(1, (az1Var2.getHeight() - az1Var2.getTotalPaddingTop()) - az1Var2.getTotalPaddingBottom());
                        float max2 = Math.max(scrollY + max, Math.min(build.getHeight(), (max << 1) + scrollY));
                        qq3 qq3Var = chatActivityEnterView.y6;
                        float f = qq3Var.E;
                        z = qq3Var.b(((scrollY * 0.9f) - f) - bm.M(4.0f), zu2.f(max2, 0.9f, width, f) + bm.M(4.0f), chatActivityEnterView.I0(gyb.Je) | (-16777216), z2);
                        if (z) {
                            j = Math.max(600L, Math.min(900L, (Math.max(layout.getLineCount(), build.getLineCount()) * 60) + 540));
                            chatActivityEnterView.F1 = SystemClock.uptimeMillis() + j;
                            chatActivityEnterView.G1 = qq3.J;
                            BaseInputConnection.removeComposingSpans(text2);
                            text2.replace(0, text2.length(), charSequence);
                            az1Var2.setSelection(text2.length());
                            inputMethodManager = (InputMethodManager) chatActivityEnterView.getContext().getSystemService("input_method");
                            if (inputMethodManager != null) {
                                inputMethodManager.restartInput(az1Var2);
                            }
                            byte b2 = 20;
                            if (z) {
                                chatActivityEnterView.y6.a(j);
                                ac2 F0 = chatActivityEnterView.F0();
                                if (F0 != null) {
                                    if (chatActivityEnterView.K6 == null) {
                                        chatActivityEnterView.K6 = new dq3();
                                    }
                                    if (F0.n == null) {
                                        F0.n = new q11(chatActivityEnterView, F0, b2);
                                    }
                                }
                                ac2 F02 = chatActivityEnterView.F0();
                                if (F02 != null) {
                                    F02.invalidate();
                                }
                                qq3 qq3Var2 = chatActivityEnterView.y6;
                                long j4 = qq3Var2.e;
                                chatActivityEnterView.F1 = j4 == 0 ? 0L : j4 + qq3Var2.a;
                                qq3Var2.H = new vw1(chatActivityEnterView, (byte) 23);
                                az1Var2.invalidate();
                                bm.g3(new vw1(chatActivityEnterView, (byte) 24), 120 + j);
                            }
                            bm.g3(new vw1(chatActivityEnterView, b2), Math.max(0L, j - 260));
                            ly1 ly1Var = new ly1(chatActivityEnterView, c == true ? 1 : 0);
                            chatActivityEnterView.C6 = ly1Var;
                            bm.g3(ly1Var, j + 140);
                            return;
                        }
                    }
                    j = 0;
                    BaseInputConnection.removeComposingSpans(text2);
                    text2.replace(0, text2.length(), charSequence);
                    az1Var2.setSelection(text2.length());
                    inputMethodManager = (InputMethodManager) chatActivityEnterView.getContext().getSystemService("input_method");
                    if (inputMethodManager != null) {
                    }
                    byte b22 = 20;
                    if (z) {
                    }
                    bm.g3(new vw1(chatActivityEnterView, b22), Math.max(0L, j - 260));
                    ly1 ly1Var2 = new ly1(chatActivityEnterView, c == true ? 1 : 0);
                    chatActivityEnterView.C6 = ly1Var2;
                    bm.g3(ly1Var2, j + 140);
                    return;
                }
                return;
            case 8:
                b32 b32Var = (b32) this.b;
                c8 c8Var = (c8) this.c;
                Long l = (Long) obj;
                ((Runnable) obj2).run();
                b32Var.p1.setStarsPrice(l.longValue());
                if (l.longValue() > 0) {
                    c8Var.setText(ki6.M0(2131747370, null));
                    c8Var.setSubtext(ki6.G((int) l.longValue(), "Stars", new Object[0]));
                    b32Var.m1.t(l.longValue());
                    return;
                } else {
                    c8Var.setText(ki6.M0(2131747372, null));
                    c8Var.setSubtext(null);
                    b32Var.m1.t(0L);
                    return;
                }
            case 9:
                ((v82) this.b).k0((bq8) ((wp8) this.c), true);
                return;
            case 10:
                fn3 fn3Var = (fn3) this.b;
                TLRPC.TL_contacts_search tL_contacts_search = (TLRPC.TL_contacts_search) this.c;
                TLRPC.TL_contacts_found tL_contacts_found2 = (TLRPC.TL_contacts_found) obj;
                ArrayList arrayList6 = fn3Var.V;
                ArrayList arrayList7 = fn3Var.U;
                int i7 = fn3Var.Q;
                if (!TextUtils.equals(tL_contacts_search.q, fn3Var.h0) || TextUtils.isEmpty(fn3Var.h0)) {
                    return;
                }
                fn3Var.d0 = false;
                if (tL_contacts_found2 != null) {
                    cm7.a0(i7).q1(tL_contacts_found2.users, tL_contacts_found2.chats, true, true);
                    oj7.s1(i7).k4(tL_contacts_found2.users, false);
                    oj7.s1(i7).d4(tL_contacts_found2.chats, false);
                    tL_contacts_found = tL_contacts_found2;
                } else {
                    tL_contacts_found = null;
                }
                HashSet hashSet = new HashSet();
                arrayList7.clear();
                if (tL_contacts_found != null) {
                    ArrayList<TLRPC.Peer> arrayList8 = tL_contacts_found.my_results;
                    int size2 = arrayList8.size();
                    int i8 = 0;
                    while (i8 < size2) {
                        TLRPC.Peer peer = arrayList8.get(i8);
                        i8++;
                        TLRPC.Peer peer2 = peer;
                        if ((peer2 instanceof TLRPC.TL_peerUser) && (X12 = oj7.s1(i7).X1(Long.valueOf(peer2.user_id))) != null && X12.bot && !hashSet.contains(Long.valueOf(X12.id))) {
                            hashSet.add(Long.valueOf(X12.id));
                            arrayList7.add(X12);
                        }
                    }
                }
                arrayList6.clear();
                if (tL_contacts_found != null) {
                    ArrayList<TLRPC.Peer> arrayList9 = tL_contacts_found.results;
                    int size3 = arrayList9.size();
                    int i9 = 0;
                    while (i9 < size3) {
                        TLRPC.Peer peer3 = arrayList9.get(i9);
                        i9++;
                        TLRPC.Peer peer4 = peer3;
                        if ((peer4 instanceof TLRPC.TL_peerUser) && (X1 = oj7.s1(i7).X1(Long.valueOf(peer4.user_id))) != null && X1.bot && !hashSet.contains(Long.valueOf(X1.id))) {
                            hashSet.add(Long.valueOf(X1.id));
                            arrayList6.add(X1);
                        }
                    }
                }
                gg9 gg9Var = fn3Var.d;
                if (gg9Var != null) {
                    gg9Var.A0(0);
                }
                fn3Var.O(true);
                return;
            case 11:
                hn3 hn3Var = (hn3) this.b;
                TLRPC.TL_contacts_search tL_contacts_search2 = (TLRPC.TL_contacts_search) this.c;
                TLRPC.TL_contacts_found tL_contacts_found3 = (TLRPC.TL_contacts_found) obj;
                ArrayList arrayList10 = hn3Var.V;
                ArrayList arrayList11 = hn3Var.U;
                ArrayList arrayList12 = hn3Var.T;
                int i10 = hn3Var.Q;
                if (!TextUtils.equals(tL_contacts_search2.q, hn3Var.e0) || TextUtils.isEmpty(hn3Var.e0)) {
                    return;
                }
                hn3Var.a0 = false;
                if (tL_contacts_found3 != null) {
                    cm7.a0(i10).q1(tL_contacts_found3.users, tL_contacts_found3.chats, true, true);
                    oj7.s1(i10).k4(tL_contacts_found3.users, false);
                    oj7.s1(i10).d4(tL_contacts_found3.chats, false);
                } else {
                    tL_contacts_found3 = null;
                }
                HashSet hashSet2 = new HashSet();
                arrayList12.clear();
                if (tL_contacts_found3 != null) {
                    ArrayList<TLRPC.Peer> arrayList13 = tL_contacts_found3.my_results;
                    int size4 = arrayList13.size();
                    int i11 = 0;
                    while (i11 < size4) {
                        TLRPC.Peer peer5 = arrayList13.get(i11);
                        i11++;
                        TLRPC.Peer peer6 = peer5;
                        long j5 = j3;
                        if ((peer6 instanceof TLRPC.TL_peerChannel) && (M02 = oj7.s1(i10).M0(Long.valueOf(peer6.channel_id))) != null && bf2.V(M02) && !hashSet2.contains(Long.valueOf(M02.id))) {
                            hashSet2.add(Long.valueOf(M02.id));
                            arrayList12.add(M02);
                        }
                        j3 = j5;
                    }
                }
                long j6 = j3;
                arrayList11.clear();
                String lowerCase = hn3Var.e0.toLowerCase();
                String L3 = bm.L3(lowerCase);
                HashMap hashMap = oj7.s1(i10).S4;
                oi7 oi7Var = hashMap == null ? null : (oi7) hashMap.get(Long.valueOf(j6));
                if (oi7Var != null) {
                    ArrayList arrayList14 = oi7Var.b;
                    if (!arrayList14.isEmpty()) {
                        int size5 = arrayList14.size();
                        int i12 = 0;
                        while (i12 < size5) {
                            Object obj4 = arrayList14.get(i12);
                            i12++;
                            TLObject tLObject = (TLObject) obj4;
                            if (tLObject instanceof TLRPC.Chat) {
                                TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                                if (bf2.V(chat)) {
                                    TLRPC.Chat M03 = oj7.s1(i10).M0(Long.valueOf(chat.id));
                                    if (bf2.r0(chat) && (M03 == null || bf2.r0(M03))) {
                                        String lowerCase2 = chat.title.toLowerCase();
                                        String L32 = bm.L3(lowerCase2);
                                        if (lowerCase2.startsWith(lowerCase) || ss9.s(" ", lowerCase, lowerCase2) || L32.startsWith(L3) || L32.contains(" ".concat(L3))) {
                                            if (!hashSet2.contains(Long.valueOf(chat.id))) {
                                                hashSet2.add(Long.valueOf(chat.id));
                                                arrayList11.add(chat);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                arrayList10.clear();
                if (tL_contacts_found3 != null) {
                    ArrayList<TLRPC.Peer> arrayList15 = tL_contacts_found3.results;
                    int size6 = arrayList15.size();
                    int i13 = 0;
                    while (i13 < size6) {
                        TLRPC.Peer peer7 = arrayList15.get(i13);
                        i13++;
                        TLRPC.Peer peer8 = peer7;
                        if ((peer8 instanceof TLRPC.TL_peerChannel) && (M0 = oj7.s1(i10).M0(Long.valueOf(peer8.channel_id))) != null && bf2.V(M0) && !hashSet2.contains(Long.valueOf(M0.id))) {
                            hashSet2.add(Long.valueOf(M0.id));
                            arrayList10.add(M0);
                        }
                    }
                }
                hn3Var.O(true);
                return;
            case 12:
                CancellationToken cancellationToken = (CancellationToken) this.b;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.c;
                TLRPC.auth_Authorization auth_authorization = (TLRPC.auth_Authorization) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (cancellationToken.isCancellationRequested()) {
                    return;
                }
                if (auth_authorization == null || tL_error2 != null) {
                    taskCompletionSource.trySetException(new ConnectionsManager.RequestException(tL_error2));
                    return;
                } else {
                    taskCompletionSource.trySetResult(auth_authorization);
                    return;
                }
            case 13:
                h05 h05Var = (h05) this.b;
                vmc vmcVar = (vmc) this.c;
                TL_payments.TL_StarGiftAuctionState tL_StarGiftAuctionState = (TL_payments.TL_StarGiftAuctionState) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                LongSparseArray longSparseArray = h05Var.e;
                if (tL_StarGiftAuctionState != null) {
                    h05Var.getMessagesController().k4(tL_StarGiftAuctionState.users, false);
                    h05Var.getMessagesController().d4(tL_StarGiftAuctionState.chats, false);
                    boolean booleanValue = ((Boolean) longSparseArray.get(tL_StarGiftAuctionState.gift.id, Boolean.FALSE)).booleanValue();
                    TL_stars.StarGift starGift = tL_StarGiftAuctionState.gift;
                    if (!booleanValue) {
                        longSparseArray.put(starGift.id, Boolean.TRUE);
                        h05Var.j(tL_StarGiftAuctionState.gift.id, new tv0((Object) h05Var, (Object) tL_StarGiftAuctionState, (Object) vmcVar, (Object) tL_error3, (byte) 9));
                        return;
                    }
                    h05Var.f(starGift.id, tL_StarGiftAuctionState);
                }
                vmcVar.a(tL_StarGiftAuctionState, tL_error3);
                return;
            case 14:
                o61 o61Var = (o61) this.b;
                e eVar = (e) this.c;
                TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus = (TLRPC.TL_starsRevenueStatus) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                o61Var.setLoading(false);
                if (eVar.getContext() == null || eVar.getParentActivity() == null) {
                    return;
                }
                if (tL_error4 != null) {
                    m41.e0(tL_error4);
                    return;
                }
                if (tL_starsRevenueStatus != null) {
                    if (!tL_starsRevenueStatus.withdrawal_enabled) {
                        b0 = m41.b0(eVar);
                        i = 2131749242;
                        zu2.u(null, i, b0, R.raw.error, 36);
                        return;
                    }
                    TL_stars.StarsAmount starsAmount = tL_starsRevenueStatus.available_balance;
                    if (starsAmount != null) {
                        j2 = Math.max(0L, starsAmount.amount);
                        if (j2 <= 0) {
                            x75.g(eVar, j2, null);
                            return;
                        }
                        b0 = m41.b0(eVar);
                        i = 2131749240;
                        zu2.u(null, i, b0, R.raw.error, 36);
                        return;
                    }
                }
                j2 = 0;
                if (j2 <= 0) {
                }
                break;
            case 15:
                String str4 = (String) this.b;
                cnc cncVar = (cnc) this.c;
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
                            bArr = Utilities.v(str.substring(2));
                        }
                    } catch (Exception e) {
                        c.n("failed to get public key of " + str4, e);
                    }
                }
                cncVar.a(bArr);
                return;
            case 16:
                c cVar = (c) this.b;
                w3d w3dVar = (w3d) this.c;
                b95 b95Var = (b95) obj;
                String str5 = (String) obj2;
                if (b95Var == null) {
                    c.m("enable backup: didnt get secret phrase: ".concat(str5 == null ? "NULL_ERROR" : str5));
                    w3dVar.a(str5 != null ? str5 : "NULL_ERROR");
                    return;
                }
                b95 b3 = b95Var.b();
                ux1 ux1Var = new ux1((Object) b3, (Object) w3dVar, (byte) 27);
                c.S("enable backup: got secret phrase");
                try {
                    ConnectionsManager.getInstance(cVar.a).sendRequestTyped(new TL_wallet.getBackupHolderDcs(), new tc(objArr == true ? 1 : 0), new wv0((Object) cVar, (Object) ux1Var, (Object) b3, (Object) WalletEngine2.secretPhraseToPublicKey(b3), (byte) 4));
                    return;
                } catch (Exception e2) {
                    c.n("failed to get public key from secret phrase", e2);
                    ux1Var.a(e2.getMessage() != null ? e2.getMessage() : "NULL_ERROR");
                    return;
                }
            case 17:
                c cVar2 = (c) this.b;
                x3d x3dVar = (x3d) this.c;
                b95 b95Var2 = (b95) obj;
                String str6 = (String) obj2;
                if (b95Var2 == null) {
                    c.m("prepare disable backup, cant get secret phrase: ".concat(str6 == null ? "NULL_ERROR" : str6));
                    x3dVar.a(null, str6 != null ? str6 : "NULL_ERROR");
                    return;
                }
                TL_update.TL_updateWalletGaslessInfo tL_updateWalletGaslessInfo = cVar2.f;
                if (tL_updateWalletGaslessInfo != null && tL_updateWalletGaslessInfo.available) {
                    TextUtils.isEmpty(tL_updateWalletGaslessInfo.relayer_address);
                }
                c.S("prepare disable backup: preparing transfer");
                cVar2.b.prepareRotateKey(b95Var2, null, new k85(cVar2, x3dVar, objArr2 == true ? 1 : 0));
                return;
            case 18:
                c cVar3 = (c) this.b;
                ux1 ux1Var2 = (ux1) this.c;
                TL_wallet.WalletState walletState = (TL_wallet.WalletState) obj;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                if (tL_error5 == null) {
                    c.S("enable backup: server accepted request");
                    cVar3.D0(walletState);
                    ux1Var2.a(null);
                    return;
                }
                c.m("enable backup: server rejected request code=" + tL_error5.code + " error=" + tL_error5.text);
                String str7 = tL_error5.text;
                ux1Var2.a(str7 != null ? str7 : "NULL_ERROR");
                return;
            case 19:
                r85 r85Var = (r85) this.b;
                vmc vmcVar2 = (vmc) this.c;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str8 = (String) obj2;
                if (r85Var.a) {
                    return;
                }
                vmcVar2.a(wallettransaction, str8);
                return;
            case 20:
                String str9 = (String) this.b;
                sr0 sr0Var = (sr0) this.c;
                TL_toncenter.apiResponse apiresponse2 = (TL_toncenter.apiResponse) obj;
                if (((TLRPC.TL_error) obj2) == null && apiresponse2 != null && apiresponse2.response != null) {
                    try {
                        JSONArray optJSONArray = new JSONObject(apiresponse2.response.data).optJSONArray("records");
                        if (optJSONArray != null && optJSONArray.length() == 1) {
                            JSONObject jSONObject3 = optJSONArray.getJSONObject(0);
                            if (str9.equals(jSONObject3.optString("domain"))) {
                                String optString = jSONObject3.optString("dns_wallet", "");
                                if (WalletEngine2.isValidAddress(optString)) {
                                    obj3 = optString;
                                }
                            }
                        }
                    } catch (JSONException e3) {
                        cg4.g(e3, true);
                    }
                }
                sr0Var.a(obj3);
                return;
            case 21:
                TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr = (TL_wallet.inputTonConnectOauthSession[]) this.b;
                wa5 wa5Var = (wa5) this.c;
                TL_wallet.inputTonConnectOauthSession inputtonconnectoauthsession = (TL_wallet.inputTonConnectOauthSession) obj;
                String str10 = (String) obj2;
                if (str10 == null) {
                    inputtonconnectoauthsessionArr[0] = inputtonconnectoauthsession;
                }
                wa5Var.a(str10);
                return;
            case 22:
                ((b95) this.b).close();
                bm.f3(new pj4((xg2) this.c, (TL_wallet.inputTonConnectOauthSession) obj, (String) obj2, b));
                return;
            case 23:
                ((b95) this.b).close();
                ((na5) this.c).a((eb5) obj, (String) obj2);
                return;
            case 24:
                xf5 xf5Var = (xf5) this.b;
                ze2 ze2Var = (ze2) this.c;
                Boolean bool3 = (Boolean) obj;
                HashSet hashSet3 = (HashSet) obj2;
                ze2 ze2Var2 = xf5Var.P2;
                if (ze2Var2 == null || (groupCall = ze2Var2.b) == null) {
                    return;
                }
                String str11 = groupCall.invite_link;
                int size7 = hashSet3.size();
                AtomicInteger atomicInteger = new AtomicInteger(0);
                HashSet hashSet4 = new HashSet();
                Iterator it = hashSet3.iterator();
                while (it.hasNext()) {
                    Long l2 = (Long) it.next();
                    long longValue = l2.longValue();
                    xf5Var.P2.a(longValue);
                    TL_phone.inviteConferenceCallParticipant inviteconferencecallparticipant = new TL_phone.inviteConferenceCallParticipant();
                    TLRPC.TL_inputGroupCall tL_inputGroupCall = new TLRPC.TL_inputGroupCall();
                    inviteconferencecallparticipant.call = tL_inputGroupCall;
                    TLRPC.GroupCall groupCall2 = xf5Var.P2.b;
                    tL_inputGroupCall.id = groupCall2.id;
                    tL_inputGroupCall.access_hash = groupCall2.access_hash;
                    oj7 s1 = oj7.s1(xf5Var.a);
                    inviteconferencecallparticipant.user_id = s1.q1(s1.X1(l2));
                    inviteconferencecallparticipant.video = bool3.booleanValue();
                    ConnectionsManager.getInstance(xf5Var.a).sendRequest(inviteconferencecallparticipant, new gt0(xf5Var, longValue, hashSet4, atomicInteger, size7, ze2Var, str11));
                }
                xf5Var.y0(true);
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
                xf5Var.G1(true, true);
                return;
            case 25:
                xc6 xc6Var = (xc6) this.b;
                TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = (TLRPC.TL_messages_requestUrlAuth) this.c;
                TLRPC.UrlAuthResult urlAuthResult = (TLRPC.UrlAuthResult) obj;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj2;
                xc6Var.c();
                if (tL_error6 == null) {
                    dz7.b(xc6Var.d, xc6Var.b, tL_messages_requestUrlAuth, urlAuthResult, null, null, null, false, null);
                    return;
                } else if ("URL_EXPIRED".equalsIgnoreCase(tL_error6.text)) {
                    xc6.d().I(R.raw.error, ki6.M0(2131753115, null), ki6.M0(2131753116, null)).j();
                    return;
                } else {
                    xc6.d().g0(tL_error6, false);
                    return;
                }
            case 26:
                b(obj, obj2);
                return;
            case 27:
                oj7 oj7Var = (oj7) this.b;
                vmc vmcVar3 = (vmc) this.c;
                TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) obj;
                Object obj5 = (TLRPC.TL_error) obj2;
                if (messages_chats == null) {
                    vmcVar3.a(null, obj5);
                    return;
                }
                ArrayList arrayList16 = new ArrayList(messages_chats.chats.size());
                oj7Var.d4(messages_chats.chats, true);
                ArrayList<TLRPC.Chat> arrayList17 = messages_chats.chats;
                int size8 = arrayList17.size();
                while (i2 < size8) {
                    TLRPC.Chat chat2 = arrayList17.get(i2);
                    i2++;
                    TLRPC.Chat chat3 = chat2;
                    if (chat3.creator && !bf2.p0(chat3) && !bf2.Y(chat3)) {
                        arrayList16.add(chat3);
                    }
                }
                vmcVar3.a(arrayList16, null);
                return;
            case 28:
                c(obj, obj2);
                return;
            default:
                oj7 oj7Var2 = (oj7) this.b;
                ah2 ah2Var = (ah2) this.c;
                TLRPC.messages_Chats messages_chats2 = (TLRPC.messages_Chats) obj;
                if (messages_chats2 != null) {
                    oj7Var2.d4(messages_chats2.chats, false);
                    arrayList = messages_chats2.chats;
                    oj7Var2.K4 = arrayList;
                }
                ah2Var.a(arrayList);
                return;
        }
    }

    public /* synthetic */ xg2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
