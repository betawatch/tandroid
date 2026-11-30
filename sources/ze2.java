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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ze2 implements zec {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ze2(c cVar, String str, gfc gfcVar) {
        this.a = (byte) 16;
        this.b = str;
        this.c = gfcVar;
    }

    private final void b(Object obj, Object obj2) {
        boolean z;
        a78 a78Var = (a78) this.b;
        TL_phone.getGroupCallStars getgroupcallstars = (TL_phone.getGroupCallStars) this.c;
        TL_phone.groupCallStars groupcallstars = (TL_phone.groupCallStars) obj;
        da6 da6Var = a78Var.W;
        int i = a78Var.O;
        a78Var.V = false;
        TLRPC.InputGroupCall inputGroupCall = a78Var.P;
        if (inputGroupCall == null || inputGroupCall.id != getgroupcallstars.call.id) {
            return;
        }
        if (groupcallstars != null) {
            ce7.s1(i).j4(groupcallstars.users, false);
            ce7.s1(i).c4(groupcallstars.chats, false);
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
            boolean z2 = (j == a78Var.R && a78Var.T == z) ? false : true;
            a78Var.R = j;
            a78Var.U = groupcallstars.top_donors;
            a78Var.T = z;
            if (z2) {
                a78Var.i();
            }
            a78Var.s();
        }
        if (a78Var.isAttachedToWindow()) {
            gl.r(da6Var);
            gl.e3(da6Var, 5000L);
        }
    }

    private final void c(Object obj, Object obj2) {
        ce7 ce7Var = (ce7) this.b;
        zec zecVar = (zec) this.c;
        TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) obj;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
        if (messages_chats == null) {
            zecVar.a(null, tL_error);
            return;
        }
        ArrayList arrayList = new ArrayList(messages_chats.chats.size());
        ce7Var.c4(messages_chats.chats, true);
        ArrayList<TLRPC.Chat> arrayList2 = messages_chats.chats;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            TLRPC.Chat chat = arrayList2.get(i);
            i++;
            TLRPC.Chat chat2 = chat;
            if (chat2.creator && !fd2.p0(chat2) && !fd2.Y(chat2)) {
                arrayList.add(chat2);
            }
        }
        zecVar.a(arrayList, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:203:0x0443  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x044b  */
    /* JADX WARN: Removed duplicated region for block: B:422:0x08dc  */
    /* JADX WARN: Removed duplicated region for block: B:425:0x08e3  */
    /* JADX WARN: Removed duplicated region for block: B:463:0x09c2  */
    /* JADX WARN: Removed duplicated region for block: B:478:0x09ff  */
    /* JADX WARN: Removed duplicated region for block: B:480:0x0a05  */
    /* JADX WARN: Removed duplicated region for block: B:493:0x0a30  */
    @Override // zec
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        TLRPC.TL_messageMediaWebPage tL_messageMediaWebPage;
        TLRPC.TL_webPageAttributeStory tL_webPageAttributeStory;
        boolean z;
        long j;
        InputMethodManager inputMethodManager;
        TLRPC.User X1;
        TLRPC.User X12;
        TLRPC.Chat M0;
        long j2;
        e31 b0;
        int i;
        JSONArray jSONArray;
        TLRPC.GroupCall groupCall;
        VoIPService sharedInstance;
        byte b = 12;
        String str = "";
        int i2 = 2;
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
        char c = 1;
        switch (this.a) {
            case 0:
                jf2 jf2Var = (jf2) this.b;
                ue2 ue2Var = (ue2) this.c;
                TL_account.ChatThemes chatThemes = (TL_account.ChatThemes) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    gl.d3(new la2(ue2Var, tL_error, b));
                    return;
                }
                ArrayList arrayList = new ArrayList();
                if (!(chatThemes instanceof TL_account.Tl_chatThemes)) {
                    if (chatThemes instanceof TL_account.TL_chatThemesNotModified) {
                        gl.d3(new la2(jf2Var, ue2Var, (byte) 13));
                        return;
                    }
                    return;
                }
                TL_account.Tl_chatThemes tl_chatThemes = (TL_account.Tl_chatThemes) chatThemes;
                rg7 messagesStorage = jf2Var.getMessagesStorage();
                ArrayList<TLRPC.ChatTheme> arrayList2 = tl_chatThemes.themes;
                messagesStorage.getClass();
                messagesStorage.J(new aa7(messagesStorage, arrayList2, (byte) 21));
                jf2Var.getMessagesStorage().n1(tl_chatThemes.users, tl_chatThemes.chats, true, true);
                jf2Var.getMessagesController().j4(tl_chatThemes.users, false);
                jf2Var.getMessagesController().c4(tl_chatThemes.chats, false);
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
                    nz3 nz3Var = new nz3(jf2Var.currentAccount, (TLRPC.TL_chatThemeUniqueGift) arrayList.get(i4));
                    nz3Var.p(0, null);
                    nz3Var.p(1, null);
                    nz3Var.n(0, null);
                    nz3Var.n(1, null);
                    arrayList4.add(nz3Var);
                }
                gl.d3(new tb7((Object) jf2Var, (Object) tl_chatThemes, (Object) arrayList4, (Object) arrayList, (Object) ue2Var, (byte) 24));
                return;
            case 1:
                ft ftVar = (ft) this.b;
                et etVar = (et) this.c;
                Boolean bool = (Boolean) obj2;
                if (((Boolean) obj).booleanValue()) {
                    if (bool.booleanValue()) {
                        ftVar.a(Boolean.TRUE);
                    }
                    etVar.run();
                    return;
                }
                return;
            case 2:
                ao0 ao0Var = (ao0) this.b;
                TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption = (TL_stars.TL_starsGiveawayOption) this.c;
                Boolean bool2 = (Boolean) obj;
                String str2 = (String) obj2;
                ao0Var.l2.a.setLoading(false);
                if (ao0Var.getContext() != null) {
                    e S = LaunchActivity.S();
                    a36 a36Var = LaunchActivity.H1.w0;
                    if (S != null) {
                        if (!bool2.booleanValue()) {
                            if (str2 != null) {
                                ao0Var.dismiss();
                                e31.b0(S).Q(R.raw.error, 36, sc6.a0(null, null, 2131743525, str2)).j();
                                return;
                            }
                            return;
                        }
                        ao0Var.dismiss();
                        cv1 ga = cv1.ga(-ao0Var.W1.id);
                        S.presentFragment(ga);
                        S.whenFullyVisible(new z20(ga, tL_starsGiveawayOption, b));
                        if (a36Var != null) {
                            a36Var.c(true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 3:
                ((bfc) this.b).a((Boolean) obj, (gj0) obj2, (hj0) this.c);
                return;
            case 4:
                fl1 fl1Var = (fl1) this.b;
                e eVar = (e) this.c;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (updates != null) {
                    ce7.s1(fl1Var.I).Y3(updates, false);
                }
                if (tL_error2 != null) {
                    gl.d3(new lj1(eVar, tL_error2, (byte) 3));
                    return;
                }
                return;
            case 5:
                ((cv1) this.b).t9((y57) this.c, (Long) obj, (Runnable) obj2);
                return;
            case 6:
                cv1 cv1Var = (cv1) this.b;
                p pVar = (p) this.c;
                TL_account.webPagePreview webpagepreview = (TL_account.webPagePreview) obj;
                cv1Var.X5 = 0;
                if (webpagepreview != null) {
                    cv1Var.getMessagesController().j4(webpagepreview.users, false);
                    cv1Var.getMessagesController().c4(webpagepreview.chats, false);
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
                                        cv1Var.getMessagesStorage().a.c(new co1(cv1Var, tL_messageMediaWebPage, tL_webPageAttributeStory, pVar, (byte) 2));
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
            case 7:
                mu1 mu1Var = (mu1) this.b;
                ec2 ec2Var = (ec2) this.c;
                TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant = (TLRPC.TL_channels_channelParticipant) obj;
                cv1 cv1Var2 = mu1Var.a;
                if (tL_channels_channelParticipant != null) {
                    cv1Var2.getMessagesController().j4(tL_channels_channelParticipant.users, false);
                    cv1Var2.getMessagesController().c4(tL_channels_channelParticipant.chats, false);
                    TLRPC.ChannelParticipant channelParticipant = tL_channels_channelParticipant.participant;
                    if (channelParticipant != null) {
                        mu1Var.e(ec2Var, channelParticipant);
                        return;
                    }
                    return;
                }
                return;
            case 8:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.b;
                String str3 = (String) this.c;
                CharSequence charSequence = (CharSequence) obj;
                int i6 = ChatActivityEnterView.X7;
                chatActivityEnterView.A6 = -1;
                if (chatActivityEnterView.B6) {
                    wx1 wx1Var = chatActivityEnterView.F0;
                    Editable text = wx1Var != null ? wx1Var.getText() : null;
                    if (text == null || !str3.equals(text.toString())) {
                        chatActivityEnterView.k(false);
                        return;
                    }
                    if (charSequence == null) {
                        chatActivityEnterView.k(true);
                        return;
                    }
                    wx1 wx1Var2 = chatActivityEnterView.F0;
                    Editable text2 = wx1Var2.getText();
                    chatActivityEnterView.C0();
                    Layout layout = wx1Var2.getLayout();
                    if (layout == null || layout.getWidth() <= 0) {
                        z = false;
                    } else {
                        boolean z2 = en2.h(chatActivityEnterView.J0(pqb.d6)) < 0.5d;
                        float width = layout.getWidth();
                        StaticLayout build = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), wx1Var2.getPaint(), layout.getWidth()).build();
                        int scrollY = wx1Var2.getScrollY();
                        int max = Math.max(1, (wx1Var2.getHeight() - wx1Var2.getTotalPaddingTop()) - wx1Var2.getTotalPaddingBottom());
                        float max2 = Math.max(scrollY + max, Math.min(build.getHeight(), (max << 1) + scrollY));
                        co3 co3Var = chatActivityEnterView.z6;
                        float f = co3Var.E;
                        z = co3Var.b(((scrollY * 0.9f) - f) - gl.M(4.0f), ks2.i(max2, 0.9f, width, f) + gl.M(4.0f), chatActivityEnterView.J0(pqb.Pe) | (-16777216), z2);
                        if (z) {
                            j = Math.max(600L, Math.min(900L, (Math.max(layout.getLineCount(), build.getLineCount()) * 60) + 540));
                            chatActivityEnterView.F1 = SystemClock.uptimeMillis() + j;
                            chatActivityEnterView.G1 = co3.J;
                            BaseInputConnection.removeComposingSpans(text2);
                            text2.replace(0, text2.length(), charSequence);
                            wx1Var2.setSelection(text2.length());
                            inputMethodManager = (InputMethodManager) chatActivityEnterView.getContext().getSystemService("input_method");
                            if (inputMethodManager != null) {
                                inputMethodManager.restartInput(wx1Var2);
                            }
                            byte b2 = 20;
                            if (z) {
                                chatActivityEnterView.z6.a(j);
                                ga2 G0 = chatActivityEnterView.G0();
                                if (G0 != null) {
                                    if (chatActivityEnterView.L6 == null) {
                                        chatActivityEnterView.L6 = new qn3();
                                    }
                                    if (G0.n == null) {
                                        G0.n = new i01(chatActivityEnterView, G0, b2);
                                    }
                                }
                                ga2 G02 = chatActivityEnterView.G0();
                                if (G02 != null) {
                                    G02.invalidate();
                                }
                                co3 co3Var2 = chatActivityEnterView.z6;
                                long j4 = co3Var2.e;
                                chatActivityEnterView.F1 = j4 == 0 ? 0L : j4 + co3Var2.a;
                                co3Var2.H = new pv1(chatActivityEnterView, (byte) 23);
                                wx1Var2.invalidate();
                                gl.e3(new pv1(chatActivityEnterView, (byte) 24), 120 + j);
                            }
                            gl.e3(new pv1(chatActivityEnterView, b2), Math.max(0L, j - 260));
                            gx1 gx1Var = new gx1(chatActivityEnterView, c == true ? 1 : 0);
                            chatActivityEnterView.D6 = gx1Var;
                            gl.e3(gx1Var, j + 140);
                            return;
                        }
                    }
                    j = 0;
                    BaseInputConnection.removeComposingSpans(text2);
                    text2.replace(0, text2.length(), charSequence);
                    wx1Var2.setSelection(text2.length());
                    inputMethodManager = (InputMethodManager) chatActivityEnterView.getContext().getSystemService("input_method");
                    if (inputMethodManager != null) {
                    }
                    byte b22 = 20;
                    if (z) {
                    }
                    gl.e3(new pv1(chatActivityEnterView, b22), Math.max(0L, j - 260));
                    gx1 gx1Var2 = new gx1(chatActivityEnterView, c == true ? 1 : 0);
                    chatActivityEnterView.D6 = gx1Var2;
                    gl.e3(gx1Var2, j + 140);
                    return;
                }
                return;
            case 9:
                s12 s12Var = (s12) this.b;
                a8 a8Var = (a8) this.c;
                Long l = (Long) obj;
                ((Runnable) obj2).run();
                s12Var.d2.setStarsPrice(l.longValue());
                if (l.longValue() > 0) {
                    a8Var.setText(sc6.M0(2131747447, null));
                    a8Var.setSubtext(sc6.G((int) l.longValue(), "Stars", new Object[0]));
                    s12Var.b2.t(l.longValue());
                    return;
                } else {
                    a8Var.setText(sc6.M0(2131747449, null));
                    a8Var.setSubtext(null);
                    s12Var.b2.t(0L);
                    return;
                }
            case 10:
                ((g72) this.b).U((gj8) ((bj8) this.c), true);
                return;
            case 11:
                wk3 wk3Var = (wk3) this.b;
                TLRPC.TL_contacts_search tL_contacts_search = (TLRPC.TL_contacts_search) this.c;
                TLRPC.TL_contacts_found tL_contacts_found2 = (TLRPC.TL_contacts_found) obj;
                ArrayList arrayList5 = wk3Var.V;
                ArrayList arrayList6 = wk3Var.U;
                int i7 = wk3Var.Q;
                if (!TextUtils.equals(tL_contacts_search.q, wk3Var.h0) || TextUtils.isEmpty(wk3Var.h0)) {
                    return;
                }
                wk3Var.d0 = false;
                if (tL_contacts_found2 != null) {
                    rg7.a0(i7).n1(tL_contacts_found2.users, tL_contacts_found2.chats, true, true);
                    ce7.s1(i7).j4(tL_contacts_found2.users, false);
                    ce7.s1(i7).c4(tL_contacts_found2.chats, false);
                    tL_contacts_found = tL_contacts_found2;
                }
                HashSet hashSet = new HashSet();
                arrayList6.clear();
                if (tL_contacts_found != null) {
                    ArrayList<TLRPC.Peer> arrayList7 = tL_contacts_found.my_results;
                    int size2 = arrayList7.size();
                    int i8 = 0;
                    while (i8 < size2) {
                        TLRPC.Peer peer = arrayList7.get(i8);
                        i8++;
                        TLRPC.Peer peer2 = peer;
                        if ((peer2 instanceof TLRPC.TL_peerUser) && (X12 = ce7.s1(i7).X1(Long.valueOf(peer2.user_id))) != null && X12.bot && !hashSet.contains(Long.valueOf(X12.id))) {
                            hashSet.add(Long.valueOf(X12.id));
                            arrayList6.add(X12);
                        }
                    }
                }
                arrayList5.clear();
                if (tL_contacts_found != null) {
                    ArrayList<TLRPC.Peer> arrayList8 = tL_contacts_found.results;
                    int size3 = arrayList8.size();
                    int i9 = 0;
                    while (i9 < size3) {
                        TLRPC.Peer peer3 = arrayList8.get(i9);
                        i9++;
                        TLRPC.Peer peer4 = peer3;
                        if ((peer4 instanceof TLRPC.TL_peerUser) && (X1 = ce7.s1(i7).X1(Long.valueOf(peer4.user_id))) != null && X1.bot && !hashSet.contains(Long.valueOf(X1.id))) {
                            hashSet.add(Long.valueOf(X1.id));
                            arrayList5.add(X1);
                        }
                    }
                }
                l99 l99Var = wk3Var.d;
                if (l99Var != null) {
                    l99Var.y0(0);
                }
                wk3Var.O(true);
                return;
            case 12:
                yk3 yk3Var = (yk3) this.b;
                TLRPC.TL_contacts_search tL_contacts_search2 = (TLRPC.TL_contacts_search) this.c;
                TLRPC.TL_contacts_found tL_contacts_found3 = (TLRPC.TL_contacts_found) obj;
                ArrayList arrayList9 = yk3Var.V;
                ArrayList arrayList10 = yk3Var.U;
                ArrayList arrayList11 = yk3Var.T;
                int i10 = yk3Var.Q;
                if (!TextUtils.equals(tL_contacts_search2.q, yk3Var.e0) || TextUtils.isEmpty(yk3Var.e0)) {
                    return;
                }
                yk3Var.a0 = false;
                if (tL_contacts_found3 != null) {
                    rg7.a0(i10).n1(tL_contacts_found3.users, tL_contacts_found3.chats, true, true);
                    ce7.s1(i10).j4(tL_contacts_found3.users, false);
                    ce7.s1(i10).c4(tL_contacts_found3.chats, false);
                } else {
                    tL_contacts_found3 = null;
                }
                HashSet hashSet2 = new HashSet();
                arrayList11.clear();
                if (tL_contacts_found3 != null) {
                    ArrayList<TLRPC.Peer> arrayList12 = tL_contacts_found3.my_results;
                    int size4 = arrayList12.size();
                    int i11 = 0;
                    while (i11 < size4) {
                        TLRPC.Peer peer5 = arrayList12.get(i11);
                        i11++;
                        TLRPC.Peer peer6 = peer5;
                        if (peer6 instanceof TLRPC.TL_peerChannel) {
                            long j5 = j3;
                            TLRPC.Chat M02 = ce7.s1(i10).M0(Long.valueOf(peer6.channel_id));
                            if (M02 != null && fd2.V(M02) && !hashSet2.contains(Long.valueOf(M02.id))) {
                                hashSet2.add(Long.valueOf(M02.id));
                                arrayList11.add(M02);
                            }
                            j3 = j5;
                        }
                    }
                }
                long j6 = j3;
                arrayList10.clear();
                String lowerCase = yk3Var.e0.toLowerCase();
                String J3 = gl.J3(lowerCase);
                HashMap hashMap = ce7.s1(i10).O4;
                ed7 ed7Var = hashMap != null ? (ed7) hashMap.get(Long.valueOf(j6)) : null;
                if (ed7Var != null) {
                    ArrayList arrayList13 = ed7Var.b;
                    if (!arrayList13.isEmpty()) {
                        int size5 = arrayList13.size();
                        int i12 = 0;
                        while (i12 < size5) {
                            Object obj4 = arrayList13.get(i12);
                            i12++;
                            TLObject tLObject = (TLObject) obj4;
                            if (tLObject instanceof TLRPC.Chat) {
                                TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                                if (fd2.V(chat)) {
                                    TLRPC.Chat M03 = ce7.s1(i10).M0(Long.valueOf(chat.id));
                                    if (fd2.r0(chat) && (M03 == null || fd2.r0(M03))) {
                                        String lowerCase2 = chat.title.toLowerCase();
                                        String J32 = gl.J3(lowerCase2);
                                        if (lowerCase2.startsWith(lowerCase) || ck9.t(" ", lowerCase, lowerCase2) || J32.startsWith(J3) || J32.contains(" ".concat(J3))) {
                                            if (!hashSet2.contains(Long.valueOf(chat.id))) {
                                                hashSet2.add(Long.valueOf(chat.id));
                                                arrayList10.add(chat);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                arrayList9.clear();
                if (tL_contacts_found3 != null) {
                    ArrayList<TLRPC.Peer> arrayList14 = tL_contacts_found3.results;
                    int size6 = arrayList14.size();
                    int i13 = 0;
                    while (i13 < size6) {
                        TLRPC.Peer peer7 = arrayList14.get(i13);
                        i13++;
                        TLRPC.Peer peer8 = peer7;
                        if ((peer8 instanceof TLRPC.TL_peerChannel) && (M0 = ce7.s1(i10).M0(Long.valueOf(peer8.channel_id))) != null && fd2.V(M0) && !hashSet2.contains(Long.valueOf(M0.id))) {
                            hashSet2.add(Long.valueOf(M0.id));
                            arrayList9.add(M0);
                        }
                    }
                }
                yk3Var.O(true);
                return;
            case 13:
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
            case 14:
                lw4 lw4Var = (lw4) this.b;
                zec zecVar = (zec) this.c;
                TL_payments.TL_StarGiftAuctionState tL_StarGiftAuctionState = (TL_payments.TL_StarGiftAuctionState) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                LongSparseArray longSparseArray = lw4Var.e;
                if (tL_StarGiftAuctionState != null) {
                    lw4Var.getMessagesController().j4(tL_StarGiftAuctionState.users, false);
                    lw4Var.getMessagesController().c4(tL_StarGiftAuctionState.chats, false);
                    boolean booleanValue = ((Boolean) longSparseArray.get(tL_StarGiftAuctionState.gift.id, Boolean.FALSE)).booleanValue();
                    TL_stars.StarGift starGift = tL_StarGiftAuctionState.gift;
                    if (!booleanValue) {
                        longSparseArray.put(starGift.id, Boolean.TRUE);
                        lw4Var.j(tL_StarGiftAuctionState.gift.id, new ku0((Object) lw4Var, (Object) tL_StarGiftAuctionState, (Object) zecVar, (Object) tL_error4, (byte) 9));
                        return;
                    }
                    lw4Var.f(starGift.id, tL_StarGiftAuctionState);
                }
                zecVar.a(tL_StarGiftAuctionState, tL_error4);
                return;
            case 15:
                d51 d51Var = (d51) this.b;
                e eVar2 = (e) this.c;
                TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus = (TLRPC.TL_starsRevenueStatus) obj;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                d51Var.setLoading(false);
                if (eVar2.getContext() == null || eVar2.getParentActivity() == null) {
                    return;
                }
                if (tL_error5 != null) {
                    e31.e0(tL_error5);
                    return;
                }
                if (tL_starsRevenueStatus != null) {
                    if (!tL_starsRevenueStatus.withdrawal_enabled) {
                        b0 = e31.b0(eVar2);
                        i = 2131749267;
                        ks2.v(null, i, b0, R.raw.error, 36);
                        return;
                    }
                    TL_stars.StarsAmount starsAmount = tL_starsRevenueStatus.available_balance;
                    if (starsAmount != null) {
                        j2 = Math.max(0L, starsAmount.amount);
                        if (j2 <= 0) {
                            w25.g(eVar2, j2, null);
                            return;
                        }
                        b0 = e31.b0(eVar2);
                        i = 2131749265;
                        ks2.v(null, i, b0, R.raw.error, 36);
                        return;
                    }
                }
                j2 = 0;
                if (j2 <= 0) {
                }
                break;
            case 16:
                String str4 = (String) this.b;
                gfc gfcVar = (gfc) this.c;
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
                        c.n("failed to get public key of " + str4, e);
                    }
                }
                gfcVar.a(v);
                return;
            case 17:
                c cVar = (c) this.b;
                xvc xvcVar = (xvc) this.c;
                z35 z35Var = (z35) obj;
                String str5 = (String) obj2;
                if (z35Var == null) {
                    c.m("enable backup: didnt get secret phrase: ".concat(str5 == null ? "NULL_ERROR" : str5));
                    xvcVar.a(str5 != null ? str5 : "NULL_ERROR");
                    return;
                }
                z35 b3 = z35Var.b();
                ux1 ux1Var = new ux1((Object) b3, (Object) xvcVar, (byte) 26);
                c.P("enable backup: got secret phrase");
                try {
                    ConnectionsManager.getInstance(cVar.a).sendRequestTyped(new TL_wallet.getBackupHolderDcs(), new hc((byte) 0), new nu0((Object) cVar, (Object) ux1Var, (Object) b3, (Object) WalletEngine2.secretPhraseToPublicKey(b3), (byte) 4));
                    return;
                } catch (Exception e2) {
                    c.n("failed to get public key from secret phrase", e2);
                    ux1Var.a(e2.getMessage() != null ? e2.getMessage() : "NULL_ERROR");
                    return;
                }
            case 18:
                c cVar2 = (c) this.b;
                yvc yvcVar = (yvc) this.c;
                z35 z35Var2 = (z35) obj;
                String str6 = (String) obj2;
                if (z35Var2 == null) {
                    c.m("prepare disable backup, cant get secret phrase: ".concat(str6 == null ? "NULL_ERROR" : str6));
                    yvcVar.a(null, str6 != null ? str6 : "NULL_ERROR");
                    return;
                }
                TL_update.TL_updateWalletGaslessInfo tL_updateWalletGaslessInfo = cVar2.f;
                if (tL_updateWalletGaslessInfo != null && tL_updateWalletGaslessInfo.available) {
                    TextUtils.isEmpty(tL_updateWalletGaslessInfo.relayer_address);
                }
                c.P("prepare disable backup: preparing transfer");
                cVar2.b.prepareRotateKey(z35Var2, null, new h35(cVar2, yvcVar, (byte) 0));
                return;
            case 19:
                c cVar3 = (c) this.b;
                ux1 ux1Var2 = (ux1) this.c;
                TL_wallet.WalletState walletState = (TL_wallet.WalletState) obj;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj2;
                if (tL_error6 == null) {
                    c.P("enable backup: server accepted request");
                    cVar3.z0(walletState);
                    ux1Var2.a(null);
                    return;
                }
                c.m("enable backup: server rejected request code=" + tL_error6.code + " error=" + tL_error6.text);
                String str7 = tL_error6.text;
                ux1Var2.a(str7 != null ? str7 : "NULL_ERROR");
                return;
            case 20:
                p35 p35Var = (p35) this.b;
                zec zecVar2 = (zec) this.c;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str8 = (String) obj2;
                if (p35Var.a) {
                    return;
                }
                zecVar2.a(wallettransaction, str8);
                return;
            case 21:
                String str9 = (String) this.b;
                jq0 jq0Var = (jq0) this.c;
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
                        yc4.g(e3, true);
                    }
                }
                jq0Var.a(obj3);
                return;
            case 22:
                TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr = (TL_wallet.inputTonConnectOauthSession[]) this.b;
                l55 l55Var = (l55) this.c;
                TL_wallet.inputTonConnectOauthSession inputtonconnectoauthsession = (TL_wallet.inputTonConnectOauthSession) obj;
                String str10 = (String) obj2;
                if (str10 == null) {
                    inputtonconnectoauthsessionArr[0] = inputtonconnectoauthsession;
                }
                l55Var.a(str10);
                return;
            case 23:
                ((z35) this.b).close();
                gl.d3(new of4(this.c, obj, obj2, (byte) 16));
                return;
            case 24:
                ((z35) this.b).close();
                ((d55) this.c).a((t55) obj, (String) obj2);
                return;
            case 25:
                ha5 ha5Var = (ha5) this.b;
                dd2 dd2Var = (dd2) this.c;
                Boolean bool3 = (Boolean) obj;
                HashSet hashSet3 = (HashSet) obj2;
                dd2 dd2Var2 = ha5Var.T2;
                if (dd2Var2 == null || (groupCall = dd2Var2.b) == null) {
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
                    ha5Var.T2.a(longValue);
                    TL_phone.inviteConferenceCallParticipant inviteconferencecallparticipant = new TL_phone.inviteConferenceCallParticipant();
                    TLRPC.TL_inputGroupCall tL_inputGroupCall = new TLRPC.TL_inputGroupCall();
                    inviteconferencecallparticipant.call = tL_inputGroupCall;
                    TLRPC.GroupCall groupCall2 = ha5Var.T2.b;
                    tL_inputGroupCall.id = groupCall2.id;
                    tL_inputGroupCall.access_hash = groupCall2.access_hash;
                    ce7 s1 = ce7.s1(ha5Var.a);
                    inviteconferencecallparticipant.user_id = s1.q1(s1.X1(l2));
                    inviteconferencecallparticipant.video = bool3.booleanValue();
                    ConnectionsManager.getInstance(ha5Var.a).sendRequest(inviteconferencecallparticipant, new xr0(ha5Var, longValue, hashSet4, atomicInteger, size7, dd2Var, str11));
                }
                ha5Var.E0(true);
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
                ha5Var.M1(true, true);
                return;
            case 26:
                h76 h76Var = (h76) this.b;
                TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = (TLRPC.TL_messages_requestUrlAuth) this.c;
                TLRPC.UrlAuthResult urlAuthResult = (TLRPC.UrlAuthResult) obj;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) obj2;
                h76Var.c();
                if (tL_error7 == null) {
                    ps7.b(h76Var.d, h76Var.b, tL_messages_requestUrlAuth, urlAuthResult, null, null, null, false, null);
                    return;
                } else if ("URL_EXPIRED".equalsIgnoreCase(tL_error7.text)) {
                    h76.d().I(R.raw.error, sc6.M0(2131753113, null), sc6.M0(2131753114, null)).j();
                    return;
                } else {
                    h76.d().g0(tL_error7, false);
                    return;
                }
            case 27:
                b(obj, obj2);
                return;
            case 28:
                c(obj, obj2);
                return;
            default:
                ce7 ce7Var = (ce7) this.b;
                xo2 xo2Var = (xo2) this.c;
                TLRPC.Updates updates2 = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) obj2;
                if (updates2 == null) {
                    if (xo2Var != null) {
                        gl.d3(new aa7(xo2Var, tL_error8, (byte) 9));
                        return;
                    }
                    return;
                }
                ArrayList<TLRPC.Update> arrayList15 = updates2.updates;
                int size8 = arrayList15.size();
                int i14 = 0;
                while (true) {
                    if (i14 < size8) {
                        TLRPC.Update update = arrayList15.get(i14);
                        i14++;
                        TLRPC.Update update2 = update;
                        if (update2 instanceof TL_update.TL_updateNewMessage) {
                            TLRPC.MessageAction messageAction = ((TL_update.TL_updateNewMessage) update2).message.action;
                            if (!(messageAction instanceof TLRPC.TL_messageActionNoForwardsRequest)) {
                                if (messageAction instanceof TLRPC.TL_messageActionNoForwardsToggle) {
                                    i2 = 1;
                                }
                            }
                        }
                    } else {
                        i2 = 0;
                    }
                }
                ce7Var.Y3(updates2, false);
                gl.d3(new oc4((Object) ce7Var, (Object) xo2Var, i2, (byte) 10));
                return;
        }
    }

    public /* synthetic */ ze2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
