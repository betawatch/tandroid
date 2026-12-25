// default package

import android.util.Log;
import j$.util.DesugarCollections;
import java.io.File;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicMarkableReference;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class yl4 implements md9 {
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object h;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.Map] */
    public yl4(Set set, ru ruVar, String str, String str2, v2b v2bVar) {
        Set unmodifiableSet = set == null ? Collections.EMPTY_SET : DesugarCollections.unmodifiableSet(set);
        this.b = unmodifiableSet;
        ru ruVar2 = ruVar == null ? Collections.EMPTY_MAP : ruVar;
        this.d = ruVar2;
        this.a = str;
        this.e = str2;
        this.f = v2bVar == null ? v2b.a : v2bVar;
        HashSet hashSet = new HashSet(unmodifiableSet);
        Iterator it = ruVar2.values().iterator();
        if (it.hasNext()) {
            throw jz6.k(it);
        }
        this.c = DesugarCollections.unmodifiableSet(hashSet);
    }

    public static synchronized void c(File file) {
        synchronized (yl4.class) {
            if (file.exists()) {
                if (file.isDirectory()) {
                    return;
                }
                String str = "Unexpected non-directory file: " + file + "; deleting file and creating new directory.";
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", str, null);
                }
                file.delete();
            }
            if (!file.mkdirs()) {
                Log.e("FirebaseCrashlytics", "Could not create Crashlytics-specific directory: " + file, null);
            }
        }
    }

    public static boolean d(File file) {
        File[] listFiles = file.listFiles();
        if (listFiles != null) {
            for (File file2 : listFiles) {
                d(file2);
            }
        }
        return file.delete();
    }

    public static List e(Object[] objArr) {
        return objArr == null ? Collections.EMPTY_LIST : Arrays.asList(objArr);
    }

    public final void a(String str) {
        File file = new File((File) this.b, str);
        if (file.exists() && d(file)) {
            String str2 = "Deleted previous Crashlytics file system: " + file.getPath();
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", str2, null);
            }
        }
    }

    public final File b(String str, String str2) {
        File file = new File((File) this.d, str);
        file.mkdirs();
        return new File(file, str2);
    }

    @Override // nd9
    public final Object get() {
        return new s1b((ysa) ((md9) this.a).get(), (vra) ((md9) this.b).get(), (ura) ((md9) this.c).get(), (cbc) ((md9) this.d).get(), (rc3) ((md9) this.e).get(), (q49) ((md9) this.f).get(), (i23) ((sp4) this.h).b);
    }

    public yl4(String str, yl4 yl4Var, ma7 ma7Var) {
        this.d = new tq4(this, false);
        this.e = new tq4(this, true);
        this.f = new x87((byte) 2);
        this.h = new AtomicMarkableReference(null, false);
        this.a = str;
        this.b = new ys7(yl4Var);
        this.c = ma7Var;
    }
}
