// default package

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.RectF;
import android.media.MediaMetadata;
import android.media.session.MediaSession;
import android.net.Uri;
import android.os.BadParcelableException;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.SystemClock;
import android.os.Trace;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.MediaSessionCompat$QueueItem;
import android.text.Editable;
import android.text.TextUtils;
import android.util.Log;
import android.util.TypedValue;
import android.view.Choreographer;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.cast.CastDevice;
import com.google.android.gms.tasks.Tasks;
import java.io.EOFException;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public class z17 implements cf6, q22, veb, ya9, qf8 {
    public static int e;
    public static volatile z17 f;
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;
    public static final Object h = new Object();
    public static final p03 n = new p03(0);
    public static final ta r = new ta(29);
    public static final g23 s = new g23();
    public static final byte[] w = new byte[0];
    public static final xe6 x = new xe6(0, -9223372036854775807L);
    public static final xe6 y = new xe6(2, -9223372036854775807L);
    public static final xe6 E = new xe6(3, -9223372036854775807L);

    public z17(Context context, String str, ComponentName componentName, PendingIntent pendingIntent) {
        m17 m17Var;
        this.a = (byte) 0;
        this.d = new ArrayList();
        ComponentName componentName2 = null;
        if (context == null) {
            zf6.i("context must not be null");
            throw null;
        }
        if (TextUtils.isEmpty(str)) {
            zf6.i("tag must not be null or empty");
            throw null;
        }
        if (componentName == null) {
            int i = mob.b;
            Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
            intent.setPackage(context.getPackageName());
            List<ResolveInfo> queryBroadcastReceivers = context.getPackageManager().queryBroadcastReceivers(intent, 0);
            if (queryBroadcastReceivers.size() == 1) {
                ActivityInfo activityInfo = queryBroadcastReceivers.get(0).activityInfo;
                componentName2 = new ComponentName(activityInfo.packageName, activityInfo.name);
            } else if (queryBroadcastReceivers.size() > 1) {
                Log.w("MediaButtonReceiver", "More than one BroadcastReceiver that handles android.intent.action.MEDIA_BUTTON was found, returning null.");
            }
            componentName = componentName2;
            if (componentName == null) {
                Log.w("MediaSessionCompat", "Couldn't find a unique registered media button receiver in the given context.");
            }
        }
        if (componentName != null && pendingIntent == null) {
            Intent intent2 = new Intent("android.intent.action.MEDIA_BUTTON");
            intent2.setComponent(componentName);
            pendingIntent = PendingIntent.getBroadcast(context, 0, intent2, Build.VERSION.SDK_INT >= 31 ? 33554432 : 0);
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 29) {
            m17Var = new s17(context, str);
            this.b = m17Var;
        } else if (i2 >= 28) {
            m17Var = new q17(context, str);
            this.b = m17Var;
        } else {
            m17Var = new m17(context, str);
            this.b = m17Var;
        }
        m17 m17Var2 = m17Var;
        q0(new j17((byte) 1), new Handler(Looper.myLooper() != null ? Looper.myLooper() : Looper.getMainLooper()));
        m17Var.a.setMediaButtonReceiver(pendingIntent);
        this.c = new cq4(context, m17Var2.c);
        if (e == 0) {
            e = (int) (TypedValue.applyDimension(1, 320.0f, context.getResources().getDisplayMetrics()) + 0.5f);
        }
    }

    public static vc3 A(fx6 fx6Var) {
        bl4 bl4Var = new bl4((byte) 5);
        bl4Var.d = null;
        Uri uri = fx6Var.b;
        String uri2 = uri == null ? null : uri.toString();
        boolean z = fx6Var.f;
        bl4 bl4Var2 = new bl4();
        q4f.f((z && TextUtils.isEmpty(uri2)) ? false : true);
        bl4Var2.b = bl4Var;
        bl4Var2.c = uri2;
        bl4Var2.a = z;
        bl4Var2.d = new HashMap();
        vs5 vs5Var = fx6Var.c;
        dt5 dt5Var = vs5Var.a;
        if (dt5Var == null) {
            dt5Var = vs5Var.c();
            vs5Var.a = dt5Var;
        }
        khc it = dt5Var.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            str.getClass();
            str2.getClass();
            synchronized (((HashMap) bl4Var2.d)) {
                ((HashMap) bl4Var2.d).put(str, str2);
            }
        }
        HashMap hashMap = new HashMap();
        int i = n61.a;
        fff fffVar = new fff((byte) 17);
        UUID uuid = fx6Var.a;
        uuid.getClass();
        boolean z2 = fx6Var.d;
        boolean z3 = fx6Var.e;
        int[] e2 = kye.e(fx6Var.g);
        int length = e2.length;
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = e2[i2];
            q4f.f(i3 == 2 || i3 == 1);
        }
        vc3 vc3Var = new vc3(uuid, bl4Var2, hashMap, z2, (int[]) e2.clone(), z3, fffVar);
        byte[] bArr = fx6Var.h;
        byte[] copyOf = bArr != null ? Arrays.copyOf(bArr, bArr.length) : null;
        q4f.p(vc3Var.x.isEmpty());
        vc3Var.L = copyOf;
        return vc3Var;
    }

    public static Bundle D0(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        E(bundle);
        try {
            bundle.isEmpty();
            return bundle;
        } catch (BadParcelableException unused) {
            Log.e("MediaSessionCompat", "Could not unparcel the data.");
            return null;
        }
    }

    public static void E(Bundle bundle) {
        if (bundle != null) {
            bundle.setClassLoader(z17.class.getClassLoader());
        }
    }

    public static z17 Q(Context context) {
        if (f == null) {
            synchronized (h) {
                if (f == null) {
                    f = new z17(context);
                }
            }
        }
        return f;
    }

    public static void g0(jg4 jg4Var, String str, String str2) {
        if (str == null || str2 == null) {
            return;
        }
        try {
            jg4Var.b(str, "aqs.".concat(str2)).createNewFile();
        } catch (IOException e2) {
            Log.w("FirebaseCrashlytics", "Failed to persist App Quality Sessions session id.", e2);
        }
    }

    public static void m0(File file, File file2) {
        if (file2.isDirectory() && !file2.delete()) {
            Log.e("AtomicFile", "Failed to delete file which is a directory " + file2);
        }
        if (file.renameTo(file2)) {
            return;
        }
        Log.e("AtomicFile", "Failed to rename " + file + " to " + file2);
    }

    public static final void y() {
        if (((Boolean) new f23(0, s, g23.class, "isBackgroundThread", "isBackgroundThread()Z", 0, (byte) 0).invoke()).booleanValue()) {
            return;
        }
        String str = "Must be called on a background thread, was called on " + Thread.currentThread().getName() + '.';
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", str, null);
        }
    }

    public static final void z() {
        if (((Boolean) new f23(0, s, g23.class, "isBlockingThread", "isBlockingThread()Z", 0, (byte) 1).invoke()).booleanValue()) {
            return;
        }
        String str = "Must be called on a blocking thread, was called on " + Thread.currentThread().getName() + '.';
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", str, null);
        }
    }

    public final FileOutputStream A0() {
        File file = (File) this.c;
        File file2 = (File) this.d;
        if (file2.exists()) {
            m0(file2, (File) this.b);
        }
        try {
            return new FileOutputStream(file);
        } catch (FileNotFoundException unused) {
            if (!file.getParentFile().mkdirs()) {
                jg.e(file, "Failed to create directory for ");
                return null;
            }
            try {
                return new FileOutputStream(file);
            } catch (FileNotFoundException e2) {
                throw new IOException("Failed to create new file " + file, e2);
            }
        }
    }

    public final void B(int i) {
        ue9 V;
        int R = R(i);
        ((oi2) this.c).z(R);
        RecyclerView recyclerView = (RecyclerView) ((e59) this.b).b;
        View childAt = recyclerView.getChildAt(R);
        if (childAt != null && (V = RecyclerView.V(childAt)) != null) {
            if (V.l() && !V.r()) {
                throw new IllegalArgumentException("called detach on an already detached child " + V + recyclerView.D());
            }
            V.a(256);
        }
        recyclerView.detachViewFromParent(R);
    }

    public final synchronized void B0() {
        ((de3) this.d).c.E();
    }

    public final void C(Bundle bundle) {
        HashSet hashSet = (HashSet) this.c;
        String string = ((Context) this.d).getString(R.string.androidx_startup);
        if (bundle != null) {
            try {
                HashSet hashSet2 = new HashSet();
                for (String str : bundle.keySet()) {
                    if (string.equals(bundle.getString(str, null))) {
                        Class<?> cls = Class.forName(str);
                        if (ut5.class.isAssignableFrom(cls)) {
                            hashSet.add(cls);
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    D((Class) it.next(), hashSet2);
                }
            } catch (ClassNotFoundException e2) {
                throw new qr2(e2);
            }
        }
    }

    public final void C0(View view) {
        if (((ArrayList) this.d).remove(view)) {
            e59 e59Var = (e59) this.b;
            ue9 V = RecyclerView.V(view);
            if (V != null) {
                RecyclerView recyclerView = (RecyclerView) e59Var.b;
                int i = V.r;
                if (recyclerView.e0()) {
                    V.s = i;
                    recyclerView.L0.add(V);
                } else {
                    View view2 = V.a;
                    WeakHashMap weakHashMap = zoc.a;
                    view2.setImportantForAccessibility(i);
                }
                V.r = 0;
            }
        }
    }

    public final Object D(Class cls, HashSet hashSet) {
        Object obj;
        HashMap hashMap = (HashMap) this.b;
        if (x9f.b()) {
            try {
                x9f.a(cls.getSimpleName());
            } finally {
                Trace.endSection();
            }
        }
        if (hashSet.contains(cls)) {
            throw new IllegalStateException("Cannot initialize " + cls.getName() + ". Cycle detected.");
        }
        if (hashMap.containsKey(cls)) {
            obj = hashMap.get(cls);
        } else {
            hashSet.add(cls);
            try {
                ut5 ut5Var = (ut5) cls.getDeclaredConstructor(null).newInstance(null);
                List<Class> a = ut5Var.a();
                if (!a.isEmpty()) {
                    for (Class cls2 : a) {
                        if (!hashMap.containsKey(cls2)) {
                            D(cls2, hashSet);
                        }
                    }
                }
                obj = ut5Var.b((Context) this.d);
                hashSet.remove(cls);
                hashMap.put(cls, obj);
            } catch (Throwable th) {
                throw new qr2(th);
            }
        }
        return obj;
    }

    public final void E0(boolean z, float f2) {
        b8[] b8VarArr = (b8[]) this.d;
        for (int i = 0; i < b8VarArr.length; i++) {
            if (!z || ((i != 0 || Math.abs(f2 - 0.2f) >= 0.01f) && ((i != 1 || Math.abs(f2 - 0.5f) >= 0.1f) && ((i != 2 || Math.abs(f2 - 1.0f) >= 0.1f) && ((i != 3 || Math.abs(f2 - 1.5f) >= 0.1f) && (i != 4 || Math.abs(f2 - 2.0f) >= 0.1f)))))) {
                b8VarArr[i].d(-328966, -328966);
            } else {
                b8VarArr[i].d(-9718023, -9718023);
            }
        }
        ((w7) this.c).e(true, f2);
    }

    public final void F(qu2 qu2Var) {
        gc6 gc6Var;
        g27 g27Var = (g27) ((WeakReference) this.d).get();
        if (g27Var == null) {
            return;
        }
        F0();
        do {
            pu2 pu2Var = (pu2) qu2Var.c.poll();
            if (pu2Var == null) {
                qu2Var.f = false;
                return;
            }
            AtomicReference atomicReference = new AtomicReference();
            O(qu2Var.a);
            atomicReference.set(pu2Var.run());
            gc6Var = (gc6) atomicReference.get();
        } while (gc6Var.isDone());
        gc6Var.b(new no1(this, g27Var, qu2Var, (byte) 26), oq3.a);
    }

    public final void F0() {
        g27 g27Var = (g27) ((WeakReference) this.d).get();
        if (g27Var != null) {
            q4f.p(Looper.myLooper() == g27Var.l.getLooper());
        }
    }

    public final void G(final f17 f17Var) {
        F0();
        qu2 qu2Var = (qu2) ((ct) this.c).get(f17Var);
        if (qu2Var != null) {
            final mm8 mm8Var = qu2Var.g;
            qu2Var.g = mm8.b;
            qu2Var.c.add(new pu2(f17Var, mm8Var) { // from class: ou2
                public final /* synthetic */ f17 b;

                @Override // pu2
                public final gc6 run() {
                    g27 g27Var = (g27) ((WeakReference) z17.this.d).get();
                    if (g27Var != null) {
                        g27Var.n(this.b);
                    }
                    return fs5.b;
                }
            });
            if (qu2Var.f) {
                return;
            }
            qu2Var.f = true;
            F(qu2Var);
        }
    }

    public final st3 H(nx6 nx6Var) {
        vc3 vc3Var;
        nx6Var.b.getClass();
        fx6 fx6Var = nx6Var.b.c;
        if (fx6Var == null) {
            return st3.u;
        }
        synchronized (this.b) {
            if (!fx6Var.equals((fx6) this.c)) {
                this.c = fx6Var;
                this.d = A(fx6Var);
            }
            vc3Var = (vc3) this.d;
            vc3Var.getClass();
        }
        return vc3Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x002c, code lost:
    
        if (((r10 == null || r10.isRecycled()) ? 0 : r10.getGenerationId()) != r0.b) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object I(Bitmap bitmap) {
        Object obj;
        int averageBitmapColor;
        sk0 sk0Var = (sk0) this.b;
        long j = 0;
        if (!sk0Var.c) {
            WeakReference weakReference = sk0Var.a;
            if ((weakReference != null ? (Bitmap) weakReference.get() : null) == bitmap) {
            }
        }
        switch (((ucc) this.c).a) {
            case 12:
                if (bitmap != null && !bitmap.isRecycled()) {
                    Bitmap E2 = Utilities.E(Math.max(bitmap.getWidth() / 90.0f, bitmap.getHeight() / 120.0f), bitmap);
                    E2.setHasAlpha(false);
                    obj = E2;
                    break;
                } else {
                    obj = null;
                    break;
                }
            case 13:
                if (bitmap != null && !bitmap.isRecycled()) {
                    int height = bitmap.getHeight();
                    averageBitmapColor = Utilities.averageBitmapColor(bitmap, 0, (height * 9) / 10, bitmap.getWidth(), height);
                    obj = Integer.valueOf(averageBitmapColor);
                    break;
                }
                averageBitmapColor = 0;
                obj = Integer.valueOf(averageBitmapColor);
                break;
            default:
                if (bitmap != null && !bitmap.isRecycled()) {
                    averageBitmapColor = Utilities.averageBitmapColor(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight() / 10);
                    obj = Integer.valueOf(averageBitmapColor);
                    break;
                }
                averageBitmapColor = 0;
                obj = Integer.valueOf(averageBitmapColor);
                break;
        }
        this.d = obj;
        sk0Var.a = bitmap != null ? new WeakReference(bitmap) : null;
        if (bitmap != null && !bitmap.isRecycled()) {
            j = bitmap.getGenerationId();
        }
        sk0Var.b = j;
        sk0Var.c = false;
        return this.d;
    }

    public qk0 J() {
        int[] iArr;
        wm6 wm6Var = (wm6) this.b;
        int i = wm6Var.a;
        int i2 = wm6Var.b;
        qk0 qk0Var = new qk0(i, i2);
        if (((byte[]) this.c).length < i) {
            this.c = new byte[i];
        }
        int i3 = 0;
        while (true) {
            iArr = (int[]) this.d;
            if (i3 >= 32) {
                break;
            }
            iArr[i3] = 0;
            i3++;
        }
        for (int i4 = 1; i4 < 5; i4++) {
            byte[] b = wm6Var.b((i2 * i4) / 5, (byte[]) this.c);
            int i5 = (i << 2) / 5;
            for (int i6 = i / 5; i6 < i5; i6++) {
                int i7 = (b[i6] & 255) >> 3;
                iArr[i7] = iArr[i7] + 1;
            }
        }
        int length = iArr.length;
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            int i12 = iArr[i11];
            if (i12 > i8) {
                i10 = i11;
                i8 = i12;
            }
            if (i12 > i9) {
                i9 = i12;
            }
        }
        int i13 = 0;
        int i14 = 0;
        for (int i15 = 0; i15 < length; i15++) {
            int i16 = i15 - i10;
            int i17 = iArr[i15] * i16 * i16;
            if (i17 > i14) {
                i13 = i15;
                i14 = i17;
            }
        }
        if (i10 <= i13) {
            int i18 = i10;
            i10 = i13;
            i13 = i18;
        }
        if (i10 - i13 <= length / 16) {
            throw bt7.a();
        }
        int i19 = i10 - 1;
        int i20 = -1;
        int i21 = i19;
        while (i19 > i13) {
            int i22 = i19 - i13;
            int i23 = (i9 - iArr[i19]) * (i10 - i19) * i22 * i22;
            if (i23 > i20) {
                i21 = i19;
                i20 = i23;
            }
            i19--;
        }
        int i24 = i21 << 3;
        byte[] a = wm6Var.a();
        for (int i25 = 0; i25 < i2; i25++) {
            int i26 = i25 * i;
            for (int i27 = 0; i27 < i; i27++) {
                if ((a[i26 + i27] & 255) < i24) {
                    qk0Var.c(i27, i25);
                }
            }
        }
        return qk0Var;
    }

    public final View K(int i) {
        return ((RecyclerView) ((e59) this.b).b).getChildAt(R(i));
    }

    public final int M() {
        return ((RecyclerView) ((e59) this.b).b).getChildCount() - ((ArrayList) this.d).size();
    }

    public final rs5 N() {
        F0();
        return rs5.q(((ct) this.b).values());
    }

    public final f17 O(Object obj) {
        F0();
        return (f17) ((ct) this.b).get(obj);
    }

    public final long P() {
        bd3 bd3Var = (bd3) this.d;
        if (bd3Var != null) {
            return bd3Var.d;
        }
        return -1L;
    }

    public final int R(int i) {
        oi2 oi2Var = (oi2) this.c;
        if (i < 0) {
            return -1;
        }
        int childCount = ((RecyclerView) ((e59) this.b).b).getChildCount();
        int i2 = i;
        while (i2 < childCount) {
            int s2 = i - (i2 - oi2Var.s(i2));
            if (s2 == 0) {
                while (oi2Var.x(i2)) {
                    i2++;
                }
                return i2;
            }
            i2 += s2;
        }
        return -1;
    }

    public final uz0 S(f17 f17Var) {
        F0();
        qu2 qu2Var = (qu2) ((ct) this.c).get(f17Var);
        if (qu2Var != null) {
            return qu2Var.b;
        }
        return null;
    }

    public final View T(int i) {
        return ((RecyclerView) ((e59) this.b).b).getChildAt(i);
    }

    public final int U() {
        return ((RecyclerView) ((e59) this.b).b).getChildCount();
    }

    public final boolean V() {
        return ((IOException) this.d) != null;
    }

    public final void W(View view) {
        ((ArrayList) this.d).add(view);
        e59 e59Var = (e59) this.b;
        ue9 V = RecyclerView.V(view);
        if (V != null) {
            View view2 = V.a;
            RecyclerView recyclerView = (RecyclerView) e59Var.b;
            int i = V.s;
            if (i != -1) {
                V.r = i;
            } else {
                WeakHashMap weakHashMap = zoc.a;
                V.r = view2.getImportantForAccessibility();
            }
            if (recyclerView.e0()) {
                V.s = 4;
                recyclerView.L0.add(V);
            } else {
                WeakHashMap weakHashMap2 = zoc.a;
                view2.setImportantForAccessibility(4);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0052, code lost:
    
        if (r1.d != r11) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0076, code lost:
    
        r0 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0074, code lost:
    
        if (r1.d != r11) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void X(y83 y83Var, Uri uri, Map map, long j, long j2, t29 t29Var) {
        ea4 ea4Var;
        bd3 bd3Var = new bd3(y83Var, j, j2);
        this.d = bd3Var;
        if (((ea4) this.c) != null) {
            return;
        }
        ea4[] g = ((ha4) this.b).g(uri, map);
        int length = g.length;
        ps5 ps5Var = rs5.b;
        u4e.b(length, "expectedSize");
        os5 os5Var = new os5(length);
        boolean z = true;
        byte b = 0;
        if (g.length == 1) {
            ea4Var = g[0];
            this.c = ea4Var;
        } else {
            int length2 = g.length;
            int i = 0;
            while (true) {
                if (i >= length2) {
                    break;
                }
                ea4 ea4Var2 = g[i];
                try {
                } catch (EOFException unused) {
                    if (((ea4) this.c) == null) {
                    }
                } catch (Throwable th) {
                    if (((ea4) this.c) == null && bd3Var.d != j) {
                        z = false;
                    }
                    q4f.p(z);
                    bd3Var.f = 0;
                    throw th;
                }
                if (ea4Var2.c(bd3Var)) {
                    this.c = ea4Var2;
                    bd3Var.f = 0;
                    break;
                }
                os5Var.d(ea4Var2.e());
                if (((ea4) this.c) == null) {
                }
                boolean z2 = true;
                q4f.p(z2);
                bd3Var.f = 0;
                i++;
            }
            ea4 ea4Var3 = (ea4) this.c;
            if (ea4Var3 == null) {
                String str = "None of the available extractors (" + new re3(", ", (byte) 1).g(a1f.b(rs5.r(g), new o41(b))) + ") could read the stream.";
                uri.getClass();
                throw new ohc(str, os5Var.f());
            }
            ea4Var = ea4Var3;
        }
        ea4Var.f(t29Var);
    }

    public final boolean Y(f17 f17Var) {
        F0();
        return ((ct) this.c).get(f17Var) != null;
    }

    public final boolean Z() {
        return ((ye6) this.c) != null;
    }

    @Override // veb
    public final void a(ArrayList arrayList) {
        ld1 ld1Var = (ld1) this.c;
        if (ld1Var.getParent() == null) {
            ((gd1) this.d).b.i();
        } else {
            ld1Var.setSegments(arrayList);
        }
    }

    public final boolean a0(f17 f17Var, int i) {
        F0();
        qu2 qu2Var = (qu2) ((ct) this.c).get(f17Var);
        g27 g27Var = (g27) ((WeakReference) this.d).get();
        if (qu2Var == null || !qu2Var.e.a(i) || g27Var == null) {
            return false;
        }
        g27Var.t();
        return g27Var.t.q().a(i);
    }

    @Override // veb
    public final void b(long j, long j2, boolean z) {
        ((hd1) this.b).h(j, j2, z);
    }

    @Override // veb
    public final void c() {
        gd1 gd1Var = (gd1) this.d;
        fd1 fd1Var = gd1Var.a;
        hd1 hd1Var = gd1Var.c;
        if (hd1Var != null) {
            hd1Var.e();
            gd1Var.c = null;
        }
        ld1 ld1Var = (ld1) this.c;
        if (ld1Var.getParent() != null) {
            fd1Var.P(ld1Var);
        }
        new c41(fd1Var.p(), fd1Var.q()).Q(R.raw.error, 36, ag6.M0(2131744304, null)).k(true);
    }

    public final boolean c0(f17 f17Var, int i) {
        F0();
        qu2 qu2Var = (qu2) ((ct) this.c).get(f17Var);
        if (qu2Var != null) {
            cga cgaVar = qu2Var.d;
            cgaVar.getClass();
            q4f.e("Use contains(Command) for custom command", i != 0);
            Iterator<E> it = cgaVar.a.iterator();
            while (it.hasNext()) {
                if (((bga) it.next()).a == i) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // qf8
    public final boolean d() {
        return true;
    }

    public final boolean d0(f17 f17Var, bga bgaVar) {
        F0();
        qu2 qu2Var = (qu2) ((ct) this.c).get(f17Var);
        if (qu2Var == null) {
            return false;
        }
        dt5 dt5Var = qu2Var.d.a;
        bgaVar.getClass();
        return dt5Var.contains(bgaVar) || so2.i(bgaVar.b);
    }

    public final void e(Object obj, f17 f17Var, cga cgaVar, mm8 mm8Var) {
        ct ctVar = (ct) this.c;
        F0();
        f17 O = O(obj);
        if (O != null) {
            qu2 qu2Var = (qu2) ctVar.get(O);
            qu2Var.getClass();
            qu2Var.d = cgaVar;
            qu2Var.e = mm8Var;
            return;
        }
        ((ct) this.b).put(obj, f17Var);
        nzb nzbVar = nzb.a;
        r9c r9cVar = r9c.b;
        g27 g27Var = (g27) ((WeakReference) this.d).get();
        if (g27Var != null) {
            g27Var.t();
            bn8 bn8Var = g27Var.t;
            nzbVar = bn8Var.T0();
            if (bn8Var.m0(30)) {
                r9cVar = bn8Var.f0();
            }
        }
        uz0 uz0Var = new uz0();
        uz0Var.c = new Object();
        uz0Var.d = new ct(0);
        ctVar.put(f17Var, new qu2(obj, uz0Var, cgaVar, mm8Var, nzbVar, r9cVar));
    }

    public final void f(f17 f17Var, int i, pu2 pu2Var) {
        F0();
        qu2 qu2Var = (qu2) ((ct) this.c).get(f17Var);
        if (qu2Var != null) {
            mm8 mm8Var = qu2Var.g;
            mm8Var.getClass();
            lm8 lm8Var = new lm8(mm8Var);
            lm8Var.a.b(i);
            qu2Var.g = lm8Var.b();
            qu2Var.c.add(pu2Var);
        }
    }

    @Override // cf6
    public final void g() {
        IOException iOException = (IOException) this.d;
        if (iOException != null) {
            throw iOException;
        }
        ye6 ye6Var = (ye6) this.c;
        if (ye6Var != null) {
            int i = ye6Var.a;
            IOException iOException2 = ye6Var.e;
            if (iOException2 != null && ye6Var.f > i) {
                throw iOException2;
            }
        }
    }

    public final void h0(af6 af6Var) {
        gg9 gg9Var = (gg9) this.b;
        ye6 ye6Var = (ye6) this.c;
        if (ye6Var != null) {
            ye6Var.a(true);
        }
        if (af6Var != null) {
            gg9Var.execute(new hw3(af6Var, (byte) 24));
        }
        ea5 ea5Var = gg9Var.b;
        gg9Var.a.shutdown();
    }

    public final void i(fj2 fj2Var) {
        if (((cj2) this.b) == null) {
            this.b = new cj2();
        }
        for (int i = 0; i < fj2Var.a.size(); i++) {
            cj2 cj2Var = (cj2) this.b;
            ej2 b = fj2Var.b(i);
            cj2Var.h.put(b.d, b);
            cj2Var.g();
        }
    }

    public final void i0(vj vjVar) {
        vm8 vm8Var = (vm8) ((HashMap) this.b).remove(vjVar);
        vm8Var.getClass();
        ce3 ce3Var = (ce3) ((de3) this.d).o.get(vm8Var);
        if (ce3Var != null) {
            synchronized (ce3Var) {
                ce3Var.d--;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0064  */
    @Override // ya9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(View view, nb9 nb9Var, boolean z, boolean z2) {
        float f2;
        ob9 ob9Var;
        lb9 k;
        float f3;
        int i;
        float f4;
        bw1 bw1Var = (bw1) this.d;
        hg0 L6 = bw1Var.L6(((e97) this.b).f1(), true);
        float f5 = 0.0f;
        if (L6 instanceof ld2) {
            ob9 ob9Var2 = ((ld2) L6).O;
            lb9 k2 = ob9Var2.k(nb9Var);
            if (k2 == null) {
                f4 = 0.0f;
                f2 = f5;
                f5 = f4;
                bw1Var.wb(L6, (e97) this.b, (za9) this.c, view, f2, f5, nb9Var, false, (nb9Var == null && nb9Var.a) ? true : z, z2, false);
            }
            f5 = ob9Var2.b + k2.w + (k2.z / 2.0f);
            f3 = ob9Var2.c + k2.x;
            i = k2.A;
        } else if (!(L6 instanceof em1) || (k = (ob9Var = ((em1) L6).F0).k(nb9Var)) == null) {
            f2 = 0.0f;
            bw1Var.wb(L6, (e97) this.b, (za9) this.c, view, f2, f5, nb9Var, false, (nb9Var == null && nb9Var.a) ? true : z, z2, false);
        } else {
            f5 = ob9Var.b + k.w + (k.z / 2.0f);
            f3 = ob9Var.c + k.x;
            i = k.A;
        }
        f4 = f3 + (i / 2.0f);
        f2 = f5;
        f5 = f4;
        bw1Var.wb(L6, (e97) this.b, (za9) this.c, view, f2, f5, nb9Var, false, (nb9Var == null && nb9Var.a) ? true : z, z2, false);
    }

    public final void j0() {
        RecyclerView recyclerView;
        int i;
        ((oi2) this.c).A();
        ArrayList arrayList = (ArrayList) this.d;
        int size = arrayList.size();
        while (true) {
            size--;
            recyclerView = (RecyclerView) ((e59) this.b).b;
            if (size < 0) {
                break;
            }
            ue9 V = RecyclerView.V((View) arrayList.get(size));
            if (V != null) {
                int i2 = V.r;
                if (recyclerView.e0()) {
                    V.s = i2;
                    recyclerView.L0.add(V);
                } else {
                    View view = V.a;
                    WeakHashMap weakHashMap = zoc.a;
                    view.setImportantForAccessibility(i2);
                }
                V.r = 0;
            }
            arrayList.remove(size);
        }
        int childCount = recyclerView.getChildCount();
        for (i = 0; i < childCount; i++) {
            View childAt = recyclerView.getChildAt(i);
            recyclerView.s(childAt);
            childAt.clearAnimation();
        }
        recyclerView.removeAllViews();
    }

    @Override // ya9
    public final boolean k() {
        return true;
    }

    public final void k0(f17 f17Var) {
        ArrayList arrayList;
        F0();
        qu2 qu2Var = (qu2) ((ct) this.c).remove(f17Var);
        if (qu2Var != null) {
            ((ct) this.b).remove(qu2Var.a);
            uz0 uz0Var = qu2Var.b;
            synchronized (uz0Var.c) {
                uz0Var.b = true;
                arrayList = new ArrayList(((ct) uz0Var.d).values());
                ((ct) uz0Var.d).clear();
            }
            int size = arrayList.size();
            byte b = 0;
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((dfa) obj).o();
            }
            g27 g27Var = (g27) ((WeakReference) this.d).get();
            if (g27Var == null || g27Var.i()) {
                return;
            }
            wjc.X(g27Var.l, new nu2(g27Var, f17Var, b));
        }
    }

    public final void l0(fj2 fj2Var) {
        if (((cj2) this.b) != null) {
            for (int i = 0; i < fj2Var.a.size(); i++) {
                cj2 cj2Var = (cj2) this.b;
                cj2Var.h.remove(fj2Var.b(i).d);
                cj2Var.g();
            }
        }
    }

    @Override // ya9
    public final boolean m() {
        return false;
    }

    public final void n(int i, View view, boolean z) {
        RecyclerView recyclerView = (RecyclerView) ((e59) this.b).b;
        int childCount = i < 0 ? recyclerView.getChildCount() : R(i);
        ((oi2) this.c).y(childCount, z);
        if (z) {
            W(view);
        }
        recyclerView.addView(view, childCount);
        ue9 V = RecyclerView.V(view);
        recyclerView.i0(view);
        yd9 yd9Var = recyclerView.x;
        if (yd9Var != null && V != null) {
            yd9Var.y(V);
        }
        ArrayList arrayList = recyclerView.Q;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((he9) recyclerView.Q.get(size)).c();
            }
        }
    }

    public final void n0(boolean z) {
        ((m17) this.b).a.setActive(z);
        Iterator it = ((ArrayList) this.d).iterator();
        if (it.hasNext()) {
            throw wx6.l(it);
        }
    }

    @Override // q22
    public final void o(p1 p1Var) {
        p1Var.run();
    }

    public final void o0(String str) {
        if (str != null) {
            this.b = str;
        } else {
            b8d.i("Null backendName");
        }
    }

    @Override // qf8
    public final void p() {
        ((c52) this.c).f0.z();
    }

    public final void q0(l17 l17Var, Handler handler) {
        m17 m17Var = (m17) this.b;
        if (l17Var == null) {
            m17Var.d(null, null);
            return;
        }
        if (handler == null) {
            handler = new Handler();
        }
        m17Var.d(l17Var, handler);
    }

    @Override // qf8
    public final void r(int i, boolean z, boolean z2) {
        if (z) {
            return;
        }
        c52 c52Var = (c52) this.c;
        HashMap hashMap = (HashMap) this.b;
        ArrayList arrayList = (ArrayList) this.d;
        w22 w22Var = c52Var.d;
        if (hashMap.isEmpty() || c52Var.f0 == null || c52Var.W) {
            return;
        }
        c52Var.W = true;
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            Object obj = hashMap.get(arrayList.get(i2));
            jea jeaVar = new jea();
            arrayList2.add(jeaVar);
            if (obj instanceof ws6) {
                ws6 ws6Var = (ws6) obj;
                String str = ws6Var.h;
                if (str != null) {
                    jeaVar.c = str;
                } else {
                    jeaVar.c = ws6Var.I;
                }
                jeaVar.e = ws6Var.c;
                jeaVar.f = ws6Var.g;
                jeaVar.k = ws6Var.s;
                jeaVar.o = ws6Var.b;
                CharSequence charSequence = ws6Var.a;
                jeaVar.d = charSequence != null ? charSequence.toString() : null;
                jeaVar.i = ws6Var.n;
                jeaVar.j = ws6Var.r;
                jeaVar.h = ws6Var.x;
            }
        }
        rj.X(w22Var.N2, w22Var.k0(), arrayList2.size() + w22Var.f0(), new o42(c52Var, arrayList2, z2, i, (byte) 0));
    }

    public final void r0(zi2 zi2Var) {
        fj2 fj2Var;
        fj2 fj2Var2 = (fj2) this.c;
        if (fj2Var2 != null && ((zi2) this.d) == null && zi2Var != null) {
            i(fj2Var2);
        }
        if (((zi2) this.d) != null && (fj2Var = (fj2) this.c) != null && zi2Var == null) {
            l0(fj2Var);
        }
        zi2 zi2Var2 = (zi2) this.d;
        if (zi2Var2 != null) {
            kg9 kg9Var = zi2Var2.a;
            n4f.e("Must be called from the main thread.");
            kg9Var.i.remove(zi2Var2);
        }
        if (zi2Var != null) {
            zi2Var.a.p(zi2Var);
            fj2 fj2Var3 = (fj2) this.c;
            if (fj2Var3 != null) {
                zi2Var.d = fj2Var3;
                zi2Var.g = 0;
                zi2Var.h = 0;
                zi2Var.p();
            }
        }
        this.d = zi2Var;
    }

    public final void s0(MediaMetadataCompat mediaMetadataCompat) {
        MediaMetadata mediaMetadata;
        m17 m17Var = (m17) this.b;
        m17Var.h = mediaMetadataCompat;
        MediaSession mediaSession = m17Var.a;
        if (mediaMetadataCompat == null) {
            mediaMetadata = null;
        } else {
            if (mediaMetadataCompat.b == null) {
                Parcel obtain = Parcel.obtain();
                mediaMetadataCompat.writeToParcel(obtain, 0);
                obtain.setDataPosition(0);
                mediaMetadataCompat.b = (MediaMetadata) MediaMetadata.CREATOR.createFromParcel(obtain);
                obtain.recycle();
            }
            mediaMetadata = mediaMetadataCompat.b;
        }
        mediaSession.setMetadata(mediaMetadata);
    }

    public final void t(View view, int i, ViewGroup.LayoutParams layoutParams, boolean z) {
        RecyclerView recyclerView = (RecyclerView) ((e59) this.b).b;
        int childCount = i < 0 ? recyclerView.getChildCount() : R(i);
        ((oi2) this.c).y(childCount, z);
        if (z) {
            W(view);
        }
        ue9 V = RecyclerView.V(view);
        if (V != null) {
            if (!V.l() && !V.r()) {
                throw new IllegalArgumentException("Called attach on a child which is not detached: " + V + recyclerView.D());
            }
            V.l &= -257;
        }
        recyclerView.attachViewToParent(view, childCount, layoutParams);
    }

    /*  JADX ERROR: NullPointerException in pass: BlockProcessor
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.nodes.BlockNode.getPredecessors()" because "to" is null
        	at jadx.core.dex.visitors.blocks.BlockSplitter.connect(BlockSplitter.java:158)
        	at jadx.core.dex.visitors.blocks.BlockExceptionHandler.connectSplittersAndHandlers(BlockExceptionHandler.java:480)
        	at jadx.core.dex.visitors.blocks.BlockExceptionHandler.wrapBlocksWithTryCatch(BlockExceptionHandler.java:381)
        	at jadx.core.dex.visitors.blocks.BlockExceptionHandler.connectExcHandlers(BlockExceptionHandler.java:90)
        	at jadx.core.dex.visitors.blocks.BlockExceptionHandler.process(BlockExceptionHandler.java:61)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.independentBlockTreeMod(BlockProcessor.java:372)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:49)
        */
    public final void t0(android.support.v4.media.session.PlaybackStateCompat r9) {
        /*
            r8 = this;
            java.lang.Object r8 = r8.b
            m17 r8 = (m17) r8
            r8.f = r9
            java.lang.Object r1 = r8.d
            monitor-enter(r1)
            android.os.RemoteCallbackList r0 = r8.e     // Catch: java.lang.Throwable -> L8b
            int r0 = r0.beginBroadcast()     // Catch: java.lang.Throwable -> L8b
            int r0 = r0 + (-1)
        L11:
            android.os.RemoteCallbackList r2 = r8.e     // Catch: java.lang.Throwable -> L8b
            if (r0 < 0) goto L21
            android.os.IInterface r2 = r2.getBroadcastItem(r0)     // Catch: java.lang.Throwable -> L8b
            no5 r2 = (no5) r2     // Catch: java.lang.Throwable -> L8b
            r2.N(r9)     // Catch: android.os.RemoteException -> L1e java.lang.Throwable -> L8b
        L1e:
            int r0 = r0 + (-1)
            goto L11
        L21:
            r2.finishBroadcast()     // Catch: java.lang.Throwable -> L8b
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L8b
            android.media.session.MediaSession r8 = r8.a
            android.media.session.PlaybackState r0 = r9.x
            if (r0 != 0) goto L85
            android.media.session.PlaybackState$Builder r1 = cm8.d()
            int r2 = r9.a
            long r3 = r9.b
            float r5 = r9.d
            long r6 = r9.n
            cm8.x(r1, r2, r3, r5, r6)
            long r2 = r9.c
            cm8.u(r1, r2)
            long r2 = r9.e
            cm8.s(r1, r2)
            java.lang.CharSequence r0 = r9.h
            cm8.v(r1, r0)
            java.util.ArrayList r0 = r9.r
            int r2 = r0.size()
            r3 = 0
        L50:
            if (r3 >= r2) goto L75
            java.lang.Object r4 = r0.get(r3)
            int r3 = r3 + 1
            android.support.v4.media.session.PlaybackStateCompat$CustomAction r4 = (android.support.v4.media.session.PlaybackStateCompat.CustomAction) r4
            android.media.session.PlaybackState$CustomAction r5 = r4.e
            if (r5 != 0) goto L71
            java.lang.String r5 = r4.a
            java.lang.CharSequence r6 = r4.b
            int r7 = r4.c
            android.media.session.PlaybackState$CustomAction$Builder r5 = cm8.e(r5, r6, r7)
            android.os.Bundle r4 = r4.d
            cm8.w(r5, r4)
            android.media.session.PlaybackState$CustomAction r5 = cm8.b(r5)
        L71:
            cm8.a(r1, r5)
            goto L50
        L75:
            long r2 = r9.s
            cm8.t(r1, r2)
            android.os.Bundle r0 = r9.w
            dm8.b(r1, r0)
            android.media.session.PlaybackState r0 = cm8.c(r1)
            r9.x = r0
        L85:
            r8.setPlaybackState(r0)
            return
        L89:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L8b
            throw r8
        L8b:
            r0 = move-exception
            r8 = r0
            goto L89
        */
        throw new UnsupportedOperationException("Method not decompiled: z17.t0(android.support.v4.media.session.PlaybackStateCompat):void");
    }

    public final String toString() {
        switch (this.a) {
            case 21:
                return ((oi2) this.c).toString() + ", hidden list:" + ((ArrayList) this.d).size();
            default:
                return super.toString();
        }
    }

    @Override // ya9
    public final boolean u() {
        return false;
    }

    @Override // q22
    public final void u0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        ajb ajbVar;
        String str = (String) this.c;
        is0 is0Var = (is0) this.d;
        long j3 = is0Var.d;
        w22 w22Var = (w22) this.b;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = w22Var.p1;
        if (chatAttachAlertPhotoLayout.getSelectedPhotos().isEmpty()) {
            return;
        }
        HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
        chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
        if (selectedPhotos.size() == 1) {
            Object next = selectedPhotos.values().iterator().next();
            if (next instanceof ws6) {
                lfb l = lfb.l((ws6) next);
                l.J0 = j3;
                l.K0 = str;
                l.z();
                bjb D = bjb.D(is0Var.a.getParentActivity(), is0Var.b);
                RectF rectF = D.I;
                WindowManager.LayoutParams layoutParams = D.h;
                int i4 = D.c;
                WindowManager windowManager = D.f;
                byte b = 0;
                if (!D.d) {
                    if (kh7.s1(i4).x2()) {
                        i5.b(i4);
                    } else {
                        D.w0 = j3;
                        D.x0 = str;
                        D.v0 = false;
                        D.e = false;
                        D.D2 = false;
                        if (windowManager != null && (ajbVar = D.n) != null && ajbVar.getParent() == null) {
                            pl.u3(windowManager, D.n, layoutParams);
                            windowManager.addView(D.n, layoutParams);
                            D.g0();
                        }
                        D.L1 = l;
                        l.J0 = j3;
                        l.K0 = str;
                        D.P1 = l.K ? 1 : 0;
                        D.t0.g = false;
                        D.K = false;
                        float M = pl.M(100.0f);
                        Point point = pl.q;
                        rectF.set(0.0f, M, point.x, pl.M(100.0f) + point.y);
                        D.H = pl.M(8.0f);
                        D.r.c();
                        oib oibVar = D.i0;
                        boolean z5 = D.K;
                        oibVar.setBackgroundColor((z5 || !z5) ? 0 : -14737633);
                        D.r.setTranslationX(0.0f);
                        D.r.setTranslationY(0.0f);
                        D.r.b(0.0f);
                        D.r.setScaleX(1.0f);
                        D.r.setScaleY(1.0f);
                        D.L = 0.0f;
                        pl.g2(D.b);
                        lfb lfbVar = D.L1;
                        if (lfbVar != null) {
                            D.d1.setText(lfbVar.C0);
                        }
                        D.J(1, false);
                        D.l0(-1, false, false);
                        D.c1.b(false, false);
                        D.c1.b(true, true);
                        D.e(1.0f, true, new khb(D, (byte) 26));
                        D.b();
                    }
                }
                pl.f3(new tr0(w22Var, b), 400L);
            }
        }
    }

    public final rb0 v() {
        String str = ((String) this.b) == null ? " backendName" : "";
        if (((gt8) this.d) == null) {
            str = str.concat(" priority");
        }
        if (str.isEmpty()) {
            return new rb0((String) this.b, (byte[]) this.c, (gt8) this.d);
        }
        xob.c("Missing required properties:".concat(str));
        return null;
    }

    public final void v0(ArrayList arrayList) {
        int i = 0;
        if (arrayList != null) {
            HashSet hashSet = new HashSet();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                MediaSessionCompat$QueueItem mediaSessionCompat$QueueItem = (MediaSessionCompat$QueueItem) obj;
                if (mediaSessionCompat$QueueItem == null) {
                    zf6.i("queue shouldn't have null items");
                    return;
                }
                long j = mediaSessionCompat$QueueItem.b;
                if (hashSet.contains(Long.valueOf(j))) {
                    Log.e("MediaSessionCompat", wx6.n(j, "Found duplicate queue id: "), new IllegalArgumentException("id of each queue item should be unique"));
                }
                hashSet.add(Long.valueOf(j));
            }
        }
        m17 m17Var = (m17) this.b;
        MediaSession mediaSession = m17Var.a;
        m17Var.g = arrayList;
        if (arrayList == null) {
            mediaSession.setQueue(null);
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            MediaSessionCompat$QueueItem mediaSessionCompat$QueueItem2 = (MediaSessionCompat$QueueItem) obj2;
            MediaSession.QueueItem queueItem = mediaSessionCompat$QueueItem2.c;
            if (queueItem == null) {
                queueItem = v17.a(mediaSessionCompat$QueueItem2.a.b(), mediaSessionCompat$QueueItem2.b);
                mediaSessionCompat$QueueItem2.c = queueItem;
            }
            arrayList2.add(queueItem);
        }
        mediaSession.setQueue(arrayList2);
    }

    public final void w() {
        ye6 ye6Var = (ye6) this.c;
        ye6Var.getClass();
        ye6Var.a(false);
    }

    /*  JADX ERROR: NullPointerException in pass: BlockProcessor
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.nodes.BlockNode.getPredecessors()" because "to" is null
        	at jadx.core.dex.visitors.blocks.BlockSplitter.connect(BlockSplitter.java:158)
        	at jadx.core.dex.visitors.blocks.BlockExceptionHandler.connectSplittersAndHandlers(BlockExceptionHandler.java:480)
        	at jadx.core.dex.visitors.blocks.BlockExceptionHandler.wrapBlocksWithTryCatch(BlockExceptionHandler.java:381)
        	at jadx.core.dex.visitors.blocks.BlockExceptionHandler.connectExcHandlers(BlockExceptionHandler.java:90)
        	at jadx.core.dex.visitors.blocks.BlockExceptionHandler.process(BlockExceptionHandler.java:61)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.independentBlockTreeMod(BlockProcessor.java:372)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:49)
        */
    public final void w0(int r4) {
        /*
            r3 = this;
            java.lang.Object r3 = r3.b
            m17 r3 = (m17) r3
            byte r0 = r3.i
            if (r0 == r4) goto L2e
            r3.i = r4
            java.lang.Object r0 = r3.d
            monitor-enter(r0)
            android.os.RemoteCallbackList r1 = r3.e     // Catch: java.lang.Throwable -> L2c
            int r1 = r1.beginBroadcast()     // Catch: java.lang.Throwable -> L2c
            int r1 = r1 + (-1)
        L15:
            android.os.RemoteCallbackList r2 = r3.e     // Catch: java.lang.Throwable -> L2c
            if (r1 < 0) goto L25
            android.os.IInterface r2 = r2.getBroadcastItem(r1)     // Catch: java.lang.Throwable -> L2c
            no5 r2 = (no5) r2     // Catch: java.lang.Throwable -> L2c
            r2.g(r4)     // Catch: android.os.RemoteException -> L22 java.lang.Throwable -> L2c
        L22:
            int r1 = r1 + (-1)
            goto L15
        L25:
            r2.finishBroadcast()     // Catch: java.lang.Throwable -> L2c
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L2c
            goto L2e
        L2a:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L2c
            throw r3
        L2c:
            r3 = move-exception
            goto L2a
        L2e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: z17.w0(int):void");
    }

    @Override // q22
    public final boolean x() {
        return false;
    }

    /*  JADX ERROR: NullPointerException in pass: BlockProcessor
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.nodes.BlockNode.getPredecessors()" because "to" is null
        	at jadx.core.dex.visitors.blocks.BlockSplitter.connect(BlockSplitter.java:158)
        	at jadx.core.dex.visitors.blocks.BlockExceptionHandler.connectSplittersAndHandlers(BlockExceptionHandler.java:480)
        	at jadx.core.dex.visitors.blocks.BlockExceptionHandler.wrapBlocksWithTryCatch(BlockExceptionHandler.java:381)
        	at jadx.core.dex.visitors.blocks.BlockExceptionHandler.connectExcHandlers(BlockExceptionHandler.java:90)
        	at jadx.core.dex.visitors.blocks.BlockExceptionHandler.process(BlockExceptionHandler.java:61)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.independentBlockTreeMod(BlockProcessor.java:372)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:49)
        */
    public final void x0(int r4) {
        /*
            r3 = this;
            java.lang.Object r3 = r3.b
            m17 r3 = (m17) r3
            int r0 = r3.j
            if (r0 == r4) goto L2e
            r3.j = r4
            java.lang.Object r0 = r3.d
            monitor-enter(r0)
            android.os.RemoteCallbackList r1 = r3.e     // Catch: java.lang.Throwable -> L2c
            int r1 = r1.beginBroadcast()     // Catch: java.lang.Throwable -> L2c
            int r1 = r1 + (-1)
        L15:
            android.os.RemoteCallbackList r2 = r3.e     // Catch: java.lang.Throwable -> L2c
            if (r1 < 0) goto L25
            android.os.IInterface r2 = r2.getBroadcastItem(r1)     // Catch: java.lang.Throwable -> L2c
            no5 r2 = (no5) r2     // Catch: java.lang.Throwable -> L2c
            r2.i(r4)     // Catch: android.os.RemoteException -> L22 java.lang.Throwable -> L2c
        L22:
            int r1 = r1 + (-1)
            goto L15
        L25:
            r2.finishBroadcast()     // Catch: java.lang.Throwable -> L2c
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L2c
            goto L2e
        L2a:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L2c
            throw r3
        L2c:
            r3 = move-exception
            goto L2a
        L2e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: z17.x0(int):void");
    }

    public final void y0(ze6 ze6Var, we6 we6Var, int i) {
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        this.d = null;
        ye6 ye6Var = new ye6(this, myLooper, ze6Var, we6Var, i, SystemClock.elapsedRealtime());
        q4f.p(((ye6) this.c) == null);
        this.c = ye6Var;
        ye6Var.b();
    }

    @Override // q22
    public final boolean z0() {
        return true;
    }

    @Override // q22
    public final void L() {
    }

    @Override // q22
    public final void b0() {
    }

    @Override // qf8
    public final void h() {
    }

    @Override // ya9
    public final void s() {
    }

    @Override // q22
    public final void e0(Object obj) {
    }

    @Override // qf8
    public final void l(Editable editable) {
    }

    @Override // q22
    public final void p0(TLRPC.User user) {
    }

    public /* synthetic */ z17(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public /* synthetic */ z17(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }

    public /* synthetic */ z17(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public z17(CastDevice castDevice, ruf rufVar) {
        this.a = (byte) 15;
        n4f.i(castDevice, "CastDevice parameter cannot be null");
        this.b = castDevice;
        this.c = rufVar;
    }

    public z17(ucc uccVar) {
        this.a = (byte) 9;
        sk0 sk0Var = new sk0();
        sk0Var.c = true;
        this.b = sk0Var;
        this.c = uccVar;
    }

    public z17(ExecutorService executorService, ExecutorService executorService2) {
        this.a = (byte) 3;
        executorService.getClass();
        executorService2.getClass();
        this.b = new e23(executorService);
        this.c = new e23(executorService);
        Tasks.forResult(null);
        this.d = new e23(executorService2);
    }

    public z17(wm6 wm6Var) {
        this.a = (byte) 4;
        this.b = wm6Var;
        this.c = w;
        this.d = new int[32];
    }

    public z17() {
        this.a = (byte) 28;
        this.b = new Object();
    }

    public z17(e59 e59Var) {
        this.a = (byte) 21;
        this.b = e59Var;
        this.c = new oi2((byte) 0);
        this.d = new ArrayList();
    }

    public z17(jg4 jg4Var) {
        this.a = (byte) 2;
        this.c = null;
        this.d = null;
        this.b = jg4Var;
    }

    public z17(File file) {
        this.a = (byte) 7;
        this.b = file;
        this.c = new File(file.getPath() + ".new");
        this.d = new File(file.getPath() + ".bak");
    }

    public z17(g27 g27Var) {
        this.a = (byte) 25;
        this.b = new ct(0);
        this.c = new ct(0);
        this.d = new WeakReference(g27Var);
    }

    public z17(Context context) {
        this.a = (byte) 1;
        this.d = context.getApplicationContext();
        this.c = new HashSet();
        this.b = new HashMap();
    }

    public z17(byte[] bArr, gc6 gc6Var) {
        this.a = (byte) 12;
        this.b = bArr;
        this.c = null;
        this.d = gc6Var;
    }

    public z17(vx6 vx6Var, gc6 gc6Var) {
        this.a = (byte) 12;
        this.b = vx6Var.k;
        this.c = vx6Var.n;
        this.d = gc6Var;
    }

    public z17(n30[] n30VarArr) {
        this.a = (byte) 27;
        bsa bsaVar = new bsa();
        bsaVar.m = 0;
        bsaVar.o = 0;
        bsaVar.p = 0;
        byte[] bArr = wjc.b;
        bsaVar.n = bArr;
        bsaVar.q = bArr;
        mva mvaVar = new mva();
        mvaVar.b = 1.0f;
        mvaVar.c = 1.0f;
        j30 j30Var = j30.e;
        mvaVar.d = j30Var;
        mvaVar.e = j30Var;
        mvaVar.f = j30Var;
        mvaVar.g = j30Var;
        ByteBuffer byteBuffer = n30.a;
        mvaVar.j = byteBuffer;
        mvaVar.k = byteBuffer;
        n30[] n30VarArr2 = new n30[n30VarArr.length + 2];
        this.b = n30VarArr2;
        System.arraycopy(n30VarArr, 0, n30VarArr2, 0, n30VarArr.length);
        this.c = bsaVar;
        this.d = mvaVar;
        n30VarArr2[n30VarArr.length] = bsaVar;
        n30VarArr2[n30VarArr.length + 1] = mvaVar;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public z17(String str) {
        this((Object) new gg9(Executors.newSingleThreadExecutor(new ht2(r4, (byte) 1)), new ea5((byte) 23)), (byte) 5);
        this.a = (byte) 5;
        String concat = "ExoPlayer:Loader:".concat(str);
        String str2 = wjc.a;
    }

    public z17(p35 p35Var) {
        this.a = (byte) 6;
        this.b = p35Var;
        this.c = Choreographer.getInstance();
        this.d = new ao(this, (byte) 0);
    }

    public z17(c52 c52Var, HashMap hashMap, ArrayList arrayList) {
        this.a = (byte) 19;
        this.c = c52Var;
        this.b = hashMap;
        this.d = arrayList;
    }

    public /* synthetic */ z17(byte b) {
        this.a = b;
    }

    public z17(de3 de3Var, vm8 vm8Var) {
        this.a = (byte) 29;
        this.d = de3Var;
        this.b = new HashMap();
        this.c = vm8Var;
    }

    @Override // q22
    public final void f0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    @Override // ya9
    public final void q(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
    }
}
