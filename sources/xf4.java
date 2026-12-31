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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class xf4 implements v19 {
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object h;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.Map] */
    public xf4(Set set, cu cuVar, String str, String str2, rna rnaVar) {
        Set unmodifiableSet = set == null ? Collections.EMPTY_SET : DesugarCollections.unmodifiableSet(set);
        this.b = unmodifiableSet;
        cu cuVar2 = cuVar == null ? Collections.EMPTY_MAP : cuVar;
        this.d = cuVar2;
        this.a = str;
        this.e = str2;
        this.f = rnaVar == null ? rna.a : rnaVar;
        HashSet hashSet = new HashSet(unmodifiableSet);
        Iterator it = cuVar2.values().iterator();
        if (it.hasNext()) {
            throw zo6.l(it);
        }
        this.c = DesugarCollections.unmodifiableSet(hashSet);
    }

    public static synchronized void c(File file) {
        synchronized (xf4.class) {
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

    @Override // w19
    public final Object get() {
        return new lma((rea) ((v19) this.a).get(), (rda) ((v19) this.b).get(), (qda) ((v19) this.c).get(), (qye) ((v19) this.d).get(), (a83) ((v19) this.e).get(), (nt8) ((v19) this.f).get(), (ux2) ((v9) this.h).a);
    }

    public xf4(String str, xf4 xf4Var, f17 f17Var) {
        this.d = new gk4(this, false);
        this.e = new gk4(this, true);
        this.f = new zh2();
        this.h = new AtomicMarkableReference(null, false);
        this.a = str;
        this.b = new ej7(xf4Var);
        this.c = f17Var;
    }
}
