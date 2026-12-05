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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class xj5 {
    public static final oq8 b = new oq8("fire-global");
    public static final oq8 c = new oq8("fire-count");
    public static final oq8 d = new oq8("last-used-date");
    public final iz5 a;

    public xj5(Context context, String str) {
        this.a = new iz5(context, "FirebaseHeartBeat".concat(str));
    }

    public static String c(long j) {
        return Build.VERSION.SDK_INT >= 26 ? DateRetargetClass.toInstant(new Date(j)).atOffset(ZoneOffset.UTC).toLocalDateTime().format(DateTimeFormatter.ISO_LOCAL_DATE) : new SimpleDateFormat("yyyy-MM-dd", Locale.UK).format(new Date(j));
    }

    public static oq8 d(eo7 eo7Var, String str) {
        for (Map.Entry entry : eo7Var.a().entrySet()) {
            if (entry.getValue() instanceof Set) {
                Iterator it = ((Set) entry.getValue()).iterator();
                while (it.hasNext()) {
                    if (str.equals((String) it.next())) {
                        String str2 = ((oq8) entry.getKey()).a;
                        str2.getClass();
                        return new oq8(str2);
                    }
                }
            }
        }
        return null;
    }

    public static void f(eo7 eo7Var, String str) {
        oq8 d2 = d(eo7Var, str);
        if (d2 == null) {
            return;
        }
        HashSet hashSet = new HashSet((Collection) pye.a(eo7Var, d2, new HashSet()));
        hashSet.remove(str);
        if (!hashSet.isEmpty()) {
            eo7Var.d(d2, hashSet);
        } else {
            eo7Var.b();
            eo7Var.a.remove(d2);
        }
    }

    public final synchronized void a() {
        this.a.a(new kz2(this));
    }

    public final synchronized ArrayList b() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        String c2 = c(System.currentTimeMillis());
        for (Map.Entry entry : ((Map) u2e.a(new t93(this.a, null, (byte) 1))).entrySet()) {
            if (entry.getValue() instanceof Set) {
                HashSet hashSet = new HashSet((Set) entry.getValue());
                hashSet.remove(c2);
                if (!hashSet.isEmpty()) {
                    arrayList.add(new ua0(((oq8) entry.getKey()).a, new ArrayList(hashSet)));
                }
            }
        }
        j(System.currentTimeMillis());
        return arrayList;
    }

    public final synchronized void e() {
        this.a.a(new a2(this, c(System.currentTimeMillis())));
    }

    public final synchronized boolean g(long j) {
        return h(b, j);
    }

    public final synchronized boolean h(oq8 oq8Var, long j) {
        if (c(((Long) this.a.b(oq8Var, -1L)).longValue()).equals(c(j))) {
            return false;
        }
        return true;
    }

    public final synchronized void i(long j, String str) {
        try {
            try {
                String c2 = c(j);
                str.getClass();
                oq8 oq8Var = new oq8(str);
                this.a.a(new j33(this, c2, str, oq8Var, (byte) 2));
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
        this.a.a(new vu4() { // from class: wj5
            @Override // vu4
            public final Object invoke(Object obj) {
                ((eo7) obj).c(xj5.b, Long.valueOf(j));
                return null;
            }
        });
    }
}
