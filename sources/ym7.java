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
import org.telegram.tgnet.tl.TL_update;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class ym7 implements vwc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ym7(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:195:0x0465, code lost:
    
        if (r0 <= 0) goto L163;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:163:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x038d  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x03ae  */
    @Override // vwc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        int i;
        ArrayList<TLRPC.Chat> arrayList;
        int i2;
        TLRPC.EmojiStatus emojiStatus;
        long j;
        int i3;
        kcb kcbVar;
        kcb kcbVar2;
        kcb kcbVar3;
        byte b = this.a;
        byte b2 = 10;
        b2 = 10;
        byte b3 = 20;
        boolean z = true;
        int i4 = 0;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                cq7 cq7Var = (cq7) obj4;
                gt2 gt2Var = (gt2) obj3;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (updates != null) {
                    ArrayList<TLRPC.Update> arrayList2 = updates.updates;
                    int size = arrayList2.size();
                    int i5 = 0;
                    while (true) {
                        if (i5 < size) {
                            TLRPC.Update update = arrayList2.get(i5);
                            i5++;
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
                    cq7Var.e4(updates, false);
                    cn.g3(new hk4(cq7Var, gt2Var, i, b2));
                    break;
                } else if (gt2Var != null) {
                    cn.g3(new td7(gt2Var, tL_error, b3));
                    break;
                }
                break;
            case 1:
                cq7 cq7Var2 = (cq7) obj4;
                fj2 fj2Var = (fj2) obj3;
                TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) obj;
                if (messages_chats != null) {
                    cq7Var2.i4(messages_chats.chats, false);
                    arrayList = messages_chats.chats;
                    cq7Var2.O4 = arrayList;
                } else {
                    arrayList = null;
                }
                fj2Var.a(arrayList);
                break;
            case 2:
                cq7 cq7Var3 = (cq7) obj4;
                tt2 tt2Var = (tt2) obj3;
                TL_communities.PeerLinkRequests peerLinkRequests = (TL_communities.PeerLinkRequests) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (peerLinkRequests != null) {
                    cq7Var3.i4(peerLinkRequests.chats, false);
                    cq7Var3.p4(peerLinkRequests.users, false);
                    ArrayList<TL_communities.CommunityPeerRequest> arrayList3 = peerLinkRequests.requests;
                    int size2 = arrayList3.size();
                    int i6 = 0;
                    while (i6 < size2) {
                        TL_communities.CommunityPeerRequest communityPeerRequest = arrayList3.get(i6);
                        i6++;
                        long j2 = -im3.n(communityPeerRequest.peer);
                        if (cq7Var3.P0(j2) == null) {
                            cq7Var3.j3(0, j2, true);
                        }
                    }
                    tt2Var.a(peerLinkRequests, null);
                    break;
                } else {
                    tt2Var.a(null, tL_error2);
                    break;
                }
            case 3:
                cq7 cq7Var4 = (cq7) obj4;
                rk3 rk3Var = (rk3) obj3;
                TL_communities.ParticipantJoinedChats participantJoinedChats = (TL_communities.ParticipantJoinedChats) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (participantJoinedChats != null) {
                    cq7Var4.i4(participantJoinedChats.chats, false);
                    cq7Var4.p4(participantJoinedChats.users, false);
                    ArrayList<Long> arrayList4 = participantJoinedChats.creator_chat_ids;
                    int size3 = arrayList4.size();
                    int i7 = 0;
                    while (i7 < size3) {
                        Long l = arrayList4.get(i7);
                        i7++;
                        long longValue = l.longValue();
                        if (cq7Var4.P0(longValue) == null) {
                            cq7Var4.j3(0, longValue, true);
                        }
                    }
                }
                rk3Var.a(participantJoinedChats, tL_error3);
                break;
            case 4:
                q08 q08Var = (q08) obj4;
                nz7 nz7Var = (nz7) obj3;
                TLRPC.messages_SponsoredMessages messages_sponsoredmessages = (TLRPC.messages_SponsoredMessages) obj;
                int i8 = q08Var.a;
                q08Var.g = false;
                if (!(messages_sponsoredmessages instanceof TLRPC.TL_messages_sponsoredMessages) || messages_sponsoredmessages.messages.isEmpty()) {
                    q08Var.h = true;
                    break;
                } else {
                    cq7.w1(i8).p4(messages_sponsoredmessages.users, false);
                    cq7.w1(i8).i4(messages_sponsoredmessages.chats, false);
                    if (TLObject.hasFlag(messages_sponsoredmessages.flags, 1) && (i2 = messages_sponsoredmessages.posts_between) > 0) {
                        b2 = i2;
                    }
                    q08Var.f = b2;
                    if (!q08Var.i) {
                        q08Var.i = true;
                        int i9 = b2;
                        if (TLObject.hasFlag(messages_sponsoredmessages.flags, 8)) {
                            i9 = messages_sponsoredmessages.first_after_posts;
                        }
                        q08Var.e = Math.max(1, i9);
                    }
                    ArrayList<TLRPC.TL_sponsoredMessage> arrayList5 = messages_sponsoredmessages.messages;
                    int size4 = arrayList5.size();
                    while (i4 < size4) {
                        TLRPC.TL_sponsoredMessage tL_sponsoredMessage = arrayList5.get(i4);
                        i4++;
                        TLRPC.TL_sponsoredMessage tL_sponsoredMessage2 = tL_sponsoredMessage;
                        if (tL_sponsoredMessage2 != null) {
                            q08Var.c.add(new p08(tL_sponsoredMessage2));
                        }
                    }
                    nz7Var.run();
                    break;
                }
            case 5:
                ((boolean[]) obj4)[0] = true;
                ((h01) obj3).dismiss();
                break;
            case 6:
                s68 s68Var = (s68) obj4;
                e eVar = (e) obj3;
                TLRPC.Updates updates2 = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                if (updates2 != null) {
                    cq7.w1(s68Var.c).e4(updates2, false);
                }
                if (tL_error4 != null) {
                    cn.g3(new t18(eVar, tL_error4, (byte) 11));
                    break;
                }
                break;
            case 7:
                xc8 xc8Var = (xc8) obj4;
                hb4 hb4Var = (hb4) obj3;
                ((ar6) hb4Var).r(xc8Var.l1, (TLRPC.MessageMedia) obj, (TL_stories.MediaArea) obj2);
                xc8Var.U(hb4Var);
                break;
            case 8:
                vwc vwcVar = (vwc) obj3;
                TL_account.Passkey passkey = (TL_account.Passkey) obj;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                ((ef) obj4).dismiss();
                if (tL_error5 != null) {
                    vwcVar.a(null, tL_error5.text);
                    break;
                } else {
                    vwcVar.a(passkey, null);
                    break;
                }
            case 9:
                ((j31) obj4).b();
                ((zi8) obj3).a((Boolean) obj);
                break;
            case 10:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj4;
                b19 b19Var = (b19) obj3;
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
                premiumPreviewFragment.getMessagesController().B5(emojiStatus, null);
                b19Var.b(l2 == null ? 0L : l2.longValue(), true);
                break;
            case 11:
                sa9 sa9Var = (sa9) obj4;
                ArrayList arrayList6 = (ArrayList) obj;
                ArrayList arrayList7 = ((qfb) obj3).l;
                int size5 = arrayList7.size();
                int i10 = 0;
                while (i10 < size5) {
                    Object obj5 = arrayList7.get(i10);
                    i10++;
                    TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj5;
                    if (savedStarGift.pinned_to_top) {
                        int i11 = hj8.b;
                        yrc M = yrc.M(hj8.class);
                        M.H = savedStarGift;
                        M.N(sa9Var.k1 == savedStarGift.gift.id);
                        M.v = 1;
                        arrayList6.add(M);
                    }
                }
                break;
            case 12:
                TextView textView = (TextView) obj4;
                long[] jArr = (long[]) obj3;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                if (wallettransaction != null) {
                    long j3 = wallettransaction.fee;
                    if (j3 > 0) {
                        jArr[0] = j3;
                        textView.setText(uo6.V(null, null, 2131742514, c.y(j3, false)));
                        break;
                    }
                }
                textView.setVisibility(8);
                break;
            case 13:
                g56 g56Var = (g56) obj3;
                TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) obj;
                cn.r((yka) obj4);
                if (wallettransaction2 != null) {
                    j = wallettransaction2.fee;
                    break;
                }
                j = 0;
                g56Var.a(Long.valueOf(j));
                break;
            case 14:
                mcb mcbVar = (mcb) obj4;
                ArrayList arrayList8 = (ArrayList) obj3;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                Runnable runnable = (Runnable) obj2;
                kcb[] kcbVarArr = mcbVar.n;
                ss5 ss5Var = mcbVar.a0;
                if (ss5Var != null) {
                    ss5Var.f(true);
                    mcbVar.a0 = null;
                }
                mcbVar.n0 = true;
                mcbVar.o0 = starGift == null;
                mcbVar.p0 = runnable;
                fcb fcbVar = new fcb(mcbVar.h);
                ArrayList arrayList9 = new ArrayList();
                for (int i12 = 0; i12 < kcbVarArr.length; i12++) {
                    kcb kcbVar4 = kcbVarArr[i12];
                    if (kcbVar4 != null) {
                        TL_stars.StarGift starGift2 = kcbVar4.r;
                        if (starGift2 == null) {
                            starGift2 = null;
                        }
                        if (starGift2 != null) {
                            arrayList9.add(Integer.valueOf(i12));
                        }
                    }
                }
                int i13 = 4;
                int i14 = 40;
                if (arrayList9.size() == 1) {
                    fcbVar.e(kcbVarArr[((Integer) arrayList9.get(0)).intValue()], 5, 0.0f);
                    fcbVar.d(false);
                    fcbVar.c(26.0f, -26.0f);
                    fcbVar.a(90);
                    fcbVar.d(true);
                    fcbVar.a(20);
                } else {
                    int[] iArr = {5, 0, 2, 3, 4};
                    kcb kcbVar5 = kcbVarArr[0];
                    if (kcbVar5 != null) {
                        TL_stars.StarGift starGift3 = kcbVar5.r;
                        if (starGift3 == null) {
                            starGift3 = null;
                        }
                        if (starGift3 != null) {
                            fcbVar.e(kcbVar5, iArr[0], 0.0f);
                            fcbVar.c(25.0f, -22.0f);
                            i3 = 1;
                            kcbVar = kcbVarArr[1];
                            if (kcbVar != null) {
                                TL_stars.StarGift starGift4 = kcbVar.r;
                                if (starGift4 == null) {
                                    starGift4 = null;
                                }
                                if (starGift4 != null) {
                                    if (i3 > 0) {
                                        fcbVar.a(42);
                                    }
                                    fcbVar.e(kcbVarArr[1], iArr[i3], 0.0f);
                                    fcbVar.c(25.0f, 31.0f);
                                    i3++;
                                }
                            }
                            kcbVar2 = kcbVarArr[2];
                            if (kcbVar2 != null) {
                                TL_stars.StarGift starGift5 = kcbVar2.r;
                                if (starGift5 == null) {
                                    starGift5 = null;
                                }
                                if (starGift5 != null) {
                                    if (i3 > 0) {
                                        fcbVar.a(42);
                                    }
                                    fcbVar.e(kcbVarArr[2], iArr[i3], 180.0f);
                                    fcbVar.c(-36.0f, -36.0f);
                                    i3++;
                                }
                            }
                            kcbVar3 = kcbVarArr[3];
                            if (kcbVar3 != null) {
                                TL_stars.StarGift starGift6 = kcbVar3.r;
                                if ((starGift6 != null ? starGift6 : null) != null) {
                                    if (i3 > 0) {
                                        fcbVar.a(42);
                                    }
                                    fcbVar.e(kcbVarArr[3], iArr[i3], 0.0f);
                                    fcbVar.c(-31.0f, 31.0f);
                                    i3++;
                                }
                            }
                            fcbVar.d(false);
                            fcbVar.a(40);
                            fcbVar.d(true);
                            fcbVar.a(40);
                            i13 = iArr[i3];
                            i14 = 80;
                        }
                    }
                    i3 = 0;
                    kcbVar = kcbVarArr[1];
                    if (kcbVar != null) {
                    }
                    kcbVar2 = kcbVarArr[2];
                    if (kcbVar2 != null) {
                    }
                    kcbVar3 = kcbVarArr[3];
                    if (kcbVar3 != null) {
                    }
                    fcbVar.d(false);
                    fcbVar.a(40);
                    fcbVar.d(true);
                    fcbVar.a(40);
                    i13 = iArr[i3];
                    i14 = 80;
                }
                int i15 = i14;
                ecb ecbVar = new ecb(1, 0.0f, 0.0f, 0, -1, 0.0f, null, new v79(mcbVar, i13, starGift, (byte) 15));
                ArrayList arrayList10 = fcbVar.b;
                arrayList10.add(ecbVar);
                arrayList10.add(new ecb(4, 0.0f, 0.0f, i15, i13, -90.0f, null, null));
                fcbVar.d = new bab(mcbVar, starGift, arrayList8, runnable, (byte) 4);
                fcbVar.e = false;
                fcbVar.c = 0;
                fcbVar.l = false;
                int size6 = arrayList10.size();
                while (true) {
                    gcb gcbVar = fcbVar.a;
                    if (i4 >= size6) {
                        gcbVar.L = fcbVar;
                        fcbVar.b();
                        break;
                    } else {
                        Object obj6 = arrayList10.get(i4);
                        i4++;
                        ecb ecbVar2 = (ecb) obj6;
                        int i16 = ecbVar2.e;
                        if (i16 >= 0 && i16 < 6) {
                            float f = ecbVar2.f;
                            if (f != 0.0f) {
                                gcbVar.H[i16] = f;
                            }
                        }
                    }
                }
                break;
            case 15:
                ((eib) obj4).Y0((yrc) obj3, (Boolean) obj, (String) obj2);
                break;
            case 16:
                thb thbVar = (thb) obj4;
                yrc yrcVar = (yrc) obj3;
                Boolean bool = (Boolean) obj;
                String str = (String) obj2;
                if (thbVar.getContext() != null) {
                    if (bool.booleanValue()) {
                        new b61((FrameLayout) thbVar.b, thbVar.K0).I(R.raw.stars_topup, uo6.M0(2131744612, null), cn.W2(uo6.G((int) yrcVar.C, "StarsAcquiredInfo", new Object[0]))).j();
                        thbVar.U1.c(true);
                        zfb.v(thbVar.a, false).Q(true);
                        break;
                    } else if (str != null) {
                        new b61((FrameLayout) thbVar.b, thbVar.K0).Q(R.raw.error, 36, uo6.a0(null, null, 2131743327, str)).j();
                        break;
                    }
                }
                break;
            case 17:
                uhb uhbVar = (uhb) obj4;
                yrc yrcVar2 = (yrc) obj3;
                Boolean bool2 = (Boolean) obj;
                String str2 = (String) obj2;
                if (uhbVar.getContext() != null) {
                    uhbVar.dismiss();
                    zfb.v(uhbVar.a, false).Q(true);
                    e T = LaunchActivity.T();
                    if (T != null) {
                        if (bool2.booleanValue()) {
                            b61.b0(T).I(R.raw.stars_topup, uo6.M0(2131744612, null), cn.W2(uo6.G((int) yrcVar2.C, "StarsAcquiredInfo", new Object[0]))).j();
                            LaunchActivity launchActivity = LaunchActivity.N1;
                            if (launchActivity != null) {
                                launchActivity.z0.c(true);
                                break;
                            }
                        } else if (str2 != null) {
                            b61.b0(T).Q(R.raw.error, 36, uo6.a0(null, null, 2131743327, str2)).j();
                            break;
                        }
                    }
                }
                break;
            case 18:
                onc oncVar = (onc) obj4;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj3;
                TLRPC.TL_textWithEntities tL_textWithEntities2 = (TLRPC.TL_textWithEntities) obj;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj2;
                ymc ymcVar = oncVar.x1;
                nnc nncVar = oncVar.G1;
                oncVar.k1 = null;
                if (tL_error6 == null || !"TRANSLATIONS_DISABLED_ALT".equalsIgnoreCase(tL_error6.text)) {
                    if (tL_textWithEntities2 != null) {
                        oncVar.N1 = false;
                        TLRPC.TL_textWithEntities I0 = onc.I0(tL_textWithEntities, tL_textWithEntities2);
                        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(I0.text);
                        qh7.b(valueOf, I0.entities, false, true, false, false, 0);
                        oncVar.y1.setText(oncVar.J0(valueOf));
                        nncVar.D(ymcVar);
                        break;
                    } else if (oncVar.N1) {
                        oncVar.dismiss();
                        v28.e().k(v28.Y4, 1, uo6.M0(2131743395, null));
                        break;
                    } else {
                        bxb.v(null, 2131743395, new b61((FrameLayout) oncVar.b, oncVar.K0), null);
                        jnc jncVar = oncVar.v1.e;
                        String str3 = oncVar.u1;
                        oncVar.t1 = str3;
                        jncVar.setText(onc.G0(str3, null, null));
                        nncVar.D(ymcVar);
                        break;
                    }
                } else {
                    oncVar.Q0();
                    break;
                }
                break;
            case 19:
                j91 j91Var = (j91) obj3;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) obj2;
                rsc rscVar = ((qsc) obj4).i;
                if (!(((TLRPC.Bool) obj) instanceof TLRPC.TL_boolTrue) || tL_error7 != null) {
                    rscVar.getClass();
                    z = false;
                }
                j91Var.a(Boolean.valueOf(z));
                rscVar.getClass();
                break;
            case 20:
                ArrayList arrayList11 = (ArrayList) obj3;
                Vector vector = (Vector) obj;
                int i17 = ((hvc) obj4).a.a;
                if (vector != null) {
                    ArrayList arrayList12 = new ArrayList();
                    ArrayList arrayList13 = new ArrayList();
                    for (int i18 = 0; i18 < vector.objects.size(); i18++) {
                        if (((Long) arrayList11.get(i18)).longValue() > 0) {
                            TLRPC.User b22 = cq7.w1(i17).b2((Long) arrayList11.get(i18));
                            if (b22 != null) {
                                TLRPC.TL_recentStory tL_recentStory = (TLRPC.TL_recentStory) vector.objects.get(i18);
                                b22.stories_max_id = tL_recentStory;
                                int i19 = b22.flags2;
                                if (tL_recentStory != null) {
                                    b22.flags2 = i19 | 32;
                                } else {
                                    b22.flags2 = i19 & (-33);
                                }
                                arrayList12.add(b22);
                            }
                        } else {
                            TLRPC.Chat O0 = cq7.w1(i17).O0((Long) arrayList11.get(i18));
                            if (O0 != null) {
                                TLRPC.TL_recentStory tL_recentStory2 = (TLRPC.TL_recentStory) vector.objects.get(i18);
                                O0.stories_max_id = tL_recentStory2;
                                int i20 = O0.flags2;
                                if (tL_recentStory2 != null) {
                                    O0.flags2 = i20 | 16;
                                } else {
                                    O0.flags2 = i20 & (-17);
                                }
                                arrayList13.add(O0);
                            }
                        }
                    }
                    qs7.a0(i17).q1(arrayList12, arrayList13, true, true);
                    v28.f(i17).k(2, 0);
                    break;
                }
                break;
            case 21:
                ((pfd) obj4).n0((cxc) obj3, (ue5) obj, (String) obj2);
                break;
            case 22:
                tgd tgdVar = (tgd) obj4;
                z08 z08Var = (z08) obj3;
                TL_wallet.walletUserAddress walletuseraddress = (TL_wallet.walletUserAddress) obj;
                if (((String) obj2) != null) {
                    tgdVar.d0.setLoading(false);
                    break;
                } else {
                    z08Var.a(walletuseraddress != null ? walletuseraddress.address : null);
                    break;
                }
            default:
                rkd rkdVar = (rkd) obj4;
                String str4 = (String) obj3;
                TL_account.webPagePreview webpagepreview = (TL_account.webPagePreview) obj;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) obj2;
                int i21 = rkdVar.a;
                if (webpagepreview != null) {
                    cq7.w1(i21).p4(webpagepreview.users, false);
                    cq7.w1(i21).i4(webpagepreview.chats, false);
                    TLRPC.MessageMedia messageMedia = webpagepreview.media;
                    if (messageMedia != null) {
                        r14 = messageMedia.webpage;
                    }
                }
                rkdVar.b.put(str4, r14);
                ArrayList arrayList14 = (ArrayList) rkdVar.c.remove(str4);
                if (arrayList14 != null) {
                    int size7 = arrayList14.size();
                    while (i4 < size7) {
                        Object obj7 = arrayList14.get(i4);
                        i4++;
                        ((vwc) obj7).a(r14, tL_error8);
                    }
                    break;
                }
                break;
        }
    }
}
