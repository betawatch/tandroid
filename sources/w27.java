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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class w27 implements le2, aq9, m93, v81, fw3, s58, up4 {
    public static ccd e;
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public static final Object d = new Object();
    public static final Status f = new Status(8, "The connection to Google Play services was lost", null, null);

    public w27(Context context, String str, ComponentName componentName, PendingIntent pendingIntent, Bundle bundle) {
        m27 m27Var;
        this.a = (byte) 0;
        ComponentName componentName2 = null;
        if (TextUtils.isEmpty(str)) {
            ih6.i("tag must not be null or empty");
            throw null;
        }
        if (componentName == null) {
            int i = u57.b;
            Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
            intent.setPackage(context.getPackageName());
            List<ResolveInfo> queryBroadcastReceivers = context.getPackageManager().queryBroadcastReceivers(intent, 0);
            if (queryBroadcastReceivers.size() == 1) {
                ActivityInfo activityInfo = queryBroadcastReceivers.get(0).activityInfo;
                componentName2 = new ComponentName(activityInfo.packageName, activityInfo.name);
            } else if (queryBroadcastReceivers.size() > 1) {
                hod.f("MediaButtonReceiver", "More than one BroadcastReceiver that handles android.intent.action.MEDIA_BUTTON was found, returning null.");
            }
            componentName = componentName2;
            if (componentName == null) {
                hod.e("MediaSessionCompat", "Couldn't find a unique registered media button receiver in the given context.");
            }
        }
        if (componentName != null && pendingIntent == null) {
            Intent intent2 = new Intent("android.intent.action.MEDIA_BUTTON");
            intent2.setComponent(componentName);
            pendingIntent = PendingIntent.getBroadcast(context, 0, intent2, Build.VERSION.SDK_INT >= 31 ? 33554432 : 0);
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 37) {
            m27Var = new r27(context, str, bundle);
            this.b = m27Var;
        } else if (i2 >= 29) {
            m27Var = new p27(context, str, bundle);
            this.b = m27Var;
        } else if (i2 >= 28) {
            m27Var = new n27(context, str, bundle);
            this.b = m27Var;
        } else {
            m27Var = new m27(context, str, bundle);
            this.b = m27Var;
        }
        Looper myLooper = Looper.myLooper();
        O(new g27((byte) 0), new Handler(myLooper == null ? Looper.getMainLooper() : myLooper));
        m27Var.a.setMediaButtonReceiver(pendingIntent);
        this.c = new dd3(context, this);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0047 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0042 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static w27 d(Context context) {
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
            return new w27(fileChannel, fileLock, false, (byte) 17);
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

    public static Task e(Context context, Intent intent, boolean z) {
        ccd ccdVar;
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Binding to service");
        }
        synchronized (d) {
            ccdVar = e;
            if (ccdVar == null) {
                ccdVar = new ccd(context);
                e = ccdVar;
            }
        }
        if (!z) {
            return ccdVar.b(intent).continueWith(new sc((byte) 1), new fu3((byte) 22));
        }
        if (mga.E().K(context)) {
            frd.c(context, ccdVar, intent);
        } else {
            ccdVar.b(intent);
        }
        return Tasks.forResult(-1);
    }

    public static pm2 u(pm2 pm2Var, List list) {
        pm2Var.getClass();
        Map map = pm2Var.a;
        HashMap hashMap = new HashMap(map);
        HashSet hashSet = new HashSet(list);
        for (String str : map.keySet()) {
            if (!hashSet.contains(str)) {
                hashMap.remove(str);
            }
        }
        return new pm2(hashMap);
    }

    public final la4 A(Object... objArr) {
        Constructor a;
        synchronized (((AtomicBoolean) this.c)) {
            if (!((AtomicBoolean) this.c).get()) {
                try {
                    try {
                        a = ((kc3) this.b).a();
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
            return (la4) a.newInstance(objArr);
        } catch (Exception e3) {
            fu3.e("Unexpected error creating extractor", e3);
            return null;
        }
    }

    public final KeyListener B(KeyListener keyListener) {
        if (keyListener instanceof NumberKeyListener) {
            return keyListener;
        }
        if (keyListener instanceof zz3) {
            return keyListener;
        }
        if (keyListener == null) {
            return null;
        }
        return keyListener instanceof NumberKeyListener ? keyListener : new zz3(keyListener);
    }

    @Override // aq9
    public final void D(bq9 bq9Var, View view) {
        q92 q92Var = (q92) this.c;
        uz5 uz5Var = new uz5(q92Var, (ewb) this.b, view, false, false, true);
        uz5Var.h0 = true;
        e eVar = q92Var.d.k1;
        q92Var.getContext();
        q92Var.T = pq9.b(uz5Var, eVar, bq9Var, true);
    }

    @Override // aq9
    public final void E() {
        hq9 hq9Var = ((q92) this.c).L;
        if (hq9Var != null) {
            hq9Var.e(false, true);
            int i = hq9Var.c0;
            hq9Var.g(i != 2 ? i : 0, true);
        }
    }

    public final void F(AttributeSet attributeSet, int i) {
        TypedArray obtainStyledAttributes = ((EditText) this.b).getContext().obtainStyledAttributes(attributeSet, u99.i, i, 0);
        try {
            boolean z = obtainStyledAttributes.hasValue(14) ? obtainStyledAttributes.getBoolean(14, true) : true;
            obtainStyledAttributes.recycle();
            P(z);
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }

    public final wz3 G(InputConnection inputConnection, EditorInfo editorInfo) {
        InputConnection inputConnection2;
        dd3 dd3Var = (dd3) this.c;
        if (inputConnection == null) {
            inputConnection2 = null;
        } else {
            w27 w27Var = (w27) dd3Var.b;
            if (!(inputConnection instanceof wz3)) {
                inputConnection = new wz3((EditText) w27Var.b, inputConnection, editorInfo);
            }
            inputConnection2 = inputConnection;
        }
        return (wz3) inputConnection2;
    }

    public final void H(pm2 pm2Var) {
        for (Map.Entry entry : new HashMap((HashMap) this.b).entrySet()) {
            if (entry.getKey() != null) {
                odc.d();
                return;
            } else {
                List list = (List) entry.getValue();
                if (!u(pm2Var, list).equals(u((pm2) this.c, list))) {
                    throw null;
                }
            }
        }
        this.c = pm2Var;
    }

    public final void I(long j, byte[] bArr) {
        char c;
        long j2;
        int i = ru7.t2;
        b40 b40Var = (b40) this.c;
        if (b40Var.g) {
            b40Var.g = false;
            b40Var.b.i();
            return;
        }
        p40 p40Var = b40Var.b;
        p40Var.getClass();
        p40.s();
        n40 n40Var = p40Var.z;
        mx6 mx6Var = null;
        File file = (p40Var.G != 5 || n40Var == null) ? null : n40Var.b;
        ft6 ft6Var = (ft6) this.b;
        if (file == null) {
            IllegalStateException illegalStateException = new IllegalStateException("Preview file is unavailable");
            MediaController mediaController = ft6Var.a;
            ConcurrentHashMap concurrentHashMap = MediaController.J1;
            lf4.e("AudioRecorderV2 failed", illegalStateException);
            ru7.f(mediaController.g1).k(ru7.o2, Integer.valueOf(mediaController.f1));
            mediaController.t(false);
            return;
        }
        MediaController mediaController2 = ft6Var.a;
        mediaController2.h1 = file;
        mediaController2.i1 = j;
        mediaController2.F0(file, j, bArr);
        mx6 mx6Var2 = mediaController2.C1;
        mediaController2.C1 = null;
        ru7.f(mediaController2.g1).k(ru7.q2, new Object[0]);
        int i2 = mediaController2.g1;
        if (mx6Var2 != null) {
            ru7.f(i2).k(i, Integer.valueOf(mediaController2.f1), mediaController2.e1, file.getAbsolutePath(), Boolean.TRUE, Float.valueOf(mx6Var2.d), Float.valueOf(mx6Var2.e));
        } else {
            rx6 d0 = rx6.d0(i2);
            long j3 = mediaController2.j1;
            long j4 = mediaController2.k1;
            String absolutePath = file.getAbsolutePath();
            boolean z = mediaController2.A1;
            if (mediaController2.e1 == null) {
                c = 2;
                j2 = j3;
            } else {
                mx6Var = new mx6();
                mx6Var.a = absolutePath;
                c = 2;
                j2 = j3;
                mx6Var.b = mediaController2.i1;
                mx6Var.c = z;
                mx6Var.d = 0.0f;
                mx6Var.e = 1.0f;
            }
            d0.E1(j2, j4, mx6Var);
            ru7 f2 = ru7.f(mediaController2.g1);
            Integer valueOf = Integer.valueOf(mediaController2.f1);
            TLRPC.TL_document tL_document = mediaController2.e1;
            String absolutePath2 = file.getAbsolutePath();
            Object[] objArr = new Object[3];
            objArr[0] = valueOf;
            objArr[1] = tL_document;
            objArr[c] = absolutePath2;
            f2.k(i, objArr);
        }
        if (mx6Var2 == null) {
            mediaController2.X(false);
            MediaController.i0(false);
        }
    }

    @Override // aq9
    public final uz5 J(View view) {
        q92 q92Var = (q92) this.c;
        uz5 uz5Var = new uz5(q92Var, (ewb) this.b, view, false, false, true);
        q92Var.T = uz5Var;
        return uz5Var;
    }

    public final void K(hr4 hr4Var) {
        jk0 jk0Var = (jk0) this.c;
        q79 q79Var = (q79) this.b;
        int i = hr4Var.b;
        if (i == 0) {
            jk0Var.execute(new jzd(q79Var, hr4Var.a, (byte) 3));
        } else {
            jk0Var.execute(new ow(q79Var, i));
        }
    }

    @Override // aq9
    public final void L() {
        q92 q92Var = (q92) this.c;
        q92Var.u0();
        q92Var.v0();
    }

    public final Task M(Intent intent) {
        String stringExtra = intent.getStringExtra("gcm.rawData64");
        if (stringExtra != null) {
            intent.putExtra("rawData", Base64.decode(stringExtra, 0));
            intent.removeExtra("gcm.rawData64");
        }
        Context context = (Context) this.b;
        sc scVar = (sc) this.c;
        boolean z = a5f.a() && context.getApplicationInfo().targetSdkVersion >= 26;
        boolean z2 = (intent.getFlags() & TLObject.FLAG_28) != 0;
        return (!z || z2) ? Tasks.call(scVar, new p93(context, intent, (byte) 4)).continueWithTask(scVar, new uh((Object) context, (Object) intent, z2, (byte) 7)) : e(context, intent, z2);
    }

    public final void N() {
        try {
            ((FileLock) this.c).release();
            ((FileChannel) this.b).close();
        } catch (IOException e2) {
            Log.e("CrossProcessLock", "encountered error while releasing, ignoring", e2);
        }
    }

    public final void O(j27 j27Var, Handler handler) {
        m27 m27Var = (m27) this.b;
        synchronized (m27Var.d) {
            m27Var.l = j27Var;
            m27Var.a.setCallback((i27) j27Var.e, handler);
            j27Var.d0(m27Var, handler);
        }
    }

    public final void P(boolean z) {
        m14 m14Var = (m14) ((w27) ((dd3) this.c).b).c;
        if (m14Var.c != z) {
            if (m14Var.b != null) {
                rz3 a = rz3.a();
                l14 l14Var = m14Var.b;
                a.getClass();
                i5f.a(l14Var, "initCallback cannot be null");
                ReentrantReadWriteLock reentrantReadWriteLock = a.a;
                reentrantReadWriteLock.writeLock().lock();
                try {
                    a.b.remove(l14Var);
                } finally {
                    reentrantReadWriteLock.writeLock().unlock();
                }
            }
            m14Var.c = z;
            if (z) {
                m14.a(m14Var.a, rz3.a().b());
            }
        }
    }

    public final void Q(wy6 wy6Var) {
        m27 m27Var = (m27) this.b;
        m27Var.i = wy6Var;
        MediaSession mediaSession = m27Var.a;
        Bundle bundle = wy6Var.a;
        MediaMetadata mediaMetadata = wy6Var.b;
        if (mediaMetadata == null) {
            MediaMetadata.Builder builder = new MediaMetadata.Builder();
            try {
                for (String str : bundle.keySet()) {
                    Integer num = (Integer) wy6.c.get(str);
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
                hod.g("MediaMetadata", "Failed to convert MediaMetadataCompat to MediaMetadata", e2);
            }
            mediaMetadata = builder.build();
            wy6Var.b = mediaMetadata;
        }
        mediaSession.setMetadata(mediaMetadata);
    }

    @Override // aq9
    public final void R(zp9 zp9Var, View view) {
        q92 q92Var = (q92) this.c;
        uz5 uz5Var = new uz5(q92Var, (ewb) this.b, view, false, false, true);
        uz5Var.h0 = true;
        q92Var.T = pq9.c(uz5Var, q92Var.d.k1, q92Var.getContext(), (ewb) this.b, zp9Var, true);
    }

    public final void S(jn8 jn8Var) {
        RemoteCallbackList remoteCallbackList;
        m27 m27Var = (m27) this.b;
        m27Var.g = jn8Var;
        synchronized (m27Var.d) {
            int beginBroadcast = m27Var.f.beginBroadcast() - 1;
            while (true) {
                remoteCallbackList = m27Var.f;
                if (beginBroadcast < 0) {
                    break;
                }
                try {
                    ((vp5) remoteCallbackList.getBroadcastItem(beginBroadcast)).j(jn8Var);
                } catch (RemoteException | SecurityException e2) {
                    hod.d("MediaSessionCompat", "Dead object in setPlaybackState.", e2);
                }
                beginBroadcast--;
            }
            remoteCallbackList.finishBroadcast();
        }
        MediaSession mediaSession = m27Var.a;
        PlaybackState playbackState = jn8Var.x;
        if (playbackState == null) {
            PlaybackState.Builder builder = new PlaybackState.Builder();
            builder.setState(jn8Var.a, jn8Var.b, jn8Var.d, jn8Var.n);
            builder.setBufferedPosition(jn8Var.c);
            builder.setActions(jn8Var.e);
            builder.setErrorMessage(jn8Var.h);
            for (in8 in8Var : jn8Var.r) {
                in8Var.getClass();
                PlaybackState.CustomAction.Builder builder2 = new PlaybackState.CustomAction.Builder(in8Var.a, in8Var.b, in8Var.c);
                builder2.setExtras(in8Var.d);
                PlaybackState.CustomAction build = builder2.build();
                if (build != null) {
                    builder.addCustomAction(build);
                }
            }
            builder.setActiveQueueItemId(jn8Var.s);
            builder.setExtras(jn8Var.w);
            playbackState = builder.build();
            jn8Var.x = playbackState;
        }
        mediaSession.setPlaybackState(playbackState);
    }

    public final void T(ow8 ow8Var) {
        this.b = ow8Var;
        if (ow8Var.a() != null) {
            ow8Var.a().getClass();
            String str = ow8Var.a().d;
            if (str != null) {
                this.c = str;
            }
        }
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
                long j = ((u27) obj).b;
                if (hashSet.contains(Long.valueOf(j))) {
                    hod.d("MediaSessionCompat", xz6.n(j, "Found duplicate queue id: "), new IllegalArgumentException("id of each queue item should be unique"));
                }
                hashSet.add(Long.valueOf(j));
            }
        }
        m27 m27Var = (m27) this.b;
        MediaSession mediaSession = m27Var.a;
        m27Var.h = arrayList;
        if (arrayList == null) {
            mediaSession.setQueue(null);
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            u27 u27Var = (u27) obj2;
            MediaSession.QueueItem queueItem = u27Var.c;
            if (queueItem == null) {
                MediaSession.QueueItem queueItem2 = new MediaSession.QueueItem(u27Var.a.a(), u27Var.b);
                u27Var.c = queueItem2;
                queueItem = queueItem2;
            }
            arrayList2.add(queueItem);
        }
        mediaSession.setQueue(arrayList2);
    }

    public final void V(ArrayList arrayList) {
        ly7 ly7Var;
        for (int i = 0; i < arrayList.size(); i++) {
            if (((ky7) arrayList.get(i)).a == 1) {
                try {
                    ly7Var = new ly7((ky7) arrayList.get(i));
                } catch (jy7 unused) {
                    ly7Var = null;
                }
                this.c = ly7Var;
            }
        }
    }

    public final void W() {
        boolean f2;
        Set set = (Set) this.b;
        for (BasePendingResult basePendingResult : (BasePendingResult[]) set.toArray(new BasePendingResult[0])) {
            basePendingResult.g.set(null);
            synchronized (basePendingResult.a) {
                if (((p55) basePendingResult.c.get()) == null || !basePendingResult.m) {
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
    @Override // aq9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(float f2) {
        boolean z;
        hq9 hq9Var = ((q92) this.c).L;
        if (hq9Var != null) {
            FrameLayout frameLayout = hq9Var.I;
            if (frameLayout != null) {
                frameLayout.getLocationOnScreen(new int[2]);
                if (f2 >= r3[1]) {
                    z = true;
                    hq9Var.e(z, true);
                    if (!z) {
                        return true;
                    }
                }
            }
            z = false;
            hq9Var.e(z, true);
            if (!z) {
            }
        }
        return false;
    }

    @Override // aq9
    public final void b(xt9 xt9Var, String str) {
        q92 q92Var = (q92) this.c;
        x5c x5cVar = q92Var.M;
        if (x5cVar == null) {
            ewb ewbVar = (ewb) this.b;
            x5cVar = new x5c(new l92((Object) this, (Object) ewbVar, (byte) 0), ewbVar);
            q92Var.M = x5cVar;
        }
        x5cVar.e(xt9Var, str);
    }

    @Override // aq9
    public final void c(int i) {
        ((q92) this.c).k0(74, i);
    }

    @Override // m93
    public final o93 createDataSource() {
        return new xc3((Context) this.b, ((hl4) this.c).createDataSource());
    }

    @Override // le2
    public final void dismiss() {
        switch (this.a) {
            case 12:
                ((uz5) this.b).v();
                break;
            default:
                ((mh3) this.c).dismiss();
                break;
        }
    }

    @Override // aq9
    public final void f() {
        q92 q92Var = (q92) this.c;
        cq9 cq9Var = q92Var.K;
        hq9 hq9Var = q92Var.L;
        if (hq9Var != null) {
            qp9 qp9Var = cq9Var.w3;
            int i = (qp9Var != null && qp9Var.w() && cq9Var.L4()) ? 1 : 0;
            if (hq9Var.b0 == 2) {
                hq9Var.c0 = i;
            } else {
                hq9Var.g(i, true);
            }
            if (i != 0) {
                q92Var.t0();
            }
        }
        q92Var.w0();
    }

    @Override // aq9
    public final void g() {
        hq9 hq9Var = ((q92) this.c).L;
        if (hq9Var != null) {
            int i = hq9Var.b0;
            if (i == 2) {
                i = 0;
            }
            hq9Var.c0 = i;
            hq9Var.e(false, false);
            hq9Var.g(2, true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x00a1, code lost:
    
        if (r11 != r3) goto L44;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:56:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0090  */
    @Override // up4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(vp4 vp4Var, dz2 dz2Var) {
        cq4 cq4Var;
        int i;
        Throwable th;
        iq4 iq4Var;
        int i2;
        fq4 fq4Var;
        byte b = this.a;
        mhc mhcVar = mhc.a;
        Object obj = zz2.a;
        switch (b) {
            case 28:
                if (dz2Var instanceof cq4) {
                    cq4Var = (cq4) dz2Var;
                    int i3 = cq4Var.b;
                    if ((i3 & TLObject.FLAG_31) != 0) {
                        cq4Var.b = i3 - TLObject.FLAG_31;
                        Object obj2 = cq4Var.a;
                        i = cq4Var.b;
                        if (i != 0) {
                            w6f.b(obj2);
                            up4 up4Var = (up4) this.b;
                            cq4Var.d = this;
                            cq4Var.e = vp4Var;
                            cq4Var.b = 1;
                            obj2 = vve.a(up4Var, vp4Var, cq4Var);
                            break;
                        } else {
                            if (i != 1) {
                                if (i == 2) {
                                    w6f.b(obj2);
                                    return mhcVar;
                                }
                                xpb.d("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            vp4Var = cq4Var.e;
                            this = cq4Var.d;
                            w6f.b(obj2);
                        }
                        th = (Throwable) obj2;
                        if (th != null) {
                            return mhcVar;
                        }
                        rra rraVar = (rra) this.c;
                        cq4Var.d = null;
                        cq4Var.e = null;
                        cq4Var.b = 2;
                        if (rraVar.a(vp4Var, th, cq4Var) != obj) {
                            return mhcVar;
                        }
                        return obj;
                    }
                }
                cq4Var = new cq4(this, dz2Var);
                Object obj22 = cq4Var.a;
                i = cq4Var.b;
                if (i != 0) {
                }
                th = (Throwable) obj22;
                if (th != null) {
                }
            default:
                if (dz2Var instanceof iq4) {
                    iq4Var = (iq4) dz2Var;
                    int i4 = iq4Var.b;
                    if ((i4 & TLObject.FLAG_31) != 0) {
                        iq4Var.b = i4 - TLObject.FLAG_31;
                        Object obj3 = iq4Var.a;
                        i2 = iq4Var.b;
                        if (i2 != 0) {
                            w6f.b(obj3);
                            bq4 bq4Var = (bq4) this.b;
                            fq4 fq4Var2 = new fq4((ca3) this.c, vp4Var);
                            try {
                                iq4Var.d = fq4Var2;
                                iq4Var.b = 1;
                                return bq4Var.i(fq4Var2, iq4Var) == obj ? obj : mhcVar;
                            } catch (j1 e2) {
                                e = e2;
                                fq4Var = fq4Var2;
                            }
                        } else {
                            if (i2 != 1) {
                                xpb.d("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            fq4Var = iq4Var.d;
                            try {
                                w6f.b(obj3);
                                return mhcVar;
                            } catch (j1 e3) {
                                e = e3;
                            }
                        }
                        if (e.a != fq4Var) {
                            return mhcVar;
                        }
                        throw e;
                    }
                }
                iq4Var = new iq4(this, dz2Var);
                Object obj32 = iq4Var.a;
                i2 = iq4Var.b;
                if (i2 != 0) {
                }
                if (e.a != fq4Var) {
                }
        }
    }

    @Override // aq9
    public final void j(pn9 pn9Var, boolean z) {
        ((q92) this.c).d.A0(pn9Var, z);
    }

    @Override // v81
    public final void k(c81 c81Var, l81 l81Var, boolean z) {
        mh3 mh3Var = (mh3) this.c;
        lh3 lh3Var = mh3Var.O1;
        if (l81Var != null) {
            ((m81) this.b).i(l81Var);
            mh3Var.V1.e();
            m81 m81Var = mh3Var.X1;
            v85[] v85VarArr = mh3Var.S1;
            ri2[] ri2VarArr = mh3Var.T1;
            ri2 ri2Var = ri2VarArr[0];
            if (ri2Var != null) {
                v85 v85Var = v85VarArr[0];
                boolean z2 = m81Var.m;
                v85Var.b = z2;
                ri2Var.c(z2, true);
            }
            ri2 ri2Var2 = ri2VarArr[1];
            if (ri2Var2 != null) {
                v85 v85Var2 = v85VarArr[1];
                boolean z3 = m81Var.n;
                v85Var2.b = z3;
                ri2Var2.c(z3, true);
            }
            ri2 ri2Var3 = ri2VarArr[2];
            if (ri2Var3 != null) {
                v85 v85Var3 = v85VarArr[2];
                boolean z4 = m81Var.o;
                v85Var3.b = z4;
                ri2Var3.c(z4, true);
            }
            ri2 ri2Var4 = ri2VarArr[3];
            if (ri2Var4 != null) {
                v85 v85Var4 = v85VarArr[3];
                boolean z5 = m81Var.p;
                v85Var4.b = z5;
                ri2Var4.c(z5, true);
            }
            ri2 ri2Var5 = ri2VarArr[4];
            if (ri2Var5 != null) {
                v85 v85Var5 = v85VarArr[4];
                boolean z6 = m81Var.q;
                v85Var5.b = z6;
                ri2Var5.c(z6, true);
            }
            mh3Var.R1.a(lh3Var.d(), true);
            lh3Var.c(true);
        }
    }

    @Override // fw3
    public final void l() {
        ((yv3) this.c).b(((hw3) this.b).getText());
    }

    @Override // le2
    public final void m() {
        ((uz5) this.b).v();
        hw1 hw1Var = (hw1) this.c;
        hw1Var.Jc(true);
        m41.A(hw1Var, hw1Var.getMessagesController().p2(hw1Var.l6, hw1Var.c(), null), hw1Var.Ha).j();
    }

    @Override // le2
    public final void n() {
        ((uz5) this.b).v();
        hw1 hw1Var = (hw1) this.c;
        if (hw1Var.l6 == 0 || hw1Var.g4 == 3) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", hw1Var.l6);
        if (hw1Var.c() != 0) {
            bundle.putLong("topic_id", hw1Var.c());
        }
        hw1Var.presentFragment(new z29(bundle, hw1Var.Ha));
    }

    public final nj0 o() {
        if (((ow8) this.b) != null) {
            return new nj0(this);
        }
        t8d.i("ProductDetails is required for constructing ProductDetailsParams.");
        return null;
    }

    @Override // aq9
    public final void onContentChanged() {
        q92 q92Var = (q92) this.c;
        hq9 hq9Var = q92Var.L;
        if (hq9Var != null) {
            hq9Var.setSendLoading(q92Var.K.p3());
        }
        q92Var.r0(true);
        q92Var.v0();
        g92 g92Var = q92Var.m0;
        am.r(g92Var);
        am.g3(g92Var, 1000L);
    }

    public final boolean p(int i) {
        return ((sn4) this.b).a.get(i);
    }

    @Override // le2
    public final void q() {
        int i;
        ((uz5) this.b).v();
        hw1 hw1Var = (hw1) this.c;
        i = ((e) hw1Var).currentAccount;
        SharedPreferences sharedPreferences = li7.s1(i).Z3;
        boolean z = sharedPreferences.getBoolean("sound_enabled_" + pw7.p(hw1Var.l6, hw1Var.c(), false), true);
        boolean z2 = !z;
        sharedPreferences.edit().putBoolean("sound_enabled_" + pw7.p(hw1Var.l6, hw1Var.c(), false), z2).apply();
        if (m41.a(hw1Var)) {
            m41.S(z ? 1 : 0, hw1Var.getResourceProvider(), hw1Var).j();
        }
        hw1Var.Bd(false);
    }

    public final void r() {
        String str = (String) this.b;
        try {
            new File((File) ((qg4) this.c).c, str).createNewFile();
        } catch (IOException e2) {
            Log.e("FirebaseCrashlytics", "Error creating marker: ".concat(str), e2);
        }
    }

    @Override // le2
    public final void s(int i) {
        ((uz5) this.b).v();
        hw1 hw1Var = (hw1) this.c;
        if (i != 0) {
            hw1Var.getNotificationsController().H(hw1Var.l6, i, hw1Var.c());
            if (m41.a(hw1Var)) {
                m41.z(hw1Var, 5, i, hw1Var.getResourceProvider()).j();
                return;
            }
            return;
        }
        if (hw1Var.getMessagesController().p2(hw1Var.l6, hw1Var.c(), null)) {
            hw1Var.Jc(true);
        }
        if (m41.a(hw1Var)) {
            m41.z(hw1Var, 4, i, hw1Var.getResourceProvider()).j();
        }
    }

    @Override // aq9
    public final void t() {
        q92 q92Var = (q92) this.c;
        if (q92Var.getCurrentItemTop() != q92Var.U) {
            q92Var.d.q1(q92Var, 0);
        }
        q92Var.x0();
        q92Var.s0();
    }

    @Override // aq9
    public final void v(wl0 wl0Var) {
        q92 q92Var = (q92) this.c;
        b32 b32Var = q92Var.d;
        e eVar = b32Var.k1;
        if (eVar == null || wl0Var == null || !(wl0Var.b instanceof TL_iv.pageBlockMap) || !am.K1(eVar)) {
            return;
        }
        b32 b32Var2 = new b32(q92Var.getContext(), b32Var.k1, false, false, false, null);
        b32Var2.d3 = new rje();
        b32Var2.Q0 = true;
        b32Var2.B2.setVisibility(8);
        b32Var2.v4 = new bf((Object) q92Var, (Object) wl0Var, (Object) b32Var2, (byte) 26);
        b32Var2.v0();
        b32Var2.show();
    }

    @Override // s58
    public final Object w(Uri uri, s93 s93Var) {
        sj4 sj4Var = (sj4) ((s58) this.b).w(uri, s93Var);
        List list = (List) this.c;
        return (list == null || list.isEmpty()) ? sj4Var : (sj4) sj4Var.a(list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v8, types: [java.util.List] */
    public final ArrayList x() {
        ?? arrayList;
        ArrayList arrayList2 = new ArrayList();
        ou9 ou9Var = (ou9) this.c;
        Context context = (Context) this.b;
        Class cls = (Class) ou9Var.b;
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
            arrayList2.add(new rs2((String) it.next(), (byte) 0));
        }
        return arrayList2;
    }

    @Override // aq9
    public final void y(int i) {
        q92 q92Var = (q92) this.c;
        q92Var.d.q1(q92Var, i);
        q92Var.x0();
        q92Var.s0();
    }

    @Override // v81
    public final void clear() {
    }

    @Override // le2
    public final void h() {
    }

    @Override // v81
    public final void z() {
    }

    public /* synthetic */ w27(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public /* synthetic */ w27(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public w27(byte b) {
        this.a = b;
        switch (b) {
            case 6:
                this.b = ByteBuffer.allocateDirect(500);
                break;
            case 24:
                this.b = new HashMap();
                this.c = pm2.b;
                break;
            default:
                this.b = DesugarCollections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap()));
                this.c = new zfd(this);
                break;
        }
    }

    public w27(EditText editText, byte b) {
        this.a = b;
        switch (b) {
            case 23:
                this.b = editText;
                m14 m14Var = new m14(editText);
                this.c = m14Var;
                editText.addTextChangedListener(m14Var);
                if (vz3.b == null) {
                    synchronized (vz3.a) {
                        if (vz3.b == null) {
                            vz3 vz3Var = new vz3();
                            try {
                                vz3.c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, vz3.class.getClassLoader());
                            } catch (Throwable unused) {
                            }
                            vz3.b = vz3Var;
                        }
                    }
                }
                editText.setEditableFactory(vz3.b);
                return;
            default:
                this.b = editText;
                this.c = new dd3(editText);
                return;
        }
    }

    public w27(Context context, byte b) {
        this.a = b;
        switch (b) {
            case 19:
                hl4 hl4Var = new hl4((byte) 5);
                this.b = context.getApplicationContext();
                this.c = hl4Var;
                break;
            default:
                this.b = context;
                this.c = new sc((byte) 1);
                break;
        }
    }

    public w27(sn4 sn4Var, SparseArray sparseArray) {
        this.a = (byte) 3;
        this.b = sn4Var;
        SparseBooleanArray sparseBooleanArray = sn4Var.a;
        SparseArray sparseArray2 = new SparseArray(sparseBooleanArray.size());
        for (int i = 0; i < sparseBooleanArray.size(); i++) {
            int a = sn4Var.a(i);
            nk nkVar = (nk) sparseArray.get(a);
            nkVar.getClass();
            sparseArray2.append(a, nkVar);
        }
        this.c = sparseArray2;
    }

    public w27(String str) {
        this.a = (byte) 25;
        this.c = null;
        this.b = str;
    }

    public /* synthetic */ w27(byte b, boolean z) {
        this.a = b;
    }

    public w27(kc3 kc3Var) {
        this.a = (byte) 20;
        this.b = kc3Var;
        this.c = new AtomicBoolean(false);
    }
}
