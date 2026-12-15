// default package

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.Binder;
import android.os.Build;
import android.os.Process;
import android.util.Log;
import j$.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public abstract class zld {
    public static final Object f = new Object();
    public static Context g;
    public static volatile Boolean h;
    public final bn9 a;
    public final String b;
    public final String c;
    public final Object d;
    public volatile ild e = null;

    public zld(bn9 bn9Var, String str, Object obj) {
        if (((Uri) bn9Var.c) == null) {
            gi6.j("Must pass a valid SharedPreferences file name or ContentProvider URI");
            throw null;
        }
        this.a = bn9Var;
        String valueOf = String.valueOf((String) bn9Var.b);
        this.c = str.length() != 0 ? valueOf.concat(str) : new String(valueOf);
        String valueOf2 = String.valueOf((String) bn9Var.d);
        this.b = str.length() != 0 ? valueOf2.concat(str) : new String(valueOf2);
        this.d = obj;
    }

    public static void b(Context context) {
        Context applicationContext;
        if (g == null) {
            synchronized (f) {
                if ((Build.VERSION.SDK_INT < 24 || !context.isDeviceProtectedStorage()) && (applicationContext = context.getApplicationContext()) != null) {
                    context = applicationContext;
                }
                if (g != context) {
                    h = null;
                }
                g = context;
            }
        }
    }

    public static Object c(znd zndVar) {
        try {
            return zndVar.zzp();
        } catch (SecurityException unused) {
            long clearCallingIdentity = Binder.clearCallingIdentity();
            try {
                return zndVar.zzp();
            } finally {
                Binder.restoreCallingIdentity(clearCallingIdentity);
            }
        }
    }

    public static boolean e() {
        if (h == null) {
            Context context = g;
            if (context == null) {
                return false;
            }
            h = Boolean.valueOf(w6f.a(context, "com.google.android.providers.gsf.permission.READ_GSERVICES", Binder.getCallingPid(), Binder.getCallingUid(), Binder.getCallingPid() == Process.myPid() ? context.getPackageName() : null) == 0);
        }
        return h.booleanValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0092 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0093  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a() {
        Object obj;
        String b;
        Object obj2 = null;
        if (g == null) {
            prb.b("Must call PhenotypeFlag.init() first");
            return null;
        }
        if (e() ? ((Boolean) c(new yk9("gms:phenotype:phenotype_flag:debug_bypass_phenotype", (byte) 2))).booleanValue() : false) {
            String str = this.b;
            Log.w("PhenotypeFlag", str.length() != 0 ? "Bypass reading Phenotype values for flag: ".concat(str) : new String("Bypass reading Phenotype values for flag: "));
        } else if (((Uri) this.a.c) != null) {
            if (this.e == null) {
                ContentResolver contentResolver = g.getContentResolver();
                Uri uri = (Uri) this.a.c;
                ConcurrentHashMap concurrentHashMap = ild.h;
                ild ildVar = (ild) concurrentHashMap.get(uri);
                if (ildVar == null) {
                    ildVar = new ild(contentResolver, uri);
                    ild ildVar2 = (ild) concurrentHashMap.putIfAbsent(uri, ildVar);
                    if (ildVar2 == null) {
                        ildVar.a.registerContentObserver(ildVar.b, false, ildVar.c);
                    } else {
                        ildVar = ildVar2;
                    }
                }
                this.e = ildVar;
            }
            String str2 = (String) c(new eza(this, this.e, (byte) 13));
            if (str2 != null) {
                obj = d(str2);
                if (obj == null) {
                    return obj;
                }
                String str3 = this.c;
                if (e()) {
                    try {
                        b = gxf.b(g.getContentResolver(), str3);
                    } catch (SecurityException unused) {
                        long clearCallingIdentity = Binder.clearCallingIdentity();
                        try {
                            b = gxf.b(g.getContentResolver(), str3);
                        } finally {
                            Binder.restoreCallingIdentity(clearCallingIdentity);
                        }
                    }
                    if (b != null) {
                        obj2 = d(b);
                    }
                }
                return obj2 != null ? obj2 : this.d;
            }
        }
        obj = null;
        if (obj == null) {
        }
    }

    public abstract Object d(String str);
}
