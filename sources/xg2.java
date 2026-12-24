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
import org.telegram.tlgen.TLMethod_contacts_search;
import org.telegram.tlgen.TLMethod_messages_requestUrlAuth;
import org.telegram.tlgen.TLMethod_phone_getGroupCallStars;
import org.telegram.tlgen.TLMethod_phone_inviteConferenceCallParticipant;
import org.telegram.tlgen.TLMethod_wallet_getBackupHolderDcs;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xg2 implements vpc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ xg2(c cVar, String str, cqc cqcVar) {
        this.a = (byte) 15;
        this.b = str;
        this.c = cqcVar;
    }

    private final void b(Object obj, Object obj2) {
        boolean z;
        kf8 kf8Var = (kf8) this.b;
        TLMethod_phone_getGroupCallStars tLMethod_phone_getGroupCallStars = (TLMethod_phone_getGroupCallStars) this.c;
        TL_phone.groupCallStars groupcallstars = (TL_phone.groupCallStars) obj;
        fg6 fg6Var = kf8Var.W;
        int i = kf8Var.O;
        kf8Var.V = false;
        TLRPC.InputGroupCall inputGroupCall = kf8Var.P;
        if (inputGroupCall == null || inputGroupCall.id != tLMethod_phone_getGroupCallStars.call.id) {
            return;
        }
        if (groupcallstars != null) {
            pk7.u1(i).m4(groupcallstars.users, false);
            pk7.u1(i).f4(groupcallstars.chats, false);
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
            boolean z2 = (j == kf8Var.R && kf8Var.T == z) ? false : true;
            kf8Var.R = j;
            kf8Var.U = groupcallstars.top_donors;
            kf8Var.T = z;
            if (z2) {
                kf8Var.i();
            }
            kf8Var.s();
        }
        if (kf8Var.isAttachedToWindow()) {
            bm.r(fg6Var);
            bm.h3(fg6Var, 5000L);
        }
    }

    private final void c(Object obj, Object obj2) {
        int i;
        pk7 pk7Var = (pk7) this.b;
        xq2 xq2Var = (xq2) this.c;
        TLRPC.Updates updates = (TLRPC.Updates) obj;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
        if (updates == null) {
            if (xq2Var != null) {
                bm.g3(new uf7(xq2Var, tL_error, (byte) 12));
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
        pk7Var.b4(updates, false);
        bm.g3(new pf4((Object) pk7Var, (Object) xq2Var, i, (byte) 10));
    }

    /* JADX WARN: Removed duplicated region for block: B:207:0x045a  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0462  */
    /* JADX WARN: Removed duplicated region for block: B:426:0x08f3  */
    /* JADX WARN: Removed duplicated region for block: B:429:0x08fa  */
    /* JADX WARN: Removed duplicated region for block: B:467:0x09d9  */
    /* JADX WARN: Removed duplicated region for block: B:482:0x0a16  */
    /* JADX WARN: Removed duplicated region for block: B:484:0x0a1c  */
    /* JADX WARN: Removed duplicated region for block: B:497:0x0a47  */
    @Override // vpc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        TLRPC.TL_messageMediaWebPage tL_messageMediaWebPage;
        TLRPC.TL_webPageAttributeStory tL_webPageAttributeStory;
        boolean z;
        long j;
        InputMethodManager inputMethodManager;
        TLRPC.User Z1;
        TLRPC.User Z12;
        TLRPC.Chat M0;
        long j2;
        j41 b0;
        int i;
        JSONArray jSONArray;
        TLRPC.GroupCall groupCall;
        VoIPService sharedInstance;
        String str = "";
        long j3 = 0;
        char c = 1;
        ArrayList<TLRPC.Chat> arrayList = null;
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
        int i2 = 0;
        switch (this.a) {
            case 0:
                hh2 hh2Var = (hh2) this.b;
                sg2 sg2Var = (sg2) this.c;
                TL_account.ChatThemes chatThemes = (TL_account.ChatThemes) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    bm.g3(new jc2(sg2Var, tL_error, (byte) 10));
                    return;
                }
                ArrayList arrayList2 = new ArrayList();
                if (!(chatThemes instanceof TL_account.Tl_chatThemes)) {
                    if (chatThemes instanceof TL_account.TL_chatThemesNotModified) {
                        bm.g3(new jc2(hh2Var, sg2Var, (byte) 11));
                        return;
                    }
                    return;
                }
                TL_account.Tl_chatThemes tl_chatThemes = (TL_account.Tl_chatThemes) chatThemes;
                en7 messagesStorage = hh2Var.getMessagesStorage();
                ArrayList<TLRPC.ChatTheme> arrayList3 = tl_chatThemes.themes;
                messagesStorage.getClass();
                messagesStorage.J(new im7(messagesStorage, arrayList3, (byte) 0));
                hh2Var.getMessagesStorage().q1(tl_chatThemes.users, tl_chatThemes.chats, true, true);
                hh2Var.getMessagesController().m4(tl_chatThemes.users, false);
                hh2Var.getMessagesController().f4(tl_chatThemes.chats, false);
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
                    e24 e24Var = new e24(hh2Var.currentAccount, (TLRPC.TL_chatThemeUniqueGift) arrayList2.get(i4));
                    e24Var.p(0, null);
                    e24Var.p(1, null);
                    e24Var.n(0, null);
                    e24Var.n(1, null);
                    arrayList5.add(e24Var);
                }
                bm.g3(new di7((Object) hh2Var, (Object) tl_chatThemes, (Object) arrayList5, (Object) arrayList2, (Object) sg2Var, (byte) 24));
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
                hp0 hp0Var = (hp0) this.b;
                TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption = (TL_stars.TL_starsGiveawayOption) this.c;
                Boolean bool2 = (Boolean) obj;
                String str2 = (String) obj2;
                hp0Var.h2.a.setLoading(false);
                if (hp0Var.getContext() != null) {
                    e T = LaunchActivity.T();
                    d96 d96Var = LaunchActivity.L1.w0;
                    if (T != null) {
                        if (!bool2.booleanValue()) {
                            if (str2 != null) {
                                hp0Var.dismiss();
                                j41.b0(T).Q(R.raw.error, 36, wi6.a0(null, null, 2131743355, str2)).j();
                                return;
                            }
                            return;
                        }
                        hp0Var.dismiss();
                        zv1 fa = zv1.fa(-hp0Var.S1.id);
                        T.presentFragment(fa);
                        T.whenFullyVisible(new d40(fa, tL_starsGiveawayOption, (byte) 13));
                        if (d96Var != null) {
                            d96Var.c(true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 3:
                ((xpc) this.b).a((Boolean) obj, (pk0) obj2, (qk0) this.c);
                return;
            case 4:
                ((zv1) this.b).s9((fc7) this.c, (Long) obj, (Runnable) obj2);
                return;
            case 5:
                zv1 zv1Var = (zv1) this.b;
                p pVar = (p) this.c;
                TL_account.webPagePreview webpagepreview = (TL_account.webPagePreview) obj;
                zv1Var.Y5 = 0;
                if (webpagepreview != null) {
                    zv1Var.getMessagesController().m4(webpagepreview.users, false);
                    zv1Var.getMessagesController().f4(webpagepreview.chats, false);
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
                                        zv1Var.getMessagesStorage().a.b(new hp1(zv1Var, tL_messageMediaWebPage, tL_webPageAttributeStory, pVar, (byte) 2));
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
                jv1 jv1Var = (jv1) this.b;
                yd2 yd2Var = (yd2) this.c;
                TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant = (TLRPC.TL_channels_channelParticipant) obj;
                zv1 zv1Var2 = jv1Var.a;
                if (tL_channels_channelParticipant != null) {
                    zv1Var2.getMessagesController().m4(tL_channels_channelParticipant.users, false);
                    zv1Var2.getMessagesController().f4(tL_channels_channelParticipant.chats, false);
                    TLRPC.ChannelParticipant channelParticipant = tL_channels_channelParticipant.participant;
                    if (channelParticipant != null) {
                        jv1Var.d(yd2Var, channelParticipant);
                        return;
                    }
                    return;
                }
                return;
            case 7:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.b;
                String str3 = (String) this.c;
                CharSequence charSequence = (CharSequence) obj;
                int i6 = ChatActivityEnterView.V7;
                chatActivityEnterView.z6 = -1;
                if (chatActivityEnterView.A6) {
                    ty1 ty1Var = chatActivityEnterView.F0;
                    Editable text = ty1Var != null ? ty1Var.getText() : null;
                    if (text == null || !str3.equals(text.toString())) {
                        chatActivityEnterView.l(false);
                        return;
                    }
                    if (charSequence == null) {
                        chatActivityEnterView.l(true);
                        return;
                    }
                    ty1 ty1Var2 = chatActivityEnterView.F0;
                    Editable text2 = ty1Var2.getText();
                    chatActivityEnterView.C0();
                    Layout layout = ty1Var2.getLayout();
                    if (layout == null || layout.getWidth() <= 0) {
                        z = false;
                    } else {
                        boolean z2 = fp2.h(chatActivityEnterView.J0(p0c.X5)) < 0.5d;
                        float width = layout.getWidth();
                        StaticLayout build = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), ty1Var2.getPaint(), layout.getWidth()).build();
                        int scrollY = ty1Var2.getScrollY();
                        int max = Math.max(1, (ty1Var2.getHeight() - ty1Var2.getTotalPaddingTop()) - ty1Var2.getTotalPaddingBottom());
                        float max2 = Math.max(scrollY + max, Math.min(build.getHeight(), (max << 1) + scrollY));
                        tq3 tq3Var = chatActivityEnterView.y6;
                        float f = tq3Var.E;
                        z = tq3Var.b(((scrollY * 0.9f) - f) - bm.M(4.0f), xu2.f(max2, 0.9f, width, f) + bm.M(4.0f), chatActivityEnterView.J0(p0c.Je) | (-16777216), z2);
                        if (z) {
                            j = Math.max(600L, Math.min(900L, (Math.max(layout.getLineCount(), build.getLineCount()) * 60) + 540));
                            chatActivityEnterView.F1 = SystemClock.uptimeMillis() + j;
                            chatActivityEnterView.G1 = tq3.J;
                            BaseInputConnection.removeComposingSpans(text2);
                            text2.replace(0, text2.length(), charSequence);
                            ty1Var2.setSelection(text2.length());
                            inputMethodManager = (InputMethodManager) chatActivityEnterView.getContext().getSystemService("input_method");
                            if (inputMethodManager != null) {
                                inputMethodManager.restartInput(ty1Var2);
                            }
                            byte b = 20;
                            if (z) {
                                chatActivityEnterView.y6.a(j);
                                zb2 G0 = chatActivityEnterView.G0();
                                if (G0 != null) {
                                    if (chatActivityEnterView.K6 == null) {
                                        chatActivityEnterView.K6 = new gq3();
                                    }
                                    if (G0.n == null) {
                                        G0.n = new n11(chatActivityEnterView, G0, b);
                                    }
                                }
                                zb2 G02 = chatActivityEnterView.G0();
                                if (G02 != null) {
                                    G02.invalidate();
                                }
                                tq3 tq3Var2 = chatActivityEnterView.y6;
                                long j4 = tq3Var2.e;
                                chatActivityEnterView.F1 = j4 == 0 ? 0L : j4 + tq3Var2.a;
                                tq3Var2.H = new ow1(chatActivityEnterView, (byte) 23);
                                ty1Var2.invalidate();
                                bm.h3(new ow1(chatActivityEnterView, (byte) 24), 120 + j);
                            }
                            bm.h3(new ow1(chatActivityEnterView, b), Math.max(0L, j - 260));
                            ey1 ey1Var = new ey1(chatActivityEnterView, c == true ? 1 : 0);
                            chatActivityEnterView.C6 = ey1Var;
                            bm.h3(ey1Var, j + 140);
                            return;
                        }
                    }
                    j = 0;
                    BaseInputConnection.removeComposingSpans(text2);
                    text2.replace(0, text2.length(), charSequence);
                    ty1Var2.setSelection(text2.length());
                    inputMethodManager = (InputMethodManager) chatActivityEnterView.getContext().getSystemService("input_method");
                    if (inputMethodManager != null) {
                    }
                    byte b2 = 20;
                    if (z) {
                    }
                    bm.h3(new ow1(chatActivityEnterView, b2), Math.max(0L, j - 260));
                    ey1 ey1Var2 = new ey1(chatActivityEnterView, c == true ? 1 : 0);
                    chatActivityEnterView.C6 = ey1Var2;
                    bm.h3(ey1Var2, j + 140);
                    return;
                }
                return;
            case 8:
                u22 u22Var = (u22) this.b;
                c8 c8Var = (c8) this.c;
                Long l = (Long) obj;
                ((Runnable) obj2).run();
                u22Var.p1.setStarsPrice(l.longValue());
                if (l.longValue() > 0) {
                    c8Var.setText(wi6.M0(2131747321, null));
                    c8Var.setSubtext(wi6.G((int) l.longValue(), "Stars", new Object[0]));
                    u22Var.m1.t(l.longValue());
                    return;
                } else {
                    c8Var.setText(wi6.M0(2131747323, null));
                    c8Var.setSubtext(null);
                    u22Var.m1.t(0L);
                    return;
                }
            case 9:
                ((q82) this.b).j0((rr8) ((mr8) this.c), true);
                return;
            case 10:
                fn3 fn3Var = (fn3) this.b;
                TLMethod_contacts_search tLMethod_contacts_search = (TLMethod_contacts_search) this.c;
                TLRPC.TL_contacts_found tL_contacts_found2 = (TLRPC.TL_contacts_found) obj;
                ArrayList arrayList6 = fn3Var.V;
                ArrayList arrayList7 = fn3Var.U;
                int i7 = fn3Var.Q;
                if (!TextUtils.equals(tLMethod_contacts_search.q, fn3Var.h0) || TextUtils.isEmpty(fn3Var.h0)) {
                    return;
                }
                fn3Var.d0 = false;
                if (tL_contacts_found2 != null) {
                    en7.a0(i7).q1(tL_contacts_found2.users, tL_contacts_found2.chats, true, true);
                    pk7.u1(i7).m4(tL_contacts_found2.users, false);
                    pk7.u1(i7).f4(tL_contacts_found2.chats, false);
                    tL_contacts_found = tL_contacts_found2;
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
                        if ((peer2 instanceof TLRPC.TL_peerUser) && (Z12 = pk7.u1(i7).Z1(Long.valueOf(peer2.user_id))) != null && Z12.bot && !hashSet.contains(Long.valueOf(Z12.id))) {
                            hashSet.add(Long.valueOf(Z12.id));
                            arrayList7.add(Z12);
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
                        if ((peer4 instanceof TLRPC.TL_peerUser) && (Z1 = pk7.u1(i7).Z1(Long.valueOf(peer4.user_id))) != null && Z1.bot && !hashSet.contains(Long.valueOf(Z1.id))) {
                            hashSet.add(Long.valueOf(Z1.id));
                            arrayList6.add(Z1);
                        }
                    }
                }
                bi9 bi9Var = fn3Var.d;
                if (bi9Var != null) {
                    bi9Var.B0(0);
                }
                fn3Var.O(true);
                return;
            case 11:
                hn3 hn3Var = (hn3) this.b;
                TLMethod_contacts_search tLMethod_contacts_search2 = (TLMethod_contacts_search) this.c;
                TLRPC.TL_contacts_found tL_contacts_found3 = (TLRPC.TL_contacts_found) obj;
                ArrayList arrayList10 = hn3Var.V;
                ArrayList arrayList11 = hn3Var.U;
                ArrayList arrayList12 = hn3Var.T;
                int i10 = hn3Var.Q;
                if (!TextUtils.equals(tLMethod_contacts_search2.q, hn3Var.e0) || TextUtils.isEmpty(hn3Var.e0)) {
                    return;
                }
                hn3Var.a0 = false;
                if (tL_contacts_found3 != null) {
                    en7.a0(i10).q1(tL_contacts_found3.users, tL_contacts_found3.chats, true, true);
                    pk7.u1(i10).m4(tL_contacts_found3.users, false);
                    pk7.u1(i10).f4(tL_contacts_found3.chats, false);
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
                        if (peer6 instanceof TLRPC.TL_peerChannel) {
                            long j5 = j3;
                            TLRPC.Chat M02 = pk7.u1(i10).M0(Long.valueOf(peer6.channel_id));
                            if (M02 != null && bf2.V(M02) && !hashSet2.contains(Long.valueOf(M02.id))) {
                                hashSet2.add(Long.valueOf(M02.id));
                                arrayList12.add(M02);
                            }
                            j3 = j5;
                        }
                    }
                }
                long j6 = j3;
                arrayList11.clear();
                String lowerCase = hn3Var.e0.toLowerCase();
                String M3 = bm.M3(lowerCase);
                HashMap hashMap = pk7.u1(i10).S4;
                qj7 qj7Var = hashMap != null ? (qj7) hashMap.get(Long.valueOf(j6)) : null;
                if (qj7Var != null) {
                    ArrayList arrayList14 = qj7Var.b;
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
                                    TLRPC.Chat M03 = pk7.u1(i10).M0(Long.valueOf(chat.id));
                                    if (bf2.r0(chat) && (M03 == null || bf2.r0(M03))) {
                                        String lowerCase2 = chat.title.toLowerCase();
                                        String M32 = bm.M3(lowerCase2);
                                        if (lowerCase2.startsWith(lowerCase) || nu9.t(" ", lowerCase, lowerCase2) || M32.startsWith(M3) || M32.contains(" ".concat(M3))) {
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
                        if ((peer8 instanceof TLRPC.TL_peerChannel) && (M0 = pk7.u1(i10).M0(Long.valueOf(peer8.channel_id))) != null && bf2.V(M0) && !hashSet2.contains(Long.valueOf(M0.id))) {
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
                l05 l05Var = (l05) this.b;
                vpc vpcVar = (vpc) this.c;
                TL_payments.TL_StarGiftAuctionState tL_StarGiftAuctionState = (TL_payments.TL_StarGiftAuctionState) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                LongSparseArray longSparseArray = l05Var.e;
                if (tL_StarGiftAuctionState != null) {
                    l05Var.getMessagesController().m4(tL_StarGiftAuctionState.users, false);
                    l05Var.getMessagesController().f4(tL_StarGiftAuctionState.chats, false);
                    boolean booleanValue = ((Boolean) longSparseArray.get(tL_StarGiftAuctionState.gift.id, Boolean.FALSE)).booleanValue();
                    TL_stars.StarGift starGift = tL_StarGiftAuctionState.gift;
                    if (!booleanValue) {
                        longSparseArray.put(starGift.id, Boolean.TRUE);
                        l05Var.j(tL_StarGiftAuctionState.gift.id, new pv0((Object) l05Var, (Object) tL_StarGiftAuctionState, (Object) vpcVar, (Object) tL_error3, (byte) 9));
                        return;
                    }
                    l05Var.f(starGift.id, tL_StarGiftAuctionState);
                }
                vpcVar.a(tL_StarGiftAuctionState, tL_error3);
                return;
            case 14:
                l61 l61Var = (l61) this.b;
                e eVar = (e) this.c;
                TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus = (TLRPC.TL_starsRevenueStatus) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                l61Var.setLoading(false);
                if (eVar.getContext() == null || eVar.getParentActivity() == null) {
                    return;
                }
                if (tL_error4 != null) {
                    j41.e0(tL_error4);
                    return;
                }
                if (tL_starsRevenueStatus != null) {
                    if (!tL_starsRevenueStatus.withdrawal_enabled) {
                        b0 = j41.b0(eVar);
                        i = 2131749193;
                        xu2.u(null, i, b0, R.raw.error, 36);
                        return;
                    }
                    TL_stars.StarsAmount starsAmount = tL_starsRevenueStatus.available_balance;
                    if (starsAmount != null) {
                        j2 = Math.max(0L, starsAmount.amount);
                        if (j2 <= 0) {
                            f85.g(eVar, j2, null);
                            return;
                        }
                        b0 = j41.b0(eVar);
                        i = 2131749191;
                        xu2.u(null, i, b0, R.raw.error, 36);
                        return;
                    }
                }
                j2 = 0;
                if (j2 <= 0) {
                }
                break;
            case 15:
                String str4 = (String) this.b;
                cqc cqcVar = (cqc) this.c;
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
                        c.p("failed to get public key of " + str4, e);
                    }
                }
                cqcVar.a(v);
                return;
            case 16:
                c cVar = (c) this.b;
                c7d c7dVar = (c7d) this.c;
                j95 j95Var = (j95) obj;
                String str5 = (String) obj2;
                if (j95Var == null) {
                    c.o("enable backup: didnt get secret phrase: ".concat(str5 == null ? "NULL_ERROR" : str5));
                    c7dVar.a(str5 != null ? str5 : "NULL_ERROR");
                    return;
                }
                j95 b3 = j95Var.b();
                nx1 nx1Var = new nx1(b3, c7dVar, (byte) 28);
                c.V("enable backup: got secret phrase");
                try {
                    ConnectionsManager.getInstance(cVar.a).sendRequestTyped(new TLMethod_wallet_getBackupHolderDcs(), new tc((byte) 0), new sv0((Object) cVar, (Object) nx1Var, (Object) b3, (Object) WalletEngine2.secretPhraseToPublicKey(b3), (byte) 4));
                    return;
                } catch (Exception e2) {
                    c.p("failed to get public key from secret phrase", e2);
                    nx1Var.a(e2.getMessage() != null ? e2.getMessage() : "NULL_ERROR");
                    return;
                }
            case 17:
                c cVar2 = (c) this.b;
                d7d d7dVar = (d7d) this.c;
                j95 j95Var2 = (j95) obj;
                String str6 = (String) obj2;
                if (j95Var2 == null) {
                    c.o("prepare disable backup, cant get secret phrase: ".concat(str6 == null ? "NULL_ERROR" : str6));
                    d7dVar.a(null, str6 != null ? str6 : "NULL_ERROR");
                    return;
                }
                TL_update.TL_updateWalletGaslessInfo tL_updateWalletGaslessInfo = cVar2.f;
                if (tL_updateWalletGaslessInfo != null && tL_updateWalletGaslessInfo.available) {
                    TextUtils.isEmpty(tL_updateWalletGaslessInfo.relayer_address);
                }
                c.V("prepare disable backup: preparing transfer");
                cVar2.b.prepareRotateKey(j95Var2, null, new s85(cVar2, d7dVar, (byte) 0));
                return;
            case 18:
                c cVar3 = (c) this.b;
                nx1 nx1Var2 = (nx1) this.c;
                TL_wallet.WalletState walletState = (TL_wallet.WalletState) obj;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                if (tL_error5 == null) {
                    c.V("enable backup: server accepted request");
                    cVar3.G0(walletState);
                    nx1Var2.a(null);
                    return;
                }
                c.o("enable backup: server rejected request code=" + tL_error5.code + " error=" + tL_error5.text);
                String str7 = tL_error5.text;
                nx1Var2.a(str7 != null ? str7 : "NULL_ERROR");
                return;
            case 19:
                z85 z85Var = (z85) this.b;
                vpc vpcVar2 = (vpc) this.c;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str8 = (String) obj2;
                if (z85Var.a) {
                    return;
                }
                vpcVar2.a(wallettransaction, str8);
                return;
            case 20:
                String str9 = (String) this.b;
                qr0 qr0Var = (qr0) this.c;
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
                        zf4.g(e3, true);
                    }
                }
                qr0Var.a(obj3);
                return;
            case 21:
                TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr = (TL_wallet.inputTonConnectOauthSession[]) this.b;
                db5 db5Var = (db5) this.c;
                TL_wallet.inputTonConnectOauthSession inputtonconnectoauthsession = (TL_wallet.inputTonConnectOauthSession) obj;
                String str10 = (String) obj2;
                if (str10 == null) {
                    inputtonconnectoauthsessionArr[0] = inputtonconnectoauthsession;
                }
                db5Var.a(str10);
                return;
            case 22:
                ((j95) this.b).close();
                bm.g3(new ui4(this.c, obj, obj2, (byte) 15));
                return;
            case 23:
                ((j95) this.b).close();
                ((ua5) this.c).a((lb5) obj, (String) obj2);
                return;
            case 24:
                jg5 jg5Var = (jg5) this.b;
                ze2 ze2Var = (ze2) this.c;
                Boolean bool3 = (Boolean) obj;
                HashSet hashSet3 = (HashSet) obj2;
                ze2 ze2Var2 = jg5Var.P2;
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
                    jg5Var.P2.a(longValue);
                    TLMethod_phone_inviteConferenceCallParticipant tLMethod_phone_inviteConferenceCallParticipant = new TLMethod_phone_inviteConferenceCallParticipant();
                    TLRPC.TL_inputGroupCall tL_inputGroupCall = new TLRPC.TL_inputGroupCall();
                    tLMethod_phone_inviteConferenceCallParticipant.call = tL_inputGroupCall;
                    TLRPC.GroupCall groupCall2 = jg5Var.P2.b;
                    tL_inputGroupCall.id = groupCall2.id;
                    tL_inputGroupCall.access_hash = groupCall2.access_hash;
                    pk7 u1 = pk7.u1(jg5Var.a);
                    tLMethod_phone_inviteConferenceCallParticipant.user_id = u1.s1(u1.Z1(l2));
                    tLMethod_phone_inviteConferenceCallParticipant.video = bool3.booleanValue();
                    ConnectionsManager.getInstance(jg5Var.a).sendRequest(tLMethod_phone_inviteConferenceCallParticipant, new ct0(jg5Var, longValue, hashSet4, atomicInteger, size7, ze2Var, str11));
                }
                jg5Var.z0(true);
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
                jg5Var.H1(true, true);
                return;
            case 25:
                jd6 jd6Var = (jd6) this.b;
                TLMethod_messages_requestUrlAuth tLMethod_messages_requestUrlAuth = (TLMethod_messages_requestUrlAuth) this.c;
                TLRPC.UrlAuthResult urlAuthResult = (TLRPC.UrlAuthResult) obj;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj2;
                jd6Var.c();
                if (tL_error6 == null) {
                    h08.b(jd6Var.d, jd6Var.b, tLMethod_messages_requestUrlAuth, urlAuthResult, null, null, null, false, null);
                    return;
                } else if ("URL_EXPIRED".equalsIgnoreCase(tL_error6.text)) {
                    jd6.d().I(R.raw.error, wi6.M0(2131753115, null), wi6.M0(2131753116, null)).j();
                    return;
                } else {
                    jd6.d().g0(tL_error6, false);
                    return;
                }
            case 26:
                b(obj, obj2);
                return;
            case 27:
                pk7 pk7Var = (pk7) this.b;
                vpc vpcVar3 = (vpc) this.c;
                TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) obj;
                Object obj5 = (TLRPC.TL_error) obj2;
                if (messages_chats == null) {
                    vpcVar3.a(null, obj5);
                    return;
                }
                ArrayList arrayList16 = new ArrayList(messages_chats.chats.size());
                pk7Var.f4(messages_chats.chats, true);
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
                vpcVar3.a(arrayList16, null);
                return;
            case 28:
                c(obj, obj2);
                return;
            default:
                pk7 pk7Var2 = (pk7) this.b;
                ah2 ah2Var = (ah2) this.c;
                TLRPC.messages_Chats messages_chats2 = (TLRPC.messages_Chats) obj;
                if (messages_chats2 != null) {
                    pk7Var2.f4(messages_chats2.chats, false);
                    arrayList = messages_chats2.chats;
                    pk7Var2.K4 = arrayList;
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
