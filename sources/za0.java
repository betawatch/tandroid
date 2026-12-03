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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class za0 {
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
    public final void a(rb0 rb0Var, int i) {
        byte[] bArr;
        long j;
        v80 v80Var;
        String str;
        v80 v80Var2;
        int i2;
        te1 g;
        String str2;
        Integer num;
        za0 za0Var;
        String str3;
        final za0 za0Var2 = this;
        final rb0 rb0Var2 = rb0Var;
        byte[] bArr2 = rb0Var2.b;
        nx9 nx9Var = (nx9) za0Var2.f;
        cbc a = ((bk7) za0Var2.b).a(rb0Var2.a);
        long j2 = 0;
        while (true) {
            final byte b = 0;
            if (!((Boolean) nx9Var.f(new omb(za0Var2) { // from class: pgc
                public final /* synthetic */ za0 b;

                {
                    this.b = za0Var2;
                }

                @Override // omb
                public final Object m() {
                    Boolean bool;
                    byte b2 = b;
                    rb0 rb0Var3 = rb0Var2;
                    za0 za0Var3 = this.b;
                    switch (b2) {
                        case 0:
                            nx9 nx9Var2 = (nx9) za0Var3.c;
                            SQLiteDatabase a2 = nx9Var2.a();
                            a2.beginTransaction();
                            try {
                                Long b3 = nx9.b(a2, rb0Var3);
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
                            nx9 nx9Var3 = (nx9) za0Var3.c;
                            nx9Var3.getClass();
                            return (Iterable) nx9Var3.c(new md8(nx9Var3, rb0Var3, (byte) 29));
                    }
                }
            })).booleanValue()) {
                nx9Var.f(new ot0((Object) za0Var2, (Object) rb0Var2, j2, (byte) 11));
                return;
            }
            final byte b2 = 1;
            Iterable iterable = (Iterable) nx9Var.f(new omb(za0Var2) { // from class: pgc
                public final /* synthetic */ za0 b;

                {
                    this.b = za0Var2;
                }

                @Override // omb
                public final Object m() {
                    Boolean bool;
                    byte b22 = b2;
                    rb0 rb0Var3 = rb0Var2;
                    za0 za0Var3 = this.b;
                    switch (b22) {
                        case 0:
                            nx9 nx9Var2 = (nx9) za0Var3.c;
                            SQLiteDatabase a2 = nx9Var2.a();
                            a2.beginTransaction();
                            try {
                                Long b3 = nx9.b(a2, rb0Var3);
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
                            nx9 nx9Var3 = (nx9) za0Var3.c;
                            nx9Var3.getClass();
                            return (Iterable) nx9Var3.c(new md8(nx9Var3, rb0Var3, (byte) 29));
                    }
                }
            });
            if (!iterable.iterator().hasNext()) {
                return;
            }
            if (a == null) {
                kze.a(rb0Var2, "Uploader", "Unknown backend for %s, deleting event batch for it...");
                v80Var2 = new v80(3, -1L);
                bArr = bArr2;
                j = j2;
            } else {
                ArrayList arrayList = new ArrayList();
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList.add(((eb0) it.next()).c);
                }
                if (bArr2 != null) {
                    nx9 nx9Var2 = (nx9) za0Var2.i;
                    Objects.requireNonNull(nx9Var2);
                    yk2 yk2Var = (yk2) nx9Var.f(new ogc(nx9Var2, b));
                    oa0 oa0Var = new oa0();
                    oa0Var.h = new HashMap();
                    oa0Var.f = Long.valueOf(((fl2) za0Var2.g).e());
                    oa0Var.g = Long.valueOf(((fl2) za0Var2.h).e());
                    oa0Var.a = "GDT_CLIENT_METRICS";
                    r54 r54Var = new r54("proto");
                    yk2Var.getClass();
                    b29 b29Var = u19.a;
                    b29Var.getClass();
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        b29Var.b(yk2Var, byteArrayOutputStream);
                    } catch (IOException unused) {
                    }
                    oa0Var.e = new n54(r54Var, byteArrayOutputStream.toByteArray());
                    arrayList.add(((ue1) a).a(oa0Var.b()));
                }
                ue1 ue1Var = (ue1) a;
                HashMap hashMap = new HashMap();
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList.get(i3);
                    i3++;
                    pa0 pa0Var = (pa0) obj;
                    String str4 = pa0Var.a;
                    if (hashMap.containsKey(str4)) {
                        ((List) hashMap.get(str4)).add(pa0Var);
                    } else {
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(pa0Var);
                        hashMap.put(str4, arrayList2);
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                for (Map.Entry entry : hashMap.entrySet()) {
                    pa0 pa0Var2 = (pa0) ((List) entry.getValue()).get(0);
                    y39 y39Var = y39.a;
                    long e = ue1Var.f.e();
                    long e2 = ue1Var.e.e();
                    x80 x80Var = new x80(new u80(Integer.valueOf(pa0Var2.b("sdk-version")), pa0Var2.a("model"), pa0Var2.a("hardware"), pa0Var2.a("device"), pa0Var2.a("product"), pa0Var2.a("os-uild"), pa0Var2.a("manufacturer"), pa0Var2.a("fingerprint"), pa0Var2.a("locale"), pa0Var2.a("country"), pa0Var2.a("mcc_mnc"), pa0Var2.a("application_build")));
                    try {
                        num = Integer.valueOf(Integer.parseInt((String) entry.getKey()));
                        str2 = null;
                    } catch (NumberFormatException unused2) {
                        str2 = (String) entry.getKey();
                        num = null;
                    }
                    ArrayList arrayList4 = new ArrayList();
                    for (pa0 pa0Var3 : (List) entry.getValue()) {
                        n54 n54Var = pa0Var3.c;
                        byte[] bArr3 = bArr2;
                        byte[] bArr4 = pa0Var3.j;
                        r54 r54Var2 = n54Var.a;
                        byte[] bArr5 = n54Var.b;
                        long j3 = j2;
                        if (r54Var2.equals(new r54("proto"))) {
                            za0Var = new za0();
                            za0Var.f = bArr5;
                        } else if (r54Var2.equals(new r54("json"))) {
                            String str5 = new String(bArr5, Charset.forName("UTF-8"));
                            za0 za0Var3 = new za0();
                            za0Var3.g = str5;
                            za0Var = za0Var3;
                        } else {
                            String c = kze.c("CctTransportBackend");
                            if (Log.isLoggable(c, 5)) {
                                Log.w(c, "Received event of unsupported encoding " + r54Var2 + ". Skipping...");
                            }
                            bArr2 = bArr3;
                            j2 = j3;
                        }
                        za0Var.a = Long.valueOf(pa0Var3.d);
                        za0Var.b = Long.valueOf(pa0Var3.e);
                        String str6 = (String) pa0Var3.f.get("tz-offset");
                        za0Var.c = Long.valueOf(str6 == null ? 0L : Long.valueOf(str6).longValue());
                        za0Var.h = new db0((ip7) ip7.a.get(pa0Var3.b("net-type")), (hp7) hp7.a.get(pa0Var3.b("mobile-subtype")));
                        Integer num2 = pa0Var3.b;
                        if (num2 != null) {
                            za0Var.d = num2;
                        }
                        Integer num3 = pa0Var3.g;
                        if (num3 != null) {
                            ta0 ta0Var = new ta0(new sa0(num3));
                            rr2 rr2Var = rr2.a;
                            za0Var.e = new y80(ta0Var);
                        }
                        byte[] bArr6 = pa0Var3.i;
                        if (bArr6 == null) {
                            if (bArr4 != null) {
                                bArr6 = null;
                            }
                            str3 = ((Long) za0Var.a) != null ? " eventTimeMs" : "";
                            if (((Long) za0Var.b) == null) {
                                str3 = str3.concat(" eventUptimeMs");
                            }
                            if (((Long) za0Var.c) == null) {
                                str3 = str3.concat(" timezoneOffsetSeconds");
                            }
                            if (str3.isEmpty()) {
                                knb.g("Missing required properties:".concat(str3));
                                return;
                            } else {
                                arrayList4.add(new ab0(((Long) za0Var.a).longValue(), (Integer) za0Var.d, (y80) za0Var.e, ((Long) za0Var.b).longValue(), (byte[]) za0Var.f, (String) za0Var.g, ((Long) za0Var.c).longValue(), (db0) za0Var.h, (ra0) za0Var.i));
                                bArr2 = bArr3;
                                j2 = j3;
                            }
                        }
                        za0Var.i = new ra0(bArr6, bArr4 != null ? bArr4 : null);
                        if (((Long) za0Var.a) != null) {
                        }
                        if (((Long) za0Var.b) == null) {
                        }
                        if (((Long) za0Var.c) == null) {
                        }
                        if (str3.isEmpty()) {
                        }
                    }
                    arrayList3.add(new bb0(e, e2, x80Var, num, str2, arrayList4));
                }
                bArr = bArr2;
                j = j2;
                w80 w80Var = new w80(arrayList3);
                URL url = ue1Var.d;
                if (bArr != null) {
                    try {
                        p61 a2 = p61.a(bArr);
                        String str7 = a2.b;
                        if (str7 == null) {
                            str7 = null;
                        }
                        String str8 = a2.a;
                        if (str8 != null) {
                            url = ue1.b(str8);
                        }
                        str = str7;
                    } catch (IllegalArgumentException unused3) {
                        v80Var = new v80(3, -1L);
                    }
                } else {
                    str = null;
                }
                try {
                    p17 p17Var = new p17(url, w80Var, str, false, (byte) 16);
                    se1 se1Var = new se1((Object) ue1Var, (byte) 0);
                    p17 p17Var2 = p17Var;
                    int i4 = 5;
                    do {
                        g = se1Var.g(p17Var2);
                        URL url2 = (URL) g.c;
                        if (url2 != null) {
                            kze.a(url2, "CctTransportBackend", "Following redirect to: %s");
                            p17Var2 = new p17(url2, (w80) p17Var2.c, (String) p17Var2.d, false, (byte) 16);
                        } else {
                            p17Var2 = null;
                        }
                        if (p17Var2 == null) {
                            break;
                        } else {
                            i4--;
                        }
                    } while (i4 >= 1);
                    int i5 = g.a;
                    if (i5 == 200) {
                        v80Var2 = new v80(1, g.b);
                    } else {
                        v80Var = (i5 >= 500 || i5 == 404) ? new v80(2, -1L) : i5 == 400 ? new v80(4, -1L) : new v80(3, -1L);
                        v80Var2 = v80Var;
                    }
                } catch (IOException e3) {
                    kze.b("CctTransportBackend", "Could not make request to the backend", e3);
                    i2 = 2;
                    v80Var2 = new v80(2, -1L);
                }
            }
            i2 = 2;
            int i6 = v80Var2.a;
            if (i6 == i2) {
                nx9Var.f(new qo1((Object) this, (Object) iterable, (Object) rb0Var, j, (byte) 10));
                ((oo3) this.d).F(rb0Var, i + 1, true);
                return;
            }
            za0Var2 = this;
            rb0Var2 = rb0Var;
            j2 = j;
            nx9Var.f(new k2a(za0Var2, iterable, (byte) 20));
            if (i6 == 1) {
                j2 = Math.max(j2, v80Var2.b);
                if (bArr != null) {
                    nx9Var.f(new dzb(za0Var2, (byte) 5));
                }
            } else if (i6 == 4) {
                HashMap hashMap2 = new HashMap();
                Iterator it2 = iterable.iterator();
                while (it2.hasNext()) {
                    String str9 = ((eb0) it2.next()).c.a;
                    if (hashMap2.containsKey(str9)) {
                        hashMap2.put(str9, Integer.valueOf(((Integer) hashMap2.get(str9)).intValue() + 1));
                    } else {
                        hashMap2.put(str9, 1);
                    }
                }
                nx9Var.f(new k2a(za0Var2, hashMap2, (byte) 21));
            }
            bArr2 = bArr;
        }
    }
}
