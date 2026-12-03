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
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_feed;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.Stories.recorder.FfmpegAudioWaveformLoader;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xx3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ xx3(o84 o84Var, SurfaceTexture surfaceTexture) {
        this.a = (byte) 11;
        this.b = o84Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        int i;
        int i2;
        TLRPC.TL_messages_reportFeedEvents tL_messages_reportFeedEvents;
        qc4 qc4Var;
        TLRPC.Document document;
        int i3 = 0;
        switch (this.a) {
            case 0:
                q18 q18Var = (q18) this.b;
                t31.e();
                cq8 cq8Var = new cq8((e) new ov0(q18Var), 14, false);
                cq8Var.setOnDismissListener(new h5((byte) 6));
                cq8Var.show();
                return;
            case 1:
                ((jy3) this.b).F();
                return;
            case 2:
                qy3 qy3Var = (qy3) this.b;
                ArrayList arrayList = qy3Var.w;
                ArrayList arrayList2 = qy3Var.s;
                ry3 ry3Var = qy3Var.O;
                cz3 cz3Var = ry3Var.s;
                int i4 = cz3.y1;
                gw6 d0 = gw6.d0(cz3Var.a);
                String str = qy3Var.I;
                if (!"premium".equalsIgnoreCase(str)) {
                    if (ry3Var.a == 1 && sx3.d(qy3Var.I)) {
                        TLRPC.TL_messages_getStickers tL_messages_getStickers = new TLRPC.TL_messages_getStickers();
                        tL_messages_getStickers.emoticon = qy3Var.I;
                        tL_messages_getStickers.hash = 0L;
                        ConnectionsManager.getInstance(cz3Var.a).sendRequest(tL_messages_getStickers, new py3(qy3Var, str, (byte) 0));
                        return;
                    }
                    String[] G0 = ol.G0();
                    String[] strArr = qy3Var.K;
                    if (strArr == null || !Arrays.equals(G0, strArr)) {
                        gw6.d0(cz3Var.a).O(G0, false);
                    }
                    qy3Var.K = G0;
                    d0.X(G0, qy3Var.I, false, new bw2((Object) qy3Var, (Object) str, (Object) d0, (byte) 8), false, false, false, true, 50);
                    return;
                }
                ArrayList j0 = d0.j0(7, false);
                qy3Var.y = 0;
                arrayList2.clear();
                arrayList.clear();
                qy3Var.E.clear();
                qy3Var.n.clear();
                qy3Var.y++;
                arrayList2.add(null);
                arrayList.add(0L);
                arrayList2.addAll(j0);
                qy3Var.y = j0.size() + qy3Var.y;
                qy3Var.J = qy3Var.I;
                qy3Var.f();
                hy3 hy3Var = ry3Var.b;
                int i5 = hy3.q3;
                hy3Var.G1(0, 0);
                ry3Var.f.c(false);
                ry3Var.e.n(false);
                return;
            case 3:
                vy3 vy3Var = (vy3) ((b7) this.b).b;
                if (vy3Var.n) {
                    return;
                }
                vy3Var.r.setVisibility(8);
                return;
            case 4:
                zy3 zy3Var = (zy3) ((yy3) this.b).b;
                ArrayList arrayList3 = zy3Var.o;
                if (arrayList3.isEmpty()) {
                    return;
                }
                zy3Var.l.e(true, 0.0f);
                int i6 = zy3Var.k + 1;
                zy3Var.k = i6;
                if (i6 > arrayList3.size() - 1) {
                    zy3Var.k = 0;
                }
                y89 y89Var = zy3Var.j;
                y89Var.e((ea9) arrayList3.get(zy3Var.k));
                zy3Var.j = zy3Var.i;
                zy3Var.i = y89Var;
                zy3Var.p.invalidate();
                return;
            case 5:
                ((k04) this.b).a(true, true);
                return;
            case 6:
                q24 q24Var = (q24) this.b;
                if (q24Var.a0.getEmojiView() != null) {
                    r44 emojiView = q24Var.a0.getEmojiView();
                    if (emojiView.g0) {
                        return;
                    }
                    try {
                        SparseIntArray sparseIntArray = emojiView.S.s;
                        char[] cArr = mz3.a;
                        int i7 = sparseIntArray.get(8);
                        if (i7 > 0) {
                            emojiView.Q.G0();
                            emojiView.V(i7);
                            emojiView.E(i7, ol.M(-9.0f));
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
                q34 q34Var = (q34) this.b;
                r34 r34Var = q34Var.a;
                if (r34Var.G.W.G) {
                    return;
                }
                ArrayList arrayList4 = new ArrayList();
                r34Var.G.W.d(true);
                r34Var.F(new c24(q34Var, arrayList4, (byte) 3), arrayList4, true);
                return;
            case 8:
                j34 j34Var = (j34) this.b;
                j34Var.x.f = true;
                j34Var.a(true);
                return;
            case 9:
                ol.Q3(((f44) this.b).h, true, true);
                return;
            case 10:
                t84 t84Var = (t84) this.b;
                ix4 ix4Var = t84Var.C;
                Context context = t84Var.e;
                String str2 = gic.a;
                int generateAudioSessionId = g10.e(context).generateAudioSessionId();
                if (generateAudioSessionId == -1) {
                    generateAudioSessionId = 0;
                }
                ix4Var.getClass();
                Looper myLooper = Looper.myLooper();
                if (myLooper == ((smb) ix4Var.c).a.getLooper()) {
                    obj = ix4Var.e;
                } else {
                    v2f.p(myLooper == ((smb) ix4Var.b).a.getLooper());
                    obj = ix4Var.f;
                }
                if (((Integer) obj).intValue() != generateAudioSessionId) {
                    Integer valueOf = Integer.valueOf(generateAudioSessionId);
                    ix4Var.f = valueOf;
                    we0 we0Var = new we0(ix4Var, valueOf, (byte) 0);
                    smb smbVar = (smb) ix4Var.c;
                    if (smbVar.a.getLooper().getThread().isAlive()) {
                        smbVar.e(we0Var);
                    }
                    smb smbVar2 = t84Var.l.h;
                    rmb b = smbVar2.b(40, generateAudioSessionId, 0);
                    Handler handler = smbVar2.a;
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
                rl8 rl8Var = (rl8) this.b;
                try {
                    synchronized (rl8Var) {
                    }
                    try {
                        rl8Var.a.d(rl8Var.c, rl8Var.d);
                        rl8Var.a(true);
                        return;
                    } catch (Throwable th) {
                        rl8Var.a(true);
                        throw th;
                    }
                } catch (f84 e) {
                    amd.d("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e);
                    jnb.h(e);
                    return;
                }
            case 13:
                new nwa(((qh5) this.b).getContext()).show();
                return;
            case 14:
                int i8 = 0;
                qa4 qa4Var = (qa4) this.b;
                LongSparseArray longSparseArray = qa4Var.c;
                while (longSparseArray.size() > 0) {
                    int i9 = i8;
                    long keyAt = longSparseArray.keyAt(i9);
                    HashMap hashMap = (HashMap) longSparseArray.valueAt(i9);
                    longSparseArray.removeAt(i9);
                    ArrayList arrayList5 = new ArrayList(hashMap.keySet());
                    qa4Var.d.addAll(arrayList5);
                    pac pacVar = new pac((Object) qa4Var, keyAt, (Object) arrayList5, (Object) hashMap, (byte) 4);
                    if (arrayList5.isEmpty()) {
                        pacVar.a(new ArrayList());
                    } else {
                        oj7 a0 = oj7.a0(qa4Var.a);
                        a0.a.c(new dx2(a0, arrayList5, pacVar, (byte) 23));
                    }
                    i8 = 0;
                }
                longSparseArray.clear();
                return;
            case 15:
                ((nc4) this.b).b();
                return;
            case 16:
                ((uc4) this.b).a();
                return;
            case 17:
                String str3 = "feed.likePost";
                ad4 ad4Var = (ad4) this.b;
                HashMap hashMap2 = ad4Var.c;
                tc4 tc4Var = ad4Var.a;
                String str4 = tc4Var.a;
                ArrayList arrayList6 = ad4Var.b;
                ad4Var.h = false;
                ad4Var.g = false;
                if (ad4Var.f) {
                    return;
                }
                ad4Var.b();
                int i10 = xgc.t0;
                for (int i11 = 0; i11 < 4; i11++) {
                    if (str4.equals(vc4.i(i11))) {
                        i10 = i11;
                    }
                }
                int g = vc4.g(i10);
                int size = arrayList6.size();
                Iterator it = arrayList6.iterator();
                while (it.hasNext()) {
                    yc4 yc4Var = (yc4) it.next();
                    int i12 = g - yc4Var.j;
                    Integer num = yc4Var.i;
                    if (i12 - (num != null ? num.intValue() / 1000 : 0) >= 3600) {
                        yc4Var.toString();
                        it.remove();
                        hashMap2.remove(Long.valueOf(yc4Var.c));
                    }
                }
                if (arrayList6.size() < size) {
                    ad4Var.c();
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
                    yc4 yc4Var2 = (yc4) obj2;
                    (hashMap2.containsKey(Long.valueOf(yc4Var2.c)) ? arrayList8 : arrayList7).add(yc4Var2);
                    i13 = i14;
                }
                arrayList6.clear();
                arrayList6.addAll(arrayList7);
                arrayList6.addAll(arrayList8);
                int min = arrayList7.isEmpty() ? 1 : Math.min(ad4Var.j, arrayList7.size());
                for (int i15 = 0; i15 < min; i15++) {
                    yc4 yc4Var3 = (yc4) arrayList6.get(i15);
                    if (yc4Var3.g.equals("feed.likePost") || yc4Var3.g.equals("feed.dislikePost")) {
                        min = Math.max(1, i15);
                    }
                }
                ArrayList arrayList9 = new ArrayList(arrayList6.subList(0, min));
                ad4Var.f = true;
                int i16 = ad4Var.k + 1;
                ad4Var.k = i16;
                jf jfVar = new jf((Object) ad4Var, i16, (Object) arrayList9, (byte) 5);
                int i17 = -1;
                for (int i18 = 0; i18 < 4; i18++) {
                    if (str4.equals(vc4.i(i18))) {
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
                        yc4 yc4Var4 = (yc4) obj3;
                        int i20 = size3;
                        long j = yc4Var4.a;
                        wc4 wc4Var = yc4Var4.f;
                        i2 = i3;
                        int i21 = yc4Var4.d;
                        String str5 = str3;
                        i = i16;
                        TLRPC.InputPeer j2 = vc4.j(i17, j, yc4Var4.b, yc4Var4.k, yc4Var4.l);
                        if (j2 == null) {
                            vc4.e.postRunnable(new sc4(jfVar, (byte) 1), 0L);
                        } else {
                            if (yc4Var4.g.equals(str5) || yc4Var4.g.equals("feed.dislikePost")) {
                                TL_feed.TL_feed_likePost tL_feed_likePost = new TL_feed.TL_feed_likePost();
                                TL_feed.TL_feed_dislikePost tL_feed_dislikePost = new TL_feed.TL_feed_dislikePost();
                                tL_feed_dislikePost.peer = j2;
                                tL_feed_likePost.peer = j2;
                                tL_feed_dislikePost.msg_id = i21;
                                tL_feed_likePost.msg_id = i21;
                                tL_messages_reportFeedEvents = tL_feed_dislikePost;
                                if (yc4Var4.g.equals(str5)) {
                                    tL_messages_reportFeedEvents = tL_feed_likePost;
                                }
                                int[] iArr = {i2};
                                int i22 = i17;
                                ol.d3(new nb7((Object) tc4Var, (Object) iArr, i22, (Object) tL_messages_reportFeedEvents, (Object) jfVar, (byte) 14));
                                qc4Var = new qc4((byte) 1, i22, iArr);
                                vc4.e.postRunnable(new dt6((Object) ad4Var, i, (Object) qc4Var, (Object) arrayList9, (byte) 23), 60000L);
                                return;
                            }
                            TLRPC.TL_inputFeedEvent tL_inputFeedEvent = new TLRPC.TL_inputFeedEvent();
                            tL_inputFeedEvent.peer = j2;
                            tL_inputFeedEvent.msg_id = i21;
                            tL_inputFeedEvent.action = yc4Var4.g;
                            tL_inputFeedEvent.surface = yc4Var4.e;
                            tL_inputFeedEvent.flags = 96;
                            if (wc4Var != null) {
                                String str6 = wc4Var.c;
                                int i23 = str6 != null ? 4 : i2;
                                Long l = wc4Var.a;
                                tL_inputFeedEvent.flags = 96 | i23 | (l != null ? 3 : i2);
                                tL_inputFeedEvent.recommendation_id = l != null ? l.longValue() : 0L;
                                tL_inputFeedEvent.recommendation_rank = wc4Var.b;
                                tL_inputFeedEvent.recommendation_role = str6;
                            }
                            String str7 = yc4Var4.h;
                            if (str7 != null) {
                                tL_inputFeedEvent.flags |= 8;
                                tL_inputFeedEvent.kind = str7;
                            }
                            Integer num2 = yc4Var4.i;
                            if (num2 != null) {
                                tL_inputFeedEvent.flags |= 16;
                                tL_inputFeedEvent.duration_ms = num2.intValue();
                            }
                            tL_inputFeedEvent.event_time = yc4Var4.j;
                            tL_inputFeedEvent.random_id = yc4Var4.c;
                            tL_messages_reportFeedEvents2.events.add(tL_inputFeedEvent);
                            str3 = str5;
                            size3 = i20;
                            i3 = i2;
                            i16 = i;
                        }
                    }
                    i = i16;
                    i2 = i3;
                    tL_messages_reportFeedEvents = tL_messages_reportFeedEvents2;
                    int[] iArr2 = {i2};
                    int i222 = i17;
                    ol.d3(new nb7((Object) tc4Var, (Object) iArr2, i222, (Object) tL_messages_reportFeedEvents, (Object) jfVar, (byte) 14));
                    qc4Var = new qc4((byte) 1, i222, iArr2);
                    vc4.e.postRunnable(new dt6((Object) ad4Var, i, (Object) qc4Var, (Object) arrayList9, (byte) 23), 60000L);
                    return;
                }
                vc4.e.postRunnable(new sc4(jfVar, false ? 1 : 0), 0L);
                i = i16;
                qc4Var = null;
                vc4.e.postRunnable(new dt6((Object) ad4Var, i, (Object) qc4Var, (Object) arrayList9, (byte) 23), 60000L);
                return;
            case 18:
                ((FfmpegAudioWaveformLoader) this.b).lambda$destroy$2();
                return;
            case 19:
                af4 af4Var = (af4) this.b;
                af4Var.c();
                try {
                    af4Var.c.executeFast("DELETE FROM paths WHERE 1").stepThis().dispose();
                    af4Var.c.executeFast("DELETE FROM paths_by_dialog_id WHERE 1").stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    ue4.g(e2, true);
                    return;
                }
            case 20:
                TLRPC.TL_theme tL_theme = (TLRPC.TL_theme) this.b;
                ArrayList arrayList10 = wtb.F;
                int size4 = arrayList10.size();
                for (int i24 = 0; i24 < size4; i24++) {
                    TLRPC.TL_theme tL_theme2 = ((vtb) arrayList10.get(i24)).G;
                    if (tL_theme2 != null && tL_theme2.id == tL_theme.id) {
                        TLRPC.Document document2 = tL_theme2.document;
                        if (document2 == null || (document = tL_theme.document) == null) {
                            return;
                        }
                        document2.file_reference = document.file_reference;
                        wtb.w1(true, false);
                        return;
                    }
                }
                return;
            case 21:
                jg4 jg4Var = (jg4) this.b;
                FilesMigrationService.d = false;
                FilesMigrationService filesMigrationService = (FilesMigrationService) jg4Var.b;
                filesMigrationService.stopForeground(true);
                filesMigrationService.stopSelf();
                return;
            case 22:
                ((ch4) this.b).j0(true);
                return;
            case 23:
                ((ah4) this.b).a.getBackground().setState(new int[0]);
                return;
            case 24:
                zi4 zi4Var = (zi4) ((yi4) this.b).g;
                ArrayList arrayList11 = zi4Var.h;
                if (xgc.h(xgc.t0).p()) {
                    return;
                }
                int i25 = 0;
                while (i25 < arrayList11.size()) {
                    if (((vi4) arrayList11.get(i25)).e && i25 != 0) {
                        p30 p30Var = zi4Var.J;
                        zi4 zi4Var2 = (zi4) p30Var.e;
                        ArrayList arrayList12 = zi4Var2.h;
                        SparseIntArray sparseIntArray2 = zi4Var2.m0;
                        int size5 = arrayList12.size();
                        if (i25 >= 0 && i25 < size5) {
                            ArrayList T0 = yg7.s1(xgc.t0).T0();
                            int i26 = sparseIntArray2.get(i25);
                            int i27 = ((vi4) arrayList12.get(i25)).a;
                            for (int i28 = i25 - 1; i28 >= 0; i28--) {
                                sparseIntArray2.put(i28 + 1, sparseIntArray2.get(i28));
                            }
                            eg7 eg7Var = (eg7) T0.remove(i25);
                            eg7Var.f = 0;
                            T0.add(0, eg7Var);
                            sparseIntArray2.put(0, i26);
                            arrayList12.add(0, (vi4) arrayList12.remove(i25));
                            ((vi4) arrayList12.get(0)).a = i27;
                            for (int i29 = 0; i29 <= i25; i29++) {
                                ((vi4) arrayList12.get(i29)).a = i29;
                                ((eg7) T0.get(i29)).f = i29;
                            }
                            int i30 = 0;
                            while (i30 <= i25) {
                                if (zi4Var2.L == i30) {
                                    int i31 = i30 == i25 ? 0 : i30 + 1;
                                    zi4Var2.M = i31;
                                    zi4Var2.L = i31;
                                }
                                if (zi4Var2.s0 == i30) {
                                    int i32 = i30 == i25 ? 0 : i30 + 1;
                                    zi4Var2.t0 = i32;
                                    zi4Var2.s0 = i32;
                                }
                                i30++;
                            }
                            p30Var.j(i25, 0);
                            zi4Var2.K.r(((vi4) arrayList12.get(i25)).a, i27);
                            zi4Var2.o();
                            zi4Var2.E = true;
                            zi4Var2.G.setItemAnimator(zi4Var2.u0);
                        }
                        zi4Var.G.z0(0);
                        zi4Var.g();
                        return;
                    }
                    i25++;
                }
                return;
            case 25:
                tj4 tj4Var = (tj4) this.b;
                ol.r(tj4Var.o0);
                tj4Var.a.a(false, true);
                return;
            case 26:
                tj4 tj4Var2 = ((hj4) this.b).a;
                tj4Var2.h(tj4Var2.F, tj4Var2.G, tj4Var2.I, tj4Var2.H, tj4Var2.E, tj4Var2.K, tj4Var2.x, false);
                return;
            case 27:
                ((FiltersSetupActivity) ((ru) this.b).g3).getMessagesController().p3();
                return;
            case 28:
                yj4 yj4Var = (yj4) this.b;
                yj4Var.s.a();
                yj4Var.n.invalidate();
                yj4Var.I.g0(true);
                return;
            default:
                FiltersSetupActivity filtersSetupActivity = (FiltersSetupActivity) ((yi4) this.b).g;
                if (!xgc.h(xgc.t0).p()) {
                    ArrayList T02 = filtersSetupActivity.getMessagesController().T0();
                    int i33 = 0;
                    while (true) {
                        if (i33 < T02.size()) {
                            if (!((eg7) T02.get(i33)).d() || i33 == 0) {
                                i33++;
                            } else {
                                FiltersSetupActivity filtersSetupActivity2 = filtersSetupActivity.b.e;
                                ArrayList arrayList13 = filtersSetupActivity2.getMessagesController().G0;
                                if (i33 >= 0 && i33 < arrayList13.size()) {
                                    arrayList13.add(0, (eg7) arrayList13.remove(i33));
                                    for (int i34 = 0; i34 <= i33; i34++) {
                                        ((eg7) arrayList13.get(i34)).f = i34;
                                    }
                                    filtersSetupActivity2.e = true;
                                    filtersSetupActivity2.g0(true);
                                }
                                filtersSetupActivity.a.z0(0);
                                try {
                                    filtersSetupActivity.fragmentView.performHapticFeedback(3, 1);
                                } catch (Exception unused2) {
                                }
                                b41.b0(filtersSetupActivity).J(R.raw.filter_reorder, ol.T2(of6.a0("LimitReachedReorderFolder", null, 2131748687, of6.M0(2131750764, null))), of6.M0(2131746749, null), 5000, false, new wj4(filtersSetupActivity, (byte) 2)).j();
                            }
                        }
                    }
                }
                filtersSetupActivity.f0(null);
                return;
        }
    }

    public /* synthetic */ xx3(d94 d94Var, rl8 rl8Var) {
        this.a = (byte) 12;
        this.b = rl8Var;
    }

    public /* synthetic */ xx3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
