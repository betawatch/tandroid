// default package

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.p;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vvd implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ vvd(z3e z3eVar, ArrayList arrayList, wd wdVar) {
        this.a = (byte) 6;
        this.b = z3eVar;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TLObject f2;
        TLObject f22;
        yee yeeVar;
        byte b = this.a;
        int i = 0;
        int i2 = 0;
        byte b2 = 1;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                an.g((String) obj);
                ((bwd) obj2).b(true);
                break;
            case 1:
                an.g(hh7.i0(((i8c) obj).title, false));
                ((bwd) obj2).b(true);
                break;
            case 2:
                h1e h1eVar = (h1e) obj2;
                ArrayList arrayList = (ArrayList) obj;
                HashSet hashSet = new HashSet();
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    ls7 ls7Var = (ls7) arrayList.get(i3);
                    long j = -ls7Var.a;
                    dv6 dv6Var = (dv6) h1eVar.b.f(j);
                    if (dv6Var != null) {
                        dv6Var.l(ls7Var.b);
                    }
                    ArrayList arrayList2 = (ArrayList) h1eVar.a.f(j);
                    if (arrayList2 != null) {
                        int i4 = 0;
                        while (true) {
                            if (i4 >= arrayList2.size()) {
                                break;
                            }
                            if ((h1eVar.getMessagesController().F2(ls7Var.a) ? cm3.n(((TLRPC.TL_forumTopic) arrayList2.get(i4)).from_id) : ((TLRPC.TL_forumTopic) arrayList2.get(i4)).id) == ls7Var.b) {
                                arrayList2.remove(i4);
                                h1eVar.getNotificationCenter().k(q28.A1, Long.valueOf(-j), Long.valueOf(ls7Var.b));
                                hashSet.add(Long.valueOf(j));
                            } else {
                                i4++;
                            }
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    h1eVar.z(((Long) it.next()).longValue(), true);
                }
                break;
            case 3:
                Bundle bundle = new Bundle();
                h2e h2eVar = ((p1e) obj2).b;
                bundle.putLong("dialog_id", -h2eVar.a);
                bundle.putLong("topic_id", ((TLRPC.TL_forumTopic) obj).id);
                h2eVar.presentFragment(new ob9(bundle, null));
                break;
            case 4:
                d2e d2eVar = (d2e) obj2;
                String str = (String) obj;
                ArrayList arrayList3 = d2eVar.i0;
                h2e h2eVar2 = d2eVar.z0;
                String lowerCase = str.trim().toLowerCase();
                ArrayList arrayList4 = new ArrayList();
                int i5 = 0;
                while (true) {
                    ArrayList arrayList5 = h2eVar2.b;
                    if (i5 >= arrayList5.size()) {
                        arrayList3.clear();
                        arrayList3.addAll(arrayList4);
                        d2eVar.N();
                        if (!arrayList3.isEmpty()) {
                            d2eVar.r0 = false;
                            d2eVar.u0.b(0);
                        }
                        d2eVar.L(str);
                        break;
                    } else {
                        if (((a2e) arrayList5.get(i5)).c != null && ((a2e) arrayList5.get(i5)).c.title.toLowerCase().contains(lowerCase)) {
                            arrayList4.add(((a2e) arrayList5.get(i5)).c);
                            ((a2e) arrayList5.get(i5)).c.searchQuery = lowerCase;
                        }
                        i5++;
                    }
                }
                break;
            case 5:
                n2e n2eVar = ((j2e) obj2).b.a;
                n2eVar.e.remove(Integer.valueOf(((TLRPC.TL_forumTopic) obj).id));
                n2eVar.i0();
                break;
            case 6:
                z3e z3eVar = (z3e) obj2;
                wp7.w1(z3eVar.e).m4.e((ArrayList) obj, -z3eVar.f);
                break;
            case 7:
                wp7.w1(((z3e) obj2).e).j3(0, ((TLRPC.Updates) obj).chats.get(0).id, true);
                break;
            case 8:
                of2 of2Var = (of2) obj2;
                TLRPC.TL_messages_transcribedAudio tL_messages_transcribedAudio = (TLRPC.TL_messages_transcribedAudio) obj;
                if (of2Var != null) {
                    of2Var.Y(tL_messages_transcribedAudio.trial_remains_num > 0 ? (byte) 1 : (byte) 2);
                    break;
                }
                break;
            case 9:
                q28 q28Var = (q28) obj2;
                g5e g5eVar = (g5e) obj;
                q28Var.n(g5eVar, q28.a2);
                q28Var.n(g5eVar, q28.b2);
                break;
            case 10:
                u5e u5eVar = (u5e) obj2;
                jb5 jb5Var = u5eVar.e;
                up9 g = ((p06) obj).g();
                fa7 fa7Var = u5eVar.d;
                String str2 = (String) fa7Var.c;
                String str3 = (String) fa7Var.d;
                ng3 ng3Var = (ng3) jb5Var.a;
                qe4 qe4Var = ng3Var.o;
                prg.a(qe4Var, g, str2, str3);
                qr8 qr8Var = ng3Var.h;
                se4 a = qe4Var.a();
                q5e q5eVar = (q5e) qr8Var.b;
                q5eVar.c();
                q5eVar.f.e(-1, new tjd(qr8Var, a));
                if (q5eVar.a()) {
                    o14 o14Var = q5eVar.s;
                    o14Var.getClass();
                    o14Var.g(a);
                }
                q5eVar.o = null;
                break;
            case 11:
                o6e o6eVar = (o6e) obj2;
                TLObject tLObject = (TLObject) obj;
                f0a f0aVar = o6eVar.r1;
                o6eVar.k1 = null;
                if (tLObject instanceof kmc) {
                    kmc kmcVar = (kmc) tLObject;
                    if (!kmcVar.result.isEmpty() && kmcVar.result.get(0) != null) {
                        o6eVar.N1 = false;
                        j6c j6cVar = kmcVar.result.get(0);
                        if (f0aVar != null) {
                            f0aVar.set(j6cVar);
                            o6eVar.G1.D(f0aVar);
                            break;
                        }
                    }
                }
                if (o6eVar.N1) {
                    o6eVar.dismiss();
                    q28.e().k(q28.Y4, 1, oo6.M0(2131743395, null));
                    break;
                } else {
                    uwb.v(null, 2131743395, new w51((FrameLayout) o6eVar.b, o6eVar.K0), null);
                    j6e j6eVar = o6eVar.v1.e;
                    String str4 = o6eVar.u1;
                    o6eVar.t1 = str4;
                    j6eVar.setText(o6e.G0(str4, null, null));
                    break;
                }
                break;
            case 12:
                pu1 pu1Var = (pu1) obj2;
                ((o8) obj).d(true);
                d7e.a(pu1Var.getContext(), pu1Var.d);
                break;
            case 13:
                ((z7e) obj).L(((pu1) obj2).b, false, false);
                break;
            case 14:
                ((TwoStepVerificationActivity) obj2).r0((vtc) obj);
                break;
            case 15:
                ((TwoStepVerificationActivity) obj2).y0((TLRPC.TL_error) obj);
                break;
            case 16:
                ((TwoStepVerificationActivity) obj2).z0((byte[]) obj);
                break;
            case 17:
                ((mae) obj2).v0((String) obj);
                break;
            case 18:
                Runnable runnable = (Runnable) obj;
                for (vo2 vo2Var : ((mae) obj2).s.f) {
                    vo2Var.E(0.0f);
                }
                runnable.run();
                break;
            case 19:
                UndoView undoView = (UndoView) obj2;
                TLObject tLObject2 = (TLObject) obj;
                int i6 = UndoView.m0;
                if (tLObject2 instanceof vmc) {
                    undoView.s.presentFragment(new p((vmc) tLObject2));
                    break;
                }
                break;
            case 20:
                ((zae) obj2).E.onClick((bnd) obj);
                break;
            case 21:
                vce vceVar = (vce) obj2;
                TLObject tLObject3 = (TLObject) obj;
                wce wceVar = vceVar.g;
                vceVar.f = -1;
                vceVar.d = false;
                if (tLObject3 instanceof wnc) {
                    wnc wncVar = (wnc) tLObject3;
                    wp7.w1(wceVar.a).q4(wncVar.users, false);
                    wp7.w1(wceVar.a).j4(wncVar.chats, false);
                    ArrayList<TL_stars.StarGift> arrayList6 = wncVar.gifts;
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
                            vceVar.b.add(tL_savedStarGift);
                        }
                    }
                    String str5 = wncVar.next_offset;
                    vceVar.c = str5;
                    vceVar.e = TextUtils.isEmpty(str5) || wncVar.gifts.isEmpty();
                } else {
                    vceVar.e = true;
                }
                wceVar.V1.O(true);
                an.i3(new u6e(wceVar, (byte) 7), 150L);
                break;
            case 22:
                aee aeeVar = (aee) obj2;
                TLObject tLObject4 = (TLObject) obj;
                aeeVar.getClass();
                if (tLObject4 != null) {
                    aeeVar.t0 = ((f1c) tLObject4).period / 60;
                    aeeVar.getNotificationCenter().k(q28.B5, new Object[0]);
                    aeeVar.u0 = false;
                    aeeVar.v0 = System.currentTimeMillis();
                    break;
                }
                break;
            case 23:
                eee eeeVar = (eee) obj2;
                TLObject tLObject5 = (TLObject) obj;
                ArrayList arrayList7 = eeeVar.e;
                ArrayList arrayList8 = eeeVar.d;
                if (tLObject5 instanceof yjc) {
                    arrayList8.clear();
                    arrayList8.addAll(((yjc) tLObject5).chats);
                }
                wp7.w1(eeeVar.a).j4(arrayList8, false);
                eeeVar.c = false;
                eeeVar.b = true;
                int size2 = arrayList7.size();
                while (i2 < size2) {
                    Object obj3 = arrayList7.get(i2);
                    i2++;
                    ((Runnable) obj3).run();
                }
                arrayList7.clear();
                break;
            case 24:
                uee ueeVar = (uee) obj2;
                TLObject tLObject6 = (TLObject) obj;
                ArrayList arrayList9 = ueeVar.d2;
                arrayList9.clear();
                ueeVar.p2 = -1;
                if (tLObject6 instanceof TLRPC.TL_contacts_found) {
                    TLRPC.TL_contacts_found tL_contacts_found = (TLRPC.TL_contacts_found) tLObject6;
                    wp7 w1 = wp7.w1(ueeVar.a);
                    w1.q4(tL_contacts_found.users, false);
                    w1.j4(tL_contacts_found.chats, false);
                    HashSet hashSet2 = new HashSet();
                    ArrayList<TLRPC.Peer> arrayList10 = tL_contacts_found.my_results;
                    int size3 = arrayList10.size();
                    int i8 = 0;
                    while (i8 < size3) {
                        TLRPC.Peer peer = arrayList10.get(i8);
                        i8++;
                        long n = cm3.n(peer);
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
                        long n2 = cm3.n(peer2);
                        if (!hashSet2.contains(Long.valueOf(n2)) && (f2 = w1.f2(n2)) != null) {
                            arrayList9.add(f2);
                            hashSet2.add(Long.valueOf(n2));
                        }
                    }
                }
                ueeVar.c1(true, true);
                break;
            case 25:
                efe efeVar = (efe) obj2;
                efeVar.a((bfe) obj);
                if (efeVar.l && (yeeVar = efeVar.m) != null) {
                    yeeVar.run();
                    break;
                }
                break;
            case 26:
                ((efe) obj2).l = false;
                ((ffe) obj).dismiss();
                break;
            case 27:
                efe efeVar2 = (efe) obj2;
                TLObject tLObject7 = (TLObject) obj;
                StringBuilder sb = new StringBuilder("@");
                String str6 = efeVar2.d;
                sb.append(str6);
                String sb2 = sb.toString();
                boolean v = nee.v(tLObject7 instanceof TLRPC.User ? (TLRPC.User) tLObject7 : null);
                df dfVar = new df(3, efeVar2.f, efeVar2.a);
                boolean[] zArr = new boolean[1];
                int i9 = efeVar2.b;
                mg5 mg5Var = new mg5(zArr, dfVar, v, efeVar2, tLObject7, sb2);
                f1d f1dVar = new f1d();
                f1dVar.username = str6;
                f1dVar.peer = wp7.o1(tLObject7);
                dfVar.setOnCancelListener(new zg(zArr, efeVar2, ConnectionsManager.getInstance(i9).sendRequest(f1dVar, new dd5(mg5Var, b2), 1024)));
                dfVar.r(300L);
                break;
            case 28:
                efe efeVar3 = (efe) obj2;
                sic sicVar = (sic) obj;
                c F = c.F(efeVar3.b);
                String str7 = "@" + efeVar3.d;
                long C = F.C();
                long j2 = sicVar.amount;
                if (C < j2) {
                    gfe.k().t(oo6.a0(null, null, 2131749476, c.t(sicVar.amount, false)), null).j();
                    break;
                } else {
                    oe5 oe5Var = new oe5(sicVar.nft_address, j2, sicVar.payload, null, 3);
                    df dfVar2 = new df(3, efeVar3.f, efeVar3.a);
                    F.w0(oe5Var, new ie(dfVar2, r5), new bx0(dfVar2, efeVar3, oe5Var, str7, false, (byte) 24), new vvd((Object) dfVar2, (Object) str7, (byte) 29));
                    break;
                }
            default:
                ((df) obj2).dismiss();
                w50.w(oo6.a0(null, null, 2131750406, (String) obj), gfe.k(), R.raw.contact_check, 36);
                break;
        }
    }

    public /* synthetic */ vvd(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
