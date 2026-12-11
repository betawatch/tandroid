// default package

import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_communities;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class yf7 implements qkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ yf7(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:163:0x036e  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x038c  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x03ad  */
    @Override // qkc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        ArrayList<TLRPC.Chat> arrayList;
        int i;
        TLRPC.EmojiStatus emojiStatus;
        int i2;
        z1b z1bVar;
        z1b z1bVar2;
        z1b z1bVar3;
        byte b = this.a;
        boolean z = true;
        int i3 = 0;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                li7 li7Var = (li7) obj4;
                rg2 rg2Var = (rg2) obj3;
                TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) obj;
                if (messages_chats != null) {
                    li7Var.d4(messages_chats.chats, false);
                    arrayList = messages_chats.chats;
                    li7Var.K4 = arrayList;
                } else {
                    arrayList = null;
                }
                rg2Var.a(arrayList);
                break;
            case 1:
                li7 li7Var2 = (li7) obj4;
                br2 br2Var = (br2) obj3;
                TL_communities.PeerLinkRequests peerLinkRequests = (TL_communities.PeerLinkRequests) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (peerLinkRequests != null) {
                    li7Var2.d4(peerLinkRequests.chats, false);
                    li7Var2.k4(peerLinkRequests.users, false);
                    ArrayList<TL_communities.CommunityPeerRequest> arrayList2 = peerLinkRequests.requests;
                    int size = arrayList2.size();
                    int i4 = 0;
                    while (i4 < size) {
                        TL_communities.CommunityPeerRequest communityPeerRequest = arrayList2.get(i4);
                        i4++;
                        long j = -fi3.n(communityPeerRequest.peer);
                        if (li7Var2.N0(j) == null) {
                            li7Var2.e3(0, j, true);
                        }
                    }
                    br2Var.a(peerLinkRequests, null);
                    break;
                } else {
                    br2Var.a(null, tL_error);
                    break;
                }
            case 2:
                li7 li7Var3 = (li7) obj4;
                og3 og3Var = (og3) obj3;
                TL_communities.ParticipantJoinedChats participantJoinedChats = (TL_communities.ParticipantJoinedChats) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (participantJoinedChats != null) {
                    li7Var3.d4(participantJoinedChats.chats, false);
                    li7Var3.k4(participantJoinedChats.users, false);
                    ArrayList<Long> arrayList3 = participantJoinedChats.creator_chat_ids;
                    int size2 = arrayList3.size();
                    int i5 = 0;
                    while (i5 < size2) {
                        Long l = arrayList3.get(i5);
                        i5++;
                        long longValue = l.longValue();
                        if (li7Var3.N0(longValue) == null) {
                            li7Var3.e3(0, longValue, true);
                        }
                    }
                }
                og3Var.a(participantJoinedChats, tL_error2);
                break;
            case 3:
                os7 os7Var = (os7) obj4;
                lr7 lr7Var = (lr7) obj3;
                TLRPC.messages_SponsoredMessages messages_sponsoredmessages = (TLRPC.messages_SponsoredMessages) obj;
                int i6 = os7Var.a;
                os7Var.g = false;
                if (!(messages_sponsoredmessages instanceof TLRPC.TL_messages_sponsoredMessages) || messages_sponsoredmessages.messages.isEmpty()) {
                    os7Var.h = true;
                    break;
                } else {
                    li7.s1(i6).k4(messages_sponsoredmessages.users, false);
                    li7.s1(i6).d4(messages_sponsoredmessages.chats, false);
                    if (!TLObject.hasFlag(messages_sponsoredmessages.flags, 1) || (i = messages_sponsoredmessages.posts_between) <= 0) {
                        i = 10;
                    }
                    os7Var.f = i;
                    if (!os7Var.i) {
                        os7Var.i = true;
                        if (TLObject.hasFlag(messages_sponsoredmessages.flags, 8)) {
                            i = messages_sponsoredmessages.first_after_posts;
                        }
                        os7Var.e = Math.max(1, i);
                    }
                    ArrayList<TLRPC.TL_sponsoredMessage> arrayList4 = messages_sponsoredmessages.messages;
                    int size3 = arrayList4.size();
                    while (i3 < size3) {
                        TLRPC.TL_sponsoredMessage tL_sponsoredMessage = arrayList4.get(i3);
                        i3++;
                        TLRPC.TL_sponsoredMessage tL_sponsoredMessage2 = tL_sponsoredMessage;
                        if (tL_sponsoredMessage2 != null) {
                            os7Var.c.add(new ns7(tL_sponsoredMessage2));
                        }
                    }
                    lr7Var.run();
                    break;
                }
                break;
            case 4:
                ((boolean[]) obj4)[0] = true;
                ((vy0) obj3).dismiss();
                break;
            case 5:
                m48 m48Var = (m48) obj4;
                p64 p64Var = (p64) obj3;
                ((oj6) p64Var).r(m48Var.f1, (TLRPC.MessageMedia) obj, (TL_stories.MediaArea) obj2);
                m48Var.U(p64Var);
                break;
            case 6:
                qkc qkcVar = (qkc) obj3;
                TL_account.Passkey passkey = (TL_account.Passkey) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                ((ce) obj4).dismiss();
                if (tL_error3 != null) {
                    qkcVar.a(null, tL_error3.text);
                    break;
                } else {
                    qkcVar.a(passkey, null);
                    break;
                }
            case 7:
                ((u11) obj4).b();
                ((pa8) obj3).a((Boolean) obj);
                break;
            case 8:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj4;
                ps8 ps8Var = (ps8) obj3;
                Long l2 = (Long) obj;
                Integer num = (Integer) obj2;
                premiumPreviewFragment.getClass();
                if (l2 == null) {
                    emojiStatus = new TLRPC.TL_emojiStatusEmpty();
                } else {
                    TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
                    tL_emojiStatus.document_id = l2.longValue();
                    if (num != null) {
                        tL_emojiStatus.flags |= 1;
                        tL_emojiStatus.until = num.intValue();
                    }
                    emojiStatus = tL_emojiStatus;
                }
                premiumPreviewFragment.getMessagesController().w5(emojiStatus, null);
                ps8Var.b(l2 != null ? l2.longValue() : 0L, true);
                break;
            case 9:
                c29 c29Var = (c29) obj4;
                ArrayList arrayList5 = (ArrayList) obj;
                ArrayList arrayList6 = ((f5b) obj3).l;
                int size4 = arrayList6.size();
                int i7 = 0;
                while (i7 < size4) {
                    Object obj5 = arrayList6.get(i7);
                    i7++;
                    TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj5;
                    if (savedStarGift.pinned_to_top) {
                        int i8 = xa8.b;
                        ggc L = ggc.L(xa8.class);
                        L.H = savedStarGift;
                        L.M(c29Var.h1 == savedStarGift.gift.id);
                        L.v = 1;
                        arrayList5.add(L);
                    }
                }
                break;
            case 10:
                TextView textView = (TextView) obj4;
                long[] jArr = (long[]) obj3;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                if (wallettransaction != null) {
                    long j2 = wallettransaction.fee;
                    if (j2 > 0) {
                        jArr[0] = j2;
                        textView.setText(jh6.V(null, null, 2131742641, c.w(j2, false)));
                        break;
                    }
                }
                textView.setVisibility(8);
                break;
            case 11:
                xx5 xx5Var = (xx5) obj3;
                TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) obj;
                am.r((zpa) obj4);
                if (wallettransaction2 != null) {
                    long j3 = wallettransaction2.fee;
                    if (j3 > 0) {
                        r10 = j3;
                    }
                }
                xx5Var.a(Long.valueOf(r10));
                break;
            case 12:
                b2b b2bVar = (b2b) obj4;
                ArrayList arrayList7 = (ArrayList) obj3;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                Runnable runnable = (Runnable) obj2;
                z1b[] z1bVarArr = b2bVar.n;
                xl5 xl5Var = b2bVar.U;
                if (xl5Var != null) {
                    xl5Var.f(true);
                    b2bVar.U = null;
                }
                b2bVar.j0 = true;
                b2bVar.k0 = starGift == null;
                b2bVar.l0 = runnable;
                u1b u1bVar = new u1b(b2bVar.h);
                ArrayList arrayList8 = new ArrayList();
                for (int i9 = 0; i9 < z1bVarArr.length; i9++) {
                    z1b z1bVar4 = z1bVarArr[i9];
                    if (z1bVar4 != null) {
                        TL_stars.StarGift starGift2 = z1bVar4.h;
                        if (starGift2 == null) {
                            starGift2 = null;
                        }
                        if (starGift2 != null) {
                            arrayList8.add(Integer.valueOf(i9));
                        }
                    }
                }
                int i10 = 4;
                int i11 = 40;
                if (arrayList8.size() == 1) {
                    u1bVar.e(z1bVarArr[((Integer) arrayList8.get(0)).intValue()], 5, 0.0f);
                    u1bVar.d(false);
                    u1bVar.c(26.0f, -26.0f);
                    u1bVar.a(90);
                    u1bVar.d(true);
                    u1bVar.a(20);
                } else {
                    int[] iArr = {5, 0, 2, 3, 4};
                    z1b z1bVar5 = z1bVarArr[0];
                    if (z1bVar5 != null) {
                        TL_stars.StarGift starGift3 = z1bVar5.h;
                        if (starGift3 == null) {
                            starGift3 = null;
                        }
                        if (starGift3 != null) {
                            u1bVar.e(z1bVar5, iArr[0], 0.0f);
                            u1bVar.c(25.0f, -22.0f);
                            i2 = 1;
                            z1bVar = z1bVarArr[1];
                            if (z1bVar != null) {
                                TL_stars.StarGift starGift4 = z1bVar.h;
                                if (starGift4 == null) {
                                    starGift4 = null;
                                }
                                if (starGift4 != null) {
                                    if (i2 > 0) {
                                        u1bVar.a(42);
                                    }
                                    u1bVar.e(z1bVarArr[1], iArr[i2], 0.0f);
                                    u1bVar.c(25.0f, 31.0f);
                                    i2++;
                                }
                            }
                            z1bVar2 = z1bVarArr[2];
                            if (z1bVar2 != null) {
                                TL_stars.StarGift starGift5 = z1bVar2.h;
                                if (starGift5 == null) {
                                    starGift5 = null;
                                }
                                if (starGift5 != null) {
                                    if (i2 > 0) {
                                        u1bVar.a(42);
                                    }
                                    u1bVar.e(z1bVarArr[2], iArr[i2], 180.0f);
                                    u1bVar.c(-36.0f, -36.0f);
                                    i2++;
                                }
                            }
                            z1bVar3 = z1bVarArr[3];
                            if (z1bVar3 != null) {
                                TL_stars.StarGift starGift6 = z1bVar3.h;
                                if ((starGift6 != null ? starGift6 : null) != null) {
                                    if (i2 > 0) {
                                        u1bVar.a(42);
                                    }
                                    u1bVar.e(z1bVarArr[3], iArr[i2], 0.0f);
                                    u1bVar.c(-31.0f, 31.0f);
                                    i2++;
                                }
                            }
                            u1bVar.d(false);
                            u1bVar.a(40);
                            u1bVar.d(true);
                            u1bVar.a(40);
                            i10 = iArr[i2];
                            i11 = 80;
                        }
                    }
                    i2 = 0;
                    z1bVar = z1bVarArr[1];
                    if (z1bVar != null) {
                    }
                    z1bVar2 = z1bVarArr[2];
                    if (z1bVar2 != null) {
                    }
                    z1bVar3 = z1bVarArr[3];
                    if (z1bVar3 != null) {
                    }
                    u1bVar.d(false);
                    u1bVar.a(40);
                    u1bVar.d(true);
                    u1bVar.a(40);
                    i10 = iArr[i2];
                    i11 = 80;
                }
                int i12 = i11;
                t1b t1bVar = new t1b(1, 0.0f, 0.0f, 0, -1, 0.0f, null, new hz8(b2bVar, i10, starGift, (byte) 15));
                ArrayList arrayList9 = u1bVar.b;
                arrayList9.add(t1bVar);
                arrayList9.add(new t1b(4, 0.0f, 0.0f, i12, i10, -90.0f, null, null));
                u1bVar.d = new p0b((Object) b2bVar, (Object) starGift, (Object) arrayList7, (Object) runnable, (byte) 1);
                u1bVar.e = false;
                u1bVar.c = 0;
                u1bVar.l = false;
                int size5 = arrayList9.size();
                while (true) {
                    v1b v1bVar = u1bVar.a;
                    if (i3 >= size5) {
                        v1bVar.I = u1bVar;
                        u1bVar.b();
                        break;
                    } else {
                        Object obj6 = arrayList9.get(i3);
                        i3++;
                        t1b t1bVar2 = (t1b) obj6;
                        int i13 = t1bVar2.e;
                        if (i13 >= 0 && i13 < 6) {
                            float f = t1bVar2.f;
                            if (f != 0.0f) {
                                v1bVar.E[i13] = f;
                            }
                        }
                    }
                }
                break;
            case 13:
                ((t7b) obj4).R0((ggc) obj3, (Boolean) obj, (String) obj2);
                break;
            case 14:
                i7b i7bVar = (i7b) obj4;
                ggc ggcVar = (ggc) obj3;
                Boolean bool = (Boolean) obj;
                String str = (String) obj2;
                if (i7bVar.getContext() != null) {
                    if (bool.booleanValue()) {
                        new m41((FrameLayout) i7bVar.b, i7bVar.H0).I(R.raw.stars_topup, jh6.M0(2131744735, null), am.V2(jh6.G((int) ggcVar.C, "StarsAcquiredInfo", new Object[0]))).j();
                        i7bVar.R1.c(true);
                        o5b.v(i7bVar.a, false).Q(true);
                        break;
                    } else if (str != null) {
                        new m41((FrameLayout) i7bVar.b, i7bVar.H0).Q(R.raw.error, 36, jh6.a0(null, null, 2131743452, str)).j();
                        break;
                    }
                }
                break;
            case 15:
                j7b j7bVar = (j7b) obj4;
                ggc ggcVar2 = (ggc) obj3;
                Boolean bool2 = (Boolean) obj;
                String str2 = (String) obj2;
                if (j7bVar.getContext() != null) {
                    j7bVar.dismiss();
                    o5b.v(j7bVar.a, false).Q(true);
                    e S = LaunchActivity.S();
                    if (S != null) {
                        if (bool2.booleanValue()) {
                            m41.b0(S).I(R.raw.stars_topup, jh6.M0(2131744735, null), am.V2(jh6.G((int) ggcVar2.C, "StarsAcquiredInfo", new Object[0]))).j();
                            LaunchActivity launchActivity = LaunchActivity.I1;
                            if (launchActivity != null) {
                                launchActivity.w0.c(true);
                                break;
                            }
                        } else if (str2 != null) {
                            m41.b0(S).Q(R.raw.error, 36, jh6.a0(null, null, 2131743452, str2)).j();
                            break;
                        }
                    }
                }
                break;
            case 16:
                xbc xbcVar = (xbc) obj4;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj3;
                TLRPC.TL_textWithEntities tL_textWithEntities2 = (TLRPC.TL_textWithEntities) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                hbc hbcVar = xbcVar.u1;
                wbc wbcVar = xbcVar.D1;
                xbcVar.h1 = null;
                if (tL_error4 == null || !"TRANSLATIONS_DISABLED_ALT".equalsIgnoreCase(tL_error4.text)) {
                    if (tL_textWithEntities2 != null) {
                        xbcVar.K1 = false;
                        TLRPC.TL_textWithEntities H0 = xbc.H0(tL_textWithEntities, tL_textWithEntities2);
                        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(H0.text);
                        ca7.b(valueOf, H0.entities, false, true, false, false, 0);
                        xbcVar.v1.setText(xbcVar.I0(valueOf));
                        wbcVar.D(hbcVar);
                        break;
                    } else if (xbcVar.K1) {
                        xbcVar.dismiss();
                        ru7.e().k(ru7.U4, 1, jh6.M0(2131743520, null));
                        break;
                    } else {
                        gwb.x(null, 2131743520, new m41((FrameLayout) xbcVar.b, xbcVar.H0), null);
                        sbc sbcVar = xbcVar.s1.e;
                        String str3 = xbcVar.r1;
                        xbcVar.q1 = str3;
                        sbcVar.setText(xbc.F0(str3, null, null, false));
                        wbcVar.D(hbcVar);
                        break;
                    }
                } else {
                    xbcVar.P0();
                    break;
                }
                break;
            case 17:
                r71 r71Var = (r71) obj3;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                zgc zgcVar = ((ygc) obj4).i;
                if (!(((TLRPC.Bool) obj) instanceof TLRPC.TL_boolTrue) || tL_error5 != null) {
                    zgcVar.getClass();
                    z = false;
                }
                r71Var.a(Boolean.valueOf(z));
                zgcVar.getClass();
                break;
            case 18:
                ArrayList arrayList10 = (ArrayList) obj3;
                Vector vector = (Vector) obj;
                int i14 = ((njc) obj4).a.a;
                if (vector != null) {
                    ArrayList arrayList11 = new ArrayList();
                    ArrayList arrayList12 = new ArrayList();
                    for (int i15 = 0; i15 < vector.objects.size(); i15++) {
                        if (((Long) arrayList10.get(i15)).longValue() > 0) {
                            TLRPC.User X1 = li7.s1(i14).X1((Long) arrayList10.get(i15));
                            if (X1 != null) {
                                TLRPC.TL_recentStory tL_recentStory = (TLRPC.TL_recentStory) vector.objects.get(i15);
                                X1.stories_max_id = tL_recentStory;
                                int i16 = X1.flags2;
                                if (tL_recentStory != null) {
                                    X1.flags2 = i16 | 32;
                                } else {
                                    X1.flags2 = i16 & (-33);
                                }
                                arrayList11.add(X1);
                            }
                        } else {
                            TLRPC.Chat M0 = li7.s1(i14).M0((Long) arrayList10.get(i15));
                            if (M0 != null) {
                                TLRPC.TL_recentStory tL_recentStory2 = (TLRPC.TL_recentStory) vector.objects.get(i15);
                                M0.stories_max_id = tL_recentStory2;
                                int i17 = M0.flags2;
                                if (tL_recentStory2 != null) {
                                    M0.flags2 = i17 | 16;
                                } else {
                                    M0.flags2 = i17 & (-17);
                                }
                                arrayList12.add(M0);
                            }
                        }
                    }
                    zk7.a0(i14).o1(arrayList11, arrayList12, true, true);
                    ru7.f(i14).k(2, 0);
                    break;
                }
                break;
            case 19:
                ((t1d) obj4).h0((xkc) obj3, (g85) obj, (String) obj2);
                break;
            case 20:
                x2d x2dVar = (x2d) obj4;
                xs7 xs7Var = (xs7) obj3;
                TL_wallet.walletUserAddress walletuseraddress = (TL_wallet.walletUserAddress) obj;
                if (((String) obj2) != null) {
                    x2dVar.a0.setLoading(false);
                    break;
                } else {
                    xs7Var.a(walletuseraddress != null ? walletuseraddress.address : null);
                    break;
                }
            default:
                w6d w6dVar = (w6d) obj4;
                String str4 = (String) obj3;
                TL_account.webPagePreview webpagepreview = (TL_account.webPagePreview) obj;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj2;
                int i18 = w6dVar.a;
                if (webpagepreview != null) {
                    li7.s1(i18).k4(webpagepreview.users, false);
                    li7.s1(i18).d4(webpagepreview.chats, false);
                    TLRPC.MessageMedia messageMedia = webpagepreview.media;
                    if (messageMedia != null) {
                        r12 = messageMedia.webpage;
                    }
                }
                w6dVar.b.put(str4, r12);
                ArrayList arrayList13 = (ArrayList) w6dVar.c.remove(str4);
                if (arrayList13 != null) {
                    int size6 = arrayList13.size();
                    while (i3 < size6) {
                        Object obj7 = arrayList13.get(i3);
                        i3++;
                        ((qkc) obj7).a(r12, tL_error6);
                    }
                    break;
                }
                break;
        }
    }
}
