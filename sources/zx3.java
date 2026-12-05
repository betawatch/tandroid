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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zx3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ zx3(o84 o84Var, SurfaceTexture surfaceTexture) {
        this.a = (byte) 11;
        this.b = o84Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        int i;
        ArrayList arrayList;
        bd4 bd4Var;
        int i2;
        String str;
        long j;
        TLRPC.Document document;
        switch (this.a) {
            case 0:
                y28 y28Var = (y28) this.b;
                u31.e();
                mr8 mr8Var = new mr8((e) new pv0(y28Var), 14, false);
                mr8Var.setOnDismissListener(new h5((byte) 6));
                mr8Var.show();
                return;
            case 1:
                ((ly3) this.b).F();
                return;
            case 2:
                sy3 sy3Var = (sy3) this.b;
                ArrayList arrayList2 = sy3Var.w;
                ArrayList arrayList3 = sy3Var.s;
                ty3 ty3Var = sy3Var.O;
                ez3 ez3Var = ty3Var.s;
                int i3 = ez3.y1;
                sw6 d0 = sw6.d0(ez3Var.a);
                String str2 = sy3Var.I;
                if (!"premium".equalsIgnoreCase(str2)) {
                    if (ty3Var.a == 1 && ux3.d(sy3Var.I)) {
                        TLRPC.TL_messages_getStickers tL_messages_getStickers = new TLRPC.TL_messages_getStickers();
                        tL_messages_getStickers.emoticon = sy3Var.I;
                        tL_messages_getStickers.hash = 0L;
                        ConnectionsManager.getInstance(ez3Var.a).sendRequest(tL_messages_getStickers, new ry3(sy3Var, str2, (byte) 0));
                        return;
                    }
                    String[] G0 = pl.G0();
                    String[] strArr = sy3Var.K;
                    if (strArr == null || !Arrays.equals(G0, strArr)) {
                        sw6.d0(ez3Var.a).O(G0, false);
                    }
                    sy3Var.K = G0;
                    d0.X(G0, sy3Var.I, false, new bw2((Object) sy3Var, (Object) str2, (Object) d0, (byte) 8), false, false, false, true, 50);
                    return;
                }
                ArrayList j0 = d0.j0(7, false);
                sy3Var.y = 0;
                arrayList3.clear();
                arrayList2.clear();
                sy3Var.E.clear();
                sy3Var.n.clear();
                sy3Var.y++;
                arrayList3.add(null);
                arrayList2.add(0L);
                arrayList3.addAll(j0);
                sy3Var.y = j0.size() + sy3Var.y;
                sy3Var.J = sy3Var.I;
                sy3Var.f();
                jy3 jy3Var = ty3Var.b;
                int i4 = jy3.q3;
                jy3Var.F1(0, 0);
                ty3Var.f.c(false);
                ty3Var.e.n(false);
                return;
            case 3:
                xy3 xy3Var = (xy3) ((c7) this.b).b;
                if (xy3Var.n) {
                    return;
                }
                xy3Var.r.setVisibility(8);
                return;
            case 4:
                bz3 bz3Var = (bz3) ((az3) this.b).b;
                ArrayList arrayList4 = bz3Var.o;
                if (arrayList4.isEmpty()) {
                    return;
                }
                bz3Var.l.e(true, 0.0f);
                int i5 = bz3Var.k + 1;
                bz3Var.k = i5;
                if (i5 > arrayList4.size() - 1) {
                    bz3Var.k = 0;
                }
                ha9 ha9Var = bz3Var.j;
                ha9Var.e((nb9) arrayList4.get(bz3Var.k));
                bz3Var.j = bz3Var.i;
                bz3Var.i = ha9Var;
                bz3Var.p.invalidate();
                return;
            case 5:
                ((l04) this.b).a(true, true);
                return;
            case 6:
                r24 r24Var = (r24) this.b;
                if (r24Var.a0.getEmojiView() != null) {
                    s44 emojiView = r24Var.a0.getEmojiView();
                    if (emojiView.g0) {
                        return;
                    }
                    try {
                        SparseIntArray sparseIntArray = emojiView.S.s;
                        char[] cArr = oz3.a;
                        int i6 = sparseIntArray.get(8);
                        if (i6 > 0) {
                            emojiView.Q.G0();
                            emojiView.V(i6);
                            emojiView.E(i6, pl.M(-9.0f));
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
                r34 r34Var = (r34) this.b;
                s34 s34Var = r34Var.a;
                if (s34Var.G.W.G) {
                    return;
                }
                ArrayList arrayList5 = new ArrayList();
                s34Var.G.W.d(true);
                s34Var.F(new d24(r34Var, arrayList5, (byte) 3), arrayList5, true);
                return;
            case 8:
                k34 k34Var = (k34) this.b;
                k34Var.x.f = true;
                k34Var.a(true);
                return;
            case 9:
                pl.R3(((g44) this.b).h, true, true);
                return;
            case 10:
                t84 t84Var = (t84) this.b;
                sx4 sx4Var = t84Var.C;
                Context context = t84Var.e;
                String str3 = wjc.a;
                int generateAudioSessionId = h10.e(context).generateAudioSessionId();
                if (generateAudioSessionId == -1) {
                    generateAudioSessionId = 0;
                }
                sx4Var.getClass();
                Looper myLooper = Looper.myLooper();
                if (myLooper == ((gob) sx4Var.c).a.getLooper()) {
                    obj = sx4Var.e;
                } else {
                    q4f.p(myLooper == ((gob) sx4Var.b).a.getLooper());
                    obj = sx4Var.f;
                }
                if (((Integer) obj).intValue() != generateAudioSessionId) {
                    Integer valueOf = Integer.valueOf(generateAudioSessionId);
                    sx4Var.f = valueOf;
                    xe0 xe0Var = new xe0(sx4Var, valueOf, (byte) 0);
                    gob gobVar = (gob) sx4Var.c;
                    if (gobVar.a.getLooper().getThread().isAlive()) {
                        gobVar.e(xe0Var);
                    }
                    gob gobVar2 = t84Var.l.h;
                    fob b = gobVar2.b(40, generateAudioSessionId, 0);
                    Handler handler = gobVar2.a;
                    Message message = b.a;
                    message.getClass();
                    handler.sendMessageAtFrontOfQueue(message);
                    b.a();
                    return;
                }
                return;
            case 11:
                t84 t84Var2 = ((o84) this.b).a;
                t84Var2.q1(null);
                t84Var2.f1(0, 0);
                return;
            case 12:
                zm8 zm8Var = (zm8) this.b;
                try {
                    synchronized (zm8Var) {
                    }
                    try {
                        zm8Var.a.d(zm8Var.c, zm8Var.d);
                        zm8Var.a(true);
                        return;
                    } catch (Throwable th) {
                        zm8Var.a(true);
                        throw th;
                    }
                } catch (f84 e) {
                    qnd.d("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e);
                    xob.d(e);
                    return;
                }
            case 13:
                new bya(((ai5) this.b).getContext()).show();
                return;
            case 14:
                qa4 qa4Var = (qa4) this.b;
                LongSparseArray longSparseArray = qa4Var.c;
                while (longSparseArray.size() > 0) {
                    long keyAt = longSparseArray.keyAt(0);
                    HashMap hashMap = (HashMap) longSparseArray.valueAt(0);
                    longSparseArray.removeAt(0);
                    ArrayList arrayList6 = new ArrayList(hashMap.keySet());
                    qa4Var.d.addAll(arrayList6);
                    dcc dccVar = new dcc((Object) qa4Var, keyAt, (Object) arrayList6, (Object) hashMap, (byte) 4);
                    if (arrayList6.isEmpty()) {
                        dccVar.a(new ArrayList());
                    } else {
                        ak7 a0 = ak7.a0(qa4Var.a);
                        a0.a.b(new dx2(a0, arrayList6, dccVar, (byte) 23));
                    }
                }
                longSparseArray.clear();
                return;
            case 15:
                xc4 xc4Var = (xc4) this.b;
                xc4Var.a(xc4Var.L);
                return;
            case 16:
                ((yc4) this.b).b();
                return;
            case 17:
                ((fd4) this.b).a();
                return;
            case 18:
                String str4 = "feed.dislikePost";
                String str5 = "feed.likePost";
                ld4 ld4Var = (ld4) this.b;
                HashMap hashMap2 = ld4Var.c;
                ed4 ed4Var = ld4Var.a;
                String str6 = ed4Var.a;
                ArrayList arrayList7 = ld4Var.b;
                ld4Var.h = false;
                ld4Var.g = false;
                if (ld4Var.f) {
                    return;
                }
                ld4Var.b();
                int i7 = nic.t0;
                for (int i8 = 0; i8 < 4; i8++) {
                    if (str6.equals(gd4.i(i8))) {
                        i7 = i8;
                    }
                }
                int g = gd4.g(i7);
                int size = arrayList7.size();
                Iterator it = arrayList7.iterator();
                while (it.hasNext()) {
                    jd4 jd4Var = (jd4) it.next();
                    int i9 = g - jd4Var.j;
                    Integer num = jd4Var.i;
                    if (i9 - (num != null ? num.intValue() / 1000 : 0) >= 3600) {
                        jd4Var.toString();
                        it.remove();
                        hashMap2.remove(Long.valueOf(jd4Var.c));
                    }
                }
                if (arrayList7.size() < size) {
                    ld4Var.c();
                }
                if (arrayList7.isEmpty()) {
                    return;
                }
                ArrayList arrayList8 = new ArrayList();
                ArrayList arrayList9 = new ArrayList();
                int size2 = arrayList7.size();
                int i10 = 0;
                while (i10 < size2) {
                    Object obj2 = arrayList7.get(i10);
                    i10++;
                    jd4 jd4Var2 = (jd4) obj2;
                    (hashMap2.containsKey(Long.valueOf(jd4Var2.c)) ? arrayList9 : arrayList8).add(jd4Var2);
                }
                arrayList7.clear();
                arrayList7.addAll(arrayList8);
                arrayList7.addAll(arrayList9);
                int min = arrayList8.isEmpty() ? 1 : Math.min(ld4Var.j, arrayList8.size());
                for (int i11 = 0; i11 < min; i11++) {
                    jd4 jd4Var3 = (jd4) arrayList7.get(i11);
                    if (jd4Var3.g.equals("feed.likePost") || jd4Var3.g.equals("feed.dislikePost")) {
                        min = Math.max(1, i11);
                    }
                }
                ArrayList arrayList10 = new ArrayList(arrayList7.subList(0, min));
                ld4Var.f = true;
                int i12 = ld4Var.k + 1;
                ld4Var.k = i12;
                kf kfVar = new kf((Object) ld4Var, i12, (Object) arrayList10, (byte) 5);
                int i13 = -1;
                for (int i14 = 0; i14 < 4; i14++) {
                    if (str6.equals(gd4.i(i14))) {
                        i13 = i14;
                    }
                }
                if (i13 >= 0) {
                    TLRPC.TL_messages_reportFeedEvents tL_messages_reportFeedEvents = new TLRPC.TL_messages_reportFeedEvents();
                    int size3 = arrayList10.size();
                    int i15 = 0;
                    while (i15 < size3) {
                        Object obj3 = arrayList10.get(i15);
                        i15++;
                        jd4 jd4Var4 = (jd4) obj3;
                        arrayList = arrayList10;
                        long j2 = jd4Var4.a;
                        hd4 hd4Var = jd4Var4.f;
                        int i16 = jd4Var4.d;
                        String str7 = str5;
                        TLRPC.InputPeer j3 = gd4.j(i13, j2, jd4Var4.b, jd4Var4.k, jd4Var4.l);
                        if (j3 == null) {
                            gd4.e.postRunnable(new dd4(kfVar, (byte) 1), 0L);
                            i = i12;
                        } else {
                            if (jd4Var4.g.equals(str7) || jd4Var4.g.equals(str4)) {
                                i = i12;
                                TL_feed.TL_feed_likePost tL_feed_likePost = new TL_feed.TL_feed_likePost();
                                TL_feed.TL_feed_dislikePost tL_feed_dislikePost = new TL_feed.TL_feed_dislikePost();
                                tL_feed_dislikePost.peer = j3;
                                tL_feed_likePost.peer = j3;
                                tL_feed_dislikePost.msg_id = i16;
                                tL_feed_likePost.msg_id = i16;
                                tL_messages_reportFeedEvents = jd4Var4.g.equals(str7) ? tL_feed_likePost : tL_feed_dislikePost;
                                int[] iArr = {0};
                                int i17 = i13;
                                pl.e3(new zb7((Object) ed4Var, (Object) iArr, i17, (Object) tL_messages_reportFeedEvents, (Object) kfVar, (byte) 14));
                                bd4Var = new bd4((byte) 1, i17, iArr);
                                gd4.e.postRunnable(new pt6((Object) ld4Var, i, (Object) bd4Var, (Object) arrayList, (byte) 23), 60000L);
                                return;
                            }
                            TLRPC.TL_inputFeedEvent tL_inputFeedEvent = new TLRPC.TL_inputFeedEvent();
                            tL_inputFeedEvent.peer = j3;
                            tL_inputFeedEvent.msg_id = i16;
                            tL_inputFeedEvent.action = jd4Var4.g;
                            tL_inputFeedEvent.surface = jd4Var4.e;
                            tL_inputFeedEvent.flags = 96;
                            if (hd4Var != null) {
                                String str8 = hd4Var.c;
                                int i18 = str8 != null ? 4 : 0;
                                Long l = hd4Var.a;
                                tL_inputFeedEvent.flags = 96 | i18 | (l != null ? 3 : 0);
                                if (l != null) {
                                    str = str4;
                                    i2 = i12;
                                    j = l.longValue();
                                } else {
                                    i2 = i12;
                                    str = str4;
                                    j = 0;
                                }
                                tL_inputFeedEvent.recommendation_id = j;
                                tL_inputFeedEvent.recommendation_rank = hd4Var.b;
                                tL_inputFeedEvent.recommendation_role = str8;
                            } else {
                                i2 = i12;
                                str = str4;
                            }
                            String str9 = jd4Var4.h;
                            if (str9 != null) {
                                tL_inputFeedEvent.flags |= 8;
                                tL_inputFeedEvent.kind = str9;
                            }
                            Integer num2 = jd4Var4.i;
                            if (num2 != null) {
                                tL_inputFeedEvent.flags |= 16;
                                tL_inputFeedEvent.duration_ms = num2.intValue();
                            }
                            tL_inputFeedEvent.event_time = jd4Var4.j;
                            tL_inputFeedEvent.random_id = jd4Var4.c;
                            tL_messages_reportFeedEvents.events.add(tL_inputFeedEvent);
                            arrayList10 = arrayList;
                            str5 = str7;
                            str4 = str;
                            i12 = i2;
                        }
                    }
                    i = i12;
                    arrayList = arrayList10;
                    int[] iArr2 = {0};
                    int i172 = i13;
                    pl.e3(new zb7((Object) ed4Var, (Object) iArr2, i172, (Object) tL_messages_reportFeedEvents, (Object) kfVar, (byte) 14));
                    bd4Var = new bd4((byte) 1, i172, iArr2);
                    gd4.e.postRunnable(new pt6((Object) ld4Var, i, (Object) bd4Var, (Object) arrayList, (byte) 23), 60000L);
                    return;
                }
                gd4.e.postRunnable(new dd4(kfVar, (byte) 0), 0L);
                i = i12;
                arrayList = arrayList10;
                bd4Var = null;
                gd4.e.postRunnable(new pt6((Object) ld4Var, i, (Object) bd4Var, (Object) arrayList, (byte) 23), 60000L);
                return;
            case 19:
                ((FfmpegAudioWaveformLoader) this.b).lambda$destroy$2();
                return;
            case 20:
                lf4 lf4Var = (lf4) this.b;
                lf4Var.c();
                try {
                    lf4Var.c.executeFast("DELETE FROM paths WHERE 1").stepThis().dispose();
                    lf4Var.c.executeFast("DELETE FROM paths_by_dialog_id WHERE 1").stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    ef4.g(e2, true);
                    return;
                }
            case 21:
                TLRPC.TL_theme tL_theme = (TLRPC.TL_theme) this.b;
                ArrayList arrayList11 = lvb.F;
                int size4 = arrayList11.size();
                for (int i19 = 0; i19 < size4; i19++) {
                    TLRPC.TL_theme tL_theme2 = ((kvb) arrayList11.get(i19)).G;
                    if (tL_theme2 != null && tL_theme2.id == tL_theme.id) {
                        TLRPC.Document document2 = tL_theme2.document;
                        if (document2 == null || (document = tL_theme.document) == null) {
                            return;
                        }
                        document2.file_reference = document.file_reference;
                        lvb.w1(true, false);
                        return;
                    }
                }
                return;
            case 22:
                ug4 ug4Var = (ug4) this.b;
                FilesMigrationService.d = false;
                FilesMigrationService filesMigrationService = (FilesMigrationService) ug4Var.b;
                filesMigrationService.stopForeground(true);
                filesMigrationService.stopSelf();
                return;
            case 23:
                ((nh4) this.b).j0(true);
                return;
            case 24:
                ((lh4) this.b).a.getBackground().setState(new int[0]);
                return;
            case 25:
                kj4 kj4Var = (kj4) ((jj4) this.b).g;
                ArrayList arrayList12 = kj4Var.h;
                if (nic.h(nic.t0).p()) {
                    return;
                }
                int i20 = 0;
                while (i20 < arrayList12.size()) {
                    if (((gj4) arrayList12.get(i20)).e && i20 != 0) {
                        q30 q30Var = kj4Var.J;
                        kj4 kj4Var2 = (kj4) q30Var.e;
                        ArrayList arrayList13 = kj4Var2.h;
                        SparseIntArray sparseIntArray2 = kj4Var2.m0;
                        int size5 = arrayList13.size();
                        if (i20 >= 0 && i20 < size5) {
                            ArrayList T0 = kh7.s1(nic.t0).T0();
                            int i21 = sparseIntArray2.get(i20);
                            int i22 = ((gj4) arrayList13.get(i20)).a;
                            for (int i23 = i20 - 1; i23 >= 0; i23--) {
                                sparseIntArray2.put(i23 + 1, sparseIntArray2.get(i23));
                            }
                            qg7 qg7Var = (qg7) T0.remove(i20);
                            qg7Var.f = 0;
                            T0.add(0, qg7Var);
                            sparseIntArray2.put(0, i21);
                            arrayList13.add(0, (gj4) arrayList13.remove(i20));
                            ((gj4) arrayList13.get(0)).a = i22;
                            for (int i24 = 0; i24 <= i20; i24++) {
                                ((gj4) arrayList13.get(i24)).a = i24;
                                ((qg7) T0.get(i24)).f = i24;
                            }
                            int i25 = 0;
                            while (i25 <= i20) {
                                if (kj4Var2.L == i25) {
                                    int i26 = i25 == i20 ? 0 : i25 + 1;
                                    kj4Var2.M = i26;
                                    kj4Var2.L = i26;
                                }
                                if (kj4Var2.s0 == i25) {
                                    int i27 = i25 == i20 ? 0 : i25 + 1;
                                    kj4Var2.t0 = i27;
                                    kj4Var2.s0 = i27;
                                }
                                i25++;
                            }
                            q30Var.j(i20, 0);
                            kj4Var2.K.l(((gj4) arrayList13.get(i20)).a, i22);
                            kj4Var2.o();
                            kj4Var2.E = true;
                            kj4Var2.G.setItemAnimator(kj4Var2.u0);
                        }
                        kj4Var.G.z0(0);
                        kj4Var.g();
                        return;
                    }
                    i20++;
                }
                return;
            case 26:
                ek4 ek4Var = (ek4) this.b;
                pl.r(ek4Var.o0);
                ek4Var.a.a(false, true);
                return;
            case 27:
                ek4 ek4Var2 = ((sj4) this.b).a;
                ek4Var2.h(ek4Var2.F, ek4Var2.G, ek4Var2.I, ek4Var2.H, ek4Var2.E, ek4Var2.K, ek4Var2.x, false);
                return;
            case 28:
                ((FiltersSetupActivity) ((su) this.b).g3).getMessagesController().q3();
                return;
            default:
                jk4 jk4Var = (jk4) this.b;
                jk4Var.s.a();
                jk4Var.n.invalidate();
                jk4Var.I.g0(true);
                return;
        }
    }

    public /* synthetic */ zx3(d94 d94Var, zm8 zm8Var) {
        this.a = (byte) 12;
        this.b = zm8Var;
    }

    public /* synthetic */ zx3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
