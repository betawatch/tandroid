// default package

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import j$.util.Objects;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class ya0 {
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;
    public Object i;

    /* JADX WARN: Removed duplicated region for block: B:101:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x031d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:110:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x02b9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(qb0 qb0Var, int i) {
        byte[] bArr;
        long j;
        u80 u80Var;
        String str;
        u80 u80Var2;
        int i2;
        se1 g;
        String str2;
        Integer num;
        ya0 ya0Var;
        String str3;
        final ya0 ya0Var2 = this;
        final qb0 qb0Var2 = qb0Var;
        byte[] bArr2 = qb0Var2.b;
        nx9 nx9Var = (nx9) ya0Var2.f;
        cbc a = ((bk7) ya0Var2.b).a(qb0Var2.a);
        long j2 = 0;
        while (true) {
            final byte b = 0;
            if (!((Boolean) nx9Var.f(new omb(ya0Var2) { // from class: pgc
                public final /* synthetic */ ya0 b;

                {
                    this.b = ya0Var2;
                }

                @Override // omb
                public final Object m() {
                    Boolean bool;
                    byte b2 = b;
                    qb0 qb0Var3 = qb0Var2;
                    ya0 ya0Var3 = this.b;
                    switch (b2) {
                        case 0:
                            nx9 nx9Var2 = (nx9) ya0Var3.c;
                            SQLiteDatabase a2 = nx9Var2.a();
                            a2.beginTransaction();
                            try {
                                Long b3 = nx9.b(a2, qb0Var3);
                                if (b3 == null) {
                                    bool = Boolean.FALSE;
                                } else {
                                    Cursor rawQuery = nx9Var2.a().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{b3.toString()});
                                    try {
                                        Boolean valueOf = Boolean.valueOf(rawQuery.moveToNext());
                                        rawQuery.close();
                                        bool = valueOf;
                                    } catch (Throwable th) {
                                        rawQuery.close();
                                        throw th;
                                    }
                                }
                                a2.setTransactionSuccessful();
                                return bool;
                            } finally {
                                a2.endTransaction();
                            }
                        default:
                            nx9 nx9Var3 = (nx9) ya0Var3.c;
                            nx9Var3.getClass();
                            return (Iterable) nx9Var3.c(new md8(nx9Var3, qb0Var3, (byte) 29));
                    }
                }
            })).booleanValue()) {
                nx9Var.f(new nt0((Object) ya0Var2, (Object) qb0Var2, j2, (byte) 11));
                return;
            }
            final byte b2 = 1;
            Iterable iterable = (Iterable) nx9Var.f(new omb(ya0Var2) { // from class: pgc
                public final /* synthetic */ ya0 b;

                {
                    this.b = ya0Var2;
                }

                @Override // omb
                public final Object m() {
                    Boolean bool;
                    byte b22 = b2;
                    qb0 qb0Var3 = qb0Var2;
                    ya0 ya0Var3 = this.b;
                    switch (b22) {
                        case 0:
                            nx9 nx9Var2 = (nx9) ya0Var3.c;
                            SQLiteDatabase a2 = nx9Var2.a();
                            a2.beginTransaction();
                            try {
                                Long b3 = nx9.b(a2, qb0Var3);
                                if (b3 == null) {
                                    bool = Boolean.FALSE;
                                } else {
                                    Cursor rawQuery = nx9Var2.a().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{b3.toString()});
                                    try {
                                        Boolean valueOf = Boolean.valueOf(rawQuery.moveToNext());
                                        rawQuery.close();
                                        bool = valueOf;
                                    } catch (Throwable th) {
                                        rawQuery.close();
                                        throw th;
                                    }
                                }
                                a2.setTransactionSuccessful();
                                return bool;
                            } finally {
                                a2.endTransaction();
                            }
                        default:
                            nx9 nx9Var3 = (nx9) ya0Var3.c;
                            nx9Var3.getClass();
                            return (Iterable) nx9Var3.c(new md8(nx9Var3, qb0Var3, (byte) 29));
                    }
                }
            });
            if (!iterable.iterator().hasNext()) {
                return;
            }
            if (a == null) {
                lze.a(qb0Var2, "Uploader", "Unknown backend for %s, deleting event batch for it...");
                u80Var2 = new u80(3, -1L);
                bArr = bArr2;
                j = j2;
            } else {
                ArrayList arrayList = new ArrayList();
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList.add(((db0) it.next()).c);
                }
                if (bArr2 != null) {
                    nx9 nx9Var2 = (nx9) ya0Var2.i;
                    Objects.requireNonNull(nx9Var2);
                    xk2 xk2Var = (xk2) nx9Var.f(new ogc(nx9Var2, b));
                    na0 na0Var = new na0();
                    na0Var.h = new HashMap();
                    na0Var.f = Long.valueOf(((el2) ya0Var2.g).e());
                    na0Var.g = Long.valueOf(((el2) ya0Var2.h).e());
                    na0Var.a = "GDT_CLIENT_METRICS";
                    q54 q54Var = new q54("proto");
                    xk2Var.getClass();
                    b29 b29Var = u19.a;
                    b29Var.getClass();
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        b29Var.b(xk2Var, byteArrayOutputStream);
                    } catch (IOException unused) {
                    }
                    na0Var.e = new m54(q54Var, byteArrayOutputStream.toByteArray());
                    arrayList.add(((te1) a).a(na0Var.b()));
                }
                te1 te1Var = (te1) a;
                HashMap hashMap = new HashMap();
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList.get(i3);
                    i3++;
                    oa0 oa0Var = (oa0) obj;
                    String str4 = oa0Var.a;
                    if (hashMap.containsKey(str4)) {
                        ((List) hashMap.get(str4)).add(oa0Var);
                    } else {
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(oa0Var);
                        hashMap.put(str4, arrayList2);
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                for (Map.Entry entry : hashMap.entrySet()) {
                    oa0 oa0Var2 = (oa0) ((List) entry.getValue()).get(0);
                    y39 y39Var = y39.a;
                    long e = te1Var.f.e();
                    long e2 = te1Var.e.e();
                    w80 w80Var = new w80(new t80(Integer.valueOf(oa0Var2.b("sdk-version")), oa0Var2.a("model"), oa0Var2.a("hardware"), oa0Var2.a("device"), oa0Var2.a("product"), oa0Var2.a("os-uild"), oa0Var2.a("manufacturer"), oa0Var2.a("fingerprint"), oa0Var2.a("locale"), oa0Var2.a("country"), oa0Var2.a("mcc_mnc"), oa0Var2.a("application_build")));
                    try {
                        num = Integer.valueOf(Integer.parseInt((String) entry.getKey()));
                        str2 = null;
                    } catch (NumberFormatException unused2) {
                        str2 = (String) entry.getKey();
                        num = null;
                    }
                    ArrayList arrayList4 = new ArrayList();
                    for (oa0 oa0Var3 : (List) entry.getValue()) {
                        m54 m54Var = oa0Var3.c;
                        byte[] bArr3 = bArr2;
                        byte[] bArr4 = oa0Var3.j;
                        q54 q54Var2 = m54Var.a;
                        byte[] bArr5 = m54Var.b;
                        long j3 = j2;
                        if (q54Var2.equals(new q54("proto"))) {
                            ya0Var = new ya0();
                            ya0Var.f = bArr5;
                        } else if (q54Var2.equals(new q54("json"))) {
                            String str5 = new String(bArr5, Charset.forName("UTF-8"));
                            ya0 ya0Var3 = new ya0();
                            ya0Var3.g = str5;
                            ya0Var = ya0Var3;
                        } else {
                            String c = lze.c("CctTransportBackend");
                            if (Log.isLoggable(c, 5)) {
                                Log.w(c, "Received event of unsupported encoding " + q54Var2 + ". Skipping...");
                            }
                            bArr2 = bArr3;
                            j2 = j3;
                        }
                        ya0Var.a = Long.valueOf(oa0Var3.d);
                        ya0Var.b = Long.valueOf(oa0Var3.e);
                        String str6 = (String) oa0Var3.f.get("tz-offset");
                        ya0Var.c = Long.valueOf(str6 == null ? 0L : Long.valueOf(str6).longValue());
                        ya0Var.h = new cb0((ip7) ip7.a.get(oa0Var3.b("net-type")), (hp7) hp7.a.get(oa0Var3.b("mobile-subtype")));
                        Integer num2 = oa0Var3.b;
                        if (num2 != null) {
                            ya0Var.d = num2;
                        }
                        Integer num3 = oa0Var3.g;
                        if (num3 != null) {
                            sa0 sa0Var = new sa0(new ra0(num3));
                            qr2 qr2Var = qr2.a;
                            ya0Var.e = new x80(sa0Var);
                        }
                        byte[] bArr6 = oa0Var3.i;
                        if (bArr6 == null) {
                            if (bArr4 != null) {
                                bArr6 = null;
                            }
                            str3 = ((Long) ya0Var.a) != null ? " eventTimeMs" : "";
                            if (((Long) ya0Var.b) == null) {
                                str3 = str3.concat(" eventUptimeMs");
                            }
                            if (((Long) ya0Var.c) == null) {
                                str3 = str3.concat(" timezoneOffsetSeconds");
                            }
                            if (str3.isEmpty()) {
                                knb.g("Missing required properties:".concat(str3));
                                return;
                            } else {
                                arrayList4.add(new za0(((Long) ya0Var.a).longValue(), (Integer) ya0Var.d, (x80) ya0Var.e, ((Long) ya0Var.b).longValue(), (byte[]) ya0Var.f, (String) ya0Var.g, ((Long) ya0Var.c).longValue(), (cb0) ya0Var.h, (qa0) ya0Var.i));
                                bArr2 = bArr3;
                                j2 = j3;
                            }
                        }
                        ya0Var.i = new qa0(bArr6, bArr4 != null ? bArr4 : null);
                        if (((Long) ya0Var.a) != null) {
                        }
                        if (((Long) ya0Var.b) == null) {
                        }
                        if (((Long) ya0Var.c) == null) {
                        }
                        if (str3.isEmpty()) {
                        }
                    }
                    arrayList3.add(new ab0(e, e2, w80Var, num, str2, arrayList4));
                }
                bArr = bArr2;
                j = j2;
                v80 v80Var = new v80(arrayList3);
                URL url = te1Var.d;
                if (bArr != null) {
                    try {
                        o61 a2 = o61.a(bArr);
                        String str7 = a2.b;
                        if (str7 == null) {
                            str7 = null;
                        }
                        String str8 = a2.a;
                        if (str8 != null) {
                            url = te1.b(str8);
                        }
                        str = str7;
                    } catch (IllegalArgumentException unused3) {
                        u80Var = new u80(3, -1L);
                    }
                } else {
                    str = null;
                }
                try {
                    o17 o17Var = new o17(url, v80Var, str, false, (byte) 16);
                    re1 re1Var = new re1((Object) te1Var, (byte) 0);
                    o17 o17Var2 = o17Var;
                    int i4 = 5;
                    do {
                        g = re1Var.g(o17Var2);
                        URL url2 = (URL) g.c;
                        if (url2 != null) {
                            lze.a(url2, "CctTransportBackend", "Following redirect to: %s");
                            o17Var2 = new o17(url2, (v80) o17Var2.c, (String) o17Var2.d, false, (byte) 16);
                        } else {
                            o17Var2 = null;
                        }
                        if (o17Var2 == null) {
                            break;
                        } else {
                            i4--;
                        }
                    } while (i4 >= 1);
                    int i5 = g.a;
                    if (i5 == 200) {
                        u80Var2 = new u80(1, g.b);
                    } else {
                        u80Var = (i5 >= 500 || i5 == 404) ? new u80(2, -1L) : i5 == 400 ? new u80(4, -1L) : new u80(3, -1L);
                        u80Var2 = u80Var;
                    }
                } catch (IOException e3) {
                    lze.b("CctTransportBackend", "Could not make request to the backend", e3);
                    i2 = 2;
                    u80Var2 = new u80(2, -1L);
                }
            }
            i2 = 2;
            int i6 = u80Var2.a;
            if (i6 == i2) {
                nx9Var.f(new ko1((Object) this, (Object) iterable, (Object) qb0Var, j, (byte) 10));
                ((no3) this.d).F(qb0Var, i + 1, true);
                return;
            }
            ya0Var2 = this;
            qb0Var2 = qb0Var;
            j2 = j;
            nx9Var.f(new k2a(ya0Var2, iterable, (byte) 20));
            if (i6 == 1) {
                j2 = Math.max(j2, u80Var2.b);
                if (bArr != null) {
                    nx9Var.f(new ezb(ya0Var2, (byte) 5));
                }
            } else if (i6 == 4) {
                HashMap hashMap2 = new HashMap();
                Iterator it2 = iterable.iterator();
                while (it2.hasNext()) {
                    String str9 = ((db0) it2.next()).c.a;
                    if (hashMap2.containsKey(str9)) {
                        hashMap2.put(str9, Integer.valueOf(((Integer) hashMap2.get(str9)).intValue() + 1));
                    } else {
                        hashMap2.put(str9, 1);
                    }
                }
                nx9Var.f(new k2a(ya0Var2, hashMap2, (byte) 21));
            }
            bArr2 = bArr;
        }
    }
}
