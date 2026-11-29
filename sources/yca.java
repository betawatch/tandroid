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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class yca {
    public final i13 a;
    public final l13 b;
    public final x93 c;
    public final si2 d;
    public final je4 e;
    public final sn5 f;
    public final oz6 g;

    public yca(i13 i13Var, l13 l13Var, x93 x93Var, si2 si2Var, je4 je4Var, sn5 sn5Var, oz6 oz6Var) {
        this.a = i13Var;
        this.b = l13Var;
        this.c = x93Var;
        this.d = si2Var;
        this.e = je4Var;
        this.f = sn5Var;
        this.g = oz6Var;
    }

    public static t90 a(t90 t90Var, si2 si2Var, je4 je4Var, Map map) {
        Map unmodifiableMap;
        s90 a = t90Var.a();
        String b = ((gd4) si2Var.c).b();
        if (b != null) {
            a.e = new ga0(b);
        } else if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", "No log data to include with this event.", null);
        }
        boolean isEmpty = map.isEmpty();
        bj4 bj4Var = (bj4) je4Var.d;
        if (isEmpty) {
            unmodifiableMap = ((rz5) ((AtomicMarkableReference) bj4Var.b).getReference()).a();
        } else {
            HashMap hashMap = new HashMap(((rz5) ((AtomicMarkableReference) bj4Var.b).getReference()).a());
            int i = 0;
            for (Map.Entry entry : map.entrySet()) {
                String b2 = rz5.b(1024, (String) entry.getKey());
                if (hashMap.size() < 64 || hashMap.containsKey(b2)) {
                    hashMap.put(b2, rz5.b(1024, (String) entry.getValue()));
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
        List f2 = f(((rz5) ((AtomicMarkableReference) ((bj4) je4Var.e).b).getReference()).a());
        if (!f.isEmpty() || !f2.isEmpty()) {
            u90 a2 = t90Var.c.a();
            a2.b = f;
            a2.c = f2;
            a.c = a2.a();
        }
        return a.a();
    }

    public static d13 b(t90 t90Var, je4 je4Var) {
        List g = ((rd9) je4Var.f).g();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < g.size(); i++) {
            sp9 sp9Var = (sp9) g.get(i);
            sp9Var.getClass();
            ha0 ha0Var = new ha0();
            kb0 kb0Var = (kb0) sp9Var;
            String str = kb0Var.e;
            if (str == null) {
                w3d.j("Null variantId");
                return null;
            }
            String str2 = kb0Var.b;
            if (str2 == null) {
                w3d.j("Null rolloutId");
                return null;
            }
            ha0Var.a = new ja0(str2, str);
            String str3 = kb0Var.c;
            if (str3 == null) {
                w3d.j("Null parameterKey");
                return null;
            }
            ha0Var.b = str3;
            ha0Var.c = kb0Var.d;
            ha0Var.d = kb0Var.f;
            ha0Var.e = (byte) (ha0Var.e | 1);
            arrayList.add(ha0Var.a());
        }
        if (arrayList.isEmpty()) {
            return t90Var;
        }
        s90 a = t90Var.a();
        a.f = new ka0(arrayList);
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

    public static yca d(Context context, sn5 sn5Var, je4 je4Var, ds dsVar, si2 si2Var, je4 je4Var2, pk4 pk4Var, d19 d19Var, pk4 pk4Var2, zz2 zz2Var, oz6 oz6Var) {
        i13 i13Var = new i13(context, sn5Var, dsVar, pk4Var, d19Var);
        l13 l13Var = new l13(je4Var, d19Var, zz2Var);
        j13 j13Var = x93.b;
        i8c.b(context);
        return new yca(i13Var, l13Var, new x93(new le9(i8c.a().c(new q61(x93.c, x93.d)).a("FIREBASE_CRASHLYTICS_REPORT", new s44("json"), x93.e), d19Var.c(), pk4Var2)), si2Var, je4Var2, sn5Var, oz6Var);
    }

    public static List f(Map map) {
        ArrayList arrayList = new ArrayList();
        arrayList.ensureCapacity(map.size());
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            if (str == null) {
                w3d.j("Null key");
                return null;
            }
            String str2 = (String) entry.getValue();
            if (str2 == null) {
                w3d.j("Null value");
                return null;
            }
            arrayList.add(new h90(str, str2));
        }
        Collections.sort(arrayList, new jo7((byte) 25));
        return DesugarCollections.unmodifiableList(arrayList);
    }

    public final ApplicationExitInfo e(String str, List list, Predicate predicate) {
        long lastModified = this.b.b.b(str, "start-time").lastModified();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ApplicationExitInfo c = ou9.c(it.next());
            if (c.getTimestamp() >= lastModified && predicate.test(c)) {
                return c;
            }
        }
        return null;
    }

    public final void g(Throwable th, Thread thread, String str, k64 k64Var, boolean z) {
        Iterator<Map.Entry<Thread, StackTraceElement[]>> it;
        boolean equals = str.equals("crash");
        long j = k64Var.b;
        i13 i13Var = this.a;
        Context context = i13Var.a;
        int i = context.getResources().getConfiguration().orientation;
        pk4 pk4Var = i13Var.d;
        Stack stack = new Stack();
        for (Throwable th2 = th; th2 != null; th2 = th2.getCause()) {
            stack.push(th2);
        }
        nba nbaVar = null;
        while (!stack.isEmpty()) {
            Throwable th3 = (Throwable) stack.pop();
            nbaVar = new nba(th3.getLocalizedMessage(), th3.getClass().getName(), pk4Var.o(th3.getStackTrace()), nbaVar);
        }
        s90 s90Var = new s90();
        s90Var.b = str;
        s90Var.a = j;
        s90Var.g = (byte) (s90Var.g | 1);
        w03 b = ar8.a.b(context);
        int i2 = ((da0) b).c;
        Boolean valueOf = i2 > 0 ? Boolean.valueOf(i2 != 100) : null;
        ArrayList a = ar8.a(context);
        ArrayList arrayList = new ArrayList();
        StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) nbaVar.c;
        String name = thread.getName();
        if (name == null) {
            w3d.j("Null name");
            return;
        }
        List d = i13.d(stackTraceElementArr, 4);
        if (d == null) {
            w3d.j("Null frames");
            return;
        }
        arrayList.add(new aa0(name, 4, d));
        if (z) {
            Iterator<Map.Entry<Thread, StackTraceElement[]>> it2 = Thread.getAllStackTraces().entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry<Thread, StackTraceElement[]> next = it2.next();
                Thread key = next.getKey();
                if (key.equals(thread)) {
                    it = it2;
                } else {
                    StackTraceElement[] o = pk4Var.o(next.getValue());
                    String name2 = key.getName();
                    if (name2 == null) {
                        w3d.j("Null name");
                        return;
                    }
                    it = it2;
                    List d2 = i13.d(o, 0);
                    if (d2 == null) {
                        w3d.j("Null frames");
                        return;
                    }
                    arrayList.add(new aa0(name2, 0, d2));
                }
                it2 = it;
            }
        }
        List unmodifiableList = DesugarCollections.unmodifiableList(arrayList);
        y90 c = i13.c(nbaVar, 0);
        z90 e = i13.e();
        List a2 = i13Var.a();
        if (a2 == null) {
            w3d.j("Null binaries");
            return;
        }
        s90Var.c = new v90(new w90(unmodifiableList, c, null, null, e, a2), null, null, valueOf, b, a, i);
        s90Var.d = i13Var.b(i);
        t90 a3 = s90Var.a();
        Map map = k64Var.c;
        si2 si2Var = this.d;
        je4 je4Var = this.e;
        d13 b2 = b(a(a3, si2Var, je4Var, map), je4Var);
        if (z) {
            this.b.e(b2, k64Var.a, equals);
        } else {
            ((n13) this.g.c).a(new pd7((Object) this, (Object) b2, (Object) k64Var, equals, (byte) 13));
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
                j13 j13Var = l13.g;
                String f = l13.f(file);
                j13Var.getClass();
                arrayList.add(new d90(j13.j(f), file.getName(), file));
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
            d90 d90Var = (d90) obj;
            if (str == null || str.equals(d90Var.b)) {
                x93 x93Var = this.c;
                c90 c90Var = d90Var.a;
                if (c90Var.f == null || c90Var.g == null) {
                    tj4 b = this.f.b(true);
                    c90 c90Var2 = d90Var.a;
                    String str2 = b.a;
                    b90 a = c90Var2.a();
                    a.e = str2;
                    c90 a2 = a.a();
                    String str3 = b.b;
                    b90 a3 = a2.a();
                    a3.f = str3;
                    d90Var = new d90(a3.a(), d90Var.b, d90Var.c);
                }
                boolean z = str != null;
                le9 le9Var = x93Var.a;
                synchronized (le9Var.f) {
                    taskCompletionSource = new TaskCompletionSource();
                    if (z) {
                        ((AtomicInteger) le9Var.i.b).getAndIncrement();
                        if (le9Var.f.size() < le9Var.e) {
                            dee deeVar = dee.b;
                            deeVar.h("Enqueueing report: " + d90Var.b);
                            deeVar.h("Queue size: " + le9Var.f.size());
                            le9Var.g.execute(new uz1((Object) le9Var, (Object) d90Var, (Object) taskCompletionSource, (byte) 1));
                            deeVar.h("Closing task for report: " + d90Var.b);
                            taskCompletionSource.trySetResult(d90Var);
                        } else {
                            le9Var.a();
                            String str4 = "Dropping report due to queue being full: " + d90Var.b;
                            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                Log.d("FirebaseCrashlytics", str4, null);
                            }
                            ((AtomicInteger) le9Var.i.c).getAndIncrement();
                            taskCompletionSource.trySetResult(d90Var);
                        }
                    } else {
                        le9Var.b(d90Var, taskCompletionSource);
                    }
                }
                arrayList2.add(taskCompletionSource.getTask().continueWith(executor, new ou9(this)));
            }
        }
        return Tasks.whenAll(arrayList2);
    }
}
