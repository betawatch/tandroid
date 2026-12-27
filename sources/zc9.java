// default package

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import android.util.Log;
import android.view.Surface;
import androidx.car.app.IOnDoneCallback;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.CountDownLatch;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zc9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ zc9(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:115:0x02ba, code lost:
    
        if (r10 == null) goto L93;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0570  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x0575  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x066e  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x067d  */
    /* JADX WARN: Removed duplicated region for block: B:353:0x0696  */
    /* JADX WARN: Removed duplicated region for block: B:373:0x06c8  */
    /* JADX WARN: Removed duplicated region for block: B:391:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r11v0, types: [byte] */
    /* JADX WARN: Type inference failed for: r11v4, types: [int] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        vh9 vh9Var;
        String str;
        int i;
        String str2;
        lh9 lh9Var;
        int i2;
        int i3;
        NativeByteBuffer nativeByteBuffer;
        int i4;
        byte b = 9;
        int i5 = 8;
        byte b2 = 4;
        byte b3 = 3;
        SQLitePreparedStatement sQLitePreparedStatement = null;
        r10 = null;
        SQLitePreparedStatement sQLitePreparedStatement2 = null;
        r10 = null;
        Surface surface = null;
        sQLitePreparedStatement = null;
        sQLitePreparedStatement = null;
        sQLitePreparedStatement = null;
        int i6 = 0;
        int i7 = 0;
        byte b4 = 1;
        switch (this.a) {
            case 0:
                gd9 gd9Var = (gd9) this.b;
                gd9Var.Y = new ad9((e) this.c, (TL_wallet.card) this.d, i6);
                gd9Var.dismiss();
                return;
            case 1:
                hh9 hh9Var = (hh9) this.b;
                eg9 eg9Var = (eg9) this.c;
                ArrayList<t8c> arrayList = (ArrayList) this.d;
                TLRPC.TL_shareThemeBackdrops tL_shareThemeBackdrops = eg9Var.b;
                ArrayList<t8c> arrayList2 = tL_shareThemeBackdrops != null ? tL_shareThemeBackdrops.backdrops : null;
                if (arrayList2 == null || arrayList2 == arrayList || (vh9Var = hh9Var.d) == null || hh9Var.isFinished) {
                    return;
                }
                th9 th9Var = vh9Var.n;
                if (th9Var != null && th9Var.a == 0 && (i3 = th9Var.f) >= 0) {
                    String[] strArr = y51.a;
                    if (i3 < strArr.length) {
                        str = strArr[i3];
                        i = vh9Var.Q7;
                        if (i >= 0) {
                            String[] strArr2 = y51.a;
                            if (i < strArr2.length) {
                                str2 = strArr2[i];
                                if (y51.a(arrayList2)) {
                                    if (str2 != null) {
                                        i2 = 0;
                                        while (true) {
                                            String[] strArr3 = y51.a;
                                            if (i2 < strArr3.length) {
                                                if (!str2.equals(strArr3[i2])) {
                                                    i2++;
                                                }
                                            }
                                        }
                                        vh9Var.Q7 = i2;
                                        if (str != null) {
                                            if (vh9Var.r != null) {
                                                vh9Var.r = null;
                                                vh9Var.s = 1.0f;
                                            }
                                            while (true) {
                                                String[] strArr4 = y51.a;
                                                if (i6 >= strArr4.length) {
                                                    i6 = vh9.J9;
                                                } else if (!str.equals(strArr4[i6])) {
                                                    i6++;
                                                }
                                            }
                                            vh9Var.n = vh9.t(i6);
                                            zl8 zl8Var = vh9Var.c;
                                            if (zl8Var != null) {
                                                ((hh9) zl8Var.b).h0();
                                            }
                                        }
                                        vh9Var.invalidate();
                                    }
                                    i2 = vh9.J9;
                                    vh9Var.Q7 = i2;
                                    if (str != null) {
                                    }
                                    vh9Var.invalidate();
                                }
                                lh9Var = hh9Var.e;
                                if (lh9Var == null || lh9Var.I) {
                                    return;
                                }
                                if (lh9Var.H) {
                                    lh9Var.j();
                                    return;
                                }
                                if (lh9Var.y) {
                                    return;
                                }
                                TLRPC.ShareTheme shareTheme = lh9Var.L;
                                if (!(shareTheme instanceof TLRPC.TL_shareThemeEmojiBackdrop) || (((TLRPC.TL_shareThemeEmojiBackdrop) shareTheme).flags & 1) == 0) {
                                    return;
                                }
                                lh9Var.a(shareTheme);
                                return;
                            }
                        }
                        str2 = null;
                        if (y51.a(arrayList2)) {
                        }
                        lh9Var = hh9Var.e;
                        if (lh9Var == null) {
                            return;
                        } else {
                            return;
                        }
                    }
                }
                str = null;
                i = vh9Var.Q7;
                if (i >= 0) {
                }
                str2 = null;
                if (y51.a(arrayList2)) {
                }
                lh9Var = hh9Var.e;
                if (lh9Var == null) {
                }
                break;
            case 2:
                vh9 vh9Var2 = (vh9) this.b;
                sh9 sh9Var = (sh9) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                if (sh9Var.G || bitmap == null) {
                    return;
                }
                sh9Var.D = bitmap;
                vh9Var2.invalidate();
                return;
            case 3:
                xf6 xf6Var = (xf6) this.b;
                nr9 nr9Var = (nr9) this.c;
                String str3 = (String) this.d;
                if (xf6Var != null) {
                    try {
                        if ((((hg6) xf6Var).b.compareTo(wf6.c) >= 0 ? 1 : null) != null) {
                            nr9Var.a();
                            return;
                        }
                    } catch (o61 e) {
                        Log.e("CarApp.Dispatch", "Serialization failure in ".concat(str3), e);
                        return;
                    }
                }
                Log.w("CarApp.Dispatch", "Lifecycle is not at least created when dispatching " + nr9Var);
                return;
            case 4:
                IOnDoneCallback iOnDoneCallback = (IOnDoneCallback) this.b;
                String str4 = (String) this.c;
                try {
                    androidx.car.app.utils.e.d(str4.concat(" onSuccess"), new fl8(iOnDoneCallback, ((nr9) this.d).a(), str4, b2));
                    return;
                } catch (RuntimeException e2) {
                    androidx.car.app.utils.e.f(iOnDoneCallback, str4, e2);
                    zwd.j(e2);
                    return;
                } catch (o61 e3) {
                    androidx.car.app.utils.e.f(iOnDoneCallback, str4, e3);
                    return;
                }
            case 5:
                uu9 uu9Var = (uu9) this.b;
                y66 y66Var = (y66) this.c;
                c8[] c8VarArr = (c8[]) this.d;
                ju9 ju9Var = uu9Var.d;
                y66Var.J0 = true;
                wk2 wk2Var = uu9Var.s;
                if (wk2Var != null) {
                    wk2Var.a(ju9Var.o(), true);
                }
                c8 c8Var = c8VarArr[1];
                if (c8Var != null) {
                    c8Var.setChecked(ju9Var.t);
                }
                c8 c8Var2 = c8VarArr[2];
                if (c8Var2 != null) {
                    c8Var2.setChecked(ju9Var.u);
                }
                c8 c8Var3 = c8VarArr[3];
                if (c8Var3 != null) {
                    c8Var3.setChecked(ju9Var.v);
                    return;
                }
                return;
            case 6:
                ArrayList arrayList3 = (ArrayList) this.b;
                at7 at7Var = (at7) this.c;
                hu9 hu9Var = (hu9) this.d;
                try {
                    int size = arrayList3.size();
                    int i8 = 8;
                    while (i7 < size) {
                        Object obj = arrayList3.get(i7);
                        i7++;
                        i8 += ((TL_stars.StarGiftAttribute) obj).getObjectSize();
                    }
                    nativeByteBuffer = new NativeByteBuffer(i8);
                    try {
                        try {
                            Vector.serialize(nativeByteBuffer, arrayList3);
                            sQLitePreparedStatement = at7Var.b.executeFast("REPLACE INTO star_gift_attributes VALUES(0, ?, ?)");
                            sQLitePreparedStatement.bindByteBuffer(1, nativeByteBuffer);
                            sQLitePreparedStatement.bindLong(2, hu9Var.a);
                            sQLitePreparedStatement.step();
                            sQLitePreparedStatement.dispose();
                        } catch (Exception e4) {
                            e = e4;
                            mk4.g(e, true);
                            if (sQLitePreparedStatement != null) {
                                sQLitePreparedStatement.dispose();
                            }
                            if (nativeByteBuffer == null) {
                                return;
                            }
                            nativeByteBuffer.reuse();
                            return;
                        }
                    } catch (Throwable th) {
                        th = th;
                        if (sQLitePreparedStatement != null) {
                            sQLitePreparedStatement.dispose();
                        }
                        if (nativeByteBuffer != null) {
                            nativeByteBuffer.reuse();
                        }
                        throw th;
                    }
                } catch (Exception e5) {
                    e = e5;
                    nativeByteBuffer = null;
                } catch (Throwable th2) {
                    th = th2;
                    nativeByteBuffer = null;
                    if (sQLitePreparedStatement != null) {
                    }
                    if (nativeByteBuffer != null) {
                    }
                    throw th;
                }
                nativeByteBuffer.reuse();
                return;
            case 7:
                zp5 zp5Var = (zp5) this.b;
                float[] fArr = (float[]) this.c;
                zv9 zv9Var = (zv9) this.d;
                oo9 oo9Var = zp5Var.m1;
                float y = qz6.y((oo9Var.computeVerticalScrollRange() - oo9Var.computeVerticalScrollExtent()) - oo9Var.computeVerticalScrollOffset(), an.M(24.0f), 1.0f, 0.0f);
                if (fArr[0] != y) {
                    fArr[0] = y;
                    zv9Var.invalidate();
                    return;
                }
                return;
            case 8:
                uz9 uz9Var = (uz9) this.b;
                y66 y66Var2 = (y66) this.c;
                c3a c3aVar = (c3a) this.d;
                if (uz9Var.u4 == y66Var2) {
                    uz9Var.u4 = null;
                    if (uz9Var.N3 && uz9Var.t4 == c3aVar && !c3aVar.L.isEmpty()) {
                        uz9Var.R2();
                        return;
                    }
                    return;
                }
                return;
            case 9:
                uz9 uz9Var2 = (uz9) this.b;
                jn0 jn0Var = (jn0) this.c;
                jn0 jn0Var2 = (jn0) this.d;
                ArrayList arrayList4 = uz9Var2.A4;
                iz9 iz9Var = uz9Var2.y3;
                if (iz9Var == null || jn0Var == null || jn0Var2 == null) {
                    return;
                }
                int indexOf = arrayList4.indexOf(jn0Var);
                int indexOf2 = arrayList4.indexOf(jn0Var2);
                if (indexOf < 0 || indexOf2 < 0) {
                    return;
                }
                for (int i9 = 0; i9 < arrayList4.size(); i9++) {
                    jn0 jn0Var3 = (jn0) arrayList4.get(i9);
                    long j = jn0Var3.t;
                    if (j != 0) {
                        iz9Var.W(i9, r3a.l((TL_iv.RichText) uz9Var2.x3.get(Long.valueOf(j))));
                    } else {
                        iz9Var.W(i9, p3a.y(jn0Var3.b));
                    }
                }
                iz9Var.h0(Math.min(indexOf, indexOf2), Math.max(indexOf, indexOf2));
                return;
            case 10:
                ((uz9) this.b).m5((jn0) this.c, (String) this.d);
                return;
            case 11:
                k3a k3aVar = (k3a) this.b;
                jn0 jn0Var4 = (jn0) this.c;
                o3a o3aVar = (o3a) this.d;
                m3a m3aVar = k3aVar.a.H;
                if (m3aVar != null) {
                    ((ez9) m3aVar).d(jn0Var4, o3aVar.a, o3aVar.b, o3aVar.c, o3aVar.d, o3aVar.e);
                    return;
                }
                return;
            case 12:
                d4a d4aVar = (d4a) this.b;
                TLObject tLObject = (TLObject) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                String str5 = d4aVar.b;
                int i10 = d4aVar.a;
                if (tLObject != null) {
                    q57.e0(i10).l1(str5, (TLRPC.Document) tLObject, false);
                } else {
                    d4aVar.a();
                    q57.e0(i10).l1(str5, null, true);
                    if (tL_error != null) {
                        e38.f(i10).d(new wy9(d4aVar, tL_error, b));
                    }
                }
                d4aVar.a();
                return;
            case 13:
                m5a m5aVar = (m5a) this.b;
                HandlerThread handlerThread = (HandlerThread) this.c;
                CountDownLatch countDownLatch = (CountDownLatch) this.d;
                try {
                    m5aVar.v();
                    return;
                } finally {
                    handlerThread.quitSafely();
                    countDownLatch.countDown();
                }
            case 14:
                y6a y6aVar = (y6a) this.b;
                u6a u6aVar = (u6a) this.c;
                File file = (File) this.d;
                v6a v6aVar = y6aVar.e;
                long j2 = u6aVar.a;
                und undVar = (und) v6aVar;
                synchronized (undVar) {
                    if (undVar.d) {
                        return;
                    }
                    undVar.c.put(Long.valueOf(j2), new snd(file));
                    return;
                }
            case 15:
                y6a y6aVar2 = (y6a) this.b;
                q5a q5aVar = (q5a) this.c;
                File file2 = (File) this.d;
                Handler handler = y6aVar2.i;
                try {
                    q5aVar.c(file2);
                    y6aVar2.k();
                    long h = q5aVar.h();
                    y6aVar2.o.b("preview snapshot completed: durationMs=" + h + ", size=" + file2.length() + ", elapsedMs=" + y6a.i(y6aVar2.V));
                    handler.post(new l6a(y6aVar2, h, i6));
                    return;
                } catch (Exception e6) {
                    handler.post(new j6a(y6aVar2, e6, b3));
                    return;
                }
            case 16:
                y8a y8aVar = (y8a) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                String str6 = (String) this.d;
                if (tLObject2 instanceof fpc) {
                    fpc fpcVar = (fpc) tLObject2;
                    if (!TextUtils.isEmpty(fpcVar.link)) {
                        y8aVar.i(fpcVar.link, false);
                        return;
                    }
                }
                y8aVar.i(str6, true);
                return;
            case 17:
                y8a y8aVar2 = (y8a) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                TLRPC.ChatFull chatFull = (TLRPC.ChatFull) this.d;
                if (tLObject3 instanceof TLRPC.TL_chatInviteExported) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) tLObject3;
                    if (chatFull != null) {
                        chatFull.exported_invite = tL_chatInviteExported;
                    }
                    y8aVar2.i(tL_chatInviteExported.link, true);
                    return;
                }
                return;
            case 18:
                l9a l9aVar = (l9a) this.b;
                k9a k9aVar = (k9a) this.c;
                Runnable runnable = (Runnable) this.d;
                if (l9aVar.g != k9aVar) {
                    l9aVar.g = k9aVar;
                    td4 td4Var = l9aVar.f;
                    if (td4Var != null) {
                        if (l9aVar.o && k9aVar != null) {
                            surface = k9aVar.getSurface();
                        }
                        td4Var.u1(surface);
                        if (k9aVar != null) {
                            td4 td4Var2 = l9aVar.f;
                            td4Var2.B1();
                            rme rmeVar = td4Var2.k0;
                            int i11 = rmeVar.a;
                            if (i11 > 0 && (i4 = rmeVar.b) > 0) {
                                k9aVar.a(i11, i4);
                            }
                        }
                    }
                }
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 19:
                iba ibaVar = (iba) this.b;
                at7 at7Var2 = (at7) this.c;
                ArrayList arrayList5 = (ArrayList) this.d;
                SQLiteDatabase sQLiteDatabase = at7Var2.b;
                try {
                    try {
                        SQLitePreparedStatement executeFast = sQLiteDatabase.executeFast("DELETE FROM saved_dialogs WHERE forumChatId = ?");
                        executeFast.requery();
                        executeFast.bindLong(1, 0L);
                        executeFast.step();
                        executeFast.dispose();
                        sQLitePreparedStatement2 = sQLiteDatabase.executeFast("REPLACE INTO saved_dialogs VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)");
                        int i12 = 0;
                        while (i12 < arrayList5.size()) {
                            hba hbaVar = (hba) arrayList5.get(i12);
                            sQLitePreparedStatement2.requery();
                            sQLitePreparedStatement2.bindLong(1, hbaVar.a);
                            sQLitePreparedStatement2.bindInteger(2, hbaVar.c());
                            sQLitePreparedStatement2.bindInteger(3, hbaVar.c);
                            sQLitePreparedStatement2.bindInteger(4, hbaVar.b ? i12 : 999);
                            sQLitePreparedStatement2.bindInteger(5, hbaVar.i ? 1 : 0);
                            sQLitePreparedStatement2.bindInteger(6, 0);
                            sQLitePreparedStatement2.bindInteger(7, 0);
                            sQLitePreparedStatement2.bindInteger(i5, hbaVar.e);
                            sQLitePreparedStatement2.bindLong(9, 0L);
                            sQLitePreparedStatement2.bindLong(10, hbaVar.f);
                            sQLitePreparedStatement2.bindLong(11, hbaVar.g);
                            sQLitePreparedStatement2.bindLong(12, hbaVar.h);
                            sQLitePreparedStatement2.step();
                            i12++;
                            i5 = 8;
                        }
                        sQLitePreparedStatement2.dispose();
                    } catch (Throwable th3) {
                        if (sQLitePreparedStatement2 != null) {
                            sQLitePreparedStatement2.dispose();
                        }
                        throw th3;
                    }
                } catch (Exception e7) {
                    mk4.g(e7, true);
                    break;
                }
                sQLitePreparedStatement2.dispose();
                an.h3(new gba(ibaVar, b4));
                return;
            case 20:
                oda odaVar = (oda) this.b;
                ArrayList arrayList6 = (ArrayList) this.c;
                HashMap hashMap = (HashMap) this.d;
                odaVar.q = arrayList6;
                odaVar.r = hashMap;
                odaVar.s = true;
                odaVar.a.L(arrayList6);
                return;
            case 21:
                yda ydaVar = (yda) this.b;
                ArrayList arrayList7 = (ArrayList) this.c;
                ArrayList arrayList8 = (ArrayList) this.d;
                int i13 = ydaVar.d;
                for (int i14 = 0; i14 < arrayList7.size(); i14++) {
                    cx3 q = cx3.q(i13);
                    vh7 vh7Var = (vh7) arrayList7.get(i14);
                    if (vh7Var != null && vh7Var.I0() != null) {
                        an.h3(new zw3(q, vh7Var.I0(), vh7Var, b4));
                    }
                }
                if (!arrayList8.isEmpty()) {
                    cx3.q(i13).j(arrayList8);
                }
                ydaVar.S = false;
                ydaVar.d(true);
                return;
            case 22:
                dfa dfaVar = (dfa) this.b;
                zp3 zp3Var = (zp3) this.c;
                y66 y66Var3 = (y66) this.d;
                if (mfe.h(dfaVar.O0.N0).p()) {
                    zp3Var.getMessagesController().o0(true);
                    dfaVar.S();
                    x51.b0(zp3Var).c(qo6.M0(2131754481, null)).j();
                } else {
                    new w19((e) zp3Var, 3, true).show();
                }
                y66Var3.v();
                return;
            case 23:
                tfa tfaVar = (tfa) this.b;
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) this.c;
                TLRPC.EncryptedChat encryptedChat2 = (TLRPC.EncryptedChat) this.d;
                if (encryptedChat != null) {
                    tfaVar.getMessagesController().m4(encryptedChat2, false);
                }
                tfaVar.getMessagesStorage().b2(encryptedChat2);
                tfaVar.getNotificationCenter().k(38, encryptedChat2);
                return;
            case 24:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.b;
                bp1 bp1Var = (bp1) this.c;
                vh7 vh7Var2 = (vh7) this.d;
                secretMediaViewer.o0 = (byte) 0;
                secretMediaViewer.M0 = null;
                if (bp1Var != null) {
                    bp1Var.run();
                }
                pga pgaVar = secretMediaViewer.e;
                if (pgaVar != null) {
                    pgaVar.setLayerType(0, null);
                    secretMediaViewer.e.invalidate();
                    aga agaVar = secretMediaViewer.n;
                    TLRPC.Message message = vh7Var2.k;
                    long j3 = message.destroyTimeMillis;
                    long j4 = message.ttl;
                    int i15 = aga.H;
                    agaVar.e = false;
                    agaVar.f = j3;
                    agaVar.h = j4;
                    agaVar.n.start();
                    agaVar.invalidate();
                    if (secretMediaViewer.j1) {
                        secretMediaViewer.c(true, true);
                        return;
                    } else {
                        if (!secretMediaViewer.s1 || kq7.g1().getInt("viewoncehint", 0) >= 3) {
                            return;
                        }
                        secretMediaViewer.m();
                        return;
                    }
                }
                return;
            case 25:
                wpa wpaVar = (wpa) this.b;
                String str7 = (String) this.c;
                Runnable runnable2 = (Runnable) this.d;
                wpaVar.w.remove(str7);
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                return;
            case 26:
                mpa mpaVar = (mpa) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                rbd rbdVar = (rbd) this.d;
                npa npaVar = mpaVar.b;
                wpa wpaVar2 = npaVar.q;
                wpaVar2.H.l(npaVar.j);
                if (tL_error2 == null) {
                    wpaVar2.getNotificationCenter().k(e38.x1, Long.valueOf(npaVar.j));
                    return;
                } else {
                    wpaVar2.getNotificationCenter().k(e38.x1, Long.valueOf(npaVar.j), rbdVar, tL_error2);
                    return;
                }
            case 27:
                opa opaVar = (opa) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                Runnable runnable3 = (Runnable) this.d;
                boolean z = tLObject4 instanceof TLRPC.TL_messageMediaDocument;
                ppa ppaVar = opaVar.b;
                if (z) {
                    TLRPC.TL_inputStickerSetItem tL_inputStickerSetItem = new TLRPC.TL_inputStickerSetItem();
                    ppaVar.f = tL_inputStickerSetItem;
                    tL_inputStickerSetItem.document = new TLRPC.TL_inputDocument();
                    TLRPC.TL_inputStickerSetItem tL_inputStickerSetItem2 = ppaVar.f;
                    TLRPC.InputDocument inputDocument = tL_inputStickerSetItem2.document;
                    TLRPC.Document document = ((TLRPC.TL_messageMediaDocument) tLObject4).document;
                    inputDocument.id = document.id;
                    inputDocument.access_hash = document.access_hash;
                    inputDocument.file_reference = document.file_reference;
                    String str8 = ppaVar.b;
                    if (str8 == null) {
                        str8 = "";
                    }
                    tL_inputStickerSetItem2.emoji = str8;
                    ppaVar.d = document.mime_type;
                } else if (ppaVar.e) {
                    ppaVar.d = "application/x-bad-tgsticker";
                }
                runnable3.run();
                return;
            case 28:
                hta htaVar = (hta) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                TLRPC.TL_authorization tL_authorization = (TLRPC.TL_authorization) this.d;
                SessionsActivity sessionsActivity = htaVar.n0;
                if (tL_error3 == null) {
                    sessionsActivity.d.remove(tL_authorization);
                    sessionsActivity.e.remove(tL_authorization);
                    sessionsActivity.z0();
                    mta mtaVar = sessionsActivity.a;
                    if (mtaVar != null) {
                        mtaVar.f();
                    }
                    sessionsActivity.x0(true);
                    return;
                }
                return;
            default:
                ita itaVar = (ita) this.b;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.c;
                TLRPC.TL_authorization tL_authorization2 = (TLRPC.TL_authorization) this.d;
                SessionsActivity sessionsActivity2 = itaVar.a;
                if (tL_error4 == null) {
                    sessionsActivity2.d.remove(tL_authorization2);
                    sessionsActivity2.e.remove(tL_authorization2);
                    sessionsActivity2.z0();
                    mta mtaVar2 = sessionsActivity2.a;
                    if (mtaVar2 != null) {
                        mtaVar2.f();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
