// default package

import android.content.Context;
import android.os.Build;
import j$.time.ZoneOffset;
import j$.time.format.DateTimeFormatter;
import j$.util.DateRetargetClass;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class yq5 {
    public static final nz8 b = new nz8("fire-global");
    public static final nz8 c = new nz8("fire-count");
    public static final nz8 d = new nz8("last-used-date");
    public final v66 a;

    public yq5(Context context, String str) {
        this.a = new v66(context, "FirebaseHeartBeat".concat(str));
    }

    public static String c(long j) {
        return Build.VERSION.SDK_INT >= 26 ? DateRetargetClass.toInstant(new Date(j)).atOffset(ZoneOffset.UTC).toLocalDateTime().format(DateTimeFormatter.ISO_LOCAL_DATE) : new SimpleDateFormat("yyyy-MM-dd", Locale.UK).format(new Date(j));
    }

    public static nz8 d(fw7 fw7Var, String str) {
        for (Map.Entry entry : fw7Var.a().entrySet()) {
            if (entry.getValue() instanceof Set) {
                Iterator it = ((Set) entry.getValue()).iterator();
                while (it.hasNext()) {
                    if (str.equals((String) it.next())) {
                        String str2 = ((nz8) entry.getKey()).a;
                        str2.getClass();
                        return new nz8(str2);
                    }
                }
            }
        }
        return null;
    }

    public static void f(fw7 fw7Var, String str) {
        nz8 d2 = d(fw7Var, str);
        if (d2 == null) {
            return;
        }
        HashSet hashSet = new HashSet((Collection) ocf.a(fw7Var, d2, new HashSet()));
        hashSet.remove(str);
        if (!hashSet.isEmpty()) {
            fw7Var.d(d2, hashSet);
        } else {
            fw7Var.b();
            fw7Var.a.remove(d2);
        }
    }

    public final synchronized void a() {
        this.a.a(new j13(this));
    }

    public final synchronized ArrayList b() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        String c2 = c(System.currentTimeMillis());
        for (Map.Entry entry : ((Map) ige.a(new vb3(this.a, null, (byte) 1))).entrySet()) {
            if (entry.getValue() instanceof Set) {
                HashSet hashSet = new HashSet((Set) entry.getValue());
                hashSet.remove(c2);
                if (!hashSet.isEmpty()) {
                    arrayList.add(new qb0(((nz8) entry.getKey()).a, new ArrayList(hashSet)));
                }
            }
        }
        j(System.currentTimeMillis());
        return arrayList;
    }

    public final synchronized void e() {
        this.a.a(new z1(this, c(System.currentTimeMillis())));
    }

    public final synchronized boolean g(long j) {
        return h(b, j);
    }

    public final synchronized boolean h(nz8 nz8Var, long j) {
        if (c(((Long) this.a.b(nz8Var, -1L)).longValue()).equals(c(j))) {
            return false;
        }
        return true;
    }

    public final synchronized void i(long j, String str) {
        try {
            try {
                String c2 = c(j);
                str.getClass();
                nz8 nz8Var = new nz8(str);
                this.a.a(new j53(this, c2, str, nz8Var, (byte) 2));
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    public final synchronized void j(final long j) {
        this.a.a(new xz4() { // from class: xq5
            @Override // xz4
            public final Object invoke(Object obj) {
                ((fw7) obj).c(yq5.b, Long.valueOf(j));
                return null;
            }
        });
    }
}
