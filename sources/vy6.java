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
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public class vy6 implements vb6, q12, bab, p69, hb8 {
    public static int e;
    public static volatile vy6 f;
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;
    public static final Object h = new Object();
    public static final bz2 n = new bz2(0);
    public static final sa r = new sa(29);
    public static final t03 s = new t03();
    public static final byte[] w = new byte[0];
    public static final qb6 x = new qb6(0, -9223372036854775807L);
    public static final qb6 y = new qb6(2, -9223372036854775807L);
    public static final qb6 E = new qb6(3, -9223372036854775807L);

    public vy6(Context context, String str, ComponentName componentName, PendingIntent pendingIntent) {
        iy6 iy6Var;
        this.a = (byte) 0;
        this.d = new ArrayList();
        ComponentName componentName2 = null;
        if (context == null) {
            kr5.i("context must not be null");
            throw null;
        }
        if (TextUtils.isEmpty(str)) {
            kr5.i("tag must not be null or empty");
            throw null;
        }
        if (componentName == null) {
            int i = tjb.b;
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
            iy6Var = new oy6(context, str);
            this.b = iy6Var;
        } else if (i2 >= 28) {
            iy6Var = new my6(context, str);
            this.b = iy6Var;
        } else {
            iy6Var = new iy6(context, str);
            this.b = iy6Var;
        }
        iy6 iy6Var2 = iy6Var;
        p0(new fy6((byte) 1), new Handler(Looper.myLooper() != null ? Looper.myLooper() : Looper.getMainLooper()));
        iy6Var.a.setMediaButtonReceiver(pendingIntent);
        this.c = new rn4(context, iy6Var2.c);
        if (e == 0) {
            e = (int) (TypedValue.applyDimension(1, 320.0f, context.getResources().getDisplayMetrics()) + 0.5f);
        }
    }

    public static Bundle B0(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        D(bundle);
        try {
            bundle.isEmpty();
            return bundle;
        } catch (BadParcelableException unused) {
            Log.e("MediaSessionCompat", "Could not unparcel the data.");
            return null;
        }
    }

    public static void D(Bundle bundle) {
        if (bundle != null) {
            bundle.setClassLoader(vy6.class.getClassLoader());
        }
    }

    public static vy6 O(Context context) {
        if (f == null) {
            synchronized (h) {
                if (f == null) {
                    f = new vy6(context);
                }
            }
        }
        return f;
    }

    public static void d0(ce4 ce4Var, String str, String str2) {
        if (str == null || str2 == null) {
            return;
        }
        try {
            ce4Var.b(str, "aqs.".concat(str2)).createNewFile();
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

    public static final void v() {
        if (((Boolean) new s03(0, s, t03.class, "isBackgroundThread", "isBackgroundThread()Z", 0, (byte) 0).invoke()).booleanValue()) {
            return;
        }
        String str = "Must be called on a background thread, was called on " + Thread.currentThread().getName() + '.';
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", str, null);
        }
    }

    public static final void w() {
        if (((Boolean) new s03(0, s, t03.class, "isBlockingThread", "isBlockingThread()Z", 0, (byte) 1).invoke()).booleanValue()) {
            return;
        }
        String str = "Must be called on a blocking thread, was called on " + Thread.currentThread().getName() + '.';
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", str, null);
        }
    }

    public static fb3 x(bu6 bu6Var) {
        si4 si4Var = new si4((byte) 5);
        si4Var.d = null;
        Uri uri = bu6Var.b;
        String uri2 = uri == null ? null : uri.toString();
        boolean z = bu6Var.f;
        si4 si4Var2 = new si4();
        yye.f((z && TextUtils.isEmpty(uri2)) ? false : true);
        si4Var2.b = si4Var;
        si4Var2.c = uri2;
        si4Var2.a = z;
        si4Var2.d = new HashMap();
        sp5 sp5Var = bu6Var.c;
        aq5 aq5Var = sp5Var.a;
        if (aq5Var == null) {
            aq5Var = sp5Var.c();
            sp5Var.a = aq5Var;
        }
        mcc it = aq5Var.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            str.getClass();
            str2.getClass();
            synchronized (((HashMap) si4Var2.d)) {
                ((HashMap) si4Var2.d).put(str, str2);
            }
        }
        HashMap hashMap = new HashMap();
        int i = p51.a;
        w9f w9fVar = new w9f((byte) 17);
        UUID uuid = bu6Var.a;
        uuid.getClass();
        boolean z2 = bu6Var.d;
        boolean z3 = bu6Var.e;
        int[] e2 = vse.e(bu6Var.g);
        int length = e2.length;
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = e2[i2];
            yye.f(i3 == 2 || i3 == 1);
        }
        fb3 fb3Var = new fb3(uuid, si4Var2, hashMap, z2, (int[]) e2.clone(), z3, w9fVar);
        byte[] bArr = bu6Var.h;
        byte[] copyOf = bArr != null ? Arrays.copyOf(bArr, bArr.length) : null;
        yye.p(fb3Var.x.isEmpty());
        fb3Var.L = copyOf;
        return fb3Var;
    }

    public final void A(Bundle bundle) {
        HashSet hashSet = (HashSet) this.c;
        String string = ((Context) this.d).getString(R.string.androidx_startup);
        if (bundle != null) {
            try {
                HashSet hashSet2 = new HashSet();
                for (String str : bundle.keySet()) {
                    if (string.equals(bundle.getString(str, null))) {
                        Class<?> cls = Class.forName(str);
                        if (rq5.class.isAssignableFrom(cls)) {
                            hashSet.add(cls);
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    B((Class) it.next(), hashSet2);
                }
            } catch (ClassNotFoundException e2) {
                throw new iq2(e2);
            }
        }
    }

    public final void A0(View view) {
        if (((ArrayList) this.d).remove(view)) {
            r29 r29Var = (r29) this.b;
            na9 V = RecyclerView.V(view);
            if (V != null) {
                RecyclerView recyclerView = (RecyclerView) r29Var.b;
                int i = V.r;
                if (recyclerView.e0()) {
                    V.s = i;
                    recyclerView.L0.add(V);
                } else {
                    View view2 = V.a;
                    WeakHashMap weakHashMap = zjc.a;
                    view2.setImportantForAccessibility(i);
                }
                V.r = 0;
            }
        }
    }

    public final Object B(Class cls, HashSet hashSet) {
        Object obj;
        HashMap hashMap = (HashMap) this.b;
        if (o3f.b()) {
            try {
                o3f.a(cls.getSimpleName());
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
                rq5 rq5Var = (rq5) cls.getDeclaredConstructor(null).newInstance(null);
                List<Class> a = rq5Var.a();
                if (!a.isEmpty()) {
                    for (Class cls2 : a) {
                        if (!hashMap.containsKey(cls2)) {
                            B(cls2, hashSet);
                        }
                    }
                }
                obj = rq5Var.b((Context) this.d);
                hashSet.remove(cls);
                hashMap.put(cls, obj);
            } catch (Throwable th) {
                throw new iq2(th);
            }
        }
        return obj;
    }

    @Override // hb8
    public final void C(int i, boolean z, boolean z2) {
        if (z) {
            return;
        }
        z32 z32Var = (z32) this.c;
        HashMap hashMap = (HashMap) this.b;
        ArrayList arrayList = (ArrayList) this.d;
        s12 s12Var = z32Var.b;
        if (hashMap.isEmpty() || z32Var.R == null || z32Var.L) {
            return;
        }
        z32Var.L = true;
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            Object obj = hashMap.get(arrayList.get(i2));
            daa daaVar = new daa();
            arrayList2.add(daaVar);
            if (obj instanceof rp6) {
                rp6 rp6Var = (rp6) obj;
                String str = rp6Var.h;
                if (str != null) {
                    daaVar.c = str;
                } else {
                    daaVar.c = rp6Var.I;
                }
                daaVar.e = rp6Var.c;
                daaVar.f = rp6Var.g;
                daaVar.k = rp6Var.s;
                daaVar.o = rp6Var.b;
                CharSequence charSequence = rp6Var.a;
                daaVar.d = charSequence != null ? charSequence.toString() : null;
                daaVar.i = rp6Var.n;
                daaVar.j = rp6Var.r;
                daaVar.h = rp6Var.x;
            }
        }
        ij.X(s12Var.G3, s12Var.W0(), arrayList2.size() + s12Var.S0(), new l32(z32Var, i, arrayList2, z2, (byte) 0));
    }

    public final void C0(boolean z, float f2) {
        a8[] a8VarArr = (a8[]) this.d;
        for (int i = 0; i < a8VarArr.length; i++) {
            if (!z || ((i != 0 || Math.abs(f2 - 0.2f) >= 0.01f) && ((i != 1 || Math.abs(f2 - 0.5f) >= 0.1f) && ((i != 2 || Math.abs(f2 - 1.0f) >= 0.1f) && ((i != 3 || Math.abs(f2 - 1.5f) >= 0.1f) && (i != 4 || Math.abs(f2 - 2.0f) >= 0.1f)))))) {
                a8VarArr[i].d(-328966, -328966);
            } else {
                a8VarArr[i].d(-9718023, -9718023);
            }
        }
        ((v7) this.c).e(true, f2);
    }

    public final void D0() {
        cz6 cz6Var = (cz6) ((WeakReference) this.d).get();
        if (cz6Var != null) {
            yye.p(Looper.myLooper() == cz6Var.l.getLooper());
        }
    }

    public final void E(dt2 dt2Var) {
        a96 a96Var;
        cz6 cz6Var = (cz6) ((WeakReference) this.d).get();
        if (cz6Var == null) {
            return;
        }
        D0();
        do {
            ct2 ct2Var = (ct2) dt2Var.c.poll();
            if (ct2Var == null) {
                dt2Var.f = false;
                return;
            }
            AtomicReference atomicReference = new AtomicReference();
            M(dt2Var.a);
            atomicReference.set(ct2Var.run());
            a96Var = (a96) atomicReference.get();
        } while (a96Var.isDone());
        a96Var.b(new qn1(this, cz6Var, dt2Var, (byte) 27), wo3.a);
    }

    @Override // q12
    public final boolean E0() {
        return true;
    }

    public final void F(final by6 by6Var) {
        D0();
        dt2 dt2Var = (dt2) ((ps) this.c).get(by6Var);
        if (dt2Var != null) {
            final bi8 bi8Var = dt2Var.g;
            dt2Var.g = bi8.b;
            dt2Var.c.add(new ct2(by6Var, bi8Var) { // from class: bt2
                public final /* synthetic */ by6 b;

                @Override // ct2
                public final a96 run() {
                    cz6 cz6Var = (cz6) ((WeakReference) vy6.this.d).get();
                    if (cz6Var != null) {
                        cz6Var.n(this.b);
                    }
                    return cp5.b;
                }
            });
            if (dt2Var.f) {
                return;
            }
            dt2Var.f = true;
            E(dt2Var);
        }
    }

    public final zr3 G(ju6 ju6Var) {
        fb3 fb3Var;
        ju6Var.b.getClass();
        bu6 bu6Var = ju6Var.b.c;
        if (bu6Var == null) {
            return zr3.u;
        }
        synchronized (this.b) {
            if (!bu6Var.equals((bu6) this.c)) {
                this.c = bu6Var;
                this.d = x(bu6Var);
            }
            fb3Var = (fb3) this.d;
            fb3Var.getClass();
        }
        return fb3Var;
    }

    public final Object H(Bitmap bitmap) {
        tj0 tj0Var = (tj0) this.b;
        if (tj0Var.a(bitmap)) {
            this.d = ((yj0) this.c).a(bitmap);
            tj0Var.b(bitmap);
        }
        return this.d;
    }

    public rj0 I() {
        int[] iArr;
        pj6 pj6Var = (pj6) this.b;
        int i = pj6Var.a;
        int i2 = pj6Var.b;
        rj0 rj0Var = new rj0(i, i2);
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
            byte[] b = pj6Var.b((i2 * i4) / 5, (byte[]) this.c);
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
            throw oo7.a();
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
        byte[] a = pj6Var.a();
        for (int i25 = 0; i25 < i2; i25++) {
            int i26 = i25 * i;
            for (int i27 = 0; i27 < i; i27++) {
                if ((a[i26 + i27] & 255) < i24) {
                    rj0Var.c(i27, i25);
                }
            }
        }
        return rj0Var;
    }

    public final View J(int i) {
        return ((RecyclerView) ((r29) this.b).b).getChildAt(P(i));
    }

    public final int K() {
        return ((RecyclerView) ((r29) this.b).b).getChildCount() - ((ArrayList) this.d).size();
    }

    public final op5 L() {
        D0();
        return op5.q(((ps) this.b).values());
    }

    public final by6 M(Object obj) {
        D0();
        return (by6) ((ps) this.b).get(obj);
    }

    public final long N() {
        lb3 lb3Var = (lb3) this.d;
        if (lb3Var != null) {
            return lb3Var.d;
        }
        return -1L;
    }

    @Override // q12
    public final void O0(vq0 vq0Var) {
        vq0Var.run();
    }

    public final int P(int i) {
        hh2 hh2Var = (hh2) this.c;
        if (i < 0) {
            return -1;
        }
        int childCount = ((RecyclerView) ((r29) this.b).b).getChildCount();
        int i2 = i;
        while (i2 < childCount) {
            int s2 = i - (i2 - hh2Var.s(i2));
            if (s2 == 0) {
                while (hh2Var.w(i2)) {
                    i2++;
                }
                return i2;
            }
            i2 += s2;
        }
        return -1;
    }

    public final wy0 Q(by6 by6Var) {
        D0();
        dt2 dt2Var = (dt2) ((ps) this.c).get(by6Var);
        if (dt2Var != null) {
            return dt2Var.b;
        }
        return null;
    }

    public final View S(int i) {
        return ((RecyclerView) ((r29) this.b).b).getChildAt(i);
    }

    public final int T() {
        return ((RecyclerView) ((r29) this.b).b).getChildCount();
    }

    public final boolean U() {
        return ((IOException) this.d) != null;
    }

    public final void W(View view) {
        ((ArrayList) this.d).add(view);
        r29 r29Var = (r29) this.b;
        na9 V = RecyclerView.V(view);
        if (V != null) {
            View view2 = V.a;
            RecyclerView recyclerView = (RecyclerView) r29Var.b;
            int i = V.s;
            if (i != -1) {
                V.r = i;
            } else {
                WeakHashMap weakHashMap = zjc.a;
                V.r = view2.getImportantForAccessibility();
            }
            if (recyclerView.e0()) {
                V.s = 4;
                recyclerView.L0.add(V);
            } else {
                WeakHashMap weakHashMap2 = zjc.a;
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
    public final void X(i73 i73Var, Uri uri, Map map, long j, long j2, iy8 iy8Var) {
        n84 n84Var;
        lb3 lb3Var = new lb3(i73Var, j, j2);
        this.d = lb3Var;
        if (((n84) this.c) != null) {
            return;
        }
        n84[] f2 = ((q84) this.b).f(uri, map);
        int length = f2.length;
        mp5 mp5Var = op5.b;
        xyd.b(length, "expectedSize");
        lp5 lp5Var = new lp5(length);
        boolean z = true;
        byte b = 0;
        if (f2.length == 1) {
            n84Var = f2[0];
            this.c = n84Var;
        } else {
            int length2 = f2.length;
            int i = 0;
            while (true) {
                if (i >= length2) {
                    break;
                }
                n84 n84Var2 = f2[i];
                try {
                } catch (EOFException unused) {
                    if (((n84) this.c) == null) {
                    }
                } catch (Throwable th) {
                    if (((n84) this.c) == null && lb3Var.d != j) {
                        z = false;
                    }
                    yye.p(z);
                    lb3Var.f = 0;
                    throw th;
                }
                if (n84Var2.c(lb3Var)) {
                    this.c = n84Var2;
                    lb3Var.f = 0;
                    break;
                }
                lp5Var.d(n84Var2.e());
                if (((n84) this.c) == null) {
                }
                boolean z2 = true;
                yye.p(z2);
                lb3Var.f = 0;
                i++;
            }
            n84 n84Var3 = (n84) this.c;
            if (n84Var3 == null) {
                String str = "None of the available extractors (" + new px5(", ", (byte) 0).b(lve.b(op5.r(f2), new q31(b))) + ") could read the stream.";
                uri.getClass();
                throw new qcc(str, lp5Var.f());
            }
            n84Var = n84Var3;
        }
        n84Var.f(iy8Var);
    }

    public final boolean Y(by6 by6Var) {
        D0();
        return ((ps) this.c).get(by6Var) != null;
    }

    public final boolean Z() {
        return ((rb6) this.c) != null;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0064  */
    @Override // p69
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(View view, e79 e79Var, boolean z, boolean z2) {
        float f2;
        f79 f79Var;
        c79 k;
        float f3;
        int i;
        float f4;
        cv1 cv1Var = (cv1) this.d;
        jf0 K6 = cv1Var.K6(((y57) this.b).e1(), true);
        float f5 = 0.0f;
        if (K6 instanceof ec2) {
            f79 f79Var2 = ((ec2) K6).O;
            c79 k2 = f79Var2.k(e79Var);
            if (k2 == null) {
                f4 = 0.0f;
                f2 = f5;
                f5 = f4;
                cv1Var.vb(K6, (y57) this.b, (q69) this.c, view, f2, f5, e79Var, false, (e79Var == null && e79Var.a) ? true : z, z2, false);
            }
            f5 = f79Var2.b + k2.w + (k2.z / 2.0f);
            f3 = f79Var2.c + k2.x;
            i = k2.A;
        } else if (!(K6 instanceof fl1) || (k = (f79Var = ((fl1) K6).F0).k(e79Var)) == null) {
            f2 = 0.0f;
            cv1Var.vb(K6, (y57) this.b, (q69) this.c, view, f2, f5, e79Var, false, (e79Var == null && e79Var.a) ? true : z, z2, false);
        } else {
            f5 = f79Var.b + k.w + (k.z / 2.0f);
            f3 = f79Var.c + k.x;
            i = k.A;
        }
        f4 = f3 + (i / 2.0f);
        f2 = f5;
        f5 = f4;
        cv1Var.vb(K6, (y57) this.b, (q69) this.c, view, f2, f5, e79Var, false, (e79Var == null && e79Var.a) ? true : z, z2, false);
    }

    public final boolean a0(by6 by6Var, int i) {
        D0();
        dt2 dt2Var = (dt2) ((ps) this.c).get(by6Var);
        cz6 cz6Var = (cz6) ((WeakReference) this.d).get();
        if (dt2Var == null || !dt2Var.e.a(i) || cz6Var == null) {
            return false;
        }
        cz6Var.t();
        return cz6Var.t.q().a(i);
    }

    @Override // p69
    public final boolean b() {
        return true;
    }

    public final boolean b0(by6 by6Var, int i) {
        D0();
        dt2 dt2Var = (dt2) ((ps) this.c).get(by6Var);
        if (dt2Var != null) {
            vba vbaVar = dt2Var.d;
            vbaVar.getClass();
            yye.e("Use contains(Command) for custom command", i != 0);
            Iterator<E> it = vbaVar.a.iterator();
            while (it.hasNext()) {
                if (((uba) it.next()).a == i) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // p69
    public final boolean c() {
        return false;
    }

    public final boolean c0(by6 by6Var, uba ubaVar) {
        D0();
        dt2 dt2Var = (dt2) ((ps) this.c).get(by6Var);
        if (dt2Var == null) {
            return false;
        }
        aq5 aq5Var = dt2Var.d.a;
        ubaVar.getClass();
        return aq5Var.contains(ubaVar) || kn2.i(ubaVar.b);
    }

    @Override // bab
    public final void d(ArrayList arrayList) {
        mc1 mc1Var = (mc1) this.c;
        if (mc1Var.getParent() == null) {
            ((ic1) this.d).b.i();
        } else {
            mc1Var.setSegments(arrayList);
        }
    }

    @Override // bab
    public final void e(long j, long j2, boolean z) {
        ((ce4) this.b).f(j, j2, z);
    }

    @Override // hb8
    public final boolean f() {
        return true;
    }

    @Override // vb6
    public final void g() {
        IOException iOException = (IOException) this.d;
        if (iOException != null) {
            throw iOException;
        }
        rb6 rb6Var = (rb6) this.c;
        if (rb6Var != null) {
            int i = rb6Var.a;
            IOException iOException2 = rb6Var.e;
            if (iOException2 != null && rb6Var.f > i) {
                throw iOException2;
            }
        }
    }

    public final void g0(tb6 tb6Var) {
        zb9 zb9Var = (zb9) this.b;
        rb6 rb6Var = (rb6) this.c;
        if (rb6Var != null) {
            rb6Var.a(true);
        }
        if (tb6Var != null) {
            zb9Var.execute(new i04(tb6Var, (byte) 22));
        }
        kr5 kr5Var = zb9Var.b;
        zb9Var.a.shutdown();
    }

    public final void h0(mj mjVar) {
        ki8 ki8Var = (ki8) ((HashMap) this.b).remove(mjVar);
        ki8Var.getClass();
        mc3 mc3Var = (mc3) ((nc3) this.d).o.get(ki8Var);
        if (mc3Var != null) {
            synchronized (mc3Var) {
                mc3Var.d--;
            }
        }
    }

    public final void i(Object obj, by6 by6Var, vba vbaVar, bi8 bi8Var) {
        ps psVar = (ps) this.c;
        D0();
        by6 M = M(obj);
        if (M != null) {
            dt2 dt2Var = (dt2) psVar.get(M);
            dt2Var.getClass();
            dt2Var.d = vbaVar;
            dt2Var.e = bi8Var;
            return;
        }
        ((ps) this.b).put(obj, by6Var);
        qub qubVar = qub.a;
        w4c w4cVar = w4c.b;
        cz6 cz6Var = (cz6) ((WeakReference) this.d).get();
        if (cz6Var != null) {
            cz6Var.t();
            qi8 qi8Var = cz6Var.t;
            qubVar = qi8Var.T0();
            if (qi8Var.m0(30)) {
                w4cVar = qi8Var.f0();
            }
        }
        wy0 wy0Var = new wy0();
        wy0Var.c = new Object();
        wy0Var.d = new ps(0);
        psVar.put(by6Var, new dt2(obj, wy0Var, vbaVar, bi8Var, qubVar, w4cVar));
    }

    public final void j0() {
        RecyclerView recyclerView;
        int i;
        ((hh2) this.c).A();
        ArrayList arrayList = (ArrayList) this.d;
        int size = arrayList.size();
        while (true) {
            size--;
            recyclerView = (RecyclerView) ((r29) this.b).b;
            if (size < 0) {
                break;
            }
            na9 V = RecyclerView.V((View) arrayList.get(size));
            if (V != null) {
                int i2 = V.r;
                if (recyclerView.e0()) {
                    V.s = i2;
                    recyclerView.L0.add(V);
                } else {
                    View view = V.a;
                    WeakHashMap weakHashMap = zjc.a;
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

    public final void k0(by6 by6Var) {
        ArrayList arrayList;
        D0();
        dt2 dt2Var = (dt2) ((ps) this.c).remove(by6Var);
        if (dt2Var != null) {
            ((ps) this.b).remove(dt2Var.a);
            wy0 wy0Var = dt2Var.b;
            synchronized (wy0Var.c) {
                wy0Var.b = true;
                arrayList = new ArrayList(((ps) wy0Var.d).values());
                ((ps) wy0Var.d).clear();
            }
            int size = arrayList.size();
            byte b = 0;
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((waa) obj).o();
            }
            cz6 cz6Var = (cz6) ((WeakReference) this.d).get();
            if (cz6Var == null || cz6Var.i()) {
                return;
            }
            xec.X(cz6Var.l, new at2(cz6Var, by6Var, b));
        }
    }

    public final void l0(yh2 yh2Var) {
        if (((vh2) this.b) != null) {
            for (int i = 0; i < yh2Var.a.size(); i++) {
                vh2 vh2Var = (vh2) this.b;
                vh2Var.h.remove(yh2Var.h(i).d);
                vh2Var.g();
            }
        }
    }

    @Override // bab
    public final void m() {
        ic1 ic1Var = (ic1) this.d;
        hc1 hc1Var = ic1Var.a;
        ce4 ce4Var = ic1Var.c;
        if (ce4Var != null) {
            ce4Var.f = null;
            w21 w21Var = (w21) ce4Var.g;
            if (w21Var != null) {
                w21Var.b();
                ce4Var.g = null;
            }
            ic1Var.c = null;
        }
        mc1 mc1Var = (mc1) this.c;
        if (mc1Var.getParent() != null) {
            hc1Var.P(mc1Var);
        }
        new e31(hc1Var.m(), hc1Var.r()).Q(R.raw.error, 36, sc6.M0(2131744355, null)).k(true);
    }

    @Override // p69
    public final boolean n() {
        return false;
    }

    public final void n0(boolean z) {
        ((iy6) this.b).a.setActive(z);
        Iterator it = ((ArrayList) this.d).iterator();
        if (it.hasNext()) {
            throw uv6.l(it);
        }
    }

    @Override // q12
    public final boolean o() {
        return false;
    }

    public final void o0(String str) {
        if (str != null) {
            this.b = str;
        } else {
            m6d.h("Null backendName");
        }
    }

    public final void p(by6 by6Var, int i, ct2 ct2Var) {
        D0();
        dt2 dt2Var = (dt2) ((ps) this.c).get(by6Var);
        if (dt2Var != null) {
            bi8 bi8Var = dt2Var.g;
            bi8Var.getClass();
            ai8 ai8Var = new ai8(bi8Var);
            ai8Var.a.b(i);
            dt2Var.g = ai8Var.b();
            dt2Var.c.add(ct2Var);
        }
    }

    public final void p0(hy6 hy6Var, Handler handler) {
        iy6 iy6Var = (iy6) this.b;
        if (hy6Var == null) {
            iy6Var.d(null, null);
            return;
        }
        if (handler == null) {
            handler = new Handler();
        }
        iy6Var.d(hy6Var, handler);
    }

    public final void q(yh2 yh2Var) {
        if (((vh2) this.b) == null) {
            this.b = new vh2();
        }
        for (int i = 0; i < yh2Var.a.size(); i++) {
            vh2 vh2Var = (vh2) this.b;
            xh2 h2 = yh2Var.h(i);
            vh2Var.h.put(h2.d, h2);
            vh2Var.g();
        }
    }

    public final void q0(sh2 sh2Var) {
        yh2 yh2Var;
        yh2 yh2Var2 = (yh2) this.c;
        if (yh2Var2 != null && ((sh2) this.d) == null && sh2Var != null) {
            q(yh2Var2);
        }
        if (((sh2) this.d) != null && (yh2Var = (yh2) this.c) != null && sh2Var == null) {
            l0(yh2Var);
        }
        sh2 sh2Var2 = (sh2) this.d;
        if (sh2Var2 != null) {
            dc9 dc9Var = sh2Var2.a;
            vye.e("Must be called from the main thread.");
            dc9Var.i.remove(sh2Var2);
        }
        if (sh2Var != null) {
            sh2Var.a.p(sh2Var);
            yh2 yh2Var3 = (yh2) this.c;
            if (yh2Var3 != null) {
                sh2Var.d = yh2Var3;
                sh2Var.g = 0;
                sh2Var.h = 0;
                sh2Var.p();
            }
        }
        this.d = sh2Var;
    }

    public final void r(int i, View view, boolean z) {
        RecyclerView recyclerView = (RecyclerView) ((r29) this.b).b;
        int childCount = i < 0 ? recyclerView.getChildCount() : P(i);
        ((hh2) this.c).x(childCount, z);
        if (z) {
            W(view);
        }
        recyclerView.addView(view, childCount);
        na9 V = RecyclerView.V(view);
        recyclerView.i0(view);
        r99 r99Var = recyclerView.x;
        if (r99Var != null && V != null) {
            r99Var.y(V);
        }
        ArrayList arrayList = recyclerView.Q;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((aa9) recyclerView.Q.get(size)).c();
            }
        }
    }

    public final void r0(MediaMetadataCompat mediaMetadataCompat) {
        iy6 iy6Var = (iy6) this.b;
        iy6Var.h = mediaMetadataCompat;
        MediaSession mediaSession = iy6Var.a;
        if (mediaMetadataCompat.b == null) {
            Parcel obtain = Parcel.obtain();
            mediaMetadataCompat.writeToParcel(obtain, 0);
            obtain.setDataPosition(0);
            mediaMetadataCompat.b = (MediaMetadata) MediaMetadata.CREATOR.createFromParcel(obtain);
            obtain.recycle();
        }
        mediaSession.setMetadata(mediaMetadataCompat.b);
    }

    public final void s(View view, int i, ViewGroup.LayoutParams layoutParams, boolean z) {
        RecyclerView recyclerView = (RecyclerView) ((r29) this.b).b;
        int childCount = i < 0 ? recyclerView.getChildCount() : P(i);
        ((hh2) this.c).x(childCount, z);
        if (z) {
            W(view);
        }
        na9 V = RecyclerView.V(view);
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
    public final void s0(android.support.v4.media.session.PlaybackStateCompat r9) {
        /*
            r8 = this;
            java.lang.Object r8 = r8.b
            iy6 r8 = (iy6) r8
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
            jl5 r2 = (jl5) r2     // Catch: java.lang.Throwable -> L8b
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
            android.media.session.PlaybackState$Builder r1 = rh8.d()
            int r2 = r9.a
            long r3 = r9.b
            float r5 = r9.d
            long r6 = r9.n
            rh8.x(r1, r2, r3, r5, r6)
            long r2 = r9.c
            rh8.u(r1, r2)
            long r2 = r9.e
            rh8.s(r1, r2)
            java.lang.CharSequence r0 = r9.h
            rh8.v(r1, r0)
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
            android.media.session.PlaybackState$CustomAction$Builder r5 = rh8.e(r5, r6, r7)
            android.os.Bundle r4 = r4.d
            rh8.w(r5, r4)
            android.media.session.PlaybackState$CustomAction r5 = rh8.b(r5)
        L71:
            rh8.a(r1, r5)
            goto L50
        L75:
            long r2 = r9.s
            rh8.t(r1, r2)
            android.os.Bundle r0 = r9.w
            sh8.b(r1, r0)
            android.media.session.PlaybackState r0 = rh8.c(r1)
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
        throw new UnsupportedOperationException("Method not decompiled: vy6.s0(android.support.v4.media.session.PlaybackStateCompat):void");
    }

    public final ta0 t() {
        String str = ((String) this.b) == null ? " backendName" : "";
        if (((uo8) this.d) == null) {
            str = str.concat(" priority");
        }
        if (str.isEmpty()) {
            return new ta0((String) this.b, (byte[]) this.c, (uo8) this.d);
        }
        wtb.i("Missing required properties:".concat(str));
        return null;
    }

    public final void t0(ArrayList arrayList) {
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
                    kr5.i("queue shouldn't have null items");
                    return;
                }
                long j = mediaSessionCompat$QueueItem.b;
                if (hashSet.contains(Long.valueOf(j))) {
                    Log.e("MediaSessionCompat", uv6.n(j, "Found duplicate queue id: "), new IllegalArgumentException("id of each queue item should be unique"));
                }
                hashSet.add(Long.valueOf(j));
            }
        }
        iy6 iy6Var = (iy6) this.b;
        MediaSession mediaSession = iy6Var.a;
        iy6Var.g = arrayList;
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
                queueItem = ry6.a(mediaSessionCompat$QueueItem2.a.b(), mediaSessionCompat$QueueItem2.b);
                mediaSessionCompat$QueueItem2.c = queueItem;
            }
            arrayList2.add(queueItem);
        }
        mediaSession.setQueue(arrayList2);
    }

    public final String toString() {
        switch (this.a) {
            case 21:
                return ((hh2) this.c).toString() + ", hidden list:" + ((ArrayList) this.d).size();
            default:
                return super.toString();
        }
    }

    public final void u() {
        rb6 rb6Var = (rb6) this.c;
        rb6Var.getClass();
        rb6Var.a(false);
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
            iy6 r3 = (iy6) r3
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
            jl5 r2 = (jl5) r2     // Catch: java.lang.Throwable -> L2c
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
        throw new UnsupportedOperationException("Method not decompiled: vy6.u0(int):void");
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
    public final void v0(int r4) {
        /*
            r3 = this;
            java.lang.Object r3 = r3.b
            iy6 r3 = (iy6) r3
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
            jl5 r2 = (jl5) r2     // Catch: java.lang.Throwable -> L2c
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
        throw new UnsupportedOperationException("Method not decompiled: vy6.v0(int):void");
    }

    public final void w0(sb6 sb6Var, pb6 pb6Var, int i) {
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        this.d = null;
        rb6 rb6Var = new rb6(this, myLooper, sb6Var, pb6Var, i, SystemClock.elapsedRealtime());
        yye.p(((rb6) this.c) == null);
        this.c = rb6Var;
        rb6Var.b();
    }

    public final FileOutputStream x0() {
        File file = (File) this.c;
        File file2 = (File) this.d;
        if (file2.exists()) {
            m0(file2, (File) this.b);
        }
        try {
            return new FileOutputStream(file);
        } catch (FileNotFoundException unused) {
            if (!file.getParentFile().mkdirs()) {
                ag.e(file, "Failed to create directory for ");
                return null;
            }
            try {
                return new FileOutputStream(file);
            } catch (FileNotFoundException e2) {
                throw new IOException("Failed to create new file " + file, e2);
            }
        }
    }

    @Override // hb8
    public final void y() {
        ((z32) this.c).R.z();
    }

    public final synchronized void y0() {
        ((nc3) this.d).c.E();
    }

    public final void z(int i) {
        na9 V;
        int P = P(i);
        ((hh2) this.c).y(P);
        RecyclerView recyclerView = (RecyclerView) ((r29) this.b).b;
        View childAt = recyclerView.getChildAt(P);
        if (childAt != null && (V = RecyclerView.V(childAt)) != null) {
            if (V.l() && !V.r()) {
                throw new IllegalArgumentException("called detach on an already detached child " + V + recyclerView.D());
            }
            V.a(256);
        }
        recyclerView.detachViewFromParent(P);
    }

    @Override // q12
    public final void z0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        ieb iebVar;
        String str = (String) this.c;
        kr0 kr0Var = (kr0) this.d;
        long j3 = kr0Var.d;
        s12 s12Var = (s12) this.b;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = s12Var.d2;
        if (chatAttachAlertPhotoLayout.getSelectedPhotos().isEmpty()) {
            return;
        }
        HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
        chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
        if (selectedPhotos.size() == 1) {
            Object next = selectedPhotos.values().iterator().next();
            if (next instanceof rp6) {
                rab l = rab.l((rp6) next);
                l.J0 = j3;
                l.K0 = str;
                l.z();
                jeb D = jeb.D(kr0Var.a.getParentActivity(), kr0Var.b);
                RectF rectF = D.I;
                WindowManager.LayoutParams layoutParams = D.h;
                int i4 = D.c;
                WindowManager windowManager = D.f;
                byte b = 0;
                if (!D.d) {
                    if (ce7.s1(i4).x2()) {
                        i5.b(i4);
                    } else {
                        D.w0 = j3;
                        D.x0 = str;
                        D.v0 = false;
                        D.e = false;
                        D.C2 = false;
                        if (windowManager != null && (iebVar = D.n) != null && iebVar.getParent() == null) {
                            gl.t3(windowManager, D.n, layoutParams);
                            windowManager.addView(D.n, layoutParams);
                            D.g0();
                        }
                        D.L1 = l;
                        l.J0 = j3;
                        l.K0 = str;
                        D.P1 = l.K ? 1 : 0;
                        D.t0.g = false;
                        D.K = false;
                        float M = gl.M(100.0f);
                        Point point = gl.q;
                        rectF.set(0.0f, M, point.x, gl.M(100.0f) + point.y);
                        D.H = gl.M(8.0f);
                        D.r.c();
                        wdb wdbVar = D.i0;
                        boolean z5 = D.K;
                        wdbVar.setBackgroundColor((z5 || !z5) ? 0 : -14737633);
                        D.r.setTranslationX(0.0f);
                        D.r.setTranslationY(0.0f);
                        D.r.b(0.0f);
                        D.r.setScaleX(1.0f);
                        D.r.setScaleY(1.0f);
                        D.L = 0.0f;
                        gl.f2(D.b);
                        rab rabVar = D.L1;
                        if (rabVar != null) {
                            D.d1.setText(rabVar.C0);
                        }
                        D.J(1, false);
                        D.l0(-1, false, false);
                        D.c1.b(false, false);
                        D.c1.b(true, true);
                        D.e(1.0f, true, new tcb(D, (byte) 22));
                        D.b();
                    }
                }
                gl.e3(new vq0(s12Var, b), 400L);
            }
        }
    }

    @Override // q12
    public final void R() {
    }

    @Override // q12
    public final void V() {
    }

    @Override // hb8
    public final void h() {
    }

    @Override // p69
    public final void k() {
    }

    @Override // q12
    public final void e0(Object obj) {
    }

    @Override // q12
    public final void i0(TLRPC.User user) {
    }

    @Override // hb8
    public final void l(Editable editable) {
    }

    public /* synthetic */ vy6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public /* synthetic */ vy6(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }

    public /* synthetic */ vy6(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public vy6(CastDevice castDevice, hpf hpfVar) {
        this.a = (byte) 15;
        vye.i(castDevice, "CastDevice parameter cannot be null");
        this.b = castDevice;
        this.c = hpfVar;
    }

    public vy6(yj0 yj0Var) {
        this.a = (byte) 9;
        this.b = new tj0();
        this.c = yj0Var;
    }

    public vy6(ExecutorService executorService, ExecutorService executorService2) {
        this.a = (byte) 3;
        executorService.getClass();
        executorService2.getClass();
        this.b = new r03(executorService);
        this.c = new r03(executorService);
        Tasks.forResult(null);
        this.d = new r03(executorService2);
    }

    public vy6(pj6 pj6Var) {
        this.a = (byte) 4;
        this.b = pj6Var;
        this.c = w;
        this.d = new int[32];
    }

    public vy6() {
        this.a = (byte) 28;
        this.b = new Object();
    }

    public vy6(r29 r29Var) {
        this.a = (byte) 21;
        this.b = r29Var;
        this.c = new hh2((byte) 0);
        this.d = new ArrayList();
    }

    public vy6(ce4 ce4Var) {
        this.a = (byte) 2;
        this.c = null;
        this.d = null;
        this.b = ce4Var;
    }

    public vy6(File file) {
        this.a = (byte) 7;
        this.b = file;
        this.c = new File(file.getPath() + ".new");
        this.d = new File(file.getPath() + ".bak");
    }

    public vy6(cz6 cz6Var) {
        this.a = (byte) 25;
        this.b = new ps(0);
        this.c = new ps(0);
        this.d = new WeakReference(cz6Var);
    }

    public vy6(Context context) {
        this.a = (byte) 1;
        this.d = context.getApplicationContext();
        this.c = new HashSet();
        this.b = new HashMap();
    }

    public vy6(byte[] bArr, a96 a96Var) {
        this.a = (byte) 12;
        this.b = bArr;
        this.c = null;
        this.d = a96Var;
    }

    public vy6(ru6 ru6Var, a96 a96Var) {
        this.a = (byte) 12;
        this.b = ru6Var.k;
        this.c = ru6Var.n;
        this.d = a96Var;
    }

    public vy6(p20[] p20VarArr) {
        this.a = (byte) 27;
        qna qnaVar = new qna();
        qnaVar.m = 0;
        qnaVar.o = 0;
        qnaVar.p = 0;
        byte[] bArr = xec.b;
        qnaVar.n = bArr;
        qnaVar.q = bArr;
        tqa tqaVar = new tqa();
        tqaVar.b = 1.0f;
        tqaVar.c = 1.0f;
        l20 l20Var = l20.e;
        tqaVar.d = l20Var;
        tqaVar.e = l20Var;
        tqaVar.f = l20Var;
        tqaVar.g = l20Var;
        ByteBuffer byteBuffer = p20.a;
        tqaVar.j = byteBuffer;
        tqaVar.k = byteBuffer;
        p20[] p20VarArr2 = new p20[p20VarArr.length + 2];
        this.b = p20VarArr2;
        System.arraycopy(p20VarArr, 0, p20VarArr2, 0, p20VarArr.length);
        this.c = qnaVar;
        this.d = tqaVar;
        p20VarArr2[p20VarArr.length] = qnaVar;
        p20VarArr2[p20VarArr.length + 1] = tqaVar;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public vy6(String str) {
        this((Object) new zb9(Executors.newSingleThreadExecutor(new ur2(r4, (byte) 1)), new kr5((byte) 13)), (byte) 5);
        this.a = (byte) 5;
        String concat = "ExoPlayer:Loader:".concat(str);
        String str2 = xec.a;
    }

    public vy6(t05 t05Var) {
        this.a = (byte) 6;
        this.b = t05Var;
        this.c = Choreographer.getInstance();
        this.d = new mn(this, (byte) 0);
    }

    public vy6(z32 z32Var, HashMap hashMap, ArrayList arrayList) {
        this.a = (byte) 19;
        this.c = z32Var;
        this.b = hashMap;
        this.d = arrayList;
    }

    public /* synthetic */ vy6(byte b) {
        this.a = b;
    }

    public vy6(nc3 nc3Var, ki8 ki8Var) {
        this.a = (byte) 29;
        this.d = nc3Var;
        this.b = new HashMap();
        this.c = ki8Var;
    }

    @Override // q12
    public final void f0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    @Override // p69
    public final void j(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
    }
}
