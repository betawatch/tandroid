// default package

import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_fragment;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tlgen.TLMethod_account_updatePasswordSettings;
import org.telegram.tlgen.TLMethod_fragment_assignUsername;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.p;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class wbc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ wbc(ykc ykcVar, ArrayList arrayList, wd wdVar) {
        this.a = (byte) 7;
        this.b = ykcVar;
        this.c = arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        TLObject f2;
        TLObject f22;
        wvc wvcVar;
        byte b = this.a;
        byte b2 = 1;
        byte b3 = 0;
        int i = 0;
        int i2 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ybc ybcVar = (ybc) obj2;
                Bitmap bitmap = (Bitmap) obj;
                if (ybcVar.n && !ybcVar.l) {
                    ybcVar.d.add(new xbc(ybcVar, bitmap));
                    ybcVar.n = false;
                    ybcVar.q.invalidate();
                    break;
                }
                break;
            case 1:
                cn.g((String) obj);
                ((adc) obj2).b(true);
                break;
            case 2:
                cn.g(qh7.i0(((TLRPC.TodoItem) obj).title, false));
                ((adc) obj2).b(true);
                break;
            case 3:
                gic gicVar = (gic) obj2;
                ArrayList arrayList = (ArrayList) obj;
                HashSet hashSet = new HashSet();
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    ps7 ps7Var = (ps7) arrayList.get(i3);
                    long j = -ps7Var.a;
                    jv6 jv6Var = (jv6) gicVar.b.f(j);
                    if (jv6Var != null) {
                        jv6Var.l(ps7Var.b);
                    }
                    ArrayList arrayList2 = (ArrayList) gicVar.a.f(j);
                    if (arrayList2 != null) {
                        int i4 = 0;
                        while (true) {
                            if (i4 >= arrayList2.size()) {
                                break;
                            }
                            if ((gicVar.getMessagesController().F2(ps7Var.a) ? im3.n(((TLRPC.TL_forumTopic) arrayList2.get(i4)).from_id) : ((TLRPC.TL_forumTopic) arrayList2.get(i4)).id) == ps7Var.b) {
                                arrayList2.remove(i4);
                                gicVar.getNotificationCenter().k(v28.A1, Long.valueOf(-j), Long.valueOf(ps7Var.b));
                                hashSet.add(Long.valueOf(j));
                            } else {
                                i4++;
                            }
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    gicVar.z(((Long) it.next()).longValue(), true);
                }
                break;
            case 4:
                Bundle bundle = new Bundle();
                gjc gjcVar = ((oic) obj2).b;
                bundle.putLong("dialog_id", -gjcVar.a);
                bundle.putLong("topic_id", ((TLRPC.TL_forumTopic) obj).id);
                gjcVar.presentFragment(new sb9(bundle, null));
                break;
            case 5:
                cjc cjcVar = (cjc) obj2;
                String str = (String) obj;
                ArrayList arrayList3 = cjcVar.i0;
                gjc gjcVar2 = cjcVar.z0;
                String lowerCase = str.trim().toLowerCase();
                ArrayList arrayList4 = new ArrayList();
                int i5 = 0;
                while (true) {
                    ArrayList arrayList5 = gjcVar2.b;
                    if (i5 >= arrayList5.size()) {
                        arrayList3.clear();
                        arrayList3.addAll(arrayList4);
                        cjcVar.N();
                        if (!arrayList3.isEmpty()) {
                            cjcVar.r0 = false;
                            cjcVar.u0.b(0);
                        }
                        cjcVar.L(str);
                        break;
                    } else {
                        if (((zic) arrayList5.get(i5)).c != null && ((zic) arrayList5.get(i5)).c.title.toLowerCase().contains(lowerCase)) {
                            arrayList4.add(((zic) arrayList5.get(i5)).c);
                            ((zic) arrayList5.get(i5)).c.searchQuery = lowerCase;
                        }
                        i5++;
                    }
                }
                break;
            case 6:
                mjc mjcVar = ((ijc) obj2).b.a;
                mjcVar.e.remove(Integer.valueOf(((TLRPC.TL_forumTopic) obj).id));
                mjcVar.h0();
                break;
            case 7:
                ykc ykcVar = (ykc) obj2;
                cq7.w1(ykcVar.e).m4.e((ArrayList) obj, -ykcVar.f);
                break;
            case 8:
                cq7.w1(((ykc) obj2).e).j3(0, ((TLRPC.Updates) obj).chats.get(0).id, true);
                break;
            case 9:
                wf2 wf2Var = (wf2) obj2;
                TLRPC.TL_messages_transcribedAudio tL_messages_transcribedAudio = (TLRPC.TL_messages_transcribedAudio) obj;
                if (wf2Var != null) {
                    wf2Var.V(tL_messages_transcribedAudio.trial_remains_num > 0 ? (byte) 1 : (byte) 2);
                    break;
                }
                break;
            case 10:
                v28 v28Var = (v28) obj2;
                gmc gmcVar = (gmc) obj;
                v28Var.n(gmcVar, v28.a2);
                v28Var.n(gmcVar, v28.b2);
                break;
            case 11:
                umc umcVar = (umc) obj2;
                m3a m3aVar = umcVar.e;
                zp9 g = ((v06) obj).g();
                ma7 ma7Var = umcVar.d;
                String str2 = (String) ma7Var.c;
                String str3 = (String) ma7Var.d;
                ug3 ug3Var = (ug3) m3aVar.b;
                we4 we4Var = ug3Var.o;
                l8f.a(we4Var, g, str2, str3);
                r29 r29Var = ug3Var.h;
                ye4 a = we4Var.a();
                qmc qmcVar = (qmc) r29Var.b;
                qmcVar.c();
                qmcVar.f.e(-1, new p0c(r29Var, a));
                if (qmcVar.a()) {
                    s14 s14Var = qmcVar.s;
                    s14Var.getClass();
                    s14Var.g(a);
                }
                qmcVar.o = null;
                break;
            case 12:
                onc oncVar = (onc) obj2;
                TLObject tLObject = (TLObject) obj;
                k0a k0aVar = oncVar.r1;
                oncVar.k1 = null;
                if (tLObject instanceof TLRPC.TL_messages_translatedRichMessage) {
                    TLRPC.TL_messages_translatedRichMessage tL_messages_translatedRichMessage = (TLRPC.TL_messages_translatedRichMessage) tLObject;
                    if (!tL_messages_translatedRichMessage.result.isEmpty() && tL_messages_translatedRichMessage.result.get(0) != null) {
                        oncVar.N1 = false;
                        TL_iv.RichMessage richMessage = tL_messages_translatedRichMessage.result.get(0);
                        if (k0aVar != null) {
                            k0aVar.set(richMessage);
                            oncVar.G1.D(k0aVar);
                            break;
                        }
                    }
                }
                if (oncVar.N1) {
                    oncVar.dismiss();
                    v28.e().k(v28.Y4, 1, uo6.M0(2131743395, null));
                    break;
                } else {
                    bxb.v(null, 2131743395, new b61((FrameLayout) oncVar.b, oncVar.K0), null);
                    jnc jncVar = oncVar.v1.e;
                    String str4 = oncVar.u1;
                    oncVar.t1 = str4;
                    jncVar.setText(onc.G0(str4, null, null));
                    break;
                }
                break;
            case 13:
                vu1 vu1Var = (vu1) obj2;
                ((o8) obj).d(true);
                coc.a(vu1Var.getContext(), vu1Var.d);
                break;
            case 14:
                ((yoc) obj).K(((vu1) obj2).b, false, false);
                break;
            case 15:
                ((TwoStepVerificationActivity) obj2).q0((TLMethod_account_updatePasswordSettings) obj);
                break;
            case 16:
                ((TwoStepVerificationActivity) obj2).y0((TLRPC.TL_error) obj);
                break;
            case 17:
                ((TwoStepVerificationActivity) obj2).z0((byte[]) obj);
                break;
            case 18:
                ((lrc) obj2).v0((String) obj);
                break;
            case 19:
                Runnable runnable = (Runnable) obj;
                cp2[] cp2VarArr = ((lrc) obj2).s.f;
                int length = cp2VarArr.length;
                while (b3 < length) {
                    cp2VarArr[b3].E(0.0f);
                    b3++;
                }
                runnable.run();
                break;
            case 20:
                UndoView undoView = (UndoView) obj2;
                TLObject tLObject2 = (TLObject) obj;
                int i6 = UndoView.m0;
                if (tLObject2 instanceof TLRPC.PaymentReceipt) {
                    undoView.s.presentFragment(new p((TLRPC.PaymentReceipt) tLObject2));
                    break;
                }
                break;
            case 21:
                ((yrc) obj2).E.onClick((z3c) obj);
                break;
            case 22:
                utc utcVar = (utc) obj2;
                TLObject tLObject3 = (TLObject) obj;
                vtc vtcVar = utcVar.g;
                utcVar.f = -1;
                utcVar.d = false;
                if (tLObject3 instanceof TL_stars.unlistedStarGifts) {
                    TL_stars.unlistedStarGifts unlistedstargifts = (TL_stars.unlistedStarGifts) tLObject3;
                    cq7.w1(vtcVar.a).p4(unlistedstargifts.users, false);
                    cq7.w1(vtcVar.a).i4(unlistedstargifts.chats, false);
                    ArrayList<TL_stars.StarGift> arrayList6 = unlistedstargifts.gifts;
                    int size = arrayList6.size();
                    int i7 = 0;
                    while (i7 < size) {
                        TL_stars.StarGift starGift = arrayList6.get(i7);
                        i7++;
                        TL_stars.StarGift starGift2 = starGift;
                        if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                            TL_stars.TL_savedStarGift tL_savedStarGift = new TL_stars.TL_savedStarGift();
                            tL_savedStarGift.gift = starGift2;
                            tL_savedStarGift.name_hidden = true;
                            utcVar.b.add(tL_savedStarGift);
                        }
                    }
                    String str5 = unlistedstargifts.next_offset;
                    utcVar.c = str5;
                    utcVar.e = TextUtils.isEmpty(str5) || unlistedstargifts.gifts.isEmpty();
                } else {
                    utcVar.e = true;
                }
                vtcVar.V1.O(true);
                cn.h3(new ulc(vtcVar, (byte) 9), 150L);
                break;
            case 23:
                yuc yucVar = (yuc) obj2;
                TLObject tLObject4 = (TLObject) obj;
                yucVar.getClass();
                if (tLObject4 != null) {
                    yucVar.t0 = ((TLRPC.TL_defaultHistoryTTL) tLObject4).period / 60;
                    yucVar.getNotificationCenter().k(v28.B5, new Object[0]);
                    yucVar.u0 = false;
                    yucVar.v0 = System.currentTimeMillis();
                    break;
                }
                break;
            case 24:
                cvc cvcVar = (cvc) obj2;
                TLObject tLObject5 = (TLObject) obj;
                ArrayList arrayList7 = cvcVar.e;
                ArrayList arrayList8 = cvcVar.d;
                if (tLObject5 instanceof TLRPC.messages_Chats) {
                    arrayList8.clear();
                    arrayList8.addAll(((TLRPC.messages_Chats) tLObject5).chats);
                }
                cq7.w1(cvcVar.a).i4(arrayList8, false);
                cvcVar.c = false;
                cvcVar.b = true;
                int size2 = arrayList7.size();
                while (i2 < size2) {
                    Object obj3 = arrayList7.get(i2);
                    i2++;
                    ((Runnable) obj3).run();
                }
                arrayList7.clear();
                break;
            case 25:
                svc svcVar = (svc) obj2;
                TLObject tLObject6 = (TLObject) obj;
                ArrayList arrayList9 = svcVar.d2;
                arrayList9.clear();
                svcVar.p2 = -1;
                if (tLObject6 instanceof TLRPC.TL_contacts_found) {
                    TLRPC.TL_contacts_found tL_contacts_found = (TLRPC.TL_contacts_found) tLObject6;
                    cq7 w1 = cq7.w1(svcVar.a);
                    w1.p4(tL_contacts_found.users, false);
                    w1.i4(tL_contacts_found.chats, false);
                    HashSet hashSet2 = new HashSet();
                    ArrayList<TLRPC.Peer> arrayList10 = tL_contacts_found.my_results;
                    int size3 = arrayList10.size();
                    int i8 = 0;
                    while (i8 < size3) {
                        TLRPC.Peer peer = arrayList10.get(i8);
                        i8++;
                        long n = im3.n(peer);
                        if (!hashSet2.contains(Long.valueOf(n)) && (f22 = w1.f2(n)) != null) {
                            arrayList9.add(f22);
                            hashSet2.add(Long.valueOf(n));
                        }
                    }
                    ArrayList<TLRPC.Peer> arrayList11 = tL_contacts_found.results;
                    int size4 = arrayList11.size();
                    while (i < size4) {
                        TLRPC.Peer peer2 = arrayList11.get(i);
                        i++;
                        long n2 = im3.n(peer2);
                        if (!hashSet2.contains(Long.valueOf(n2)) && (f2 = w1.f2(n2)) != null) {
                            arrayList9.add(f2);
                            hashSet2.add(Long.valueOf(n2));
                        }
                    }
                }
                svcVar.c1(true, true);
                break;
            case 26:
                dwc dwcVar = (dwc) obj2;
                dwcVar.a((awc) obj);
                if (dwcVar.l && (wvcVar = dwcVar.m) != null) {
                    wvcVar.run();
                    break;
                }
                break;
            case 27:
                ((dwc) obj2).l = false;
                ((ewc) obj).dismiss();
                break;
            case 28:
                dwc dwcVar2 = (dwc) obj2;
                TLObject tLObject7 = (TLObject) obj;
                StringBuilder sb = new StringBuilder("@");
                String str6 = dwcVar2.d;
                sb.append(str6);
                String sb2 = sb.toString();
                boolean v = lvc.v(tLObject7 instanceof TLRPC.User ? (TLRPC.User) tLObject7 : null);
                ef efVar = new ef(3, dwcVar2.f, dwcVar2.a);
                boolean[] zArr = new boolean[1];
                int i9 = dwcVar2.b;
                sg5 sg5Var = new sg5(zArr, efVar, v, dwcVar2, tLObject7, sb2);
                TLMethod_fragment_assignUsername tLMethod_fragment_assignUsername = new TLMethod_fragment_assignUsername();
                tLMethod_fragment_assignUsername.username = str6;
                tLMethod_fragment_assignUsername.peer = cq7.o1(tLObject7);
                efVar.setOnCancelListener(new ah(zArr, dwcVar2, ConnectionsManager.getInstance(i9).sendRequest(tLMethod_fragment_assignUsername, new hd5(sg5Var, b2), 1024)));
                efVar.r(300L);
                break;
            default:
                dwc dwcVar3 = (dwc) obj2;
                TL_fragment.TL_assignUsernameResultWallet tL_assignUsernameResultWallet = (TL_fragment.TL_assignUsernameResultWallet) obj;
                c F = c.F(dwcVar3.b);
                String str7 = "@" + dwcVar3.d;
                long C = F.C();
                long j2 = tL_assignUsernameResultWallet.amount;
                if (C < j2) {
                    fwc.k().t(uo6.a0(null, null, 2131749476, c.t(tL_assignUsernameResultWallet.amount, false)), null).j();
                    break;
                } else {
                    se5 se5Var = new se5(tL_assignUsernameResultWallet.nft_address, j2, tL_assignUsernameResultWallet.payload, null, 3);
                    ef efVar2 = new ef(3, dwcVar3.f, dwcVar3.a);
                    F.w0(se5Var, new ie(efVar2, r5), new fx0(efVar2, dwcVar3, se5Var, str7, false, (byte) 24), new yvc(efVar2, str7, b3));
                    break;
                }
        }
    }

    public /* synthetic */ wbc(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
