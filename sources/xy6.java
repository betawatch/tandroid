// default package

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.graphics.Bitmap;
import android.media.MediaMetadata;
import android.media.Rating;
import android.media.session.MediaSession;
import android.media.session.PlaybackState;
import android.opengl.EGL14;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.util.LongSparseArray;
import android.util.SparseIntArray;
import android.view.ActionMode;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.Toast;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import j$.util.DesugarCollections;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class xy6 implements ft1, mi9, v80, ResultCallback, qo2, SuccessContinuation, q05, n81, te5 {
    public static ecg e;
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public static final Object d = new Object();
    public static final Status f = new Status(8, "The connection to Google Play services was lost", null, null);

    public xy6(Context context, String str, ComponentName componentName, PendingIntent pendingIntent, Bundle bundle) {
        ny6 ny6Var;
        this.a = (byte) 0;
        ComponentName componentName2 = null;
        if (TextUtils.isEmpty(str)) {
            ld6.l("tag must not be null or empty");
            throw null;
        }
        if (componentName == null) {
            int i = v17.b;
            Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
            intent.setPackage(context.getPackageName());
            List<ResolveInfo> queryBroadcastReceivers = context.getPackageManager().queryBroadcastReceivers(intent, 0);
            if (queryBroadcastReceivers.size() == 1) {
                ActivityInfo activityInfo = queryBroadcastReceivers.get(0).activityInfo;
                componentName2 = new ComponentName(activityInfo.packageName, activityInfo.name);
            } else if (queryBroadcastReceivers.size() > 1) {
                dog.g("MediaButtonReceiver", "More than one BroadcastReceiver that handles android.intent.action.MEDIA_BUTTON was found, returning null.");
            }
            componentName = componentName2;
            if (componentName == null) {
                dog.f("MediaSessionCompat", "Couldn't find a unique registered media button receiver in the given context.");
            }
        }
        if (componentName != null && pendingIntent == null) {
            Intent intent2 = new Intent("android.intent.action.MEDIA_BUTTON");
            intent2.setComponent(componentName);
            pendingIntent = PendingIntent.getBroadcast(context, 0, intent2, Build.VERSION.SDK_INT >= 31 ? 33554432 : 0);
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 37) {
            ny6Var = new sy6(context, str, bundle);
            this.b = ny6Var;
        } else if (i2 >= 29) {
            ny6Var = new qy6(context, str, bundle);
            this.b = ny6Var;
        } else if (i2 >= 28) {
            ny6Var = new oy6(context, str, bundle);
            this.b = ny6Var;
        } else {
            ny6Var = new ny6(context, str, bundle);
            this.b = ny6Var;
        }
        Looper myLooper = Looper.myLooper();
        R(new hy6((byte) 0), new Handler(myLooper == null ? Looper.getMainLooper() : myLooper));
        ny6Var.a.setMediaButtonReceiver(pendingIntent);
        this.c = new mq6(context, this);
    }

    public static void c(ArrayList arrayList, int i, int[] iArr, int[] iArr2, int i2) {
        arrayList.add(s83.a[i]);
        if (i2 != 0) {
            iArr2[0] = (iArr2[0] + 1) % jq7.n1;
        }
        iArr[0] = ((i * iArr2[0]) + iArr[0]) % jq7.n1;
    }

    public static Task g(Context context, Intent intent, boolean z) {
        ecg ecgVar;
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Binding to service");
        }
        synchronized (d) {
            ecgVar = e;
            if (ecgVar == null) {
                ecgVar = new ecg(context);
                e = ecgVar;
            }
        }
        if (!z) {
            return ecgVar.b(intent).continueWith(new mc((byte) 1), new cp3((byte) 26));
        }
        if (f8a.H().O(context)) {
            brg.c(context, ecgVar, intent);
        } else {
            ecgVar.b(intent);
        }
        return Tasks.forResult(-1);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0056 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0055 A[ADDED_TO_REGION, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m(int i, int i2, CharSequence charSequence) {
        char charAt;
        char charAt2 = charSequence.charAt(i2);
        int F = qm8.F(i);
        if (F != 0) {
            if (F == 1) {
                return charAt2 == 241 || charAt2 == 242 || charAt2 == 243 || charAt2 == 244 || " !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz{|}~\u007fÿ".indexOf(charAt2) >= 0;
            }
            if (F == 2) {
                if (charAt2 != 241) {
                    int i3 = i2 + 1;
                    return i3 < charSequence.length() && charAt2 >= '0' && charAt2 <= '9' && (charAt = charSequence.charAt(i3)) >= '0' && charAt <= '9';
                }
            }
        }
        if (charAt2 == 241 || charAt2 == 242 || charAt2 == 243 || charAt2 == 244 || " !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_\u0000\u0001\u0002\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001fÿ".indexOf(charAt2) >= 0) {
        }
    }

    public final rj7 A(int i, long j, boolean z) {
        t25 t25Var = (t25) this.b;
        if (i > 0) {
            i = ((SparseIntArray) this.c).get(i, 0);
        }
        if (i == 0) {
            return null;
        }
        long j2 = i;
        LongSparseArray v = t25Var.v(j, 0L);
        rj7 rj7Var = (rj7) (v != null ? v.get(j2) : null);
        if (rj7Var != null || !z) {
            return rj7Var;
        }
        rj7 rj7Var2 = new rj7();
        t25Var.E(j, 0L, j2, rj7Var2);
        return rj7Var2;
    }

    public final void B(long j, xjf xjfVar) {
        nle nleVar = new nle();
        nleVar.peer = ((rd7) this.b).n1(j);
        ((ConnectionsManager) this.c).sendRequest(nleVar, new nh1(xjfVar, (byte) 0));
    }

    @Override // q05
    public final EGLSurface C(EGLContext eGLContext, EGLDisplay eGLDisplay) {
        return kng.i(eGLContext, eGLDisplay);
    }

    @Override // mi9
    public final void D() {
        si9 si9Var = ((k72) this.c).O;
        if (si9Var != null) {
            si9Var.e(false, true);
            int i = si9Var.f0;
            si9Var.g(i != 2 ? i : 0, true);
        }
    }

    @Override // q05
    public final void E(EGLDisplay eGLDisplay) {
        ArrayList arrayList = (ArrayList) this.c;
        for (int i = 0; i < arrayList.size(); i++) {
            kng.k((EGLContext) arrayList.get(i), eGLDisplay);
        }
        EGL14.eglReleaseThread();
        kng.c("Error releasing thread");
        EGL14.eglTerminate(eGLDisplay);
        kng.c("Error terminating display");
    }

    public final void F(i9 i9Var) {
        m7g m7gVar = (m7g) this.b;
        ((ActionMode.Callback) m7gVar.b).onDestroyActionMode(m7gVar.E(i9Var));
        pq pqVar = (pq) this.c;
        if (pqVar.I != null) {
            pqVar.f.getDecorView().removeCallbacks(pqVar.J);
        }
        if (pqVar.H != null) {
            wrf wrfVar = pqVar.K;
            if (wrfVar != null) {
                wrfVar.b();
            }
            wrf a = eqf.a(pqVar.H);
            a.a(0.0f);
            pqVar.K = a;
            a.d(new fq(this, (byte) 2));
        }
        pqVar.y = null;
        ViewGroup viewGroup = pqVar.N;
        WeakHashMap weakHashMap = eqf.a;
        upf.c(viewGroup);
        pqVar.x();
    }

    @Override // mi9
    public final uv5 G(View view) {
        k72 k72Var = (k72) this.c;
        uv5 uv5Var = new uv5(k72Var, (ave) this.b, view, false, false, true);
        k72Var.W = uv5Var;
        return uv5Var;
    }

    public final void K(long j, File file) {
        synchronized (((p40) this.c).c) {
            ((p40) this.c).d.put(Long.valueOf(j), file);
        }
    }

    @Override // mi9
    public final void L() {
        k72 k72Var = (k72) this.c;
        k72Var.v0();
        k72Var.w0();
    }

    public final void M(long j, File file) {
        synchronized (((p40) this.c).c) {
            ((p40) this.c).d.put(Long.valueOf(j), file);
        }
        ((p40) this.c).a.post(new o40(this, j, (ya3) this.b, file, (byte) 1));
    }

    public final boolean N(i9 i9Var, f37 f37Var) {
        ViewGroup viewGroup = ((pq) this.c).N;
        WeakHashMap weakHashMap = eqf.a;
        upf.c(viewGroup);
        m7g m7gVar = (m7g) this.b;
        ActionMode.Callback callback = (ActionMode.Callback) m7gVar.b;
        idb E = m7gVar.E(i9Var);
        cka ckaVar = (cka) m7gVar.e;
        Menu menu = (Menu) ckaVar.get(f37Var);
        if (menu == null) {
            menu = new d47((Context) m7gVar.c, f37Var);
            ckaVar.put(f37Var, menu);
        }
        return callback.onPrepareActionMode(E, menu);
    }

    @Override // qo2
    public final void O(long j) {
        ((e) this.b).presentFragment(ku1.ra(j));
        ((jo2) this.c).dismiss();
    }

    public final void P(lo4 lo4Var) {
        qk0 qk0Var = (qk0) this.c;
        abb abbVar = (abb) this.b;
        int i = lo4Var.b;
        if (i == 0) {
            qk0Var.execute(new azg((Object) abbVar, (Object) lo4Var.a, (byte) 3));
        } else {
            qk0Var.execute(new yw(abbVar, i));
        }
    }

    public final Task Q(Intent intent) {
        String stringExtra = intent.getStringExtra("gcm.rawData64");
        if (stringExtra != null) {
            intent.putExtra("rawData", Base64.decode(stringExtra, 0));
            intent.removeExtra("gcm.rawData64");
        }
        Context context = (Context) this.b;
        mc mcVar = (mc) this.c;
        boolean z = x6i.a() && context.getApplicationInfo().targetSdkVersion >= 26;
        boolean z2 = (intent.getFlags() & TLObject.FLAG_28) != 0;
        return (!z || z2) ? Tasks.call(mcVar, new q63(context, intent, (byte) 3)).continueWithTask(mcVar, new mi((Object) context, (Object) intent, z2, (byte) 7)) : g(context, intent, z2);
    }

    public final void R(ky6 ky6Var, Handler handler) {
        ny6 ny6Var = (ny6) this.b;
        synchronized (ny6Var.d) {
            ny6Var.l = ky6Var;
            ny6Var.a.setCallback((jy6) ky6Var.e, handler);
            ky6Var.d0(ny6Var, handler);
        }
    }

    public final void S(zu6 zu6Var) {
        ny6 ny6Var = (ny6) this.b;
        ny6Var.i = zu6Var;
        MediaSession mediaSession = ny6Var.a;
        Bundle bundle = zu6Var.a;
        MediaMetadata mediaMetadata = zu6Var.b;
        if (mediaMetadata == null) {
            MediaMetadata.Builder builder = new MediaMetadata.Builder();
            try {
                for (String str : bundle.keySet()) {
                    Integer num = (Integer) zu6.c.get(str);
                    if (num == null) {
                        num = -1;
                    }
                    int intValue = num.intValue();
                    if (intValue == 0) {
                        builder.putLong(str, bundle.getLong(str));
                    } else if (intValue == 1) {
                        builder.putText(str, bundle.getCharSequence(str));
                    } else if (intValue == 2) {
                        builder.putBitmap(str, (Bitmap) bundle.getParcelable(str));
                    } else if (intValue != 3) {
                        Object obj = bundle.get(str);
                        if (obj == null || (obj instanceof CharSequence)) {
                            builder.putText(str, (CharSequence) obj);
                        } else if (obj instanceof Long) {
                            builder.putLong(str, ((Long) obj).longValue());
                        }
                    } else {
                        builder.putRating(str, (Rating) bundle.getParcelable(str));
                    }
                }
            } catch (RuntimeException e2) {
                dog.h("MediaMetadata", "Failed to convert MediaMetadataCompat to MediaMetadata", e2);
            }
            mediaMetadata = builder.build();
            zu6Var.b = mediaMetadata;
        }
        mediaSession.setMetadata(mediaMetadata);
    }

    public final void T(hi8 hi8Var) {
        RemoteCallbackList remoteCallbackList;
        ny6 ny6Var = (ny6) this.b;
        ny6Var.g = hi8Var;
        synchronized (ny6Var.d) {
            int beginBroadcast = ny6Var.f.beginBroadcast() - 1;
            while (true) {
                remoteCallbackList = ny6Var.f;
                if (beginBroadcast < 0) {
                    break;
                }
                try {
                    ((ul5) remoteCallbackList.getBroadcastItem(beginBroadcast)).j(hi8Var);
                } catch (RemoteException | SecurityException e2) {
                    dog.e("MediaSessionCompat", "Dead object in setPlaybackState.", e2);
                }
                beginBroadcast--;
            }
            remoteCallbackList.finishBroadcast();
        }
        MediaSession mediaSession = ny6Var.a;
        PlaybackState playbackState = hi8Var.x;
        if (playbackState == null) {
            PlaybackState.Builder builder = new PlaybackState.Builder();
            builder.setState(hi8Var.a, hi8Var.b, hi8Var.d, hi8Var.n);
            builder.setBufferedPosition(hi8Var.c);
            builder.setActions(hi8Var.e);
            builder.setErrorMessage(hi8Var.h);
            for (gi8 gi8Var : hi8Var.r) {
                gi8Var.getClass();
                PlaybackState.CustomAction.Builder builder2 = new PlaybackState.CustomAction.Builder(gi8Var.a, gi8Var.b, gi8Var.c);
                builder2.setExtras(gi8Var.d);
                PlaybackState.CustomAction build = builder2.build();
                if (build != null) {
                    builder.addCustomAction(build);
                }
            }
            builder.setActiveQueueItemId(hi8Var.s);
            builder.setExtras(hi8Var.w);
            playbackState = builder.build();
            hi8Var.x = playbackState;
        }
        mediaSession.setPlaybackState(playbackState);
    }

    public final void U(ArrayList arrayList) {
        int i = 0;
        if (arrayList != null) {
            HashSet hashSet = new HashSet();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                long j = ((vy6) obj).b;
                if (hashSet.contains(Long.valueOf(j))) {
                    dog.e("MediaSessionCompat", tm6.o(j, "Found duplicate queue id: "), new IllegalArgumentException("id of each queue item should be unique"));
                }
                hashSet.add(Long.valueOf(j));
            }
        }
        ny6 ny6Var = (ny6) this.b;
        MediaSession mediaSession = ny6Var.a;
        ny6Var.h = arrayList;
        if (arrayList == null) {
            mediaSession.setQueue(null);
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            vy6 vy6Var = (vy6) obj2;
            MediaSession.QueueItem queueItem = vy6Var.c;
            if (queueItem == null) {
                MediaSession.QueueItem queueItem2 = new MediaSession.QueueItem(vy6Var.a.a(), vy6Var.b);
                vy6Var.c = queueItem2;
                queueItem = queueItem2;
            }
            arrayList2.add(queueItem);
        }
        mediaSession.setQueue(arrayList2);
    }

    public final p8f V(int i) {
        int i2 = 0;
        while (true) {
            int[] iArr = (int[]) this.b;
            if (i2 >= iArr.length) {
                dog.d("BaseMediaChunkOutput", "Unmatched track of type: " + i);
                return new gp3();
            }
            if (i == iArr[i2]) {
                return ((qs9[]) this.c)[i2];
            }
            i2++;
        }
    }

    public final void W(long j, usd usdVar, xjf xjfVar) {
        ph1 ph1Var = new ph1();
        rd7 rd7Var = (rd7) this.b;
        rd7Var.C1(j);
        ph1Var.j = j;
        ph1Var.k = rd7Var.O0(Long.valueOf(-j));
        ec7 ec7Var = new ec7(ph1Var, usdVar, xjfVar, (byte) 8);
        x0 x0Var = new x0(ph1Var, xjfVar, (byte) 15);
        ConnectionsManager.getInstance(yhf.w0).sendRequest(new j9e((byte) 7), new to0((xjf) x0Var, rd7.w1(yhf.w0), (xjf) ec7Var, (byte) 1));
    }

    @Override // qo2
    public final void X() {
        jo2 jo2Var = (jo2) this.c;
        jo2Var.u1.d.j3.O(true);
        jo2Var.t1.d.j3.O(true);
    }

    public final void Y() {
        boolean f2;
        Set set = (Set) this.b;
        for (BasePendingResult basePendingResult : (BasePendingResult[]) set.toArray(new BasePendingResult[0])) {
            basePendingResult.g.set(null);
            synchronized (basePendingResult.a) {
                if (((i35) basePendingResult.c.get()) == null || !basePendingResult.m) {
                    basePendingResult.c();
                }
                f2 = basePendingResult.f();
            }
            if (f2) {
                set.remove(basePendingResult);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023 A[RETURN] */
    @Override // mi9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(float f2) {
        boolean z;
        si9 si9Var = ((k72) this.c).O;
        if (si9Var != null) {
            FrameLayout frameLayout = si9Var.L;
            if (frameLayout != null) {
                frameLayout.getLocationOnScreen(new int[2]);
                if (f2 >= r3[1]) {
                    z = true;
                    si9Var.e(z, true);
                    if (!z) {
                        return true;
                    }
                }
            }
            z = false;
            si9Var.e(z, true);
            if (!z) {
            }
        }
        return false;
    }

    @Override // mi9
    public final void b(wl9 wl9Var, String str) {
        k72 k72Var = (k72) this.c;
        s4f s4fVar = k72Var.P;
        if (s4fVar == null) {
            ave aveVar = (ave) this.b;
            s4fVar = new s4f(new i72((Object) this, (Object) aveVar, (byte) 0), aveVar);
            k72Var.P = s4fVar;
        }
        s4fVar.k(wl9Var, str);
    }

    @Override // qo2
    public final void close() {
        ((jo2) this.c).m1.E(0);
    }

    @Override // te5
    public final void d(ue5 ue5Var, final long j) {
        final byte b = 0;
        final byte b2 = 1;
        final e[] eVarArr = {ue5Var, null};
        final byte b3 = 0;
        xjf xjfVar = new xjf(this) { // from class: cj3
            public final /* synthetic */ xy6 b;

            {
                this.b = this;
            }

            @Override // xjf
            public final void a(Object obj) {
                byte b4 = b3;
                e[] eVarArr2 = eVarArr;
                long j2 = j;
                xy6 xy6Var = this.b;
                Runnable runnable = (Runnable) obj;
                switch (b4) {
                    case 0:
                        dk3 dk3Var = (dk3) xy6Var.c;
                        Boolean bool = dk3Var.K.has_username;
                        if (bool != null && bool.booleanValue()) {
                            Bundle bundle = new Bundle();
                            bundle.putInt("step", 1);
                            bundle.putLong("chat_id", j2);
                            bundle.putBoolean("forcePublic", dk3Var.K.has_username.booleanValue());
                            xi1 xi1Var = new xi1(bundle);
                            xi1Var.x0 = new i82(runnable, (byte) 18);
                            dk3Var.presentFragment(xi1Var);
                            eVarArr2[1] = xi1Var;
                            break;
                        } else {
                            runnable.run();
                            break;
                        }
                    default:
                        dk3 dk3Var2 = (dk3) xy6Var.c;
                        dk3Var2.w5(dk3Var2.getMessagesController().O0(Long.valueOf(j2)), runnable, new fe3(xy6Var, eVarArr2, (byte) 6));
                        break;
                }
            }
        };
        final byte b4 = 1;
        xjf xjfVar2 = new xjf(this) { // from class: cj3
            public final /* synthetic */ xy6 b;

            {
                this.b = this;
            }

            @Override // xjf
            public final void a(Object obj) {
                byte b42 = b4;
                e[] eVarArr2 = eVarArr;
                long j2 = j;
                xy6 xy6Var = this.b;
                Runnable runnable = (Runnable) obj;
                switch (b42) {
                    case 0:
                        dk3 dk3Var = (dk3) xy6Var.c;
                        Boolean bool = dk3Var.K.has_username;
                        if (bool != null && bool.booleanValue()) {
                            Bundle bundle = new Bundle();
                            bundle.putInt("step", 1);
                            bundle.putLong("chat_id", j2);
                            bundle.putBoolean("forcePublic", dk3Var.K.has_username.booleanValue());
                            xi1 xi1Var = new xi1(bundle);
                            xi1Var.x0 = new i82(runnable, (byte) 18);
                            dk3Var.presentFragment(xi1Var);
                            eVarArr2[1] = xi1Var;
                            break;
                        } else {
                            runnable.run();
                            break;
                        }
                    default:
                        dk3 dk3Var2 = (dk3) xy6Var.c;
                        dk3Var2.w5(dk3Var2.getMessagesController().O0(Long.valueOf(j2)), runnable, new fe3(xy6Var, eVarArr2, (byte) 6));
                        break;
                }
            }
        };
        bf bfVar = (bf) this.b;
        Utilities.v(0, xjfVar, xjfVar2, new rbf((Object) this, (Object) bfVar, j, (byte) 2), new xjf(this) { // from class: dj3
            public final /* synthetic */ xy6 b;

            {
                this.b = this;
            }

            @Override // xjf
            public final void a(Object obj) {
                byte b5 = b;
                xy6 xy6Var = this.b;
                switch (b5) {
                    case 0:
                        Runnable runnable = (Runnable) obj;
                        dk3 dk3Var = (dk3) xy6Var.c;
                        if (dk3Var.K.bot_admin_rights == null) {
                            runnable.run();
                            break;
                        } else {
                            w8d b22 = dk3Var.getMessagesController().b2(Long.valueOf(dk3Var.L));
                            dk3Var.getMessagesController().i5(j, b22, dk3Var.K.bot_admin_rights, null, false, dk3Var, !r2.bot_participant, true, null, runnable, new gg(runnable, (byte) 14));
                            break;
                        }
                    default:
                        Runnable runnable2 = (Runnable) obj;
                        dk3 dk3Var2 = (dk3) xy6Var.c;
                        if (dk3Var2.K.user_admin_rights == null) {
                            runnable2.run();
                            break;
                        } else {
                            rd7 messagesController = dk3Var2.getMessagesController();
                            long j2 = j;
                            dk3Var2.getMessagesController().i5(j2, yhf.h(dk3Var2.getAccountInstance().a).f(), hd2.x0(messagesController.O0(Long.valueOf(j2)).admin_rights, dk3Var2.K.user_admin_rights), null, false, dk3Var2, false, true, null, runnable2, new gg(runnable2, (byte) 13));
                            break;
                        }
                }
            }
        }, new xjf(this) { // from class: dj3
            public final /* synthetic */ xy6 b;

            {
                this.b = this;
            }

            @Override // xjf
            public final void a(Object obj) {
                byte b5 = b2;
                xy6 xy6Var = this.b;
                switch (b5) {
                    case 0:
                        Runnable runnable = (Runnable) obj;
                        dk3 dk3Var = (dk3) xy6Var.c;
                        if (dk3Var.K.bot_admin_rights == null) {
                            runnable.run();
                            break;
                        } else {
                            w8d b22 = dk3Var.getMessagesController().b2(Long.valueOf(dk3Var.L));
                            dk3Var.getMessagesController().i5(j, b22, dk3Var.K.bot_admin_rights, null, false, dk3Var, !r2.bot_participant, true, null, runnable, new gg(runnable, (byte) 14));
                            break;
                        }
                    default:
                        Runnable runnable2 = (Runnable) obj;
                        dk3 dk3Var2 = (dk3) xy6Var.c;
                        if (dk3Var2.K.user_admin_rights == null) {
                            runnable2.run();
                            break;
                        } else {
                            rd7 messagesController = dk3Var2.getMessagesController();
                            long j2 = j;
                            dk3Var2.getMessagesController().i5(j2, yhf.h(dk3Var2.getAccountInstance().a).f(), hd2.x0(messagesController.O0(Long.valueOf(j2)).admin_rights, dk3Var2.K.user_admin_rights), null, false, dk3Var2, false, true, null, runnable2, new gg(runnable2, (byte) 13));
                            break;
                        }
                }
            }
        }, new tbf((Object) this, (Object) bfVar, j, (Object) eVarArr, (byte) 3));
    }

    @Override // v80
    public final void dismiss() {
        switch (this.a) {
            case 17:
                o8 o8Var = ((o8[]) this.b)[0];
                if (o8Var != null) {
                    o8Var.dismiss();
                    break;
                }
                break;
            default:
                ((vf3) this.c).dismiss();
                break;
        }
    }

    @Override // ft1
    public final void e(boolean z, boolean z2) {
        t21 t21Var;
        int i;
        ku1 ku1Var = (ku1) this.b;
        ku1 ku1Var2 = (ku1) this.c;
        if (!z) {
            n57 n57Var = (n57) ku1Var2.c5.get(Integer.valueOf(ku1Var2.e5));
            if (n57Var == null) {
                n57Var = (n57) ku1Var2.L6[0].get(ku1Var2.e5);
            }
            ku1Var2.bd(n57Var);
            return;
        }
        ArrayList arrayList = new ArrayList(ku1Var2.a5);
        ArrayList arrayList2 = new ArrayList(ku1Var2.c5.values());
        w31 w31Var = null;
        if (z2) {
            i = ((e) ku1Var2).currentAccount;
            SharedPreferences sharedPreferences = rd7.w1(i).c4;
            if (ku1Var2.a5.isEmpty()) {
                sharedPreferences.edit().remove("pin_" + ku1Var2.q6).commit();
            } else {
                sharedPreferences.edit().putInt("pin_" + ku1Var2.q6, ((Integer) ku1Var2.a5.get(0)).intValue()).commit();
            }
            ku1Var2.Bd(0, true);
        } else {
            ku1Var2.getNotificationCenter().k(jq7.v0, Long.valueOf(ku1Var2.q6), arrayList, Boolean.FALSE, null, null, 0, 0, Boolean.TRUE);
        }
        w31 w31Var2 = ku1Var2.T3;
        if (w31Var2 != null) {
            w31Var2.b();
        }
        ku1Var2.U3 = true;
        int i2 = ku1Var2.V3 + 1;
        ku1Var2.V3 = i2;
        int l7 = ku1Var2.B4 ? ku1Var.l7() : ku1Var2.l7();
        if (!ku1Var2.B4) {
            ku1Var = ku1Var2;
        }
        ArrayList arrayList3 = new ArrayList(ku1Var.a5);
        t4a t4aVar = new t4a(this, z2, arrayList, arrayList2, l7, i2);
        ms1 ms1Var = new ms1(this, z2, arrayList3, i2);
        iu1 iu1Var = ku1Var2.Na;
        if (ku1Var2.getParentActivity() == null) {
            ms1Var.run();
        } else {
            if (z2) {
                t31 t31Var = new t31(ku1Var2.getParentActivity(), iu1Var);
                t31Var.g(R.raw.ic_unpin, 28, 28, "Pin", "Line");
                t31Var.b.setText(md6.M0(2131746755, null));
                t31Var.c.setText(md6.M0(2131746754, null));
                t21Var = t31Var;
            } else {
                e31 e31Var = new e31(ku1Var2.getParentActivity(), iu1Var);
                e31Var.g(R.raw.ic_unpin, 28, 28, "Pin", "Line");
                e31Var.b.setText(md6.G(l7, "MessagesUnpinned", new Object[0]));
                t21Var = e31Var;
            }
            u31 u31Var = new u31(iu1Var, ku1Var2.getParentActivity(), true);
            u31Var.b = t4aVar;
            u31Var.c = ms1Var;
            t21Var.setButton(u31Var);
            w31Var = w31.g(ku1Var2, t21Var, 5000);
        }
        ku1Var2.T3 = w31Var;
    }

    @Override // mi9
    public final void f(yq yqVar, View view) {
        k72 k72Var = (k72) this.c;
        uv5 uv5Var = new uv5(k72Var, (ave) this.b, view, false, false, true);
        uv5Var.h0 = true;
        k72Var.W = k8i.c(uv5Var, k72Var.d.n1, k72Var.getContext(), (ave) this.b, yqVar, true);
    }

    @Override // ft1
    public final void h(String str) {
        ((ku1) this.c).Da(str, false);
    }

    @Override // mi9
    public final void i(int i) {
        ((k72) this.c).l0(74, i);
    }

    @Override // mi9
    public final void j(u76 u76Var, View view) {
        k72 k72Var = (k72) this.c;
        uv5 uv5Var = new uv5(k72Var, (ave) this.b, view, false, false, true);
        uv5Var.h0 = true;
        e eVar = k72Var.d.n1;
        k72Var.getContext();
        k72Var.W = k8i.b(uv5Var, eVar, u76Var, true);
    }

    @Override // q05
    public final EGLContext k(EGLDisplay eGLDisplay, int i, int[] iArr) {
        EGLContext h = kng.h((EGLContext) this.b, eGLDisplay, i, iArr);
        ((ArrayList) this.c).add(h);
        return h;
    }

    @Override // mi9
    public final void l() {
        k72 k72Var = (k72) this.c;
        ni9 ni9Var = k72Var.N;
        si9 si9Var = k72Var.O;
        if (si9Var != null) {
            di9 di9Var = ni9Var.y3;
            int i = (di9Var != null && di9Var.w() && ni9Var.N4()) ? 1 : 0;
            if (si9Var.e0 == 2) {
                si9Var.f0 = i;
            } else {
                si9Var.g(i, true);
            }
            if (i != 0) {
                k72Var.u0();
            }
        }
        k72Var.x0();
    }

    @Override // q05
    public final EGLSurface n(EGLDisplay eGLDisplay, Object obj, int i, boolean z) {
        int[] iArr;
        int[] iArr2 = kng.e;
        if (i == 3 || i == 10) {
            iArr = kng.a;
        } else {
            if (i != 7 && i != 6) {
                ld6.l(dja.j(i, "Unsupported color transfer: "));
                return null;
            }
            iArr = kng.b;
            if (!z) {
                if (i == 6) {
                    if (!kng.s()) {
                        throw new z05("BT.2020 PQ OpenGL output isn't supported.");
                    }
                    iArr2 = kng.c;
                } else {
                    if (!kng.t("EGL_EXT_gl_colorspace_bt2020_hlg")) {
                        throw new z05("BT.2020 HLG OpenGL output isn't supported.");
                    }
                    iArr2 = kng.d;
                }
            }
        }
        EGLSurface eglCreateWindowSurface = EGL14.eglCreateWindowSurface(eGLDisplay, kng.q(eGLDisplay, iArr), obj, iArr2, 0);
        kng.c("Error creating a new EGL surface");
        return eglCreateWindowSurface;
    }

    @Override // ft1
    public final void o(int i) {
        ((ku1) this.c).m(i, 0, true, 0, true, 0);
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onComplete(Object obj) {
        switch (this.a) {
            case 18:
                ArrayList d2 = ((le2) this.b).d(7);
                be2 be2Var = (be2) this.c;
                jq7.f(be2Var.a).d(new x92(this, d2, (byte) 9));
                be2Var.T1 = false;
                break;
            default:
                ql1 ql1Var = (ql1) this.c;
                for (oz3 oz3Var : (List) obj) {
                    if (((kwe) this.b).equals(oz3Var.c)) {
                        oz3Var.l();
                        ql1Var.onComplete(oz3Var);
                        break;
                    }
                }
                ql1Var.onComplete(null);
                break;
        }
    }

    @Override // mi9
    public final void onContentChanged() {
        k72 k72Var = (k72) this.c;
        si9 si9Var = k72Var.O;
        if (si9Var != null) {
            si9Var.setSendLoading(k72Var.N.r3());
        }
        k72Var.s0(true);
        k72Var.w0();
        d72 d72Var = k72Var.p0;
        pm.r(d72Var);
        pm.i3(d72Var, 1000L);
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(bvb bvbVar) {
        switch (this.a) {
            case 18:
                Toast.makeText(((be2) this.c).getContext(), bvbVar.text, 0).show();
                break;
            default:
                ((ql1) this.c).onComplete(null);
                break;
        }
    }

    @Override // mi9
    public final void p() {
        si9 si9Var = ((k72) this.c).O;
        if (si9Var != null) {
            int i = si9Var.e0;
            if (i == 2) {
                i = 0;
            }
            si9Var.f0 = i;
            si9Var.e(false, false);
            si9Var.g(2, true);
        }
    }

    @Override // mi9
    public final void q(kg9 kg9Var, boolean z) {
        ((k72) this.c).d.A0(kg9Var, z);
    }

    @Override // n81
    public final void r(u71 u71Var, e81 e81Var, boolean z) {
        vf3 vf3Var = (vf3) this.c;
        uf3 uf3Var = vf3Var.R1;
        if (e81Var != null) {
            ((f81) this.b).i(e81Var);
            vf3Var.Y1.e();
            f81 f81Var = vf3Var.a2;
            o65[] o65VarArr = vf3Var.V1;
            gg2[] gg2VarArr = vf3Var.W1;
            gg2 gg2Var = gg2VarArr[0];
            if (gg2Var != null) {
                o65 o65Var = o65VarArr[0];
                boolean z2 = f81Var.m;
                o65Var.b = z2;
                gg2Var.c(z2, true);
            }
            gg2 gg2Var2 = gg2VarArr[1];
            if (gg2Var2 != null) {
                o65 o65Var2 = o65VarArr[1];
                boolean z3 = f81Var.n;
                o65Var2.b = z3;
                gg2Var2.c(z3, true);
            }
            gg2 gg2Var3 = gg2VarArr[2];
            if (gg2Var3 != null) {
                o65 o65Var3 = o65VarArr[2];
                boolean z4 = f81Var.o;
                o65Var3.b = z4;
                gg2Var3.c(z4, true);
            }
            gg2 gg2Var4 = gg2VarArr[3];
            if (gg2Var4 != null) {
                o65 o65Var4 = o65VarArr[3];
                boolean z5 = f81Var.p;
                o65Var4.b = z5;
                gg2Var4.c(z5, true);
            }
            gg2 gg2Var5 = gg2VarArr[4];
            if (gg2Var5 != null) {
                o65 o65Var5 = o65VarArr[4];
                boolean z6 = f81Var.q;
                o65Var5.b = z6;
                gg2Var5.c(z6, true);
            }
            vf3Var.U1.a(uf3Var.d(), true);
            uf3Var.c(true);
        }
    }

    @Override // mi9
    public final void s() {
        k72 k72Var = (k72) this.c;
        if (k72Var.getCurrentItemTop() != k72Var.a0) {
            k72Var.d.q1(k72Var, 0);
        }
        k72Var.y0();
        k72Var.t0();
    }

    @Override // v80
    public final void t(int i, int i2) {
        ku1 ku1Var = ((x72) this.c).K;
        if (ku1Var != null) {
            ku1Var.getMessagesController().a5(i, ku1Var.a());
            nlb nlbVar = ku1Var.y8;
            x8d x8dVar = ku1Var.z8;
            if (x8dVar == null && nlbVar == null) {
                return;
            }
            ku1Var.o6();
            UndoView undoView = ku1Var.R3;
            if (undoView != null) {
                undoView.k(ku1Var.a(), i2, ku1Var.l(), Integer.valueOf(x8dVar != null ? x8dVar.ttl_period : nlbVar.ttl_period), null, null);
            }
        }
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public final Task then(Object obj) {
        Boolean bool = (Boolean) obj;
        fy2 fy2Var = (fy2) this.c;
        if (bool.booleanValue()) {
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Sending cached crash reports...", null);
            }
            boolean booleanValue = bool.booleanValue();
            x53 x53Var = fy2Var.b;
            if (booleanValue) {
                x53Var.h.trySetResult(null);
                return ((Task) this.b).onSuccessTask((pz2) fy2Var.e.b, new pk6(this, (byte) 24));
            }
            fce.b("An invalid data collection token was used.");
            return null;
        }
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", "Deleting cached crash reports...", null);
        }
        ee4 ee4Var = fy2Var.g;
        Iterator it = ee4.e(((File) ee4Var.c).listFiles(fy2.r)).iterator();
        while (it.hasNext()) {
            ((File) it.next()).delete();
        }
        ee4 ee4Var2 = fy2Var.m.b.b;
        nz2.b(ee4.e(((File) ee4Var2.e).listFiles()));
        nz2.b(ee4.e(((File) ee4Var2.f).listFiles()));
        nz2.b(ee4.e(((File) ee4Var2.h).listFiles()));
        fy2Var.q.trySetResult(null);
        return Tasks.forResult(null);
    }

    public final String toString() {
        switch (this.a) {
            case 8:
                try {
                    gl0 gl0Var = (gl0) this.c;
                    if (gl0Var == null) {
                        gl0Var = ((yy6) this.b).H();
                        this.c = gl0Var;
                    }
                    return gl0Var.toString();
                } catch (rp7 unused) {
                    return "";
                }
            default:
                return super.toString();
        }
    }

    public final void u(int i, int i2, CharSequence charSequence) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        String str;
        int i9 = i2 + 1;
        boolean z = i9 >= charSequence.length();
        int[] iArr = {1, 2};
        int i10 = 0;
        int i11 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        int i12 = 5;
        for (int i13 = 1; i10 <= i13; i13 = 1) {
            if (m(iArr[i10], i2, charSequence)) {
                int i14 = iArr[i10];
                if (i != i14) {
                    i5 = i9;
                    if (i14 == i13) {
                        i6 = 4;
                        str = "A";
                    } else if (i14 == 2) {
                        i6 = 4;
                        str = "B";
                    } else if (i14 != 3) {
                        i6 = 4;
                        if (i14 != 4) {
                            throw null;
                        }
                        str = "NONE";
                    } else {
                        i6 = 4;
                        str = "C";
                    }
                    if (str.equals("A")) {
                        i8 = 1;
                    } else if (str.equals("B")) {
                        i8 = 2;
                    } else if (str.equals("C")) {
                        i8 = 3;
                    } else if (str.equals("SHIFT")) {
                        i8 = i6;
                    } else if (str.equals("NONE")) {
                        i8 = 5;
                    } else {
                        ld6.l("No enum constant com.google.zxing.oned.Code128Writer.MinimalEncoder.Latch.".concat(str));
                        i8 = 0;
                    }
                    i7 = 2;
                } else {
                    i5 = i9;
                    i6 = 4;
                    i7 = 1;
                    i8 = 5;
                }
                if (!z) {
                    i7 += ((int[][]) this.b)[qm8.F(iArr[i10])][i5];
                }
                if (i7 < i11) {
                    i11 = i7;
                    i12 = i8;
                }
                if (i == iArr[(i10 + 1) % 2]) {
                    int i15 = !z ? ((int[][]) this.b)[qm8.F(i)][i5] + 2 : 2;
                    if (i15 < i11) {
                        i11 = i15;
                        i12 = i6;
                    }
                }
            } else {
                i5 = i9;
            }
            i10++;
            i9 = i5;
        }
        if (m(3, i2, charSequence)) {
            if (i != 3) {
                i4 = 3;
                i3 = 2;
            } else {
                i3 = 1;
                i4 = 5;
            }
            int i16 = i2 + (charSequence.charAt(i2) == 241 ? 1 : 2);
            if (i16 < charSequence.length()) {
                i3 += ((int[][]) this.b)[2][i16];
            }
            if (i3 < i11) {
                i11 = i3;
                i12 = i4;
            }
        }
        if (i11 == Integer.MAX_VALUE) {
            ig7.h(charSequence.charAt(i2), "Bad character in input: ASCII value=");
        } else {
            ((int[][]) this.b)[qm8.F(i)][i2] = i11;
            ((int[][]) this.c)[qm8.F(i)][i2] = i12;
        }
    }

    @Override // q05
    public final x05 v(int i, int i2, int i3) {
        int[] iArr = new int[1];
        GLES20.glGenFramebuffers(1, iArr, 0);
        kng.d();
        GLES20.glBindFramebuffer(36160, iArr[0]);
        kng.d();
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, i, 0);
        kng.d();
        return new x05(i, iArr[0], i2, i3);
    }

    public final void w(a93 a93Var) {
        synchronized (a93Var) {
        }
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new g50(this, a93Var, (byte) 0));
        }
    }

    public final void x() {
        k42 k42Var = (k42) this.c;
        if (k42Var.Y0 == this.b) {
            k42Var.Y0 = null;
            k42Var.X0 = false;
        }
    }

    @Override // mi9
    public final void y(em0 em0Var) {
        k72 k72Var = (k72) this.c;
        f12 f12Var = k72Var.d;
        e eVar = f12Var.n1;
        if (eVar == null || em0Var == null || !(em0Var.b instanceof wjc) || !pm.L1(eVar)) {
            return;
        }
        f12 f12Var2 = new f12(k72Var.getContext(), f12Var.n1, false, false, false, null);
        f12Var2.g3 = new cj2((byte) 16);
        f12Var2.T0 = true;
        f12Var2.E2.setVisibility(8);
        f12Var2.y4 = new eg((Object) k72Var, (Object) em0Var, (Object) f12Var2, (byte) 26);
        f12Var2.v0();
        f12Var2.show();
    }

    @Override // mi9
    public final void z(int i) {
        k72 k72Var = (k72) this.c;
        k72Var.d.q1(k72Var, i);
        k72Var.y0();
        k72Var.t0();
    }

    @Override // v80
    public final void J() {
    }

    @Override // n81
    public final void M0() {
    }

    @Override // n81
    public final void clear() {
    }

    private final void H(Throwable th) {
    }

    private final void I(Throwable th) {
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(Throwable th) {
        byte b = this.a;
    }

    public /* synthetic */ xy6(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public /* synthetic */ xy6(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public xy6(byte b) {
        this.a = b;
        switch (b) {
            case 9:
                this.b = new t25((byte) 13);
                this.c = new SparseIntArray();
                break;
            case 27:
                this.b = EGL14.EGL_NO_CONTEXT;
                this.c = new ArrayList();
                break;
            default:
                this.b = DesugarCollections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap()));
                this.c = new agg(this);
                break;
        }
    }

    public xy6(int i) {
        this.a = (byte) 13;
        this.b = rd7.w1(i);
        this.c = ConnectionsManager.getInstance(i);
    }

    public xy6(yy6 yy6Var) {
        this.a = (byte) 8;
        this.b = yy6Var;
    }

    public xy6(Context context, byte b) {
        this.a = b;
        switch (b) {
            case 25:
                this.b = context.getApplicationContext();
                this.c = new o93((byte) 16);
                break;
            default:
                this.b = context;
                this.c = new mc((byte) 1);
                break;
        }
    }

    public xy6(n63 n63Var) {
        this.a = (byte) 24;
        n41 n41Var = new n41((byte) 0);
        n41Var.c = new cri((byte) 18);
        this.c = n41Var;
        this.b = n63Var;
    }

    public xy6(Handler handler, k50 k50Var) {
        this.a = (byte) 6;
        if (k50Var != null) {
            handler.getClass();
        } else {
            handler = null;
        }
        this.b = handler;
        this.c = k50Var;
    }

    public /* synthetic */ xy6(byte b, boolean z) {
        this.a = b;
    }
}
