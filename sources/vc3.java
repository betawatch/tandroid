// default package

import android.content.Context;
import android.net.Uri;
import j$.util.Objects;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class vc3 implements z17 {
    public final km2 a;
    public final uh2 b;
    public jnf c;

    public vc3(Context context, pb3 pb3Var) {
        uh2 uh2Var = new uh2(context);
        jnf jnfVar = new jnf((byte) 17);
        this.b = uh2Var;
        this.c = jnfVar;
        km2 km2Var = new km2(pb3Var, jnfVar);
        this.a = km2Var;
        if (uh2Var != ((uh2) km2Var.e)) {
            km2Var.e = uh2Var;
            ((HashMap) km2Var.c).clear();
            ((HashMap) km2Var.d).clear();
        }
    }

    public static z17 e(Class cls, uh2 uh2Var) {
        try {
            return (z17) cls.getConstructor(r73.class).newInstance(uh2Var);
        } catch (Exception e) {
            qja.k(e);
            return null;
        }
    }

    @Override // z17
    public final z17 a() {
        km2 km2Var = this.a;
        synchronized (((pb3) km2Var.b)) {
        }
        Iterator it = ((HashMap) km2Var.d).values().iterator();
        while (it.hasNext()) {
            ((z17) it.next()).a();
        }
        return this;
    }

    @Override // z17
    public final z17 b() {
        synchronized (((pb3) this.a.b)) {
        }
        return this;
    }

    @Override // z17
    public final z17 c(jnf jnfVar) {
        this.c = jnfVar;
        km2 km2Var = this.a;
        km2Var.f = jnfVar;
        pb3 pb3Var = (pb3) km2Var.b;
        synchronized (pb3Var) {
            pb3Var.b = jnfVar;
        }
        Iterator it = ((HashMap) km2Var.d).values().iterator();
        while (it.hasNext()) {
            ((z17) it.next()).c(jnfVar);
        }
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // z17
    public final rg0 d(lv6 lv6Var) {
        Uri uri;
        boolean z;
        int i;
        long j;
        Uri uri2;
        String str;
        xu6 xu6Var;
        String str2;
        cv6 cv6Var;
        lv6 lv6Var2 = lv6Var;
        lv6Var2.b.getClass();
        String scheme = lv6Var2.b.a.getScheme();
        if (scheme != null && scheme.equals("ssai")) {
            throw null;
        }
        boolean equals = Objects.equals(lv6Var2.b.b, "application/x-image-uri");
        gv6 gv6Var = lv6Var2.b;
        if (equals) {
            long j2 = gv6Var.h;
            String str3 = egc.a;
            throw null;
        }
        int M = egc.M(gv6Var.a, gv6Var.b);
        if (lv6Var2.b.h != -9223372036854775807L) {
            pb3 pb3Var = (pb3) this.a.b;
            synchronized (pb3Var) {
                pb3Var.c = true;
            }
            this.a.F();
        }
        try {
            km2 km2Var = this.a;
            HashMap hashMap = (HashMap) km2Var.d;
            z17 z17Var = (z17) hashMap.get(Integer.valueOf(M));
            if (z17Var == null) {
                z17Var = (z17) km2Var.s(M).get();
                z17Var.c((jnf) km2Var.f);
                z17Var.a();
                z17Var.b();
                hashMap.put(Integer.valueOf(M), z17Var);
            }
            ev6 a = lv6Var2.c.a();
            fv6 fv6Var = lv6Var2.c;
            if (fv6Var.a == -9223372036854775807L) {
                a.a = -9223372036854775807L;
            }
            if (fv6Var.d == -3.4028235E38f) {
                a.d = -3.4028235E38f;
            }
            if (fv6Var.e == -3.4028235E38f) {
                a.e = -3.4028235E38f;
            }
            if (fv6Var.b == -9223372036854775807L) {
                a.b = -9223372036854775807L;
            }
            if (fv6Var.c == -9223372036854775807L) {
                a.c = -9223372036854775807L;
            }
            fv6 fv6Var2 = new fv6(a);
            if (fv6Var2.equals(lv6Var2.c)) {
                uri = null;
                z = true;
                i = 0;
            } else {
                cv6 cv6Var2 = new cv6();
                List list = Collections.EMPTY_LIST;
                qq5 qq5Var = sq5.b;
                sq5 sq5Var = yc9.e;
                hv6 hv6Var = hv6.d;
                zu6 a2 = lv6Var2.e.a();
                String str4 = lv6Var2.a;
                tv6 tv6Var = lv6Var2.d;
                lv6Var2.c.a();
                hv6 hv6Var2 = lv6Var2.f;
                gv6 gv6Var2 = lv6Var2.b;
                if (gv6Var2 != null) {
                    String str5 = gv6Var2.f;
                    String str6 = gv6Var2.b;
                    Uri uri3 = gv6Var2.a;
                    list = gv6Var2.e;
                    sq5Var = gv6Var2.g;
                    uri = null;
                    dv6 dv6Var = gv6Var2.c;
                    if (dv6Var != null) {
                        i = 0;
                        cv6 cv6Var3 = new cv6();
                        z = true;
                        cv6Var3.a = dv6Var.a;
                        cv6Var3.b = dv6Var.b;
                        cv6Var3.c = dv6Var.c;
                        cv6Var3.d = dv6Var.d;
                        cv6Var3.e = dv6Var.e;
                        cv6Var3.f = dv6Var.f;
                        cv6Var3.g = dv6Var.g;
                        cv6Var3.h = dv6Var.h;
                        cv6Var = cv6Var3;
                    } else {
                        z = true;
                        i = 0;
                        cv6Var = new cv6();
                    }
                    xu6 xu6Var2 = gv6Var2.d;
                    j = gv6Var2.h;
                    cv6Var2 = cv6Var;
                    xu6Var = xu6Var2;
                    str = str6;
                    uri2 = uri3;
                    str2 = str5;
                } else {
                    uri = null;
                    z = true;
                    i = 0;
                    j = -9223372036854775807L;
                    uri2 = null;
                    str = null;
                    xu6Var = null;
                    str2 = null;
                }
                List list2 = list;
                sq5 sq5Var2 = sq5Var;
                ev6 a3 = fv6Var2.a();
                u0f.p((cv6Var2.b == null || cv6Var2.a != null) ? z : i);
                gv6 gv6Var3 = uri2 != null ? new gv6(uri2, str, cv6Var2.a != null ? new dv6(cv6Var2) : uri, xu6Var, list2, str2, sq5Var2, j) : uri;
                if (str4 == null) {
                    str4 = "";
                }
                String str7 = str4;
                bv6 bv6Var = new bv6(a2);
                fv6 fv6Var3 = new fv6(a3);
                if (tv6Var == null) {
                    tv6Var = tv6.M;
                }
                lv6Var2 = new lv6(str7, bv6Var, gv6Var3, fv6Var3, tv6Var, hv6Var2);
            }
            rg0 d = z17Var.d(lv6Var2);
            sq5 sq5Var3 = lv6Var2.b.g;
            if (!sq5Var3.isEmpty()) {
                rg0[] rg0VarArr = new rg0[sq5Var3.size() + 1];
                rg0VarArr[i] = d;
                for (int i2 = i; i2 < sq5Var3.size(); i2++) {
                    mp4 mp4Var = new mp4();
                    mp4Var.s = oi7.n(((kv6) sq5Var3.get(i2)).b);
                    mp4Var.d = ((kv6) sq5Var3.get(i2)).c;
                    mp4Var.e = ((kv6) sq5Var3.get(i2)).d;
                    mp4Var.f = ((kv6) sq5Var3.get(i2)).e;
                    mp4Var.b = ((kv6) sq5Var3.get(i2)).f;
                    mp4Var.a = ((kv6) sq5Var3.get(i2)).g;
                    np4 np4Var = new np4(mp4Var);
                    x72 x72Var = new x72((Object) this, (Object) np4Var, (byte) 22);
                    uh2 uh2Var = this.b;
                    o28 o28Var = new o28(x72Var, (byte) 21);
                    wz6 wz6Var = new wz6();
                    obf obfVar = new obf((byte) 17);
                    if (this.c.j(np4Var)) {
                        mp4 a4 = np4Var.a();
                        a4.s = oi7.n("application/x-media3-cues");
                        a4.k = np4Var.t;
                        a4.T = this.c.B(np4Var);
                        np4Var = new np4(a4);
                    }
                    np4 np4Var2 = np4Var;
                    int i3 = i2 + 1;
                    String uri4 = ((kv6) sq5Var3.get(i2)).a.toString();
                    zu6 zu6Var = new zu6();
                    cv6 cv6Var4 = new cv6();
                    List list3 = Collections.EMPTY_LIST;
                    qq5 qq5Var2 = sq5.b;
                    yc9 yc9Var = yc9.e;
                    ev6 ev6Var = new ev6();
                    hv6 hv6Var3 = hv6.d;
                    Uri parse = uri4 == null ? uri : Uri.parse(uri4);
                    u0f.p((cv6Var4.b == null || cv6Var4.a != null) ? z : i);
                    lv6 lv6Var3 = new lv6("", new bv6(zu6Var), parse != null ? new gv6(parse, null, cv6Var4.a != null ? new dv6(cv6Var4) : uri, null, list3, null, yc9Var, -9223372036854775807L) : uri, new fv6(ev6Var), tv6.M, hv6Var3);
                    lv6Var3.b.getClass();
                    rg0VarArr[i3] = new tz8(lv6Var3, uh2Var, o28Var, wz6Var.F(lv6Var3), obfVar, TLObject.FLAG_20, np4Var2);
                }
                d = new o57(rg0VarArr);
            }
            bv6 bv6Var2 = lv6Var2.e;
            if (bv6Var2.b != 0 || bv6Var2.d != Long.MIN_VALUE || bv6Var2.f) {
                qx qxVar = new qx(d);
                bv6 bv6Var3 = lv6Var2.e;
                u0f.p(!qxVar.b);
                qxVar.d = bv6Var3.a();
                u0f.p(!qxVar.b);
                qxVar.b = z;
                d = new xj2(qxVar);
            }
            lv6Var2.b.getClass();
            if (lv6Var2.b.d == null) {
                return d;
            }
            xjd.f("DMediaSourceFactory", "Playing media without ads. Configure ad support by calling setAdsLoaderProvider and setAdViewProvider.");
            return d;
        } catch (ClassNotFoundException e) {
            qja.k(e);
            return null;
        }
    }
}
