// default package

import android.content.Context;
import android.view.View;
import android.view.WindowManager;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wx9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ wx9(nma nmaVar, TLObject tLObject, Context context) {
        this.a = (byte) 25;
        this.b = nmaVar;
        this.c = tLObject;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        int i;
        int indexOf;
        int K;
        TLRPC.Message message;
        byte b = 0;
        r8 = false;
        boolean z = false;
        int i2 = 0;
        int i3 = 0;
        switch (this.a) {
            case 0:
                cy9 cy9Var = (cy9) this.b;
                cy9Var.a0 = (String) this.c;
                cy9Var.N();
                break;
            case 1:
                by9 by9Var = (by9) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                cy9 cy9Var2 = by9Var.a;
                if (!cy9Var2.w) {
                    if (arrayList.isEmpty()) {
                        cy9Var2.C(true);
                        break;
                    } else if (cy9Var2.y == null) {
                        TLRPC.TL_groupCallParticipant tL_groupCallParticipant = new TLRPC.TL_groupCallParticipant();
                        cy9Var2.y = tL_groupCallParticipant;
                        tL_groupCallParticipant.peer = xi7.s1(cy9Var2.e).y1(cy9Var2.b);
                        cy9Var2.y.video = new TLRPC.TL_groupCallParticipantVideo();
                        TLRPC.TL_groupCallParticipantVideoSourceGroup tL_groupCallParticipantVideoSourceGroup = new TLRPC.TL_groupCallParticipantVideoSourceGroup();
                        tL_groupCallParticipantVideoSourceGroup.semantics = "SIM";
                        int size = arrayList.size();
                        while (b < size) {
                            tL_groupCallParticipantVideoSourceGroup.sources.add(Integer.valueOf(((TL_phone.TL_groupCallStreamChannel) arrayList.get(b)).channel));
                            b++;
                        }
                        cy9Var2.y.video.source_groups.add(tL_groupCallParticipantVideoSourceGroup);
                        TLRPC.GroupCallParticipant groupCallParticipant = cy9Var2.y;
                        groupCallParticipant.video.endpoint = "unified";
                        groupCallParticipant.videoEndpoint = "unified";
                        break;
                    }
                }
                break;
            case 2:
                jy9 jy9Var = (jy9) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                if (!jy9Var.w && jy9Var.P) {
                    mf4.b("[LivePlayer] rejoin failed: " + tL_error.text);
                    jy9Var.K();
                    break;
                }
                break;
            case 3:
                hy9 hy9Var = (hy9) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                jy9 jy9Var2 = hy9Var.a;
                if (!jy9Var2.w) {
                    if (arrayList2.isEmpty()) {
                        jy9Var2.C(true);
                        break;
                    } else {
                        jy9Var2.C(false);
                        if (jy9Var2.y == null) {
                            TLRPC.TL_groupCallParticipant tL_groupCallParticipant2 = new TLRPC.TL_groupCallParticipant();
                            jy9Var2.y = tL_groupCallParticipant2;
                            tL_groupCallParticipant2.peer = xi7.s1(jy9Var2.e).y1(jy9Var2.b);
                            jy9Var2.y.video = new TLRPC.TL_groupCallParticipantVideo();
                            TLRPC.TL_groupCallParticipantVideoSourceGroup tL_groupCallParticipantVideoSourceGroup2 = new TLRPC.TL_groupCallParticipantVideoSourceGroup();
                            tL_groupCallParticipantVideoSourceGroup2.semantics = "SIM";
                            int size2 = arrayList2.size();
                            while (i3 < size2) {
                                Object obj = arrayList2.get(i3);
                                i3++;
                                tL_groupCallParticipantVideoSourceGroup2.sources.add(Integer.valueOf(((TL_phone.TL_groupCallStreamChannel) obj).channel));
                            }
                            jy9Var2.y.video.source_groups.add(tL_groupCallParticipantVideoSourceGroup2);
                            TLRPC.GroupCallParticipant groupCallParticipant2 = jy9Var2.y;
                            groupCallParticipant2.video.endpoint = "unified";
                            groupCallParticipant2.videoEndpoint = "unified";
                            break;
                        }
                    }
                }
                break;
            case 4:
                k1a k1aVar = (k1a) this.b;
                try {
                    SQLitePreparedStatement executeFast = ((ml7) this.c).b.executeFast("DELETE FROM saved_dialogs WHERE forumChatId = ?");
                    executeFast.requery();
                    executeFast.bindLong(1, 0L);
                    executeFast.step();
                    executeFast.dispose();
                } catch (Exception e) {
                    mf4.g(e, true);
                }
                bm.f3(new i1a(k1aVar, b));
                break;
            case 5:
                i3a i3aVar = (i3a) this.b;
                String str = (String) this.c;
                i3aVar.J = str;
                if (i3aVar.r) {
                    i3aVar.f.g(str, true, false, i3aVar.s, i3aVar.w, i3aVar.y, i3aVar.x, -1, 1);
                }
                int i4 = njc.t0;
                ArrayList arrayList3 = new ArrayList(sx2.r(i4).f0);
                i3aVar.E = true;
                int i5 = i3aVar.G;
                i3aVar.G = i5 + 1;
                i3aVar.F = i5;
                i3aVar.f();
                Utilities.g.b(new q01((Object) i3aVar, (Object) str, i5, (Object) arrayList3, i4, (byte) 8));
                break;
            case 6:
                p3a p3aVar = (p3a) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                int i6 = p3aVar.m;
                try {
                    ml7.a0(i6).b.beginTransaction();
                    SQLitePreparedStatement executeFast2 = ml7.a0(i6).b.executeFast("REPLACE INTO hashtag_recent_v2 VALUES(?, ?)");
                    while (true) {
                        if (i2 < arrayList4.size() && i2 != 100) {
                            n3a n3aVar = (n3a) arrayList4.get(i2);
                            executeFast2.requery();
                            executeFast2.bindString(1, n3aVar.a);
                            executeFast2.bindInteger(2, n3aVar.b);
                            executeFast2.step();
                            i2++;
                        }
                    }
                    executeFast2.dispose();
                    if (arrayList4.size() > 100) {
                        SQLitePreparedStatement executeFast3 = ml7.a0(i6).b.executeFast("DELETE FROM hashtag_recent_v2 WHERE id = ?");
                        for (i = 100; i < arrayList4.size(); i++) {
                            executeFast3.requery();
                            executeFast3.bindString(1, ((n3a) arrayList4.get(i)).a);
                            executeFast3.step();
                        }
                        executeFast3.dispose();
                    }
                    ml7.a0(i6).b.commitTransaction();
                    break;
                } catch (Exception e2) {
                    mf4.g(e2, true);
                    return;
                }
                break;
            case 7:
                d5a d5aVar = (d5a) this.b;
                TLRPC.TL_sponsoredPeer tL_sponsoredPeer = (TLRPC.TL_sponsoredPeer) this.c;
                ArrayList arrayList5 = d5aVar.L;
                if (!arrayList5.isEmpty() && (indexOf = arrayList5.indexOf(tL_sponsoredPeer)) >= 0 && (K = d5aVar.K()) < d5aVar.b()) {
                    arrayList5.remove(indexOf);
                    d5aVar.s(K + 1 + indexOf);
                    int size3 = d5aVar.k0.e.size();
                    int size4 = arrayList5.size();
                    if (d5aVar.H0) {
                        size3 = Math.min(3, size3);
                    }
                    if (size4 + size3 <= 0) {
                        d5aVar.s(K);
                        break;
                    }
                }
                break;
            case 8:
                d5a d5aVar2 = (d5a) this.b;
                bm3 bm3Var = (bm3) this.c;
                d5aVar2.S();
                m41.b0(bm3Var).c(kh6.M0(2131754481, null)).j();
                break;
            case 9:
                t5a t5aVar = (t5a) this.b;
                TLRPC.Message message2 = (TLRPC.Message) this.c;
                message2.send_state = 2;
                t5aVar.getNotificationCenter().k(23, Integer.valueOf(message2.id));
                t5aVar.getSendMessagesHelper().c0(message2.id);
                t5aVar.getSendMessagesHelper().h0(message2.id, false);
                break;
            case 10:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.b;
                el8 el8Var = (el8) this.c;
                secretMediaViewer.L = false;
                el8Var.a.v0(false, true);
                break;
            case 11:
                ((SecretMediaViewer) ((dq4) this.b).c).i((File) this.c);
                break;
            case 12:
                ((p6a) this.b).sendAccessibilityEvent((View) this.c, 4);
                break;
            case 13:
                m9a m9aVar = (m9a) this.b;
                e eVar = (e) this.c;
                m9aVar.v(null, false, false);
                eVar.presentFragment(new StickersActivity(5, m9aVar.M0));
                b9a b9aVar = m9aVar.V1;
                if (b9aVar != null) {
                    b9aVar.run();
                    break;
                }
                break;
            case 14:
                q9a q9aVar = (q9a) this.b;
                TLObject tLObject = (TLObject) this.c;
                ArrayList arrayList6 = q9aVar.T1;
                q9aVar.l2 = false;
                q9aVar.k2 = false;
                if (tLObject instanceof TLRPC.messages_Messages) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    xi7.s1(q9aVar.a).k4(messages_messages.users, false);
                    xi7.s1(q9aVar.a).d4(messages_messages.chats, false);
                    ArrayList<TLRPC.Message> arrayList7 = messages_messages.messages;
                    int size5 = arrayList7.size();
                    int i7 = 0;
                    while (i7 < size5) {
                        TLRPC.Message message3 = arrayList7.get(i7);
                        i7++;
                        arrayList6.add(new pa7(q9aVar.a, message3, false, true));
                    }
                    if ((messages_messages instanceof TLRPC.TL_messages_messagesSlice) && arrayList6.size() < messages_messages.count) {
                        z = true;
                    }
                    q9aVar.j2 = z;
                    q9aVar.i2 = messages_messages.next_rate;
                } else {
                    q9aVar.j2 = false;
                    q9aVar.i2 = 0;
                }
                q9aVar.f2.O(true);
                break;
            case 15:
                q9a q9aVar2 = (q9a) this.b;
                ArrayList arrayList8 = (ArrayList) this.c;
                q9aVar2.A2 = false;
                q9aVar2.S1.addAll(arrayList8);
                q9aVar2.f2.O(true);
                break;
            case 16:
                kba kbaVar = (kba) this.b;
                String str2 = (String) this.c;
                kbaVar.f = null;
                xba xbaVar = kbaVar.h;
                xbaVar.R = false;
                xbaVar.P.c = str2.toLowerCase();
                xbaVar.e();
                break;
            case 17:
                qfa qfaVar = (qfa) this.b;
                TLRPC.TL_updateShortSentMessage tL_updateShortSentMessage = (TLRPC.TL_updateShortSentMessage) this.c;
                qfaVar.getMessagesController().X3(tL_updateShortSentMessage.pts, tL_updateShortSentMessage.date, tL_updateShortSentMessage.pts_count);
                break;
            case 18:
                qfa qfaVar2 = (qfa) this.b;
                pa7 pa7Var = (pa7) this.c;
                if (pa7Var != null && (message = pa7Var.k) != null) {
                    message.reqId = 0;
                    if (message.send_state == 3) {
                        message.send_state = 0;
                        qfaVar2.getNotificationCenter().k(52, Long.valueOf(pa7.B0(pa7Var.k)), bh4.t(pa7Var));
                        break;
                    }
                }
                break;
            case 19:
                ffa ffaVar = (ffa) this.b;
                String str3 = (String) this.c;
                hfa hfaVar = ffaVar.b;
                HashSet hashSet = hfaVar.c;
                hashSet.remove(str3);
                qfa qfaVar3 = hfaVar.q;
                qfaVar3.getNotificationCenter().k(dv7.x1, Long.valueOf(hfaVar.j));
                if (hashSet.isEmpty()) {
                    TLRPC.TL_messages_startHistoryImport tL_messages_startHistoryImport = new TLRPC.TL_messages_startHistoryImport();
                    tL_messages_startHistoryImport.peer = hfaVar.g;
                    tL_messages_startHistoryImport.import_id = hfaVar.k;
                    qfaVar3.getConnectionsManager().sendRequest(tL_messages_startHistoryImport, new gfa(hfaVar, tL_messages_startHistoryImport));
                    break;
                }
                break;
            case 20:
                lfa lfaVar = (lfa) this.b;
                String str4 = (String) this.c;
                HashMap hashMap = lfaVar.a;
                hashMap.remove(str4);
                lfaVar.o.getNotificationCenter().k(dv7.y1, lfaVar.e);
                if (hashMap.isEmpty()) {
                    lfaVar.b();
                    break;
                }
                break;
            case 21:
                aga agaVar = (aga) this.b;
                kw1 kw1Var = (kw1) this.c;
                if (kw1Var != null) {
                    kw1Var.presentFragment(new PremiumPreviewFragment(0, "select_sender"));
                    agaVar.dismiss();
                    break;
                }
                break;
            case 22:
                ((WindowManager) this.c).removeView(((aga) this.b).C);
                break;
            case 23:
                tja tjaVar = (tja) this.b;
                bm.g((String) this.c);
                m41.b0(tjaVar).k(false).j();
                break;
            case 24:
                ((tja) this.b).g0((TLRPC.TL_attachMenuBot) this.c);
                break;
            case 25:
                nma nmaVar = (nma) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                if (tLObject2 != null) {
                    nmaVar.b2 = (TLRPC.TL_exportedMessageLink) tLObject2;
                    nmaVar.Q0();
                    if (nmaVar.d2) {
                        nmaVar.A0();
                    }
                }
                nmaVar.c2 = false;
                break;
            case 26:
                eqa eqaVar = (eqa) this.b;
                mz8 mz8Var = (mz8) this.c;
                eqaVar.G = null;
                eqaVar.H = null;
                mz8Var.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(220L).setListener(new h39((Object) mz8Var, (byte) 20)).start();
                break;
            case 27:
                j5b j5bVar = (j5b) this.b;
                Runnable[] runnableArr = (Runnable[]) this.c;
                j5bVar.e = !j5bVar.e;
                runnableArr[0].run();
                j5bVar.k(true);
                break;
            case 28:
                kra kraVar = (kra) this.b;
                leb lebVar = (leb) this.c;
                koa koaVar = kraVar.c0;
                if (koaVar != null) {
                    int i8 = lebVar.a;
                    koaVar.b.e(i8, koaVar.d.i(i8));
                    break;
                }
                break;
            default:
                m41.b0(((vpa) this.b).f.y1).Q(R.raw.contact_check, 36, kh6.a0(null, null, 2131742327, ((TLRPC.Chat) this.c).title)).k(true);
                break;
        }
    }

    public /* synthetic */ wx9(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
