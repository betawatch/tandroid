// default package

import android.os.Bundle;
import android.util.Log;
import java.math.BigInteger;
import java.util.Map;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class yff {
    public static final el6 d = new el6("ApplicationAnalyticsUtils", null);
    public static final String e = "21.4.0";
    public final String a;
    public final Map b;
    public final Map c;

    public yff(String str, Bundle bundle) {
        this.a = str;
        this.b = lff.a("com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_ERROR", bundle);
        this.c = lff.a("com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_CHANGE_REASON", bundle);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final tjf a(hcf hcfVar, int i) {
        int i2;
        Map map;
        int i3;
        rjf b = b(hcfVar);
        fjf m = gjf.m(b.d());
        Map map2 = this.c;
        if (map2 != null) {
            Integer valueOf = Integer.valueOf(i);
            if (map2.containsKey(valueOf)) {
                Integer num = (Integer) map2.get(valueOf);
                n7f.h(num);
                i2 = num.intValue();
                m.c();
                gjf.r((gjf) m.b, i2);
                map = this.b;
                if (map != null) {
                    Integer valueOf2 = Integer.valueOf(i);
                    if (map.containsKey(valueOf2)) {
                        Integer num2 = (Integer) map.get(valueOf2);
                        n7f.h(num2);
                        i3 = num2.intValue();
                        m.c();
                        gjf.s((gjf) m.b, i3);
                        b.e((gjf) m.a());
                        return (tjf) b.a();
                    }
                }
                i3 = i + 10000;
                m.c();
                gjf.s((gjf) m.b, i3);
                b.e((gjf) m.a());
                return (tjf) b.a();
            }
        }
        i2 = i + 10000;
        m.c();
        gjf.r((gjf) m.b, i2);
        map = this.b;
        if (map != null) {
        }
        i3 = i + 10000;
        m.c();
        gjf.s((gjf) m.b, i3);
        b.e((gjf) m.a());
        return (tjf) b.a();
    }

    public final rjf b(hcf hcfVar) {
        long j;
        rjf m = tjf.m();
        long j2 = hcfVar.d;
        m.c();
        tjf.t((tjf) m.b, j2);
        int i = hcfVar.e;
        hcfVar.e = i + 1;
        m.c();
        tjf.o((tjf) m.b, i);
        String str = hcfVar.c;
        if (str != null) {
            m.c();
            tjf.y((tjf) m.b, str);
        }
        String str2 = hcfVar.h;
        if (str2 != null) {
            m.c();
            tjf.u((tjf) m.b, str2);
        }
        ajf l = djf.l();
        l.c();
        djf.n((djf) l.b, e);
        l.c();
        djf.m((djf) l.b, this.a);
        djf djfVar = (djf) l.a();
        m.c();
        tjf.r((tjf) m.b, djfVar);
        fjf l2 = gjf.l();
        if (hcfVar.b != null) {
            zlf l3 = bmf.l();
            String str3 = hcfVar.b;
            l3.c();
            bmf.m((bmf) l3.b, str3);
            bmf bmfVar = (bmf) l3.a();
            l2.c();
            gjf.o((gjf) l2.b, bmfVar);
        }
        l2.c();
        gjf.p((gjf) l2.b, false);
        String str4 = hcfVar.f;
        if (str4 != null) {
            try {
                String replace = str4.replace("-", "");
                j = new BigInteger(replace.substring(0, Math.min(16, replace.length())), 16).longValue();
            } catch (NumberFormatException e2) {
                Object[] objArr = {str4};
                el6 el6Var = d;
                Log.w(el6Var.a, el6Var.d("receiverSessionId %s is not valid for hash", objArr), e2);
                j = 0;
            }
            l2.c();
            gjf.q((gjf) l2.b, j);
        }
        int i2 = hcfVar.g;
        l2.c();
        gjf.t((gjf) l2.b, i2);
        boolean z = hcfVar.a.c == 2;
        l2.c();
        gjf.u((gjf) l2.b, z);
        boolean z2 = hcfVar.i;
        l2.c();
        gjf.x((gjf) l2.b, z2);
        m.c();
        tjf.p((tjf) m.b, (gjf) l2.a());
        return m;
    }
}
