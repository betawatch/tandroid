// default package

import android.animation.ValueAnimator;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wu0 implements vhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ wu0(ChatActivityEnterView chatActivityEnterView, z77 z77Var, TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer, TLRPC.User user) {
        this.a = (byte) 3;
        this.b = chatActivityEnterView;
        this.c = z77Var;
        this.e = tL_buttonTypeRequestPeer;
        this.d = user;
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x0104, code lost:
    
        if (r10.charAt(r11) <= 57343) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x011e, code lost:
    
        if (r10.charAt(r11) != 9794) goto L51;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // vhc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        String a0;
        byte b = this.a;
        byte b2 = 3;
        byte b3 = 0;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        Object obj5 = this.b;
        switch (b) {
            case 0:
                cw0 cw0Var = (cw0) obj5;
                aw0 aw0Var = (aw0) obj4;
                String str = (String) obj3;
                TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer = (TL_keyboard.TL_buttonTypeRequestPeer) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                if (user == null) {
                    cw0Var.u(aw0Var, "requested_chat_failed", cw0.x(str, "req_id"));
                    break;
                } else {
                    TLRPC.TL_messages_sendBotRequestedPeer tL_messages_sendBotRequestedPeer = new TLRPC.TL_messages_sendBotRequestedPeer();
                    tL_messages_sendBotRequestedPeer.peer = fg7.n1(cw0Var.V);
                    tL_messages_sendBotRequestedPeer.webapp_req_id = str;
                    tL_messages_sendBotRequestedPeer.button_id = tL_buttonTypeRequestPeer.button_id;
                    tL_messages_sendBotRequestedPeer.requested_peers.add(fg7.n1(user));
                    ConnectionsManager.getInstance(cw0Var.N).sendRequestTyped(tL_messages_sendBotRequestedPeer, new hc(b3), new zu0((Object) cw0Var, (Object) aw0Var, (Object) str, (Object) user, (byte) 0));
                    cw0Var.u(aw0Var, "requested_chat_sent", cw0.x(str, "req_id"));
                    break;
                }
            case 1:
                cw0 cw0Var2 = (cw0) obj5;
                aw0 aw0Var2 = (aw0) obj4;
                String str2 = (String) obj3;
                String str3 = (String) obj2;
                if (((Boolean) obj).booleanValue()) {
                    cw0Var2.m0.b(str2, str3);
                    cw0Var2.u(aw0Var2, "file_download_requested", cw0.x("downloading", "status"));
                    break;
                } else {
                    cw0Var2.u(aw0Var2, "file_download_requested", cw0.x("cancelled", "status"));
                    break;
                }
            case 2:
                ki1 ki1Var = (ki1) obj5;
                ki1Var.getClass();
                gl.d3(new wd7((Object) ki1Var, obj4, obj3, obj2, obj, (byte) 15));
                break;
            case 3:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj5;
                z77 z77Var = (z77) obj4;
                TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer2 = (TL_keyboard.TL_buttonTypeRequestPeer) obj2;
                TLRPC.User user2 = (TLRPC.User) obj3;
                TLRPC.User user3 = (TLRPC.User) obj;
                int i = ChatActivityEnterView.X7;
                if (user3 != null) {
                    TLRPC.TL_messages_sendBotRequestedPeer tL_messages_sendBotRequestedPeer2 = new TLRPC.TL_messages_sendBotRequestedPeer();
                    tL_messages_sendBotRequestedPeer2.peer = fg7.s1(chatActivityEnterView.R).m1(z77Var.k.peer_id);
                    tL_messages_sendBotRequestedPeer2.flags |= 1;
                    tL_messages_sendBotRequestedPeer2.msg_id = z77Var.e1();
                    tL_messages_sendBotRequestedPeer2.button_id = tL_buttonTypeRequestPeer2.button_id;
                    tL_messages_sendBotRequestedPeer2.requested_peers.add(fg7.n1(user3));
                    ConnectionsManager.getInstance(chatActivityEnterView.R).sendRequest(tL_messages_sendBotRequestedPeer2, null);
                    long j = user2.id;
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", user3.id);
                    az1 az1Var = new az1(bundle, user3, user2, j);
                    ov1 ov1Var = chatActivityEnterView.E3;
                    if (ov1Var != null) {
                        ov1Var.presentFragment(az1Var);
                        break;
                    }
                }
                break;
            case 4:
                ((p52) obj5).l0((ov1) obj4, (TLRPC.TL_messageMediaGeo) obj3, (atb) obj2, (Long) obj);
                break;
            case 5:
                ((p52) obj5).m0((ov1) obj4, (TLRPC.TL_messageMediaVenue) obj3, (atb) obj2);
                break;
            case 6:
                b82 b82Var = (b82) obj5;
                ov1 ov1Var2 = (ov1) obj4;
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                Long l = (Long) obj;
                if (ov1Var2.W7()) {
                    ij.J(ov1Var2.getParentActivity(), ov1Var2.a(), new nt((Object) b82Var, (Object) tL_messageMediaPoll, (Object) arrayList, (Object) l, (byte) 6));
                    break;
                } else {
                    b82Var.v0.a(tL_messageMediaPoll, b82Var.d0, b82Var.z1, arrayList, true, 0, l.longValue());
                    b82Var.d.W(true);
                    break;
                }
            case 7:
                yk3 yk3Var = (yk3) obj5;
                yk3Var.m5(yk3Var.getMessagesController().M0((Long) obj4), (Runnable) obj, new kw2(yk3Var, (ui1) obj3, (e) obj2, b2));
                break;
            case 8:
                w24 w24Var = (w24) obj5;
                ArrayList arrayList2 = (ArrayList) obj4;
                Runnable runnable = (Runnable) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                if (((String) obj3).equals(w24Var.w)) {
                    vl.g(w24Var.G.d1).f(arrayList3);
                    int size = arrayList3.size();
                    while (b3 < size) {
                        Object obj6 = arrayList3.get(b3);
                        jv6 jv6Var = new jv6();
                        jv6Var.a = "animated_" + ((TLRPC.Document) obj6).id;
                        jv6Var.b = null;
                        arrayList2.add(jv6Var);
                        b3++;
                    }
                    runnable.run();
                    break;
                }
                break;
            case 9:
                cy4 cy4Var = (cy4) obj5;
                TL_payments.TL_StarGiftAuctionState tL_StarGiftAuctionState = (TL_payments.TL_StarGiftAuctionState) obj4;
                cy4Var.d(tL_StarGiftAuctionState.gift.id).c = (ArrayList) obj;
                cy4Var.f(tL_StarGiftAuctionState.gift.id, tL_StarGiftAuctionState);
                ((ohc) obj3).a(tL_StarGiftAuctionState, (TLRPC.TL_error) obj2);
                break;
            case 10:
                e eVar = (e) obj4;
                String str4 = (String) obj3;
                x01 x01Var = (x01) obj2;
                TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = (TLRPC.TL_payments_checkedGiftCode) obj;
                if (!((AtomicBoolean) obj5).get() && eVar.getParentActivity() != null) {
                    if (tL_payments_checkedGiftCode.from_id == null) {
                        TLRPC.TL_premiumGiftOption tL_premiumGiftOption = new TLRPC.TL_premiumGiftOption();
                        tL_premiumGiftOption.months = tL_payments_checkedGiftCode.months;
                        TLRPC.User i2 = eVar instanceof ov1 ? ((ov1) eVar).i() : null;
                        if (i2 == null || i2.self) {
                            i2 = new TLRPC.TL_user();
                        }
                        TLRPC.User user4 = i2;
                        boolean z = tL_payments_checkedGiftCode.used_date != 0;
                        e Q = LaunchActivity.Q();
                        if (Q != null && oq8.J2 == null) {
                            oq8 oq8Var = new oq8(Q, dgc.t0, user4, new dz4(tL_premiumGiftOption), str4, z, Q.getResourceProvider());
                            oq8Var.show();
                            oq8.J2 = oq8Var;
                        }
                    } else {
                        eVar.showDialog(new hy4(eVar, tL_payments_checkedGiftCode, str4));
                    }
                    if (x01Var != null) {
                        x01Var.b();
                        break;
                    }
                }
                break;
            case 11:
                m05 m05Var = (m05) obj5;
                vhc vhcVar = (vhc) obj3;
                a05 a05Var = (a05) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                ((x01) obj4).b();
                if (vhcVar != null) {
                    vhcVar.a(Boolean.FALSE);
                }
                m05Var.dismiss();
                if (tL_error != null) {
                    gl.d3(new nh4(a05Var, tL_error, (byte) 10));
                    break;
                } else {
                    m05Var.dismiss();
                    break;
                }
            case 12:
                c cVar = (c) obj5;
                k55 k55Var = (k55) obj4;
                Runnable runnable2 = (Runnable) obj2;
                k55Var.c = (byte[]) obj;
                if (cVar.Q.get((String) obj3) == k55Var) {
                    cVar.B0(k55Var);
                    cVar.W();
                }
                runnable2.run();
                break;
            case 13:
                TLRPC.TL_document tL_document = (TLRPC.TL_document) obj4;
                Long l2 = (Long) obj;
                ya8 ya8Var = ((t98) obj5).a;
                oca.B(ya8Var.s2).t0(tL_document, (String) obj3, ya8Var.r1, null, null, ya8Var.E1.a, null, null, true, 0, 0, false, this.e, null, l2.longValue(), ya8Var.R1.getSendMonoForumPeerId(), ya8Var.R1.getSendMessageSuggestionParams());
                ya8Var.R1.j(tL_document);
                ya8Var.R1.setFieldText("");
                ya8Var.a0(l2.longValue() <= 0);
                break;
            case 14:
                ha8 ha8Var = (ha8) obj5;
                dcb dcbVar = (dcb) obj4;
                ohb ohbVar = (ohb) obj3;
                d73 d73Var = (d73) obj2;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
                if (storyItem != null) {
                    e Q2 = LaunchActivity.Q();
                    if (Q2 != null) {
                        storyItem.dialogId = dcbVar.b.longValue();
                        ohb createOverlayStoryViewer = Q2.createOverlayStoryViewer();
                        createOverlayStoryViewer.J(ha8Var.getContext(), storyItem, null);
                        createOverlayStoryViewer.o1 = new ga8(ohbVar, (byte) 0);
                        ohbVar.U();
                        break;
                    }
                } else {
                    h31 Q3 = new p31(ha8Var.z0.S0, d73Var).Q(R.raw.story_bomb2, 36, ue6.M0(2131744247, null));
                    Q3.a = 3;
                    Q3.k(true);
                    break;
                }
                break;
            case 15:
                TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) obj3;
                d73 d73Var2 = (d73) obj2;
                yab yabVar = (yab) obj;
                boolean contains = ((HashSet) obj4).contains(Integer.valueOf(yabVar.a));
                ya8 ya8Var2 = ((sa8) obj5).x;
                ebb ebbVar = ya8Var2.I1;
                if (contains) {
                    ebbVar.b(yabVar.a, ya8Var2.r1, storyItem2);
                    a0 = ue6.a0(null, null, 2131744375, yabVar.b);
                } else {
                    long j2 = ya8Var2.r1;
                    int i3 = yabVar.a;
                    ebbVar.getClass();
                    ArrayList arrayList4 = new ArrayList(1);
                    arrayList4.add(storyItem2);
                    ebbVar.e0(i3, j2, arrayList4);
                    a0 = ue6.a0(null, null, 2131744135, yabVar.b);
                }
                m00.v(a0, new p31(ya8Var2.S0, d73Var2), R.raw.contact_check, 36);
                sa8 sa8Var = ya8Var2.j1;
                if (sa8Var != null) {
                    sa8Var.a();
                    break;
                }
                break;
            case 16:
                Runnable[] runnableArr = (Runnable[]) obj5;
                ValueAnimator[] valueAnimatorArr = (ValueAnimator[]) obj4;
                TextView textView = (TextView) obj3;
                TextView textView2 = (TextView) obj2;
                Boolean bool = (Boolean) obj;
                gl.r(runnableArr[0]);
                ValueAnimator valueAnimator = valueAnimatorArr[0];
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(textView.getAlpha(), bool.booleanValue() ? 1.0f : 0.0f);
                valueAnimatorArr[0] = ofFloat;
                ofFloat.addUpdateListener(new kk(textView, textView2, (byte) 23));
                valueAnimatorArr[0].setDuration(320L);
                valueAnimatorArr[0].setInterpolator(q53.h);
                valueAnimatorArr[0].start();
                if (bool.booleanValue()) {
                    gl.e3(runnableArr[0], 5320L);
                    break;
                }
                break;
            case 17:
                ba9 ba9Var = (ba9) obj5;
                fg7.s1(ba9Var.a).G0().a(-((TLRPC.Chat) obj4).id, new wu0((Object) ba9Var, obj, obj3, obj2, (byte) 18));
                break;
            case 18:
                ((ba9) obj5).dismiss();
                or7.f(dgc.t0).k(or7.V2, (TL_stories.TL_premium_myBoosts) obj4, Integer.valueOf(((ArrayList) obj3).size()), Integer.valueOf(((HashSet) obj2).size()), (TL_stories.TL_premium_boostsStatus) obj);
                break;
            case 19:
                i6a i6aVar = (i6a) obj5;
                String[] strArr = (String[]) obj4;
                String str5 = (String) obj3;
                LinkedHashSet linkedHashSet = (LinkedHashSet) obj2;
                Runnable runnable3 = (Runnable) obj;
                int i4 = i6aVar.W;
                if (ConnectionsManager.getInstance(i4).getConnectionState() != 3) {
                    runnable3.run();
                    break;
                } else {
                    nv6.d0(i4).c2(true, strArr.length != 0 ? strArr[0] : "", str5, new mq7((Object) i6aVar, (Object) linkedHashSet, (Object) runnable3, (byte) 8), false);
                    break;
                }
            case 20:
                i6a i6aVar2 = (i6a) obj5;
                String str6 = (String) obj3;
                ArrayList arrayList5 = (ArrayList) obj4;
                HashMap hashMap = (HashMap) obj2;
                Runnable runnable4 = (Runnable) obj;
                int i5 = i6aVar2.W;
                if (i6aVar2.a0 != 4) {
                    runnable4.run();
                    break;
                } else {
                    ArrayList arrayList6 = new ArrayList(0);
                    LongSparseArray longSparseArray = new LongSparseArray(0);
                    HashMap hashMap2 = nv6.d0(i5).e0;
                    if (str6.length() <= 14) {
                        int length = str6.length();
                        int i6 = 0;
                        CharSequence charSequence = str6;
                        while (i6 < length) {
                            if (i6 < length - 1) {
                                if (charSequence.charAt(i6) == 55356) {
                                    int i7 = i6 + 1;
                                    if (charSequence.charAt(i7) >= 57339) {
                                        break;
                                    }
                                }
                                if (charSequence.charAt(i6) == 8205) {
                                    int i8 = i6 + 1;
                                    if (charSequence.charAt(i8) != 9792) {
                                        break;
                                    }
                                    charSequence = TextUtils.concat(charSequence.subSequence(0, i6), charSequence.subSequence(i6 + 2, charSequence.length()));
                                    length -= 2;
                                    i6--;
                                    i6++;
                                }
                            }
                            if (charSequence.charAt(i6) == 65039) {
                                charSequence = TextUtils.concat(charSequence.subSequence(0, i6), charSequence.subSequence(i6 + 1, charSequence.length()));
                                length--;
                                i6--;
                                i6++;
                            } else {
                                i6++;
                            }
                        }
                        ArrayList arrayList7 = hashMap2 != null ? (ArrayList) hashMap2.get(charSequence.toString()) : null;
                        if (arrayList7 != null && !arrayList7.isEmpty()) {
                            arrayList6.addAll(arrayList7);
                            int size2 = arrayList7.size();
                            for (int i9 = 0; i9 < size2; i9++) {
                                TLRPC.Document document = (TLRPC.Document) arrayList7.get(i9);
                                longSparseArray.put(document.id, document);
                            }
                            arrayList5.add(arrayList6);
                        }
                    }
                    if (hashMap2 != null && !hashMap2.isEmpty() && str6.length() > 1) {
                        nv6.d0(i5).W(i6a.c2, str6, false, new nt((Object) hashMap2, (Object) hashMap, (Object) arrayList5, (Object) runnable4, (byte) 20), false);
                        break;
                    }
                }
                break;
            case 21:
                ((foa) obj5).z0((HashSet) obj4, (TL_stories.StoryItem) obj3, (hx5) obj2, (yab) obj);
                break;
            case 22:
                ((myc) obj5).b0((String) obj3, (c) obj4, (e) obj2, (String) obj);
                break;
            case 23:
                c cVar2 = (c) obj4;
                cVar2.z((String) obj3, new wu0(obj5, obj, obj2, (Object) cVar2, (byte) 24));
                break;
            default:
                syc sycVar = (syc) obj5;
                vhc vhcVar2 = (vhc) obj4;
                i65 i65Var = (i65) obj3;
                c cVar3 = (c) obj2;
                k55 k55Var2 = (k55) obj;
                if (k55Var2 == null) {
                    vhcVar2.a("ADDRESS_NO_INFO");
                    break;
                } else {
                    byte[] bArr = k55Var2.c;
                    boolean z2 = false;
                    if (bArr == null) {
                        byte[][] n = i65Var.n();
                        if (n.length <= 0) {
                            vhcVar2.a("STORAGE_NO_PUBLIC_KEY");
                            break;
                        } else {
                            bArr = n[0];
                        }
                    }
                    if (i65Var.f(bArr)) {
                        i65.i.execute(new uf2(i65Var, i65Var.l(), bArr != null ? i65.p(bArr) : "", z2, new mq7(sycVar, vhcVar2, cVar3, i65Var)));
                        break;
                    } else {
                        vhcVar2.a("STORAGE_OLD_PUBLIC_KEY");
                        break;
                    }
                }
        }
    }

    public /* synthetic */ wu0(Object obj, String str, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = str;
        this.c = obj2;
        this.e = obj3;
    }

    public /* synthetic */ wu0(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }
}
