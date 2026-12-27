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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class wr5 {
    public static final x09 b = new x09("fire-global");
    public static final x09 c = new x09("fire-count");
    public static final x09 d = new x09("last-used-date");
    public final v76 a;

    public wr5(Context context, String str) {
        this.a = new v76(context, "FirebaseHeartBeat".concat(str));
    }

    public static String c(long j) {
        return Build.VERSION.SDK_INT >= 26 ? DateRetargetClass.toInstant(new Date(j)).atOffset(ZoneOffset.UTC).toLocalDateTime().format(DateTimeFormatter.ISO_LOCAL_DATE) : new SimpleDateFormat("yyyy-MM-dd", Locale.UK).format(new Date(j));
    }

    public static x09 d(mx7 mx7Var, String str) {
        for (Map.Entry entry : mx7Var.a().entrySet()) {
            if (entry.getValue() instanceof Set) {
                Iterator it = ((Set) entry.getValue()).iterator();
                while (it.hasNext()) {
                    if (str.equals((String) it.next())) {
                        String str2 = ((x09) entry.getKey()).a;
                        str2.getClass();
                        return new x09(str2);
                    }
                }
            }
        }
        return null;
    }

    public static void f(mx7 mx7Var, String str) {
        x09 d2 = d(mx7Var, str);
        if (d2 == null) {
            return;
        }
        HashSet hashSet = new HashSet((Collection) wyg.a(mx7Var, d2, new HashSet()));
        hashSet.remove(str);
        if (!hashSet.isEmpty()) {
            mx7Var.d(d2, hashSet);
        } else {
            mx7Var.b();
            mx7Var.a.remove(d2);
        }
    }

    public final synchronized void a() {
        this.a.a(new d23(this));
    }

    public final synchronized ArrayList b() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        String c2 = c(System.currentTimeMillis());
        for (Map.Entry entry : ((Map) h2g.a(new rc3(this.a, null, (byte) 1))).entrySet()) {
            if (entry.getValue() instanceof Set) {
                HashSet hashSet = new HashSet((Set) entry.getValue());
                hashSet.remove(c2);
                if (!hashSet.isEmpty()) {
                    arrayList.add(new oc0(((x09) entry.getKey()).a, new ArrayList(hashSet)));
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

    public final synchronized boolean h(x09 x09Var, long j) {
        if (c(((Long) this.a.b(x09Var, -1L)).longValue()).equals(c(j))) {
            return false;
        }
        return true;
    }

    public final synchronized void i(long j, String str) {
        try {
            try {
                String c2 = c(j);
                str.getClass();
                x09 x09Var = new x09(str);
                this.a.a(new e63(this, c2, str, x09Var, (byte) 2));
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
        this.a.a(new w05() { // from class: vr5
            @Override // w05
            public final Object invoke(Object obj) {
                ((mx7) obj).c(wr5.b, Long.valueOf(j));
                return null;
            }
        });
    }
}
