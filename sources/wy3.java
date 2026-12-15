// default package

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.LongSparseArray;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import org.telegram.messenger.FilesMigrationService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_feed;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.Stories.recorder.FfmpegAudioWaveformLoader;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wy3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ wy3(m94 m94Var, SurfaceTexture surfaceTexture) {
        this.a = (byte) 11;
        this.b = m94Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        int i;
        int i2;
        TLRPC.TL_messages_reportFeedEvents tL_messages_reportFeedEvents;
        zd4 zd4Var;
        String str;
        long j;
        TLRPC.Document document;
        int i3 = 0;
        switch (this.a) {
            case 0:
                h58 h58Var = (h58) this.b;
                e41.e();
                st8 st8Var = new st8((e) new zv0(h58Var), 14, false);
                st8Var.setOnDismissListener(new h5((byte) 6));
                st8Var.show();
                return;
            case 1:
                ((iz3) this.b).F();
                return;
            case 2:
                pz3 pz3Var = (pz3) this.b;
                ArrayList arrayList = pz3Var.w;
                ArrayList arrayList2 = pz3Var.s;
                qz3 qz3Var = pz3Var.O;
                b04 b04Var = qz3Var.s;
                int i4 = b04.y1;
                qy6 d0 = qy6.d0(b04Var.a);
                String str2 = pz3Var.I;
                if (!"premium".equalsIgnoreCase(str2)) {
                    if (qz3Var.a == 1 && ry3.d(pz3Var.I)) {
                        TLRPC.TL_messages_getStickers tL_messages_getStickers = new TLRPC.TL_messages_getStickers();
                        tL_messages_getStickers.emoticon = pz3Var.I;
                        tL_messages_getStickers.hash = 0L;
                        ConnectionsManager.getInstance(b04Var.a).sendRequest(tL_messages_getStickers, new oz3(pz3Var, str2, (byte) 0));
                        return;
                    }
                    String[] G0 = bm.G0();
                    String[] strArr = pz3Var.K;
                    if (strArr == null || !Arrays.equals(G0, strArr)) {
                        qy6.d0(b04Var.a).O(G0, false);
                    }
                    pz3Var.K = G0;
                    d0.X(G0, pz3Var.I, false, new ww2((Object) pz3Var, (Object) str2, (Object) d0, (byte) 8), false, false, false, true, 50);
                    return;
                }
                ArrayList j0 = d0.j0(7, false);
                pz3Var.y = 0;
                arrayList2.clear();
                arrayList.clear();
                pz3Var.E.clear();
                pz3Var.n.clear();
                pz3Var.y++;
                arrayList2.add(null);
                arrayList.add(0L);
                arrayList2.addAll(j0);
                pz3Var.y = j0.size() + pz3Var.y;
                pz3Var.J = pz3Var.I;
                pz3Var.f();
                gz3 gz3Var = qz3Var.b;
                int i5 = gz3.r3;
                gz3Var.G1(0, 0);
                qz3Var.f.c(false);
                qz3Var.e.n(false);
                return;
            case 3:
                uz3 uz3Var = (uz3) ((d7) this.b).b;
                if (uz3Var.n) {
                    return;
                }
                uz3Var.r.setVisibility(8);
                return;
            case 4:
                yz3 yz3Var = (yz3) ((xz3) this.b).b;
                ArrayList arrayList3 = yz3Var.o;
                if (arrayList3.isEmpty()) {
                    return;
                }
                yz3Var.l.e(true, 0.0f);
                int i6 = yz3Var.k + 1;
                yz3Var.k = i6;
                if (i6 > arrayList3.size() - 1) {
                    yz3Var.k = 0;
                }
                sc9 sc9Var = yz3Var.j;
                sc9Var.e((yd9) arrayList3.get(yz3Var.k));
                yz3Var.j = yz3Var.i;
                yz3Var.i = sc9Var;
                yz3Var.p.invalidate();
                return;
            case 5:
                ((i14) this.b).a(true, true);
                return;
            case 6:
                o34 o34Var = (o34) this.b;
                if (o34Var.a0.getEmojiView() != null) {
                    p54 emojiView = o34Var.a0.getEmojiView();
                    if (emojiView.g0) {
                        return;
                    }
                    try {
                        SparseIntArray sparseIntArray = emojiView.S.s;
                        char[] cArr = l04.a;
                        int i7 = sparseIntArray.get(8);
                        if (i7 > 0) {
                            emojiView.Q.H0();
                            emojiView.V(i7);
                            emojiView.F(i7, bm.M(-9.0f));
                            emojiView.j(0, null);
                            return;
                        }
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
            case 7:
                o44 o44Var = (o44) this.b;
                p44 p44Var = o44Var.a;
                if (p44Var.G.W.G) {
                    return;
                }
                ArrayList arrayList4 = new ArrayList();
                p44Var.G.W.d(true);
                p44Var.F(new a34(o44Var, arrayList4, (byte) 2), arrayList4, true);
                return;
            case 8:
                h44 h44Var = (h44) this.b;
                h44Var.x.f = true;
                h44Var.a(true);
                return;
            case 9:
                bm.S3(((d54) this.b).h, true, true);
                return;
            case 10:
                r94 r94Var = (r94) this.b;
                ry4 ry4Var = r94Var.C;
                Context context = r94Var.e;
                String str3 = pmc.a;
                int generateAudioSessionId = q10.e(context).generateAudioSessionId();
                if (generateAudioSessionId == -1) {
                    generateAudioSessionId = 0;
                }
                ry4Var.getClass();
                Looper myLooper = Looper.myLooper();
                if (myLooper == ((crb) ry4Var.c).a.getLooper()) {
                    obj = ry4Var.e;
                } else {
                    m7f.p(myLooper == ((crb) ry4Var.b).a.getLooper());
                    obj = ry4Var.f;
                }
                if (((Integer) obj).intValue() != generateAudioSessionId) {
                    Integer valueOf = Integer.valueOf(generateAudioSessionId);
                    ry4Var.f = valueOf;
                    if0 if0Var = new if0(ry4Var, valueOf, (byte) 0);
                    crb crbVar = (crb) ry4Var.c;
                    if (crbVar.a.getLooper().getThread().isAlive()) {
                        crbVar.e(if0Var);
                    }
                    crb crbVar2 = r94Var.l.h;
                    brb b = crbVar2.b(40, generateAudioSessionId, 0);
                    Handler handler = crbVar2.a;
                    Message message = b.a;
                    message.getClass();
                    handler.sendMessageAtFrontOfQueue(message);
                    b.a();
                    return;
                }
                return;
            case 11:
                r94 r94Var2 = ((m94) this.b).a;
                r94Var2.q1(null);
                r94Var2.f1(0, 0);
                return;
            case 12:
                hp8 hp8Var = (hp8) this.b;
                try {
                    synchronized (hp8Var) {
                    }
                    try {
                        hp8Var.a.d(hp8Var.c, hp8Var.d);
                        hp8Var.a(true);
                        return;
                    } catch (Throwable th) {
                        hp8Var.a(true);
                        throw th;
                    }
                } catch (d94 e) {
                    lqd.d("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e);
                    trb.c(e);
                    return;
                }
            case 13:
                new o0b(((hk5) this.b).getContext()).show();
                return;
            case 14:
                int i8 = 0;
                ob4 ob4Var = (ob4) this.b;
                LongSparseArray longSparseArray = ob4Var.c;
                while (longSparseArray.size() > 0) {
                    int i9 = i8;
                    long keyAt = longSparseArray.keyAt(i9);
                    HashMap hashMap = (HashMap) longSparseArray.valueAt(i9);
                    longSparseArray.removeAt(i9);
                    ArrayList arrayList5 = new ArrayList(hashMap.keySet());
                    ob4Var.d.addAll(arrayList5);
                    zec zecVar = new zec((Object) ob4Var, keyAt, (Object) arrayList5, (Object) hashMap, (byte) 4);
                    if (arrayList5.isEmpty()) {
                        zecVar.a(new ArrayList());
                    } else {
                        am7 a0 = am7.a0(ob4Var.a);
                        a0.a.b(new g33(a0, arrayList5, zecVar, (byte) 21));
                    }
                    i8 = 0;
                }
                longSparseArray.clear();
                return;
            case 15:
                vd4 vd4Var = (vd4) this.b;
                vd4Var.a(vd4Var.L);
                return;
            case 16:
                ((wd4) this.b).b();
                return;
            case 17:
                ((de4) this.b).a();
                return;
            case 18:
                String str4 = "feed.dislikePost";
                je4 je4Var = (je4) this.b;
                HashMap hashMap2 = je4Var.c;
                ce4 ce4Var = je4Var.a;
                String str5 = ce4Var.a;
                ArrayList arrayList6 = je4Var.b;
                je4Var.h = false;
                je4Var.g = false;
                if (je4Var.f) {
                    return;
                }
                je4Var.b();
                int i10 = glc.t0;
                for (int i11 = 0; i11 < 4; i11++) {
                    if (str5.equals(ee4.i(i11))) {
                        i10 = i11;
                    }
                }
                int g = ee4.g(i10);
                int size = arrayList6.size();
                Iterator it = arrayList6.iterator();
                while (it.hasNext()) {
                    he4 he4Var = (he4) it.next();
                    int i12 = g - he4Var.j;
                    Integer num = he4Var.i;
                    if (i12 - (num != null ? num.intValue() / 1000 : 0) >= 3600) {
                        he4Var.toString();
                        it.remove();
                        hashMap2.remove(Long.valueOf(he4Var.c));
                    }
                }
                if (arrayList6.size() < size) {
                    je4Var.c();
                }
                if (arrayList6.isEmpty()) {
                    return;
                }
                ArrayList arrayList7 = new ArrayList();
                ArrayList arrayList8 = new ArrayList();
                int size2 = arrayList6.size();
                int i13 = 0;
                while (i13 < size2) {
                    Object obj2 = arrayList6.get(i13);
                    int i14 = i13 + 1;
                    he4 he4Var2 = (he4) obj2;
                    (hashMap2.containsKey(Long.valueOf(he4Var2.c)) ? arrayList8 : arrayList7).add(he4Var2);
                    i13 = i14;
                }
                arrayList6.clear();
                arrayList6.addAll(arrayList7);
                arrayList6.addAll(arrayList8);
                int min = arrayList7.isEmpty() ? 1 : Math.min(je4Var.j, arrayList7.size());
                for (int i15 = 0; i15 < min; i15++) {
                    he4 he4Var3 = (he4) arrayList6.get(i15);
                    if (he4Var3.g.equals("feed.likePost") || he4Var3.g.equals("feed.dislikePost")) {
                        min = Math.max(1, i15);
                    }
                }
                ArrayList arrayList9 = new ArrayList(arrayList6.subList(0, min));
                je4Var.f = true;
                int i16 = je4Var.k + 1;
                je4Var.k = i16;
                wf wfVar = new wf((Object) je4Var, i16, (Object) arrayList9, (byte) 5);
                int i17 = -1;
                for (int i18 = 0; i18 < 4; i18++) {
                    if (str5.equals(ee4.i(i18))) {
                        i17 = i18;
                    }
                }
                if (i17 >= 0) {
                    TLRPC.TL_messages_reportFeedEvents tL_messages_reportFeedEvents2 = new TLRPC.TL_messages_reportFeedEvents();
                    int size3 = arrayList9.size();
                    int i19 = 0;
                    while (i19 < size3) {
                        Object obj3 = arrayList9.get(i19);
                        i19++;
                        he4 he4Var4 = (he4) obj3;
                        int i20 = size3;
                        long j2 = he4Var4.a;
                        i2 = i3;
                        fe4 fe4Var = he4Var4.f;
                        int i21 = he4Var4.d;
                        i = i16;
                        TLRPC.InputPeer j3 = ee4.j(i17, j2, he4Var4.b, he4Var4.k, he4Var4.l);
                        if (j3 == null) {
                            ee4.e.postRunnable(new be4(wfVar, (byte) 1), 0L);
                        } else {
                            if (he4Var4.g.equals("feed.likePost") || he4Var4.g.equals(str4)) {
                                TL_feed.TL_feed_likePost tL_feed_likePost = new TL_feed.TL_feed_likePost();
                                TL_feed.TL_feed_dislikePost tL_feed_dislikePost = new TL_feed.TL_feed_dislikePost();
                                tL_feed_dislikePost.peer = j3;
                                tL_feed_likePost.peer = j3;
                                tL_feed_dislikePost.msg_id = i21;
                                tL_feed_likePost.msg_id = i21;
                                tL_messages_reportFeedEvents = tL_feed_dislikePost;
                                if (he4Var4.g.equals("feed.likePost")) {
                                    tL_messages_reportFeedEvents = tL_feed_likePost;
                                }
                                int[] iArr = {i2};
                                bm.f3(new be7((Object) ce4Var, (Object) iArr, i17, (Object) tL_messages_reportFeedEvents, (Object) wfVar, (byte) 14));
                                zd4Var = new zd4((byte) 1, i17, iArr);
                                ee4.e.postRunnable(new nv6((Object) je4Var, i, (Object) zd4Var, (Object) arrayList9, (byte) 23), 60000L);
                                return;
                            }
                            TLRPC.TL_inputFeedEvent tL_inputFeedEvent = new TLRPC.TL_inputFeedEvent();
                            tL_inputFeedEvent.peer = j3;
                            tL_inputFeedEvent.msg_id = i21;
                            tL_inputFeedEvent.action = he4Var4.g;
                            tL_inputFeedEvent.surface = he4Var4.e;
                            tL_inputFeedEvent.flags = 96;
                            if (fe4Var != null) {
                                String str6 = fe4Var.c;
                                int i22 = str6 != null ? 4 : i2;
                                Long l = fe4Var.a;
                                tL_inputFeedEvent.flags = 96 | i22 | (l != null ? 3 : i2);
                                if (l != null) {
                                    str = str4;
                                    j = l.longValue();
                                } else {
                                    str = str4;
                                    j = 0;
                                }
                                tL_inputFeedEvent.recommendation_id = j;
                                tL_inputFeedEvent.recommendation_rank = fe4Var.b;
                                tL_inputFeedEvent.recommendation_role = str6;
                            } else {
                                str = str4;
                            }
                            String str7 = he4Var4.h;
                            if (str7 != null) {
                                tL_inputFeedEvent.flags |= 8;
                                tL_inputFeedEvent.kind = str7;
                            }
                            Integer num2 = he4Var4.i;
                            if (num2 != null) {
                                tL_inputFeedEvent.flags |= 16;
                                tL_inputFeedEvent.duration_ms = num2.intValue();
                            }
                            tL_inputFeedEvent.event_time = he4Var4.j;
                            tL_inputFeedEvent.random_id = he4Var4.c;
                            tL_messages_reportFeedEvents2.events.add(tL_inputFeedEvent);
                            size3 = i20;
                            i3 = i2;
                            str4 = str;
                            i16 = i;
                        }
                    }
                    i = i16;
                    i2 = i3;
                    tL_messages_reportFeedEvents = tL_messages_reportFeedEvents2;
                    int[] iArr2 = {i2};
                    bm.f3(new be7((Object) ce4Var, (Object) iArr2, i17, (Object) tL_messages_reportFeedEvents, (Object) wfVar, (byte) 14));
                    zd4Var = new zd4((byte) 1, i17, iArr2);
                    ee4.e.postRunnable(new nv6((Object) je4Var, i, (Object) zd4Var, (Object) arrayList9, (byte) 23), 60000L);
                    return;
                }
                ee4.e.postRunnable(new be4(wfVar, false ? 1 : 0), 0L);
                i = i16;
                zd4Var = null;
                ee4.e.postRunnable(new nv6((Object) je4Var, i, (Object) zd4Var, (Object) arrayList9, (byte) 23), 60000L);
                return;
            case 19:
                ((FfmpegAudioWaveformLoader) this.b).lambda$destroy$2();
                return;
            case 20:
                jg4 jg4Var = (jg4) this.b;
                jg4Var.c();
                try {
                    jg4Var.c.executeFast("DELETE FROM paths WHERE 1").stepThis().dispose();
                    jg4Var.c.executeFast("DELETE FROM paths_by_dialog_id WHERE 1").stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    cg4.g(e2, true);
                    return;
                }
            case 21:
                TLRPC.TL_theme tL_theme = (TLRPC.TL_theme) this.b;
                ArrayList arrayList10 = eyb.F;
                int size4 = arrayList10.size();
                for (int i23 = 0; i23 < size4; i23++) {
                    TLRPC.TL_theme tL_theme2 = ((dyb) arrayList10.get(i23)).G;
                    if (tL_theme2 != null && tL_theme2.id == tL_theme.id) {
                        TLRPC.Document document2 = tL_theme2.document;
                        if (document2 == null || (document = tL_theme.document) == null) {
                            return;
                        }
                        document2.file_reference = document.file_reference;
                        eyb.w1(true, false);
                        return;
                    }
                }
                return;
            case 22:
                rh4 rh4Var = (rh4) this.b;
                FilesMigrationService.d = false;
                FilesMigrationService filesMigrationService = (FilesMigrationService) rh4Var.b;
                filesMigrationService.stopForeground(true);
                filesMigrationService.stopSelf();
                return;
            case 23:
                ((ki4) this.b).k0(true);
                return;
            case 24:
                ((ii4) this.b).a.getBackground().setState(new int[0]);
                return;
            case 25:
                gk4 gk4Var = (gk4) ((fk4) this.b).g;
                ArrayList arrayList11 = gk4Var.h;
                if (glc.h(glc.t0).p()) {
                    return;
                }
                int i24 = 0;
                while (i24 < arrayList11.size()) {
                    if (((ck4) arrayList11.get(i24)).e && i24 != 0) {
                        t82 t82Var = gk4Var.J;
                        gk4 gk4Var2 = (gk4) t82Var.e;
                        ArrayList arrayList12 = gk4Var2.h;
                        SparseIntArray sparseIntArray2 = gk4Var2.m0;
                        int size5 = arrayList12.size();
                        if (i24 >= 0 && i24 < size5) {
                            ArrayList T0 = mj7.s1(glc.t0).T0();
                            int i25 = sparseIntArray2.get(i24);
                            int i26 = ((ck4) arrayList12.get(i24)).a;
                            for (int i27 = i24 - 1; i27 >= 0; i27--) {
                                sparseIntArray2.put(i27 + 1, sparseIntArray2.get(i27));
                            }
                            ri7 ri7Var = (ri7) T0.remove(i24);
                            ri7Var.f = 0;
                            T0.add(0, ri7Var);
                            sparseIntArray2.put(0, i25);
                            arrayList12.add(0, (ck4) arrayList12.remove(i24));
                            ((ck4) arrayList12.get(0)).a = i26;
                            for (int i28 = 0; i28 <= i24; i28++) {
                                ((ck4) arrayList12.get(i28)).a = i28;
                                ((ri7) T0.get(i28)).f = i28;
                            }
                            int i29 = 0;
                            while (i29 <= i24) {
                                if (gk4Var2.L == i29) {
                                    int i30 = i29 == i24 ? 0 : i29 + 1;
                                    gk4Var2.M = i30;
                                    gk4Var2.L = i30;
                                }
                                if (gk4Var2.s0 == i29) {
                                    int i31 = i29 == i24 ? 0 : i29 + 1;
                                    gk4Var2.t0 = i31;
                                    gk4Var2.s0 = i31;
                                }
                                i29++;
                            }
                            t82Var.j(i24, 0);
                            gk4Var2.K.M(((ck4) arrayList12.get(i24)).a, i26);
                            gk4Var2.o();
                            gk4Var2.E = true;
                            gk4Var2.G.setItemAnimator(gk4Var2.u0);
                        }
                        gk4Var.G.A0(0);
                        gk4Var.g();
                        return;
                    }
                    i24++;
                }
                return;
            case 26:
                zk4 zk4Var = (zk4) this.b;
                bm.r(zk4Var.o0);
                zk4Var.a.a(false, true);
                return;
            case 27:
                zk4 zk4Var2 = ((nk4) this.b).a;
                zk4Var2.h(zk4Var2.F, zk4Var2.G, zk4Var2.I, zk4Var2.H, zk4Var2.E, zk4Var2.K, zk4Var2.x, false);
                return;
            case 28:
                ((FiltersSetupActivity) ((cv) this.b).h3).getMessagesController().q3();
                return;
            default:
                el4 el4Var = (el4) this.b;
                el4Var.s.a();
                el4Var.n.invalidate();
                el4Var.I.h0(true);
                return;
        }
    }

    public /* synthetic */ wy3(ba4 ba4Var, hp8 hp8Var) {
        this.a = (byte) 12;
        this.b = hp8Var;
    }

    public /* synthetic */ wy3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
