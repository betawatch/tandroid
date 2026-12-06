// default package

import android.content.Context;
import android.graphics.Point;
import android.os.Bundle;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.video.VideoAds;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.p;
import org.webrtc.VideoFileRenderer;
import org.webrtc.VideoFrame;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class x0c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ x0c(d9c d9cVar, ArrayList arrayList, uc ucVar) {
        this.a = (byte) 5;
        this.b = d9cVar;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TLObject b2;
        TLObject b22;
        int i = 0;
        switch (this.a) {
            case 0:
                f1c f1cVar = (f1c) this.b;
                ul.g(k97.h0(((TLRPC.TodoItem) this.c).title, false));
                f1cVar.b(true);
                break;
            case 1:
                l6c l6cVar = (l6c) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                HashSet hashSet = new HashSet();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    fk7 fk7Var = (fk7) arrayList.get(i2);
                    long j = -fk7Var.a;
                    qm6 qm6Var = (qm6) l6cVar.b.f(j);
                    if (qm6Var != null) {
                        qm6Var.l(fk7Var.b);
                    }
                    ArrayList arrayList2 = (ArrayList) l6cVar.a.f(j);
                    if (arrayList2 != null) {
                        int i3 = 0;
                        while (true) {
                            if (i3 >= arrayList2.size()) {
                                break;
                            }
                            if ((l6cVar.getMessagesController().B2(fk7Var.a) ? ai3.n(((TLRPC.TL_forumTopic) arrayList2.get(i3)).from_id) : ((TLRPC.TL_forumTopic) arrayList2.get(i3)).id) == fk7Var.b) {
                                arrayList2.remove(i3);
                                l6cVar.getNotificationCenter().k(yt7.A1, Long.valueOf(-j), Long.valueOf(fk7Var.b));
                                hashSet.add(Long.valueOf(j));
                            } else {
                                i3++;
                            }
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    l6cVar.y(((Long) it.next()).longValue(), true);
                }
                break;
            case 2:
                t6c t6cVar = (t6c) this.b;
                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) this.c;
                Bundle bundle = new Bundle();
                l7c l7cVar = t6cVar.b;
                bundle.putLong("dialog_id", -l7cVar.a);
                bundle.putLong("topic_id", tL_forumTopic.id);
                l7cVar.presentFragment(new a29(bundle, null));
                break;
            case 3:
                h7c h7cVar = (h7c) this.b;
                String str = (String) this.c;
                ArrayList arrayList3 = h7cVar.f0;
                l7c l7cVar2 = h7cVar.w0;
                String lowerCase = str.trim().toLowerCase();
                ArrayList arrayList4 = new ArrayList();
                int i4 = 0;
                while (true) {
                    ArrayList arrayList5 = l7cVar2.b;
                    if (i4 >= arrayList5.size()) {
                        arrayList3.clear();
                        arrayList3.addAll(arrayList4);
                        h7cVar.N();
                        if (!arrayList3.isEmpty()) {
                            h7cVar.o0 = false;
                            h7cVar.r0.b(0);
                        }
                        h7cVar.L(str);
                        break;
                    } else {
                        if (((e7c) arrayList5.get(i4)).c != null && ((e7c) arrayList5.get(i4)).c.title.toLowerCase().contains(lowerCase)) {
                            arrayList4.add(((e7c) arrayList5.get(i4)).c);
                            ((e7c) arrayList5.get(i4)).c.searchQuery = lowerCase;
                        }
                        i4++;
                    }
                }
                break;
            case 4:
                n7c n7cVar = (n7c) this.b;
                TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) this.c;
                r7c r7cVar = n7cVar.b.a;
                r7cVar.e.remove(Integer.valueOf(tL_forumTopic2.id));
                r7cVar.a0();
                break;
            case 5:
                d9c d9cVar = (d9c) this.b;
                qh7.s1(d9cVar.e).j4.d((ArrayList) this.c, -d9cVar.f);
                break;
            case 6:
                qh7.s1(((d9c) this.b).e).e3(0, ((TLRPC.Updates) this.c).chats.get(0).id, true);
                break;
            case 7:
                kd2 kd2Var = (kd2) this.b;
                TLRPC.TL_messages_transcribedAudio tL_messages_transcribedAudio = (TLRPC.TL_messages_transcribedAudio) this.c;
                if (kd2Var != null) {
                    kd2Var.X(tL_messages_transcribedAudio.trial_remains_num > 0 ? 1 : 2);
                    break;
                }
                break;
            case 8:
                yt7 yt7Var = (yt7) this.b;
                jac jacVar = (jac) this.c;
                yt7Var.n(jacVar, yt7.a2);
                yt7Var.n(jacVar, yt7.b2);
                break;
            case 9:
                jbc jbcVar = (jbc) this.b;
                TLObject tLObject = (TLObject) this.c;
                yq9 yq9Var = jbcVar.o1;
                jbcVar.h1 = null;
                if (tLObject instanceof TLRPC.TL_messages_translatedRichMessage) {
                    TLRPC.TL_messages_translatedRichMessage tL_messages_translatedRichMessage = (TLRPC.TL_messages_translatedRichMessage) tLObject;
                    if (!tL_messages_translatedRichMessage.result.isEmpty() && tL_messages_translatedRichMessage.result.get(0) != null) {
                        jbcVar.K1 = false;
                        TL_iv.RichMessage richMessage = tL_messages_translatedRichMessage.result.get(0);
                        if (yq9Var != null) {
                            yq9Var.set(richMessage);
                            jbcVar.D1.D(yq9Var);
                            break;
                        }
                    }
                }
                if (jbcVar.K1) {
                    jbcVar.dismiss();
                    yt7.e().k(yt7.U4, 1, fg6.M0(2131743543, null));
                    break;
                } else {
                    pvb.x(null, 2131743543, new h41((FrameLayout) jbcVar.b, jbcVar.H0), null);
                    ebc ebcVar = jbcVar.s1.e;
                    String str2 = jbcVar.r1;
                    jbcVar.q1 = str2;
                    ebcVar.setText(jbc.F0(str2, null, null, false));
                    break;
                }
                break;
            case 10:
                gt1 gt1Var = (gt1) this.b;
                ((o8) this.c).d(true);
                xbc.a(gt1Var.getContext(), gt1Var.d);
                break;
            case 11:
                ((tcc) this.c).K(((gt1) this.b).b, false, false);
                break;
            case 12:
                ((TwoStepVerificationActivity) this.b).r0((byte[]) this.c);
                break;
            case 13:
                ((TwoStepVerificationActivity) this.b).q0((TLRPC.TL_error) this.c);
                break;
            case 14:
                ((TwoStepVerificationActivity) this.b).j0((TL_account.updatePasswordSettings) this.c);
                break;
            case 15:
                ((lfc) this.b).t0((String) this.c);
                break;
            case 16:
                lfc lfcVar = (lfc) this.b;
                Runnable runnable = (Runnable) this.c;
                jm2[] jm2VarArr = lfcVar.x.f;
                int length = jm2VarArr.length;
                while (i < length) {
                    jm2VarArr[i].E(0.0f);
                    i++;
                }
                runnable.run();
                break;
            case 17:
                UndoView undoView = (UndoView) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                int i5 = UndoView.j0;
                if (tLObject2 instanceof TLRPC.PaymentReceipt) {
                    undoView.s.presentFragment(new p((TLRPC.PaymentReceipt) tLObject2));
                    break;
                }
                break;
            case 18:
                ((yfc) this.b).E.onClick((nsb) this.c);
                break;
            case 19:
                uic uicVar = (uic) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                uicVar.getClass();
                if (tLObject3 != null) {
                    uicVar.q0 = ((TLRPC.TL_defaultHistoryTTL) tLObject3).period / 60;
                    uicVar.getNotificationCenter().k(yt7.x5, new Object[0]);
                    uicVar.r0 = false;
                    uicVar.s0 = System.currentTimeMillis();
                    break;
                }
                break;
            case 20:
                yic yicVar = (yic) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                ArrayList arrayList6 = yicVar.e;
                ArrayList arrayList7 = yicVar.d;
                if (tLObject4 instanceof TLRPC.messages_Chats) {
                    arrayList7.clear();
                    arrayList7.addAll(((TLRPC.messages_Chats) tLObject4).chats);
                }
                qh7.s1(yicVar.a).d4(arrayList7, false);
                yicVar.c = false;
                yicVar.b = true;
                int size = arrayList6.size();
                while (i < size) {
                    Object obj = arrayList6.get(i);
                    i++;
                    ((Runnable) obj).run();
                }
                arrayList6.clear();
                break;
            case 21:
                pjc pjcVar = (pjc) this.b;
                TLObject tLObject5 = (TLObject) this.c;
                ArrayList arrayList8 = pjcVar.a2;
                arrayList8.clear();
                pjcVar.m2 = -1;
                if (tLObject5 instanceof TLRPC.TL_contacts_found) {
                    TLRPC.TL_contacts_found tL_contacts_found = (TLRPC.TL_contacts_found) tLObject5;
                    qh7 s1 = qh7.s1(pjcVar.a);
                    s1.k4(tL_contacts_found.users, false);
                    s1.d4(tL_contacts_found.chats, false);
                    HashSet hashSet2 = new HashSet();
                    ArrayList<TLRPC.Peer> arrayList9 = tL_contacts_found.my_results;
                    int size2 = arrayList9.size();
                    int i6 = 0;
                    while (i6 < size2) {
                        TLRPC.Peer peer = arrayList9.get(i6);
                        i6++;
                        long n = ai3.n(peer);
                        if (!hashSet2.contains(Long.valueOf(n)) && (b22 = s1.b2(n)) != null) {
                            arrayList8.add(b22);
                            hashSet2.add(Long.valueOf(n));
                        }
                    }
                    ArrayList<TLRPC.Peer> arrayList10 = tL_contacts_found.results;
                    int size3 = arrayList10.size();
                    while (i < size3) {
                        TLRPC.Peer peer2 = arrayList10.get(i);
                        i++;
                        long n2 = ai3.n(peer2);
                        if (!hashSet2.contains(Long.valueOf(n2)) && (b2 = s1.b2(n2)) != null) {
                            arrayList8.add(b2);
                            hashSet2.add(Long.valueOf(n2));
                        }
                    }
                }
                pjcVar.b1(true, true);
                break;
            case 22:
                lia liaVar = (lia) this.b;
                lc6 lc6Var = (lc6) this.c;
                if (liaVar.a instanceof i2) {
                    lc6Var.cancel(false);
                    break;
                }
                break;
            case 23:
                ((VideoAds) this.b).lambda$showPremium$19((tr8) this.c);
                break;
            case 24:
                ((VideoAds) this.b).lambda$load$0((TLObject) this.c);
                break;
            case 25:
                ((VideoAds) this.b).lambda$show$16((mkc) this.c);
                break;
            case 26:
                gi5.U0((Context) this.b, null, (a83) this.c, null);
                break;
            case 27:
                VideoCapturerDevice.lambda$checkScreenCapturerSize$1((VideoCapturerDevice) this.b, (Point) this.c);
                break;
            case 28:
                ((VideoFileRenderer) this.b).lambda$onFrame$0((VideoFrame) this.c);
                break;
            default:
                ((VideoFileRenderer) this.b).lambda$release$2((CountDownLatch) this.c);
                break;
        }
    }

    public /* synthetic */ x0c(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
