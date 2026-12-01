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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wu0 implements shc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ wu0(ChatActivityEnterView chatActivityEnterView, a87 a87Var, TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer, TLRPC.User user) {
        this.a = (byte) 3;
        this.b = chatActivityEnterView;
        this.c = a87Var;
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
    @Override // shc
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
                a87 a87Var = (a87) obj4;
                TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer2 = (TL_keyboard.TL_buttonTypeRequestPeer) obj2;
                TLRPC.User user2 = (TLRPC.User) obj3;
                TLRPC.User user3 = (TLRPC.User) obj;
                int i = ChatActivityEnterView.X7;
                if (user3 != null) {
                    TLRPC.TL_messages_sendBotRequestedPeer tL_messages_sendBotRequestedPeer2 = new TLRPC.TL_messages_sendBotRequestedPeer();
                    tL_messages_sendBotRequestedPeer2.peer = fg7.s1(chatActivityEnterView.R).m1(a87Var.k.peer_id);
                    tL_messages_sendBotRequestedPeer2.flags |= 1;
                    tL_messages_sendBotRequestedPeer2.msg_id = a87Var.e1();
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
                ((p52) obj5).l0((ov1) obj4, (TLRPC.TL_messageMediaGeo) obj3, (ysb) obj2, (Long) obj);
                break;
            case 5:
                ((p52) obj5).m0((ov1) obj4, (TLRPC.TL_messageMediaVenue) obj3, (ysb) obj2);
                break;
            case 6:
                b82 b82Var = (b82) obj5;
                ov1 ov1Var2 = (ov1) obj4;
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                Long l = (Long) obj;
                if (ov1Var2.V7()) {
                    ij.J(ov1Var2.getParentActivity(), ov1Var2.a(), new nt((Object) b82Var, (Object) tL_messageMediaPoll, (Object) arrayList, (Object) l, (byte) 6));
                    break;
                } else {
                    b82Var.v0.a(tL_messageMediaPoll, b82Var.d0, b82Var.z1, arrayList, true, 0, l.longValue());
                    b82Var.d.W(true);
                    break;
                }
            case 7:
                yk3 yk3Var = (yk3) obj5;
                yk3Var.l5(yk3Var.getMessagesController().M0((Long) obj4), (Runnable) obj, new kw2(yk3Var, (ui1) obj3, (e) obj2, b2));
                break;
            case 8:
                x24 x24Var = (x24) obj5;
                ArrayList arrayList2 = (ArrayList) obj4;
                Runnable runnable = (Runnable) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                if (((String) obj3).equals(x24Var.w)) {
                    vl.g(x24Var.G.d1).f(arrayList3);
                    int size = arrayList3.size();
                    while (b3 < size) {
                        Object obj6 = arrayList3.get(b3);
                        kv6 kv6Var = new kv6();
                        kv6Var.a = "animated_" + ((TLRPC.Document) obj6).id;
                        kv6Var.b = null;
                        arrayList2.add(kv6Var);
                        b3++;
                    }
                    runnable.run();
                    break;
                }
                break;
            case 9:
                dy4 dy4Var = (dy4) obj5;
                TL_payments.TL_StarGiftAuctionState tL_StarGiftAuctionState = (TL_payments.TL_StarGiftAuctionState) obj4;
                dy4Var.d(tL_StarGiftAuctionState.gift.id).c = (ArrayList) obj;
                dy4Var.f(tL_StarGiftAuctionState.gift.id, tL_StarGiftAuctionState);
                ((lhc) obj3).a(tL_StarGiftAuctionState, (TLRPC.TL_error) obj2);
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
                        if (Q != null && nq8.J2 == null) {
                            nq8 nq8Var = new nq8(Q, bgc.t0, user4, new ez4(tL_premiumGiftOption), str4, z, Q.getResourceProvider());
                            nq8Var.show();
                            nq8.J2 = nq8Var;
                        }
                    } else {
                        eVar.showDialog(new iy4(eVar, tL_payments_checkedGiftCode, str4));
                    }
                    if (x01Var != null) {
                        x01Var.b();
                        break;
                    }
                }
                break;
            case 11:
                n05 n05Var = (n05) obj5;
                shc shcVar = (shc) obj3;
                b05 b05Var = (b05) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                ((x01) obj4).b();
                if (shcVar != null) {
                    shcVar.a(Boolean.FALSE);
                }
                n05Var.dismiss();
                if (tL_error != null) {
                    gl.d3(new oh4(b05Var, tL_error, (byte) 10));
                    break;
                } else {
                    n05Var.dismiss();
                    break;
                }
            case 12:
                c cVar = (c) obj5;
                l55 l55Var = (l55) obj4;
                Runnable runnable2 = (Runnable) obj2;
                l55Var.c = (byte[]) obj;
                if (cVar.Q.get((String) obj3) == l55Var) {
                    cVar.B0(l55Var);
                    cVar.W();
                }
                runnable2.run();
                break;
            case 13:
                TLRPC.TL_document tL_document = (TLRPC.TL_document) obj4;
                Long l2 = (Long) obj;
                xa8 xa8Var = ((s98) obj5).a;
                nca.B(xa8Var.s2).t0(tL_document, (String) obj3, xa8Var.r1, null, null, xa8Var.E1.a, null, null, true, 0, 0, false, this.e, null, l2.longValue(), xa8Var.R1.getSendMonoForumPeerId(), xa8Var.R1.getSendMessageSuggestionParams());
                xa8Var.R1.j(tL_document);
                xa8Var.R1.setFieldText("");
                xa8Var.a0(l2.longValue() <= 0);
                break;
            case 14:
                ga8 ga8Var = (ga8) obj5;
                ccb ccbVar = (ccb) obj4;
                nhb nhbVar = (nhb) obj3;
                d73 d73Var = (d73) obj2;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
                if (storyItem != null) {
                    e Q2 = LaunchActivity.Q();
                    if (Q2 != null) {
                        storyItem.dialogId = ccbVar.b.longValue();
                        nhb createOverlayStoryViewer = Q2.createOverlayStoryViewer();
                        createOverlayStoryViewer.J(ga8Var.getContext(), storyItem, null);
                        createOverlayStoryViewer.o1 = new fa8(nhbVar, (byte) 0);
                        nhbVar.U();
                        break;
                    }
                } else {
                    h31 Q3 = new p31(ga8Var.z0.S0, d73Var).Q(R.raw.story_bomb2, 36, ve6.M0(2131744252, null));
                    Q3.a = 3;
                    Q3.k(true);
                    break;
                }
                break;
            case 15:
                TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) obj3;
                d73 d73Var2 = (d73) obj2;
                xab xabVar = (xab) obj;
                boolean contains = ((HashSet) obj4).contains(Integer.valueOf(xabVar.a));
                xa8 xa8Var2 = ((ra8) obj5).x;
                dbb dbbVar = xa8Var2.I1;
                if (contains) {
                    dbbVar.b(xabVar.a, xa8Var2.r1, storyItem2);
                    a0 = ve6.a0(null, null, 2131744380, xabVar.b);
                } else {
                    long j2 = xa8Var2.r1;
                    int i3 = xabVar.a;
                    dbbVar.getClass();
                    ArrayList arrayList4 = new ArrayList(1);
                    arrayList4.add(storyItem2);
                    dbbVar.e0(i3, j2, arrayList4);
                    a0 = ve6.a0(null, null, 2131744140, xabVar.b);
                }
                m00.v(a0, new p31(xa8Var2.S0, d73Var2), R.raw.contact_check, 36);
                ra8 ra8Var = xa8Var2.j1;
                if (ra8Var != null) {
                    ra8Var.a();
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
                z99 z99Var = (z99) obj5;
                fg7.s1(z99Var.a).G0().a(-((TLRPC.Chat) obj4).id, new wu0((Object) z99Var, obj, obj3, obj2, (byte) 18));
                break;
            case 18:
                ((z99) obj5).dismiss();
                nr7.f(bgc.t0).k(nr7.V2, (TL_stories.TL_premium_myBoosts) obj4, Integer.valueOf(((ArrayList) obj3).size()), Integer.valueOf(((HashSet) obj2).size()), (TL_stories.TL_premium_boostsStatus) obj);
                break;
            case 19:
                h6a h6aVar = (h6a) obj5;
                String[] strArr = (String[]) obj4;
                String str5 = (String) obj3;
                LinkedHashSet linkedHashSet = (LinkedHashSet) obj2;
                Runnable runnable3 = (Runnable) obj;
                int i4 = h6aVar.W;
                if (ConnectionsManager.getInstance(i4).getConnectionState() != 3) {
                    runnable3.run();
                    break;
                } else {
                    ov6.d0(i4).c2(true, strArr.length != 0 ? strArr[0] : "", str5, new lq7((Object) h6aVar, (Object) linkedHashSet, (Object) runnable3, (byte) 8), false);
                    break;
                }
            case 20:
                h6a h6aVar2 = (h6a) obj5;
                String str6 = (String) obj3;
                ArrayList arrayList5 = (ArrayList) obj4;
                HashMap hashMap = (HashMap) obj2;
                Runnable runnable4 = (Runnable) obj;
                int i5 = h6aVar2.W;
                if (h6aVar2.a0 != 4) {
                    runnable4.run();
                    break;
                } else {
                    ArrayList arrayList6 = new ArrayList(0);
                    LongSparseArray longSparseArray = new LongSparseArray(0);
                    HashMap hashMap2 = ov6.d0(i5).e0;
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
                        ov6.d0(i5).W(h6a.c2, str6, false, new nt((Object) hashMap2, (Object) hashMap, (Object) arrayList5, (Object) runnable4, (byte) 20), false);
                        break;
                    }
                }
                break;
            case 21:
                ((eoa) obj5).z0((HashSet) obj4, (TL_stories.StoryItem) obj3, (ix5) obj2, (xab) obj);
                break;
            case 22:
                ((lyc) obj5).a0((String) obj3, (c) obj4, (e) obj2, (String) obj);
                break;
            case 23:
                c cVar2 = (c) obj4;
                cVar2.z((String) obj3, new wu0(obj5, obj, obj2, (Object) cVar2, (byte) 24));
                break;
            default:
                ryc rycVar = (ryc) obj5;
                shc shcVar2 = (shc) obj4;
                j65 j65Var = (j65) obj3;
                c cVar3 = (c) obj2;
                l55 l55Var2 = (l55) obj;
                if (l55Var2 == null) {
                    shcVar2.a("ADDRESS_NO_INFO");
                    break;
                } else {
                    byte[] bArr = l55Var2.c;
                    boolean z2 = false;
                    if (bArr == null) {
                        byte[][] n = j65Var.n();
                        if (n.length <= 0) {
                            shcVar2.a("STORAGE_NO_PUBLIC_KEY");
                            break;
                        } else {
                            bArr = n[0];
                        }
                    }
                    if (j65Var.f(bArr)) {
                        j65.i.execute(new uf2(j65Var, j65Var.l(), bArr != null ? j65.p(bArr) : "", z2, new lq7(rycVar, shcVar2, cVar3, j65Var)));
                        break;
                    } else {
                        shcVar2.a("STORAGE_OLD_PUBLIC_KEY");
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
