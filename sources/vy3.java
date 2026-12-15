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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vy3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ vy3(l94 l94Var, SurfaceTexture surfaceTexture) {
        this.a = (byte) 11;
        this.b = l94Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        int i;
        int i2;
        TLRPC.TL_messages_reportFeedEvents tL_messages_reportFeedEvents;
        yd4 yd4Var;
        String str;
        long j;
        TLRPC.Document document;
        int i3 = 0;
        switch (this.a) {
            case 0:
                g58 g58Var = (g58) this.b;
                e41.e();
                rt8 rt8Var = new rt8((e) new zv0(g58Var), 14, false);
                rt8Var.setOnDismissListener(new h5((byte) 6));
                rt8Var.show();
                return;
            case 1:
                ((hz3) this.b).F();
                return;
            case 2:
                oz3 oz3Var = (oz3) this.b;
                ArrayList arrayList = oz3Var.w;
                ArrayList arrayList2 = oz3Var.s;
                pz3 pz3Var = oz3Var.O;
                a04 a04Var = pz3Var.s;
                int i4 = a04.y1;
                py6 d0 = py6.d0(a04Var.a);
                String str2 = oz3Var.I;
                if (!"premium".equalsIgnoreCase(str2)) {
                    if (pz3Var.a == 1 && qy3.d(oz3Var.I)) {
                        TLRPC.TL_messages_getStickers tL_messages_getStickers = new TLRPC.TL_messages_getStickers();
                        tL_messages_getStickers.emoticon = oz3Var.I;
                        tL_messages_getStickers.hash = 0L;
                        ConnectionsManager.getInstance(a04Var.a).sendRequest(tL_messages_getStickers, new nz3(oz3Var, str2, (byte) 0));
                        return;
                    }
                    String[] G0 = bm.G0();
                    String[] strArr = oz3Var.K;
                    if (strArr == null || !Arrays.equals(G0, strArr)) {
                        py6.d0(a04Var.a).O(G0, false);
                    }
                    oz3Var.K = G0;
                    d0.X(G0, oz3Var.I, false, new ww2((Object) oz3Var, (Object) str2, (Object) d0, (byte) 8), false, false, false, true, 50);
                    return;
                }
                ArrayList j0 = d0.j0(7, false);
                oz3Var.y = 0;
                arrayList2.clear();
                arrayList.clear();
                oz3Var.E.clear();
                oz3Var.n.clear();
                oz3Var.y++;
                arrayList2.add(null);
                arrayList.add(0L);
                arrayList2.addAll(j0);
                oz3Var.y = j0.size() + oz3Var.y;
                oz3Var.J = oz3Var.I;
                oz3Var.f();
                fz3 fz3Var = pz3Var.b;
                int i5 = fz3.r3;
                fz3Var.G1(0, 0);
                pz3Var.f.c(false);
                pz3Var.e.n(false);
                return;
            case 3:
                tz3 tz3Var = (tz3) ((d7) this.b).b;
                if (tz3Var.n) {
                    return;
                }
                tz3Var.r.setVisibility(8);
                return;
            case 4:
                xz3 xz3Var = (xz3) ((wz3) this.b).b;
                ArrayList arrayList3 = xz3Var.o;
                if (arrayList3.isEmpty()) {
                    return;
                }
                xz3Var.l.e(true, 0.0f);
                int i6 = xz3Var.k + 1;
                xz3Var.k = i6;
                if (i6 > arrayList3.size() - 1) {
                    xz3Var.k = 0;
                }
                rc9 rc9Var = xz3Var.j;
                rc9Var.e((xd9) arrayList3.get(xz3Var.k));
                xz3Var.j = xz3Var.i;
                xz3Var.i = rc9Var;
                xz3Var.p.invalidate();
                return;
            case 5:
                ((h14) this.b).a(true, true);
                return;
            case 6:
                n34 n34Var = (n34) this.b;
                if (n34Var.a0.getEmojiView() != null) {
                    o54 emojiView = n34Var.a0.getEmojiView();
                    if (emojiView.g0) {
                        return;
                    }
                    try {
                        SparseIntArray sparseIntArray = emojiView.S.s;
                        char[] cArr = k04.a;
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
                n44 n44Var = (n44) this.b;
                o44 o44Var = n44Var.a;
                if (o44Var.G.W.G) {
                    return;
                }
                ArrayList arrayList4 = new ArrayList();
                o44Var.G.W.d(true);
                o44Var.F(new z24(n44Var, arrayList4, (byte) 2), arrayList4, true);
                return;
            case 8:
                g44 g44Var = (g44) this.b;
                g44Var.x.f = true;
                g44Var.a(true);
                return;
            case 9:
                bm.S3(((c54) this.b).h, true, true);
                return;
            case 10:
                q94 q94Var = (q94) this.b;
                qy4 qy4Var = q94Var.C;
                Context context = q94Var.e;
                String str3 = nmc.a;
                int generateAudioSessionId = q10.e(context).generateAudioSessionId();
                if (generateAudioSessionId == -1) {
                    generateAudioSessionId = 0;
                }
                qy4Var.getClass();
                Looper myLooper = Looper.myLooper();
                if (myLooper == ((yqb) qy4Var.c).a.getLooper()) {
                    obj = qy4Var.e;
                } else {
                    k7f.p(myLooper == ((yqb) qy4Var.b).a.getLooper());
                    obj = qy4Var.f;
                }
                if (((Integer) obj).intValue() != generateAudioSessionId) {
                    Integer valueOf = Integer.valueOf(generateAudioSessionId);
                    qy4Var.f = valueOf;
                    if0 if0Var = new if0(qy4Var, valueOf, (byte) 0);
                    yqb yqbVar = (yqb) qy4Var.c;
                    if (yqbVar.a.getLooper().getThread().isAlive()) {
                        yqbVar.e(if0Var);
                    }
                    yqb yqbVar2 = q94Var.l.h;
                    xqb b = yqbVar2.b(40, generateAudioSessionId, 0);
                    Handler handler = yqbVar2.a;
                    Message message = b.a;
                    message.getClass();
                    handler.sendMessageAtFrontOfQueue(message);
                    b.a();
                    return;
                }
                return;
            case 11:
                q94 q94Var2 = ((l94) this.b).a;
                q94Var2.q1(null);
                q94Var2.f1(0, 0);
                return;
            case 12:
                gp8 gp8Var = (gp8) this.b;
                try {
                    synchronized (gp8Var) {
                    }
                    try {
                        gp8Var.a.d(gp8Var.c, gp8Var.d);
                        gp8Var.a(true);
                        return;
                    } catch (Throwable th) {
                        gp8Var.a(true);
                        throw th;
                    }
                } catch (c94 e) {
                    jqd.d("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e);
                    prb.c(e);
                    return;
                }
            case 13:
                new n0b(((gk5) this.b).getContext()).show();
                return;
            case 14:
                int i8 = 0;
                nb4 nb4Var = (nb4) this.b;
                LongSparseArray longSparseArray = nb4Var.c;
                while (longSparseArray.size() > 0) {
                    int i9 = i8;
                    long keyAt = longSparseArray.keyAt(i9);
                    HashMap hashMap = (HashMap) longSparseArray.valueAt(i9);
                    longSparseArray.removeAt(i9);
                    ArrayList arrayList5 = new ArrayList(hashMap.keySet());
                    nb4Var.d.addAll(arrayList5);
                    xec xecVar = new xec((Object) nb4Var, keyAt, (Object) arrayList5, (Object) hashMap, (byte) 4);
                    if (arrayList5.isEmpty()) {
                        xecVar.a(new ArrayList());
                    } else {
                        zl7 a0 = zl7.a0(nb4Var.a);
                        a0.a.b(new g33(a0, arrayList5, xecVar, (byte) 21));
                    }
                    i8 = 0;
                }
                longSparseArray.clear();
                return;
            case 15:
                ud4 ud4Var = (ud4) this.b;
                ud4Var.a(ud4Var.L);
                return;
            case 16:
                ((vd4) this.b).b();
                return;
            case 17:
                ((ce4) this.b).a();
                return;
            case 18:
                String str4 = "feed.dislikePost";
                ie4 ie4Var = (ie4) this.b;
                HashMap hashMap2 = ie4Var.c;
                be4 be4Var = ie4Var.a;
                String str5 = be4Var.a;
                ArrayList arrayList6 = ie4Var.b;
                ie4Var.h = false;
                ie4Var.g = false;
                if (ie4Var.f) {
                    return;
                }
                ie4Var.b();
                int i10 = dlc.t0;
                for (int i11 = 0; i11 < 4; i11++) {
                    if (str5.equals(de4.i(i11))) {
                        i10 = i11;
                    }
                }
                int g = de4.g(i10);
                int size = arrayList6.size();
                Iterator it = arrayList6.iterator();
                while (it.hasNext()) {
                    ge4 ge4Var = (ge4) it.next();
                    int i12 = g - ge4Var.j;
                    Integer num = ge4Var.i;
                    if (i12 - (num != null ? num.intValue() / 1000 : 0) >= 3600) {
                        ge4Var.toString();
                        it.remove();
                        hashMap2.remove(Long.valueOf(ge4Var.c));
                    }
                }
                if (arrayList6.size() < size) {
                    ie4Var.c();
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
                    ge4 ge4Var2 = (ge4) obj2;
                    (hashMap2.containsKey(Long.valueOf(ge4Var2.c)) ? arrayList8 : arrayList7).add(ge4Var2);
                    i13 = i14;
                }
                arrayList6.clear();
                arrayList6.addAll(arrayList7);
                arrayList6.addAll(arrayList8);
                int min = arrayList7.isEmpty() ? 1 : Math.min(ie4Var.j, arrayList7.size());
                for (int i15 = 0; i15 < min; i15++) {
                    ge4 ge4Var3 = (ge4) arrayList6.get(i15);
                    if (ge4Var3.g.equals("feed.likePost") || ge4Var3.g.equals("feed.dislikePost")) {
                        min = Math.max(1, i15);
                    }
                }
                ArrayList arrayList9 = new ArrayList(arrayList6.subList(0, min));
                ie4Var.f = true;
                int i16 = ie4Var.k + 1;
                ie4Var.k = i16;
                wf wfVar = new wf((Object) ie4Var, i16, (Object) arrayList9, (byte) 5);
                int i17 = -1;
                for (int i18 = 0; i18 < 4; i18++) {
                    if (str5.equals(de4.i(i18))) {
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
                        ge4 ge4Var4 = (ge4) obj3;
                        int i20 = size3;
                        long j2 = ge4Var4.a;
                        i2 = i3;
                        ee4 ee4Var = ge4Var4.f;
                        int i21 = ge4Var4.d;
                        i = i16;
                        TLRPC.InputPeer j3 = de4.j(i17, j2, ge4Var4.b, ge4Var4.k, ge4Var4.l);
                        if (j3 == null) {
                            de4.e.postRunnable(new ae4(wfVar, (byte) 1), 0L);
                        } else {
                            if (ge4Var4.g.equals("feed.likePost") || ge4Var4.g.equals(str4)) {
                                TL_feed.TL_feed_likePost tL_feed_likePost = new TL_feed.TL_feed_likePost();
                                TL_feed.TL_feed_dislikePost tL_feed_dislikePost = new TL_feed.TL_feed_dislikePost();
                                tL_feed_dislikePost.peer = j3;
                                tL_feed_likePost.peer = j3;
                                tL_feed_dislikePost.msg_id = i21;
                                tL_feed_likePost.msg_id = i21;
                                tL_messages_reportFeedEvents = tL_feed_dislikePost;
                                if (ge4Var4.g.equals("feed.likePost")) {
                                    tL_messages_reportFeedEvents = tL_feed_likePost;
                                }
                                int[] iArr = {i2};
                                bm.f3(new ae7((Object) be4Var, (Object) iArr, i17, (Object) tL_messages_reportFeedEvents, (Object) wfVar, (byte) 14));
                                yd4Var = new yd4((byte) 1, i17, iArr);
                                de4.e.postRunnable(new mv6((Object) ie4Var, i, (Object) yd4Var, (Object) arrayList9, (byte) 23), 60000L);
                                return;
                            }
                            TLRPC.TL_inputFeedEvent tL_inputFeedEvent = new TLRPC.TL_inputFeedEvent();
                            tL_inputFeedEvent.peer = j3;
                            tL_inputFeedEvent.msg_id = i21;
                            tL_inputFeedEvent.action = ge4Var4.g;
                            tL_inputFeedEvent.surface = ge4Var4.e;
                            tL_inputFeedEvent.flags = 96;
                            if (ee4Var != null) {
                                String str6 = ee4Var.c;
                                int i22 = str6 != null ? 4 : i2;
                                Long l = ee4Var.a;
                                tL_inputFeedEvent.flags = 96 | i22 | (l != null ? 3 : i2);
                                if (l != null) {
                                    str = str4;
                                    j = l.longValue();
                                } else {
                                    str = str4;
                                    j = 0;
                                }
                                tL_inputFeedEvent.recommendation_id = j;
                                tL_inputFeedEvent.recommendation_rank = ee4Var.b;
                                tL_inputFeedEvent.recommendation_role = str6;
                            } else {
                                str = str4;
                            }
                            String str7 = ge4Var4.h;
                            if (str7 != null) {
                                tL_inputFeedEvent.flags |= 8;
                                tL_inputFeedEvent.kind = str7;
                            }
                            Integer num2 = ge4Var4.i;
                            if (num2 != null) {
                                tL_inputFeedEvent.flags |= 16;
                                tL_inputFeedEvent.duration_ms = num2.intValue();
                            }
                            tL_inputFeedEvent.event_time = ge4Var4.j;
                            tL_inputFeedEvent.random_id = ge4Var4.c;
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
                    bm.f3(new ae7((Object) be4Var, (Object) iArr2, i17, (Object) tL_messages_reportFeedEvents, (Object) wfVar, (byte) 14));
                    yd4Var = new yd4((byte) 1, i17, iArr2);
                    de4.e.postRunnable(new mv6((Object) ie4Var, i, (Object) yd4Var, (Object) arrayList9, (byte) 23), 60000L);
                    return;
                }
                de4.e.postRunnable(new ae4(wfVar, false ? 1 : 0), 0L);
                i = i16;
                yd4Var = null;
                de4.e.postRunnable(new mv6((Object) ie4Var, i, (Object) yd4Var, (Object) arrayList9, (byte) 23), 60000L);
                return;
            case 19:
                ((FfmpegAudioWaveformLoader) this.b).lambda$destroy$2();
                return;
            case 20:
                ig4 ig4Var = (ig4) this.b;
                ig4Var.c();
                try {
                    ig4Var.c.executeFast("DELETE FROM paths WHERE 1").stepThis().dispose();
                    ig4Var.c.executeFast("DELETE FROM paths_by_dialog_id WHERE 1").stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    bg4.g(e2, true);
                    return;
                }
            case 21:
                TLRPC.TL_theme tL_theme = (TLRPC.TL_theme) this.b;
                ArrayList arrayList10 = cyb.F;
                int size4 = arrayList10.size();
                for (int i23 = 0; i23 < size4; i23++) {
                    TLRPC.TL_theme tL_theme2 = ((byb) arrayList10.get(i23)).G;
                    if (tL_theme2 != null && tL_theme2.id == tL_theme.id) {
                        TLRPC.Document document2 = tL_theme2.document;
                        if (document2 == null || (document = tL_theme.document) == null) {
                            return;
                        }
                        document2.file_reference = document.file_reference;
                        cyb.w1(true, false);
                        return;
                    }
                }
                return;
            case 22:
                qh4 qh4Var = (qh4) this.b;
                FilesMigrationService.d = false;
                FilesMigrationService filesMigrationService = (FilesMigrationService) qh4Var.b;
                filesMigrationService.stopForeground(true);
                filesMigrationService.stopSelf();
                return;
            case 23:
                ((ji4) this.b).k0(true);
                return;
            case 24:
                ((hi4) this.b).a.getBackground().setState(new int[0]);
                return;
            case 25:
                fk4 fk4Var = (fk4) ((ek4) this.b).g;
                ArrayList arrayList11 = fk4Var.h;
                if (dlc.h(dlc.t0).p()) {
                    return;
                }
                int i24 = 0;
                while (i24 < arrayList11.size()) {
                    if (((bk4) arrayList11.get(i24)).e && i24 != 0) {
                        t82 t82Var = fk4Var.J;
                        fk4 fk4Var2 = (fk4) t82Var.e;
                        ArrayList arrayList12 = fk4Var2.h;
                        SparseIntArray sparseIntArray2 = fk4Var2.m0;
                        int size5 = arrayList12.size();
                        if (i24 >= 0 && i24 < size5) {
                            ArrayList T0 = lj7.s1(dlc.t0).T0();
                            int i25 = sparseIntArray2.get(i24);
                            int i26 = ((bk4) arrayList12.get(i24)).a;
                            for (int i27 = i24 - 1; i27 >= 0; i27--) {
                                sparseIntArray2.put(i27 + 1, sparseIntArray2.get(i27));
                            }
                            qi7 qi7Var = (qi7) T0.remove(i24);
                            qi7Var.f = 0;
                            T0.add(0, qi7Var);
                            sparseIntArray2.put(0, i25);
                            arrayList12.add(0, (bk4) arrayList12.remove(i24));
                            ((bk4) arrayList12.get(0)).a = i26;
                            for (int i28 = 0; i28 <= i24; i28++) {
                                ((bk4) arrayList12.get(i28)).a = i28;
                                ((qi7) T0.get(i28)).f = i28;
                            }
                            int i29 = 0;
                            while (i29 <= i24) {
                                if (fk4Var2.L == i29) {
                                    int i30 = i29 == i24 ? 0 : i29 + 1;
                                    fk4Var2.M = i30;
                                    fk4Var2.L = i30;
                                }
                                if (fk4Var2.s0 == i29) {
                                    int i31 = i29 == i24 ? 0 : i29 + 1;
                                    fk4Var2.t0 = i31;
                                    fk4Var2.s0 = i31;
                                }
                                i29++;
                            }
                            t82Var.j(i24, 0);
                            fk4Var2.K.M(((bk4) arrayList12.get(i24)).a, i26);
                            fk4Var2.o();
                            fk4Var2.E = true;
                            fk4Var2.G.setItemAnimator(fk4Var2.u0);
                        }
                        fk4Var.G.A0(0);
                        fk4Var.g();
                        return;
                    }
                    i24++;
                }
                return;
            case 26:
                yk4 yk4Var = (yk4) this.b;
                bm.r(yk4Var.o0);
                yk4Var.a.a(false, true);
                return;
            case 27:
                yk4 yk4Var2 = ((mk4) this.b).a;
                yk4Var2.h(yk4Var2.F, yk4Var2.G, yk4Var2.I, yk4Var2.H, yk4Var2.E, yk4Var2.K, yk4Var2.x, false);
                return;
            case 28:
                ((FiltersSetupActivity) ((cv) this.b).h3).getMessagesController().q3();
                return;
            default:
                dl4 dl4Var = (dl4) this.b;
                dl4Var.s.a();
                dl4Var.n.invalidate();
                dl4Var.I.h0(true);
                return;
        }
    }

    public /* synthetic */ vy3(aa4 aa4Var, gp8 gp8Var) {
        this.a = (byte) 12;
        this.b = gp8Var;
    }

    public /* synthetic */ vy3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
