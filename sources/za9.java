// default package

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.view.Surface;
import androidx.car.app.IOnDoneCallback;
import androidx.car.app.utils.e;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.CountDownLatch;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tlgen.TLMethod_auth_acceptLoginToken;
import org.telegram.tlgen.TLMethod_messages_startHistoryImport;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class za9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ za9(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:122:0x0325, code lost:
    
        if (r6 == null) goto L102;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        byte b = 4;
        Surface surface = null;
        r6 = null;
        SQLitePreparedStatement sQLitePreparedStatement = null;
        surface = null;
        byte b2 = 3;
        byte b3 = 1;
        switch (this.a) {
            case 0:
                hb9 hb9Var = (hb9) this.b;
                eb9 eb9Var = (eb9) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                if (eb9Var.G || bitmap == null) {
                    return;
                }
                eb9Var.D = bitmap;
                hb9Var.invalidate();
                return;
            case 1:
                ea6 ea6Var = (ea6) this.b;
                al9 al9Var = (al9) this.c;
                String str = (String) this.d;
                if (ea6Var != null) {
                    try {
                        if ((((oa6) ea6Var).b.compareTo(da6.c) >= 0 ? 1 : 0) != 0) {
                            al9Var.a();
                            return;
                        }
                    } catch (a51 e) {
                        Log.e("CarApp.Dispatch", "Serialization failure in ".concat(str), e);
                        return;
                    }
                }
                Log.w("CarApp.Dispatch", "Lifecycle is not at least created when dispatching " + al9Var);
                return;
            case 2:
                IOnDoneCallback iOnDoneCallback = (IOnDoneCallback) this.b;
                String str2 = (String) this.c;
                try {
                    e.d(str2.concat(" onSuccess"), new ve8(iOnDoneCallback, ((al9) this.d).a(), str2, b));
                    return;
                } catch (a51 e2) {
                    e.f(iOnDoneCallback, str2, e2);
                    return;
                } catch (RuntimeException e3) {
                    e.f(iOnDoneCallback, str2, e3);
                    cub.c(e3);
                    return;
                }
            case 3:
                ho9 ho9Var = (ho9) this.b;
                HashMap hashMap = (HashMap) this.c;
                i15 i15Var = (i15) this.d;
                ho9Var.getClass();
                ArrayList arrayList = new ArrayList();
                wn9 wn9Var = ho9Var.d;
                ArrayList arrayList2 = wn9Var.h;
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj;
                    TLRPC.Document document = stargiftattributemodel.document;
                    if (document != null) {
                        e15 e15Var = new e15();
                        long j = document.id;
                        e15Var.a = j;
                        e15Var.b = stargiftattributemodel.name;
                        e15Var.d = document;
                        Integer num = (Integer) wn9Var.o.get(Long.valueOf(j));
                        e15Var.c = num == null ? -1 : num.intValue();
                        Integer[] numArr = new Integer[1];
                        e15Var.f = o6b.y1(stargiftattributemodel.rarity, numArr);
                        e15Var.g = numArr[0];
                        Double d = (Double) hashMap.get(Long.valueOf(stargiftattributemodel.document.id));
                        e15Var.h = d != null ? d.doubleValue() : -1.0d;
                        arrayList.add(e15Var);
                    }
                }
                i15Var.E0(arrayList);
                return;
            case 4:
                ho9 ho9Var2 = (ho9) this.b;
                g16 g16Var = (g16) this.c;
                c8[] c8VarArr = (c8[]) this.d;
                wn9 wn9Var2 = ho9Var2.d;
                g16Var.G0 = true;
                yi2 yi2Var = ho9Var2.s;
                if (yi2Var != null) {
                    yi2Var.a(wn9Var2.o(), true);
                }
                c8 c8Var = c8VarArr[1];
                if (c8Var != null) {
                    c8Var.setChecked(wn9Var2.t);
                }
                c8 c8Var2 = c8VarArr[2];
                if (c8Var2 != null) {
                    c8Var2.setChecked(wn9Var2.u);
                }
                c8 c8Var3 = c8VarArr[3];
                if (c8Var3 != null) {
                    c8Var3.setChecked(wn9Var2.v);
                    return;
                }
                return;
            case 5:
                uk5 uk5Var = (uk5) this.b;
                float[] fArr = (float[]) this.c;
                lp9 lp9Var = (lp9) this.d;
                bi9 bi9Var = uk5Var.j1;
                float d2 = j47.d((bi9Var.computeVerticalScrollRange() - bi9Var.computeVerticalScrollExtent()) - bi9Var.computeVerticalScrollOffset(), bm.M(24.0f), 1.0f, 0.0f);
                if (fArr[0] != d2) {
                    fArr[0] = d2;
                    lp9Var.invalidate();
                    return;
                }
                return;
            case 6:
                ht9 ht9Var = (ht9) this.b;
                g16 g16Var2 = (g16) this.c;
                qw9 qw9Var = (qw9) this.d;
                if (ht9Var.r4 == g16Var2) {
                    ht9Var.r4 = null;
                    if (ht9Var.K3 && ht9Var.q4 == qw9Var && !qw9Var.I.isEmpty()) {
                        ht9Var.Q2();
                        return;
                    }
                    return;
                }
                return;
            case 7:
                ht9 ht9Var2 = (ht9) this.b;
                vl0 vl0Var = (vl0) this.c;
                vl0 vl0Var2 = (vl0) this.d;
                ArrayList arrayList3 = ht9Var2.x4;
                vs9 vs9Var = ht9Var2.v3;
                if (vs9Var == null || vl0Var == null || vl0Var2 == null) {
                    return;
                }
                int indexOf = arrayList3.indexOf(vl0Var);
                int indexOf2 = arrayList3.indexOf(vl0Var2);
                if (indexOf < 0 || indexOf2 < 0) {
                    return;
                }
                while (r8 < arrayList3.size()) {
                    vl0 vl0Var3 = (vl0) arrayList3.get(r8);
                    long j2 = vl0Var3.t;
                    if (j2 != 0) {
                        vs9Var.W(r8, fx9.l((TL_iv.RichText) ht9Var2.u3.get(Long.valueOf(j2))));
                    } else {
                        vs9Var.W(r8, dx9.y(vl0Var3.b));
                    }
                    r8++;
                }
                vs9Var.h0(Math.min(indexOf, indexOf2), Math.max(indexOf, indexOf2));
                return;
            case 8:
                ((ht9) this.b).l5((vl0) this.c, (String) this.d);
                return;
            case 9:
                yw9 yw9Var = (yw9) this.b;
                vl0 vl0Var4 = (vl0) this.c;
                cx9 cx9Var = (cx9) this.d;
                ax9 ax9Var = yw9Var.a.E;
                if (ax9Var != null) {
                    ((rs9) ax9Var).d(vl0Var4, cx9Var.a, cx9Var.b, cx9Var.c, cx9Var.d, cx9Var.e);
                    return;
                }
                return;
            case 10:
                sx9 sx9Var = (sx9) this.b;
                TLObject tLObject = (TLObject) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                String str3 = sx9Var.b;
                int i3 = sx9Var.a;
                if (tLObject != null) {
                    uz6.e0(i3).l1(str3, (TLRPC.Document) tLObject, false);
                } else {
                    sx9Var.a();
                    uz6.e0(i3).l1(str3, null, true);
                    if (tL_error != null) {
                        xw7.f(i3).d(new yc9(sx9Var, tL_error, (byte) 29));
                    }
                }
                sx9Var.a();
                return;
            case 11:
                ty9 ty9Var = (ty9) this.b;
                HandlerThread handlerThread = (HandlerThread) this.c;
                CountDownLatch countDownLatch = (CountDownLatch) this.d;
                try {
                    ty9Var.i();
                    return;
                } finally {
                    handlerThread.quitSafely();
                    countDownLatch.countDown();
                }
            case 12:
                c0a c0aVar = (c0a) this.b;
                yz9 yz9Var = (yz9) this.c;
                File file = (File) this.d;
                zz9 zz9Var = c0aVar.e;
                long j3 = yz9Var.a;
                vwb vwbVar = (vwb) zz9Var;
                synchronized (vwbVar) {
                    if (vwbVar.d) {
                        return;
                    }
                    vwbVar.c.put(Long.valueOf(j3), new twb(file));
                    return;
                }
            case 13:
                c0a c0aVar2 = (c0a) this.b;
                xy9 xy9Var = (xy9) this.c;
                File file2 = (File) this.d;
                Handler handler = c0aVar2.i;
                try {
                    xy9Var.c(file2);
                    c0aVar2.g();
                    long h = xy9Var.h();
                    c0aVar2.m.b("preview snapshot completed: durationMs=" + h + ", size=" + file2.length() + ", elapsedMs=" + c0a.f(c0aVar2.O));
                    handler.post(new qz9(c0aVar2, h, b3));
                    return;
                } catch (Exception e4) {
                    handler.post(new pz9(c0aVar2, e4, b2));
                    return;
                }
            case 14:
                y1a y1aVar = (y1a) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                String str4 = (String) this.d;
                if (tLObject2 instanceof TL_phone.exportedGroupCallInvite) {
                    TL_phone.exportedGroupCallInvite exportedgroupcallinvite = (TL_phone.exportedGroupCallInvite) tLObject2;
                    if (!TextUtils.isEmpty(exportedgroupcallinvite.link)) {
                        y1aVar.i(exportedgroupcallinvite.link, false);
                        return;
                    }
                }
                y1aVar.i(str4, true);
                return;
            case 15:
                y1a y1aVar2 = (y1a) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                TLRPC.ChatFull chatFull = (TLRPC.ChatFull) this.d;
                if (tLObject3 instanceof TLRPC.TL_chatInviteExported) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) tLObject3;
                    if (chatFull != null) {
                        chatFull.exported_invite = tL_chatInviteExported;
                    }
                    y1aVar2.i(tL_chatInviteExported.link, true);
                    return;
                }
                return;
            case 16:
                k2a k2aVar = (k2a) this.b;
                j2a j2aVar = (j2a) this.c;
                Runnable runnable = (Runnable) this.d;
                if (k2aVar.g != j2aVar) {
                    k2aVar.g = j2aVar;
                    o94 o94Var = k2aVar.f;
                    if (o94Var != null) {
                        if (k2aVar.o && j2aVar != null) {
                            surface = j2aVar.getSurface();
                        }
                        o94Var.r1(surface);
                        if (j2aVar != null) {
                            o94 o94Var2 = k2aVar.f;
                            o94Var2.y1();
                            buc bucVar = o94Var2.k0;
                            int i4 = bucVar.a;
                            if (i4 > 0 && (i = bucVar.b) > 0) {
                                j2aVar.a(i4, i);
                            }
                        }
                    }
                }
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 17:
                h4a h4aVar = (h4a) this.b;
                en7 en7Var = (en7) this.c;
                ArrayList arrayList4 = (ArrayList) this.d;
                SQLiteDatabase sQLiteDatabase = en7Var.b;
                try {
                    try {
                        SQLitePreparedStatement executeFast = sQLiteDatabase.executeFast("DELETE FROM saved_dialogs WHERE forumChatId = ?");
                        executeFast.requery();
                        executeFast.bindLong(1, 0L);
                        executeFast.step();
                        executeFast.dispose();
                        sQLitePreparedStatement = sQLiteDatabase.executeFast("REPLACE INTO saved_dialogs VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)");
                        for (int i5 = 0; i5 < arrayList4.size(); i5++) {
                            g4a g4aVar = (g4a) arrayList4.get(i5);
                            sQLitePreparedStatement.requery();
                            sQLitePreparedStatement.bindLong(1, g4aVar.a);
                            sQLitePreparedStatement.bindInteger(2, g4aVar.c());
                            sQLitePreparedStatement.bindInteger(3, g4aVar.c);
                            sQLitePreparedStatement.bindInteger(4, g4aVar.b ? i5 : 999);
                            sQLitePreparedStatement.bindInteger(5, g4aVar.i ? 1 : 0);
                            sQLitePreparedStatement.bindInteger(6, 0);
                            sQLitePreparedStatement.bindInteger(7, 0);
                            sQLitePreparedStatement.bindInteger(8, g4aVar.e);
                            sQLitePreparedStatement.bindLong(9, 0L);
                            sQLitePreparedStatement.bindLong(10, g4aVar.f);
                            sQLitePreparedStatement.bindLong(11, g4aVar.g);
                            sQLitePreparedStatement.bindLong(12, g4aVar.h);
                            sQLitePreparedStatement.step();
                        }
                        sQLitePreparedStatement.dispose();
                    } catch (Exception e5) {
                        zf4.g(e5, true);
                        break;
                    }
                    sQLitePreparedStatement.dispose();
                    bm.g3(new e4a(h4aVar, b3));
                    return;
                } finally {
                }
            case 18:
                m6a m6aVar = (m6a) this.b;
                ArrayList arrayList5 = (ArrayList) this.c;
                HashMap hashMap2 = (HashMap) this.d;
                m6aVar.q = arrayList5;
                m6aVar.r = hashMap2;
                m6aVar.s = true;
                m6aVar.a.k2(arrayList5);
                return;
            case 19:
                w6a w6aVar = (w6a) this.b;
                ArrayList arrayList6 = (ArrayList) this.c;
                ArrayList arrayList7 = (ArrayList) this.d;
                int i6 = w6aVar.d;
                for (int i7 = 0; i7 < arrayList6.size(); i7++) {
                    ot3 q = ot3.q(i6);
                    fc7 fc7Var = (fc7) arrayList6.get(i7);
                    if (fc7Var != null && fc7Var.I0() != null) {
                        bm.g3(new lt3(q, fc7Var.I0(), fc7Var, b3));
                    }
                }
                if (!arrayList7.isEmpty()) {
                    ot3.q(i6).j(arrayList7);
                }
                w6aVar.P = false;
                w6aVar.d(true);
                return;
            case 20:
                b8a b8aVar = (b8a) this.b;
                om3 om3Var = (om3) this.c;
                g16 g16Var3 = (g16) this.d;
                if (znc.h(b8aVar.L0.K0).p()) {
                    om3Var.getMessagesController().n0(true);
                    b8aVar.S();
                    j41.b0(om3Var).c(wi6.M0(2131754481, null)).j();
                } else {
                    new lv8((org.telegram.ui.ActionBar.e) om3Var, 3, true).show();
                }
                g16Var3.v();
                return;
            case 21:
                q8a q8aVar = (q8a) this.b;
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) this.c;
                TLRPC.EncryptedChat encryptedChat2 = (TLRPC.EncryptedChat) this.d;
                if (encryptedChat != null) {
                    q8aVar.getMessagesController().i4(encryptedChat2, false);
                }
                q8aVar.getMessagesStorage().a2(encryptedChat2);
                q8aVar.getNotificationCenter().k(38, encryptedChat2);
                return;
            case 22:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.b;
                kn1 kn1Var = (kn1) this.c;
                fc7 fc7Var2 = (fc7) this.d;
                secretMediaViewer.l0 = (byte) 0;
                secretMediaViewer.J0 = null;
                if (kn1Var != null) {
                    kn1Var.run();
                }
                k9a k9aVar = secretMediaViewer.e;
                if (k9aVar != null) {
                    k9aVar.setLayerType(0, null);
                    secretMediaViewer.e.invalidate();
                    x8a x8aVar = secretMediaViewer.n;
                    TLRPC.Message message = fc7Var2.k;
                    long j4 = message.destroyTimeMillis;
                    long j5 = message.ttl;
                    int i8 = x8a.E;
                    x8aVar.e = false;
                    x8aVar.f = j4;
                    x8aVar.h = j5;
                    x8aVar.n.start();
                    x8aVar.invalidate();
                    if (secretMediaViewer.g1) {
                        secretMediaViewer.c(true, true);
                        return;
                    } else {
                        if (!secretMediaViewer.p1 || pk7.e1().getInt("viewoncehint", 0) >= 3) {
                            return;
                        }
                        secretMediaViewer.m();
                        return;
                    }
                }
                return;
            case 23:
                pia piaVar = (pia) this.b;
                String str5 = (String) this.c;
                Runnable runnable2 = (Runnable) this.d;
                piaVar.w.remove(str5);
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                return;
            case 24:
                fia fiaVar = (fia) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLMethod_messages_startHistoryImport tLMethod_messages_startHistoryImport = (TLMethod_messages_startHistoryImport) this.d;
                gia giaVar = fiaVar.b;
                pia piaVar2 = giaVar.q;
                piaVar2.E.l(giaVar.j);
                if (tL_error2 == null) {
                    piaVar2.getNotificationCenter().k(xw7.x1, Long.valueOf(giaVar.j));
                    return;
                } else {
                    piaVar2.getNotificationCenter().k(xw7.x1, Long.valueOf(giaVar.j), tLMethod_messages_startHistoryImport, tL_error2);
                    return;
                }
            case 25:
                hia hiaVar = (hia) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                Runnable runnable3 = (Runnable) this.d;
                boolean z = tLObject4 instanceof TLRPC.TL_messageMediaDocument;
                iia iiaVar = hiaVar.b;
                if (z) {
                    TLRPC.TL_inputStickerSetItem tL_inputStickerSetItem = new TLRPC.TL_inputStickerSetItem();
                    iiaVar.f = tL_inputStickerSetItem;
                    tL_inputStickerSetItem.document = new TLRPC.TL_inputDocument();
                    TLRPC.TL_inputStickerSetItem tL_inputStickerSetItem2 = iiaVar.f;
                    TLRPC.InputDocument inputDocument = tL_inputStickerSetItem2.document;
                    TLRPC.Document document2 = ((TLRPC.TL_messageMediaDocument) tLObject4).document;
                    inputDocument.id = document2.id;
                    inputDocument.access_hash = document2.access_hash;
                    inputDocument.file_reference = document2.file_reference;
                    String str6 = iiaVar.b;
                    if (str6 == null) {
                        str6 = "";
                    }
                    tL_inputStickerSetItem2.emoji = str6;
                    iiaVar.d = document2.mime_type;
                } else if (iiaVar.e) {
                    iiaVar.d = "application/x-bad-tgsticker";
                }
                runnable3.run();
                return;
            case 26:
                zla zlaVar = (zla) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                TLRPC.TL_authorization tL_authorization = (TLRPC.TL_authorization) this.d;
                SessionsActivity sessionsActivity = zlaVar.k0;
                if (tL_error3 == null) {
                    sessionsActivity.d.remove(tL_authorization);
                    sessionsActivity.e.remove(tL_authorization);
                    sessionsActivity.s0();
                    dma dmaVar = sessionsActivity.a;
                    if (dmaVar != null) {
                        dmaVar.f();
                    }
                    sessionsActivity.q0(true);
                    return;
                }
                return;
            case 27:
                ama amaVar = (ama) this.b;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.c;
                TLRPC.TL_authorization tL_authorization2 = (TLRPC.TL_authorization) this.d;
                SessionsActivity sessionsActivity2 = amaVar.a;
                if (tL_error4 == null) {
                    sessionsActivity2.d.remove(tL_authorization2);
                    sessionsActivity2.e.remove(tL_authorization2);
                    sessionsActivity2.s0();
                    dma dmaVar2 = sessionsActivity2.a;
                    if (dmaVar2 != null) {
                        dmaVar2.f();
                        return;
                    }
                    return;
                }
                return;
            case 28:
                cma cmaVar = (cma) this.b;
                String str7 = (String) this.c;
                ob1 ob1Var = (ob1) this.d;
                try {
                    byte[] decode = Base64.decode(str7.substring(17).replaceAll("\\/", "_").replaceAll("\\+", "-"), 8);
                    TLMethod_auth_acceptLoginToken tLMethod_auth_acceptLoginToken = new TLMethod_auth_acceptLoginToken();
                    tLMethod_auth_acceptLoginToken.token = decode;
                    cmaVar.c.getConnectionsManager().sendRequest(tLMethod_auth_acceptLoginToken, new ze7(cmaVar, ob1Var, (byte) 26));
                    return;
                } catch (Exception e6) {
                    zf4.e("Failed to pass qr code auth", e6);
                    bm.g3(new bma(cmaVar, b3));
                    ob1Var.run();
                    return;
                }
            default:
                kua kuaVar = (kua) this.b;
                String str8 = (String) this.c;
                org.telegram.ui.ActionBar.e eVar = (org.telegram.ui.ActionBar.e) this.d;
                eVar.showDialog(new psa(kuaVar.getContext(), str8, str8, kuaVar.r1, eVar));
                return;
        }
    }
}
