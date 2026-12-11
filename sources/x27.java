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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public class x27 implements lg6, v22, ufb, dc9, tg8 {
    public static int e;
    public static volatile x27 f;
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;
    public static final Object h = new Object();
    public static final w03 n = new w03(0);
    public static final va r = new va(29);
    public static final o23 s = new o23();
    public static final byte[] w = new byte[0];
    public static final gg6 x = new gg6(0, -9223372036854775807L);
    public static final gg6 y = new gg6(2, -9223372036854775807L);
    public static final gg6 E = new gg6(3, -9223372036854775807L);

    public x27(Context context, String str, ComponentName componentName, PendingIntent pendingIntent) {
        k27 k27Var;
        this.a = (byte) 0;
        this.d = new ArrayList();
        ComponentName componentName2 = null;
        if (context == null) {
            ih6.i("context must not be null");
            throw null;
        }
        if (TextUtils.isEmpty(str)) {
            ih6.i("tag must not be null or empty");
            throw null;
        }
        if (componentName == null) {
            int i = mpb.b;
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
            k27Var = new q27(context, str);
            this.b = k27Var;
        } else if (i2 >= 28) {
            k27Var = new o27(context, str);
            this.b = k27Var;
        } else {
            k27Var = new k27(context, str);
            this.b = k27Var;
        }
        k27 k27Var2 = k27Var;
        n0(new h27((byte) 1), new Handler(Looper.myLooper() != null ? Looper.myLooper() : Looper.getMainLooper()));
        k27Var.a.setMediaButtonReceiver(pendingIntent);
        this.c = new it4(context, k27Var2.c);
        if (e == 0) {
            e = (int) (TypedValue.applyDimension(1, 320.0f, context.getResources().getDisplayMetrics()) + 0.5f);
        }
    }

    public static ed3 A(ey6 ey6Var) {
        hl4 hl4Var = new hl4((byte) 5);
        hl4Var.d = null;
        Uri uri = ey6Var.b;
        String uri2 = uri == null ? null : uri.toString();
        boolean z = ey6Var.f;
        hl4 hl4Var2 = new hl4();
        g5f.f((z && TextUtils.isEmpty(uri2)) ? false : true);
        hl4Var2.b = hl4Var;
        hl4Var2.c = uri2;
        hl4Var2.a = z;
        hl4Var2.d = new HashMap();
        fu5 fu5Var = ey6Var.c;
        nu5 nu5Var = fu5Var.a;
        if (nu5Var == null) {
            nu5Var = fu5Var.c();
            fu5Var.a = nu5Var;
        }
        bic it = nu5Var.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            str.getClass();
            str2.getClass();
            synchronized (((HashMap) hl4Var2.d)) {
                ((HashMap) hl4Var2.d).put(str, str2);
            }
        }
        HashMap hashMap = new HashMap();
        int i = x61.a;
        wff wffVar = new wff((byte) 17);
        UUID uuid = ey6Var.a;
        uuid.getClass();
        boolean z2 = ey6Var.d;
        boolean z3 = ey6Var.e;
        int[] e2 = aze.e(ey6Var.g);
        int length = e2.length;
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = e2[i2];
            g5f.f(i3 == 2 || i3 == 1);
        }
        ed3 ed3Var = new ed3(uuid, hl4Var2, hashMap, z2, (int[]) e2.clone(), z3, wffVar);
        byte[] bArr = ey6Var.h;
        byte[] copyOf = bArr != null ? Arrays.copyOf(bArr, bArr.length) : null;
        g5f.p(ed3Var.x.isEmpty());
        ed3Var.L = copyOf;
        return ed3Var;
    }

    public static Bundle B0(Bundle bundle) {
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
            bundle.setClassLoader(x27.class.getClassLoader());
        }
    }

    public static x27 P(Context context) {
        if (f == null) {
            synchronized (h) {
                if (f == null) {
                    f = new x27(context);
                }
            }
        }
        return f;
    }

    public static void d0(qg4 qg4Var, String str, String str2) {
        if (str == null || str2 == null) {
            return;
        }
        try {
            qg4Var.b(str, "aqs.".concat(str2)).createNewFile();
        } catch (IOException e2) {
            Log.w("FirebaseCrashlytics", "Failed to persist App Quality Sessions session id.", e2);
        }
    }

    public static void k0(File file, File file2) {
        if (file2.isDirectory() && !file2.delete()) {
            Log.e("AtomicFile", "Failed to delete file which is a directory " + file2);
        }
        if (file.renameTo(file2)) {
            return;
        }
        Log.e("AtomicFile", "Failed to rename " + file + " to " + file2);
    }

    public static final void x() {
        if (((Boolean) new n23(0, s, o23.class, "isBackgroundThread", "isBackgroundThread()Z", 0, (byte) 0).invoke()).booleanValue()) {
            return;
        }
        String str = "Must be called on a background thread, was called on " + Thread.currentThread().getName() + '.';
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", str, null);
        }
    }

    public static final void z() {
        if (((Boolean) new n23(0, s, o23.class, "isBlockingThread", "isBlockingThread()Z", 0, (byte) 1).invoke()).booleanValue()) {
            return;
        }
        String str = "Must be called on a blocking thread, was called on " + Thread.currentThread().getName() + '.';
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", str, null);
        }
    }

    public final void A0(View view) {
        if (((ArrayList) this.d).remove(view)) {
            tf8 tf8Var = (tf8) this.b;
            zf9 V = RecyclerView.V(view);
            if (V != null) {
                RecyclerView recyclerView = (RecyclerView) tf8Var.b;
                int i = V.r;
                if (recyclerView.e0()) {
                    V.s = i;
                    recyclerView.L0.add(V);
                } else {
                    View view2 = V.a;
                    WeakHashMap weakHashMap = qpc.a;
                    view2.setImportantForAccessibility(i);
                }
                V.r = 0;
            }
        }
    }

    public final void B(int i) {
        zf9 V;
        int Q = Q(i);
        ((xi2) this.c).z(Q);
        RecyclerView recyclerView = (RecyclerView) ((tf8) this.b).b;
        View childAt = recyclerView.getChildAt(Q);
        if (childAt != null && (V = RecyclerView.V(childAt)) != null) {
            if (V.l() && !V.r()) {
                throw new IllegalArgumentException("called detach on an already detached child " + V + recyclerView.D());
            }
            V.a(256);
        }
        recyclerView.detachViewFromParent(Q);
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
                        if (ev5.class.isAssignableFrom(cls)) {
                            hashSet.add(cls);
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    D((Class) it.next(), hashSet2);
                }
            } catch (ClassNotFoundException e2) {
                throw new yr2(e2);
            }
        }
    }

    public final void C0(boolean z, float f2) {
        c8[] c8VarArr = (c8[]) this.d;
        for (int i = 0; i < c8VarArr.length; i++) {
            if (!z || ((i != 0 || Math.abs(f2 - 0.2f) >= 0.01f) && ((i != 1 || Math.abs(f2 - 0.5f) >= 0.1f) && ((i != 2 || Math.abs(f2 - 1.0f) >= 0.1f) && ((i != 3 || Math.abs(f2 - 1.5f) >= 0.1f) && (i != 4 || Math.abs(f2 - 2.0f) >= 0.1f)))))) {
                c8VarArr[i].d(-328966, -328966);
            } else {
                c8VarArr[i].d(-9718023, -9718023);
            }
        }
        ((x7) this.c).e(true, f2);
    }

    public final Object D(Class cls, HashSet hashSet) {
        Object obj;
        HashMap hashMap = (HashMap) this.b;
        if (qaf.b()) {
            try {
                qaf.a(cls.getSimpleName());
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
                ev5 ev5Var = (ev5) cls.getDeclaredConstructor(null).newInstance(null);
                List<Class> a = ev5Var.a();
                if (!a.isEmpty()) {
                    for (Class cls2 : a) {
                        if (!hashMap.containsKey(cls2)) {
                            D(cls2, hashSet);
                        }
                    }
                }
                obj = ev5Var.b((Context) this.d);
                hashSet.remove(cls);
                hashMap.put(cls, obj);
            } catch (Throwable th) {
                throw new yr2(th);
            }
        }
        return obj;
    }

    @Override // v22
    public final void D0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        akb akbVar;
        String str = (String) this.c;
        ts0 ts0Var = (ts0) this.d;
        long j3 = ts0Var.d;
        b32 b32Var = (b32) this.b;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = b32Var.p1;
        if (chatAttachAlertPhotoLayout.getSelectedPhotos().isEmpty()) {
            return;
        }
        HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
        chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
        if (selectedPhotos.size() == 1) {
            Object next = selectedPhotos.values().iterator().next();
            if (next instanceof vt6) {
                kgb l = kgb.l((vt6) next);
                l.J0 = j3;
                l.K0 = str;
                l.z();
                bkb D = bkb.D(ts0Var.a.getParentActivity(), ts0Var.b);
                RectF rectF = D.I;
                WindowManager.LayoutParams layoutParams = D.h;
                int i4 = D.c;
                WindowManager windowManager = D.f;
                byte b = 0;
                if (!D.d) {
                    if (li7.s1(i4).x2()) {
                        i5.b(i4);
                    } else {
                        D.w0 = j3;
                        D.x0 = str;
                        D.v0 = false;
                        D.e = false;
                        D.D2 = false;
                        if (windowManager != null && (akbVar = D.n) != null && akbVar.getParent() == null) {
                            am.v3(windowManager, D.n, layoutParams);
                            windowManager.addView(D.n, layoutParams);
                            D.g0();
                        }
                        D.L1 = l;
                        l.J0 = j3;
                        l.K0 = str;
                        D.P1 = l.K ? 1 : 0;
                        D.t0.g = false;
                        D.K = false;
                        float M = am.M(100.0f);
                        Point point = am.q;
                        rectF.set(0.0f, M, point.x, am.M(100.0f) + point.y);
                        D.H = am.M(8.0f);
                        D.r.c();
                        ojb ojbVar = D.i0;
                        boolean z5 = D.K;
                        ojbVar.setBackgroundColor((z5 || !z5) ? 0 : -14737633);
                        D.r.setTranslationX(0.0f);
                        D.r.setTranslationY(0.0f);
                        D.r.b(0.0f);
                        D.r.setScaleX(1.0f);
                        D.r.setScaleY(1.0f);
                        D.L = 0.0f;
                        am.h2(D.b);
                        kgb kgbVar = D.L1;
                        if (kgbVar != null) {
                            D.d1.setText(kgbVar.C0);
                        }
                        D.J(1, false);
                        D.l0(-1, false, false);
                        D.c1.b(false, false);
                        D.c1.b(true, true);
                        D.e(1.0f, true, new jib(D, (byte) 26));
                        D.b();
                    }
                }
                am.g3(new es0(b32Var, b), 400L);
            }
        }
    }

    @Override // v22
    public final boolean E0() {
        return true;
    }

    public final void F(yu2 yu2Var) {
        pd6 pd6Var;
        e37 e37Var = (e37) ((WeakReference) this.d).get();
        if (e37Var == null) {
            return;
        }
        F0();
        do {
            xu2 xu2Var = (xu2) yu2Var.c.poll();
            if (xu2Var == null) {
                yu2Var.f = false;
                return;
            }
            AtomicReference atomicReference = new AtomicReference();
            N(yu2Var.a);
            atomicReference.set(xu2Var.run());
            pd6Var = (pd6) atomicReference.get();
        } while (pd6Var.isDone());
        pd6Var.b(new wo1((Object) this, (Object) e37Var, (Object) yu2Var, (byte) 25), vq3.a);
    }

    public final void F0() {
        e37 e37Var = (e37) ((WeakReference) this.d).get();
        if (e37Var != null) {
            g5f.p(Looper.myLooper() == e37Var.l.getLooper());
        }
    }

    public final void G(final d27 d27Var) {
        F0();
        yu2 yu2Var = (yu2) ((ot) this.c).get(d27Var);
        if (yu2Var != null) {
            final qn8 qn8Var = yu2Var.g;
            yu2Var.g = qn8.b;
            yu2Var.c.add(new xu2(d27Var, qn8Var) { // from class: wu2
                public final /* synthetic */ d27 b;

                @Override // xu2
                public final pd6 run() {
                    e37 e37Var = (e37) ((WeakReference) x27.this.d).get();
                    if (e37Var != null) {
                        e37Var.n(this.b);
                    }
                    return pt5.b;
                }
            });
            if (yu2Var.f) {
                return;
            }
            yu2Var.f = true;
            F(yu2Var);
        }
    }

    public final yt3 H(my6 my6Var) {
        ed3 ed3Var;
        my6Var.b.getClass();
        ey6 ey6Var = my6Var.b.c;
        if (ey6Var == null) {
            return yt3.u;
        }
        synchronized (this.b) {
            if (!ey6Var.equals((ey6) this.c)) {
                this.c = ey6Var;
                this.d = A(ey6Var);
            }
            ed3Var = (ed3) this.d;
            ed3Var.getClass();
        }
        return ed3Var;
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
        dl0 dl0Var = (dl0) this.b;
        long j = 0;
        if (!dl0Var.c) {
            WeakReference weakReference = dl0Var.a;
            if ((weakReference != null ? (Bitmap) weakReference.get() : null) == bitmap) {
            }
        }
        switch (((odc) this.c).a) {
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
        dl0Var.a = bitmap != null ? new WeakReference(bitmap) : null;
        if (bitmap != null && !bitmap.isRecycled()) {
            j = bitmap.getGenerationId();
        }
        dl0Var.b = j;
        dl0Var.c = false;
        return this.d;
    }

    public bl0 J() {
        int[] iArr;
        go6 go6Var = (go6) this.b;
        int i = go6Var.a;
        int i2 = go6Var.b;
        bl0 bl0Var = new bl0(i, i2);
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
            byte[] b = go6Var.b((i2 * i4) / 5, (byte[]) this.c);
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
            throw bu7.a();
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
        byte[] a = go6Var.a();
        for (int i25 = 0; i25 < i2; i25++) {
            int i26 = i25 * i;
            for (int i27 = 0; i27 < i; i27++) {
                if ((a[i26 + i27] & 255) < i24) {
                    bl0Var.c(i27, i25);
                }
            }
        }
        return bl0Var;
    }

    public final View K(int i) {
        return ((RecyclerView) ((tf8) this.b).b).getChildAt(Q(i));
    }

    public final int L() {
        return ((RecyclerView) ((tf8) this.b).b).getChildCount() - ((ArrayList) this.d).size();
    }

    public final bu5 M() {
        F0();
        return bu5.q(((ot) this.b).values());
    }

    public final d27 N(Object obj) {
        F0();
        return (d27) ((ot) this.b).get(obj);
    }

    public final long O() {
        kd3 kd3Var = (kd3) this.d;
        if (kd3Var != null) {
            return kd3Var.d;
        }
        return -1L;
    }

    public final int Q(int i) {
        xi2 xi2Var = (xi2) this.c;
        if (i < 0) {
            return -1;
        }
        int childCount = ((RecyclerView) ((tf8) this.b).b).getChildCount();
        int i2 = i;
        while (i2 < childCount) {
            int u = i - (i2 - xi2Var.u(i2));
            if (u == 0) {
                while (xi2Var.x(i2)) {
                    i2++;
                }
                return i2;
            }
            i2 += u;
        }
        return -1;
    }

    public final e01 R(d27 d27Var) {
        F0();
        yu2 yu2Var = (yu2) ((ot) this.c).get(d27Var);
        if (yu2Var != null) {
            return yu2Var.b;
        }
        return null;
    }

    public final View S(int i) {
        return ((RecyclerView) ((tf8) this.b).b).getChildAt(i);
    }

    public final int T() {
        return ((RecyclerView) ((tf8) this.b).b).getChildCount();
    }

    public final boolean U() {
        return ((IOException) this.d) != null;
    }

    public final void V(View view) {
        ((ArrayList) this.d).add(view);
        tf8 tf8Var = (tf8) this.b;
        zf9 V = RecyclerView.V(view);
        if (V != null) {
            View view2 = V.a;
            RecyclerView recyclerView = (RecyclerView) tf8Var.b;
            int i = V.s;
            if (i != -1) {
                V.r = i;
            } else {
                WeakHashMap weakHashMap = qpc.a;
                V.r = view2.getImportantForAccessibility();
            }
            if (recyclerView.e0()) {
                V.s = 4;
                recyclerView.L0.add(V);
            } else {
                WeakHashMap weakHashMap2 = qpc.a;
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
    public final void W(g93 g93Var, Uri uri, Map map, long j, long j2, c49 c49Var) {
        la4 la4Var;
        kd3 kd3Var = new kd3(g93Var, j, j2);
        this.d = kd3Var;
        if (((la4) this.c) != null) {
            return;
        }
        la4[] g = ((oa4) this.b).g(uri, map);
        int length = g.length;
        zt5 zt5Var = bu5.b;
        l5e.b(length, "expectedSize");
        yt5 yt5Var = new yt5(length);
        boolean z = true;
        byte b = 0;
        if (g.length == 1) {
            la4Var = g[0];
            this.c = la4Var;
        } else {
            int length2 = g.length;
            int i = 0;
            while (true) {
                if (i >= length2) {
                    break;
                }
                la4 la4Var2 = g[i];
                try {
                } catch (EOFException unused) {
                    if (((la4) this.c) == null) {
                    }
                } catch (Throwable th) {
                    if (((la4) this.c) == null && kd3Var.d != j) {
                        z = false;
                    }
                    g5f.p(z);
                    kd3Var.f = 0;
                    throw th;
                }
                if (la4Var2.c(kd3Var)) {
                    this.c = la4Var2;
                    kd3Var.f = 0;
                    break;
                }
                yt5Var.d(la4Var2.e());
                if (((la4) this.c) == null) {
                }
                boolean z2 = true;
                g5f.p(z2);
                kd3Var.f = 0;
                i++;
            }
            la4 la4Var3 = (la4) this.c;
            if (la4Var3 == null) {
                String str = "None of the available extractors (" + new c26(", ").b(q1f.b(bu5.r(g), new y41(b))) + ") could read the stream.";
                uri.getClass();
                throw new fic(str, yt5Var.f());
            }
            la4Var = la4Var3;
        }
        la4Var.f(c49Var);
    }

    public final boolean X(d27 d27Var) {
        F0();
        return ((ot) this.c).get(d27Var) != null;
    }

    public final boolean Y() {
        return ((hg6) this.c) != null;
    }

    public final boolean Z(d27 d27Var, int i) {
        F0();
        yu2 yu2Var = (yu2) ((ot) this.c).get(d27Var);
        e37 e37Var = (e37) ((WeakReference) this.d).get();
        if (yu2Var == null || !yu2Var.e.a(i) || e37Var == null) {
            return false;
        }
        e37Var.t();
        return e37Var.t.q().a(i);
    }

    @Override // ufb
    public final void a(ArrayList arrayList) {
        vd1 vd1Var = (vd1) this.c;
        if (vd1Var.getParent() == null) {
            ((qd1) this.d).b.i();
        } else {
            vd1Var.setSegments(arrayList);
        }
    }

    @Override // ufb
    public final void b(long j, long j2, boolean z) {
        ((rd1) this.b).h(j, j2, z);
    }

    public final boolean b0(d27 d27Var, int i) {
        F0();
        yu2 yu2Var = (yu2) ((ot) this.c).get(d27Var);
        if (yu2Var != null) {
            aha ahaVar = yu2Var.d;
            ahaVar.getClass();
            g5f.e("Use contains(Command) for custom command", i != 0);
            Iterator<E> it = ahaVar.a.iterator();
            while (it.hasNext()) {
                if (((zga) it.next()).a == i) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // ufb
    public final void c() {
        qd1 qd1Var = (qd1) this.d;
        pd1 pd1Var = qd1Var.a;
        rd1 rd1Var = qd1Var.c;
        if (rd1Var != null) {
            rd1Var.e();
            qd1Var.c = null;
        }
        vd1 vd1Var = (vd1) this.c;
        if (vd1Var.getParent() != null) {
            pd1Var.S(vd1Var);
        }
        new m41(pd1Var.l(), pd1Var.o()).Q(R.raw.error, 36, jh6.M0(2131744282, null)).k(true);
    }

    public final boolean c0(d27 d27Var, zga zgaVar) {
        F0();
        yu2 yu2Var = (yu2) ((ot) this.c).get(d27Var);
        if (yu2Var == null) {
            return false;
        }
        nu5 nu5Var = yu2Var.d.a;
        zgaVar.getClass();
        return nu5Var.contains(zgaVar) || bp2.i(zgaVar.b);
    }

    public final void d(Object obj, d27 d27Var, aha ahaVar, qn8 qn8Var) {
        ot otVar = (ot) this.c;
        F0();
        d27 N = N(obj);
        if (N != null) {
            yu2 yu2Var = (yu2) otVar.get(N);
            yu2Var.getClass();
            yu2Var.d = ahaVar;
            yu2Var.e = qn8Var;
            return;
        }
        ((ot) this.b).put(obj, d27Var);
        j0c j0cVar = j0c.a;
        lac lacVar = lac.b;
        e37 e37Var = (e37) ((WeakReference) this.d).get();
        if (e37Var != null) {
            e37Var.t();
            fo8 fo8Var = e37Var.t;
            j0cVar = fo8Var.T0();
            if (fo8Var.m0(30)) {
                lacVar = fo8Var.f0();
            }
        }
        e01 e01Var = new e01();
        e01Var.c = new Object();
        e01Var.d = new ot(0);
        otVar.put(d27Var, new yu2(obj, e01Var, ahaVar, qn8Var, j0cVar, lacVar));
    }

    @Override // tg8
    public final boolean e() {
        return true;
    }

    public final void e0(jg6 jg6Var) {
        lh9 lh9Var = (lh9) this.b;
        hg6 hg6Var = (hg6) this.c;
        if (hg6Var != null) {
            hg6Var.a(true);
        }
        if (jg6Var != null) {
            lh9Var.execute(new ow3(jg6Var, (byte) 24));
        }
        pb5 pb5Var = lh9Var.b;
        lh9Var.a.shutdown();
    }

    @Override // lg6
    public final void f() {
        IOException iOException = (IOException) this.d;
        if (iOException != null) {
            throw iOException;
        }
        hg6 hg6Var = (hg6) this.c;
        if (hg6Var != null) {
            int i = hg6Var.a;
            IOException iOException2 = hg6Var.e;
            if (iOException2 != null && hg6Var.f > i) {
                throw iOException2;
            }
        }
    }

    public final void f0(gk gkVar) {
        zn8 zn8Var = (zn8) ((HashMap) this.b).remove(gkVar);
        zn8Var.getClass();
        le3 le3Var = (le3) ((me3) this.d).o.get(zn8Var);
        if (le3Var != null) {
            synchronized (le3Var) {
                le3Var.d--;
            }
        }
    }

    public final void g0() {
        RecyclerView recyclerView;
        int i;
        ((xi2) this.c).A();
        ArrayList arrayList = (ArrayList) this.d;
        int size = arrayList.size();
        while (true) {
            size--;
            recyclerView = (RecyclerView) ((tf8) this.b).b;
            if (size < 0) {
                break;
            }
            zf9 V = RecyclerView.V((View) arrayList.get(size));
            if (V != null) {
                int i2 = V.r;
                if (recyclerView.e0()) {
                    V.s = i2;
                    recyclerView.L0.add(V);
                } else {
                    View view = V.a;
                    WeakHashMap weakHashMap = qpc.a;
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

    public final void h(d27 d27Var, int i, xu2 xu2Var) {
        F0();
        yu2 yu2Var = (yu2) ((ot) this.c).get(d27Var);
        if (yu2Var != null) {
            qn8 qn8Var = yu2Var.g;
            qn8Var.getClass();
            pn8 pn8Var = new pn8(qn8Var);
            pn8Var.a.b(i);
            yu2Var.g = pn8Var.b();
            yu2Var.c.add(xu2Var);
        }
    }

    public final void i(oj2 oj2Var) {
        if (((lj2) this.b) == null) {
            this.b = new lj2();
        }
        for (int i = 0; i < oj2Var.a.size(); i++) {
            lj2 lj2Var = (lj2) this.b;
            nj2 e2 = oj2Var.e(i);
            lj2Var.h.put(e2.d, e2);
            lj2Var.g();
        }
    }

    public final void i0(d27 d27Var) {
        ArrayList arrayList;
        F0();
        yu2 yu2Var = (yu2) ((ot) this.c).remove(d27Var);
        if (yu2Var != null) {
            ((ot) this.b).remove(yu2Var.a);
            e01 e01Var = yu2Var.b;
            synchronized (e01Var.c) {
                e01Var.b = true;
                arrayList = new ArrayList(((ot) e01Var.d).values());
                ((ot) e01Var.d).clear();
            }
            int size = arrayList.size();
            byte b = 0;
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((bga) obj).o();
            }
            e37 e37Var = (e37) ((WeakReference) this.d).get();
            if (e37Var == null || e37Var.i()) {
                return;
            }
            nkc.X(e37Var.l, new vu2(e37Var, d27Var, b));
        }
    }

    public final void j(int i, View view, boolean z) {
        RecyclerView recyclerView = (RecyclerView) ((tf8) this.b).b;
        int childCount = i < 0 ? recyclerView.getChildCount() : Q(i);
        ((xi2) this.c).y(childCount, z);
        if (z) {
            V(view);
        }
        recyclerView.addView(view, childCount);
        zf9 V = RecyclerView.V(view);
        recyclerView.i0(view);
        df9 df9Var = recyclerView.x;
        if (df9Var != null && V != null) {
            df9Var.y(V);
        }
        ArrayList arrayList = recyclerView.Q;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((mf9) recyclerView.Q.get(size)).c();
            }
        }
    }

    public final void j0(oj2 oj2Var) {
        if (((lj2) this.b) != null) {
            for (int i = 0; i < oj2Var.a.size(); i++) {
                lj2 lj2Var = (lj2) this.b;
                lj2Var.h.remove(oj2Var.e(i).d);
                lj2Var.g();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0064  */
    @Override // dc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l(View view, sc9 sc9Var, boolean z, boolean z2) {
        float f2;
        tc9 tc9Var;
        qc9 k;
        float f3;
        int i;
        float f4;
        hw1 hw1Var = (hw1) this.d;
        rg0 M6 = hw1Var.M6(((ca7) this.b).f1(), true);
        float f5 = 0.0f;
        if (M6 instanceof td2) {
            tc9 tc9Var2 = ((td2) M6).N;
            qc9 k2 = tc9Var2.k(sc9Var);
            if (k2 == null) {
                f4 = 0.0f;
                f2 = f5;
                f5 = f4;
                hw1Var.xb(M6, (ca7) this.b, (ec9) this.c, view, f2, f5, sc9Var, false, (sc9Var == null && sc9Var.a) ? true : z, z2, false);
            }
            f5 = tc9Var2.b + k2.w + (k2.z / 2.0f);
            f3 = tc9Var2.c + k2.x;
            i = k2.A;
        } else if (!(M6 instanceof mm1) || (k = (tc9Var = ((mm1) M6).E0).k(sc9Var)) == null) {
            f2 = 0.0f;
            hw1Var.xb(M6, (ca7) this.b, (ec9) this.c, view, f2, f5, sc9Var, false, (sc9Var == null && sc9Var.a) ? true : z, z2, false);
        } else {
            f5 = tc9Var.b + k.w + (k.z / 2.0f);
            f3 = tc9Var.c + k.x;
            i = k.A;
        }
        f4 = f3 + (i / 2.0f);
        f2 = f5;
        f5 = f4;
        hw1Var.xb(M6, (ca7) this.b, (ec9) this.c, view, f2, f5, sc9Var, false, (sc9Var == null && sc9Var.a) ? true : z, z2, false);
    }

    public final void l0(boolean z) {
        ((k27) this.b).a.setActive(z);
        Iterator it = ((ArrayList) this.d).iterator();
        if (it.hasNext()) {
            throw xz6.l(it);
        }
    }

    @Override // v22
    public final void m(p1 p1Var) {
        p1Var.run();
    }

    public final void m0(String str) {
        if (str != null) {
            this.b = str;
        } else {
            t8d.i("Null backendName");
        }
    }

    @Override // dc9
    public final boolean n() {
        return true;
    }

    public final void n0(j27 j27Var, Handler handler) {
        k27 k27Var = (k27) this.b;
        if (j27Var == null) {
            k27Var.d(null, null);
            return;
        }
        if (handler == null) {
            handler = new Handler();
        }
        k27Var.d(j27Var, handler);
    }

    @Override // dc9
    public final boolean o() {
        return false;
    }

    @Override // tg8
    public final void p() {
        ((h52) this.c).f0.A();
    }

    public final void p0(ij2 ij2Var) {
        oj2 oj2Var;
        oj2 oj2Var2 = (oj2) this.c;
        if (oj2Var2 != null && ((ij2) this.d) == null && ij2Var != null) {
            i(oj2Var2);
        }
        if (((ij2) this.d) != null && (oj2Var = (oj2) this.c) != null && ij2Var == null) {
            j0(oj2Var);
        }
        ij2 ij2Var2 = (ij2) this.d;
        if (ij2Var2 != null) {
            ph9 ph9Var = ij2Var2.a;
            f5f.e("Must be called from the main thread.");
            ph9Var.i.remove(ij2Var2);
        }
        if (ij2Var != null) {
            ij2Var.a.p(ij2Var);
            oj2 oj2Var3 = (oj2) this.c;
            if (oj2Var3 != null) {
                ij2Var.d = oj2Var3;
                ij2Var.g = 0;
                ij2Var.h = 0;
                ij2Var.p();
            }
        }
        this.d = ij2Var;
    }

    @Override // tg8
    public final void q(int i, boolean z, boolean z2) {
        if (z) {
            return;
        }
        h52 h52Var = (h52) this.c;
        HashMap hashMap = (HashMap) this.b;
        ArrayList arrayList = (ArrayList) this.d;
        b32 b32Var = h52Var.d;
        if (hashMap.isEmpty() || h52Var.f0 == null || h52Var.W) {
            return;
        }
        h52Var.W = true;
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            Object obj = hashMap.get(arrayList.get(i2));
            hfa hfaVar = new hfa();
            arrayList2.add(hfaVar);
            if (obj instanceof vt6) {
                vt6 vt6Var = (vt6) obj;
                String str = vt6Var.h;
                if (str != null) {
                    hfaVar.c = str;
                } else {
                    hfaVar.c = vt6Var.I;
                }
                hfaVar.e = vt6Var.c;
                hfaVar.f = vt6Var.g;
                hfaVar.k = vt6Var.s;
                hfaVar.o = vt6Var.b;
                CharSequence charSequence = vt6Var.a;
                hfaVar.d = charSequence != null ? charSequence.toString() : null;
                hfaVar.i = vt6Var.n;
                hfaVar.j = vt6Var.r;
                hfaVar.h = vt6Var.x;
            }
        }
        ck.X(b32Var.N2, b32Var.k0(), arrayList2.size() + b32Var.f0(), new t42(h52Var, arrayList2, z2, i, (byte) 0));
    }

    public final void q0(MediaMetadataCompat mediaMetadataCompat) {
        MediaMetadata mediaMetadata;
        k27 k27Var = (k27) this.b;
        k27Var.h = mediaMetadataCompat;
        MediaSession mediaSession = k27Var.a;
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
    public final void r0(android.support.v4.media.session.PlaybackStateCompat r9) {
        /*
            r8 = this;
            java.lang.Object r8 = r8.b
            k27 r8 = (k27) r8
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
            wp5 r2 = (wp5) r2     // Catch: java.lang.Throwable -> L8b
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
            android.media.session.PlaybackState$Builder r1 = gn8.d()
            int r2 = r9.a
            long r3 = r9.b
            float r5 = r9.d
            long r6 = r9.n
            gn8.x(r1, r2, r3, r5, r6)
            long r2 = r9.c
            gn8.u(r1, r2)
            long r2 = r9.e
            gn8.s(r1, r2)
            java.lang.CharSequence r0 = r9.h
            gn8.v(r1, r0)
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
            android.media.session.PlaybackState$CustomAction$Builder r5 = gn8.e(r5, r6, r7)
            android.os.Bundle r4 = r4.d
            gn8.w(r5, r4)
            android.media.session.PlaybackState$CustomAction r5 = gn8.b(r5)
        L71:
            gn8.a(r1, r5)
            goto L50
        L75:
            long r2 = r9.s
            gn8.t(r1, r2)
            android.os.Bundle r0 = r9.w
            hn8.b(r1, r0)
            android.media.session.PlaybackState r0 = gn8.c(r1)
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
        throw new UnsupportedOperationException("Method not decompiled: x27.r0(android.support.v4.media.session.PlaybackStateCompat):void");
    }

    public final void s(View view, int i, ViewGroup.LayoutParams layoutParams, boolean z) {
        RecyclerView recyclerView = (RecyclerView) ((tf8) this.b).b;
        int childCount = i < 0 ? recyclerView.getChildCount() : Q(i);
        ((xi2) this.c).y(childCount, z);
        if (z) {
            V(view);
        }
        zf9 V = RecyclerView.V(view);
        if (V != null) {
            if (!V.l() && !V.r()) {
                throw new IllegalArgumentException("Called attach on a child which is not detached: " + V + recyclerView.D());
            }
            V.l &= -257;
        }
        recyclerView.attachViewToParent(view, childCount, layoutParams);
    }

    public final void s0(ArrayList arrayList) {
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
                    ih6.i("queue shouldn't have null items");
                    return;
                }
                long j = mediaSessionCompat$QueueItem.b;
                if (hashSet.contains(Long.valueOf(j))) {
                    Log.e("MediaSessionCompat", xz6.n(j, "Found duplicate queue id: "), new IllegalArgumentException("id of each queue item should be unique"));
                }
                hashSet.add(Long.valueOf(j));
            }
        }
        k27 k27Var = (k27) this.b;
        MediaSession mediaSession = k27Var.a;
        k27Var.g = arrayList;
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
                queueItem = t27.a(mediaSessionCompat$QueueItem2.a.b(), mediaSessionCompat$QueueItem2.b);
                mediaSessionCompat$QueueItem2.c = queueItem;
            }
            arrayList2.add(queueItem);
        }
        mediaSession.setQueue(arrayList2);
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
    public final void t0(int r4) {
        /*
            r3 = this;
            java.lang.Object r3 = r3.b
            k27 r3 = (k27) r3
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
            wp5 r2 = (wp5) r2     // Catch: java.lang.Throwable -> L2c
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
        throw new UnsupportedOperationException("Method not decompiled: x27.t0(int):void");
    }

    public final String toString() {
        switch (this.a) {
            case 21:
                return ((xi2) this.c).toString() + ", hidden list:" + ((ArrayList) this.d).size();
            default:
                return super.toString();
        }
    }

    public final bc0 u() {
        String str = ((String) this.b) == null ? " backendName" : "";
        if (((ju8) this.d) == null) {
            str = str.concat(" priority");
        }
        if (str.isEmpty()) {
            return new bc0((String) this.b, (byte[]) this.c, (ju8) this.d);
        }
        xpb.d("Missing required properties:".concat(str));
        return null;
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
    public final void u0(int r4) {
        /*
            r3 = this;
            java.lang.Object r3 = r3.b
            k27 r3 = (k27) r3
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
            wp5 r2 = (wp5) r2     // Catch: java.lang.Throwable -> L2c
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
        throw new UnsupportedOperationException("Method not decompiled: x27.u0(int):void");
    }

    public final void v() {
        hg6 hg6Var = (hg6) this.c;
        hg6Var.getClass();
        hg6Var.a(false);
    }

    public final void v0(ig6 ig6Var, fg6 fg6Var, int i) {
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        this.d = null;
        hg6 hg6Var = new hg6(this, myLooper, ig6Var, fg6Var, i, SystemClock.elapsedRealtime());
        g5f.p(((hg6) this.c) == null);
        this.c = hg6Var;
        hg6Var.b();
    }

    @Override // v22
    public final boolean w() {
        return false;
    }

    public final FileOutputStream w0() {
        File file = (File) this.c;
        File file2 = (File) this.d;
        if (file2.exists()) {
            k0(file2, (File) this.b);
        }
        try {
            return new FileOutputStream(file);
        } catch (FileNotFoundException unused) {
            if (!file.getParentFile().mkdirs()) {
                ug.f(file, "Failed to create directory for ");
                return null;
            }
            try {
                return new FileOutputStream(file);
            } catch (FileNotFoundException e2) {
                throw new IOException("Failed to create new file " + file, e2);
            }
        }
    }

    public final synchronized void x0() {
        ((me3) this.d).c.E();
    }

    @Override // dc9
    public final boolean y() {
        return false;
    }

    @Override // v22
    public final void a0() {
    }

    @Override // tg8
    public final void g() {
    }

    @Override // v22
    public final void h0() {
    }

    @Override // dc9
    public final void t() {
    }

    @Override // tg8
    public final void k(Editable editable) {
    }

    @Override // v22
    public final void o0(Object obj) {
    }

    @Override // v22
    public final void z0(TLRPC.User user) {
    }

    public /* synthetic */ x27(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public /* synthetic */ x27(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }

    public /* synthetic */ x27(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public x27(CastDevice castDevice, ivf ivfVar) {
        this.a = (byte) 15;
        f5f.i(castDevice, "CastDevice parameter cannot be null");
        this.b = castDevice;
        this.c = ivfVar;
    }

    public x27(odc odcVar) {
        this.a = (byte) 9;
        dl0 dl0Var = new dl0();
        dl0Var.c = true;
        this.b = dl0Var;
        this.c = odcVar;
    }

    public x27(ExecutorService executorService, ExecutorService executorService2) {
        this.a = (byte) 3;
        executorService.getClass();
        executorService2.getClass();
        this.b = new m23(executorService);
        this.c = new m23(executorService);
        Tasks.forResult(null);
        this.d = new m23(executorService2);
    }

    public x27(go6 go6Var) {
        this.a = (byte) 4;
        this.b = go6Var;
        this.c = w;
        this.d = new int[32];
    }

    public x27() {
        this.a = (byte) 28;
        this.b = new Object();
    }

    public x27(tf8 tf8Var) {
        this.a = (byte) 21;
        this.b = tf8Var;
        this.c = new xi2((byte) 0);
        this.d = new ArrayList();
    }

    public x27(qg4 qg4Var) {
        this.a = (byte) 2;
        this.c = null;
        this.d = null;
        this.b = qg4Var;
    }

    public x27(File file) {
        this.a = (byte) 7;
        this.b = file;
        this.c = new File(file.getPath() + ".new");
        this.d = new File(file.getPath() + ".bak");
    }

    public x27(e37 e37Var) {
        this.a = (byte) 25;
        this.b = new ot(0);
        this.c = new ot(0);
        this.d = new WeakReference(e37Var);
    }

    public x27(Context context) {
        this.a = (byte) 1;
        this.d = context.getApplicationContext();
        this.c = new HashSet();
        this.b = new HashMap();
    }

    public x27(byte[] bArr, pd6 pd6Var) {
        this.a = (byte) 12;
        this.b = bArr;
        this.c = null;
        this.d = pd6Var;
    }

    public x27(uy6 uy6Var, pd6 pd6Var) {
        this.a = (byte) 12;
        this.b = uy6Var.k;
        this.c = uy6Var.n;
        this.d = pd6Var;
    }

    public x27(w30[] w30VarArr) {
        this.a = (byte) 27;
        dta dtaVar = new dta();
        dtaVar.m = 0;
        dtaVar.o = 0;
        dtaVar.p = 0;
        byte[] bArr = nkc.b;
        dtaVar.n = bArr;
        dtaVar.q = bArr;
        kwa kwaVar = new kwa();
        kwaVar.b = 1.0f;
        kwaVar.c = 1.0f;
        s30 s30Var = s30.e;
        kwaVar.d = s30Var;
        kwaVar.e = s30Var;
        kwaVar.f = s30Var;
        kwaVar.g = s30Var;
        ByteBuffer byteBuffer = w30.a;
        kwaVar.j = byteBuffer;
        kwaVar.k = byteBuffer;
        w30[] w30VarArr2 = new w30[w30VarArr.length + 2];
        this.b = w30VarArr2;
        System.arraycopy(w30VarArr, 0, w30VarArr2, 0, w30VarArr.length);
        this.c = dtaVar;
        this.d = kwaVar;
        w30VarArr2[w30VarArr.length] = dtaVar;
        w30VarArr2[w30VarArr.length + 1] = kwaVar;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public x27(String str) {
        this((Object) new lh9(Executors.newSingleThreadExecutor(new pt2(r4, (byte) 1)), new pb5((byte) 23)), (byte) 5);
        this.a = (byte) 5;
        String concat = "ExoPlayer:Loader:".concat(str);
        String str2 = nkc.a;
    }

    public x27(a55 a55Var) {
        this.a = (byte) 6;
        this.b = a55Var;
        this.c = Choreographer.getInstance();
        this.d = new no(this, (byte) 0);
    }

    public x27(h52 h52Var, HashMap hashMap, ArrayList arrayList) {
        this.a = (byte) 19;
        this.c = h52Var;
        this.b = hashMap;
        this.d = arrayList;
    }

    public /* synthetic */ x27(byte b) {
        this.a = b;
    }

    public x27(me3 me3Var, zn8 zn8Var) {
        this.a = (byte) 29;
        this.d = me3Var;
        this.b = new HashMap();
        this.c = zn8Var;
    }

    @Override // v22
    public final void y0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    @Override // dc9
    public final void r(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
    }
}
