// default package

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class wv8 implements AutoCloseable {
    public long e;
    public boolean f;
    public om2 h;
    public Throwable n;
    public volatile Set r;
    public final Object a = new Object();
    public final LinkedHashMap c = new LinkedHashMap(16, 0.75f, true);
    public final HashMap d = new HashMap();
    public final ExecutorService b = Executors.newSingleThreadExecutor(new g40((byte) 4));

    public wv8(p32 p32Var, p32 p32Var2) {
    }

    public static String b(String str) {
        String lowerCase;
        if (str == null) {
            return "";
        }
        lowerCase = str.trim().toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        switch (lowerCase) {
            case "c#":
                return "csharp";
            case "fc":
                return "func";
            case "c++":
                return "cpp";
            case "fif":
                return "fift";
            case "tl-b":
                return "tlb";
            default:
                return lowerCase;
        }
    }

    public final boolean a() {
        synchronized (this.a) {
            if (this.f) {
                return false;
            }
            if (this.h != null) {
                return true;
            }
            if (this.n == null) {
                try {
                    try {
                        om2 a = p32.a();
                        try {
                            LinkedHashSet linkedHashSet = new LinkedHashSet();
                            Collections.addAll(linkedHashSet, a.a.a());
                            if (linkedHashSet.contains("func")) {
                                linkedHashSet.add("fc");
                            }
                            if (linkedHashSet.contains("fift")) {
                                linkedHashSet.add("fif");
                            }
                            if (linkedHashSet.contains("tlb")) {
                                linkedHashSet.add("tl-b");
                            }
                            this.r = DesugarCollections.unmodifiableSet(linkedHashSet);
                            this.h = a;
                            return true;
                        } catch (Error | RuntimeException e) {
                            a.close();
                            throw e;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        this.n = e;
                        try {
                            cg4.g(e, true);
                        } catch (LinkageError | RuntimeException unused) {
                        }
                        return false;
                    }
                } catch (LinkageError e3) {
                    e = e3;
                    this.n = e;
                    cg4.g(e, true);
                    return false;
                } catch (OutOfMemoryError e4) {
                    e = e4;
                    this.n = e;
                    cg4.g(e, true);
                    return false;
                }
            }
            return false;
        }
    }

    public final void c(uv8 uv8Var, yt4 yt4Var) {
        sv8 sv8Var = new sv8(uv8Var, yt4Var);
        long j = sv8Var.b;
        if (j > 8388608) {
            return;
        }
        LinkedHashMap linkedHashMap = this.c;
        linkedHashMap.put(uv8Var, sv8Var);
        this.e += j;
        while (true) {
            if (linkedHashMap.size() <= 256 && this.e <= 8388608) {
                return;
            }
            Map.Entry entry = (Map.Entry) linkedHashMap.entrySet().iterator().next();
            this.e -= ((sv8) entry.getValue()).b;
            linkedHashMap.remove(entry.getKey());
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        synchronized (this.a) {
            if (this.f) {
                return;
            }
            this.f = true;
            Iterator it = this.d.values().iterator();
            while (true) {
                int i = 0;
                if (!it.hasNext()) {
                    this.d.clear();
                    this.c.clear();
                    this.e = 0L;
                    this.b.execute(new rv8(this, (byte) 0));
                    this.b.shutdown();
                    return;
                }
                ArrayList arrayList = (ArrayList) it.next();
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((vv8) obj).a = null;
                }
            }
        }
    }

    public final vv8 d(String str, String str2, tv8 tv8Var) {
        if (str == null) {
            throw null;
        }
        uv8 uv8Var = new uv8(str, b(str2));
        vv8 vv8Var = new vv8();
        vv8Var.a = tv8Var;
        synchronized (this.a) {
            if (this.f) {
                throw new IllegalStateException("Service is closed");
            }
            ArrayList arrayList = (ArrayList) this.d.get(uv8Var);
            if (arrayList != null) {
                arrayList.add(vv8Var);
                return vv8Var;
            }
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(vv8Var);
            this.d.put(uv8Var, arrayList2);
            this.b.execute(new hl8((Object) this, (Object) uv8Var, (byte) 12));
            return vv8Var;
        }
    }
}
