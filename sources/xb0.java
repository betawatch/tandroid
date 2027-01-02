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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class xb0 {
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
    public final void a(pc0 pc0Var, int i) {
        byte[] bArr;
        long j;
        t90 t90Var;
        String str;
        t90 t90Var2;
        int i2;
        ne1 c;
        String str2;
        Integer num;
        xb0 xb0Var;
        String str3;
        final xb0 xb0Var2 = this;
        final pc0 pc0Var2 = pc0Var;
        byte[] bArr2 = pc0Var2.b;
        ur9 ur9Var = (ur9) xb0Var2.f;
        lcf a = ((ug7) xb0Var2.b).a(pc0Var2.a);
        long j2 = 0;
        while (true) {
            final byte b = 0;
            if (!((Boolean) ur9Var.i(new meb(xb0Var2) { // from class: ohf
                public final /* synthetic */ xb0 b;

                {
                    this.b = xb0Var2;
                }

                @Override // meb
                public final Object n() {
                    Boolean bool;
                    byte b2 = b;
                    pc0 pc0Var3 = pc0Var2;
                    xb0 xb0Var3 = this.b;
                    switch (b2) {
                        case 0:
                            ur9 ur9Var2 = (ur9) xb0Var3.c;
                            SQLiteDatabase a2 = ur9Var2.a();
                            a2.beginTransaction();
                            try {
                                Long b3 = ur9.b(a2, pc0Var3);
                                if (b3 == null) {
                                    bool = Boolean.FALSE;
                                } else {
                                    Cursor rawQuery = ur9Var2.a().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{b3.toString()});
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
                            ur9 ur9Var3 = (ur9) xb0Var3.c;
                            ur9Var3.getClass();
                            return (Iterable) ur9Var3.d(new qo9(ur9Var3, pc0Var3, (byte) 3));
                    }
                }
            })).booleanValue()) {
                ur9Var.i(new tt0((Object) xb0Var2, (Object) pc0Var2, j2, (byte) 11));
                return;
            }
            final byte b2 = 1;
            Iterable iterable = (Iterable) ur9Var.i(new meb(xb0Var2) { // from class: ohf
                public final /* synthetic */ xb0 b;

                {
                    this.b = xb0Var2;
                }

                @Override // meb
                public final Object n() {
                    Boolean bool;
                    byte b22 = b2;
                    pc0 pc0Var3 = pc0Var2;
                    xb0 xb0Var3 = this.b;
                    switch (b22) {
                        case 0:
                            ur9 ur9Var2 = (ur9) xb0Var3.c;
                            SQLiteDatabase a2 = ur9Var2.a();
                            a2.beginTransaction();
                            try {
                                Long b3 = ur9.b(a2, pc0Var3);
                                if (b3 == null) {
                                    bool = Boolean.FALSE;
                                } else {
                                    Cursor rawQuery = ur9Var2.a().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{b3.toString()});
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
                            ur9 ur9Var3 = (ur9) xb0Var3.c;
                            ur9Var3.getClass();
                            return (Iterable) ur9Var3.d(new qo9(ur9Var3, pc0Var3, (byte) 3));
                    }
                }
            });
            if (!iterable.iterator().hasNext()) {
                return;
            }
            if (a == null) {
                e3i.a(pc0Var2, "Uploader", "Unknown backend for %s, deleting event batch for it...");
                t90Var2 = new t90(3, -1L);
                bArr = bArr2;
                j = j2;
            } else {
                ArrayList arrayList = new ArrayList();
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList.add(((cc0) it.next()).c);
                }
                if (bArr2 != null) {
                    ur9 ur9Var2 = (ur9) xb0Var2.i;
                    Objects.requireNonNull(ur9Var2);
                    ti2 ti2Var = (ti2) ur9Var.i(new nhf(ur9Var2, b));
                    mb0 mb0Var = new mb0();
                    mb0Var.h = new HashMap();
                    mb0Var.f = Long.valueOf(((aj2) xb0Var2.g).a());
                    mb0Var.g = Long.valueOf(((aj2) xb0Var2.h).a());
                    mb0Var.a = "GDT_CLIENT_METRICS";
                    g34 g34Var = new g34("proto");
                    ti2Var.getClass();
                    ky8 ky8Var = dy8.a;
                    ky8Var.getClass();
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        ky8Var.b(ti2Var, byteArrayOutputStream);
                    } catch (IOException unused) {
                    }
                    mb0Var.e = new z24(g34Var, byteArrayOutputStream.toByteArray());
                    arrayList.add(((oe1) a).a(mb0Var.b()));
                }
                oe1 oe1Var = (oe1) a;
                HashMap hashMap = new HashMap();
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList.get(i3);
                    i3++;
                    nb0 nb0Var = (nb0) obj;
                    String str4 = nb0Var.a;
                    if (hashMap.containsKey(str4)) {
                        ((List) hashMap.get(str4)).add(nb0Var);
                    } else {
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(nb0Var);
                        hashMap.put(str4, arrayList2);
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                for (Map.Entry entry : hashMap.entrySet()) {
                    nb0 nb0Var2 = (nb0) ((List) entry.getValue()).get(0);
                    f09 f09Var = f09.a;
                    long a2 = oe1Var.f.a();
                    long a3 = oe1Var.e.a();
                    v90 v90Var = new v90(new s90(Integer.valueOf(nb0Var2.b("sdk-version")), nb0Var2.a("model"), nb0Var2.a("hardware"), nb0Var2.a("device"), nb0Var2.a("product"), nb0Var2.a("os-uild"), nb0Var2.a("manufacturer"), nb0Var2.a("fingerprint"), nb0Var2.a("locale"), nb0Var2.a("country"), nb0Var2.a("mcc_mnc"), nb0Var2.a("application_build")));
                    try {
                        num = Integer.valueOf(Integer.parseInt((String) entry.getKey()));
                        str2 = null;
                    } catch (NumberFormatException unused2) {
                        str2 = (String) entry.getKey();
                        num = null;
                    }
                    ArrayList arrayList4 = new ArrayList();
                    for (nb0 nb0Var3 : (List) entry.getValue()) {
                        z24 z24Var = nb0Var3.c;
                        byte[] bArr3 = bArr2;
                        byte[] bArr4 = nb0Var3.j;
                        g34 g34Var2 = z24Var.a;
                        byte[] bArr5 = z24Var.b;
                        long j3 = j2;
                        if (g34Var2.equals(new g34("proto"))) {
                            xb0Var = new xb0();
                            xb0Var.f = bArr5;
                        } else if (g34Var2.equals(new g34("json"))) {
                            String str5 = new String(bArr5, Charset.forName("UTF-8"));
                            xb0 xb0Var3 = new xb0();
                            xb0Var3.g = str5;
                            xb0Var = xb0Var3;
                        } else {
                            String c2 = e3i.c("CctTransportBackend");
                            if (Log.isLoggable(c2, 5)) {
                                Log.w(c2, "Received event of unsupported encoding " + g34Var2 + ". Skipping...");
                            }
                            bArr2 = bArr3;
                            j2 = j3;
                        }
                        xb0Var.a = Long.valueOf(nb0Var3.d);
                        xb0Var.b = Long.valueOf(nb0Var3.e);
                        String str6 = (String) nb0Var3.f.get("tz-offset");
                        xb0Var.c = Long.valueOf(str6 == null ? 0L : Long.valueOf(str6).longValue());
                        xb0Var.h = new bc0((mm7) mm7.a.get(nb0Var3.b("net-type")), (lm7) lm7.a.get(nb0Var3.b("mobile-subtype")));
                        Integer num2 = nb0Var3.b;
                        if (num2 != null) {
                            xb0Var.d = num2;
                        }
                        Integer num3 = nb0Var3.g;
                        if (num3 != null) {
                            rb0 rb0Var = new rb0(new qb0(num3));
                            lp2 lp2Var = lp2.a;
                            xb0Var.e = new w90(rb0Var);
                        }
                        byte[] bArr6 = nb0Var3.i;
                        if (bArr6 == null) {
                            if (bArr4 != null) {
                                bArr6 = null;
                            }
                            str3 = ((Long) xb0Var.a) != null ? " eventTimeMs" : "";
                            if (((Long) xb0Var.b) == null) {
                                str3 = str3.concat(" eventUptimeMs");
                            }
                            if (((Long) xb0Var.c) == null) {
                                str3 = str3.concat(" timezoneOffsetSeconds");
                            }
                            if (str3.isEmpty()) {
                                fce.b("Missing required properties:".concat(str3));
                                return;
                            } else {
                                arrayList4.add(new yb0(((Long) xb0Var.a).longValue(), (Integer) xb0Var.d, (w90) xb0Var.e, ((Long) xb0Var.b).longValue(), (byte[]) xb0Var.f, (String) xb0Var.g, ((Long) xb0Var.c).longValue(), (bc0) xb0Var.h, (pb0) xb0Var.i));
                                bArr2 = bArr3;
                                j2 = j3;
                            }
                        }
                        xb0Var.i = new pb0(bArr6, bArr4 != null ? bArr4 : null);
                        if (((Long) xb0Var.a) != null) {
                        }
                        if (((Long) xb0Var.b) == null) {
                        }
                        if (((Long) xb0Var.c) == null) {
                        }
                        if (str3.isEmpty()) {
                        }
                    }
                    arrayList3.add(new zb0(a2, a3, v90Var, num, str2, arrayList4));
                }
                bArr = bArr2;
                j = j2;
                u90 u90Var = new u90(arrayList3);
                URL url = oe1Var.d;
                if (bArr != null) {
                    try {
                        s61 a4 = s61.a(bArr);
                        String str7 = a4.b;
                        if (str7 == null) {
                            str7 = null;
                        }
                        String str8 = a4.a;
                        if (str8 != null) {
                            url = oe1.b(str8);
                        }
                        str = str7;
                    } catch (IllegalArgumentException unused3) {
                        t90Var = new t90(3, -1L);
                    }
                } else {
                    str = null;
                }
                try {
                    yy6 yy6Var = new yy6(url, u90Var, str, false, (byte) 20);
                    rc1 rc1Var = new rc1((Object) oe1Var, (byte) 2);
                    int i4 = 5;
                    yy6 yy6Var2 = yy6Var;
                    do {
                        c = rc1Var.c(yy6Var2);
                        URL url2 = (URL) c.c;
                        if (url2 != null) {
                            e3i.a(url2, "CctTransportBackend", "Following redirect to: %s");
                            yy6Var2 = new yy6(url2, (u90) yy6Var2.c, (String) yy6Var2.d, false, (byte) 20);
                        } else {
                            yy6Var2 = null;
                        }
                        if (yy6Var2 == null) {
                            break;
                        } else {
                            i4--;
                        }
                    } while (i4 >= 1);
                    int i5 = c.a;
                    if (i5 == 200) {
                        t90Var2 = new t90(1, c.b);
                    } else {
                        t90Var = (i5 >= 500 || i5 == 404) ? new t90(2, -1L) : i5 == 400 ? new t90(4, -1L) : new t90(3, -1L);
                        t90Var2 = t90Var;
                    }
                } catch (IOException e) {
                    e3i.b("CctTransportBackend", "Could not make request to the backend", e);
                    i2 = 2;
                    t90Var2 = new t90(2, -1L);
                }
            }
            i2 = 2;
            int i6 = t90Var2.a;
            if (i6 == i2) {
                ur9Var.i(new un1((Object) this, (Object) iterable, (Object) pc0Var, j, (byte) 10));
                ((qg2) this.d).L(pc0Var, i + 1, true);
                return;
            }
            xb0Var2 = this;
            pc0Var2 = pc0Var;
            j2 = j;
            ur9Var.i(new qo9((Object) xb0Var2, (Object) iterable, (byte) 26));
            if (i6 == 1) {
                j2 = Math.max(j2, t90Var2.b);
                if (bArr != null) {
                    ur9Var.i(new d4b((Object) xb0Var2, (byte) 22));
                }
            } else if (i6 == 4) {
                HashMap hashMap2 = new HashMap();
                Iterator it2 = iterable.iterator();
                while (it2.hasNext()) {
                    String str9 = ((cc0) it2.next()).c.a;
                    if (hashMap2.containsKey(str9)) {
                        hashMap2.put(str9, Integer.valueOf(((Integer) hashMap2.get(str9)).intValue() + 1));
                    } else {
                        hashMap2.put(str9, 1);
                    }
                }
                ur9Var.i(new qo9((Object) xb0Var2, (Object) hashMap2, (byte) 27));
            }
            bArr2 = bArr;
        }
    }
}
