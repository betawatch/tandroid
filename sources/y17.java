// default package

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.media.MediaMetadata;
import android.media.Rating;
import android.media.session.MediaSession;
import android.media.session.PlaybackState;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import android.text.TextUtils;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.util.Base64;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import j$.util.DesugarCollections;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.lang.reflect.Constructor;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.channels.OverlappingFileLockException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class y17 implements m5a, de2, bp9, e93, k81, zv3, p48, op4 {
    public static lbd e;
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public static final Object d = new Object();
    public static final Status f = new Status(8, "The connection to Google Play services was lost", null, null);

    public y17(Context context, String str, ComponentName componentName, PendingIntent pendingIntent, Bundle bundle) {
        o17 o17Var;
        this.a = (byte) 0;
        ComponentName componentName2 = null;
        if (TextUtils.isEmpty(str)) {
            zf6.i("tag must not be null or empty");
            throw null;
        }
        if (componentName == null) {
            int i = w47.b;
            Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
            intent.setPackage(context.getPackageName());
            List<ResolveInfo> queryBroadcastReceivers = context.getPackageManager().queryBroadcastReceivers(intent, 0);
            if (queryBroadcastReceivers.size() == 1) {
                ActivityInfo activityInfo = queryBroadcastReceivers.get(0).activityInfo;
                componentName2 = new ComponentName(activityInfo.packageName, activityInfo.name);
            } else if (queryBroadcastReceivers.size() > 1) {
                qnd.f("MediaButtonReceiver", "More than one BroadcastReceiver that handles android.intent.action.MEDIA_BUTTON was found, returning null.");
            }
            componentName = componentName2;
            if (componentName == null) {
                qnd.e("MediaSessionCompat", "Couldn't find a unique registered media button receiver in the given context.");
            }
        }
        if (componentName != null && pendingIntent == null) {
            Intent intent2 = new Intent("android.intent.action.MEDIA_BUTTON");
            intent2.setComponent(componentName);
            pendingIntent = PendingIntent.getBroadcast(context, 0, intent2, Build.VERSION.SDK_INT >= 31 ? 33554432 : 0);
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 37) {
            o17Var = new t17(context, str, bundle);
            this.b = o17Var;
        } else if (i2 >= 29) {
            o17Var = new r17(context, str, bundle);
            this.b = o17Var;
        } else if (i2 >= 28) {
            o17Var = new p17(context, str, bundle);
            this.b = o17Var;
        } else {
            o17Var = new o17(context, str, bundle);
            this.b = o17Var;
        }
        Looper myLooper = Looper.myLooper();
        R(new i17((byte) 0), new Handler(myLooper == null ? Looper.getMainLooper() : myLooper));
        o17Var.a.setMediaButtonReceiver(pendingIntent);
        this.c = new yi4(context, this);
    }

    public static gm2 B(gm2 gm2Var, List list) {
        gm2Var.getClass();
        Map map = gm2Var.a;
        HashMap hashMap = new HashMap(map);
        HashSet hashSet = new HashSet(list);
        for (String str : map.keySet()) {
            if (!hashSet.contains(str)) {
                hashMap.remove(str);
            }
        }
        return new gm2(hashMap);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0047 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0042 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static y17 q(Context context) {
        FileChannel fileChannel;
        FileLock fileLock;
        try {
            fileChannel = new RandomAccessFile(new File(context.getFilesDir(), "generatefid.lock"), "rw").getChannel();
            try {
                fileLock = fileChannel.lock();
            } catch (IOException | Error | OverlappingFileLockException e2) {
                e = e2;
                fileLock = null;
            }
        } catch (IOException | Error | OverlappingFileLockException e3) {
            e = e3;
            fileChannel = null;
            fileLock = null;
        }
        try {
            return new y17(fileChannel, fileLock, false, (byte) 18);
        } catch (IOException e4) {
            e = e4;
            Log.e("CrossProcessLock", "encountered error while creating and acquiring the lock, ignoring", e);
            if (fileLock != null) {
                try {
                    fileLock.release();
                } catch (IOException unused) {
                }
            }
            if (fileChannel != null) {
                try {
                    fileChannel.close();
                } catch (IOException unused2) {
                }
            }
            return null;
        } catch (Error e5) {
            e = e5;
            Log.e("CrossProcessLock", "encountered error while creating and acquiring the lock, ignoring", e);
            if (fileLock != null) {
            }
            if (fileChannel != null) {
            }
            return null;
        } catch (OverlappingFileLockException e6) {
            e = e6;
            Log.e("CrossProcessLock", "encountered error while creating and acquiring the lock, ignoring", e);
            if (fileLock != null) {
            }
            if (fileChannel != null) {
            }
            return null;
        }
    }

    public static Task s(Context context, Intent intent, boolean z) {
        lbd lbdVar;
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Binding to service");
        }
        synchronized (d) {
            lbdVar = e;
            if (lbdVar == null) {
                lbdVar = new lbd(context);
                e = lbdVar;
            }
        }
        if (!z) {
            return lbdVar.b(intent).continueWith(new qc((byte) 1), new zt3((byte) 22));
        }
        if (ofa.v().x(context)) {
            pqd.c(context, lbdVar, intent);
        } else {
            lbdVar.b(intent);
        }
        return Tasks.forResult(-1);
    }

    public final void A() {
        String str = (String) this.b;
        try {
            new File((File) ((jg4) this.c).c, str).createNewFile();
        } catch (IOException e2) {
            Log.e("FirebaseCrashlytics", "Error creating marker: ".concat(str), e2);
        }
    }

    @Override // bp9
    public final ny5 C(View view) {
        j92 j92Var = (j92) this.c;
        ny5 ny5Var = new ny5(j92Var, (hvb) this.b, view, false, false, true);
        j92Var.T = ny5Var;
        return ny5Var;
    }

    @Override // bp9
    public final void E() {
        j92 j92Var = (j92) this.c;
        j92Var.u0();
        j92Var.v0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v8, types: [java.util.List] */
    public final ArrayList F() {
        ?? arrayList;
        ArrayList arrayList2 = new ArrayList();
        qt9 qt9Var = (qt9) this.c;
        Context context = (Context) this.b;
        Class cls = (Class) qt9Var.b;
        Bundle bundle = null;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                Log.w("ComponentDiscovery", "Context has no PackageManager.");
            } else {
                ServiceInfo serviceInfo = packageManager.getServiceInfo(new ComponentName(context, (Class<?>) cls), 128);
                if (serviceInfo == null) {
                    Log.w("ComponentDiscovery", cls + " has no service info.");
                } else {
                    bundle = serviceInfo.metaData;
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
            Log.w("ComponentDiscovery", "Application info not found.");
        }
        if (bundle == null) {
            Log.w("ComponentDiscovery", "Could not retrieve metadata, returning empty list of registrars.");
            arrayList = Collections.EMPTY_LIST;
        } else {
            arrayList = new ArrayList();
            for (String str : bundle.keySet()) {
                if ("com.google.firebase.components.ComponentRegistrar".equals(bundle.get(str)) && str.startsWith("com.google.firebase.components:")) {
                    arrayList.add(str.substring(31));
                }
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(new js2((String) it.next(), (byte) 0));
        }
        return arrayList2;
    }

    @Override // bp9
    public final void H(ap9 ap9Var, View view) {
        j92 j92Var = (j92) this.c;
        ny5 ny5Var = new ny5(j92Var, (hvb) this.b, view, false, false, true);
        ny5Var.g0 = true;
        j92Var.T = qp9.c(ny5Var, j92Var.d.k1, j92Var.getContext(), (hvb) this.b, ap9Var, true);
    }

    public final ea4 I(Object... objArr) {
        Constructor a;
        synchronized (((AtomicBoolean) this.c)) {
            if (!((AtomicBoolean) this.c).get()) {
                try {
                    try {
                        a = ((cc3) this.b).a();
                    } catch (Exception e2) {
                        throw new RuntimeException("Error instantiating extension", e2);
                    }
                } catch (ClassNotFoundException unused) {
                    ((AtomicBoolean) this.c).set(true);
                }
            }
            a = null;
        }
        if (a == null) {
            return null;
        }
        try {
            return (ea4) a.newInstance(objArr);
        } catch (Exception e3) {
            zt3.f("Unexpected error creating extractor", e3);
            return null;
        }
    }

    public final KeyListener J(KeyListener keyListener) {
        if (keyListener instanceof NumberKeyListener) {
            return keyListener;
        }
        if (keyListener instanceof tz3) {
            return keyListener;
        }
        if (keyListener == null) {
            return null;
        }
        return keyListener instanceof NumberKeyListener ? keyListener : new tz3(keyListener);
    }

    public final void K(AttributeSet attributeSet, int i) {
        TypedArray obtainStyledAttributes = ((EditText) this.b).getContext().obtainStyledAttributes(attributeSet, p89.i, i, 0);
        try {
            boolean z = obtainStyledAttributes.hasValue(14) ? obtainStyledAttributes.getBoolean(14, true) : true;
            obtainStyledAttributes.recycle();
            S(z);
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }

    public final qz3 L(InputConnection inputConnection, EditorInfo editorInfo) {
        InputConnection inputConnection2;
        or3 or3Var = (or3) this.c;
        if (inputConnection == null) {
            inputConnection2 = null;
        } else {
            y17 y17Var = (y17) or3Var.a;
            if (!(inputConnection instanceof qz3)) {
                inputConnection = new qz3((EditText) y17Var.b, inputConnection, editorInfo);
            }
            inputConnection2 = inputConnection;
        }
        return (qz3) inputConnection2;
    }

    public final void M(gm2 gm2Var) {
        for (Map.Entry entry : new HashMap((HashMap) this.b).entrySet()) {
            if (entry.getKey() != null) {
                ucc.d();
                return;
            } else {
                List list = (List) entry.getValue();
                if (!B(gm2Var, list).equals(B((gm2) this.c, list))) {
                    throw null;
                }
            }
        }
        this.c = gm2Var;
    }

    public final void N(long j, byte[] bArr) {
        s30 s30Var = (s30) this.c;
        if (s30Var.g) {
            s30Var.g = false;
            s30Var.b.h();
            return;
        }
        f40 f40Var = s30Var.b;
        f40Var.getClass();
        f40.q();
        d40 d40Var = f40Var.z;
        File file = (f40Var.G != 5 || d40Var == null) ? null : d40Var.b;
        cs6 cs6Var = (cs6) this.b;
        if (file == null) {
            IllegalStateException illegalStateException = new IllegalStateException("Preview file is unavailable");
            MediaController mediaController = cs6Var.a;
            ConcurrentHashMap concurrentHashMap = MediaController.W1;
            ef4.e("AudioRecorderV2 failed", illegalStateException);
            rt7.f(mediaController.i1).k(rt7.o2, Integer.valueOf(mediaController.h1));
            mediaController.u(false);
            return;
        }
        MediaController mediaController2 = cs6Var.a;
        mediaController2.k1 = file;
        mediaController2.l1 = j;
        mediaController2.K0(file, j, bArr);
        sw6.d0(mediaController2.i1).E1(mediaController2.n1, mediaController2.o1, nw6.a(mediaController2, file.getAbsolutePath(), mediaController2.K1));
        rt7.f(mediaController2.i1).k(rt7.q2, new Object[0]);
        rt7.f(mediaController2.i1).k(rt7.t2, Integer.valueOf(mediaController2.h1), mediaController2.g1, file.getAbsolutePath());
        mediaController2.b0(false);
        MediaController.l0(false);
    }

    public final void O(br4 br4Var) {
        yj0 yj0Var = (yj0) this.c;
        vp8 vp8Var = (vp8) this.b;
        int i = br4Var.b;
        if (i == 0) {
            yj0Var.execute(new syd(vp8Var, br4Var.a, (byte) 3));
        } else {
            yj0Var.execute(new fw(vp8Var, i));
        }
    }

    public final Task P(Intent intent) {
        String stringExtra = intent.getStringExtra("gcm.rawData64");
        if (stringExtra != null) {
            intent.putExtra("rawData", Base64.decode(stringExtra, 0));
            intent.removeExtra("gcm.rawData64");
        }
        Context context = (Context) this.b;
        qc qcVar = (qc) this.c;
        boolean z = i4f.a() && context.getApplicationInfo().targetSdkVersion >= 26;
        boolean z2 = (intent.getFlags() & TLObject.FLAG_28) != 0;
        return (!z || z2) ? Tasks.call(qcVar, new h93(context, intent, (byte) 4)).continueWithTask(qcVar, new jh((Object) context, (Object) intent, z2, (byte) 7)) : s(context, intent, z2);
    }

    public final void Q() {
        try {
            ((FileLock) this.c).release();
            ((FileChannel) this.b).close();
        } catch (IOException e2) {
            Log.e("CrossProcessLock", "encountered error while releasing, ignoring", e2);
        }
    }

    public final void R(l17 l17Var, Handler handler) {
        o17 o17Var = (o17) this.b;
        synchronized (o17Var.d) {
            o17Var.l = l17Var;
            o17Var.a.setCallback((k17) l17Var.e, handler);
            l17Var.d0(o17Var, handler);
        }
    }

    public final void S(boolean z) {
        f14 f14Var = (f14) ((y17) ((or3) this.c).a).c;
        if (f14Var.c != z) {
            if (f14Var.b != null) {
                lz3 a = lz3.a();
                e14 e14Var = f14Var.b;
                a.getClass();
                s4f.a(e14Var, "initCallback cannot be null");
                ReentrantReadWriteLock reentrantReadWriteLock = a.a;
                reentrantReadWriteLock.writeLock().lock();
                try {
                    a.b.remove(e14Var);
                } finally {
                    reentrantReadWriteLock.writeLock().unlock();
                }
            }
            f14Var.c = z;
            if (z) {
                f14.a(f14Var.a, lz3.a().b());
            }
        }
    }

    public final void T(yx6 yx6Var) {
        o17 o17Var = (o17) this.b;
        o17Var.i = yx6Var;
        MediaSession mediaSession = o17Var.a;
        Bundle bundle = yx6Var.a;
        MediaMetadata mediaMetadata = yx6Var.b;
        if (mediaMetadata == null) {
            MediaMetadata.Builder builder = new MediaMetadata.Builder();
            try {
                for (String str : bundle.keySet()) {
                    Integer num = (Integer) yx6.c.get(str);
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
                qnd.g("MediaMetadata", "Failed to convert MediaMetadataCompat to MediaMetadata", e2);
            }
            mediaMetadata = builder.build();
            yx6Var.b = mediaMetadata;
        }
        mediaSession.setMetadata(mediaMetadata);
    }

    public final void U(fm8 fm8Var) {
        RemoteCallbackList remoteCallbackList;
        o17 o17Var = (o17) this.b;
        o17Var.g = fm8Var;
        synchronized (o17Var.d) {
            int beginBroadcast = o17Var.f.beginBroadcast() - 1;
            while (true) {
                remoteCallbackList = o17Var.f;
                if (beginBroadcast < 0) {
                    break;
                }
                try {
                    ((mo5) remoteCallbackList.getBroadcastItem(beginBroadcast)).j(fm8Var);
                } catch (RemoteException | SecurityException e2) {
                    qnd.d("MediaSessionCompat", "Dead object in setPlaybackState.", e2);
                }
                beginBroadcast--;
            }
            remoteCallbackList.finishBroadcast();
        }
        MediaSession mediaSession = o17Var.a;
        PlaybackState playbackState = fm8Var.x;
        if (playbackState == null) {
            PlaybackState.Builder builder = new PlaybackState.Builder();
            builder.setState(fm8Var.a, fm8Var.b, fm8Var.d, fm8Var.n);
            builder.setBufferedPosition(fm8Var.c);
            builder.setActions(fm8Var.e);
            builder.setErrorMessage(fm8Var.h);
            for (em8 em8Var : fm8Var.r) {
                em8Var.getClass();
                PlaybackState.CustomAction.Builder builder2 = new PlaybackState.CustomAction.Builder(em8Var.a, em8Var.b, em8Var.c);
                builder2.setExtras(em8Var.d);
                PlaybackState.CustomAction build = builder2.build();
                if (build != null) {
                    builder.addCustomAction(build);
                }
            }
            builder.setActiveQueueItemId(fm8Var.s);
            builder.setExtras(fm8Var.w);
            playbackState = builder.build();
            fm8Var.x = playbackState;
        }
        mediaSession.setPlaybackState(playbackState);
    }

    public final void V(nv8 nv8Var) {
        this.b = nv8Var;
        if (nv8Var.a() != null) {
            nv8Var.a().getClass();
            String str = nv8Var.a().d;
            if (str != null) {
                this.c = str;
            }
        }
    }

    public final void W(ArrayList arrayList) {
        int i = 0;
        if (arrayList != null) {
            HashSet hashSet = new HashSet();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                long j = ((w17) obj).b;
                if (hashSet.contains(Long.valueOf(j))) {
                    qnd.d("MediaSessionCompat", wx6.n(j, "Found duplicate queue id: "), new IllegalArgumentException("id of each queue item should be unique"));
                }
                hashSet.add(Long.valueOf(j));
            }
        }
        o17 o17Var = (o17) this.b;
        MediaSession mediaSession = o17Var.a;
        o17Var.h = arrayList;
        if (arrayList == null) {
            mediaSession.setQueue(null);
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            w17 w17Var = (w17) obj2;
            MediaSession.QueueItem queueItem = w17Var.c;
            if (queueItem == null) {
                MediaSession.QueueItem queueItem2 = new MediaSession.QueueItem(w17Var.a.a(), w17Var.b);
                w17Var.c = queueItem2;
                queueItem = queueItem2;
            }
            arrayList2.add(queueItem);
        }
        mediaSession.setQueue(arrayList2);
    }

    public final void X(ArrayList arrayList) {
        mx7 mx7Var;
        for (int i = 0; i < arrayList.size(); i++) {
            if (((lx7) arrayList.get(i)).a == 1) {
                try {
                    mx7Var = new mx7((lx7) arrayList.get(i));
                } catch (kx7 unused) {
                    mx7Var = null;
                }
                this.c = mx7Var;
            }
        }
    }

    public final void Y() {
        boolean f2;
        Set set = (Set) this.b;
        for (BasePendingResult basePendingResult : (BasePendingResult[]) set.toArray(new BasePendingResult[0])) {
            basePendingResult.g.set(null);
            synchronized (basePendingResult.a) {
                if (((f45) basePendingResult.c.get()) == null || !basePendingResult.m) {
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
    @Override // bp9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(float f2) {
        boolean z;
        ip9 ip9Var = ((j92) this.c).L;
        if (ip9Var != null) {
            FrameLayout frameLayout = ip9Var.I;
            if (frameLayout != null) {
                frameLayout.getLocationOnScreen(new int[2]);
                if (f2 >= r3[1]) {
                    z = true;
                    ip9Var.e(z, true);
                    if (!z) {
                        return true;
                    }
                }
            }
            z = false;
            ip9Var.e(z, true);
            if (!z) {
            }
        }
        return false;
    }

    @Override // bp9
    public final void b(zs9 zs9Var, String str) {
        j92 j92Var = (j92) this.c;
        c5c c5cVar = j92Var.M;
        if (c5cVar == null) {
            hvb hvbVar = (hvb) this.b;
            c5cVar = new c5c(new e92((Object) this, (Object) hvbVar, (byte) 0), hvbVar);
            j92Var.M = c5cVar;
        }
        c5cVar.e(zs9Var, str);
    }

    @Override // bp9
    public final void c(int i) {
        ((j92) this.c).k0(74, i);
    }

    @Override // e93
    public final g93 createDataSource() {
        return new pc3((Context) this.b, ((bl4) this.c).createDataSource());
    }

    @Override // bp9
    public final void d() {
        j92 j92Var = (j92) this.c;
        dp9 dp9Var = j92Var.K;
        ip9 ip9Var = j92Var.L;
        if (ip9Var != null) {
            ro9 ro9Var = dp9Var.v3;
            int i = (ro9Var != null && ro9Var.w() && dp9Var.K4()) ? 1 : 0;
            if (ip9Var.b0 == 2) {
                ip9Var.c0 = i;
            } else {
                ip9Var.g(i, true);
            }
            if (i != 0) {
                j92Var.t0();
            }
        }
        j92Var.w0();
    }

    @Override // de2
    public final void dismiss() {
        switch (this.a) {
            case 13:
                ((ny5) this.b).v();
                break;
            default:
                ((bh3) this.c).dismiss();
                break;
        }
    }

    @Override // zv3
    public final void e() {
        ((sv3) this.c).b(((bw3) this.b).getText());
    }

    @Override // bp9
    public final void f() {
        ip9 ip9Var = ((j92) this.c).L;
        if (ip9Var != null) {
            int i = ip9Var.b0;
            if (i == 2) {
                i = 0;
            }
            ip9Var.c0 = i;
            ip9Var.e(false, false);
            ip9Var.g(2, true);
        }
    }

    @Override // bp9
    public final void g(tm9 tm9Var, boolean z) {
        ((j92) this.c).d.A0(tm9Var, z);
    }

    @Override // m5a
    public final CharSequence getContentDescription() {
        return null;
    }

    @Override // k81
    public final void i(s71 s71Var, b81 b81Var, boolean z) {
        bh3 bh3Var = (bh3) this.c;
        ah3 ah3Var = bh3Var.O1;
        if (b81Var != null) {
            ((c81) this.b).i(b81Var);
            bh3Var.V1.e();
            c81 c81Var = bh3Var.X1;
            l75[] l75VarArr = bh3Var.S1;
            ii2[] ii2VarArr = bh3Var.T1;
            ii2 ii2Var = ii2VarArr[0];
            if (ii2Var != null) {
                l75 l75Var = l75VarArr[0];
                boolean z2 = c81Var.m;
                l75Var.b = z2;
                ii2Var.c(z2, true);
            }
            ii2 ii2Var2 = ii2VarArr[1];
            if (ii2Var2 != null) {
                l75 l75Var2 = l75VarArr[1];
                boolean z3 = c81Var.n;
                l75Var2.b = z3;
                ii2Var2.c(z3, true);
            }
            ii2 ii2Var3 = ii2VarArr[2];
            if (ii2Var3 != null) {
                l75 l75Var3 = l75VarArr[2];
                boolean z4 = c81Var.o;
                l75Var3.b = z4;
                ii2Var3.c(z4, true);
            }
            ii2 ii2Var4 = ii2VarArr[3];
            if (ii2Var4 != null) {
                l75 l75Var4 = l75VarArr[3];
                boolean z5 = c81Var.p;
                l75Var4.b = z5;
                ii2Var4.c(z5, true);
            }
            ii2 ii2Var5 = ii2VarArr[4];
            if (ii2Var5 != null) {
                l75 l75Var5 = l75VarArr[4];
                boolean z6 = c81Var.q;
                l75Var5.b = z6;
                ii2Var5.c(z6, true);
            }
            bh3Var.R1.a(ah3Var.d(), true);
            ah3Var.c(true);
        }
    }

    @Override // m5a
    public final int i0() {
        return 0;
    }

    @Override // de2
    public final void j() {
        ((ny5) this.b).v();
        bw1 bw1Var = (bw1) this.c;
        bw1Var.Hc(true);
        c41.A(bw1Var, bw1Var.getMessagesController().p2(bw1Var.l6, bw1Var.c(), null), bw1Var.Da).j();
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x005e, code lost:
    
        if (r6.a(r7, r8, r0) == r5) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0060, code lost:
    
        return r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x004a, code lost:
    
        if (r8 != r5) goto L18;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    @Override // op4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(pp4 pp4Var, wy2 wy2Var) {
        vp4 vp4Var;
        int i;
        Throwable th;
        if (wy2Var instanceof vp4) {
            vp4Var = (vp4) wy2Var;
            int i2 = vp4Var.b;
            if ((i2 & TLObject.FLAG_31) != 0) {
                vp4Var.b = i2 - TLObject.FLAG_31;
                Object obj = vp4Var.a;
                i = vp4Var.b;
                Object obj2 = sz2.a;
                if (i != 0) {
                    e6f.b(obj);
                    op4 op4Var = (op4) this.b;
                    vp4Var.d = this;
                    vp4Var.e = pp4Var;
                    vp4Var.b = 1;
                    obj = fve.a(op4Var, pp4Var, vp4Var);
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            e6f.b(obj);
                            return vgc.a;
                        }
                        xob.c("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    pp4Var = vp4Var.e;
                    this = vp4Var.d;
                    e6f.b(obj);
                }
                th = (Throwable) obj;
                if (th != null) {
                    pqa pqaVar = (pqa) this.c;
                    vp4Var.d = null;
                    vp4Var.e = null;
                    vp4Var.b = 2;
                }
                return vgc.a;
            }
        }
        vp4Var = new vp4(this, wy2Var);
        Object obj3 = vp4Var.a;
        i = vp4Var.b;
        Object obj22 = sz2.a;
        if (i != 0) {
        }
        th = (Throwable) obj3;
        if (th != null) {
        }
        return vgc.a;
    }

    @Override // bp9
    public final void l() {
        j92 j92Var = (j92) this.c;
        if (j92Var.getCurrentItemTop() != j92Var.U) {
            j92Var.d.q1(j92Var, 0);
        }
        j92Var.x0();
        j92Var.s0();
    }

    @Override // bp9
    public final void m(kl0 kl0Var) {
        j92 j92Var = (j92) this.c;
        w22 w22Var = j92Var.d;
        e eVar = w22Var.k1;
        if (eVar == null || kl0Var == null || !(kl0Var.b instanceof TL_iv.pageBlockMap) || !pl.J1(eVar)) {
            return;
        }
        w22 w22Var2 = new w22(j92Var.getContext(), w22Var.k1, false, false, false, null);
        w22Var2.d3 = new aje();
        w22Var2.Q0 = true;
        w22Var2.B2.setVisibility(8);
        w22Var2.v4 = new qe((Object) j92Var, (Object) kl0Var, (Object) w22Var2, (byte) 26);
        w22Var2.v0();
        w22Var2.show();
    }

    @Override // m5a
    public final void n(boolean z, float f2) {
        wl0.i1 = f2;
        ((TextView) this.b).setText("Saturation " + (f2 * 5.0f));
        bua buaVar = ((wl0) this.c).h1;
        buaVar.N();
        buaVar.L();
    }

    @Override // de2
    public final void o() {
        ((ny5) this.b).v();
        bw1 bw1Var = (bw1) this.c;
        if (bw1Var.l6 == 0 || bw1Var.g4 == 3) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", bw1Var.l6);
        if (bw1Var.c() != 0) {
            bundle.putLong("topic_id", bw1Var.c());
        }
        bw1Var.presentFragment(new r19(bundle, bw1Var.Da));
    }

    @Override // bp9
    public final void onContentChanged() {
        j92 j92Var = (j92) this.c;
        ip9 ip9Var = j92Var.L;
        if (ip9Var != null) {
            ip9Var.setSendLoading(j92Var.K.o3());
        }
        j92Var.r0(true);
        j92Var.v0();
        z82 z82Var = j92Var.m0;
        pl.r(z82Var);
        pl.f3(z82Var, 1000L);
    }

    @Override // de2
    public final void p() {
        int i;
        ((ny5) this.b).v();
        bw1 bw1Var = (bw1) this.c;
        i = ((e) bw1Var).currentAccount;
        SharedPreferences sharedPreferences = kh7.s1(i).Z3;
        boolean z = sharedPreferences.getBoolean("sound_enabled_" + qv7.p(bw1Var.l6, bw1Var.c(), false), true);
        boolean z2 = !z;
        sharedPreferences.edit().putBoolean("sound_enabled_" + qv7.p(bw1Var.l6, bw1Var.c(), false), z2).apply();
        if (c41.a(bw1Var)) {
            c41.S(z ? 1 : 0, bw1Var.getResourceProvider(), bw1Var).j();
        }
        bw1Var.zd(false);
    }

    @Override // de2
    public final void r(int i) {
        ((ny5) this.b).v();
        bw1 bw1Var = (bw1) this.c;
        if (i != 0) {
            bw1Var.getNotificationsController().H(bw1Var.l6, i, bw1Var.c());
            if (c41.a(bw1Var)) {
                c41.z(bw1Var, 5, i, bw1Var.getResourceProvider()).j();
                return;
            }
            return;
        }
        if (bw1Var.getMessagesController().p2(bw1Var.l6, bw1Var.c(), null)) {
            bw1Var.Hc(true);
        }
        if (c41.a(bw1Var)) {
            c41.z(bw1Var, 4, i, bw1Var.getResourceProvider()).j();
        }
    }

    @Override // bp9
    public final void t(int i) {
        j92 j92Var = (j92) this.c;
        j92Var.d.q1(j92Var, i);
        j92Var.x0();
        j92Var.s0();
    }

    @Override // bp9
    public final void u(cp9 cp9Var, View view) {
        j92 j92Var = (j92) this.c;
        ny5 ny5Var = new ny5(j92Var, (hvb) this.b, view, false, false, true);
        ny5Var.g0 = true;
        e eVar = j92Var.d.k1;
        j92Var.getContext();
        j92Var.T = qp9.b(ny5Var, eVar, cp9Var, true);
    }

    public final cj0 v() {
        if (((nv8) this.b) != null) {
            return new cj0(this);
        }
        b8d.i("ProductDetails is required for constructing ProductDetailsParams.");
        return null;
    }

    public final boolean w(int i) {
        return ((nn4) this.b).a.get(i);
    }

    @Override // p48
    public final Object y(Uri uri, k93 k93Var) {
        lj4 lj4Var = (lj4) ((p48) this.b).y(uri, k93Var);
        List list = (List) this.c;
        return (list == null || list.isEmpty()) ? lj4Var : (lj4) lj4Var.a(list);
    }

    @Override // bp9
    public final void z() {
        ip9 ip9Var = ((j92) this.c).L;
        if (ip9Var != null) {
            ip9Var.e(false, true);
            int i = ip9Var.c0;
            ip9Var.g(i != 2 ? i : 0, true);
        }
    }

    @Override // k81
    public final void G() {
    }

    @Override // k81
    public final void clear() {
    }

    @Override // de2
    public final void h() {
    }

    @Override // m5a
    public final void x() {
    }

    public /* synthetic */ y17(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public /* synthetic */ y17(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public y17(byte b) {
        this.a = b;
        switch (b) {
            case 6:
                this.b = ByteBuffer.allocateDirect(500);
                break;
            case 25:
                this.b = new HashMap();
                this.c = gm2.b;
                break;
            default:
                this.b = DesugarCollections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap()));
                this.c = new hfd(this);
                break;
        }
    }

    public y17(EditText editText, byte b) {
        this.a = b;
        switch (b) {
            case 24:
                this.b = editText;
                f14 f14Var = new f14(editText);
                this.c = f14Var;
                editText.addTextChangedListener(f14Var);
                if (pz3.b == null) {
                    synchronized (pz3.a) {
                        if (pz3.b == null) {
                            pz3 pz3Var = new pz3();
                            try {
                                pz3.c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, pz3.class.getClassLoader());
                            } catch (Throwable unused) {
                            }
                            pz3.b = pz3Var;
                        }
                    }
                }
                editText.setEditableFactory(pz3.b);
                return;
            default:
                this.b = editText;
                or3 or3Var = new or3();
                or3Var.a = new y17(editText, (byte) 24);
                this.c = or3Var;
                return;
        }
    }

    public y17(Context context, byte b) {
        this.a = b;
        switch (b) {
            case 20:
                bl4 bl4Var = new bl4((byte) 5);
                this.b = context.getApplicationContext();
                this.c = bl4Var;
                break;
            default:
                this.b = context;
                this.c = new qc((byte) 1);
                break;
        }
    }

    public y17(nn4 nn4Var, SparseArray sparseArray) {
        this.a = (byte) 3;
        this.b = nn4Var;
        SparseBooleanArray sparseBooleanArray = nn4Var.a;
        SparseArray sparseArray2 = new SparseArray(sparseBooleanArray.size());
        for (int i = 0; i < sparseBooleanArray.size(); i++) {
            int a = nn4Var.a(i);
            ck ckVar = (ck) sparseArray.get(a);
            ckVar.getClass();
            sparseArray2.append(a, ckVar);
        }
        this.c = sparseArray2;
    }

    public y17(String str) {
        this.a = (byte) 26;
        this.c = null;
        this.b = str;
    }

    public /* synthetic */ y17(byte b, boolean z) {
        this.a = b;
    }

    public y17(cc3 cc3Var) {
        this.a = (byte) 21;
        this.b = cc3Var;
        this.c = new AtomicBoolean(false);
    }
}
