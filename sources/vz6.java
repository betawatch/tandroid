// default package

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.media.MediaMetadata;
import android.media.Rating;
import android.media.session.MediaSession;
import android.media.session.PlaybackState;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.Editable;
import android.text.Selection;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.util.Base64;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import j$.util.DesugarCollections;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class vz6 implements l2a, wc2, op2, SuccessContinuation, ia9, qj5, i09, on4 {
    public static u7d e;
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public static final Object d = new Object();
    public static final Status f = new Status(8, "The connection to Google Play services was lost", null, null);

    public vz6(Context context, String str, ComponentName componentName, PendingIntent pendingIntent, Bundle bundle) {
        lz6 lz6Var;
        this.a = (byte) 0;
        ComponentName componentName2 = null;
        if (TextUtils.isEmpty(str)) {
            wd6.i("tag must not be null or empty");
            throw null;
        }
        if (componentName == null) {
            int i = t27.b;
            Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
            intent.setPackage(context.getPackageName());
            List<ResolveInfo> queryBroadcastReceivers = context.getPackageManager().queryBroadcastReceivers(intent, 0);
            if (queryBroadcastReceivers.size() == 1) {
                ActivityInfo activityInfo = queryBroadcastReceivers.get(0).activityInfo;
                componentName2 = new ComponentName(activityInfo.packageName, activityInfo.name);
            } else if (queryBroadcastReceivers.size() > 1) {
                xjd.f("MediaButtonReceiver", "More than one BroadcastReceiver that handles android.intent.action.MEDIA_BUTTON was found, returning null.");
            }
            componentName = componentName2;
            if (componentName == null) {
                xjd.e("MediaSessionCompat", "Couldn't find a unique registered media button receiver in the given context.");
            }
        }
        if (componentName != null && pendingIntent == null) {
            Intent intent2 = new Intent("android.intent.action.MEDIA_BUTTON");
            intent2.setComponent(componentName);
            pendingIntent = PendingIntent.getBroadcast(context, 0, intent2, Build.VERSION.SDK_INT >= 31 ? 33554432 : 0);
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 37) {
            lz6Var = new qz6(context, str, bundle);
            this.b = lz6Var;
        } else if (i2 >= 29) {
            lz6Var = new oz6(context, str, bundle);
            this.b = lz6Var;
        } else if (i2 >= 28) {
            lz6Var = new mz6(context, str, bundle);
            this.b = lz6Var;
        } else {
            lz6Var = new lz6(context, str, bundle);
            this.b = lz6Var;
        }
        Looper myLooper = Looper.myLooper();
        K(new fz6((byte) 0), new Handler(myLooper == null ? Looper.getMainLooper() : myLooper));
        lz6Var.a.setMediaButtonReceiver(pendingIntent);
        this.c = new bj4(context, this);
    }

    public static void b(ArrayList arrayList, int i, int[] iArr, int[] iArr2, int i2) {
        arrayList.add(d73.a[i]);
        if (i2 != 0) {
            iArr2[0] = iArr2[0] + 1;
        }
        iArr[0] = (i * iArr2[0]) + iArr[0];
    }

    public static Task d(Context context, Intent intent, boolean z) {
        u7d u7dVar;
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Binding to service");
        }
        synchronized (d) {
            u7dVar = e;
            if (u7dVar == null) {
                u7dVar = new u7d(context);
                e = u7dVar;
            }
        }
        if (!z) {
            return u7dVar.b(intent).continueWith(new ic((byte) 1), new js3((byte) 22));
        }
        if (nca.v().x(context)) {
            vmd.c(context, u7dVar, intent);
        } else {
            u7dVar.b(intent);
        }
        return Tasks.forResult(-1);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0056 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0055 A[ADDED_TO_REGION, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean f(int i, int i2, CharSequence charSequence) {
        char charAt;
        char charAt2 = charSequence.charAt(i2);
        int F = tn8.F(i);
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

    public static boolean p(Editable editable, KeyEvent keyEvent, boolean z) {
        wbc[] wbcVarArr;
        if (KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState())) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd && (wbcVarArr = (wbc[]) editable.getSpans(selectionStart, selectionEnd, wbc.class)) != null && wbcVarArr.length > 0) {
                for (wbc wbcVar : wbcVarArr) {
                    int spanStart = editable.getSpanStart(wbcVar);
                    int spanEnd = editable.getSpanEnd(wbcVar);
                    if (z) {
                        if (spanStart == selectionStart) {
                            editable.delete(spanStart, spanEnd);
                            return true;
                        }
                        if (selectionStart <= spanStart && selectionStart < spanEnd) {
                            editable.delete(spanStart, spanEnd);
                            return true;
                        }
                    } else {
                        if (spanEnd == selectionStart) {
                            editable.delete(spanStart, spanEnd);
                            return true;
                        }
                        if (selectionStart <= spanStart) {
                        }
                    }
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x003c, code lost:
    
        if (java.lang.Character.isHighSurrogate(r5) == false) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0075, code lost:
    
        if (java.lang.Character.isLowSurrogate(r5) == false) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0068, code lost:
    
        if (r11 != false) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0094, code lost:
    
        if (r10 != (-1)) goto L60;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean v(xx3 xx3Var, Editable editable, int i, int i2, boolean z) {
        int min;
        if (editable != null && i >= 0 && i2 >= 0) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd) {
                if (z) {
                    int max = Math.max(i, 0);
                    int length = editable.length();
                    if (selectionStart >= 0 && length >= selectionStart && max >= 0) {
                        loop0: while (true) {
                            boolean z2 = false;
                            while (true) {
                                if (max == 0) {
                                    break loop0;
                                }
                                selectionStart--;
                                if (selectionStart >= 0) {
                                    char charAt = editable.charAt(selectionStart);
                                    if (z2) {
                                        break;
                                    }
                                    if (!Character.isSurrogate(charAt)) {
                                        max--;
                                    } else {
                                        if (Character.isHighSurrogate(charAt)) {
                                            break loop0;
                                        }
                                        z2 = true;
                                    }
                                } else if (!z2) {
                                    selectionStart = 0;
                                }
                            }
                            max--;
                        }
                    }
                    selectionStart = -1;
                    int max2 = Math.max(i2, 0);
                    min = editable.length();
                    if (selectionEnd >= 0 && min >= selectionEnd && max2 >= 0) {
                        loop2: while (true) {
                            boolean z3 = false;
                            while (true) {
                                if (max2 == 0) {
                                    min = selectionEnd;
                                    break loop2;
                                }
                                if (selectionEnd < min) {
                                    char charAt2 = editable.charAt(selectionEnd);
                                    if (z3) {
                                        break;
                                    }
                                    if (!Character.isSurrogate(charAt2)) {
                                        max2--;
                                        selectionEnd++;
                                    } else {
                                        if (Character.isLowSurrogate(charAt2)) {
                                            break loop2;
                                        }
                                        selectionEnd++;
                                        z3 = true;
                                    }
                                }
                            }
                            max2--;
                            selectionEnd++;
                        }
                    }
                    min = -1;
                    if (selectionStart != -1) {
                    }
                } else {
                    selectionStart = Math.max(selectionStart - i, 0);
                    min = Math.min(selectionEnd + i2, editable.length());
                }
                wbc[] wbcVarArr = (wbc[]) editable.getSpans(selectionStart, min, wbc.class);
                if (wbcVarArr != null && wbcVarArr.length > 0) {
                    for (wbc wbcVar : wbcVarArr) {
                        int spanStart = editable.getSpanStart(wbcVar);
                        int spanEnd = editable.getSpanEnd(wbcVar);
                        selectionStart = Math.min(spanStart, selectionStart);
                        min = Math.max(spanEnd, min);
                    }
                    int max3 = Math.max(selectionStart, 0);
                    int min2 = Math.min(min, editable.length());
                    xx3Var.beginBatchEdit();
                    editable.delete(max3, min2);
                    xx3Var.endBatchEdit();
                    return true;
                }
            }
        }
        return false;
    }

    public final void C(long j, byte[] bArr) {
        u20 u20Var = (u20) this.c;
        if (u20Var.g) {
            u20Var.g = false;
            u20Var.b.h();
            return;
        }
        h30 h30Var = u20Var.b;
        h30Var.getClass();
        h30.q();
        f30 f30Var = h30Var.z;
        File file = (h30Var.G != 5 || f30Var == null) ? null : f30Var.b;
        aq6 aq6Var = (aq6) this.b;
        if (file == null) {
            IllegalStateException illegalStateException = new IllegalStateException("Preview file is unavailable");
            MediaController mediaController = aq6Var.a;
            ConcurrentHashMap concurrentHashMap = MediaController.W1;
            ed4.e("AudioRecorderV2 failed", illegalStateException);
            lq7.f(mediaController.i1).k(lq7.m2, Integer.valueOf(mediaController.h1));
            mediaController.u(false);
            return;
        }
        MediaController mediaController2 = aq6Var.a;
        mediaController2.k1 = file;
        mediaController2.l1 = j;
        mediaController2.K0(file, j, bArr);
        qu6.d0(mediaController2.i1).E1(mediaController2.n1, mediaController2.o1, lu6.a(mediaController2, file.getAbsolutePath(), mediaController2.K1));
        lq7.f(mediaController2.i1).k(lq7.o2, new Object[0]);
        lq7.f(mediaController2.i1).k(lq7.r2, Integer.valueOf(mediaController2.h1), mediaController2.g1, file.getAbsolutePath());
        mediaController2.b0(false);
        MediaController.l0(false);
    }

    public final void E(Exception exc, boolean z) {
        this.c = null;
        HashSet hashSet = (HashSet) this.b;
        sq5 q = sq5.q(hashSet);
        hashSet.clear();
        qq5 listIterator = q.listIterator(0);
        while (listIterator.hasNext()) {
            fb3 fb3Var = (fb3) listIterator.next();
            fb3Var.getClass();
            fb3Var.l(z ? 1 : 3, exc);
        }
    }

    public final void F(cp4 cp4Var) {
        zi0 zi0Var = (zi0) this.c;
        es8 es8Var = (es8) this.b;
        int i = cp4Var.b;
        if (i == 0) {
            zi0Var.execute(new avd(es8Var, cp4Var.a, (byte) 3));
        } else {
            zi0Var.execute(new sv(es8Var, i));
        }
    }

    public final void G(Object obj) {
        Runnable runnable = (Runnable) this.c;
        if (runnable == null || !obj.equals(this.b)) {
            return;
        }
        this.c = null;
        runnable.run();
    }

    @Override // op2
    public final void H(long j) {
        ((e) this.b).presentFragment(cv1.fa(j));
        ((hp2) this.c).dismiss();
    }

    public final Task I(Intent intent) {
        String stringExtra = intent.getStringExtra("gcm.rawData64");
        if (stringExtra != null) {
            intent.putExtra("rawData", Base64.decode(stringExtra, 0));
            intent.removeExtra("gcm.rawData64");
        }
        Context context = (Context) this.b;
        ic icVar = (ic) this.c;
        boolean z = m0f.a() && context.getApplicationInfo().targetSdkVersion >= 26;
        boolean z2 = (intent.getFlags() & TLObject.FLAG_28) != 0;
        return (!z || z2) ? Tasks.call(icVar, new u73(context, intent, (byte) 4)).continueWithTask(icVar, new bh((Object) context, (Object) intent, z2, (byte) 7)) : d(context, intent, z2);
    }

    public final void J(fb3 fb3Var) {
        ((HashSet) this.b).add(fb3Var);
        if (((fb3) this.c) != null) {
            return;
        }
        this.c = fb3Var;
        n64 d2 = fb3Var.b.d();
        fb3Var.z = d2;
        db3 db3Var = fb3Var.s;
        String str = egc.a;
        d2.getClass();
        db3Var.getClass();
        db3Var.obtainMessage(1, new eb3(rc6.h.getAndIncrement(), true, SystemClock.elapsedRealtime(), d2)).sendToTarget();
    }

    public final void K(iz6 iz6Var, Handler handler) {
        lz6 lz6Var = (lz6) this.b;
        synchronized (lz6Var.d) {
            lz6Var.l = iz6Var;
            lz6Var.a.setCallback((hz6) iz6Var.e, handler);
            iz6Var.d0(lz6Var, handler);
        }
    }

    public final void L(boolean z) {
        nz3 nz3Var = (nz3) ((uh2) ((al6) this.c).b).c;
        if (nz3Var.c != z) {
            if (nz3Var.b != null) {
                sx3 a = sx3.a();
                mz3 mz3Var = nz3Var.b;
                a.getClass();
                w0f.a(mz3Var, "initCallback cannot be null");
                ReentrantReadWriteLock reentrantReadWriteLock = a.a;
                reentrantReadWriteLock.writeLock().lock();
                try {
                    a.b.remove(mz3Var);
                } finally {
                    reentrantReadWriteLock.writeLock().unlock();
                }
            }
            nz3Var.c = z;
            if (z) {
                nz3.a(nz3Var.a, sx3.a().b());
            }
        }
    }

    public final void M(wv6 wv6Var) {
        lz6 lz6Var = (lz6) this.b;
        lz6Var.i = wv6Var;
        MediaSession mediaSession = lz6Var.a;
        Bundle bundle = wv6Var.a;
        MediaMetadata mediaMetadata = wv6Var.b;
        if (mediaMetadata == null) {
            MediaMetadata.Builder builder = new MediaMetadata.Builder();
            try {
                for (String str : bundle.keySet()) {
                    Integer num = (Integer) wv6.c.get(str);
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
                xjd.g("MediaMetadata", "Failed to convert MediaMetadataCompat to MediaMetadata", e2);
            }
            mediaMetadata = builder.build();
            wv6Var.b = mediaMetadata;
        }
        mediaSession.setMetadata(mediaMetadata);
    }

    public final void N(cj8 cj8Var) {
        RemoteCallbackList remoteCallbackList;
        lz6 lz6Var = (lz6) this.b;
        lz6Var.g = cj8Var;
        synchronized (lz6Var.d) {
            int beginBroadcast = lz6Var.f.beginBroadcast() - 1;
            while (true) {
                remoteCallbackList = lz6Var.f;
                if (beginBroadcast < 0) {
                    break;
                }
                try {
                    ((mm5) remoteCallbackList.getBroadcastItem(beginBroadcast)).j(cj8Var);
                } catch (RemoteException | SecurityException e2) {
                    xjd.d("MediaSessionCompat", "Dead object in setPlaybackState.", e2);
                }
                beginBroadcast--;
            }
            remoteCallbackList.finishBroadcast();
        }
        MediaSession mediaSession = lz6Var.a;
        PlaybackState playbackState = cj8Var.x;
        if (playbackState == null) {
            PlaybackState.Builder builder = new PlaybackState.Builder();
            builder.setState(cj8Var.a, cj8Var.b, cj8Var.d, cj8Var.n);
            builder.setBufferedPosition(cj8Var.c);
            builder.setActions(cj8Var.e);
            builder.setErrorMessage(cj8Var.h);
            for (bj8 bj8Var : cj8Var.r) {
                bj8Var.getClass();
                PlaybackState.CustomAction.Builder builder2 = new PlaybackState.CustomAction.Builder(bj8Var.a, bj8Var.b, bj8Var.c);
                builder2.setExtras(bj8Var.d);
                PlaybackState.CustomAction build = builder2.build();
                if (build != null) {
                    builder.addCustomAction(build);
                }
            }
            builder.setActiveQueueItemId(cj8Var.s);
            builder.setExtras(cj8Var.w);
            playbackState = builder.build();
            cj8Var.x = playbackState;
        }
        mediaSession.setPlaybackState(playbackState);
    }

    public final void O(ls8 ls8Var) {
        this.b = ls8Var;
        if (ls8Var.a() != null) {
            ls8Var.a().getClass();
            String str = ls8Var.a().d;
            if (str != null) {
                this.c = str;
            }
        }
    }

    public final void P(ArrayList arrayList) {
        int i = 0;
        if (arrayList != null) {
            HashSet hashSet = new HashSet();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                long j = ((tz6) obj).b;
                if (hashSet.contains(Long.valueOf(j))) {
                    xjd.d("MediaSessionCompat", uv6.n(j, "Found duplicate queue id: "), new IllegalArgumentException("id of each queue item should be unique"));
                }
                hashSet.add(Long.valueOf(j));
            }
        }
        lz6 lz6Var = (lz6) this.b;
        MediaSession mediaSession = lz6Var.a;
        lz6Var.h = arrayList;
        if (arrayList == null) {
            mediaSession.setQueue(null);
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            tz6 tz6Var = (tz6) obj2;
            MediaSession.QueueItem queueItem = tz6Var.c;
            if (queueItem == null) {
                MediaSession.QueueItem queueItem2 = new MediaSession.QueueItem(tz6Var.a.a(), tz6Var.b);
                tz6Var.c = queueItem2;
                queueItem = queueItem2;
            }
            arrayList2.add(queueItem);
        }
        mediaSession.setQueue(arrayList2);
    }

    public final void Q(ArrayList arrayList) {
        iu7 iu7Var;
        for (int i = 0; i < arrayList.size(); i++) {
            if (((hu7) arrayList.get(i)).a == 1) {
                try {
                    iu7Var = new iu7((hu7) arrayList.get(i));
                } catch (gu7 unused) {
                    iu7Var = null;
                }
                this.c = iu7Var;
            }
        }
    }

    public final void R() {
        boolean f2;
        Set set = (Set) this.b;
        for (BasePendingResult basePendingResult : (BasePendingResult[]) set.toArray(new BasePendingResult[0])) {
            basePendingResult.g.set(null);
            synchronized (basePendingResult.a) {
                if (((d25) basePendingResult.c.get()) == null || !basePendingResult.m) {
                    basePendingResult.c();
                }
                f2 = basePendingResult.f();
            }
            if (f2) {
                set.remove(basePendingResult);
            }
        }
    }

    @Override // op2
    public final void V() {
        hp2 hp2Var = (hp2) this.c;
        hp2Var.v1.d.g3.O(true);
        hp2Var.u1.d.g3.O(true);
    }

    @Override // qj5
    public final m18 a(mj5 mj5Var, ij5 ij5Var) {
        ((o8f) this.b).getClass();
        return new uh2(new pj5(mj5Var, ij5Var), (List) this.c, (byte) 28);
    }

    @Override // qj5
    public final m18 c() {
        return new uh2(((o8f) this.b).c(), (List) this.c, (byte) 28);
    }

    @Override // op2
    public final void close() {
        ((hp2) this.c).n1.F(0);
    }

    @Override // wc2
    public final void dismiss() {
        ((jw5) this.b).v();
    }

    public final ei0 e() {
        if (((ls8) this.b) != null) {
            return new ei0(this);
        }
        p4d.j("ProductDetails is required for constructing ProductDetailsParams.");
        return null;
    }

    @Override // ia9
    public final void g() {
        switch (this.a) {
            case 22:
                Point point = hl.q;
                if (point.x > point.y) {
                    ((gk3) this.c).finishPreviewFragment();
                    break;
                }
                break;
        }
    }

    @Override // j09
    public final Object get() {
        Context context = (Context) ((h44) this.b).b;
        xx2 xx2Var = (xx2) ((h44) this.c).b;
        context.getClass();
        xx2Var.getClass();
        byte b = 1;
        return lk4.a(hof.d, new eb9(new yx2(b), b), yie.a(xx2Var), new kk4(context, (byte) 0));
    }

    @Override // l2a
    public final CharSequence getContentDescription() {
        return null;
    }

    @Override // ia9
    public final boolean h(float f2, float f3, int i, View view) {
        byte b = 0;
        switch (this.a) {
            case 22:
                gk3 gk3Var = (gk3) this.c;
                if (view instanceof ag3) {
                    ag3 ag3Var = (ag3) view;
                    if (ag3Var.o2) {
                        gk3Var.h5(ag3Var.getDialogId(), view);
                        return true;
                    }
                }
                tj3 tj3Var = gk3Var.A0;
                if (tj3Var != null && tj3Var.getVisibility() == 0 && gk3Var.A0.n) {
                    return false;
                }
                return gk3Var.C4(view, i, f2, ((fk3) this.b).d);
            default:
                Rect rect = (Rect) this.b;
                ev3 ev3Var = (ev3) this.c;
                if (ev3Var.getParentActivity() != null && (view instanceof df5)) {
                    ((ImageView) view.getTag(R.id.object_tag)).getHitRect(rect);
                    if (!rect.contains((int) f2, (int) f3)) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ev3Var.getParentActivity());
                        alertDialog$Builder.e(new CharSequence[]{xd6.M0(2131751555, null)}, new zu3(this, i, b));
                        ev3Var.showDialog(alertDialog$Builder.a);
                        return true;
                    }
                }
                return false;
        }
    }

    @Override // ia9
    public final void i(float f2) {
        switch (this.a) {
            case 22:
                Point point = hl.q;
                if (point.x > point.y) {
                    ((gk3) this.c).movePreviewFragment(f2);
                    break;
                }
                break;
        }
    }

    @Override // l2a
    public final int i0() {
        return 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0070, code lost:
    
        if (r6.j(r7, r0) != r5) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    @Override // on4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(pn4 pn4Var, kx2 kx2Var) {
        un4 un4Var;
        int i;
        Throwable th;
        xv9 xv9Var;
        vz6 vz6Var;
        if (kx2Var instanceof un4) {
            un4Var = (un4) kx2Var;
            int i2 = un4Var.b;
            if ((i2 & TLObject.FLAG_31) != 0) {
                un4Var.b = i2 - TLObject.FLAG_31;
                Object obj = un4Var.a;
                i = un4Var.b;
                gy2 gy2Var = gy2.a;
                if (i != 0) {
                    e2f.b(obj);
                    xv9 xv9Var2 = new xv9(pn4Var, un4Var.getContext());
                    try {
                        g83 g83Var = (g83) this.b;
                        try {
                            un4Var.d = this;
                            un4Var.e = pn4Var;
                            un4Var.f = xv9Var2;
                            un4Var.b = 1;
                            if (g83Var.invoke(xv9Var2, un4Var) != gy2Var) {
                                vz6Var = this;
                                xv9Var = xv9Var2;
                            }
                            return gy2Var;
                        } catch (Throwable th2) {
                            th = th2;
                            xv9Var = xv9Var2;
                            xv9Var.releaseIntercepted();
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            e2f.b(obj);
                            return edc.a;
                        }
                        llb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    xv9Var = un4Var.f;
                    pn4Var = un4Var.e;
                    vz6Var = un4Var.d;
                    try {
                        e2f.b(obj);
                    } catch (Throwable th4) {
                        th = th4;
                        xv9Var.releaseIntercepted();
                        throw th;
                    }
                }
                xv9Var.releaseIntercepted();
                on4 on4Var = (on4) vz6Var.c;
                un4Var.d = null;
                un4Var.e = null;
                un4Var.f = null;
                un4Var.b = 2;
            }
        }
        un4Var = new un4(this, kx2Var);
        Object obj2 = un4Var.a;
        i = un4Var.b;
        gy2 gy2Var2 = gy2.a;
        if (i != 0) {
        }
        xv9Var.releaseIntercepted();
        on4 on4Var2 = (on4) vz6Var.c;
        un4Var.d = null;
        un4Var.e = null;
        un4Var.f = null;
        un4Var.b = 2;
    }

    public final boolean k(int i) {
        return ((ml4) this.b).a.get(i);
    }

    @Override // wc2
    public final void m() {
        ((jw5) this.b).v();
        cv1 cv1Var = (cv1) this.c;
        cv1Var.Gc(true);
        e31.A(cv1Var, cv1Var.getMessagesController().p2(cv1Var.l6, cv1Var.c(), null), cv1Var.Da).j();
    }

    @Override // wc2
    public final void n() {
        ((jw5) this.b).v();
        cv1 cv1Var = (cv1) this.c;
        if (cv1Var.l6 == 0 || cv1Var.g4 == 3) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", cv1Var.l6);
        if (cv1Var.c() != 0) {
            bundle.putLong("topic_id", cv1Var.c());
        }
        cv1Var.presentFragment(new oy8(bundle, cv1Var.Da));
    }

    @Override // l2a
    public final void o(boolean z, float f2) {
        yk0.m1 = f2;
        ((TextView) this.b).setText("Saturation " + (f2 * 5.0f));
        rqa rqaVar = ((yk0) this.c).l1;
        rqaVar.M();
        rqaVar.L();
    }

    @Override // wc2
    public final void q() {
        int i;
        ((jw5) this.b).v();
        cv1 cv1Var = (cv1) this.c;
        i = ((e) cv1Var).currentAccount;
        SharedPreferences sharedPreferences = ef7.s1(i).X3;
        boolean z = sharedPreferences.getBoolean("sound_enabled_" + ls7.p(cv1Var.l6, cv1Var.c(), false), true);
        boolean z2 = !z;
        sharedPreferences.edit().putBoolean("sound_enabled_" + ls7.p(cv1Var.l6, cv1Var.c(), false), z2).apply();
        if (e31.a(cv1Var)) {
            e31.S(z ? 1 : 0, cv1Var.getResourceProvider(), cv1Var).j();
        }
        cv1Var.xd(false);
    }

    @Override // wc2
    public final void r(int i) {
        ((jw5) this.b).v();
        cv1 cv1Var = (cv1) this.c;
        if (i != 0) {
            cv1Var.getNotificationsController().H(cv1Var.l6, i, cv1Var.c());
            if (e31.a(cv1Var)) {
                e31.z(cv1Var, 5, i, cv1Var.getResourceProvider()).j();
                return;
            }
            return;
        }
        if (cv1Var.getMessagesController().p2(cv1Var.l6, cv1Var.c(), null)) {
            cv1Var.Gc(true);
        }
        if (e31.a(cv1Var)) {
            e31.z(cv1Var, 4, i, cv1Var.getResourceProvider()).j();
        }
    }

    public final int s(int i, int i2, CharSequence charSequence) {
        int i3;
        int i4;
        boolean z;
        int i5;
        int i6;
        int i7;
        String str;
        int i8 = ((int[][]) this.b)[tn8.F(i)][i2];
        if (i8 > 0) {
            return i8;
        }
        int i9 = i2 + 1;
        boolean z2 = i9 >= charSequence.length();
        int[] iArr = {1, 2};
        int i10 = 0;
        int i11 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        int i12 = 5;
        for (int i13 = 1; i10 <= i13; i13 = 1) {
            if (f(iArr[i10], i2, charSequence)) {
                int i14 = iArr[i10];
                if (i != i14) {
                    z = z2;
                    if (i14 == i13) {
                        i5 = 4;
                        str = "A";
                    } else if (i14 == 2) {
                        i5 = 4;
                        str = "B";
                    } else if (i14 != 3) {
                        i5 = 4;
                        if (i14 != 4) {
                            throw null;
                        }
                        str = "NONE";
                    } else {
                        i5 = 4;
                        str = "C";
                    }
                    if (str.equals("A")) {
                        i7 = 1;
                    } else if (str.equals("B")) {
                        i7 = 2;
                    } else if (str.equals("C")) {
                        i7 = 3;
                    } else if (str.equals("SHIFT")) {
                        i7 = i5;
                    } else if (str.equals("NONE")) {
                        i7 = 5;
                    } else {
                        wd6.i("No enum constant com.google.zxing.oned.Code128Writer.MinimalEncoder.Latch.".concat(str));
                        i7 = 0;
                    }
                    i6 = 2;
                } else {
                    z = z2;
                    i5 = 4;
                    i6 = 1;
                    i7 = 5;
                }
                if (!z) {
                    i6 += s(iArr[i10], i9, charSequence);
                }
                if (i6 < i11) {
                    i11 = i6;
                    i12 = i7;
                }
                if (i == iArr[(i10 + 1) % 2]) {
                    int s = !z ? s(i, i9, charSequence) + 2 : 2;
                    if (s < i11) {
                        i11 = s;
                        i12 = i5;
                    }
                }
            } else {
                z = z2;
            }
            i10++;
            z2 = z;
        }
        if (f(3, i2, charSequence)) {
            if (i != 3) {
                i4 = 3;
                i3 = 2;
            } else {
                i3 = 1;
                i4 = 5;
            }
            int i15 = i2 + (charSequence.charAt(i2) == 241 ? 1 : 2);
            if (i15 < charSequence.length()) {
                i3 += s(3, i15, charSequence);
            }
            if (i3 < i11) {
                i11 = i3;
                i12 = i4;
            }
        }
        if (i11 == Integer.MAX_VALUE) {
            oj4.e(charSequence.charAt(i2), "Bad character in input: ASCII value=");
            return 0;
        }
        ((int[][]) this.b)[tn8.F(i)][i2] = i11;
        ((int[][]) this.c)[tn8.F(i)][i2] = i12;
        return i11;
    }

    public final byte[] t(q54 q54Var) {
        DataOutputStream dataOutputStream = (DataOutputStream) this.c;
        ByteArrayOutputStream byteArrayOutputStream = (ByteArrayOutputStream) this.b;
        byteArrayOutputStream.reset();
        try {
            dataOutputStream.writeBytes(q54Var.a);
            dataOutputStream.writeByte(0);
            dataOutputStream.writeBytes(q54Var.b);
            dataOutputStream.writeByte(0);
            dataOutputStream.writeLong(q54Var.c);
            dataOutputStream.writeLong(q54Var.d);
            dataOutputStream.write(q54Var.e);
            dataOutputStream.flush();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e2) {
            llb.h(e2);
            return null;
        }
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public final Task then(Object obj) {
        Boolean bool = (Boolean) obj;
        iz2 iz2Var = (iz2) this.c;
        if (bool.booleanValue()) {
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Sending cached crash reports...", null);
            }
            boolean booleanValue = bool.booleanValue();
            b73 b73Var = iz2Var.b;
            if (booleanValue) {
                b73Var.h.trySetResult(null);
                return ((Task) this.b).onSuccessTask((s03) iz2Var.e.b, new al6(this, (byte) 20));
            }
            llb.g("An invalid data collection token was used.");
            return null;
        }
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", "Deleting cached crash reports...", null);
        }
        ie4 ie4Var = iz2Var.g;
        Iterator it = ie4.g(((File) ie4Var.c).listFiles(iz2.r)).iterator();
        while (it.hasNext()) {
            ((File) it.next()).delete();
        }
        ie4 ie4Var2 = iz2Var.m.b.b;
        q03.b(ie4.g(((File) ie4Var2.e).listFiles()));
        q03.b(ie4.g(((File) ie4Var2.f).listFiles()));
        q03.b(ie4.g(((File) ie4Var2.h).listFiles()));
        iz2Var.q.trySetResult(null);
        return Tasks.forResult(null);
    }

    public final KeyListener u(KeyListener keyListener) {
        if (keyListener instanceof NumberKeyListener) {
            return keyListener;
        }
        if (keyListener instanceof ay3) {
            return keyListener;
        }
        if (keyListener == null) {
            return null;
        }
        return keyListener instanceof NumberKeyListener ? keyListener : new ay3(keyListener);
    }

    public final boolean w(CharSequence charSequence, int i, int i2, by3 by3Var) {
        if (by3Var.c == 0) {
            qb3 qb3Var = (qb3) this.c;
            ii7 b = by3Var.b();
            int a = b.a(8);
            if (a != 0) {
                b.b.getShort(a + b.a);
            }
            qb3Var.getClass();
            ThreadLocal threadLocal = qb3.b;
            if (threadLocal.get() == null) {
                threadLocal.set(new StringBuilder());
            }
            StringBuilder sb = (StringBuilder) threadLocal.get();
            sb.setLength(0);
            while (i < i2) {
                sb.append(charSequence.charAt(i));
                i++;
            }
            TextPaint textPaint = qb3Var.a;
            String sb2 = sb.toString();
            int i3 = ky7.a;
            by3Var.c = textPaint.hasGlyph(sb2) ? (byte) 2 : (byte) 1;
        }
        return by3Var.c == 2;
    }

    public final void y(AttributeSet attributeSet, int i) {
        TypedArray obtainStyledAttributes = ((EditText) this.b).getContext().obtainStyledAttributes(attributeSet, k59.i, i, 0);
        try {
            boolean z = obtainStyledAttributes.hasValue(14) ? obtainStyledAttributes.getBoolean(14, true) : true;
            obtainStyledAttributes.recycle();
            L(z);
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }

    public final xx3 z(InputConnection inputConnection, EditorInfo editorInfo) {
        InputConnection inputConnection2;
        al6 al6Var = (al6) this.c;
        if (inputConnection == null) {
            inputConnection2 = null;
        } else {
            uh2 uh2Var = (uh2) al6Var.b;
            if (!(inputConnection instanceof xx3)) {
                inputConnection = new xx3((EditText) uh2Var.b, inputConnection, editorInfo);
            }
            inputConnection2 = inputConnection;
        }
        return (xx3) inputConnection2;
    }

    private final void A() {
    }

    @Override // wc2
    public final void l() {
    }

    @Override // l2a
    public final void x() {
    }

    private final void B(float f2) {
    }

    public /* synthetic */ vz6(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public /* synthetic */ vz6(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public vz6(byte b) {
        this.a = b;
        switch (b) {
            case 6:
                this.b = ByteBuffer.allocateDirect(500);
                break;
            case 19:
                this.b = new HashSet();
                break;
            case 25:
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(512);
                this.b = byteArrayOutputStream;
                this.c = new DataOutputStream(byteArrayOutputStream);
                break;
            default:
                this.b = DesugarCollections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap()));
                this.c = new qbd(this);
                break;
        }
    }

    public vz6(EditText editText) {
        this.a = (byte) 4;
        this.b = editText;
        this.c = new al6(editText);
    }

    public vz6(Context context, byte b) {
        this.a = b;
        switch (b) {
            case 21:
                this.b = context;
                this.c = null;
                break;
            default:
                this.b = context;
                this.c = new ic((byte) 1);
                break;
        }
    }

    public vz6(r73 r73Var) {
        this.a = (byte) 18;
        o31 o31Var = new o31((byte) 0);
        o31Var.c = new jnf((byte) 17);
        this.c = o31Var;
        this.b = r73Var;
    }

    public vz6(ml4 ml4Var, SparseArray sparseArray) {
        this.a = (byte) 3;
        this.b = ml4Var;
        SparseBooleanArray sparseBooleanArray = ml4Var.a;
        SparseArray sparseArray2 = new SparseArray(sparseBooleanArray.size());
        for (int i = 0; i < sparseBooleanArray.size(); i++) {
            int a = ml4Var.a(i);
            uj ujVar = (uj) sparseArray.get(a);
            ujVar.getClass();
            sparseArray2.append(a, ujVar);
        }
        this.c = sparseArray2;
    }

    public vz6(nca ncaVar, ak2 ak2Var, qb3 qb3Var) {
        this.a = (byte) 24;
        this.b = ncaVar;
        this.c = qb3Var;
    }

    public vz6(be3 be3Var) {
        this.a = (byte) 20;
        this.c = be3Var;
    }

    public /* synthetic */ vz6(byte b, boolean z) {
        this.a = b;
    }

    public vz6(ev3 ev3Var) {
        this.a = (byte) 23;
        this.c = ev3Var;
        this.b = new Rect();
    }
}
