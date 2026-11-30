// default package

import android.app.ApplicationExitInfo;
import android.content.Context;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import j$.util.DesugarCollections;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Stack;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicMarkableReference;
import java.util.function.Predicate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class yda {
    public final n03 a;
    public final q03 b;
    public final b93 c;
    public final uh2 d;
    public final hr2 e;
    public final bo5 f;
    public final wz6 g;

    public yda(n03 n03Var, q03 q03Var, b93 b93Var, uh2 uh2Var, hr2 hr2Var, bo5 bo5Var, wz6 wz6Var) {
        this.a = n03Var;
        this.b = q03Var;
        this.c = b93Var;
        this.d = uh2Var;
        this.e = hr2Var;
        this.f = bo5Var;
        this.g = wz6Var;
    }

    public static t80 a(t80 t80Var, uh2 uh2Var, hr2 hr2Var, Map map) {
        Map unmodifiableMap;
        s80 a = t80Var.a();
        String b = ((fd4) uh2Var.c).b();
        if (b != null) {
            a.e = new g90(b);
        } else if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", "No log data to include with this event.", null);
        }
        boolean isEmpty = map.isEmpty();
        zi4 zi4Var = (zi4) hr2Var.d;
        if (isEmpty) {
            unmodifiableMap = ((zz5) ((AtomicMarkableReference) zi4Var.b).getReference()).a();
        } else {
            HashMap hashMap = new HashMap(((zz5) ((AtomicMarkableReference) zi4Var.b).getReference()).a());
            int i = 0;
            for (Map.Entry entry : map.entrySet()) {
                String b2 = zz5.b(1024, (String) entry.getKey());
                if (hashMap.size() < 64 || hashMap.containsKey(b2)) {
                    hashMap.put(b2, zz5.b(1024, (String) entry.getValue()));
                } else {
                    i++;
                }
            }
            if (i > 0) {
                Log.w("FirebaseCrashlytics", "Ignored " + i + " keys when adding event specific keys. Maximum allowable: 1024", null);
            }
            unmodifiableMap = DesugarCollections.unmodifiableMap(hashMap);
        }
        List f = f(unmodifiableMap);
        List f2 = f(((zz5) ((AtomicMarkableReference) ((zi4) hr2Var.e).b).getReference()).a());
        if (!f.isEmpty() || !f2.isEmpty()) {
            u80 a2 = t80Var.c.a();
            a2.b = f;
            a2.c = f2;
            a.c = a2.a();
        }
        return a.a();
    }

    public static i03 b(t80 t80Var, hr2 hr2Var) {
        List g = ((oe9) hr2Var.f).g();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < g.size(); i++) {
            qq9 qq9Var = (qq9) g.get(i);
            qq9Var.getClass();
            h90 h90Var = new h90();
            ka0 ka0Var = (ka0) qq9Var;
            String str = ka0Var.e;
            if (str == null) {
                p4d.j("Null variantId");
                return null;
            }
            String str2 = ka0Var.b;
            if (str2 == null) {
                p4d.j("Null rolloutId");
                return null;
            }
            h90Var.a = new j90(str2, str);
            String str3 = ka0Var.c;
            if (str3 == null) {
                p4d.j("Null parameterKey");
                return null;
            }
            h90Var.b = str3;
            h90Var.c = ka0Var.d;
            h90Var.d = ka0Var.f;
            h90Var.e = (byte) (h90Var.e | 1);
            arrayList.add(h90Var.a());
        }
        if (arrayList.isEmpty()) {
            return t80Var;
        }
        s80 a = t80Var.a();
        a.f = new k90(arrayList);
        return a.a();
    }

    public static String c(InputStream inputStream) {
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byte[] bArr = new byte[TLObject.FLAG_13];
                while (true) {
                    int read = bufferedInputStream.read(bArr);
                    if (read == -1) {
                        String byteArrayOutputStream2 = byteArrayOutputStream.toString(StandardCharsets.UTF_8.name());
                        byteArrayOutputStream.close();
                        bufferedInputStream.close();
                        return byteArrayOutputStream2;
                    }
                    byteArrayOutputStream.write(bArr, 0, read);
                }
            } finally {
            }
        } catch (Throwable th) {
            try {
                bufferedInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static yda d(Context context, bo5 bo5Var, ie4 ie4Var, dr drVar, uh2 uh2Var, hr2 hr2Var, ao4 ao4Var, jc1 jc1Var, ao4 ao4Var2, ez2 ez2Var, wz6 wz6Var) {
        n03 n03Var = new n03(context, bo5Var, drVar, ao4Var, jc1Var);
        q03 q03Var = new q03(ie4Var, jc1Var, ez2Var);
        o03 o03Var = b93.b;
        f9c.b(context);
        return new yda(n03Var, q03Var, new b93(new if9(f9c.a().c(new r51(b93.c, b93.d)).a("FIREBASE_CRASHLYTICS_REPORT", new z34("json"), b93.e), jc1Var.c(), ao4Var2)), uh2Var, hr2Var, bo5Var, wz6Var);
    }

    public static List f(Map map) {
        ArrayList arrayList = new ArrayList();
        arrayList.ensureCapacity(map.size());
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            if (str == null) {
                p4d.j("Null key");
                return null;
            }
            String str2 = (String) entry.getValue();
            if (str2 == null) {
                p4d.j("Null value");
                return null;
            }
            arrayList.add(new h80(str, str2));
        }
        Collections.sort(arrayList, new xo7((byte) 25));
        return DesugarCollections.unmodifiableList(arrayList);
    }

    public final ApplicationExitInfo e(String str, List list, Predicate predicate) {
        long lastModified = this.b.b.b(str, "start-time").lastModified();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ApplicationExitInfo c = bv9.c(it.next());
            if (c.getTimestamp() >= lastModified && predicate.test(c)) {
                return c;
            }
        }
        return null;
    }

    public final void g(Throwable th, Thread thread, String str, r54 r54Var, boolean z) {
        Iterator<Map.Entry<Thread, StackTraceElement[]>> it;
        boolean equals = str.equals("crash");
        long j = r54Var.b;
        n03 n03Var = this.a;
        Context context = n03Var.a;
        int i = context.getResources().getConfiguration().orientation;
        ao4 ao4Var = n03Var.d;
        Stack stack = new Stack();
        for (Throwable th2 = th; th2 != null; th2 = th2.getCause()) {
            stack.push(th2);
        }
        nca ncaVar = null;
        while (!stack.isEmpty()) {
            Throwable th3 = (Throwable) stack.pop();
            ncaVar = new nca(th3.getLocalizedMessage(), th3.getClass().getName(), ao4Var.o(th3.getStackTrace()), ncaVar);
        }
        s80 s80Var = new s80();
        s80Var.b = str;
        s80Var.a = j;
        s80Var.g = (byte) (s80Var.g | 1);
        b03 b = bs8.a.b(context);
        int i2 = ((d90) b).c;
        Boolean valueOf = i2 > 0 ? Boolean.valueOf(i2 != 100) : null;
        ArrayList a = bs8.a(context);
        ArrayList arrayList = new ArrayList();
        StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) ncaVar.c;
        String name = thread.getName();
        if (name == null) {
            p4d.j("Null name");
            return;
        }
        List d = n03.d(stackTraceElementArr, 4);
        if (d == null) {
            p4d.j("Null frames");
            return;
        }
        arrayList.add(new a90(name, 4, d));
        if (z) {
            Iterator<Map.Entry<Thread, StackTraceElement[]>> it2 = Thread.getAllStackTraces().entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry<Thread, StackTraceElement[]> next = it2.next();
                Thread key = next.getKey();
                if (key.equals(thread)) {
                    it = it2;
                } else {
                    StackTraceElement[] o = ao4Var.o(next.getValue());
                    String name2 = key.getName();
                    if (name2 == null) {
                        p4d.j("Null name");
                        return;
                    }
                    it = it2;
                    List d2 = n03.d(o, 0);
                    if (d2 == null) {
                        p4d.j("Null frames");
                        return;
                    }
                    arrayList.add(new a90(name2, 0, d2));
                }
                it2 = it;
            }
        }
        List unmodifiableList = DesugarCollections.unmodifiableList(arrayList);
        y80 c = n03.c(ncaVar, 0);
        z80 e = n03.e();
        List a2 = n03Var.a();
        if (a2 == null) {
            p4d.j("Null binaries");
            return;
        }
        s80Var.c = new v80(new w80(unmodifiableList, c, null, null, e, a2), null, null, valueOf, b, a, i);
        s80Var.d = n03Var.b(i);
        t80 a3 = s80Var.a();
        Map map = r54Var.c;
        uh2 uh2Var = this.d;
        hr2 hr2Var = this.e;
        i03 b2 = b(a(a3, uh2Var, hr2Var, map), hr2Var);
        if (z) {
            this.b.e(b2, r54Var.a, equals);
        } else {
            ((s03) this.g.c).a(new vd7((Object) this, (Object) b2, (Object) r54Var, equals, (byte) 14));
        }
    }

    public final Task h(Executor executor, String str) {
        TaskCompletionSource taskCompletionSource;
        ArrayList c = this.b.c();
        ArrayList arrayList = new ArrayList();
        int size = c.size();
        int i = 0;
        while (i < size) {
            int i2 = i + 1;
            File file = (File) c.get(i);
            try {
                o03 o03Var = q03.g;
                String f = q03.f(file);
                o03Var.getClass();
                arrayList.add(new d80(o03.j(f), file.getName(), file));
            } catch (IOException e) {
                Log.w("FirebaseCrashlytics", "Could not load report file " + file + "; deleting", e);
                file.delete();
            }
            i = i2;
        }
        ArrayList arrayList2 = new ArrayList();
        int size2 = arrayList.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj = arrayList.get(i3);
            i3++;
            d80 d80Var = (d80) obj;
            if (str == null || str.equals(d80Var.b)) {
                b93 b93Var = this.c;
                c80 c80Var = d80Var.a;
                if (c80Var.f == null || c80Var.g == null) {
                    rj4 b = this.f.b(true);
                    c80 c80Var2 = d80Var.a;
                    String str2 = b.a;
                    b80 a = c80Var2.a();
                    a.e = str2;
                    c80 a2 = a.a();
                    String str3 = b.b;
                    b80 a3 = a2.a();
                    a3.f = str3;
                    d80Var = new d80(a3.a(), d80Var.b, d80Var.c);
                }
                boolean z = str != null;
                if9 if9Var = b93Var.a;
                synchronized (if9Var.f) {
                    taskCompletionSource = new TaskCompletionSource();
                    if (z) {
                        ((AtomicInteger) if9Var.i.b).getAndIncrement();
                        if (if9Var.f.size() < if9Var.e) {
                            jfe jfeVar = jfe.b;
                            jfeVar.g("Enqueueing report: " + d80Var.b);
                            jfeVar.g("Queue size: " + if9Var.f.size());
                            if9Var.g.execute(new xy1((Object) if9Var, (Object) d80Var, (Object) taskCompletionSource, (byte) 1));
                            jfeVar.g("Closing task for report: " + d80Var.b);
                            taskCompletionSource.trySetResult(d80Var);
                        } else {
                            if9Var.a();
                            String str4 = "Dropping report due to queue being full: " + d80Var.b;
                            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                Log.d("FirebaseCrashlytics", str4, null);
                            }
                            ((AtomicInteger) if9Var.i.c).getAndIncrement();
                            taskCompletionSource.trySetResult(d80Var);
                        }
                    } else {
                        if9Var.b(d80Var, taskCompletionSource);
                    }
                }
                arrayList2.add(taskCompletionSource.getTask().continueWith(executor, new bv9(this)));
            }
        }
        return Tasks.whenAll(arrayList2);
    }
}
