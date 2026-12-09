// default package

import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.util.Base64;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.CountDownLatch;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zt9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ zt9(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:343:0x0729  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        SQLitePreparedStatement sQLitePreparedStatement;
        boolean z;
        byte b;
        char c;
        ooa ooaVar;
        long C1;
        ArrayList arrayList;
        String str;
        int i2;
        boolean z2;
        boolean z3;
        String str2;
        TLRPC.Message message;
        int i3 = 8;
        int i4 = 6;
        int i5 = 7;
        byte b2 = 10;
        byte b3 = 24;
        byte b4 = 3;
        String str3 = null;
        boolean z4 = true;
        boolean z5 = true;
        boolean z6 = true;
        switch (this.a) {
            case 0:
                au9 au9Var = (au9) this.b;
                vl0 vl0Var = (vl0) this.c;
                eu9 eu9Var = (eu9) this.d;
                cu9 cu9Var = au9Var.a.E;
                if (cu9Var != null) {
                    ((tp9) cu9Var).d(vl0Var, eu9Var.a, eu9Var.b, eu9Var.c, eu9Var.d, eu9Var.e);
                    return;
                }
                return;
            case 1:
                vu9 vu9Var = (vu9) this.b;
                TLObject tLObject = (TLObject) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                String str4 = vu9Var.b;
                int i6 = vu9Var.a;
                if (tLObject != null) {
                    dy6.d0(i6).k1(str4, (TLRPC.Document) tLObject, false);
                } else {
                    vu9Var.a();
                    dy6.d0(i6).k1(str4, null, true);
                    if (tL_error != null) {
                        dv7.f(i6).d(new hj9(vu9Var, tL_error, (byte) 23));
                    }
                }
                vu9Var.a();
                return;
            case 2:
                vv9 vv9Var = (vv9) this.b;
                HandlerThread handlerThread = (HandlerThread) this.c;
                CountDownLatch countDownLatch = (CountDownLatch) this.d;
                try {
                    vv9Var.i();
                    return;
                } finally {
                    handlerThread.quitSafely();
                    countDownLatch.countDown();
                }
            case 3:
                fx9 fx9Var = (fx9) this.b;
                bx9 bx9Var = (bx9) this.c;
                File file = (File) this.d;
                cx9 cx9Var = fx9Var.e;
                long j = bx9Var.a;
                vsb vsbVar = (vsb) cx9Var;
                synchronized (vsbVar) {
                    if (vsbVar.d) {
                        return;
                    }
                    vsbVar.c.put(Long.valueOf(j), new tsb(file));
                    return;
                }
            case 4:
                fx9 fx9Var2 = (fx9) this.b;
                zv9 zv9Var = (zv9) this.c;
                File file2 = (File) this.d;
                Handler handler = fx9Var2.i;
                try {
                    zv9Var.c(file2);
                    fx9Var2.g();
                    long h = zv9Var.h();
                    fx9Var2.m.b("preview snapshot completed: durationMs=" + h + ", size=" + file2.length() + ", elapsedMs=" + fx9.f(fx9Var2.O));
                    handler.post(new tw9(fx9Var2, h, (byte) 1));
                    return;
                } catch (Exception e) {
                    handler.post(new sw9(fx9Var2, e, b4));
                    return;
                }
            case 5:
                dz9 dz9Var = (dz9) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                String str5 = (String) this.d;
                if (tLObject2 instanceof TL_phone.exportedGroupCallInvite) {
                    TL_phone.exportedGroupCallInvite exportedgroupcallinvite = (TL_phone.exportedGroupCallInvite) tLObject2;
                    if (!TextUtils.isEmpty(exportedgroupcallinvite.link)) {
                        dz9Var.i(exportedgroupcallinvite.link, false);
                        return;
                    }
                }
                dz9Var.i(str5, true);
                return;
            case 6:
                dz9 dz9Var2 = (dz9) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                TLRPC.ChatFull chatFull = (TLRPC.ChatFull) this.d;
                if (tLObject3 instanceof TLRPC.TL_chatInviteExported) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) tLObject3;
                    if (chatFull != null) {
                        chatFull.exported_invite = tL_chatInviteExported;
                    }
                    dz9Var2.i(tL_chatInviteExported.link, true);
                    return;
                }
                return;
            case 7:
                pz9 pz9Var = (pz9) this.b;
                oz9 oz9Var = (oz9) this.c;
                Runnable runnable = (Runnable) this.d;
                if (pz9Var.g != oz9Var) {
                    pz9Var.g = oz9Var;
                    b94 b94Var = pz9Var.f;
                    if (b94Var != null) {
                        b94Var.r1((!pz9Var.o || oz9Var == null) ? null : oz9Var.getSurface());
                        if (oz9Var != null) {
                            b94 b94Var2 = pz9Var.f;
                            b94Var2.y1();
                            zoc zocVar = b94Var2.k0;
                            int i7 = zocVar.a;
                            if (i7 > 0 && (i = zocVar.b) > 0) {
                                oz9Var.a(i7, i);
                            }
                        }
                    }
                }
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 8:
                int i8 = 2;
                k1a k1aVar = (k1a) this.b;
                ml7 ml7Var = (ml7) this.c;
                ArrayList arrayList2 = (ArrayList) this.d;
                SQLiteDatabase sQLiteDatabase = ml7Var.b;
                try {
                    SQLitePreparedStatement executeFast = sQLiteDatabase.executeFast("DELETE FROM saved_dialogs WHERE forumChatId = ?");
                    executeFast.requery();
                    executeFast.bindLong(1, 0L);
                    executeFast.step();
                    executeFast.dispose();
                    SQLitePreparedStatement executeFast2 = sQLiteDatabase.executeFast("REPLACE INTO saved_dialogs VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)");
                    int i9 = 0;
                    while (i9 < arrayList2.size()) {
                        try {
                            j1a j1aVar = (j1a) arrayList2.get(i9);
                            executeFast2.requery();
                            executeFast2.bindLong(1, j1aVar.a);
                            int i10 = i8;
                            executeFast2.bindInteger(i10, j1aVar.c());
                            executeFast2.bindInteger(3, j1aVar.c);
                            executeFast2.bindInteger(4, j1aVar.b ? i9 : 999);
                            executeFast2.bindInteger(5, j1aVar.i ? 1 : 0);
                            executeFast2.bindInteger(i4, 0);
                            executeFast2.bindInteger(i5, 0);
                            executeFast2.bindInteger(i3, j1aVar.e);
                            executeFast2.bindLong(9, 0L);
                            executeFast2.bindLong(10, j1aVar.f);
                            executeFast2.bindLong(11, j1aVar.g);
                            executeFast2.bindLong(12, j1aVar.h);
                            executeFast2.step();
                            i9++;
                            i8 = i10;
                            i3 = 8;
                            i4 = 6;
                            i5 = 7;
                        } catch (Exception e2) {
                            e = e2;
                            sQLitePreparedStatement = executeFast2;
                            z = true;
                            try {
                                mf4.g(e, z);
                                b = z;
                                if (sQLitePreparedStatement != null) {
                                    sQLitePreparedStatement.dispose();
                                    b = z;
                                }
                                bm.f3(new i1a(k1aVar, b));
                                return;
                            } catch (Throwable th) {
                                th = th;
                                if (sQLitePreparedStatement != null) {
                                    sQLitePreparedStatement.dispose();
                                }
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            sQLitePreparedStatement = executeFast2;
                            if (sQLitePreparedStatement != null) {
                            }
                            throw th;
                        }
                    }
                    executeFast2.dispose();
                    executeFast2.dispose();
                    b = 1;
                } catch (Exception e3) {
                    e = e3;
                    z = true;
                    sQLitePreparedStatement = null;
                } catch (Throwable th3) {
                    th = th3;
                    sQLitePreparedStatement = null;
                }
                bm.f3(new i1a(k1aVar, b));
                return;
            case 9:
                p3a p3aVar = (p3a) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                HashMap hashMap = (HashMap) this.d;
                p3aVar.q = arrayList3;
                p3aVar.r = hashMap;
                p3aVar.s = true;
                p3aVar.a.Y1(arrayList3);
                return;
            case 10:
                y3a y3aVar = (y3a) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                ArrayList arrayList5 = (ArrayList) this.d;
                int i11 = y3aVar.d;
                for (int i12 = 0; i12 < arrayList4.size(); i12++) {
                    ws3 q = ws3.q(i11);
                    pa7 pa7Var = (pa7) arrayList4.get(i12);
                    if (pa7Var != null && pa7Var.F0() != null) {
                        bm.f3(new ts3(q, pa7Var.F0(), pa7Var, (byte) 1));
                    }
                }
                if (!arrayList5.isEmpty()) {
                    ws3.q(i11).j(arrayList5);
                }
                y3aVar.P = false;
                y3aVar.d(true);
                return;
            case 11:
                d5a d5aVar = (d5a) this.b;
                bm3 bm3Var = (bm3) this.c;
                wz5 wz5Var = (wz5) this.d;
                if (njc.h(d5aVar.L0.K0).p()) {
                    bm3Var.getMessagesController().n0(true);
                    d5aVar.S();
                    m41.b0(bm3Var).c(kh6.M0(2131754481, null)).j();
                } else {
                    new ys8((e) bm3Var, 3, true).show();
                }
                wz5Var.v();
                return;
            case 12:
                t5a t5aVar = (t5a) this.b;
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) this.c;
                TLRPC.EncryptedChat encryptedChat2 = (TLRPC.EncryptedChat) this.d;
                if (encryptedChat != null) {
                    c = 0;
                    t5aVar.getMessagesController().g4(encryptedChat2, false);
                } else {
                    c = 0;
                }
                t5aVar.getMessagesStorage().Y1(encryptedChat2);
                dv7 notificationCenter = t5aVar.getNotificationCenter();
                Object[] objArr = new Object[1];
                objArr[c] = encryptedChat2;
                notificationCenter.k(38, objArr);
                return;
            case 13:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.b;
                rn1 rn1Var = (rn1) this.c;
                pa7 pa7Var2 = (pa7) this.d;
                secretMediaViewer.l0 = (byte) 0;
                secretMediaViewer.J0 = null;
                if (rn1Var != null) {
                    rn1Var.run();
                }
                pu puVar = secretMediaViewer.e;
                if (puVar != null) {
                    puVar.setLayerType(0, null);
                    secretMediaViewer.e.invalidate();
                    a6a a6aVar = secretMediaViewer.n;
                    TLRPC.Message message2 = pa7Var2.k;
                    long j2 = message2.destroyTimeMillis;
                    long j3 = message2.ttl;
                    int i13 = a6a.E;
                    a6aVar.e = false;
                    a6aVar.f = j2;
                    a6aVar.h = j3;
                    a6aVar.n.start();
                    a6aVar.invalidate();
                    if (secretMediaViewer.g1) {
                        secretMediaViewer.c(true, true);
                        return;
                    } else {
                        if (!secretMediaViewer.p1 || xi7.e1().getInt("viewoncehint", 0) >= 3) {
                            return;
                        }
                        secretMediaViewer.m();
                        return;
                    }
                }
                return;
            case 14:
                qfa qfaVar = (qfa) this.b;
                String str6 = (String) this.c;
                Runnable runnable2 = (Runnable) this.d;
                qfaVar.w.remove(str6);
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                return;
            case 15:
                gfa gfaVar = (gfa) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLRPC.TL_messages_startHistoryImport tL_messages_startHistoryImport = (TLRPC.TL_messages_startHistoryImport) this.d;
                hfa hfaVar = gfaVar.b;
                qfa qfaVar2 = hfaVar.q;
                qfaVar2.E.l(hfaVar.j);
                if (tL_error2 == null) {
                    qfaVar2.getNotificationCenter().k(dv7.x1, Long.valueOf(hfaVar.j));
                    return;
                } else {
                    qfaVar2.getNotificationCenter().k(dv7.x1, Long.valueOf(hfaVar.j), tL_messages_startHistoryImport, tL_error2);
                    return;
                }
            case 16:
                ifa ifaVar = (ifa) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                Runnable runnable3 = (Runnable) this.d;
                boolean z7 = tLObject4 instanceof TLRPC.TL_messageMediaDocument;
                jfa jfaVar = ifaVar.b;
                if (z7) {
                    TLRPC.TL_inputStickerSetItem tL_inputStickerSetItem = new TLRPC.TL_inputStickerSetItem();
                    jfaVar.f = tL_inputStickerSetItem;
                    tL_inputStickerSetItem.document = new TLRPC.TL_inputDocument();
                    TLRPC.TL_inputStickerSetItem tL_inputStickerSetItem2 = jfaVar.f;
                    TLRPC.InputDocument inputDocument = tL_inputStickerSetItem2.document;
                    TLRPC.Document document = ((TLRPC.TL_messageMediaDocument) tLObject4).document;
                    inputDocument.id = document.id;
                    inputDocument.access_hash = document.access_hash;
                    inputDocument.file_reference = document.file_reference;
                    String str7 = jfaVar.b;
                    if (str7 == null) {
                        str7 = "";
                    }
                    tL_inputStickerSetItem2.emoji = str7;
                    jfaVar.d = document.mime_type;
                } else if (jfaVar.e) {
                    jfaVar.d = "application/x-bad-tgsticker";
                }
                runnable3.run();
                return;
            case 17:
                tia tiaVar = (tia) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                TLRPC.TL_authorization tL_authorization = (TLRPC.TL_authorization) this.d;
                SessionsActivity sessionsActivity = tiaVar.k0;
                if (tL_error3 == null) {
                    sessionsActivity.d.remove(tL_authorization);
                    sessionsActivity.e.remove(tL_authorization);
                    sessionsActivity.r0();
                    xia xiaVar = sessionsActivity.a;
                    if (xiaVar != null) {
                        xiaVar.f();
                    }
                    sessionsActivity.p0(true);
                    return;
                }
                return;
            case 18:
                uia uiaVar = (uia) this.b;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.c;
                TLRPC.TL_authorization tL_authorization2 = (TLRPC.TL_authorization) this.d;
                SessionsActivity sessionsActivity2 = uiaVar.a;
                if (tL_error4 == null) {
                    sessionsActivity2.d.remove(tL_authorization2);
                    sessionsActivity2.e.remove(tL_authorization2);
                    sessionsActivity2.r0();
                    xia xiaVar2 = sessionsActivity2.a;
                    if (xiaVar2 != null) {
                        xiaVar2.f();
                        return;
                    }
                    return;
                }
                return;
            case 19:
                wia wiaVar = (wia) this.b;
                String str8 = (String) this.c;
                ob1 ob1Var = (ob1) this.d;
                try {
                    byte[] decode = Base64.decode(str8.substring(17).replaceAll("\\/", "_").replaceAll("\\+", "-"), 8);
                    TLRPC.TL_auth_acceptLoginToken tL_auth_acceptLoginToken = new TLRPC.TL_auth_acceptLoginToken();
                    tL_auth_acceptLoginToken.token = decode;
                    wiaVar.c.getConnectionsManager().sendRequest(tL_auth_acceptLoginToken, new qr7(wiaVar, ob1Var, (byte) 24));
                    return;
                } catch (Exception e4) {
                    mf4.e("Failed to pass qr code auth", e4);
                    bm.f3(new via(wiaVar, (byte) 1));
                    ob1Var.run();
                    return;
                }
            case 20:
                kra kraVar = (kra) this.b;
                String str9 = (String) this.c;
                e eVar = (e) this.d;
                eVar.showDialog(new ppa(kraVar.getContext(), str9, str9, kraVar.I1, eVar));
                return;
            case 21:
                kra kraVar2 = (kra) this.b;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.c;
                wz5 wz5Var2 = (wz5) this.d;
                dk.P(kraVar2.getContext(), null, kraVar2.I1, new aoa(kraVar2, storyItem));
                wz5Var2.v();
                return;
            case 22:
                xpa xpaVar = (xpa) this.b;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.c;
                TLObject tLObject5 = (TLObject) this.d;
                kra kraVar3 = xpaVar.r;
                xpaVar.n = 0;
                int b5 = xpaVar.b();
                if (tL_error5 == null) {
                    TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) tLObject5;
                    kraVar3.y1.getMessagesController().d4(messages_chats.chats, false);
                    xpaVar.h = messages_chats.chats.isEmpty() || messages_chats.chats.size() != 100;
                    xpaVar.d.addAll(messages_chats.chats);
                } else {
                    xpaVar.h = true;
                }
                int i14 = 0;
                while (true) {
                    eqa[] eqaVarArr = kraVar3.n0;
                    if (i14 >= eqaVarArr.length) {
                        xpaVar.e = false;
                        xpaVar.f = true;
                        xpaVar.f();
                        return;
                    } else {
                        eqa eqaVar = eqaVarArr[i14];
                        if (eqaVar.F == 6 && (ooaVar = eqaVar.h) != null && (xpaVar.f || b5 == 0)) {
                            kraVar3.j(ooaVar, 0, null);
                        }
                        i14++;
                    }
                }
                break;
            case 23:
                cqa cqaVar = (cqa) this.b;
                String str10 = (String) this.c;
                ArrayList arrayList6 = (ArrayList) this.d;
                String str11 = " ";
                e eVar2 = cqaVar.s.y1;
                String lowerCase = str10.trim().toLowerCase();
                if (lowerCase.length() == 0) {
                    bm.f3(new zt9(cqaVar, new ArrayList(), new ArrayList(), b3));
                    return;
                }
                String S0 = kh6.D0().S0(lowerCase, true, false);
                if (lowerCase.equals(S0) || S0.length() == 0) {
                    S0 = null;
                }
                int i15 = (S0 != null ? 1 : 0) + 1;
                String[] strArr = new String[i15];
                strArr[0] = lowerCase;
                if (S0 != null) {
                    strArr[1] = S0;
                }
                ArrayList arrayList7 = new ArrayList();
                ArrayList arrayList8 = new ArrayList();
                int size = arrayList6.size();
                int i16 = 0;
                while (i16 < size) {
                    TLObject tLObject6 = (TLObject) arrayList6.get(i16);
                    if (tLObject6 instanceof TLRPC.ChatParticipant) {
                        C1 = ((TLRPC.ChatParticipant) tLObject6).user_id;
                    } else {
                        if (tLObject6 instanceof TLRPC.ChannelParticipant) {
                            C1 = pa7.C1(((TLRPC.ChannelParticipant) tLObject6).peer);
                        }
                        arrayList = arrayList6;
                        str = str11;
                        i16++;
                        arrayList6 = arrayList;
                        str11 = str;
                        z4 = true;
                    }
                    TLRPC.User X1 = eVar2.getMessagesController().X1(Long.valueOf(C1));
                    if (X1.id != eVar2.getUserConfig().e()) {
                        String lowerCase2 = bkc.r(X1).toLowerCase();
                        arrayList = arrayList6;
                        String S02 = kh6.D0().S0(lowerCase2, z4, false);
                        if (lowerCase2.equals(S02)) {
                            S02 = null;
                        }
                        int i17 = 0;
                        boolean z8 = false;
                        while (i17 < i15) {
                            String str12 = strArr[i17];
                            if (lowerCase2.startsWith(str12) || op9.t(str11, str12, lowerCase2) || (S02 != null && (S02.startsWith(str12) || op9.t(str11, str12, S02)))) {
                                i2 = i17;
                                z2 = true;
                            } else {
                                i2 = i17;
                                String p = bkc.p(X1);
                                z2 = (p == null || !p.startsWith(str12)) ? z8 : 2;
                            }
                            str = str11;
                            if (z2) {
                                if (z2) {
                                    arrayList7.add(bm.s0(X1.first_name, X1.last_name, str12));
                                } else {
                                    arrayList7.add(bm.s0("@" + bkc.p(X1), null, "@" + str12));
                                }
                                arrayList8.add(tLObject6);
                                i16++;
                                arrayList6 = arrayList;
                                str11 = str;
                                z4 = true;
                            } else {
                                z8 = z2;
                                i17 = i2 + 1;
                                str11 = str;
                            }
                        }
                        str = str11;
                        i16++;
                        arrayList6 = arrayList;
                        str11 = str;
                        z4 = true;
                    }
                    arrayList = arrayList6;
                    str = str11;
                    i16++;
                    arrayList6 = arrayList;
                    str11 = str;
                    z4 = true;
                }
                bm.f3(new zt9(cqaVar, arrayList7, arrayList8, (byte) 24));
                return;
            case 24:
                cqa cqaVar2 = (cqa) this.b;
                ArrayList arrayList9 = (ArrayList) this.c;
                ArrayList arrayList10 = (ArrayList) this.d;
                kra kraVar4 = cqaVar2.s;
                if (kraVar4.Y0) {
                    cqaVar2.d = arrayList9;
                    cqaVar2.r--;
                    if (!we2.T(cqaVar2.n)) {
                        ArrayList arrayList11 = cqaVar2.e.g;
                        arrayList11.clear();
                        arrayList11.addAll(arrayList10);
                    }
                    if (cqaVar2.r == 0) {
                        int i18 = 0;
                        while (true) {
                            eqa[] eqaVarArr2 = kraVar4.n0;
                            if (i18 < eqaVarArr2.length) {
                                eqa eqaVar2 = eqaVarArr2[i18];
                                if (eqaVar2.F == 7) {
                                    if (cqaVar2.h == 0) {
                                        eqaVar2.w.e(false, true);
                                    } else {
                                        kraVar4.j(eqaVar2.h, 0, null);
                                    }
                                }
                                i18++;
                            }
                        }
                    }
                    cqaVar2.f();
                    return;
                }
                return;
            case 25:
                gqa gqaVar = (gqa) this.b;
                String str13 = (String) this.c;
                ArrayList arrayList12 = (ArrayList) this.d;
                gqaVar.getClass();
                String lowerCase3 = str13.trim().toLowerCase();
                if (lowerCase3.length() == 0) {
                    bm.f3(new fqa((Object) gqaVar, (Object) new ArrayList(), (byte) (z6 ? 1 : 0)));
                    return;
                }
                String S03 = kh6.D0().S0(lowerCase3, true, false);
                if (!lowerCase3.equals(S03) && S03.length() != 0) {
                    str3 = S03;
                }
                int i19 = (str3 != null ? 1 : 0) + 1;
                String[] strArr2 = new String[i19];
                strArr2[0] = lowerCase3;
                if (str3 != null) {
                    strArr2[1] = str3;
                }
                ArrayList arrayList13 = new ArrayList();
                for (int i20 = 0; i20 < arrayList12.size(); i20++) {
                    pa7 pa7Var3 = (pa7) arrayList12.get(i20);
                    int i21 = 0;
                    while (true) {
                        if (i21 < i19) {
                            String str14 = strArr2[i21];
                            String J0 = pa7Var3.J0();
                            if (J0 != null && J0.length() != 0) {
                                if (J0.toLowerCase().contains(str14)) {
                                    arrayList13.add(pa7Var3);
                                } else if (gqaVar.r == 4) {
                                    int i22 = pa7Var3.D;
                                    TLRPC.Message message3 = pa7Var3.k;
                                    TLRPC.Document document2 = i22 == 0 ? pa7.o1(message3).webpage.document : pa7.o1(message3).document;
                                    int i23 = 0;
                                    while (true) {
                                        if (i23 < document2.attributes.size()) {
                                            TLRPC.DocumentAttribute documentAttribute = document2.attributes.get(i23);
                                            if (documentAttribute instanceof TLRPC.TL_documentAttributeAudio) {
                                                String str15 = documentAttribute.performer;
                                                z3 = str15 != null ? str15.toLowerCase().contains(str14) : false;
                                                if (!z3 && (str2 = documentAttribute.title) != null) {
                                                    z3 = str2.toLowerCase().contains(str14);
                                                }
                                            } else {
                                                i23++;
                                            }
                                        } else {
                                            z3 = false;
                                        }
                                    }
                                    if (z3) {
                                        arrayList13.add(pa7Var3);
                                    }
                                } else {
                                    continue;
                                }
                            }
                            i21++;
                        }
                    }
                }
                bm.f3(new fqa((Object) gqaVar, (Object) arrayList13, (byte) (z5 ? 1 : 0)));
                return;
            case 26:
                qta qtaVar = (qta) this.b;
                boolean[] zArr = (boolean[]) this.c;
                le7 le7Var = (le7) this.d;
                if (zArr[0]) {
                    return;
                }
                zArr[0] = true;
                qtaVar.g = false;
                qtaVar.a();
                le7Var.run();
                return;
            case 27:
                dya dyaVar = (dya) this.b;
                jc6 jc6Var = (jc6) this.c;
                ClickableSpan clickableSpan = (ClickableSpan) this.d;
                hc6 hc6Var = dyaVar.H;
                if (hc6Var == null || dyaVar.I != jc6Var) {
                    return;
                }
                hc6Var.a(clickableSpan);
                dyaVar.I = null;
                dyaVar.y.e(true);
                return;
            case 28:
                h3b h3bVar = (h3b) this.b;
                Long l = (Long) this.c;
                h3bVar.X1(l.longValue(), new cg7(h3bVar, l, (d25[]) this.d, b2));
                return;
            default:
                h3b h3bVar2 = (h3b) this.b;
                TLObject tLObject7 = (TLObject) this.c;
                pa7 pa7Var4 = (pa7) this.d;
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject7;
                xi7.s1(h3bVar2.a).k4(messages_messages.users, false);
                xi7.s1(h3bVar2.a).d4(messages_messages.chats, false);
                h3bVar2.D2 = true;
                h3bVar2.C2 = false;
                if (h3bVar2.h3 != null && (message = pa7Var4.k) != null) {
                    TLRPC.MessageAction messageAction = message.action;
                    if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                        ((TLRPC.TL_messageActionStarGift) messageAction).saved = !r2.booleanValue();
                    } else if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                        ((TLRPC.TL_messageActionStarGiftUnique) messageAction).saved = !r2.booleanValue();
                    }
                }
                h3bVar2.g2(pa7Var4, null);
                return;
        }
    }
}
