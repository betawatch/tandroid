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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class vc0 {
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
    public final void a(nd0 nd0Var, int i) {
        byte[] bArr;
        long j;
        ra0 ra0Var;
        String str;
        ra0 ra0Var2;
        int i2;
        wg1 f;
        String str2;
        Integer num;
        vc0 vc0Var;
        String str3;
        final vc0 vc0Var2 = this;
        final nd0 nd0Var2 = nd0Var;
        byte[] bArr2 = nd0Var2.b;
        daa daaVar = (daa) vc0Var2.f;
        kqc a = ((rt7) vc0Var2.b).a(nd0Var2.a);
        long j2 = 0;
        while (true) {
            final byte b = 0;
            if (!((Boolean) daaVar.i(new c1c(vc0Var2) { // from class: yvc
                public final /* synthetic */ vc0 b;

                {
                    this.b = vc0Var2;
                }

                @Override // c1c
                public final Object n() {
                    Boolean bool;
                    byte b2 = b;
                    nd0 nd0Var3 = nd0Var2;
                    vc0 vc0Var3 = this.b;
                    switch (b2) {
                        case 0:
                            daa daaVar2 = (daa) vc0Var3.c;
                            SQLiteDatabase a2 = daaVar2.a();
                            a2.beginTransaction();
                            try {
                                Long b3 = daa.b(a2, nd0Var3);
                                if (b3 == null) {
                                    bool = Boolean.FALSE;
                                } else {
                                    Cursor rawQuery = daaVar2.a().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{b3.toString()});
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
                            daa daaVar3 = (daa) vc0Var3.c;
                            daaVar3.getClass();
                            return (Iterable) daaVar3.d(new l9a(daaVar3, nd0Var3, (byte) 2));
                    }
                }
            })).booleanValue()) {
                daaVar.i(new mv0((Object) vc0Var2, (Object) nd0Var2, j2, (byte) 11));
                return;
            }
            final byte b2 = 1;
            Iterable iterable = (Iterable) daaVar.i(new c1c(vc0Var2) { // from class: yvc
                public final /* synthetic */ vc0 b;

                {
                    this.b = vc0Var2;
                }

                @Override // c1c
                public final Object n() {
                    Boolean bool;
                    byte b22 = b2;
                    nd0 nd0Var3 = nd0Var2;
                    vc0 vc0Var3 = this.b;
                    switch (b22) {
                        case 0:
                            daa daaVar2 = (daa) vc0Var3.c;
                            SQLiteDatabase a2 = daaVar2.a();
                            a2.beginTransaction();
                            try {
                                Long b3 = daa.b(a2, nd0Var3);
                                if (b3 == null) {
                                    bool = Boolean.FALSE;
                                } else {
                                    Cursor rawQuery = daaVar2.a().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{b3.toString()});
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
                            daa daaVar3 = (daa) vc0Var3.c;
                            daaVar3.getClass();
                            return (Iterable) daaVar3.d(new l9a(daaVar3, nd0Var3, (byte) 2));
                    }
                }
            });
            if (!iterable.iterator().hasNext()) {
                return;
            }
            if (a == null) {
                dhf.a(nd0Var2, "Uploader", "Unknown backend for %s, deleting event batch for it...");
                ra0Var2 = new ra0(3, -1L);
                bArr = bArr2;
                j = j2;
            } else {
                ArrayList arrayList = new ArrayList();
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList.add(((ad0) it.next()).c);
                }
                if (bArr2 != null) {
                    daa daaVar2 = (daa) vc0Var2.i;
                    Objects.requireNonNull(daaVar2);
                    yn2 yn2Var = (yn2) daaVar.i(new xvc(daaVar2, b));
                    kc0 kc0Var = new kc0();
                    kc0Var.h = new HashMap();
                    kc0Var.f = Long.valueOf(((fo2) vc0Var2.g).u());
                    kc0Var.g = Long.valueOf(((fo2) vc0Var2.h).u());
                    kc0Var.a = "GDT_CLIENT_METRICS";
                    ra4 ra4Var = new ra4("proto");
                    yn2Var.getClass();
                    je9 je9Var = ce9.a;
                    je9Var.getClass();
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        je9Var.a(yn2Var, byteArrayOutputStream);
                    } catch (IOException unused) {
                    }
                    kc0Var.e = new ka4(ra4Var, byteArrayOutputStream.toByteArray());
                    arrayList.add(((xg1) a).a(kc0Var.b()));
                }
                xg1 xg1Var = (xg1) a;
                HashMap hashMap = new HashMap();
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList.get(i3);
                    i3++;
                    lc0 lc0Var = (lc0) obj;
                    String str4 = lc0Var.a;
                    if (hashMap.containsKey(str4)) {
                        ((List) hashMap.get(str4)).add(lc0Var);
                    } else {
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(lc0Var);
                        hashMap.put(str4, arrayList2);
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                for (Map.Entry entry : hashMap.entrySet()) {
                    lc0 lc0Var2 = (lc0) ((List) entry.getValue()).get(0);
                    ig9 ig9Var = ig9.a;
                    long u = xg1Var.f.u();
                    long u2 = xg1Var.e.u();
                    ta0 ta0Var = new ta0(new qa0(Integer.valueOf(lc0Var2.b("sdk-version")), lc0Var2.a("model"), lc0Var2.a("hardware"), lc0Var2.a("device"), lc0Var2.a("product"), lc0Var2.a("os-uild"), lc0Var2.a("manufacturer"), lc0Var2.a("fingerprint"), lc0Var2.a("locale"), lc0Var2.a("country"), lc0Var2.a("mcc_mnc"), lc0Var2.a("application_build")));
                    try {
                        num = Integer.valueOf(Integer.parseInt((String) entry.getKey()));
                        str2 = null;
                    } catch (NumberFormatException unused2) {
                        str2 = (String) entry.getKey();
                        num = null;
                    }
                    ArrayList arrayList4 = new ArrayList();
                    for (lc0 lc0Var3 : (List) entry.getValue()) {
                        ka4 ka4Var = lc0Var3.c;
                        byte[] bArr3 = bArr2;
                        byte[] bArr4 = lc0Var3.j;
                        ra4 ra4Var2 = ka4Var.a;
                        byte[] bArr5 = ka4Var.b;
                        long j3 = j2;
                        if (ra4Var2.equals(new ra4("proto"))) {
                            vc0Var = new vc0();
                            vc0Var.f = bArr5;
                        } else if (ra4Var2.equals(new ra4("json"))) {
                            String str5 = new String(bArr5, Charset.forName("UTF-8"));
                            vc0 vc0Var3 = new vc0();
                            vc0Var3.g = str5;
                            vc0Var = vc0Var3;
                        } else {
                            String c = dhf.c("CctTransportBackend");
                            if (Log.isLoggable(c, 5)) {
                                Log.w(c, "Received event of unsupported encoding " + ra4Var2 + ". Skipping...");
                            }
                            bArr2 = bArr3;
                            j2 = j3;
                        }
                        vc0Var.a = Long.valueOf(lc0Var3.d);
                        vc0Var.b = Long.valueOf(lc0Var3.e);
                        String str6 = (String) lc0Var3.f.get("tz-offset");
                        vc0Var.c = Long.valueOf(str6 == null ? 0L : Long.valueOf(str6).longValue());
                        vc0Var.h = new zc0((kz7) kz7.a.get(lc0Var3.b("net-type")), (jz7) jz7.a.get(lc0Var3.b("mobile-subtype")));
                        Integer num2 = lc0Var3.b;
                        if (num2 != null) {
                            vc0Var.d = num2;
                        }
                        Integer num3 = lc0Var3.g;
                        if (num3 != null) {
                            pc0 pc0Var = new pc0(new oc0(num3));
                            tu2 tu2Var = tu2.a;
                            vc0Var.e = new ua0(pc0Var);
                        }
                        byte[] bArr6 = lc0Var3.i;
                        if (bArr6 == null) {
                            if (bArr4 != null) {
                                bArr6 = null;
                            }
                            str3 = ((Long) vc0Var.a) != null ? " eventTimeMs" : "";
                            if (((Long) vc0Var.b) == null) {
                                str3 = str3.concat(" eventUptimeMs");
                            }
                            if (((Long) vc0Var.c) == null) {
                                str3 = str3.concat(" timezoneOffsetSeconds");
                            }
                            if (str3.isEmpty()) {
                                w5c.h("Missing required properties:".concat(str3));
                                return;
                            } else {
                                arrayList4.add(new wc0(((Long) vc0Var.a).longValue(), (Integer) vc0Var.d, (ua0) vc0Var.e, ((Long) vc0Var.b).longValue(), (byte[]) vc0Var.f, (String) vc0Var.g, ((Long) vc0Var.c).longValue(), (zc0) vc0Var.h, (nc0) vc0Var.i));
                                bArr2 = bArr3;
                                j2 = j3;
                            }
                        }
                        vc0Var.i = new nc0(bArr6, bArr4 != null ? bArr4 : null);
                        if (((Long) vc0Var.a) != null) {
                        }
                        if (((Long) vc0Var.b) == null) {
                        }
                        if (((Long) vc0Var.c) == null) {
                        }
                        if (str3.isEmpty()) {
                        }
                    }
                    arrayList3.add(new xc0(u, u2, ta0Var, num, str2, arrayList4));
                }
                bArr = bArr2;
                j = j2;
                sa0 sa0Var = new sa0(arrayList3);
                URL url = xg1Var.d;
                if (bArr != null) {
                    try {
                        t81 a2 = t81.a(bArr);
                        String str7 = a2.b;
                        if (str7 == null) {
                            str7 = null;
                        }
                        String str8 = a2.a;
                        if (str8 != null) {
                            url = xg1.b(str8);
                        }
                        str = str7;
                    } catch (IllegalArgumentException unused3) {
                        ra0Var = new ra0(3, -1L);
                    }
                } else {
                    str = null;
                }
                try {
                    bb7 bb7Var = new bb7(url, sa0Var, str, false, (byte) 18);
                    af1 af1Var = new af1((Object) xg1Var, (byte) 2);
                    int i4 = 5;
                    bb7 bb7Var2 = bb7Var;
                    do {
                        f = af1Var.f(bb7Var2);
                        URL url2 = (URL) f.c;
                        if (url2 != null) {
                            dhf.a(url2, "CctTransportBackend", "Following redirect to: %s");
                            bb7Var2 = new bb7(url2, (sa0) bb7Var2.c, (String) bb7Var2.d, false, (byte) 18);
                        } else {
                            bb7Var2 = null;
                        }
                        if (bb7Var2 == null) {
                            break;
                        } else {
                            i4--;
                        }
                    } while (i4 >= 1);
                    int i5 = f.a;
                    if (i5 == 200) {
                        ra0Var2 = new ra0(1, f.b);
                    } else {
                        ra0Var = (i5 >= 500 || i5 == 404) ? new ra0(2, -1L) : i5 == 400 ? new ra0(4, -1L) : new ra0(3, -1L);
                        ra0Var2 = ra0Var;
                    }
                } catch (IOException e) {
                    dhf.b("CctTransportBackend", "Could not make request to the backend", e);
                    i2 = 2;
                    ra0Var2 = new ra0(2, -1L);
                }
            }
            i2 = 2;
            int i6 = ra0Var2.a;
            if (i6 == i2) {
                daaVar.i(new vq1((Object) this, (Object) iterable, (Object) nd0Var, j, (byte) 10));
                ((b73) this.d).A(nd0Var, i + 1, true);
                return;
            }
            vc0Var2 = this;
            nd0Var2 = nd0Var;
            j2 = j;
            daaVar.i(new l9a((Object) vc0Var2, (Object) iterable, (byte) 25));
            if (i6 == 1) {
                j2 = Math.max(j2, ra0Var2.b);
                if (bArr != null) {
                    daaVar.i(new jzb((Object) vc0Var2, (byte) 17));
                }
            } else if (i6 == 4) {
                HashMap hashMap2 = new HashMap();
                Iterator it2 = iterable.iterator();
                while (it2.hasNext()) {
                    String str9 = ((ad0) it2.next()).c.a;
                    if (hashMap2.containsKey(str9)) {
                        hashMap2.put(str9, Integer.valueOf(((Integer) hashMap2.get(str9)).intValue() + 1));
                    } else {
                        hashMap2.put(str9, 1);
                    }
                }
                daaVar.i(new l9a((Object) vc0Var2, (Object) hashMap2, (byte) 26));
            }
            bArr2 = bArr;
        }
    }
}
