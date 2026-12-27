// default package

import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.CountDownLatch;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.s;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wz9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ wz9(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        TLRPC.Document document;
        TLRPC.PhotoSize y;
        TLRPC.Photo photo;
        TLRPC.Document document2;
        TLRPC.Document document3;
        int i;
        int indexOf;
        int K;
        byte b = 5;
        byte b2 = 4;
        byte b3 = 0;
        r12 = false;
        boolean z = false;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        switch (this.a) {
            case 0:
                yz9 yz9Var = (yz9) this.b;
                TLObject tLObject = (TLObject) this.c;
                boolean z2 = yz9Var.e;
                boolean z3 = yz9Var.d;
                xz9 xz9Var = yz9Var.s;
                if (yz9Var.x) {
                    return;
                }
                yz9Var.H = 0;
                if (yz9Var.c || z3 || z2) {
                    if ((tLObject instanceof TLRPC.TL_messageMediaDocument) && (document = ((TLRPC.TL_messageMediaDocument) tLObject).document) != null) {
                        if (!z2) {
                            if (z3) {
                                yz9Var.y = true;
                                yz9Var.e();
                                xz9Var.f(document);
                                return;
                            } else {
                                yz9Var.y = true;
                                yz9Var.e();
                                xz9Var.d(document);
                                return;
                            }
                        }
                        int i5 = yz9Var.a;
                        if (document.id == 0 || document.access_hash == 0) {
                            yz9Var.y = true;
                            yz9Var.e();
                            xz9Var.a();
                            return;
                        }
                        yz9Var.y = true;
                        yz9Var.e();
                        if (!TextUtils.isEmpty(yz9Var.J) && hh7.i3(document) && (y = gk4.y(document.thumbs, q28.q5, false, null, false)) != null) {
                            gk4.I(i5).h0(yz9Var.J, y);
                            File file = new File(yz9Var.J);
                            gk4.I(i5);
                            an.F(file, gk4.M(y, null, true, true));
                        }
                        xz9Var.e(document);
                        return;
                    }
                } else if ((tLObject instanceof TLRPC.TL_messageMediaPhoto) && (photo = ((TLRPC.TL_messageMediaPhoto) tLObject).photo) != null) {
                    yz9Var.y = true;
                    yz9Var.e();
                    xz9Var.c(photo);
                    return;
                }
                yz9Var.y = true;
                yz9Var.e();
                xz9Var.a();
                return;
            case 1:
                yz9 yz9Var2 = (yz9) this.b;
                String str = (String) this.c;
                if (yz9Var2.x || yz9Var2.y) {
                    return;
                }
                yz9Var2.a(str);
                return;
            case 2:
                g2a m = ((d2a) this.b).w.m((TL_iv.pageTableCell) this.c);
                if (m != null) {
                    jw9 jw9Var = m.a;
                    jw9Var.P();
                    jw9Var.setSelection(jw9Var.length());
                    return;
                }
                return;
            case 3:
                d3a d3aVar = (d3a) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                if (tLObject2 != null) {
                    if (tLObject2 instanceof igc) {
                        d3aVar.f(true);
                    } else if (tLObject2 instanceof hgc) {
                        hgc hgcVar = (hgc) tLObject2;
                        ArrayList<TLRPC.Document> arrayList = hgcVar.ringtones;
                        ArrayList arrayList2 = d3aVar.e;
                        if (!d3aVar.f) {
                            d3aVar.f(false);
                            d3aVar.f = true;
                        }
                        HashMap hashMap = new HashMap();
                        int size = arrayList2.size();
                        int i6 = 0;
                        while (i6 < size) {
                            Object obj = arrayList2.get(i6);
                            i6++;
                            c3a c3aVar = (c3a) obj;
                            if (c3aVar.b != null && (document2 = c3aVar.a) != null) {
                                hashMap.put(Long.valueOf(document2.id), c3aVar.b);
                            }
                        }
                        arrayList2.clear();
                        SharedPreferences d = d3aVar.d();
                        d.edit().clear().apply();
                        SharedPreferences.Editor edit = d.edit();
                        edit.putInt("count", arrayList.size());
                        for (int i7 = 0; i7 < arrayList.size(); i7++) {
                            TLRPC.Document document4 = arrayList.get(i7);
                            String str2 = (String) hashMap.get(Long.valueOf(document4.id));
                            SerializedData serializedData = new SerializedData(document4.getObjectSize());
                            document4.serializeToStream(serializedData);
                            edit.putString("tone_document" + i7, Utilities.f(serializedData.toByteArray()));
                            if (str2 != null) {
                                edit.putString("tone_local_path" + i7, str2);
                            }
                            c3a c3aVar2 = new c3a();
                            c3aVar2.a = document4;
                            c3aVar2.b = str2;
                            int i8 = d3aVar.d;
                            d3aVar.d = i8 + 1;
                            c3aVar2.c = i8;
                            arrayList2.add(c3aVar2);
                        }
                        edit.apply();
                        q28.f(d3aVar.c).k(q28.n5, new Object[0]);
                        SharedPreferences.Editor edit2 = d3aVar.d().edit();
                        long j = hgcVar.hash;
                        d3a.g = j;
                        SharedPreferences.Editor putLong = edit2.putLong("hash", j);
                        long currentTimeMillis = System.currentTimeMillis();
                        d3a.h = currentTimeMillis;
                        putLong.putLong("lastReload", currentTimeMillis).apply();
                    }
                    d3aVar.b();
                    return;
                }
                return;
            case 4:
                d3a d3aVar2 = (d3a) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                while (b3 < arrayList3.size()) {
                    c3a c3aVar3 = (c3a) arrayList3.get(b3);
                    if (c3aVar3 != null && ((TextUtils.isEmpty(c3aVar3.b) || !new File(c3aVar3.b).exists()) && (document3 = c3aVar3.a) != null)) {
                        gk4.I(d3aVar2.c);
                        File L = gk4.L(document3);
                        if (L == null || !L.exists()) {
                            an.h3(new wz9(d3aVar2, document3, b));
                        }
                    }
                    b3++;
                }
                return;
            case 5:
                d3a d3aVar3 = (d3a) this.b;
                TLRPC.Document document5 = (TLRPC.Document) this.c;
                gk4.I(d3aVar3.c).a0(document5, document5, 0, 0);
                return;
            case 6:
                e3a e3aVar = (e3a) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                int i9 = e3aVar.a;
                if (tL_error.text.equals("RINGTONE_DURATION_TOO_LONG")) {
                    q28.e().k(q28.Y4, 4, oo6.a0("TooLongError", null, 2131743489, new Object[0]), oo6.a0("ErrorRingtoneDurationTooLong", null, 2131751027, Integer.valueOf(wp7.w1(i9).r4.i1.f())));
                    return;
                } else if (tL_error.text.equals("RINGTONE_SIZE_TOO_BIG")) {
                    q28.e().k(q28.Y4, 4, oo6.a0("TooLargeError", null, 2131743490, new Object[0]), oo6.a0("ErrorRingtoneSizeTooBig", null, 2131751025, Integer.valueOf(wp7.w1(i9).r4.h1.f() / 1024)));
                    return;
                } else {
                    q28.e().k(q28.Y4, 4, oo6.a0("InvalidFormatError", null, 2131748823, new Object[0]), oo6.M0(2131751026, null));
                    return;
                }
            case 7:
                x3a x3aVar = (x3a) this.b;
                HandlerThread handlerThread = (HandlerThread) this.c;
                x3aVar.f();
                z3a z3aVar = x3aVar.w;
                if (z3aVar != null) {
                    long r = z3aVar.r();
                    n4a n4aVar = x3aVar.v;
                    if (n4aVar != null && r != Long.MAX_VALUE) {
                        n4aVar.A = Math.max(0L, r) * 1000;
                        Handler handler = n4aVar.E;
                        if (handler != null) {
                            handler.removeCallbacks(n4aVar.d1);
                        }
                    }
                }
                x3aVar.m(x3aVar.P());
                z3a z3aVar2 = x3aVar.w;
                if (z3aVar2 != null) {
                    z3aVar2.w();
                    x3aVar.w = null;
                }
                if (x3aVar.A0 <= 0) {
                    handlerThread.quitSafely();
                    return;
                }
                x3aVar.j.b("release waits for camera open results: pending=" + x3aVar.A0);
                x3aVar.B0 = handlerThread;
                return;
            case 8:
                ((x3a) this.b).d0((r5a) this.c);
                return;
            case 9:
                n4a n4aVar2 = (n4a) this.b;
                CountDownLatch countDownLatch = (CountDownLatch) this.c;
                n4aVar2.getClass();
                try {
                    try {
                        n4aVar2.p();
                        n4aVar2.W0 = true;
                    } catch (RuntimeException e) {
                        n4aVar2.c1 = e;
                        n4aVar2.v();
                    }
                    return;
                } finally {
                    countDownLatch.countDown();
                }
            case 10:
                ue1 ue1Var = (ue1) this.b;
                l6a l6aVar = (l6a) this.c;
                d5a d5aVar = ue1Var.a;
                if (l6aVar.getWidth() <= 0) {
                    d5aVar.animate().scaleX(0.0f).scaleY(1.0f).withEndAction(new bx9(ue1Var, (byte) 10)).start();
                    return;
                }
                float width = l6aVar.getWidth() / d5aVar.getWidth();
                ValueAnimator valueAnimator = ue1Var.x;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ue1Var.x = ValueAnimator.ofFloat(0.0f, 1.0f);
                ue1Var.x.addUpdateListener(new tn(ue1Var, d5aVar.getScaleX(), width, ((l6aVar.getWidth() / 2.0f) + l6aVar.getX()) - ((d5aVar.getWidth() / 2.0f) + d5aVar.getX()), ((l6aVar.getHeight() / 2.0f) + l6aVar.getY()) - ((d5aVar.getHeight() / 2.0f) + d5aVar.getY()), (byte) 4));
                ue1Var.x.addListener(new ag8((Object) ue1Var, (Object) l6aVar, (byte) 14));
                ue1Var.x.setDuration(320L);
                ue1Var.x.setInterpolator(c93.h);
                ue1Var.w = l6aVar;
                ue1Var.x.start();
                return;
            case 11:
                qr8 qr8Var = (qr8) this.b;
                r5a r5aVar = (r5a) this.c;
                y5a y5aVar = (y5a) qr8Var.b;
                y5aVar.Z++;
                y5aVar.D = true;
                y5aVar.o.b("camera switch started: target=" + r5aVar);
                s sVar = (s) y5aVar.d.b;
                sVar.x0 = sVar.x0 + 1;
                ValueAnimator valueAnimator2 = sVar.j0;
                if (valueAnimator2 != null) {
                    valueAnimator2.removeAllListeners();
                    sVar.j0.cancel();
                    sVar.j0 = null;
                }
                sVar.s0 = true;
                sVar.t0 = false;
                sVar.u0 = false;
                sVar.v0 = false;
                sVar.w0 = SystemClock.elapsedRealtime();
                int i10 = sVar.x0;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                sVar.j0 = ofFloat;
                ofFloat.setDuration(580L);
                sVar.j0.addListener(new dp(sVar, i10, b2));
                sVar.j0.start();
                lk4.b("RoundVideo camera flip started: facing=" + r5aVar + ", minimumDurationMs=580");
                sVar.a0();
                y5aVar.v();
                return;
            case 12:
                y6a y6aVar = (y6a) this.b;
                NativeInstance nativeInstance = (NativeInstance) this.c;
                if (y6aVar.w || y6aVar.S != nativeInstance) {
                    return;
                }
                lk4.b("[LivePlayer] broadcast asks to rejoin");
                y6aVar.c0 = true;
                y6aVar.S.resetGroupInstance(true, false);
                return;
            case 13:
                y6a y6aVar2 = (y6a) this.b;
                y6aVar2.d0 = (String) this.c;
                y6aVar2.N();
                return;
            case 14:
                x6a x6aVar = (x6a) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                y6a y6aVar3 = x6aVar.a;
                if (y6aVar3.w) {
                    return;
                }
                if (arrayList4.isEmpty()) {
                    y6aVar3.C(true);
                    return;
                }
                if (y6aVar3.y == null) {
                    TLRPC.TL_groupCallParticipant tL_groupCallParticipant = new TLRPC.TL_groupCallParticipant();
                    y6aVar3.y = tL_groupCallParticipant;
                    tL_groupCallParticipant.peer = wp7.w1(y6aVar3.e).C1(y6aVar3.b);
                    y6aVar3.y.video = new TLRPC.TL_groupCallParticipantVideo();
                    e2c e2cVar = new e2c();
                    e2cVar.semantics = "SIM";
                    int size2 = arrayList4.size();
                    while (i4 < size2) {
                        Object obj2 = arrayList4.get(i4);
                        i4++;
                        e2cVar.sources.add(Integer.valueOf(((f2c) obj2).channel));
                    }
                    y6aVar3.y.video.source_groups.add(e2cVar);
                    TLRPC.GroupCallParticipant groupCallParticipant = y6aVar3.y;
                    groupCallParticipant.video.endpoint = "unified";
                    groupCallParticipant.videoEndpoint = "unified";
                    return;
                }
                return;
            case 15:
                f7a f7aVar = (f7a) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                if (f7aVar.w || !f7aVar.S) {
                    return;
                }
                lk4.b("[LivePlayer] rejoin failed: " + tL_error2.text);
                f7aVar.K();
                return;
            case 16:
                d7a d7aVar = (d7a) this.b;
                ArrayList arrayList5 = (ArrayList) this.c;
                f7a f7aVar2 = d7aVar.a;
                if (f7aVar2.w) {
                    return;
                }
                if (arrayList5.isEmpty()) {
                    f7aVar2.C(true);
                    return;
                }
                f7aVar2.C(false);
                if (f7aVar2.y == null) {
                    TLRPC.TL_groupCallParticipant tL_groupCallParticipant2 = new TLRPC.TL_groupCallParticipant();
                    f7aVar2.y = tL_groupCallParticipant2;
                    tL_groupCallParticipant2.peer = wp7.w1(f7aVar2.e).C1(f7aVar2.b);
                    f7aVar2.y.video = new TLRPC.TL_groupCallParticipantVideo();
                    e2c e2cVar2 = new e2c();
                    e2cVar2.semantics = "SIM";
                    int size3 = arrayList5.size();
                    while (i3 < size3) {
                        Object obj3 = arrayList5.get(i3);
                        i3++;
                        e2cVar2.sources.add(Integer.valueOf(((f2c) obj3).channel));
                    }
                    f7aVar2.y.video.source_groups.add(e2cVar2);
                    TLRPC.GroupCallParticipant groupCallParticipant2 = f7aVar2.y;
                    groupCallParticipant2.video.endpoint = "unified";
                    groupCallParticipant2.videoEndpoint = "unified";
                    return;
                }
                return;
            case 17:
                jaa jaaVar = (jaa) this.b;
                try {
                    SQLitePreparedStatement executeFast = ((ms7) this.c).b.executeFast("DELETE FROM saved_dialogs WHERE forumChatId = ?");
                    executeFast.requery();
                    executeFast.bindLong(1, 0L);
                    executeFast.step();
                    executeFast.dispose();
                } catch (Exception e2) {
                    lk4.g(e2, true);
                }
                an.h3(new haa(jaaVar, b3));
                return;
            case 18:
                ica icaVar = (ica) this.b;
                String str3 = (String) this.c;
                icaVar.M = str3;
                if (icaVar.r) {
                    icaVar.f.g(str3, true, false, icaVar.s, icaVar.w, icaVar.y, icaVar.x, -1, 1);
                }
                int i11 = aee.w0;
                ArrayList arrayList6 = new ArrayList(a03.r(i11).i0);
                icaVar.H = true;
                int i12 = icaVar.J;
                icaVar.J = i12 + 1;
                icaVar.I = i12;
                icaVar.f();
                Utilities.g.b(new z11((Object) icaVar, (Object) str3, i12, (Object) arrayList6, i11, (byte) 8));
                return;
            case 19:
                pca pcaVar = (pca) this.b;
                ArrayList arrayList7 = (ArrayList) this.c;
                int i13 = pcaVar.m;
                try {
                    ms7.b0(i13).b.beginTransaction();
                    SQLitePreparedStatement executeFast2 = ms7.b0(i13).b.executeFast("REPLACE INTO hashtag_recent_v2 VALUES(?, ?)");
                    while (true) {
                        if (i2 < arrayList7.size() && i2 != 100) {
                            nca ncaVar = (nca) arrayList7.get(i2);
                            executeFast2.requery();
                            executeFast2.bindString(1, ncaVar.a);
                            executeFast2.bindInteger(2, ncaVar.b);
                            executeFast2.step();
                            i2++;
                        }
                    }
                    executeFast2.dispose();
                    if (arrayList7.size() > 100) {
                        SQLitePreparedStatement executeFast3 = ms7.b0(i13).b.executeFast("DELETE FROM hashtag_recent_v2 WHERE id = ?");
                        for (i = 100; i < arrayList7.size(); i++) {
                            executeFast3.requery();
                            executeFast3.bindString(1, ((nca) arrayList7.get(i)).a);
                            executeFast3.step();
                        }
                        executeFast3.dispose();
                    }
                    ms7.b0(i13).b.commitTransaction();
                    return;
                } catch (Exception e3) {
                    lk4.g(e3, true);
                    return;
                }
            case 20:
                eea eeaVar = (eea) this.b;
                TLRPC.TL_sponsoredPeer tL_sponsoredPeer = (TLRPC.TL_sponsoredPeer) this.c;
                ArrayList arrayList8 = eeaVar.O;
                if (arrayList8.isEmpty() || (indexOf = arrayList8.indexOf(tL_sponsoredPeer)) < 0 || (K = eeaVar.K()) >= eeaVar.b()) {
                    return;
                }
                arrayList8.remove(indexOf);
                eeaVar.s(K + 1 + indexOf);
                int size4 = eeaVar.n0.e.size();
                int size5 = arrayList8.size();
                if (eeaVar.K0) {
                    size4 = Math.min(3, size4);
                }
                if (size5 + size4 <= 0) {
                    eeaVar.s(K);
                    return;
                }
                return;
            case 21:
                eea eeaVar2 = (eea) this.b;
                yp3 yp3Var = (yp3) this.c;
                eeaVar2.S();
                w51.b0(yp3Var).c(oo6.M0(2131754481, null)).j();
                return;
            case 22:
                uea ueaVar = (uea) this.b;
                TLRPC.Message message = (TLRPC.Message) this.c;
                message.send_state = 2;
                ueaVar.getNotificationCenter().k(23, Integer.valueOf(message.id));
                ueaVar.getSendMessagesHelper().c0(message.id);
                ueaVar.getSendMessagesHelper().h0(message.id, false);
                return;
            case 23:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.b;
                zs8 zs8Var = (zs8) this.c;
                secretMediaViewer.O = false;
                zs8Var.a.u0(false, true);
                return;
            case 24:
                ((SecretMediaViewer) ((ts4) this.b).c).i((File) this.c);
                return;
            case 25:
                ((ufa) this.b).sendAccessibilityEvent((View) this.c, 4);
                return;
            case 26:
                pia piaVar = (pia) this.b;
                e eVar = (e) this.c;
                piaVar.u(null, false, false);
                eVar.presentFragment(new StickersActivity(5, piaVar.P0));
                fia fiaVar = piaVar.Y1;
                if (fiaVar != null) {
                    fiaVar.run();
                    return;
                }
                return;
            case 27:
                uia uiaVar = (uia) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                ArrayList arrayList9 = uiaVar.W1;
                uiaVar.o2 = false;
                uiaVar.n2 = false;
                if (tLObject3 instanceof TLRPC.messages_Messages) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject3;
                    wp7.w1(uiaVar.a).q4(messages_messages.users, false);
                    wp7.w1(uiaVar.a).j4(messages_messages.chats, false);
                    ArrayList<TLRPC.Message> arrayList10 = messages_messages.messages;
                    int size6 = arrayList10.size();
                    int i14 = 0;
                    while (i14 < size6) {
                        TLRPC.Message message2 = arrayList10.get(i14);
                        i14++;
                        arrayList9.add(new hh7(uiaVar.a, message2, false, true));
                    }
                    if ((messages_messages instanceof TLRPC.TL_messages_messagesSlice) && arrayList9.size() < messages_messages.count) {
                        z = true;
                    }
                    uiaVar.m2 = z;
                    uiaVar.l2 = messages_messages.next_rate;
                } else {
                    uiaVar.m2 = false;
                    uiaVar.l2 = 0;
                }
                uiaVar.i2.O(true);
                return;
            case 28:
                uia uiaVar2 = (uia) this.b;
                ArrayList arrayList11 = (ArrayList) this.c;
                uiaVar2.D2 = false;
                uiaVar2.V1.addAll(arrayList11);
                uiaVar2.i2.O(true);
                return;
            default:
                rka rkaVar = (rka) this.b;
                String str4 = (String) this.c;
                rkaVar.f = null;
                ela elaVar = rkaVar.h;
                elaVar.U = false;
                elaVar.S.c = str4.toLowerCase();
                elaVar.e();
                return;
        }
    }
}
