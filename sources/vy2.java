// default package

import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.messaging.FirebaseMessaging;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.ContactsActivity;
import org.telegram.ui.DataSettingsActivity;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.NotificationsSettingsActivity;
import org.telegram.ui.p;
import org.webrtc.AddIceObserver;
import org.webrtc.DataChannel;
import org.webrtc.IceCandidate;
import org.webrtc.MediaStreamTrack;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnection;
import org.webrtc.RTCStatsCollectorCallback;
import org.webrtc.RtpReceiver;
import org.webrtc.RtpSender;
import org.webrtc.RtpTransceiver;
import org.webrtc.StatsObserver;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vy2 implements ve, Continuation, OnFailureListener, ozb, xi3, hge, bu3, z47, SuccessContinuation, en9, nz, ey2, NativeLifecycleLock.NativeCallable, NativeLifecycleLock.NativeRunnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ vy2(s73 s73Var, CancellationSignal cancellationSignal, Executor executor, z63 z63Var) {
        this.a = (byte) 2;
        this.b = cancellationSignal;
        this.c = executor;
        this.d = z63Var;
    }

    @Override // bu3
    public final void a(long j, long j2) {
        String str = (String) this.b;
        xs3 xs3Var = (xs3) this.c;
        long[] jArr = (long[]) this.d;
        long[] jArr2 = (long[]) DictationAsr.i.get(str);
        if (jArr2 != null) {
            jArr2[0] = j;
            if (j2 > 0) {
                jArr2[1] = j2;
            }
        }
        if (j2 > 0) {
            if (xs3Var != null) {
                xs3Var.n = Math.min(1.0f, j / j2);
            }
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (elapsedRealtime - jArr[0] > 100) {
                jArr[0] = elapsedRealtime;
                DictationAsr.v();
            }
        }
    }

    @Override // ey2
    public final void accept(Object obj) {
        jr jrVar = (jr) this.b;
        ((nc7) obj).j(jrVar.b, (jc7) this.c, (b67) this.d);
    }

    @Override // nz
    public final vk6 apply(Object obj) {
        byte b = this.a;
        byte b2 = 24;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 16:
                ma7 ma7Var = (ma7) obj4;
                Handler handler = ma7Var.l;
                bt6 bt6Var = new bt6(ma7Var, (l97) obj3, new pt6((Object) ma7Var, obj2, obj, (byte) 17));
                vra vraVar = new vra(0);
                String str = ufe.a;
                wsa wsaVar = new wsa();
                ufe.c0(handler, new znb(wsaVar, bt6Var, vraVar, b2));
                return wsaVar;
            default:
                ma7 ma7Var2 = (ma7) obj4;
                l97 l97Var = (l97) obj3;
                Handler handler2 = ma7Var2.l;
                bt6 bt6Var2 = new bt6(ma7Var2, l97Var, new cb7(ma7Var2, (bc7) obj2, l97Var, (List) obj, (byte) 1));
                vra vraVar2 = new vra(0);
                String str2 = ufe.a;
                wsa wsaVar2 = new wsa();
                ufe.c0(handler2, new znb(wsaVar2, bt6Var2, vraVar2, b2));
                return wsaVar2;
        }
    }

    @Override // hge
    public final void b(int i, TLObject tLObject) {
        sk3 sk3Var = (sk3) this.b;
        ArrayList arrayList = (ArrayList) this.c;
        ArrayList arrayList2 = (ArrayList) this.d;
        long d = cm3.d(tLObject);
        int size = arrayList.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            wp7.w1(sk3Var.a).g0(-sk3Var.S1.id, ((Integer) arrayList.get(i3)).intValue(), d);
        }
        int size2 = arrayList2.size();
        while (i2 < size2) {
            Object obj = arrayList2.get(i2);
            i2++;
            wp7.w1(sk3Var.a).g0(sk3Var.W1, ((Integer) obj).intValue(), d);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // z47
    public final void c(String str, ArrayList arrayList) {
        int i;
        int i2;
        ArrayList<TLRPC.Document> arrayList2;
        int i3;
        ArrayList arrayList3;
        ArrayList arrayList4;
        ArrayList arrayList5 = arrayList;
        byte b = this.a;
        int i4 = 0;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 8:
                l34 l34Var = (l34) obj3;
                c57 c57Var = (c57) obj;
                ArrayList arrayList6 = l34Var.h;
                SparseIntArray sparseIntArray = l34Var.H;
                ArrayList arrayList7 = l34Var.n;
                m34 m34Var = l34Var.R;
                ArrayList arrayList8 = l34Var.w;
                HashSet hashSet = l34Var.P;
                ArrayList arrayList9 = l34Var.s;
                if (TextUtils.equals((String) obj2, l34Var.L)) {
                    ArrayList j = o24.j(l34Var.L, null);
                    for (int i5 = 0; i5 < j.size(); i5++) {
                        try {
                            y47 y47Var = new y47();
                            y47Var.a = ((m24) j.get(i5)).c.toString();
                            arrayList5.add(y47Var);
                        } catch (Exception unused) {
                        }
                    }
                    l34Var.y = 0;
                    arrayList9.clear();
                    arrayList8.clear();
                    sparseIntArray.clear();
                    arrayList7.clear();
                    int i6 = 1;
                    l34Var.y++;
                    arrayList9.add(null);
                    arrayList8.add(0L);
                    if (m34Var.a == 0) {
                        hashSet.clear();
                        for (int i7 = 0; i7 < arrayList5.size(); i7++) {
                            y47 y47Var2 = (y47) arrayList5.get(i7);
                            String str2 = y47Var2.a;
                            if (str2 != null && !str2.startsWith("animated_") && (arrayList4 = (ArrayList) l34Var.d.get(y47Var2.a)) != null) {
                                hashSet.addAll(arrayList4);
                            }
                        }
                        arrayList8.addAll(hashSet);
                        for (int i8 = 0; i8 < hashSet.size(); i8++) {
                            arrayList9.add(null);
                        }
                        l34Var.y = hashSet.size() + l34Var.y;
                        i = 0;
                        i2 = 1;
                    } else {
                        HashMap hashMap = c57Var.h0;
                        int i9 = 0;
                        while (i9 < arrayList5.size()) {
                            y47 y47Var3 = (y47) arrayList5.get(i9);
                            int i10 = i4;
                            String str3 = y47Var3.a;
                            if (str3 == null || str3.startsWith("animated_") || (arrayList3 = (ArrayList) hashMap.get(y47Var3.a)) == null || arrayList3.isEmpty()) {
                                i3 = i6;
                            } else {
                                i3 = i6;
                                for (int i11 = i10; i11 < arrayList3.size(); i11++) {
                                    TLRPC.Document document = (TLRPC.Document) arrayList3.get(i11);
                                    if (document != null && !arrayList9.contains(document)) {
                                        arrayList9.add(document);
                                        l34Var.y++;
                                    }
                                }
                            }
                            i9++;
                            i6 = i3;
                            i4 = i10;
                        }
                        i = i4;
                        i2 = i6;
                        ArrayList arrayList10 = c57Var.w0[i];
                        int i12 = i;
                        while (i12 < arrayList5.size()) {
                            y47 y47Var4 = (y47) arrayList5.get(i12);
                            String str4 = y47Var4.a;
                            if (str4 != null && !str4.startsWith("animated_")) {
                                for (int i13 = i; i13 < arrayList10.size(); i13++) {
                                    TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList10.get(i13);
                                    if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
                                        arrayList2 = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
                                    } else if (!stickerSetCovered.covers.isEmpty()) {
                                        arrayList2 = stickerSetCovered.covers;
                                    } else if (stickerSetCovered.cover != null) {
                                        ArrayList<TLRPC.Document> arrayList11 = new ArrayList<>();
                                        arrayList11.add(stickerSetCovered.cover);
                                        arrayList2 = arrayList11;
                                    }
                                    for (int i14 = i; i14 < arrayList2.size(); i14++) {
                                        String W = hh7.W(arrayList2.get(i14), null, null);
                                        if (W != null && W.contains(y47Var4.a)) {
                                            arrayList9.add(arrayList2.get(i14));
                                            l34Var.y++;
                                        }
                                    }
                                }
                            }
                            i12++;
                            arrayList5 = arrayList;
                        }
                    }
                    String N3 = an.N3((l34Var.L + "").toLowerCase());
                    for (int i15 = i; i15 < arrayList6.size(); i15++) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) arrayList6.get(i15);
                        if (tL_messages_stickerSet != null && tL_messages_stickerSet.set != null) {
                            String N32 = an.N3((tL_messages_stickerSet.set.title + "").toLowerCase());
                            if (N32.startsWith(N3) || N32.contains(" ".concat(N3))) {
                                int size = arrayList7.size();
                                arrayList7.add(tL_messages_stickerSet);
                                sparseIntArray.put(l34Var.y, size);
                                arrayList9.add(null);
                                l34Var.y++;
                                arrayList9.addAll(tL_messages_stickerSet.documents);
                                l34Var.y = tL_messages_stickerSet.documents.size() + l34Var.y;
                            }
                        }
                    }
                    int i16 = i2;
                    boolean z = (arrayList8.size() > i16 || arrayList9.size() > i16) ? i : i16;
                    l34Var.x = z;
                    if (z != 0) {
                        l34Var.y += i16;
                    } else {
                        l34Var.O += i16;
                    }
                    l34Var.M = l34Var.L;
                    l34Var.f();
                    b34 b34Var = m34Var.b;
                    int i17 = b34.r3;
                    boolean z2 = i;
                    b34Var.I1(z2 ? 1 : 0, z2 ? 1 : 0);
                    m34Var.f.c(z2);
                    m34Var.e.n(z2);
                    break;
                }
                break;
            case 9:
                Runnable runnable = (Runnable) obj;
                i84 i84Var = ((h84) obj3).a;
                if (((String) obj2).equals(i84Var.w)) {
                    i84Var.x = str;
                    i84Var.n.addAll(arrayList5);
                    runnable.run();
                    break;
                }
                break;
            default:
                c94 c94Var = (c94) obj3;
                HashMap hashMap2 = (HashMap) obj2;
                Runnable runnable2 = (Runnable) obj;
                HashMap hashMap3 = c94Var.f;
                if (c94Var.x.Q == c94Var.b) {
                    int size2 = arrayList5.size();
                    while (i4 < size2) {
                        String str5 = ((y47) arrayList5.get(i4)).a;
                        ArrayList arrayList12 = (ArrayList) hashMap2.get(str5);
                        if (arrayList12 != null && !arrayList12.isEmpty() && !hashMap3.containsKey(arrayList12)) {
                            hashMap3.put(arrayList12, str5);
                            c94Var.h.add(arrayList12);
                        }
                        i4++;
                    }
                    runnable2.run();
                    break;
                }
                break;
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeCallable
    public final Object call() {
        DataChannel lambda$createDataChannel$3;
        RtpTransceiver lambda$addTransceiver$29;
        Boolean lambda$getStats$32;
        RtpSender lambda$addTrack$25;
        RtpTransceiver lambda$addTransceiver$30;
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        PeerConnection peerConnection = (PeerConnection) this.b;
        switch (b) {
            case 22:
                lambda$createDataChannel$3 = peerConnection.lambda$createDataChannel$3((String) obj2, (DataChannel.Init) obj);
                return lambda$createDataChannel$3;
            case 23:
            case 24:
            case 27:
            default:
                lambda$addTransceiver$30 = peerConnection.lambda$addTransceiver$30((MediaStreamTrack.MediaType) obj2, (RtpTransceiver.RtpTransceiverInit) obj);
                return lambda$addTransceiver$30;
            case 25:
                lambda$addTransceiver$29 = peerConnection.lambda$addTransceiver$29((MediaStreamTrack) obj2, (RtpTransceiver.RtpTransceiverInit) obj);
                return lambda$addTransceiver$29;
            case 26:
                lambda$getStats$32 = peerConnection.lambda$getStats$32((MediaStreamTrack) obj2, (StatsObserver) obj);
                return lambda$getStats$32;
            case 28:
                lambda$addTrack$25 = peerConnection.lambda$addTrack$25((MediaStreamTrack) obj2, (List) obj);
                return lambda$addTrack$25;
        }
    }

    @Override // en9
    public final void d(float f, float f2, int i, View view) {
        ((nl5) this.b).f1((LaunchActivity) this.c, (vg2) this.d, view, i);
    }

    @Override // xi3
    public final up9 e(int i, i4e i4eVar, int[] iArr) {
        vi3 vi3Var = (vi3) this.b;
        String str = (String) this.c;
        String str2 = (String) this.d;
        p06 p = r06.p();
        for (int i2 = 0; i2 < i4eVar.a; i2++) {
            p.c(new wi3(i, i4eVar, i2, vi3Var, iArr[i2], str, str2));
        }
        return p.g();
    }

    @Override // ozb
    public final Object f() {
        di3 di3Var = (di3) this.b;
        ld0 ld0Var = (ld0) this.c;
        jc0 jc0Var = (jc0) this.d;
        x8a x8aVar = di3Var.d;
        x8aVar.getClass();
        q29 q29Var = ld0Var.c;
        String str = jc0Var.a;
        String str2 = ld0Var.a;
        String c = xyg.c("SQLiteEventStore");
        if (Log.isLoggable(c, 3)) {
            Log.d(c, "Storing event with priority=" + q29Var + ", name=" + str + " for destination " + str2);
        }
        ((Long) x8aVar.d(new ek8((Object) x8aVar, (Object) jc0Var, (Object) ld0Var, (byte) 8))).getClass();
        di3Var.a.A(ld0Var, 1, false);
        return null;
    }

    public final boolean g(TLRPC.Message message) {
        p pVar = (p) this.b;
        ww5 ww5Var = (ww5) this.c;
        Activity activity = (Activity) this.d;
        if (hh7.F1(message.peer_id) != pVar.p0.id || !(message.action instanceof TLRPC.TL_messageActionPaymentSent)) {
            return false;
        }
        an.h3(new cb7(pVar, ww5Var, activity, message, (byte) 16));
        return true;
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        byte b = this.a;
        byte b2 = 0;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) obj;
                ((ContactsActivity) obj3).o0((TLRPC.User) obj2, false, editTextBoldCursor != null ? editTextBoldCursor.getText().toString() : "0");
                break;
            case 3:
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj3;
                dataSettingsActivity.getClass();
                pwa.c0 = (String) obj2;
                pwa.z();
                pwa.a = false;
                dataSettingsActivity.A0(dataSettingsActivity.n);
                lz5.z().e(new xb3(dataSettingsActivity, (byte) 2));
                ((AlertDialog$Builder) obj).a.M0.run();
                break;
            case 11:
                EditTextBoldCursor editTextBoldCursor2 = (EditTextBoldCursor) obj;
                an.x1(editTextBoldCursor2);
                ((AlertDialog$Builder) obj2).a.M0.run();
                vm4 vm4Var = ((tm4) obj3).I.c;
                vm4Var.d.title = editTextBoldCursor2.getText().toString();
                vm4Var.q0(true);
                TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = vm4Var.d;
                if (vm4Var.I != 0) {
                    vm4Var.getConnectionsManager().cancelRequest(vm4Var.I, true);
                    vm4Var.I = 0;
                }
                wyc wycVar = new wyc();
                t2c t2cVar = new t2c();
                wycVar.chatlist = t2cVar;
                t2cVar.filter_id = vm4Var.c.a;
                wycVar.slug = vm4Var.m0();
                wycVar.revoked = tL_exportedChatlistInvite.revoked;
                wycVar.title = tL_exportedChatlistInvite.title;
                vm4Var.I = vm4Var.getConnectionsManager().sendRequest(wycVar, new gm4(vm4Var, b2));
                ege egeVar = vm4Var.y;
                if (egeVar != null) {
                    egeVar.a(tL_exportedChatlistInvite);
                    break;
                }
                break;
            case 14:
                EditTextBoldCursor editTextBoldCursor3 = (EditTextBoldCursor) obj;
                an.x1(editTextBoldCursor3);
                ((pk5) obj3).b.S2.z(editTextBoldCursor3.getText().toString());
                ((AlertDialog$Builder) obj2).a.M0.run();
                break;
            case 15:
                ih6 ih6Var = (ih6) obj3;
                ArrayList arrayList = (ArrayList) obj;
                TLRPC.User user = (TLRPC.User) obj2;
                ih6Var.dismiss();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    TLRPC.Chat chat = (TLRPC.Chat) arrayList.get(i2);
                    wp7.w1(ih6Var.a).h4(chat, false);
                    wp7.w1(ih6Var.a).e0(chat.id, user);
                }
                break;
            case 19:
                ge7 ge7Var = (ge7) obj3;
                TLRPC.User user2 = (TLRPC.User) obj2;
                ((boolean[]) obj)[0] = true;
                if (user2 != null) {
                    wp7.w1(ge7Var.f).c4.edit().putBoolean("inlinegeo_" + user2.id, true).commit();
                    ge7Var.G();
                    break;
                }
                break;
            default:
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) obj3;
                notificationsSettingsActivity.getClass();
                notificationsSettingsActivity.presentFragment(new NotificationsCustomSettingsActivity(-1, (ArrayList) obj2, (ArrayList) obj, false));
                break;
        }
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        q45 p45Var;
        CancellationSignal cancellationSignal = (CancellationSignal) this.b;
        Executor executor = (Executor) this.c;
        z63 z63Var = (z63) this.d;
        exc.getClass();
        if (exc instanceof aq) {
            int statusCode = ((aq) exc).getStatusCode();
            if (statusCode == 16) {
                p45Var = new n45(exc.getMessage());
            } else if (i73.b.contains(Integer.valueOf(statusCode))) {
                p45Var = new r45(exc.getMessage());
            } else {
                p45Var = new p45("Get digital credential failed, failure: " + exc, (byte) 2);
            }
        } else {
            p45Var = new p45("Get digital credential failed, failure: " + exc, (byte) 2);
        }
        CredentialProviderPlayServicesImpl.Companion.getClass();
        if (v73.a(cancellationSignal)) {
            return;
        }
        executor.execute(new r73(z63Var, p45Var, (byte) 0));
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeRunnable
    public final void run() {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        PeerConnection peerConnection = (PeerConnection) this.b;
        switch (b) {
            case 23:
                peerConnection.lambda$getStats$37((RtpReceiver) obj2, (RTCStatsCollectorCallback) obj);
                break;
            case 24:
                peerConnection.lambda$getStats$35((RtpSender) obj2, (RTCStatsCollectorCallback) obj);
                break;
            default:
                peerConnection.lambda$addIceCandidate$14((IceCandidate) obj2, (AddIceObserver) obj);
                break;
        }
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public final Task then(Object obj) {
        FirebaseMessaging firebaseMessaging = (FirebaseMessaging) this.b;
        String str = (String) this.c;
        c50 c50Var = (c50) this.d;
        String str2 = (String) obj;
        zk8 c = FirebaseMessaging.c(firebaseMessaging.b);
        xq4 xq4Var = firebaseMessaging.a;
        xq4Var.a();
        String d = "[DEFAULT]".equals(xq4Var.b) ? "" : xq4Var.d();
        String a = firebaseMessaging.i.a();
        synchronized (c) {
            String c2 = c50.c(System.currentTimeMillis(), str2, a);
            if (c2 != null) {
                SharedPreferences.Editor edit = ((SharedPreferences) c.b).edit();
                edit.putString(d + "|T|" + str + "|*", c2);
                edit.commit();
            }
        }
        if (firebaseMessaging.d.n() || c50Var == null || !str2.equals((String) c50Var.b)) {
            xq4 xq4Var2 = firebaseMessaging.a;
            xq4Var2.a();
            String str3 = xq4Var2.b;
            if ("[DEFAULT]".equals(str3)) {
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    StringBuilder sb = new StringBuilder("Invoking onNewToken for app: ");
                    xq4Var2.a();
                    sb.append(str3);
                    Log.d("FirebaseMessaging", sb.toString());
                }
                boolean n = firebaseMessaging.d.n();
                Intent intent = new Intent();
                intent.putExtra("token", str2);
                if (n) {
                    intent.setAction("com.google.firebase.messaging.FCM_REGISTERED");
                } else {
                    intent.setAction("com.google.firebase.messaging.NEW_TOKEN");
                }
                new ea7(firebaseMessaging.b, (byte) 1).D(intent);
            }
        }
        return Tasks.forResult(str2);
    }

    @Override // en9
    public final boolean u(View view) {
        return false;
    }

    public /* synthetic */ vy2(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public /* synthetic */ vy2(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = obj3;
    }

    @Override // en9
    public final void q(View view, float f, float f2) {
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.b;
        AtomicBoolean atomicBoolean = (AtomicBoolean) this.c;
        CancellationTokenSource cancellationTokenSource = (CancellationTokenSource) this.d;
        if (task.isSuccessful()) {
            taskCompletionSource.trySetResult(task.getResult());
        } else if (task.getException() != null) {
            taskCompletionSource.trySetException(task.getException());
        } else if (atomicBoolean.getAndSet(true)) {
            cancellationTokenSource.cancel();
        }
        return Tasks.forResult(null);
    }
}
