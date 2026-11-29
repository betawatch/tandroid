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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zw3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ zw3(q74 q74Var, SurfaceTexture surfaceTexture) {
        this.a = (byte) 11;
        this.b = q74Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        int i;
        int i2;
        TLRPC.TL_messages_reportFeedEvents tL_messages_reportFeedEvents;
        cb4 cb4Var;
        TLRPC.Document document;
        byte b = 5;
        int i3 = 0;
        switch (this.a) {
            case 0:
                az7 az7Var = (az7) this.b;
                v31.e();
                jn8 jn8Var = new jn8((e) new qv0(az7Var), 14, false);
                jn8Var.setOnDismissListener(new h5((byte) 6));
                jn8Var.show();
                return;
            case 1:
                ((mx3) this.b).F();
                return;
            case 2:
                tx3 tx3Var = (tx3) this.b;
                ArrayList arrayList = tx3Var.w;
                ArrayList arrayList2 = tx3Var.s;
                ux3 ux3Var = tx3Var.O;
                fy3 fy3Var = ux3Var.s;
                int i4 = fy3.C1;
                iu6 d0 = iu6.d0(fy3Var.a);
                String str = tx3Var.I;
                if (!"premium".equalsIgnoreCase(str)) {
                    if (ux3Var.a == 1 && uw3.d(tx3Var.I)) {
                        TLRPC.TL_messages_getStickers tL_messages_getStickers = new TLRPC.TL_messages_getStickers();
                        tL_messages_getStickers.emoticon = tx3Var.I;
                        tL_messages_getStickers.hash = 0L;
                        ConnectionsManager.getInstance(fy3Var.a).sendRequest(tL_messages_getStickers, new sx3(tx3Var, str, (byte) 0));
                        return;
                    }
                    String[] F0 = hm.F0();
                    String[] strArr = tx3Var.K;
                    if (strArr == null || !Arrays.equals(F0, strArr)) {
                        iu6.d0(fy3Var.a).O(F0, false);
                    }
                    tx3Var.K = F0;
                    d0.X(F0, tx3Var.I, false, new kv2((Object) tx3Var, (Object) str, (Object) d0, (byte) 8), false, false, false, true, 50);
                    return;
                }
                ArrayList j0 = d0.j0(7, false);
                tx3Var.y = 0;
                arrayList2.clear();
                arrayList.clear();
                tx3Var.E.clear();
                tx3Var.n.clear();
                tx3Var.y++;
                arrayList2.add(null);
                arrayList.add(0L);
                arrayList2.addAll(j0);
                tx3Var.y = j0.size() + tx3Var.y;
                tx3Var.J = tx3Var.I;
                tx3Var.f();
                jx3 jx3Var = ux3Var.b;
                int i5 = jx3.q3;
                jx3Var.B1(0, 0);
                ux3Var.f.c(false);
                ux3Var.e.n(false);
                return;
            case 3:
                yx3 yx3Var = (yx3) ((b7) this.b).b;
                if (yx3Var.n) {
                    return;
                }
                yx3Var.r.setVisibility(8);
                return;
            case 4:
                cy3 cy3Var = (cy3) ((by3) this.b).b;
                ArrayList arrayList3 = cy3Var.o;
                if (arrayList3.isEmpty()) {
                    return;
                }
                cy3Var.l.e(true, 0.0f);
                int i6 = cy3Var.k + 1;
                cy3Var.k = i6;
                if (i6 > arrayList3.size() - 1) {
                    cy3Var.k = 0;
                }
                f69 f69Var = cy3Var.j;
                f69Var.e((l79) arrayList3.get(cy3Var.k));
                cy3Var.j = cy3Var.i;
                cy3Var.i = f69Var;
                cy3Var.p.invalidate();
                return;
            case 5:
                ((mz3) this.b).a(true, true);
                return;
            case 6:
                s14 s14Var = (s14) this.b;
                if (s14Var.a0.getEmojiView() != null) {
                    t34 emojiView = s14Var.a0.getEmojiView();
                    if (emojiView.g0) {
                        return;
                    }
                    try {
                        SparseIntArray sparseIntArray = emojiView.S.s;
                        char[] cArr = py3.a;
                        int i7 = sparseIntArray.get(8);
                        if (i7 > 0) {
                            emojiView.Q.E0();
                            emojiView.U(i7);
                            emojiView.E(i7, hm.L(-9.0f));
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
                s24 s24Var = (s24) this.b;
                t24 t24Var = s24Var.a;
                if (t24Var.G.W.G) {
                    return;
                }
                ArrayList arrayList4 = new ArrayList();
                t24Var.G.W.d(true);
                t24Var.F(new lx3(s24Var, arrayList4, b), arrayList4, true);
                return;
            case 8:
                l24 l24Var = (l24) this.b;
                l24Var.x.f = true;
                l24Var.a(true);
                return;
            case 9:
                hm.P3(((h34) this.b).h, true, true);
                return;
            case 10:
                v74 v74Var = (v74) this.b;
                sv4 sv4Var = v74Var.C;
                Context context = v74Var.e;
                String str2 = ifc.a;
                int generateAudioSessionId = i10.e(context).generateAudioSessionId();
                if (generateAudioSessionId == -1) {
                    generateAudioSessionId = 0;
                }
                sv4Var.getClass();
                Looper myLooper = Looper.myLooper();
                if (myLooper == ((xjb) sv4Var.c).a.getLooper()) {
                    obj = sv4Var.e;
                } else {
                    kze.p(myLooper == ((xjb) sv4Var.b).a.getLooper());
                    obj = sv4Var.f;
                }
                if (((Integer) obj).intValue() != generateAudioSessionId) {
                    Integer valueOf = Integer.valueOf(generateAudioSessionId);
                    sv4Var.f = valueOf;
                    ze0 ze0Var = new ze0(sv4Var, valueOf, (byte) 0);
                    xjb xjbVar = (xjb) sv4Var.c;
                    if (xjbVar.a.getLooper().getThread().isAlive()) {
                        xjbVar.e(ze0Var);
                    }
                    xjb xjbVar2 = v74Var.l.h;
                    wjb b2 = xjbVar2.b(40, generateAudioSessionId, 0);
                    Handler handler = xjbVar2.a;
                    Message message = b2.a;
                    message.getClass();
                    handler.sendMessageAtFrontOfQueue(message);
                    b2.a();
                    return;
                }
                return;
            case 11:
                v74 v74Var2 = ((q74) this.b).a;
                v74Var2.q1(null);
                v74Var2.f1(0, 0);
                return;
            case 12:
                xi8 xi8Var = (xi8) this.b;
                try {
                    synchronized (xi8Var) {
                    }
                    try {
                        xi8Var.a.d(xi8Var.c, xi8Var.d);
                        xi8Var.a(true);
                        return;
                    } catch (Throwable th) {
                        xi8Var.a(true);
                        throw th;
                    }
                } catch (i74 e) {
                    rid.d("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e);
                    okb.i(e);
                    return;
                }
            case 13:
                new rta(((qf5) this.b).getContext()).show();
                return;
            case 14:
                int i8 = 0;
                t94 t94Var = (t94) this.b;
                LongSparseArray longSparseArray = t94Var.c;
                while (longSparseArray.size() > 0) {
                    int i9 = i8;
                    long keyAt = longSparseArray.keyAt(i9);
                    HashMap hashMap = (HashMap) longSparseArray.valueAt(i9);
                    longSparseArray.removeAt(i9);
                    ArrayList arrayList5 = new ArrayList(hashMap.keySet());
                    t94Var.d.addAll(arrayList5);
                    s7c s7cVar = new s7c((Object) t94Var, keyAt, (Object) arrayList5, (Object) hashMap, (byte) 4);
                    if (arrayList5.isEmpty()) {
                        s7cVar.a(new ArrayList());
                    } else {
                        nh7 a0 = nh7.a0(t94Var.a);
                        a0.a.c(new iw2(a0, arrayList5, s7cVar, (byte) 24));
                    }
                    i8 = 0;
                }
                longSparseArray.clear();
                return;
            case 15:
                ((ya4) this.b).requestLayout();
                return;
            case 16:
                ((za4) this.b).b();
                return;
            case 17:
                ((gb4) this.b).a();
                return;
            case 18:
                String str3 = "feed.likePost";
                mb4 mb4Var = (mb4) this.b;
                HashMap hashMap2 = mb4Var.c;
                fb4 fb4Var = mb4Var.a;
                String str4 = fb4Var.a;
                ArrayList arrayList6 = mb4Var.b;
                mb4Var.h = false;
                mb4Var.g = false;
                if (mb4Var.f) {
                    return;
                }
                mb4Var.b();
                int i10 = aec.t0;
                for (int i11 = 0; i11 < 4; i11++) {
                    if (str4.equals(hb4.i(i11))) {
                        i10 = i11;
                    }
                }
                int g = hb4.g(i10);
                int size = arrayList6.size();
                Iterator it = arrayList6.iterator();
                while (it.hasNext()) {
                    kb4 kb4Var = (kb4) it.next();
                    int i12 = g - kb4Var.j;
                    Integer num = kb4Var.i;
                    if (i12 - (num != null ? num.intValue() / 1000 : 0) >= 3600) {
                        kb4Var.toString();
                        it.remove();
                        hashMap2.remove(Long.valueOf(kb4Var.c));
                    }
                }
                if (arrayList6.size() < size) {
                    mb4Var.c();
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
                    kb4 kb4Var2 = (kb4) obj2;
                    int i14 = size2;
                    (hashMap2.containsKey(Long.valueOf(kb4Var2.c)) ? arrayList8 : arrayList7).add(kb4Var2);
                    size2 = i14;
                }
                arrayList6.clear();
                arrayList6.addAll(arrayList7);
                arrayList6.addAll(arrayList8);
                int min = arrayList7.isEmpty() ? 1 : Math.min(mb4Var.j, arrayList7.size());
                for (int i15 = 0; i15 < min; i15++) {
                    kb4 kb4Var3 = (kb4) arrayList6.get(i15);
                    if (kb4Var3.g.equals("feed.likePost") || kb4Var3.g.equals("feed.dislikePost")) {
                        min = Math.max(1, i15);
                    }
                }
                ArrayList arrayList9 = new ArrayList(arrayList6.subList(0, min));
                mb4Var.f = true;
                int i16 = mb4Var.k + 1;
                mb4Var.k = i16;
                cg cgVar = new cg(mb4Var, i16, arrayList9, b);
                int i17 = -1;
                for (int i18 = 0; i18 < 4; i18++) {
                    if (str4.equals(hb4.i(i18))) {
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
                        kb4 kb4Var4 = (kb4) obj3;
                        int i20 = size3;
                        long j = kb4Var4.a;
                        ib4 ib4Var = kb4Var4.f;
                        i2 = i3;
                        int i21 = kb4Var4.d;
                        String str5 = str3;
                        i = i16;
                        TLRPC.InputPeer j2 = hb4.j(i17, j, kb4Var4.b, kb4Var4.k, kb4Var4.l);
                        if (j2 == null) {
                            hb4.e.postRunnable(new eb4(cgVar, (byte) 1), 0L);
                        } else {
                            if (kb4Var4.g.equals(str5) || kb4Var4.g.equals("feed.dislikePost")) {
                                TL_feed.TL_feed_likePost tL_feed_likePost = new TL_feed.TL_feed_likePost();
                                TL_feed.TL_feed_dislikePost tL_feed_dislikePost = new TL_feed.TL_feed_dislikePost();
                                tL_feed_dislikePost.peer = j2;
                                tL_feed_likePost.peer = j2;
                                tL_feed_dislikePost.msg_id = i21;
                                tL_feed_likePost.msg_id = i21;
                                tL_messages_reportFeedEvents = tL_feed_dislikePost;
                                if (kb4Var4.g.equals(str5)) {
                                    tL_messages_reportFeedEvents = tL_feed_likePost;
                                }
                                int[] iArr = {i2};
                                int i22 = i17;
                                hm.c3(new o97((Object) fb4Var, (Object) iArr, i22, (Object) tL_messages_reportFeedEvents, (Object) cgVar, (byte) 14));
                                cb4Var = new cb4((byte) 1, i22, iArr);
                                hb4.e.postRunnable(new er6((Object) mb4Var, i, (Object) cb4Var, (Object) arrayList9, (byte) 23), 60000L);
                                return;
                            }
                            TLRPC.TL_inputFeedEvent tL_inputFeedEvent = new TLRPC.TL_inputFeedEvent();
                            tL_inputFeedEvent.peer = j2;
                            tL_inputFeedEvent.msg_id = i21;
                            tL_inputFeedEvent.action = kb4Var4.g;
                            tL_inputFeedEvent.surface = kb4Var4.e;
                            tL_inputFeedEvent.flags = 96;
                            if (ib4Var != null) {
                                String str6 = ib4Var.c;
                                int i23 = str6 != null ? 4 : i2;
                                Long l = ib4Var.a;
                                tL_inputFeedEvent.flags = 96 | i23 | (l != null ? 3 : i2);
                                tL_inputFeedEvent.recommendation_id = l != null ? l.longValue() : 0L;
                                tL_inputFeedEvent.recommendation_rank = ib4Var.b;
                                tL_inputFeedEvent.recommendation_role = str6;
                            }
                            String str7 = kb4Var4.h;
                            if (str7 != null) {
                                tL_inputFeedEvent.flags |= 8;
                                tL_inputFeedEvent.kind = str7;
                            }
                            Integer num2 = kb4Var4.i;
                            if (num2 != null) {
                                tL_inputFeedEvent.flags |= 16;
                                tL_inputFeedEvent.duration_ms = num2.intValue();
                            }
                            tL_inputFeedEvent.event_time = kb4Var4.j;
                            tL_inputFeedEvent.random_id = kb4Var4.c;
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
                    hm.c3(new o97((Object) fb4Var, (Object) iArr2, i222, (Object) tL_messages_reportFeedEvents, (Object) cgVar, (byte) 14));
                    cb4Var = new cb4((byte) 1, i222, iArr2);
                    hb4.e.postRunnable(new er6((Object) mb4Var, i, (Object) cb4Var, (Object) arrayList9, (byte) 23), 60000L);
                    return;
                }
                hb4.e.postRunnable(new eb4(cgVar, false ? 1 : 0), 0L);
                i = i16;
                cb4Var = null;
                hb4.e.postRunnable(new er6((Object) mb4Var, i, (Object) cb4Var, (Object) arrayList9, (byte) 23), 60000L);
                return;
            case 19:
                ((FfmpegAudioWaveformLoader) this.b).lambda$destroy$2();
                return;
            case 20:
                ld4 ld4Var = (ld4) this.b;
                ld4Var.c();
                try {
                    ld4Var.c.executeFast("DELETE FROM paths WHERE 1").stepThis().dispose();
                    ld4Var.c.executeFast("DELETE FROM paths_by_dialog_id WHERE 1").stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    fd4.g(e2, true);
                    return;
                }
            case 21:
                TLRPC.TL_theme tL_theme = (TLRPC.TL_theme) this.b;
                ArrayList arrayList10 = brb.F;
                int size4 = arrayList10.size();
                for (int i24 = 0; i24 < size4; i24++) {
                    TLRPC.TL_theme tL_theme2 = ((arb) arrayList10.get(i24)).G;
                    if (tL_theme2 != null && tL_theme2.id == tL_theme.id) {
                        TLRPC.Document document2 = tL_theme2.document;
                        if (document2 == null || (document = tL_theme.document) == null) {
                            return;
                        }
                        document2.file_reference = document.file_reference;
                        brb.w1(true, false);
                        return;
                    }
                }
                return;
            case 22:
                ue4 ue4Var = (ue4) this.b;
                FilesMigrationService.d = false;
                FilesMigrationService filesMigrationService = (FilesMigrationService) ue4Var.b;
                filesMigrationService.stopForeground(true);
                filesMigrationService.stopSelf();
                return;
            case 23:
                ((nf4) this.b).j0(true);
                return;
            case 24:
                ((lf4) this.b).a.getBackground().setState(new int[0]);
                return;
            case 25:
                kh4 kh4Var = (kh4) ((jh4) this.b).g;
                ArrayList arrayList11 = kh4Var.h;
                if (aec.h(aec.t0).p()) {
                    return;
                }
                int i25 = 0;
                while (i25 < arrayList11.size()) {
                    if (((gh4) arrayList11.get(i25)).e && i25 != 0) {
                        s30 s30Var = kh4Var.J;
                        kh4 kh4Var2 = (kh4) s30Var.e;
                        ArrayList arrayList12 = kh4Var2.h;
                        SparseIntArray sparseIntArray2 = kh4Var2.m0;
                        int size5 = arrayList12.size();
                        if (i25 >= 0 && i25 < size5) {
                            ArrayList U0 = ye7.t1(aec.t0).U0();
                            int i26 = sparseIntArray2.get(i25);
                            int i27 = ((gh4) arrayList12.get(i25)).a;
                            for (int i28 = i25 - 1; i28 >= 0; i28--) {
                                sparseIntArray2.put(i28 + 1, sparseIntArray2.get(i28));
                            }
                            ee7 ee7Var = (ee7) U0.remove(i25);
                            ee7Var.f = 0;
                            U0.add(0, ee7Var);
                            sparseIntArray2.put(0, i26);
                            arrayList12.add(0, (gh4) arrayList12.remove(i25));
                            ((gh4) arrayList12.get(0)).a = i27;
                            for (int i29 = 0; i29 <= i25; i29++) {
                                ((gh4) arrayList12.get(i29)).a = i29;
                                ((ee7) U0.get(i29)).f = i29;
                            }
                            int i30 = 0;
                            while (i30 <= i25) {
                                if (kh4Var2.L == i30) {
                                    int i31 = i30 == i25 ? 0 : i30 + 1;
                                    kh4Var2.M = i31;
                                    kh4Var2.L = i31;
                                }
                                if (kh4Var2.s0 == i30) {
                                    int i32 = i30 == i25 ? 0 : i30 + 1;
                                    kh4Var2.t0 = i32;
                                    kh4Var2.s0 = i32;
                                }
                                i30++;
                            }
                            s30Var.j(i25, 0);
                            kh4Var2.K.k(((gh4) arrayList12.get(i25)).a, i27);
                            kh4Var2.o();
                            kh4Var2.E = true;
                            kh4Var2.G.setItemAnimator(kh4Var2.u0);
                        }
                        kh4Var.G.x0(0);
                        kh4Var.g();
                        return;
                    }
                    i25++;
                }
                return;
            case 26:
                fi4 fi4Var = (fi4) this.b;
                hm.r(fi4Var.o0);
                fi4Var.a.a(false, true);
                return;
            case 27:
                fi4 fi4Var2 = ((sh4) this.b).a;
                fi4Var2.h(fi4Var2.F, fi4Var2.G, fi4Var2.I, fi4Var2.H, fi4Var2.E, fi4Var2.K, fi4Var2.x, false);
                return;
            case 28:
                ((FiltersSetupActivity) ((fv) this.b).g3).getMessagesController().r3();
                return;
            default:
                ji4 ji4Var = (ji4) this.b;
                ji4Var.s.a();
                ji4Var.n.invalidate();
                ji4Var.I.g0(true);
                return;
        }
    }

    public /* synthetic */ zw3(f84 f84Var, xi8 xi8Var) {
        this.a = (byte) 12;
        this.b = xi8Var;
    }

    public /* synthetic */ zw3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
