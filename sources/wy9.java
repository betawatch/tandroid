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
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wy9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ wy9(wna wnaVar, TLObject tLObject, Context context) {
        this.a = (byte) 26;
        this.b = wnaVar;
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
                ez9 ez9Var = (ez9) this.b;
                NativeInstance nativeInstance = (NativeInstance) this.c;
                if (!ez9Var.w && ez9Var.P == nativeInstance) {
                    cg4.b("[LivePlayer] broadcast asks to rejoin");
                    ez9Var.Z = true;
                    ez9Var.P.resetGroupInstance(true, false);
                    break;
                }
                break;
            case 1:
                ez9 ez9Var2 = (ez9) this.b;
                ez9Var2.a0 = (String) this.c;
                ez9Var2.N();
                break;
            case 2:
                dz9 dz9Var = (dz9) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                ez9 ez9Var3 = dz9Var.a;
                if (!ez9Var3.w) {
                    if (arrayList.isEmpty()) {
                        ez9Var3.C(true);
                        break;
                    } else if (ez9Var3.y == null) {
                        TLRPC.TL_groupCallParticipant tL_groupCallParticipant = new TLRPC.TL_groupCallParticipant();
                        ez9Var3.y = tL_groupCallParticipant;
                        tL_groupCallParticipant.peer = oj7.s1(ez9Var3.e).y1(ez9Var3.b);
                        ez9Var3.y.video = new TLRPC.TL_groupCallParticipantVideo();
                        TLRPC.TL_groupCallParticipantVideoSourceGroup tL_groupCallParticipantVideoSourceGroup = new TLRPC.TL_groupCallParticipantVideoSourceGroup();
                        tL_groupCallParticipantVideoSourceGroup.semantics = "SIM";
                        int size = arrayList.size();
                        while (b < size) {
                            tL_groupCallParticipantVideoSourceGroup.sources.add(Integer.valueOf(((TL_phone.TL_groupCallStreamChannel) arrayList.get(b)).channel));
                            b++;
                        }
                        ez9Var3.y.video.source_groups.add(tL_groupCallParticipantVideoSourceGroup);
                        TLRPC.GroupCallParticipant groupCallParticipant = ez9Var3.y;
                        groupCallParticipant.video.endpoint = "unified";
                        groupCallParticipant.videoEndpoint = "unified";
                        break;
                    }
                }
                break;
            case 3:
                lz9 lz9Var = (lz9) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                if (!lz9Var.w && lz9Var.P) {
                    cg4.b("[LivePlayer] rejoin failed: " + tL_error.text);
                    lz9Var.K();
                    break;
                }
                break;
            case 4:
                jz9 jz9Var = (jz9) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                lz9 lz9Var2 = jz9Var.a;
                if (!lz9Var2.w) {
                    if (arrayList2.isEmpty()) {
                        lz9Var2.C(true);
                        break;
                    } else {
                        lz9Var2.C(false);
                        if (lz9Var2.y == null) {
                            TLRPC.TL_groupCallParticipant tL_groupCallParticipant2 = new TLRPC.TL_groupCallParticipant();
                            lz9Var2.y = tL_groupCallParticipant2;
                            tL_groupCallParticipant2.peer = oj7.s1(lz9Var2.e).y1(lz9Var2.b);
                            lz9Var2.y.video = new TLRPC.TL_groupCallParticipantVideo();
                            TLRPC.TL_groupCallParticipantVideoSourceGroup tL_groupCallParticipantVideoSourceGroup2 = new TLRPC.TL_groupCallParticipantVideoSourceGroup();
                            tL_groupCallParticipantVideoSourceGroup2.semantics = "SIM";
                            int size2 = arrayList2.size();
                            while (i3 < size2) {
                                Object obj = arrayList2.get(i3);
                                i3++;
                                tL_groupCallParticipantVideoSourceGroup2.sources.add(Integer.valueOf(((TL_phone.TL_groupCallStreamChannel) obj).channel));
                            }
                            lz9Var2.y.video.source_groups.add(tL_groupCallParticipantVideoSourceGroup2);
                            TLRPC.GroupCallParticipant groupCallParticipant2 = lz9Var2.y;
                            groupCallParticipant2.video.endpoint = "unified";
                            groupCallParticipant2.videoEndpoint = "unified";
                            break;
                        }
                    }
                }
                break;
            case 5:
                n2a n2aVar = (n2a) this.b;
                try {
                    SQLitePreparedStatement executeFast = ((cm7) this.c).b.executeFast("DELETE FROM saved_dialogs WHERE forumChatId = ?");
                    executeFast.requery();
                    executeFast.bindLong(1, 0L);
                    executeFast.step();
                    executeFast.dispose();
                } catch (Exception e) {
                    cg4.g(e, true);
                }
                bm.f3(new l2a(n2aVar, b));
                break;
            case 6:
                l4a l4aVar = (l4a) this.b;
                String str = (String) this.c;
                l4aVar.J = str;
                if (l4aVar.r) {
                    l4aVar.f.g(str, true, false, l4aVar.s, l4aVar.w, l4aVar.y, l4aVar.x, -1, 1);
                }
                int i4 = ilc.t0;
                ArrayList arrayList3 = new ArrayList(by2.r(i4).f0);
                l4aVar.E = true;
                int i5 = l4aVar.G;
                l4aVar.G = i5 + 1;
                l4aVar.F = i5;
                l4aVar.f();
                Utilities.g.b(new q01((Object) l4aVar, (Object) str, i5, (Object) arrayList3, i4, (byte) 8));
                break;
            case 7:
                s4a s4aVar = (s4a) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                int i6 = s4aVar.m;
                try {
                    cm7.a0(i6).b.beginTransaction();
                    SQLitePreparedStatement executeFast2 = cm7.a0(i6).b.executeFast("REPLACE INTO hashtag_recent_v2 VALUES(?, ?)");
                    while (true) {
                        if (i2 < arrayList4.size() && i2 != 100) {
                            q4a q4aVar = (q4a) arrayList4.get(i2);
                            executeFast2.requery();
                            executeFast2.bindString(1, q4aVar.a);
                            executeFast2.bindInteger(2, q4aVar.b);
                            executeFast2.step();
                            i2++;
                        }
                    }
                    executeFast2.dispose();
                    if (arrayList4.size() > 100) {
                        SQLitePreparedStatement executeFast3 = cm7.a0(i6).b.executeFast("DELETE FROM hashtag_recent_v2 WHERE id = ?");
                        for (i = 100; i < arrayList4.size(); i++) {
                            executeFast3.requery();
                            executeFast3.bindString(1, ((q4a) arrayList4.get(i)).a);
                            executeFast3.step();
                        }
                        executeFast3.dispose();
                    }
                    cm7.a0(i6).b.commitTransaction();
                    break;
                } catch (Exception e2) {
                    cg4.g(e2, true);
                    return;
                }
                break;
            case 8:
                f6a f6aVar = (f6a) this.b;
                TLRPC.TL_sponsoredPeer tL_sponsoredPeer = (TLRPC.TL_sponsoredPeer) this.c;
                ArrayList arrayList5 = f6aVar.L;
                if (!arrayList5.isEmpty() && (indexOf = arrayList5.indexOf(tL_sponsoredPeer)) >= 0 && (K = f6aVar.K()) < f6aVar.b()) {
                    arrayList5.remove(indexOf);
                    f6aVar.s(K + 1 + indexOf);
                    int size3 = f6aVar.k0.e.size();
                    int size4 = arrayList5.size();
                    if (f6aVar.H0) {
                        size3 = Math.min(3, size3);
                    }
                    if (size4 + size3 <= 0) {
                        f6aVar.s(K);
                        break;
                    }
                }
                break;
            case 9:
                f6a f6aVar2 = (f6a) this.b;
                om3 om3Var = (om3) this.c;
                f6aVar2.S();
                m41.b0(om3Var).c(ki6.M0(2131754481, null)).j();
                break;
            case 10:
                v6a v6aVar = (v6a) this.b;
                TLRPC.Message message2 = (TLRPC.Message) this.c;
                message2.send_state = 2;
                v6aVar.getNotificationCenter().k(23, Integer.valueOf(message2.id));
                v6aVar.getSendMessagesHelper().c0(message2.id);
                v6aVar.getSendMessagesHelper().h0(message2.id, false);
                break;
            case 11:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.b;
                bm8 bm8Var = (bm8) this.c;
                secretMediaViewer.L = false;
                bm8Var.a.v0(false, true);
                break;
            case 12:
                ((SecretMediaViewer) ((rq4) this.b).c).i((File) this.c);
                break;
            case 13:
                ((t7a) this.b).sendAccessibilityEvent((View) this.c, 4);
                break;
            case 14:
                paa paaVar = (paa) this.b;
                e eVar = (e) this.c;
                paaVar.v(null, false, false);
                eVar.presentFragment(new StickersActivity(5, paaVar.M0));
                daa daaVar = paaVar.V1;
                if (daaVar != null) {
                    daaVar.run();
                    break;
                }
                break;
            case 15:
                taa taaVar = (taa) this.b;
                TLObject tLObject = (TLObject) this.c;
                ArrayList arrayList6 = taaVar.T1;
                taaVar.l2 = false;
                taaVar.k2 = false;
                if (tLObject instanceof TLRPC.messages_Messages) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    oj7.s1(taaVar.a).k4(messages_messages.users, false);
                    oj7.s1(taaVar.a).d4(messages_messages.chats, false);
                    ArrayList<TLRPC.Message> arrayList7 = messages_messages.messages;
                    int size5 = arrayList7.size();
                    int i7 = 0;
                    while (i7 < size5) {
                        TLRPC.Message message3 = arrayList7.get(i7);
                        i7++;
                        arrayList6.add(new db7(taaVar.a, message3, false, true));
                    }
                    if ((messages_messages instanceof TLRPC.TL_messages_messagesSlice) && arrayList6.size() < messages_messages.count) {
                        z = true;
                    }
                    taaVar.j2 = z;
                    taaVar.i2 = messages_messages.next_rate;
                } else {
                    taaVar.j2 = false;
                    taaVar.i2 = 0;
                }
                taaVar.f2.O(true);
                break;
            case 16:
                taa taaVar2 = (taa) this.b;
                ArrayList arrayList8 = (ArrayList) this.c;
                taaVar2.A2 = false;
                taaVar2.S1.addAll(arrayList8);
                taaVar2.f2.O(true);
                break;
            case 17:
                nca ncaVar = (nca) this.b;
                String str2 = (String) this.c;
                ncaVar.f = null;
                ada adaVar = ncaVar.h;
                adaVar.R = false;
                adaVar.P.c = str2.toLowerCase();
                adaVar.e();
                break;
            case 18:
                tga tgaVar = (tga) this.b;
                TLRPC.TL_updateShortSentMessage tL_updateShortSentMessage = (TLRPC.TL_updateShortSentMessage) this.c;
                tgaVar.getMessagesController().X3(tL_updateShortSentMessage.pts, tL_updateShortSentMessage.date, tL_updateShortSentMessage.pts_count);
                break;
            case 19:
                tga tgaVar2 = (tga) this.b;
                db7 db7Var = (db7) this.c;
                if (db7Var != null && (message = db7Var.k) != null) {
                    message.reqId = 0;
                    if (message.send_state == 3) {
                        message.send_state = 0;
                        tgaVar2.getNotificationCenter().k(52, Long.valueOf(db7.B0(db7Var.k)), jo4.t(db7Var));
                        break;
                    }
                }
                break;
            case 20:
                iga igaVar = (iga) this.b;
                String str3 = (String) this.c;
                kga kgaVar = igaVar.b;
                HashSet hashSet = kgaVar.c;
                hashSet.remove(str3);
                tga tgaVar3 = kgaVar.q;
                tgaVar3.getNotificationCenter().k(uv7.x1, Long.valueOf(kgaVar.j));
                if (hashSet.isEmpty()) {
                    TLRPC.TL_messages_startHistoryImport tL_messages_startHistoryImport = new TLRPC.TL_messages_startHistoryImport();
                    tL_messages_startHistoryImport.peer = kgaVar.g;
                    tL_messages_startHistoryImport.import_id = kgaVar.k;
                    tgaVar3.getConnectionsManager().sendRequest(tL_messages_startHistoryImport, new jga(kgaVar, tL_messages_startHistoryImport));
                    break;
                }
                break;
            case 21:
                oga ogaVar = (oga) this.b;
                String str4 = (String) this.c;
                HashMap hashMap = ogaVar.a;
                hashMap.remove(str4);
                ogaVar.o.getNotificationCenter().k(uv7.y1, ogaVar.e);
                if (hashMap.isEmpty()) {
                    ogaVar.b();
                    break;
                }
                break;
            case 22:
                dha dhaVar = (dha) this.b;
                gw1 gw1Var = (gw1) this.c;
                if (gw1Var != null) {
                    gw1Var.presentFragment(new PremiumPreviewFragment(0, "select_sender"));
                    dhaVar.dismiss();
                    break;
                }
                break;
            case 23:
                ((WindowManager) this.c).removeView(((dha) this.b).C);
                break;
            case 24:
                cla claVar = (cla) this.b;
                bm.g((String) this.c);
                m41.b0(claVar).k(false).j();
                break;
            case 25:
                ((cla) this.b).h0((TLRPC.TL_attachMenuBot) this.c);
                break;
            case 26:
                wna wnaVar = (wna) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                if (tLObject2 != null) {
                    wnaVar.b2 = (TLRPC.TL_exportedMessageLink) tLObject2;
                    wnaVar.Q0();
                    if (wnaVar.d2) {
                        wnaVar.A0();
                    }
                }
                wnaVar.c2 = false;
                break;
            case 27:
                nra nraVar = (nra) this.b;
                m09 m09Var = (m09) this.c;
                nraVar.G = null;
                nraVar.H = null;
                m09Var.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(220L).setListener(new c19((Object) m09Var, (byte) 21)).start();
                break;
            case 28:
                x6b x6bVar = (x6b) this.b;
                Runnable[] runnableArr = (Runnable[]) this.c;
                x6bVar.e = !x6bVar.e;
                runnableArr[0].run();
                x6bVar.k(true);
                break;
            default:
                tsa tsaVar = (tsa) this.b;
                yfb yfbVar = (yfb) this.c;
                spa spaVar = tsaVar.c0;
                if (spaVar != null) {
                    int i8 = yfbVar.a;
                    spaVar.b.f(i8, spaVar.d.i(i8));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ wy9(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
