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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yx3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ yx3(p84 p84Var, SurfaceTexture surfaceTexture) {
        this.a = (byte) 11;
        this.b = p84Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        int i;
        int i2;
        TLRPC.TL_messages_reportFeedEvents tL_messages_reportFeedEvents;
        rc4 rc4Var;
        TLRPC.Document document;
        int i3 = 0;
        switch (this.a) {
            case 0:
                r18 r18Var = (r18) this.b;
                u31.e();
                dq8 dq8Var = new dq8((e) new pv0(r18Var), 14, false);
                dq8Var.setOnDismissListener(new h5((byte) 6));
                dq8Var.show();
                return;
            case 1:
                ((ky3) this.b).F();
                return;
            case 2:
                ry3 ry3Var = (ry3) this.b;
                ArrayList arrayList = ry3Var.w;
                ArrayList arrayList2 = ry3Var.s;
                sy3 sy3Var = ry3Var.O;
                dz3 dz3Var = sy3Var.s;
                int i4 = dz3.y1;
                iw6 d0 = iw6.d0(dz3Var.a);
                String str = ry3Var.I;
                if (!"premium".equalsIgnoreCase(str)) {
                    if (sy3Var.a == 1 && tx3.d(ry3Var.I)) {
                        TLRPC.TL_messages_getStickers tL_messages_getStickers = new TLRPC.TL_messages_getStickers();
                        tL_messages_getStickers.emoticon = ry3Var.I;
                        tL_messages_getStickers.hash = 0L;
                        ConnectionsManager.getInstance(dz3Var.a).sendRequest(tL_messages_getStickers, new qy3(ry3Var, str, (byte) 0));
                        return;
                    }
                    String[] G0 = pl.G0();
                    String[] strArr = ry3Var.K;
                    if (strArr == null || !Arrays.equals(G0, strArr)) {
                        iw6.d0(dz3Var.a).O(G0, false);
                    }
                    ry3Var.K = G0;
                    d0.X(G0, ry3Var.I, false, new cw2((Object) ry3Var, (Object) str, (Object) d0, (byte) 8), false, false, false, true, 50);
                    return;
                }
                ArrayList j0 = d0.j0(7, false);
                ry3Var.y = 0;
                arrayList2.clear();
                arrayList.clear();
                ry3Var.E.clear();
                ry3Var.n.clear();
                ry3Var.y++;
                arrayList2.add(null);
                arrayList.add(0L);
                arrayList2.addAll(j0);
                ry3Var.y = j0.size() + ry3Var.y;
                ry3Var.J = ry3Var.I;
                ry3Var.f();
                iy3 iy3Var = sy3Var.b;
                int i5 = iy3.q3;
                iy3Var.G1(0, 0);
                sy3Var.f.c(false);
                sy3Var.e.n(false);
                return;
            case 3:
                wy3 wy3Var = (wy3) ((b7) this.b).b;
                if (wy3Var.n) {
                    return;
                }
                wy3Var.r.setVisibility(8);
                return;
            case 4:
                az3 az3Var = (az3) ((zy3) this.b).b;
                ArrayList arrayList3 = az3Var.o;
                if (arrayList3.isEmpty()) {
                    return;
                }
                az3Var.l.e(true, 0.0f);
                int i6 = az3Var.k + 1;
                az3Var.k = i6;
                if (i6 > arrayList3.size() - 1) {
                    az3Var.k = 0;
                }
                z89 z89Var = az3Var.j;
                z89Var.e((ga9) arrayList3.get(az3Var.k));
                az3Var.j = az3Var.i;
                az3Var.i = z89Var;
                az3Var.p.invalidate();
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
                        char[] cArr = nz3.a;
                        int i7 = sparseIntArray.get(8);
                        if (i7 > 0) {
                            emojiView.Q.G0();
                            emojiView.V(i7);
                            emojiView.E(i7, pl.M(-9.0f));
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
                ArrayList arrayList4 = new ArrayList();
                s34Var.G.W.d(true);
                s34Var.F(new d24(r34Var, arrayList4, (byte) 3), arrayList4, true);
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
                u84 u84Var = (u84) this.b;
                kx4 kx4Var = u84Var.C;
                Context context = u84Var.e;
                String str2 = hic.a;
                int generateAudioSessionId = h10.e(context).generateAudioSessionId();
                if (generateAudioSessionId == -1) {
                    generateAudioSessionId = 0;
                }
                kx4Var.getClass();
                Looper myLooper = Looper.myLooper();
                if (myLooper == ((tmb) kx4Var.c).a.getLooper()) {
                    obj = kx4Var.e;
                } else {
                    v2f.p(myLooper == ((tmb) kx4Var.b).a.getLooper());
                    obj = kx4Var.f;
                }
                if (((Integer) obj).intValue() != generateAudioSessionId) {
                    Integer valueOf = Integer.valueOf(generateAudioSessionId);
                    kx4Var.f = valueOf;
                    xe0 xe0Var = new xe0(kx4Var, valueOf, (byte) 0);
                    tmb tmbVar = (tmb) kx4Var.c;
                    if (tmbVar.a.getLooper().getThread().isAlive()) {
                        tmbVar.e(xe0Var);
                    }
                    tmb tmbVar2 = u84Var.l.h;
                    smb b = tmbVar2.b(40, generateAudioSessionId, 0);
                    Handler handler = tmbVar2.a;
                    Message message = b.a;
                    message.getClass();
                    handler.sendMessageAtFrontOfQueue(message);
                    b.a();
                    return;
                }
                return;
            case 11:
                u84 u84Var2 = ((p84) this.b).a;
                u84Var2.q1(null);
                u84Var2.f1(0, 0);
                return;
            case 12:
                sl8 sl8Var = (sl8) this.b;
                try {
                    synchronized (sl8Var) {
                    }
                    try {
                        sl8Var.a.d(sl8Var.c, sl8Var.d);
                        sl8Var.a(true);
                        return;
                    } catch (Throwable th) {
                        sl8Var.a(true);
                        throw th;
                    }
                } catch (g84 e) {
                    amd.d("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e);
                    knb.h(e);
                    return;
                }
            case 13:
                new owa(((sh5) this.b).getContext()).show();
                return;
            case 14:
                int i8 = 0;
                ra4 ra4Var = (ra4) this.b;
                LongSparseArray longSparseArray = ra4Var.c;
                while (longSparseArray.size() > 0) {
                    int i9 = i8;
                    long keyAt = longSparseArray.keyAt(i9);
                    HashMap hashMap = (HashMap) longSparseArray.valueAt(i9);
                    longSparseArray.removeAt(i9);
                    ArrayList arrayList5 = new ArrayList(hashMap.keySet());
                    ra4Var.d.addAll(arrayList5);
                    qac qacVar = new qac((Object) ra4Var, keyAt, (Object) arrayList5, (Object) hashMap, (byte) 4);
                    if (arrayList5.isEmpty()) {
                        qacVar.a(new ArrayList());
                    } else {
                        pj7 a0 = pj7.a0(ra4Var.a);
                        a0.a.b(new ex2(a0, arrayList5, qacVar, (byte) 23));
                    }
                    i8 = 0;
                }
                longSparseArray.clear();
                return;
            case 15:
                ((oc4) this.b).b();
                return;
            case 16:
                ((vc4) this.b).a();
                return;
            case 17:
                String str3 = "feed.likePost";
                bd4 bd4Var = (bd4) this.b;
                HashMap hashMap2 = bd4Var.c;
                uc4 uc4Var = bd4Var.a;
                String str4 = uc4Var.a;
                ArrayList arrayList6 = bd4Var.b;
                bd4Var.h = false;
                bd4Var.g = false;
                if (bd4Var.f) {
                    return;
                }
                bd4Var.b();
                int i10 = ygc.t0;
                for (int i11 = 0; i11 < 4; i11++) {
                    if (str4.equals(wc4.i(i11))) {
                        i10 = i11;
                    }
                }
                int g = wc4.g(i10);
                int size = arrayList6.size();
                Iterator it = arrayList6.iterator();
                while (it.hasNext()) {
                    zc4 zc4Var = (zc4) it.next();
                    int i12 = g - zc4Var.j;
                    Integer num = zc4Var.i;
                    if (i12 - (num != null ? num.intValue() / 1000 : 0) >= 3600) {
                        zc4Var.toString();
                        it.remove();
                        hashMap2.remove(Long.valueOf(zc4Var.c));
                    }
                }
                if (arrayList6.size() < size) {
                    bd4Var.c();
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
                    zc4 zc4Var2 = (zc4) obj2;
                    (hashMap2.containsKey(Long.valueOf(zc4Var2.c)) ? arrayList8 : arrayList7).add(zc4Var2);
                    i13 = i14;
                }
                arrayList6.clear();
                arrayList6.addAll(arrayList7);
                arrayList6.addAll(arrayList8);
                int min = arrayList7.isEmpty() ? 1 : Math.min(bd4Var.j, arrayList7.size());
                for (int i15 = 0; i15 < min; i15++) {
                    zc4 zc4Var3 = (zc4) arrayList6.get(i15);
                    if (zc4Var3.g.equals("feed.likePost") || zc4Var3.g.equals("feed.dislikePost")) {
                        min = Math.max(1, i15);
                    }
                }
                ArrayList arrayList9 = new ArrayList(arrayList6.subList(0, min));
                bd4Var.f = true;
                int i16 = bd4Var.k + 1;
                bd4Var.k = i16;
                kf kfVar = new kf((Object) bd4Var, i16, (Object) arrayList9, (byte) 5);
                int i17 = -1;
                for (int i18 = 0; i18 < 4; i18++) {
                    if (str4.equals(wc4.i(i18))) {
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
                        zc4 zc4Var4 = (zc4) obj3;
                        int i20 = size3;
                        long j = zc4Var4.a;
                        xc4 xc4Var = zc4Var4.f;
                        i2 = i3;
                        int i21 = zc4Var4.d;
                        String str5 = str3;
                        i = i16;
                        TLRPC.InputPeer j2 = wc4.j(i17, j, zc4Var4.b, zc4Var4.k, zc4Var4.l);
                        if (j2 == null) {
                            wc4.e.postRunnable(new tc4(kfVar, (byte) 1), 0L);
                        } else {
                            if (zc4Var4.g.equals(str5) || zc4Var4.g.equals("feed.dislikePost")) {
                                TL_feed.TL_feed_likePost tL_feed_likePost = new TL_feed.TL_feed_likePost();
                                TL_feed.TL_feed_dislikePost tL_feed_dislikePost = new TL_feed.TL_feed_dislikePost();
                                tL_feed_dislikePost.peer = j2;
                                tL_feed_likePost.peer = j2;
                                tL_feed_dislikePost.msg_id = i21;
                                tL_feed_likePost.msg_id = i21;
                                tL_messages_reportFeedEvents = tL_feed_dislikePost;
                                if (zc4Var4.g.equals(str5)) {
                                    tL_messages_reportFeedEvents = tL_feed_likePost;
                                }
                                int[] iArr = {i2};
                                int i22 = i17;
                                pl.e3(new ob7((Object) uc4Var, (Object) iArr, i22, (Object) tL_messages_reportFeedEvents, (Object) kfVar, (byte) 14));
                                rc4Var = new rc4((byte) 1, i22, iArr);
                                wc4.e.postRunnable(new ft6((Object) bd4Var, i, (Object) rc4Var, (Object) arrayList9, (byte) 23), 60000L);
                                return;
                            }
                            TLRPC.TL_inputFeedEvent tL_inputFeedEvent = new TLRPC.TL_inputFeedEvent();
                            tL_inputFeedEvent.peer = j2;
                            tL_inputFeedEvent.msg_id = i21;
                            tL_inputFeedEvent.action = zc4Var4.g;
                            tL_inputFeedEvent.surface = zc4Var4.e;
                            tL_inputFeedEvent.flags = 96;
                            if (xc4Var != null) {
                                String str6 = xc4Var.c;
                                int i23 = str6 != null ? 4 : i2;
                                Long l = xc4Var.a;
                                tL_inputFeedEvent.flags = 96 | i23 | (l != null ? 3 : i2);
                                tL_inputFeedEvent.recommendation_id = l != null ? l.longValue() : 0L;
                                tL_inputFeedEvent.recommendation_rank = xc4Var.b;
                                tL_inputFeedEvent.recommendation_role = str6;
                            }
                            String str7 = zc4Var4.h;
                            if (str7 != null) {
                                tL_inputFeedEvent.flags |= 8;
                                tL_inputFeedEvent.kind = str7;
                            }
                            Integer num2 = zc4Var4.i;
                            if (num2 != null) {
                                tL_inputFeedEvent.flags |= 16;
                                tL_inputFeedEvent.duration_ms = num2.intValue();
                            }
                            tL_inputFeedEvent.event_time = zc4Var4.j;
                            tL_inputFeedEvent.random_id = zc4Var4.c;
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
                    pl.e3(new ob7((Object) uc4Var, (Object) iArr2, i222, (Object) tL_messages_reportFeedEvents, (Object) kfVar, (byte) 14));
                    rc4Var = new rc4((byte) 1, i222, iArr2);
                    wc4.e.postRunnable(new ft6((Object) bd4Var, i, (Object) rc4Var, (Object) arrayList9, (byte) 23), 60000L);
                    return;
                }
                wc4.e.postRunnable(new tc4(kfVar, false ? 1 : 0), 0L);
                i = i16;
                rc4Var = null;
                wc4.e.postRunnable(new ft6((Object) bd4Var, i, (Object) rc4Var, (Object) arrayList9, (byte) 23), 60000L);
                return;
            case 18:
                ((FfmpegAudioWaveformLoader) this.b).lambda$destroy$2();
                return;
            case 19:
                cf4 cf4Var = (cf4) this.b;
                cf4Var.c();
                try {
                    cf4Var.c.executeFast("DELETE FROM paths WHERE 1").stepThis().dispose();
                    cf4Var.c.executeFast("DELETE FROM paths_by_dialog_id WHERE 1").stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    ve4.g(e2, true);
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
                kg4 kg4Var = (kg4) this.b;
                FilesMigrationService.d = false;
                FilesMigrationService filesMigrationService = (FilesMigrationService) kg4Var.b;
                filesMigrationService.stopForeground(true);
                filesMigrationService.stopSelf();
                return;
            case 22:
                ((dh4) this.b).j0(true);
                return;
            case 23:
                ((bh4) this.b).a.getBackground().setState(new int[0]);
                return;
            case 24:
                aj4 aj4Var = (aj4) ((zi4) this.b).g;
                ArrayList arrayList11 = aj4Var.h;
                if (ygc.h(ygc.t0).p()) {
                    return;
                }
                int i25 = 0;
                while (i25 < arrayList11.size()) {
                    if (((wi4) arrayList11.get(i25)).e && i25 != 0) {
                        q30 q30Var = aj4Var.J;
                        aj4 aj4Var2 = (aj4) q30Var.e;
                        ArrayList arrayList12 = aj4Var2.h;
                        SparseIntArray sparseIntArray2 = aj4Var2.m0;
                        int size5 = arrayList12.size();
                        if (i25 >= 0 && i25 < size5) {
                            ArrayList T0 = ah7.s1(ygc.t0).T0();
                            int i26 = sparseIntArray2.get(i25);
                            int i27 = ((wi4) arrayList12.get(i25)).a;
                            for (int i28 = i25 - 1; i28 >= 0; i28--) {
                                sparseIntArray2.put(i28 + 1, sparseIntArray2.get(i28));
                            }
                            gg7 gg7Var = (gg7) T0.remove(i25);
                            gg7Var.f = 0;
                            T0.add(0, gg7Var);
                            sparseIntArray2.put(0, i26);
                            arrayList12.add(0, (wi4) arrayList12.remove(i25));
                            ((wi4) arrayList12.get(0)).a = i27;
                            for (int i29 = 0; i29 <= i25; i29++) {
                                ((wi4) arrayList12.get(i29)).a = i29;
                                ((gg7) T0.get(i29)).f = i29;
                            }
                            int i30 = 0;
                            while (i30 <= i25) {
                                if (aj4Var2.L == i30) {
                                    int i31 = i30 == i25 ? 0 : i30 + 1;
                                    aj4Var2.M = i31;
                                    aj4Var2.L = i31;
                                }
                                if (aj4Var2.s0 == i30) {
                                    int i32 = i30 == i25 ? 0 : i30 + 1;
                                    aj4Var2.t0 = i32;
                                    aj4Var2.s0 = i32;
                                }
                                i30++;
                            }
                            q30Var.j(i25, 0);
                            aj4Var2.K.r(((wi4) arrayList12.get(i25)).a, i27);
                            aj4Var2.o();
                            aj4Var2.E = true;
                            aj4Var2.G.setItemAnimator(aj4Var2.u0);
                        }
                        aj4Var.G.z0(0);
                        aj4Var.g();
                        return;
                    }
                    i25++;
                }
                return;
            case 25:
                uj4 uj4Var = (uj4) this.b;
                pl.r(uj4Var.o0);
                uj4Var.a.a(false, true);
                return;
            case 26:
                uj4 uj4Var2 = ((ij4) this.b).a;
                uj4Var2.h(uj4Var2.F, uj4Var2.G, uj4Var2.I, uj4Var2.H, uj4Var2.E, uj4Var2.K, uj4Var2.x, false);
                return;
            case 27:
                ((FiltersSetupActivity) ((su) this.b).g3).getMessagesController().q3();
                return;
            case 28:
                zj4 zj4Var = (zj4) this.b;
                zj4Var.s.a();
                zj4Var.n.invalidate();
                zj4Var.I.g0(true);
                return;
            default:
                FiltersSetupActivity filtersSetupActivity = (FiltersSetupActivity) ((zi4) this.b).g;
                if (!ygc.h(ygc.t0).p()) {
                    ArrayList T02 = filtersSetupActivity.getMessagesController().T0();
                    int i33 = 0;
                    while (true) {
                        if (i33 < T02.size()) {
                            if (!((gg7) T02.get(i33)).d() || i33 == 0) {
                                i33++;
                            } else {
                                FiltersSetupActivity filtersSetupActivity2 = filtersSetupActivity.b.e;
                                ArrayList arrayList13 = filtersSetupActivity2.getMessagesController().I0;
                                if (i33 >= 0 && i33 < arrayList13.size()) {
                                    arrayList13.add(0, (gg7) arrayList13.remove(i33));
                                    for (int i34 = 0; i34 <= i33; i34++) {
                                        ((gg7) arrayList13.get(i34)).f = i34;
                                    }
                                    filtersSetupActivity2.e = true;
                                    filtersSetupActivity2.g0(true);
                                }
                                filtersSetupActivity.a.z0(0);
                                try {
                                    filtersSetupActivity.fragmentView.performHapticFeedback(3, 1);
                                } catch (Exception unused2) {
                                }
                                c41.b0(filtersSetupActivity).J(R.raw.filter_reorder, pl.U2(qf6.a0("LimitReachedReorderFolder", null, 2131748687, qf6.M0(2131750764, null))), qf6.M0(2131746749, null), 5000, false, new xj4(filtersSetupActivity, (byte) 2)).j();
                            }
                        }
                    }
                }
                filtersSetupActivity.f0(null);
                return;
        }
    }

    public /* synthetic */ yx3(e94 e94Var, sl8 sl8Var) {
        this.a = (byte) 12;
        this.b = sl8Var;
    }

    public /* synthetic */ yx3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
