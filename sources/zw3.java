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
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.messenger.FilesMigrationService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_feed;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.Stories.recorder.FfmpegAudioWaveformLoader;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zw3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ zw3(t74 t74Var, SurfaceTexture surfaceTexture) {
        this.a = (byte) 12;
        this.b = t74Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        zw3 zw3Var;
        Object obj;
        int i;
        ArrayList arrayList;
        wb4 wb4Var;
        int i2;
        String str;
        long j;
        TLRPC.Document document;
        switch (this.a) {
            case 0:
                dx3 dx3Var = (dx3) this.b;
                ArrayList arrayList2 = dx3Var.y;
                ArrayList arrayList3 = dx3Var.x;
                if (dx3Var.r != 0) {
                    TLRPC.TL_sendMessageEmojiInteraction tL_sendMessageEmojiInteraction = new TLRPC.TL_sendMessageEmojiInteraction();
                    tL_sendMessageEmojiInteraction.msg_id = dx3Var.r;
                    tL_sendMessageEmojiInteraction.emoticon = dx3Var.w;
                    tL_sendMessageEmojiInteraction.interaction = new TLRPC.TL_dataJSON();
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("v", 1);
                        JSONArray jSONArray = new JSONArray();
                        for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("i", ((Integer) arrayList2.get(i3)).intValue() + 1);
                            jSONObject2.put("t", ((Long) arrayList3.get(i3)).longValue() / 1000.0f);
                            jSONArray.put(i3, jSONObject2);
                        }
                        jSONObject.put("a", jSONArray);
                        tL_sendMessageEmojiInteraction.interaction.data = jSONObject.toString();
                        TLRPC.TL_messages_setTyping tL_messages_setTyping = new TLRPC.TL_messages_setTyping();
                        long j2 = dx3Var.K;
                        if (j2 != 0) {
                            tL_messages_setTyping.top_msg_id = (int) j2;
                            tL_messages_setTyping.flags |= 1;
                        }
                        tL_messages_setTyping.action = tL_sendMessageEmojiInteraction;
                        tL_messages_setTyping.peer = fg7.s1(dx3Var.b).j1(dx3Var.J);
                        ConnectionsManager.getInstance(dx3Var.b).sendRequest(tL_messages_setTyping, null);
                        dx3Var.r = 0;
                        dx3Var.w = null;
                        dx3Var.s = 0L;
                        arrayList3.clear();
                        arrayList2.clear();
                    } catch (JSONException e) {
                        dx3Var.r = 0;
                        zw3Var = null;
                        dx3Var.w = null;
                        dx3Var.s = 0L;
                        arrayList3.clear();
                        arrayList2.clear();
                        zd4.g(e, true);
                    }
                }
                zw3Var = null;
                dx3Var.E = zw3Var;
                return;
            case 1:
                b18 b18Var = (b18) this.b;
                h31.e();
                op8 op8Var = new op8((e) new cv0(b18Var), 14, false);
                op8Var.setOnDismissListener(new h5((byte) 6));
                op8Var.show();
                return;
            case 2:
                ((px3) this.b).F();
                return;
            case 3:
                wx3 wx3Var = (wx3) this.b;
                ArrayList arrayList4 = wx3Var.w;
                ArrayList arrayList5 = wx3Var.s;
                xx3 xx3Var = wx3Var.O;
                iy3 iy3Var = xx3Var.s;
                int i4 = iy3.y1;
                nv6 d0 = nv6.d0(iy3Var.a);
                String str2 = wx3Var.I;
                if (!"premium".equalsIgnoreCase(str2)) {
                    if (xx3Var.a == 1 && yw3.d(wx3Var.I)) {
                        TLRPC.TL_messages_getStickers tL_messages_getStickers = new TLRPC.TL_messages_getStickers();
                        tL_messages_getStickers.emoticon = wx3Var.I;
                        tL_messages_getStickers.hash = 0L;
                        ConnectionsManager.getInstance(iy3Var.a).sendRequest(tL_messages_getStickers, new vx3(wx3Var, str2, (byte) 0));
                        return;
                    }
                    String[] G0 = gl.G0();
                    String[] strArr = wx3Var.K;
                    if (strArr == null || !Arrays.equals(G0, strArr)) {
                        nv6.d0(iy3Var.a).O(G0, false);
                    }
                    wx3Var.K = G0;
                    d0.X(G0, wx3Var.I, false, new iv2((Object) wx3Var, (Object) str2, (Object) d0, (byte) 8), false, false, false, true, 50);
                    return;
                }
                ArrayList j0 = d0.j0(7, false);
                wx3Var.y = 0;
                arrayList5.clear();
                arrayList4.clear();
                wx3Var.E.clear();
                wx3Var.n.clear();
                wx3Var.y++;
                arrayList5.add(null);
                arrayList4.add(0L);
                arrayList5.addAll(j0);
                wx3Var.y = j0.size() + wx3Var.y;
                wx3Var.J = wx3Var.I;
                wx3Var.f();
                nx3 nx3Var = xx3Var.b;
                int i5 = nx3.q3;
                nx3Var.F1(0, 0);
                xx3Var.f.c(false);
                xx3Var.e.n(false);
                return;
            case 4:
                by3 by3Var = (by3) ((b7) this.b).b;
                if (by3Var.n) {
                    return;
                }
                by3Var.r.setVisibility(8);
                return;
            case 5:
                fy3 fy3Var = (fy3) ((ey3) this.b).b;
                ArrayList arrayList6 = fy3Var.o;
                if (arrayList6.isEmpty()) {
                    return;
                }
                fy3Var.l.e(true, 0.0f);
                int i6 = fy3Var.k + 1;
                fy3Var.k = i6;
                if (i6 > arrayList6.size() - 1) {
                    fy3Var.k = 0;
                }
                h89 h89Var = fy3Var.j;
                h89Var.e((o99) arrayList6.get(fy3Var.k));
                fy3Var.j = fy3Var.i;
                fy3Var.i = h89Var;
                fy3Var.p.invalidate();
                return;
            case 6:
                ((pz3) this.b).a(true, true);
                return;
            case 7:
                v14 v14Var = (v14) this.b;
                if (v14Var.a0.getEmojiView() != null) {
                    w34 emojiView = v14Var.a0.getEmojiView();
                    if (emojiView.g0) {
                        return;
                    }
                    try {
                        SparseIntArray sparseIntArray = emojiView.S.s;
                        char[] cArr = sy3.a;
                        int i7 = sparseIntArray.get(8);
                        if (i7 > 0) {
                            emojiView.Q.G0();
                            emojiView.V(i7);
                            emojiView.F(i7, gl.M(-9.0f));
                            emojiView.j(0, null);
                            return;
                        }
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
            case 8:
                v24 v24Var = (v24) this.b;
                w24 w24Var = v24Var.a;
                if (w24Var.G.W.G) {
                    return;
                }
                ArrayList arrayList7 = new ArrayList();
                w24Var.G.W.d(true);
                w24Var.F(new h14(v24Var, arrayList7, (byte) 3), arrayList7, true);
                return;
            case 9:
                o24 o24Var = (o24) this.b;
                o24Var.x.f = true;
                o24Var.a(true);
                return;
            case 10:
                gl.Q3(((k34) this.b).h, true, true);
                return;
            case 11:
                y74 y74Var = (y74) this.b;
                ow4 ow4Var = y74Var.C;
                Context context = y74Var.e;
                String str3 = mhc.a;
                int generateAudioSessionId = t00.e(context).generateAudioSessionId();
                if (generateAudioSessionId == -1) {
                    generateAudioSessionId = 0;
                }
                ow4Var.getClass();
                Looper myLooper = Looper.myLooper();
                if (myLooper == ((amb) ow4Var.c).a.getLooper()) {
                    obj = ow4Var.e;
                } else {
                    y1f.p(myLooper == ((amb) ow4Var.b).a.getLooper());
                    obj = ow4Var.f;
                }
                if (((Integer) obj).intValue() != generateAudioSessionId) {
                    Integer valueOf = Integer.valueOf(generateAudioSessionId);
                    ow4Var.f = valueOf;
                    je0 je0Var = new je0(ow4Var, valueOf, (byte) 0);
                    amb ambVar = (amb) ow4Var.c;
                    if (ambVar.a.getLooper().getThread().isAlive()) {
                        ambVar.e(je0Var);
                    }
                    amb ambVar2 = y74Var.l.h;
                    zlb b = ambVar2.b(40, generateAudioSessionId, 0);
                    Handler handler = ambVar2.a;
                    Message message = b.a;
                    message.getClass();
                    handler.sendMessageAtFrontOfQueue(message);
                    b.a();
                    return;
                }
                return;
            case 12:
                y74 y74Var2 = ((t74) this.b).a;
                y74Var2.q1(null);
                y74Var2.f1(0, 0);
                return;
            case 13:
                cl8 cl8Var = (cl8) this.b;
                try {
                    synchronized (cl8Var) {
                    }
                    try {
                        cl8Var.a.d(cl8Var.c, cl8Var.d);
                        cl8Var.a(true);
                        return;
                    } catch (Throwable th) {
                        cl8Var.a(true);
                        throw th;
                    }
                } catch (k74 e2) {
                    bld.d("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e2);
                    rmb.h(e2);
                    return;
                }
            case 14:
                new vva(((wg5) this.b).getContext()).show();
                return;
            case 15:
                w94 w94Var = (w94) this.b;
                LongSparseArray longSparseArray = w94Var.c;
                while (longSparseArray.size() > 0) {
                    long keyAt = longSparseArray.keyAt(0);
                    HashMap hashMap = (HashMap) longSparseArray.valueAt(0);
                    longSparseArray.removeAt(0);
                    ArrayList arrayList8 = new ArrayList(hashMap.keySet());
                    w94Var.d.addAll(arrayList8);
                    x9c x9cVar = new x9c((Object) w94Var, keyAt, (Object) arrayList8, (Object) hashMap, (byte) 4);
                    if (arrayList8.isEmpty()) {
                        x9cVar.a(new ArrayList());
                    } else {
                        vi7 a0 = vi7.a0(w94Var.a);
                        a0.a.c(new kw2(a0, arrayList8, x9cVar, (byte) 23));
                    }
                }
                longSparseArray.clear();
                return;
            case 16:
                ((tb4) this.b).b();
                return;
            case 17:
                ((ac4) this.b).a();
                return;
            case 18:
                String str4 = "feed.dislikePost";
                String str5 = "feed.likePost";
                gc4 gc4Var = (gc4) this.b;
                HashMap hashMap2 = gc4Var.c;
                zb4 zb4Var = gc4Var.a;
                String str6 = zb4Var.a;
                ArrayList arrayList9 = gc4Var.b;
                gc4Var.h = false;
                gc4Var.g = false;
                if (gc4Var.f) {
                    return;
                }
                gc4Var.b();
                int i8 = dgc.t0;
                for (int i9 = 0; i9 < 4; i9++) {
                    if (str6.equals(bc4.i(i9))) {
                        i8 = i9;
                    }
                }
                int g = bc4.g(i8);
                int size = arrayList9.size();
                Iterator it = arrayList9.iterator();
                while (it.hasNext()) {
                    ec4 ec4Var = (ec4) it.next();
                    int i10 = g - ec4Var.j;
                    Integer num = ec4Var.i;
                    if (i10 - (num != null ? num.intValue() / 1000 : 0) >= 3600) {
                        ec4Var.toString();
                        it.remove();
                        hashMap2.remove(Long.valueOf(ec4Var.c));
                    }
                }
                if (arrayList9.size() < size) {
                    gc4Var.c();
                }
                if (arrayList9.isEmpty()) {
                    return;
                }
                ArrayList arrayList10 = new ArrayList();
                ArrayList arrayList11 = new ArrayList();
                int size2 = arrayList9.size();
                int i11 = 0;
                while (i11 < size2) {
                    Object obj2 = arrayList9.get(i11);
                    i11++;
                    ec4 ec4Var2 = (ec4) obj2;
                    (hashMap2.containsKey(Long.valueOf(ec4Var2.c)) ? arrayList11 : arrayList10).add(ec4Var2);
                }
                arrayList9.clear();
                arrayList9.addAll(arrayList10);
                arrayList9.addAll(arrayList11);
                int min = arrayList10.isEmpty() ? 1 : Math.min(gc4Var.j, arrayList10.size());
                for (int i12 = 0; i12 < min; i12++) {
                    ec4 ec4Var3 = (ec4) arrayList9.get(i12);
                    if (ec4Var3.g.equals("feed.likePost") || ec4Var3.g.equals("feed.dislikePost")) {
                        min = Math.max(1, i12);
                    }
                }
                ArrayList arrayList12 = new ArrayList(arrayList9.subList(0, min));
                gc4Var.f = true;
                int i13 = gc4Var.k + 1;
                gc4Var.k = i13;
                af afVar = new af((Object) gc4Var, i13, (Object) arrayList12, (byte) 5);
                int i14 = -1;
                for (int i15 = 0; i15 < 4; i15++) {
                    if (str6.equals(bc4.i(i15))) {
                        i14 = i15;
                    }
                }
                if (i14 >= 0) {
                    TLRPC.TL_messages_reportFeedEvents tL_messages_reportFeedEvents = new TLRPC.TL_messages_reportFeedEvents();
                    int size3 = arrayList12.size();
                    int i16 = 0;
                    while (i16 < size3) {
                        Object obj3 = arrayList12.get(i16);
                        i16++;
                        ec4 ec4Var4 = (ec4) obj3;
                        arrayList = arrayList12;
                        long j3 = ec4Var4.a;
                        cc4 cc4Var = ec4Var4.f;
                        int i17 = ec4Var4.d;
                        String str7 = str5;
                        TLRPC.InputPeer j4 = bc4.j(i14, j3, ec4Var4.b, ec4Var4.k, ec4Var4.l);
                        if (j4 == null) {
                            bc4.e.postRunnable(new yb4(afVar, (byte) 1), 0L);
                            i = i13;
                        } else {
                            if (ec4Var4.g.equals(str7) || ec4Var4.g.equals(str4)) {
                                i = i13;
                                TL_feed.TL_feed_likePost tL_feed_likePost = new TL_feed.TL_feed_likePost();
                                TL_feed.TL_feed_dislikePost tL_feed_dislikePost = new TL_feed.TL_feed_dislikePost();
                                tL_feed_dislikePost.peer = j4;
                                tL_feed_likePost.peer = j4;
                                tL_feed_dislikePost.msg_id = i17;
                                tL_feed_likePost.msg_id = i17;
                                tL_messages_reportFeedEvents = ec4Var4.g.equals(str7) ? tL_feed_likePost : tL_feed_dislikePost;
                                int[] iArr = {0};
                                int i18 = i14;
                                gl.d3(new va7((Object) zb4Var, (Object) iArr, i18, (Object) tL_messages_reportFeedEvents, (Object) afVar, (byte) 14));
                                wb4Var = new wb4((byte) 1, i18, iArr);
                                bc4.e.postRunnable(new ks6((Object) gc4Var, i, (Object) wb4Var, (Object) arrayList, (byte) 23), 60000L);
                                return;
                            }
                            TLRPC.TL_inputFeedEvent tL_inputFeedEvent = new TLRPC.TL_inputFeedEvent();
                            tL_inputFeedEvent.peer = j4;
                            tL_inputFeedEvent.msg_id = i17;
                            tL_inputFeedEvent.action = ec4Var4.g;
                            tL_inputFeedEvent.surface = ec4Var4.e;
                            tL_inputFeedEvent.flags = 96;
                            if (cc4Var != null) {
                                String str8 = cc4Var.c;
                                int i19 = str8 != null ? 4 : 0;
                                Long l = cc4Var.a;
                                tL_inputFeedEvent.flags = 96 | i19 | (l != null ? 3 : 0);
                                if (l != null) {
                                    str = str4;
                                    i2 = i13;
                                    j = l.longValue();
                                } else {
                                    i2 = i13;
                                    str = str4;
                                    j = 0;
                                }
                                tL_inputFeedEvent.recommendation_id = j;
                                tL_inputFeedEvent.recommendation_rank = cc4Var.b;
                                tL_inputFeedEvent.recommendation_role = str8;
                            } else {
                                i2 = i13;
                                str = str4;
                            }
                            String str9 = ec4Var4.h;
                            if (str9 != null) {
                                tL_inputFeedEvent.flags |= 8;
                                tL_inputFeedEvent.kind = str9;
                            }
                            Integer num2 = ec4Var4.i;
                            if (num2 != null) {
                                tL_inputFeedEvent.flags |= 16;
                                tL_inputFeedEvent.duration_ms = num2.intValue();
                            }
                            tL_inputFeedEvent.event_time = ec4Var4.j;
                            tL_inputFeedEvent.random_id = ec4Var4.c;
                            tL_messages_reportFeedEvents.events.add(tL_inputFeedEvent);
                            arrayList12 = arrayList;
                            str5 = str7;
                            str4 = str;
                            i13 = i2;
                        }
                    }
                    i = i13;
                    arrayList = arrayList12;
                    int[] iArr2 = {0};
                    int i182 = i14;
                    gl.d3(new va7((Object) zb4Var, (Object) iArr2, i182, (Object) tL_messages_reportFeedEvents, (Object) afVar, (byte) 14));
                    wb4Var = new wb4((byte) 1, i182, iArr2);
                    bc4.e.postRunnable(new ks6((Object) gc4Var, i, (Object) wb4Var, (Object) arrayList, (byte) 23), 60000L);
                    return;
                }
                bc4.e.postRunnable(new yb4(afVar, (byte) 0), 0L);
                i = i13;
                arrayList = arrayList12;
                wb4Var = null;
                bc4.e.postRunnable(new ks6((Object) gc4Var, i, (Object) wb4Var, (Object) arrayList, (byte) 23), 60000L);
                return;
            case 19:
                ((FfmpegAudioWaveformLoader) this.b).lambda$destroy$2();
                return;
            case 20:
                fe4 fe4Var = (fe4) this.b;
                fe4Var.c();
                try {
                    fe4Var.c.executeFast("DELETE FROM paths WHERE 1").stepThis().dispose();
                    fe4Var.c.executeFast("DELETE FROM paths_by_dialog_id WHERE 1").stepThis().dispose();
                    return;
                } catch (Exception e3) {
                    zd4.g(e3, true);
                    return;
                }
            case 21:
                TLRPC.TL_theme tL_theme = (TLRPC.TL_theme) this.b;
                ArrayList arrayList13 = etb.F;
                int size4 = arrayList13.size();
                for (int i20 = 0; i20 < size4; i20++) {
                    TLRPC.TL_theme tL_theme2 = ((dtb) arrayList13.get(i20)).G;
                    if (tL_theme2 != null && tL_theme2.id == tL_theme.id) {
                        TLRPC.Document document2 = tL_theme2.document;
                        if (document2 == null || (document = tL_theme.document) == null) {
                            return;
                        }
                        document2.file_reference = document.file_reference;
                        etb.w1(true, false);
                        return;
                    }
                }
                return;
            case 22:
                of4 of4Var = (of4) this.b;
                FilesMigrationService.d = false;
                FilesMigrationService filesMigrationService = (FilesMigrationService) of4Var.b;
                filesMigrationService.stopForeground(true);
                filesMigrationService.stopSelf();
                return;
            case 23:
                ((hg4) this.b).j0(true);
                return;
            case 24:
                ((fg4) this.b).a.getBackground().setState(new int[0]);
                return;
            case 25:
                fi4 fi4Var = (fi4) ((ei4) this.b).g;
                ArrayList arrayList14 = fi4Var.h;
                if (dgc.h(dgc.t0).p()) {
                    return;
                }
                int i21 = 0;
                while (i21 < arrayList14.size()) {
                    if (((bi4) arrayList14.get(i21)).e && i21 != 0) {
                        c30 c30Var = fi4Var.J;
                        fi4 fi4Var2 = (fi4) c30Var.e;
                        ArrayList arrayList15 = fi4Var2.h;
                        SparseIntArray sparseIntArray2 = fi4Var2.m0;
                        int size5 = arrayList15.size();
                        if (i21 >= 0 && i21 < size5) {
                            ArrayList T0 = fg7.s1(dgc.t0).T0();
                            int i22 = sparseIntArray2.get(i21);
                            int i23 = ((bi4) arrayList15.get(i21)).a;
                            for (int i24 = i21 - 1; i24 >= 0; i24--) {
                                sparseIntArray2.put(i24 + 1, sparseIntArray2.get(i24));
                            }
                            lf7 lf7Var = (lf7) T0.remove(i21);
                            lf7Var.f = 0;
                            T0.add(0, lf7Var);
                            sparseIntArray2.put(0, i22);
                            arrayList15.add(0, (bi4) arrayList15.remove(i21));
                            ((bi4) arrayList15.get(0)).a = i23;
                            for (int i25 = 0; i25 <= i21; i25++) {
                                ((bi4) arrayList15.get(i25)).a = i25;
                                ((lf7) T0.get(i25)).f = i25;
                            }
                            int i26 = 0;
                            while (i26 <= i21) {
                                if (fi4Var2.L == i26) {
                                    int i27 = i26 == i21 ? 0 : i26 + 1;
                                    fi4Var2.M = i27;
                                    fi4Var2.L = i27;
                                }
                                if (fi4Var2.s0 == i26) {
                                    int i28 = i26 == i21 ? 0 : i26 + 1;
                                    fi4Var2.t0 = i28;
                                    fi4Var2.s0 = i28;
                                }
                                i26++;
                            }
                            c30Var.j(i21, 0);
                            fi4Var2.K.s(((bi4) arrayList15.get(i21)).a, i23);
                            fi4Var2.o();
                            fi4Var2.E = true;
                            fi4Var2.G.setItemAnimator(fi4Var2.u0);
                        }
                        fi4Var.G.z0(0);
                        fi4Var.g();
                        return;
                    }
                    i21++;
                }
                return;
            case 26:
                zi4 zi4Var = (zi4) this.b;
                gl.r(zi4Var.o0);
                zi4Var.a.a(false, true);
                return;
            case 27:
                zi4 zi4Var2 = ((ni4) this.b).a;
                zi4Var2.h(zi4Var2.F, zi4Var2.G, zi4Var2.I, zi4Var2.H, zi4Var2.E, zi4Var2.K, zi4Var2.x, false);
                return;
            case 28:
                ((FiltersSetupActivity) ((eu) this.b).g3).getMessagesController().q3();
                return;
            default:
                ej4 ej4Var = (ej4) this.b;
                ej4Var.s.a();
                ej4Var.n.invalidate();
                ej4Var.I.g0(true);
                return;
        }
    }

    public /* synthetic */ zw3(i84 i84Var, cl8 cl8Var) {
        this.a = (byte) 13;
        this.b = cl8Var;
    }

    public /* synthetic */ zw3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
