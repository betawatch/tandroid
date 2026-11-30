// default package

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.CancellationSignal;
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
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_feed;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.Stories.recorder.FfmpegAudioWaveformLoader;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xw3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ xw3(y64 y64Var, SurfaceTexture surfaceTexture) {
        this.a = (byte) 9;
        this.b = y64Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        int i;
        int i2;
        TLRPC.TL_messages_reportFeedEvents tL_messages_reportFeedEvents;
        bb4 bb4Var;
        TLRPC.Document document;
        int i3 = 0;
        switch (this.a) {
            case 0:
                zw3 zw3Var = (zw3) this.b;
                ArrayList arrayList = zw3Var.w;
                ArrayList arrayList2 = zw3Var.s;
                ax3 ax3Var = zw3Var.O;
                lx3 lx3Var = ax3Var.s;
                int i4 = lx3.C1;
                qu6 d0 = qu6.d0(lx3Var.a);
                String str = zw3Var.I;
                if (!"premium".equalsIgnoreCase(str)) {
                    if (ax3Var.a == 1 && bw3.d(zw3Var.I)) {
                        TLRPC.TL_messages_getStickers tL_messages_getStickers = new TLRPC.TL_messages_getStickers();
                        tL_messages_getStickers.emoticon = zw3Var.I;
                        tL_messages_getStickers.hash = 0L;
                        ConnectionsManager.getInstance(lx3Var.a).sendRequest(tL_messages_getStickers, new yw3(zw3Var, str, (byte) 0));
                        return;
                    }
                    String[] G0 = hl.G0();
                    String[] strArr = zw3Var.K;
                    if (strArr == null || !Arrays.equals(G0, strArr)) {
                        qu6.d0(lx3Var.a).O(G0, false);
                    }
                    zw3Var.K = G0;
                    d0.X(G0, zw3Var.I, false, new pu2((Object) zw3Var, (Object) str, (Object) d0, (byte) 8), false, false, false, true, 50);
                    return;
                }
                ArrayList j0 = d0.j0(7, false);
                zw3Var.y = 0;
                arrayList2.clear();
                arrayList.clear();
                zw3Var.E.clear();
                zw3Var.n.clear();
                zw3Var.y++;
                arrayList2.add(null);
                arrayList.add(0L);
                arrayList2.addAll(j0);
                zw3Var.y = j0.size() + zw3Var.y;
                zw3Var.J = zw3Var.I;
                zw3Var.f();
                pw3 pw3Var = ax3Var.b;
                int i5 = pw3.q3;
                pw3Var.C1(0, 0);
                ax3Var.f.c(false);
                ax3Var.e.n(false);
                return;
            case 1:
                ex3 ex3Var = (ex3) ((b7) this.b).b;
                if (ex3Var.n) {
                    return;
                }
                ex3Var.r.setVisibility(8);
                return;
            case 2:
                ix3 ix3Var = (ix3) ((hx3) this.b).b;
                ArrayList arrayList3 = ix3Var.o;
                if (arrayList3.isEmpty()) {
                    return;
                }
                ix3Var.l.e(true, 0.0f);
                int i6 = ix3Var.k + 1;
                ix3Var.k = i6;
                if (i6 > arrayList3.size() - 1) {
                    ix3Var.k = 0;
                }
                d79 d79Var = ix3Var.j;
                d79Var.e((k89) arrayList3.get(ix3Var.k));
                ix3Var.j = ix3Var.i;
                ix3Var.i = d79Var;
                ix3Var.p.invalidate();
                return;
            case 3:
                ((ty3) this.b).a(true, true);
                return;
            case 4:
                z04 z04Var = (z04) this.b;
                if (z04Var.a0.getEmojiView() != null) {
                    a34 emojiView = z04Var.a0.getEmojiView();
                    if (emojiView.g0) {
                        return;
                    }
                    try {
                        SparseIntArray sparseIntArray = emojiView.S.s;
                        char[] cArr = vx3.a;
                        int i7 = sparseIntArray.get(8);
                        if (i7 > 0) {
                            emojiView.Q.F0();
                            emojiView.U(i7);
                            emojiView.E(i7, hl.M(-9.0f));
                            emojiView.j(0, null);
                            return;
                        }
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
            case 5:
                z14 z14Var = (z14) this.b;
                a24 a24Var = z14Var.a;
                if (a24Var.G.W.G) {
                    return;
                }
                ArrayList arrayList4 = new ArrayList();
                a24Var.G.W.d(true);
                a24Var.F(new hy3(z14Var, arrayList4, (byte) 4), arrayList4, true);
                return;
            case 6:
                s14 s14Var = (s14) this.b;
                s14Var.x.f = true;
                s14Var.a(true);
                return;
            case 7:
                hl.Q3(((o24) this.b).h, true, true);
                return;
            case 8:
                d74 d74Var = (d74) this.b;
                sv4 sv4Var = d74Var.C;
                Context context = d74Var.e;
                String str2 = egc.a;
                int generateAudioSessionId = i00.e(context).generateAudioSessionId();
                if (generateAudioSessionId == -1) {
                    generateAudioSessionId = 0;
                }
                sv4Var.getClass();
                Looper myLooper = Looper.myLooper();
                if (myLooper == ((ukb) sv4Var.c).a.getLooper()) {
                    obj = sv4Var.e;
                } else {
                    u0f.p(myLooper == ((ukb) sv4Var.b).a.getLooper());
                    obj = sv4Var.f;
                }
                if (((Integer) obj).intValue() != generateAudioSessionId) {
                    Integer valueOf = Integer.valueOf(generateAudioSessionId);
                    sv4Var.f = valueOf;
                    zd0 zd0Var = new zd0(sv4Var, valueOf, (byte) 0);
                    ukb ukbVar = (ukb) sv4Var.c;
                    if (ukbVar.a.getLooper().getThread().isAlive()) {
                        ukbVar.e(zd0Var);
                    }
                    ukb ukbVar2 = d74Var.l.h;
                    tkb b = ukbVar2.b(40, generateAudioSessionId, 0);
                    Handler handler = ukbVar2.a;
                    Message message = b.a;
                    message.getClass();
                    handler.sendMessageAtFrontOfQueue(message);
                    b.a();
                    return;
                }
                return;
            case 9:
                d74 d74Var2 = ((y64) this.b).a;
                d74Var2.q1(null);
                d74Var2.f1(0, 0);
                return;
            case 10:
                wj8 wj8Var = (wj8) this.b;
                try {
                    synchronized (wj8Var) {
                    }
                    try {
                        wj8Var.a.d(wj8Var.c, wj8Var.d);
                        wj8Var.a(true);
                        return;
                    } catch (Throwable th) {
                        wj8Var.a(true);
                        throw th;
                    }
                } catch (p64 e) {
                    xjd.d("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e);
                    llb.h(e);
                    return;
                }
            case 11:
                new qua(((zf5) this.b).getContext()).show();
                return;
            case 12:
                int i8 = 0;
                b94 b94Var = (b94) this.b;
                LongSparseArray longSparseArray = b94Var.c;
                while (longSparseArray.size() > 0) {
                    int i9 = i8;
                    long keyAt = longSparseArray.keyAt(i9);
                    HashMap hashMap = (HashMap) longSparseArray.valueAt(i9);
                    longSparseArray.removeAt(i9);
                    ArrayList arrayList5 = new ArrayList(hashMap.keySet());
                    b94Var.d.addAll(arrayList5);
                    p8c p8cVar = new p8c((Object) b94Var, keyAt, (Object) arrayList5, (Object) hashMap, (byte) 4);
                    if (arrayList5.isEmpty()) {
                        p8cVar.a(new ArrayList());
                    } else {
                        uh7 a0 = uh7.a0(b94Var.a);
                        a0.a.c(new nv2(a0, arrayList5, p8cVar, (byte) 24));
                    }
                    i8 = 0;
                }
                longSparseArray.clear();
                return;
            case 13:
                ((ya4) this.b).b();
                return;
            case 14:
                ((fb4) this.b).a();
                return;
            case 15:
                String str3 = "feed.likePost";
                lb4 lb4Var = (lb4) this.b;
                HashMap hashMap2 = lb4Var.c;
                eb4 eb4Var = lb4Var.a;
                String str4 = eb4Var.a;
                ArrayList arrayList6 = lb4Var.b;
                lb4Var.h = false;
                lb4Var.g = false;
                if (lb4Var.f) {
                    return;
                }
                lb4Var.b();
                int i10 = wec.t0;
                for (int i11 = 0; i11 < 4; i11++) {
                    if (str4.equals(gb4.i(i11))) {
                        i10 = i11;
                    }
                }
                int g = gb4.g(i10);
                int size = arrayList6.size();
                Iterator it = arrayList6.iterator();
                while (it.hasNext()) {
                    jb4 jb4Var = (jb4) it.next();
                    int i12 = g - jb4Var.j;
                    Integer num = jb4Var.i;
                    if (i12 - (num != null ? num.intValue() / 1000 : 0) >= 3600) {
                        jb4Var.toString();
                        it.remove();
                        hashMap2.remove(Long.valueOf(jb4Var.c));
                    }
                }
                if (arrayList6.size() < size) {
                    lb4Var.c();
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
                    i13++;
                    jb4 jb4Var2 = (jb4) obj2;
                    int i14 = size2;
                    (hashMap2.containsKey(Long.valueOf(jb4Var2.c)) ? arrayList8 : arrayList7).add(jb4Var2);
                    size2 = i14;
                }
                arrayList6.clear();
                arrayList6.addAll(arrayList7);
                arrayList6.addAll(arrayList8);
                int min = arrayList7.isEmpty() ? 1 : Math.min(lb4Var.j, arrayList7.size());
                for (int i15 = 0; i15 < min; i15++) {
                    jb4 jb4Var3 = (jb4) arrayList6.get(i15);
                    if (jb4Var3.g.equals("feed.likePost") || jb4Var3.g.equals("feed.dislikePost")) {
                        min = Math.max(1, i15);
                    }
                }
                ArrayList arrayList9 = new ArrayList(arrayList6.subList(0, min));
                lb4Var.f = true;
                int i16 = lb4Var.k + 1;
                lb4Var.k = i16;
                bf bfVar = new bf((Object) lb4Var, i16, (Object) arrayList9, (byte) 5);
                int i17 = -1;
                for (int i18 = 0; i18 < 4; i18++) {
                    if (str4.equals(gb4.i(i18))) {
                        i17 = i18;
                    }
                }
                if (i17 >= 0) {
                    TLRPC.TL_messages_reportFeedEvents tL_messages_reportFeedEvents2 = new TLRPC.TL_messages_reportFeedEvents();
                    int size3 = arrayList9.size();
                    int i19 = 0;
                    while (i19 < size3) {
                        Object obj3 = arrayList9.get(i19);
                        int i20 = i19 + 1;
                        jb4 jb4Var4 = (jb4) obj3;
                        long j = jb4Var4.a;
                        hb4 hb4Var = jb4Var4.f;
                        i2 = i3;
                        int i21 = jb4Var4.d;
                        String str5 = str3;
                        int i22 = size3;
                        i = i16;
                        TLRPC.InputPeer j2 = gb4.j(i17, j, jb4Var4.b, jb4Var4.k, jb4Var4.l);
                        if (j2 == null) {
                            gb4.e.postRunnable(new db4(bfVar, (byte) 1), 0L);
                        } else {
                            if (jb4Var4.g.equals(str5) || jb4Var4.g.equals("feed.dislikePost")) {
                                TL_feed.TL_feed_likePost tL_feed_likePost = new TL_feed.TL_feed_likePost();
                                TL_feed.TL_feed_dislikePost tL_feed_dislikePost = new TL_feed.TL_feed_dislikePost();
                                tL_feed_dislikePost.peer = j2;
                                tL_feed_likePost.peer = j2;
                                tL_feed_dislikePost.msg_id = i21;
                                tL_feed_likePost.msg_id = i21;
                                tL_messages_reportFeedEvents = tL_feed_dislikePost;
                                if (jb4Var4.g.equals(str5)) {
                                    tL_messages_reportFeedEvents = tL_feed_likePost;
                                }
                                int[] iArr = {i2};
                                int i23 = i17;
                                hl.d3(new u97((Object) eb4Var, (Object) iArr, i23, (Object) tL_messages_reportFeedEvents, (Object) bfVar, (byte) 14));
                                bb4Var = new bb4((byte) 1, i23, iArr);
                                gb4.e.postRunnable(new nr6((Object) lb4Var, i, (Object) bb4Var, (Object) arrayList9, (byte) 23), 60000L);
                                return;
                            }
                            TLRPC.TL_inputFeedEvent tL_inputFeedEvent = new TLRPC.TL_inputFeedEvent();
                            tL_inputFeedEvent.peer = j2;
                            tL_inputFeedEvent.msg_id = i21;
                            tL_inputFeedEvent.action = jb4Var4.g;
                            tL_inputFeedEvent.surface = jb4Var4.e;
                            tL_inputFeedEvent.flags = 96;
                            if (hb4Var != null) {
                                String str6 = hb4Var.c;
                                int i24 = str6 != null ? 4 : i2;
                                Long l = hb4Var.a;
                                tL_inputFeedEvent.flags = 96 | i24 | (l != null ? 3 : i2);
                                tL_inputFeedEvent.recommendation_id = l != null ? l.longValue() : 0L;
                                tL_inputFeedEvent.recommendation_rank = hb4Var.b;
                                tL_inputFeedEvent.recommendation_role = str6;
                            }
                            String str7 = jb4Var4.h;
                            if (str7 != null) {
                                tL_inputFeedEvent.flags |= 8;
                                tL_inputFeedEvent.kind = str7;
                            }
                            Integer num2 = jb4Var4.i;
                            if (num2 != null) {
                                tL_inputFeedEvent.flags |= 16;
                                tL_inputFeedEvent.duration_ms = num2.intValue();
                            }
                            tL_inputFeedEvent.event_time = jb4Var4.j;
                            tL_inputFeedEvent.random_id = jb4Var4.c;
                            tL_messages_reportFeedEvents2.events.add(tL_inputFeedEvent);
                            size3 = i22;
                            str3 = str5;
                            i3 = i2;
                            i19 = i20;
                            i16 = i;
                        }
                    }
                    i = i16;
                    i2 = i3;
                    tL_messages_reportFeedEvents = tL_messages_reportFeedEvents2;
                    int[] iArr2 = {i2};
                    int i232 = i17;
                    hl.d3(new u97((Object) eb4Var, (Object) iArr2, i232, (Object) tL_messages_reportFeedEvents, (Object) bfVar, (byte) 14));
                    bb4Var = new bb4((byte) 1, i232, iArr2);
                    gb4.e.postRunnable(new nr6((Object) lb4Var, i, (Object) bb4Var, (Object) arrayList9, (byte) 23), 60000L);
                    return;
                }
                gb4.e.postRunnable(new db4(bfVar, false ? 1 : 0), 0L);
                i = i16;
                bb4Var = null;
                gb4.e.postRunnable(new nr6((Object) lb4Var, i, (Object) bb4Var, (Object) arrayList9, (byte) 23), 60000L);
                return;
            case 16:
                ((FfmpegAudioWaveformLoader) this.b).lambda$destroy$2();
                return;
            case 17:
                kd4 kd4Var = (kd4) this.b;
                kd4Var.c();
                try {
                    kd4Var.c.executeFast("DELETE FROM paths WHERE 1").stepThis().dispose();
                    kd4Var.c.executeFast("DELETE FROM paths_by_dialog_id WHERE 1").stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    ed4.g(e2, true);
                    return;
                }
            case 18:
                TLRPC.TL_theme tL_theme = (TLRPC.TL_theme) this.b;
                ArrayList arrayList10 = xrb.F;
                int size4 = arrayList10.size();
                for (int i25 = 0; i25 < size4; i25++) {
                    TLRPC.TL_theme tL_theme2 = ((wrb) arrayList10.get(i25)).G;
                    if (tL_theme2 != null && tL_theme2.id == tL_theme.id) {
                        TLRPC.Document document2 = tL_theme2.document;
                        if (document2 == null || (document = tL_theme.document) == null) {
                            return;
                        }
                        document2.file_reference = document.file_reference;
                        xrb.w1(true, false);
                        return;
                    }
                }
                return;
            case 19:
                te4 te4Var = (te4) this.b;
                FilesMigrationService.d = false;
                FilesMigrationService filesMigrationService = (FilesMigrationService) te4Var.b;
                filesMigrationService.stopForeground(true);
                filesMigrationService.stopSelf();
                return;
            case 20:
                ((mf4) this.b).i0(true);
                return;
            case 21:
                ((kf4) this.b).a.getBackground().setState(new int[0]);
                return;
            case 22:
                ih4 ih4Var = (ih4) ((hh4) this.b).g;
                ArrayList arrayList11 = ih4Var.h;
                if (wec.h(wec.t0).p()) {
                    return;
                }
                int i26 = 0;
                while (i26 < arrayList11.size()) {
                    if (((eh4) arrayList11.get(i26)).e && i26 != 0) {
                        s20 s20Var = ih4Var.J;
                        ih4 ih4Var2 = (ih4) s20Var.e;
                        ArrayList arrayList12 = ih4Var2.h;
                        SparseIntArray sparseIntArray2 = ih4Var2.m0;
                        int size5 = arrayList12.size();
                        if (i26 >= 0 && i26 < size5) {
                            ArrayList T0 = ef7.s1(wec.t0).T0();
                            int i27 = sparseIntArray2.get(i26);
                            int i28 = ((eh4) arrayList12.get(i26)).a;
                            for (int i29 = i26 - 1; i29 >= 0; i29--) {
                                sparseIntArray2.put(i29 + 1, sparseIntArray2.get(i29));
                            }
                            ke7 ke7Var = (ke7) T0.remove(i26);
                            ke7Var.f = 0;
                            T0.add(0, ke7Var);
                            sparseIntArray2.put(0, i27);
                            arrayList12.add(0, (eh4) arrayList12.remove(i26));
                            ((eh4) arrayList12.get(0)).a = i28;
                            for (int i30 = 0; i30 <= i26; i30++) {
                                ((eh4) arrayList12.get(i30)).a = i30;
                                ((ke7) T0.get(i30)).f = i30;
                            }
                            int i31 = 0;
                            while (i31 <= i26) {
                                if (ih4Var2.L == i31) {
                                    int i32 = i31 == i26 ? 0 : i31 + 1;
                                    ih4Var2.M = i32;
                                    ih4Var2.L = i32;
                                }
                                if (ih4Var2.s0 == i31) {
                                    int i33 = i31 == i26 ? 0 : i31 + 1;
                                    ih4Var2.t0 = i33;
                                    ih4Var2.s0 = i33;
                                }
                                i31++;
                            }
                            s20Var.j(i26, 0);
                            ih4Var2.K.m(((eh4) arrayList12.get(i26)).a, i28);
                            ih4Var2.o();
                            ih4Var2.E = true;
                            ih4Var2.G.setItemAnimator(ih4Var2.u0);
                        }
                        ih4Var.G.y0(0);
                        ih4Var.g();
                        return;
                    }
                    i26++;
                }
                return;
            case 23:
                ci4 ci4Var = (ci4) this.b;
                hl.r(ci4Var.o0);
                ci4Var.a.a(false, true);
                return;
            case 24:
                ci4 ci4Var2 = ((ph4) this.b).a;
                ci4Var2.h(ci4Var2.F, ci4Var2.G, ci4Var2.I, ci4Var2.H, ci4Var2.E, ci4Var2.K, ci4Var2.x, false);
                return;
            case 25:
                ((FiltersSetupActivity) ((fu) this.b).g3).getMessagesController().q3();
                return;
            case 26:
                ii4 ii4Var = (ii4) this.b;
                ii4Var.s.a();
                ii4Var.n.invalidate();
                ii4Var.I.f0(true);
                return;
            case 27:
                FiltersSetupActivity filtersSetupActivity = (FiltersSetupActivity) ((hh4) this.b).g;
                if (!wec.h(wec.t0).p()) {
                    ArrayList T02 = filtersSetupActivity.getMessagesController().T0();
                    int i34 = 0;
                    while (true) {
                        if (i34 < T02.size()) {
                            if (!((ke7) T02.get(i34)).d() || i34 == 0) {
                                i34++;
                            } else {
                                FiltersSetupActivity filtersSetupActivity2 = filtersSetupActivity.b.e;
                                ArrayList arrayList13 = filtersSetupActivity2.getMessagesController().G0;
                                if (i34 >= 0 && i34 < arrayList13.size()) {
                                    arrayList13.add(0, (ke7) arrayList13.remove(i34));
                                    for (int i35 = 0; i35 <= i34; i35++) {
                                        ((ke7) arrayList13.get(i35)).f = i35;
                                    }
                                    filtersSetupActivity2.e = true;
                                    filtersSetupActivity2.f0(true);
                                }
                                filtersSetupActivity.a.y0(0);
                                try {
                                    filtersSetupActivity.fragmentView.performHapticFeedback(3, 1);
                                } catch (Exception unused2) {
                                }
                                e31.b0(filtersSetupActivity).J(R.raw.filter_reorder, hl.T2(xd6.a0("LimitReachedReorderFolder", null, 2131748690, xd6.M0(2131750764, null))), xd6.M0(2131746754, null), 5000, false, new fi4(filtersSetupActivity, (byte) 2)).j();
                            }
                        }
                    }
                }
                filtersSetupActivity.e0(null);
                return;
            case 28:
                ((CancellationSignal) this.b).cancel();
                return;
            default:
                uk4 uk4Var = (uk4) this.b;
                if (uk4Var.c) {
                    return;
                }
                uk4Var.setLayerType(0, null);
                return;
        }
    }

    public /* synthetic */ xw3(n74 n74Var, wj8 wj8Var) {
        this.a = (byte) 10;
        this.b = wj8Var;
    }

    public /* synthetic */ xw3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
