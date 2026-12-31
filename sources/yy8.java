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
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class yy8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ yy8(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:110:0x0297, code lost:
    
        if (r8 == null) goto L88;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:303:0x05f1  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x0600  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x0619  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x064b  */
    /* JADX WARN: Removed duplicated region for block: B:356:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r9v0, types: [byte] */
    /* JADX WARN: Type inference failed for: r9v4, types: [int] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        h59 h59Var;
        String str;
        int i;
        String str2;
        x49 x49Var;
        int i2;
        int i3;
        int i4;
        byte b = 11;
        byte b2 = 4;
        byte b3 = 3;
        Surface surface = null;
        r8 = null;
        SQLitePreparedStatement sQLitePreparedStatement = null;
        surface = null;
        int i5 = 0;
        byte b4 = 1;
        switch (this.a) {
            case 0:
                cz8 cz8Var = (cz8) this.b;
                etc etcVar = (etc) this.c;
                x15 x15Var = (x15) this.d;
                if (!cz8Var.d && etcVar.pinned_to_top && !etcVar.unsaved) {
                    x15Var.d(false, true);
                    cz8Var.e.r(etcVar, false, false);
                }
                etcVar.unsaved = !etcVar.unsaved;
                x15Var.i(etcVar, true, cz8Var.d);
                cz8Var.a.e.n(etcVar, etcVar.unsaved);
                tie tieVar = new tie();
                tieVar.stargift = cz8Var.e.h(etcVar);
                tieVar.unsave = etcVar.unsaved;
                ConnectionsManager.getInstance(cz8Var.b).sendRequest(tieVar, null);
                return;
            case 1:
                cz8 cz8Var2 = (cz8) this.b;
                etc etcVar2 = (etc) this.c;
                wx5 wx5Var = (wx5) this.d;
                sja sjaVar = cz8Var2.a;
                sjaVar.e.k(cz8Var2.e.d, etcVar2);
                wx5Var.v();
                sjaVar.r();
                kxc c = sjaVar.e.c(cz8Var2.e.d);
                if (c != null) {
                    j41.b0(sjaVar.a).R(roe.b(etcVar2.gift), pm.X2(rf6.a0(null, null, 2131749914, zxa.t1(etcVar2.gift), c.title))).j();
                    return;
                }
                return;
            case 2:
                u09 u09Var = (u09) this.b;
                u09Var.Y = new r09((e) this.c, (oud) this.d, i5);
                u09Var.dismiss();
                return;
            case 3:
                t49 t49Var = (t49) this.b;
                p39 p39Var = (p39) this.c;
                ArrayList<rvc> arrayList = (ArrayList) this.d;
                tvc tvcVar = (tvc) p39Var.d;
                ArrayList<rvc> arrayList2 = tvcVar != null ? tvcVar.backdrops : null;
                if (arrayList2 == null || arrayList2 == arrayList || (h59Var = t49Var.d) == null || t49Var.isFinished) {
                    return;
                }
                f59 f59Var = h59Var.n;
                if (f59Var != null && f59Var.a == 0 && (i3 = f59Var.f) >= 0) {
                    String[] strArr = k41.a;
                    if (i3 < strArr.length) {
                        str = strArr[i3];
                        i = h59Var.V7;
                        if (i >= 0) {
                            String[] strArr2 = k41.a;
                            if (i < strArr2.length) {
                                str2 = strArr2[i];
                                if (k41.a(arrayList2)) {
                                    if (str2 != null) {
                                        i2 = 0;
                                        while (true) {
                                            String[] strArr3 = k41.a;
                                            if (i2 < strArr3.length) {
                                                if (!str2.equals(strArr3[i2])) {
                                                    i2++;
                                                }
                                            }
                                        }
                                        h59Var.V7 = i2;
                                        if (str != null) {
                                            if (h59Var.r != null) {
                                                h59Var.r = null;
                                                h59Var.s = 1.0f;
                                            }
                                            while (true) {
                                                String[] strArr4 = k41.a;
                                                if (i5 >= strArr4.length) {
                                                    i5 = h59.O9;
                                                } else if (!str.equals(strArr4[i5])) {
                                                    i5++;
                                                }
                                            }
                                            h59Var.n = h59.t(i5);
                                            ej4 ej4Var = h59Var.c;
                                            if (ej4Var != null) {
                                                ((t49) ej4Var.b).e0();
                                            }
                                        }
                                        h59Var.invalidate();
                                    }
                                    i2 = h59.O9;
                                    h59Var.V7 = i2;
                                    if (str != null) {
                                    }
                                    h59Var.invalidate();
                                }
                                x49Var = t49Var.e;
                                if (x49Var == null || x49Var.I) {
                                    return;
                                }
                                if (x49Var.H) {
                                    x49Var.j();
                                    return;
                                }
                                if (x49Var.y) {
                                    return;
                                }
                                qvc qvcVar = x49Var.L;
                                if (!(qvcVar instanceof xvc) || (((xvc) qvcVar).flags & 1) == 0) {
                                    return;
                                }
                                x49Var.a(qvcVar);
                                return;
                            }
                        }
                        str2 = null;
                        if (k41.a(arrayList2)) {
                        }
                        x49Var = t49Var.e;
                        if (x49Var == null) {
                            return;
                        } else {
                            return;
                        }
                    }
                }
                str = null;
                i = h59Var.V7;
                if (i >= 0) {
                }
                str2 = null;
                if (k41.a(arrayList2)) {
                }
                x49Var = t49Var.e;
                if (x49Var == null) {
                }
                break;
            case 4:
                h59 h59Var2 = (h59) this.b;
                e59 e59Var = (e59) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                if (e59Var.G || bitmap == null) {
                    return;
                }
                e59Var.D = bitmap;
                h59Var2.invalidate();
                return;
            case 5:
                o66 o66Var = (o66) this.b;
                qe9 qe9Var = (qe9) this.c;
                String str3 = (String) this.d;
                if (o66Var != null) {
                    try {
                        if ((((y66) o66Var).b.compareTo(n66.c) >= 0 ? 1 : null) != null) {
                            qe9Var.a();
                            return;
                        }
                    } catch (a51 e) {
                        Log.e("CarApp.Dispatch", "Serialization failure in ".concat(str3), e);
                        return;
                    }
                }
                Log.w("CarApp.Dispatch", "Lifecycle is not at least created when dispatching " + qe9Var);
                return;
            case 6:
                IOnDoneCallback iOnDoneCallback = (IOnDoneCallback) this.b;
                String str4 = (String) this.c;
                try {
                    androidx.car.app.utils.e.d(str4.concat(" onSuccess"), new da8(iOnDoneCallback, ((qe9) this.d).a(), str4, b2));
                    return;
                } catch (a51 e2) {
                    androidx.car.app.utils.e.f(iOnDoneCallback, str4, e2);
                    return;
                } catch (RuntimeException e3) {
                    androidx.car.app.utils.e.f(iOnDoneCallback, str4, e3);
                    une.c(e3);
                    return;
                }
            case 7:
                uh9 uh9Var = (uh9) this.b;
                wx5 wx5Var2 = (wx5) this.c;
                c8[] c8VarArr = (c8[]) this.d;
                kh9 kh9Var = uh9Var.d;
                wx5Var2.J0 = true;
                xg2 xg2Var = uh9Var.s;
                if (xg2Var != null) {
                    xg2Var.a(kh9Var.p(), true);
                }
                c8 c8Var = c8VarArr[1];
                if (c8Var != null) {
                    c8Var.setChecked(kh9Var.u);
                }
                c8 c8Var2 = c8VarArr[2];
                if (c8Var2 != null) {
                    c8Var2.setChecked(kh9Var.v);
                }
                c8 c8Var3 = c8VarArr[3];
                if (c8Var3 != null) {
                    c8Var3.setChecked(kh9Var.w);
                    return;
                }
                return;
            case 8:
                lh5 lh5Var = (lh5) this.b;
                float[] fArr = (float[]) this.c;
                zi9 zi9Var = (zi9) this.d;
                rb9 rb9Var = lh5Var.m1;
                float z = zo6.z((rb9Var.computeVerticalScrollRange() - rb9Var.computeVerticalScrollExtent()) - rb9Var.computeVerticalScrollOffset(), pm.M(24.0f), 1.0f, 0.0f);
                if (fArr[0] != z) {
                    fArr[0] = z;
                    zi9Var.invalidate();
                    return;
                }
                return;
            case 9:
                om9 om9Var = (om9) this.b;
                wx5 wx5Var3 = (wx5) this.c;
                tp9 tp9Var = (tp9) this.d;
                if (om9Var.u4 == wx5Var3) {
                    om9Var.u4 = null;
                    if (om9Var.N3 && om9Var.t4 == tp9Var && !tp9Var.L.isEmpty()) {
                        om9Var.R2();
                        return;
                    }
                    return;
                }
                return;
            case 10:
                om9 om9Var2 = (om9) this.b;
                hm0 hm0Var = (hm0) this.c;
                hm0 hm0Var2 = (hm0) this.d;
                ArrayList arrayList3 = om9Var2.A4;
                cm9 cm9Var = om9Var2.y3;
                if (cm9Var == null || hm0Var == null || hm0Var2 == null) {
                    return;
                }
                int indexOf = arrayList3.indexOf(hm0Var);
                int indexOf2 = arrayList3.indexOf(hm0Var2);
                if (indexOf < 0 || indexOf2 < 0) {
                    return;
                }
                for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                    hm0 hm0Var3 = (hm0) arrayList3.get(i6);
                    long j = hm0Var3.t;
                    if (j != 0) {
                        cm9Var.W(i6, eq9.l((urc) om9Var2.x3.get(Long.valueOf(j))));
                    } else {
                        cm9Var.W(i6, cq9.y(hm0Var3.b));
                    }
                }
                cm9Var.h0(Math.min(indexOf, indexOf2), Math.max(indexOf, indexOf2));
                return;
            case 11:
                ((om9) this.b).m5((hm0) this.c, (String) this.d);
                return;
            case 12:
                fx6 fx6Var = (fx6) this.b;
                hm0 hm0Var4 = (hm0) this.c;
                h86 h86Var = (h86) this.d;
                yl9 yl9Var = ((cq9) fx6Var.b).H;
                if (yl9Var != null) {
                    yl9Var.d(hm0Var4, (wjc) h86Var.f, h86Var.b, h86Var.c, h86Var.d, h86Var.e);
                    return;
                }
                return;
            case 13:
                qq9 qq9Var = (qq9) this.b;
                TLObject tLObject = (TLObject) this.c;
                jxb jxbVar = (jxb) this.d;
                String str5 = qq9Var.b;
                int i7 = qq9Var.a;
                if (tLObject != null) {
                    cw6.e0(i7).l1(str5, (TLRPC.Document) tLObject, false);
                } else {
                    qq9Var.a();
                    cw6.e0(i7).l1(str5, null, true);
                    if (jxbVar != null) {
                        ws7.f(i7).d(new cj9(qq9Var, jxbVar, b));
                    }
                }
                qq9Var.a();
                return;
            case 14:
                zr9 zr9Var = (zr9) this.b;
                HandlerThread handlerThread = (HandlerThread) this.c;
                CountDownLatch countDownLatch = (CountDownLatch) this.d;
                try {
                    zr9Var.v();
                    return;
                } finally {
                    handlerThread.quitSafely();
                    countDownLatch.countDown();
                }
            case 15:
                kt9 kt9Var = (kt9) this.b;
                ht9 ht9Var = (ht9) this.c;
                File file = (File) this.d;
                ere ereVar = kt9Var.e;
                long j2 = ht9Var.a;
                synchronized (ereVar) {
                    if (ereVar.d) {
                        return;
                    }
                    ereVar.c.put(Long.valueOf(j2), new dre(file));
                    return;
                }
            case 16:
                kt9 kt9Var2 = (kt9) this.b;
                ds9 ds9Var = (ds9) this.c;
                File file2 = (File) this.d;
                Handler handler = kt9Var2.i;
                try {
                    ds9Var.c(file2);
                    kt9Var2.k();
                    long h = ds9Var.h();
                    kt9Var2.o.b("preview snapshot completed: durationMs=" + h + ", size=" + file2.length() + ", elapsedMs=" + kt9.i(kt9Var2.V));
                    handler.post(new ys9(kt9Var2, h, i5));
                    return;
                } catch (Exception e4) {
                    handler.post(new ws9(kt9Var2, e4, b3));
                    return;
                }
            case 17:
                ev9 ev9Var = (ev9) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                lqb lqbVar = (lqb) this.d;
                if (tLObject2 instanceof kxb) {
                    kxb kxbVar = (kxb) tLObject2;
                    if (lqbVar != null) {
                        lqbVar.exported_invite = kxbVar;
                    }
                    ev9Var.i(kxbVar.link, true);
                    return;
                }
                return;
            case 18:
                ev9 ev9Var2 = (ev9) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                String str6 = (String) this.d;
                if (tLObject3 instanceof bsd) {
                    bsd bsdVar = (bsd) tLObject3;
                    if (!TextUtils.isEmpty(bsdVar.link)) {
                        ev9Var2.i(bsdVar.link, false);
                        return;
                    }
                }
                ev9Var2.i(str6, true);
                return;
            case 19:
                qv9 qv9Var = (qv9) this.b;
                pv9 pv9Var = (pv9) this.c;
                Runnable runnable = (Runnable) this.d;
                if (qv9Var.g != pv9Var) {
                    qv9Var.g = pv9Var;
                    e84 e84Var = qv9Var.f;
                    if (e84Var != null) {
                        if (qv9Var.o && pv9Var != null) {
                            surface = pv9Var.getSurface();
                        }
                        e84Var.u1(surface);
                        if (pv9Var != null) {
                            e84 e84Var2 = qv9Var.f;
                            e84Var2.B1();
                            dpf dpfVar = e84Var2.k0;
                            int i8 = dpfVar.a;
                            if (i8 > 0 && (i4 = dpfVar.b) > 0) {
                                pv9Var.a(i8, i4);
                            }
                        }
                    }
                }
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 20:
                px9 px9Var = (px9) this.b;
                wi7 wi7Var = (wi7) this.c;
                ArrayList arrayList4 = (ArrayList) this.d;
                SQLiteDatabase sQLiteDatabase = wi7Var.b;
                try {
                    try {
                        SQLitePreparedStatement executeFast = sQLiteDatabase.executeFast("DELETE FROM saved_dialogs WHERE forumChatId = ?");
                        executeFast.requery();
                        executeFast.bindLong(1, 0L);
                        executeFast.step();
                        executeFast.dispose();
                        sQLitePreparedStatement = sQLiteDatabase.executeFast("REPLACE INTO saved_dialogs VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)");
                        for (int i9 = 0; i9 < arrayList4.size(); i9++) {
                            ox9 ox9Var = (ox9) arrayList4.get(i9);
                            sQLitePreparedStatement.requery();
                            sQLitePreparedStatement.bindLong(1, ox9Var.a);
                            sQLitePreparedStatement.bindInteger(2, ox9Var.c());
                            sQLitePreparedStatement.bindInteger(3, ox9Var.c);
                            sQLitePreparedStatement.bindInteger(4, ox9Var.b ? i9 : 999);
                            sQLitePreparedStatement.bindInteger(5, ox9Var.i ? 1 : 0);
                            sQLitePreparedStatement.bindInteger(6, 0);
                            sQLitePreparedStatement.bindInteger(7, 0);
                            sQLitePreparedStatement.bindInteger(8, ox9Var.e);
                            sQLitePreparedStatement.bindLong(9, 0L);
                            sQLitePreparedStatement.bindLong(10, ox9Var.f);
                            sQLitePreparedStatement.bindLong(11, ox9Var.g);
                            sQLitePreparedStatement.bindLong(12, ox9Var.h);
                            sQLitePreparedStatement.step();
                        }
                        sQLitePreparedStatement.dispose();
                    } finally {
                    }
                } catch (Exception e5) {
                    qe4.g(e5, true);
                    break;
                }
                sQLitePreparedStatement.dispose();
                pm.h3(new lx9(px9Var, b4));
                return;
            case 21:
                sz9 sz9Var = (sz9) this.b;
                ArrayList arrayList5 = (ArrayList) this.c;
                HashMap hashMap = (HashMap) this.d;
                sz9Var.q = arrayList5;
                sz9Var.r = hashMap;
                sz9Var.s = true;
                sz9Var.a.p1(arrayList5);
                return;
            case 22:
                b0a b0aVar = (b0a) this.b;
                ArrayList arrayList6 = (ArrayList) this.c;
                ArrayList arrayList7 = (ArrayList) this.d;
                int i10 = b0aVar.d;
                for (int i11 = 0; i11 < arrayList6.size(); i11++) {
                    ls3 q = ls3.q(i10);
                    z77 z77Var = (z77) arrayList6.get(i11);
                    if (z77Var != null && z77Var.I0() != null) {
                        pm.h3(new is3(q, z77Var.I0(), z77Var, b4));
                    }
                }
                if (!arrayList7.isEmpty()) {
                    ls3.q(i10).j(arrayList7);
                }
                b0aVar.S = false;
                b0aVar.d(true);
                return;
            case 23:
                e1a e1aVar = (e1a) this.b;
                jl3 jl3Var = (jl3) this.c;
                wx5 wx5Var4 = (wx5) this.d;
                if (zhf.h(e1aVar.O0.N0).p()) {
                    jl3Var.getMessagesController().o0(true);
                    e1aVar.S();
                    j41.b0(jl3Var).c(rf6.M0(2131754481, null)).j();
                } else {
                    new gq8((e) jl3Var, 3, true).show();
                }
                wx5Var4.v();
                return;
            case 24:
                t1a t1aVar = (t1a) this.b;
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) this.c;
                TLRPC.EncryptedChat encryptedChat2 = (TLRPC.EncryptedChat) this.d;
                if (encryptedChat != null) {
                    t1aVar.getMessagesController().k4(encryptedChat2, false);
                }
                t1aVar.getMessagesStorage().c2(encryptedChat2);
                t1aVar.getNotificationCenter().k(38, encryptedChat2);
                return;
            case 25:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.b;
                ym1 ym1Var = (ym1) this.c;
                z77 z77Var2 = (z77) this.d;
                secretMediaViewer.o0 = (byte) 0;
                secretMediaViewer.M0 = null;
                if (ym1Var != null) {
                    ym1Var.run();
                }
                o2a o2aVar = secretMediaViewer.e;
                if (o2aVar != null) {
                    o2aVar.setLayerType(0, null);
                    secretMediaViewer.e.invalidate();
                    a2a a2aVar = secretMediaViewer.n;
                    fac facVar = z77Var2.k;
                    long j3 = facVar.destroyTimeMillis;
                    long j4 = facVar.ttl;
                    int i12 = a2a.H;
                    a2aVar.e = false;
                    a2aVar.f = j3;
                    a2aVar.h = j4;
                    a2aVar.n.start();
                    a2aVar.invalidate();
                    if (secretMediaViewer.j1) {
                        secretMediaViewer.c(true, true);
                        return;
                    } else {
                        if (!secretMediaViewer.s1 || gg7.g1().getInt("viewoncehint", 0) >= 3) {
                            return;
                        }
                        secretMediaViewer.m();
                        return;
                    }
                }
                return;
            case 26:
                hba hbaVar = (hba) this.b;
                String str7 = (String) this.c;
                Runnable runnable2 = (Runnable) this.d;
                hbaVar.w.remove(str7);
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                return;
            case 27:
                yaa yaaVar = (yaa) this.b;
                jxb jxbVar2 = (jxb) this.c;
                nfe nfeVar = (nfe) this.d;
                zaa zaaVar = (zaa) yaaVar.b;
                hba hbaVar2 = zaaVar.q;
                hbaVar2.H.l(zaaVar.j);
                if (jxbVar2 == null) {
                    hbaVar2.getNotificationCenter().k(ws7.x1, Long.valueOf(zaaVar.j));
                    return;
                } else {
                    hbaVar2.getNotificationCenter().k(ws7.x1, Long.valueOf(zaaVar.j), nfeVar, jxbVar2);
                    return;
                }
            case 28:
                aba abaVar = (aba) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                Runnable runnable3 = (Runnable) this.d;
                boolean z2 = tLObject4 instanceof rfc;
                bba bbaVar = abaVar.b;
                if (z2) {
                    r6c r6cVar = new r6c();
                    bbaVar.f = r6cVar;
                    r6cVar.document = new d1c((byte) 0);
                    r6c r6cVar2 = bbaVar.f;
                    c1c c1cVar = r6cVar2.document;
                    TLRPC.Document document = ((rfc) tLObject4).document;
                    c1cVar.id = document.id;
                    c1cVar.access_hash = document.access_hash;
                    c1cVar.file_reference = document.file_reference;
                    String str8 = bbaVar.b;
                    if (str8 == null) {
                        str8 = "";
                    }
                    r6cVar2.emoji = str8;
                    bbaVar.d = document.mime_type;
                } else if (bbaVar.e) {
                    bbaVar.d = "application/x-bad-tgsticker";
                }
                runnable3.run();
                return;
            default:
                rs1 rs1Var = (rs1) this.b;
                jxb jxbVar3 = (jxb) this.c;
                ykb ykbVar = (ykb) this.d;
                SessionsActivity sessionsActivity = (SessionsActivity) rs1Var.o0;
                if (jxbVar3 == null) {
                    sessionsActivity.d.remove(ykbVar);
                    sessionsActivity.e.remove(ykbVar);
                    sessionsActivity.y0();
                    st stVar = sessionsActivity.a;
                    if (stVar != null) {
                        stVar.f();
                    }
                    sessionsActivity.w0(true);
                    return;
                }
                return;
        }
    }
}
