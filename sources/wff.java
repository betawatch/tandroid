// default package

import android.os.Bundle;
import android.util.Log;
import java.math.BigInteger;
import java.util.Map;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class wff {
    public static final cl6 d = new cl6("ApplicationAnalyticsUtils", null);
    public static final String e = "21.4.0";
    public final String a;
    public final Map b;
    public final Map c;

    public wff(String str, Bundle bundle) {
        this.a = str;
        this.b = jff.a("com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_ERROR", bundle);
        this.c = jff.a("com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_CHANGE_REASON", bundle);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final rjf a(fcf fcfVar, int i) {
        int i2;
        Map map;
        int i3;
        pjf b = b(fcfVar);
        djf m = ejf.m(b.d());
        Map map2 = this.c;
        if (map2 != null) {
            Integer valueOf = Integer.valueOf(i);
            if (map2.containsKey(valueOf)) {
                Integer num = (Integer) map2.get(valueOf);
                l7f.h(num);
                i2 = num.intValue();
                m.c();
                ejf.r((ejf) m.b, i2);
                map = this.b;
                if (map != null) {
                    Integer valueOf2 = Integer.valueOf(i);
                    if (map.containsKey(valueOf2)) {
                        Integer num2 = (Integer) map.get(valueOf2);
                        l7f.h(num2);
                        i3 = num2.intValue();
                        m.c();
                        ejf.s((ejf) m.b, i3);
                        b.e((ejf) m.a());
                        return (rjf) b.a();
                    }
                }
                i3 = i + 10000;
                m.c();
                ejf.s((ejf) m.b, i3);
                b.e((ejf) m.a());
                return (rjf) b.a();
            }
        }
        i2 = i + 10000;
        m.c();
        ejf.r((ejf) m.b, i2);
        map = this.b;
        if (map != null) {
        }
        i3 = i + 10000;
        m.c();
        ejf.s((ejf) m.b, i3);
        b.e((ejf) m.a());
        return (rjf) b.a();
    }

    public final pjf b(fcf fcfVar) {
        long j;
        pjf m = rjf.m();
        long j2 = fcfVar.d;
        m.c();
        rjf.t((rjf) m.b, j2);
        int i = fcfVar.e;
        fcfVar.e = i + 1;
        m.c();
        rjf.o((rjf) m.b, i);
        String str = fcfVar.c;
        if (str != null) {
            m.c();
            rjf.y((rjf) m.b, str);
        }
        String str2 = fcfVar.h;
        if (str2 != null) {
            m.c();
            rjf.u((rjf) m.b, str2);
        }
        yif l = bjf.l();
        l.c();
        bjf.n((bjf) l.b, e);
        l.c();
        bjf.m((bjf) l.b, this.a);
        bjf bjfVar = (bjf) l.a();
        m.c();
        rjf.r((rjf) m.b, bjfVar);
        djf l2 = ejf.l();
        if (fcfVar.b != null) {
            xlf l3 = zlf.l();
            String str3 = fcfVar.b;
            l3.c();
            zlf.m((zlf) l3.b, str3);
            zlf zlfVar = (zlf) l3.a();
            l2.c();
            ejf.o((ejf) l2.b, zlfVar);
        }
        l2.c();
        ejf.p((ejf) l2.b, false);
        String str4 = fcfVar.f;
        if (str4 != null) {
            try {
                String replace = str4.replace("-", "");
                j = new BigInteger(replace.substring(0, Math.min(16, replace.length())), 16).longValue();
            } catch (NumberFormatException e2) {
                Object[] objArr = {str4};
                cl6 cl6Var = d;
                Log.w(cl6Var.a, cl6Var.d("receiverSessionId %s is not valid for hash", objArr), e2);
                j = 0;
            }
            l2.c();
            ejf.q((ejf) l2.b, j);
        }
        int i2 = fcfVar.g;
        l2.c();
        ejf.t((ejf) l2.b, i2);
        boolean z = fcfVar.a.c == 2;
        l2.c();
        ejf.u((ejf) l2.b, z);
        boolean z2 = fcfVar.i;
        l2.c();
        ejf.x((ejf) l2.b, z2);
        m.c();
        rjf.p((rjf) m.b, (ejf) l2.a());
        return m;
    }
}
