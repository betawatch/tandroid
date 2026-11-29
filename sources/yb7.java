// default package

import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_communities;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yb7 implements kfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ yb7(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:163:0x036c  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x038a  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x03ab  */
    @Override // kfc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        int i;
        ArrayList<TLRPC.Chat> arrayList;
        TLRPC.EmojiStatus emojiStatus;
        int i2;
        pwa pwaVar;
        pwa pwaVar2;
        pwa pwaVar3;
        byte b = this.a;
        boolean z = true;
        int i3 = 0;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                ye7 ye7Var = (ye7) obj4;
                kfc kfcVar = (kfc) obj3;
                TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (messages_chats != null) {
                    ArrayList arrayList2 = new ArrayList(messages_chats.chats.size());
                    ye7Var.d4(messages_chats.chats, true);
                    ArrayList<TLRPC.Chat> arrayList3 = messages_chats.chats;
                    int size = arrayList3.size();
                    while (i3 < size) {
                        TLRPC.Chat chat = arrayList3.get(i3);
                        i3++;
                        TLRPC.Chat chat2 = chat;
                        if (chat2.creator && !de2.p0(chat2) && !de2.Y(chat2)) {
                            arrayList2.add(chat2);
                        }
                    }
                    kfcVar.a(arrayList2, null);
                    break;
                } else {
                    kfcVar.a(null, tL_error);
                    break;
                }
                break;
            case 1:
                ye7 ye7Var2 = (ye7) obj4;
                up2 up2Var = (up2) obj3;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                byte b2 = 10;
                if (updates != null) {
                    ArrayList<TLRPC.Update> arrayList4 = updates.updates;
                    int size2 = arrayList4.size();
                    int i4 = 0;
                    while (true) {
                        if (i4 < size2) {
                            TLRPC.Update update = arrayList4.get(i4);
                            i4++;
                            TLRPC.Update update2 = update;
                            if (update2 instanceof TL_update.TL_updateNewMessage) {
                                TLRPC.MessageAction messageAction = ((TL_update.TL_updateNewMessage) update2).message.action;
                                if (messageAction instanceof TLRPC.TL_messageActionNoForwardsRequest) {
                                    i = 2;
                                } else if (messageAction instanceof TLRPC.TL_messageActionNoForwardsToggle) {
                                    i = 1;
                                }
                            }
                        } else {
                            i = 0;
                        }
                    }
                    ye7Var2.Z3(updates, false);
                    hm.c3(new vc4(ye7Var2, up2Var, i, b2));
                    break;
                } else if (up2Var != null) {
                    hm.c3(new sa7(up2Var, tL_error2, b2));
                    break;
                }
                break;
            case 2:
                ye7 ye7Var3 = (ye7) obj4;
                zf2 zf2Var = (zf2) obj3;
                TLRPC.messages_Chats messages_chats2 = (TLRPC.messages_Chats) obj;
                if (messages_chats2 != null) {
                    ye7Var3.d4(messages_chats2.chats, false);
                    arrayList = messages_chats2.chats;
                    ye7Var3.H4 = arrayList;
                } else {
                    arrayList = null;
                }
                zf2Var.a(arrayList);
                break;
            case 3:
                ye7 ye7Var4 = (ye7) obj4;
                iq2 iq2Var = (iq2) obj3;
                TL_communities.PeerLinkRequests peerLinkRequests = (TL_communities.PeerLinkRequests) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (peerLinkRequests != null) {
                    ye7Var4.d4(peerLinkRequests.chats, false);
                    ye7Var4.k4(peerLinkRequests.users, false);
                    ArrayList<TL_communities.CommunityPeerRequest> arrayList5 = peerLinkRequests.requests;
                    int size3 = arrayList5.size();
                    int i5 = 0;
                    while (i5 < size3) {
                        TL_communities.CommunityPeerRequest communityPeerRequest = arrayList5.get(i5);
                        i5++;
                        long j = -fh3.n(communityPeerRequest.peer);
                        if (ye7Var4.O0(j) == null) {
                            ye7Var4.f3(0, j, true);
                        }
                    }
                    iq2Var.a(peerLinkRequests, null);
                    break;
                } else {
                    iq2Var.a(null, tL_error3);
                    break;
                }
            case 4:
                ye7 ye7Var5 = (ye7) obj4;
                of3 of3Var = (of3) obj3;
                TL_communities.ParticipantJoinedChats participantJoinedChats = (TL_communities.ParticipantJoinedChats) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                if (participantJoinedChats != null) {
                    ye7Var5.d4(participantJoinedChats.chats, false);
                    ye7Var5.k4(participantJoinedChats.users, false);
                    ArrayList<Long> arrayList6 = participantJoinedChats.creator_chat_ids;
                    int size4 = arrayList6.size();
                    int i6 = 0;
                    while (i6 < size4) {
                        Long l = arrayList6.get(i6);
                        i6++;
                        long longValue = l.longValue();
                        if (ye7Var5.O0(longValue) == null) {
                            ye7Var5.f3(0, longValue, true);
                        }
                    }
                }
                of3Var.a(participantJoinedChats, tL_error4);
                break;
            case 5:
                ((boolean[]) obj4)[0] = true;
                ((my0) obj3).dismiss();
                break;
            case 6:
                mz7 mz7Var = (mz7) obj4;
                m54 m54Var = (m54) obj3;
                ((sf6) m54Var).r(mz7Var.v1, (TLRPC.MessageMedia) obj, (TL_stories.MediaArea) obj2);
                mz7Var.a0(m54Var);
                break;
            case 7:
                kfc kfcVar2 = (kfc) obj3;
                TL_account.Passkey passkey = (TL_account.Passkey) obj;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                ((ie) obj4).dismiss();
                if (tL_error5 != null) {
                    kfcVar2.a(null, tL_error5.text);
                    break;
                } else {
                    kfcVar2.a(passkey, null);
                    break;
                }
            case 8:
                ((l11) obj4).b();
                ((m58) obj3).a((Boolean) obj);
                break;
            case 9:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj4;
                kn8 kn8Var = (kn8) obj3;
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
                kn8Var.b(l2 != null ? l2.longValue() : 0L, true);
                break;
            case 10:
                tw8 tw8Var = (tw8) obj4;
                ArrayList arrayList7 = (ArrayList) obj;
                ArrayList arrayList8 = ((vza) obj3).l;
                int size5 = arrayList8.size();
                int i7 = 0;
                while (i7 < size5) {
                    Object obj5 = arrayList8.get(i7);
                    i7++;
                    TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj5;
                    if (savedStarGift.pinned_to_top) {
                        int i8 = u58.b;
                        ebc K = ebc.K(u58.class);
                        K.H = savedStarGift;
                        K.L(tw8Var.l1 == savedStarGift.gift.id);
                        K.v = 1;
                        arrayList7.add(K);
                    }
                }
                break;
            case 11:
                fu5 fu5Var = (fu5) obj3;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                hm.r((naa) obj4);
                if (wallettransaction != null) {
                    long j2 = wallettransaction.fee;
                    if (j2 > 0) {
                        r9 = j2;
                    }
                }
                fu5Var.a(Long.valueOf(r9));
                break;
            case 12:
                TextView textView = (TextView) obj4;
                long[] jArr = (long[]) obj3;
                TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) obj;
                if (wallettransaction2 != null) {
                    long j3 = wallettransaction2.fee;
                    if (j3 > 0) {
                        jArr[0] = j3;
                        textView.setText(nd6.V(null, null, 2131742690, c.w(j3, false)));
                        break;
                    }
                }
                textView.setVisibility(8);
                break;
            case 13:
                rwa rwaVar = (rwa) obj4;
                ArrayList arrayList9 = (ArrayList) obj3;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                Runnable runnable = (Runnable) obj2;
                pwa[] pwaVarArr = rwaVar.n;
                ei5 ei5Var = rwaVar.U;
                if (ei5Var != null) {
                    ei5Var.f(true);
                    rwaVar.U = null;
                }
                rwaVar.j0 = true;
                rwaVar.k0 = starGift == null;
                rwaVar.l0 = runnable;
                kwa kwaVar = new kwa(rwaVar.h);
                ArrayList arrayList10 = new ArrayList();
                for (int i9 = 0; i9 < pwaVarArr.length; i9++) {
                    pwa pwaVar4 = pwaVarArr[i9];
                    if (pwaVar4 != null) {
                        TL_stars.StarGift starGift2 = pwaVar4.h;
                        if (starGift2 == null) {
                            starGift2 = null;
                        }
                        if (starGift2 != null) {
                            arrayList10.add(Integer.valueOf(i9));
                        }
                    }
                }
                int i10 = 4;
                int i11 = 40;
                if (arrayList10.size() == 1) {
                    kwaVar.e(pwaVarArr[((Integer) arrayList10.get(0)).intValue()], 5, 0.0f);
                    kwaVar.d(false);
                    kwaVar.c(26.0f, -26.0f);
                    kwaVar.a(90);
                    kwaVar.d(true);
                    kwaVar.a(20);
                } else {
                    int[] iArr = {5, 0, 2, 3, 4};
                    pwa pwaVar5 = pwaVarArr[0];
                    if (pwaVar5 != null) {
                        TL_stars.StarGift starGift3 = pwaVar5.h;
                        if (starGift3 == null) {
                            starGift3 = null;
                        }
                        if (starGift3 != null) {
                            kwaVar.e(pwaVar5, iArr[0], 0.0f);
                            kwaVar.c(25.0f, -22.0f);
                            i2 = 1;
                            pwaVar = pwaVarArr[1];
                            if (pwaVar != null) {
                                TL_stars.StarGift starGift4 = pwaVar.h;
                                if (starGift4 == null) {
                                    starGift4 = null;
                                }
                                if (starGift4 != null) {
                                    if (i2 > 0) {
                                        kwaVar.a(42);
                                    }
                                    kwaVar.e(pwaVarArr[1], iArr[i2], 0.0f);
                                    kwaVar.c(25.0f, 31.0f);
                                    i2++;
                                }
                            }
                            pwaVar2 = pwaVarArr[2];
                            if (pwaVar2 != null) {
                                TL_stars.StarGift starGift5 = pwaVar2.h;
                                if (starGift5 == null) {
                                    starGift5 = null;
                                }
                                if (starGift5 != null) {
                                    if (i2 > 0) {
                                        kwaVar.a(42);
                                    }
                                    kwaVar.e(pwaVarArr[2], iArr[i2], 180.0f);
                                    kwaVar.c(-36.0f, -36.0f);
                                    i2++;
                                }
                            }
                            pwaVar3 = pwaVarArr[3];
                            if (pwaVar3 != null) {
                                TL_stars.StarGift starGift6 = pwaVar3.h;
                                if ((starGift6 != null ? starGift6 : null) != null) {
                                    if (i2 > 0) {
                                        kwaVar.a(42);
                                    }
                                    kwaVar.e(pwaVarArr[3], iArr[i2], 0.0f);
                                    kwaVar.c(-31.0f, 31.0f);
                                    i2++;
                                }
                            }
                            kwaVar.d(false);
                            kwaVar.a(40);
                            kwaVar.d(true);
                            kwaVar.a(40);
                            i10 = iArr[i2];
                            i11 = 80;
                        }
                    }
                    i2 = 0;
                    pwaVar = pwaVarArr[1];
                    if (pwaVar != null) {
                    }
                    pwaVar2 = pwaVarArr[2];
                    if (pwaVar2 != null) {
                    }
                    pwaVar3 = pwaVarArr[3];
                    if (pwaVar3 != null) {
                    }
                    kwaVar.d(false);
                    kwaVar.a(40);
                    kwaVar.d(true);
                    kwaVar.a(40);
                    i10 = iArr[i2];
                    i11 = 80;
                }
                int i12 = i11;
                jwa jwaVar = new jwa(1, 0.0f, 0.0f, 0, -1, 0.0f, null, new p59(rwaVar, i10, starGift, (byte) 12));
                ArrayList arrayList11 = kwaVar.b;
                arrayList11.add(jwaVar);
                arrayList11.add(new jwa(4, 0.0f, 0.0f, i12, i10, -90.0f, null, null));
                kwaVar.d = new gwa((Object) rwaVar, (Object) starGift, (Object) arrayList9, (Object) runnable, (byte) 0);
                kwaVar.e = false;
                kwaVar.c = 0;
                kwaVar.l = false;
                int size6 = arrayList11.size();
                while (true) {
                    lwa lwaVar = kwaVar.a;
                    if (i3 >= size6) {
                        lwaVar.I = kwaVar;
                        kwaVar.b();
                        break;
                    } else {
                        Object obj6 = arrayList11.get(i3);
                        i3++;
                        jwa jwaVar2 = (jwa) obj6;
                        int i13 = jwaVar2.e;
                        if (i13 >= 0 && i13 < 6) {
                            float f = jwaVar2.f;
                            if (f != 0.0f) {
                                lwaVar.E[i13] = f;
                            }
                        }
                    }
                }
                break;
            case 14:
                ((h2b) obj4).Q0((ebc) obj3, (Boolean) obj, (String) obj2);
                break;
            case 15:
                x1b x1bVar = (x1b) obj4;
                ebc ebcVar = (ebc) obj3;
                Boolean bool = (Boolean) obj;
                String str = (String) obj2;
                if (x1bVar.getContext() != null) {
                    if (bool.booleanValue()) {
                        new d41((FrameLayout) x1bVar.b, x1bVar.J0).I(R.raw.stars_topup, nd6.M0(2131744784, null), hm.S2(nd6.G((int) ebcVar.C, "StarsAcquiredInfo", new Object[0]))).j();
                        x1bVar.V1.c(true);
                        e0b.v(x1bVar.a, false).Q(true);
                        break;
                    } else if (str != null) {
                        new d41((FrameLayout) x1bVar.b, x1bVar.J0).Q(R.raw.error, 36, nd6.a0(null, null, 2131743501, str)).j();
                        break;
                    }
                }
                break;
            case 16:
                y1b y1bVar = (y1b) obj4;
                ebc ebcVar2 = (ebc) obj3;
                Boolean bool2 = (Boolean) obj;
                String str2 = (String) obj2;
                if (y1bVar.getContext() != null) {
                    y1bVar.dismiss();
                    e0b.v(y1bVar.a, false).Q(true);
                    e S = LaunchActivity.S();
                    if (S != null) {
                        if (bool2.booleanValue()) {
                            d41.b0(S).I(R.raw.stars_topup, nd6.M0(2131744784, null), hm.S2(nd6.G((int) ebcVar2.C, "StarsAcquiredInfo", new Object[0]))).j();
                            LaunchActivity launchActivity = LaunchActivity.H1;
                            if (launchActivity != null) {
                                launchActivity.w0.c(true);
                                break;
                            }
                        } else if (str2 != null) {
                            d41.b0(S).Q(R.raw.error, 36, nd6.a0(null, null, 2131743501, str2)).j();
                            break;
                        }
                    }
                }
                break;
            case 17:
                s6c s6cVar = (s6c) obj4;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj3;
                TLRPC.TL_textWithEntities tL_textWithEntities2 = (TLRPC.TL_textWithEntities) obj;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj2;
                c6c c6cVar = s6cVar.y1;
                r6c r6cVar = s6cVar.H1;
                s6cVar.l1 = null;
                if (tL_error6 == null || !"TRANSLATIONS_DISABLED_ALT".equalsIgnoreCase(tL_error6.text)) {
                    if (tL_textWithEntities2 != null) {
                        s6cVar.O1 = false;
                        TLRPC.TL_textWithEntities M0 = s6c.M0(tL_textWithEntities, tL_textWithEntities2);
                        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(M0.text);
                        s67.b(valueOf, M0.entities, false, true, false, false, 0);
                        s6cVar.z1.setText(s6cVar.N0(valueOf));
                        r6cVar.D(c6cVar);
                        break;
                    } else if (s6cVar.O1) {
                        s6cVar.dismiss();
                        op7.e().k(op7.S4, 1, nd6.M0(2131743569, null));
                        break;
                    } else {
                        yqb.x(null, 2131743569, new d41((FrameLayout) s6cVar.b, s6cVar.J0), null);
                        n6c n6cVar = s6cVar.w1.e;
                        String str3 = s6cVar.v1;
                        s6cVar.u1 = str3;
                        n6cVar.setText(s6c.K0(str3, null, null));
                        r6cVar.D(c6cVar);
                        break;
                    }
                } else {
                    s6cVar.U0();
                    break;
                }
            case 18:
                i71 i71Var = (i71) obj3;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) obj2;
                xbc xbcVar = ((wbc) obj4).i;
                if (!(((TLRPC.Bool) obj) instanceof TLRPC.TL_boolTrue) || tL_error7 != null) {
                    xbcVar.getClass();
                    z = false;
                }
                i71Var.a(Boolean.valueOf(z));
                xbcVar.getClass();
                break;
            case 19:
                ArrayList arrayList12 = (ArrayList) obj3;
                Vector vector = (Vector) obj;
                int i14 = ((jec) obj4).a.a;
                if (vector != null) {
                    ArrayList arrayList13 = new ArrayList();
                    ArrayList arrayList14 = new ArrayList();
                    for (int i15 = 0; i15 < vector.objects.size(); i15++) {
                        if (((Long) arrayList12.get(i15)).longValue() > 0) {
                            TLRPC.User Y1 = ye7.t1(i14).Y1((Long) arrayList12.get(i15));
                            if (Y1 != null) {
                                TLRPC.TL_recentStory tL_recentStory = (TLRPC.TL_recentStory) vector.objects.get(i15);
                                Y1.stories_max_id = tL_recentStory;
                                int i16 = Y1.flags2;
                                if (tL_recentStory != null) {
                                    Y1.flags2 = i16 | 32;
                                } else {
                                    Y1.flags2 = i16 & (-33);
                                }
                                arrayList13.add(Y1);
                            }
                        } else {
                            TLRPC.Chat N0 = ye7.t1(i14).N0((Long) arrayList12.get(i15));
                            if (N0 != null) {
                                TLRPC.TL_recentStory tL_recentStory2 = (TLRPC.TL_recentStory) vector.objects.get(i15);
                                N0.stories_max_id = tL_recentStory2;
                                int i17 = N0.flags2;
                                if (tL_recentStory2 != null) {
                                    N0.flags2 = i17 | 16;
                                } else {
                                    N0.flags2 = i17 & (-17);
                                }
                                arrayList14.add(N0);
                            }
                        }
                    }
                    nh7.a0(i14).n1(arrayList13, arrayList14, true, true);
                    op7.f(i14).k(2, 0);
                    break;
                }
                break;
            case 20:
                ((mwc) obj4).g0((rfc) obj3, (v45) obj, (String) obj2);
                break;
            case 21:
                rxc rxcVar = (rxc) obj4;
                e88 e88Var = (e88) obj3;
                TL_wallet.walletUserAddress walletuseraddress = (TL_wallet.walletUserAddress) obj;
                if (((String) obj2) != null) {
                    rxcVar.a0.setLoading(false);
                    break;
                } else {
                    e88Var.a(walletuseraddress != null ? walletuseraddress.address : null);
                    break;
                }
            default:
                f1d f1dVar = (f1d) obj4;
                String str4 = (String) obj3;
                TL_account.webPagePreview webpagepreview = (TL_account.webPagePreview) obj;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) obj2;
                int i18 = f1dVar.a;
                if (webpagepreview != null) {
                    ye7.t1(i18).k4(webpagepreview.users, false);
                    ye7.t1(i18).d4(webpagepreview.chats, false);
                    TLRPC.MessageMedia messageMedia = webpagepreview.media;
                    if (messageMedia != null) {
                        r11 = messageMedia.webpage;
                    }
                }
                f1dVar.b.put(str4, r11);
                ArrayList arrayList15 = (ArrayList) f1dVar.c.remove(str4);
                if (arrayList15 != null) {
                    int size7 = arrayList15.size();
                    while (i3 < size7) {
                        Object obj7 = arrayList15.get(i3);
                        i3++;
                        ((kfc) obj7).a(r11, tL_error8);
                    }
                    break;
                }
                break;
        }
    }
}
