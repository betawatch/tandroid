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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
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
        ug1 f;
        String str2;
        Integer num;
        vc0 vc0Var;
        String str3;
        final vc0 vc0Var2 = this;
        final nd0 nd0Var2 = nd0Var;
        byte[] bArr2 = nd0Var2.b;
        d9a d9aVar = (d9a) vc0Var2.f;
        bpc a = ((dt7) vc0Var2.b).a(nd0Var2.a);
        long j2 = 0;
        while (true) {
            final byte b = 0;
            if (!((Boolean) d9aVar.i(new vzb(vc0Var2) { // from class: puc
                public final /* synthetic */ vc0 b;

                {
                    this.b = vc0Var2;
                }

                @Override // vzb
                public final Object n() {
                    Boolean bool;
                    byte b2 = b;
                    nd0 nd0Var3 = nd0Var2;
                    vc0 vc0Var3 = this.b;
                    switch (b2) {
                        case 0:
                            d9a d9aVar2 = (d9a) vc0Var3.c;
                            SQLiteDatabase a2 = d9aVar2.a();
                            a2.beginTransaction();
                            try {
                                Long b3 = d9a.b(a2, nd0Var3);
                                if (b3 == null) {
                                    bool = Boolean.FALSE;
                                } else {
                                    Cursor rawQuery = d9aVar2.a().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{b3.toString()});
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
                            d9a d9aVar3 = (d9a) vc0Var3.c;
                            d9aVar3.getClass();
                            return (Iterable) d9aVar3.d(new l8a(d9aVar3, nd0Var3, (byte) 2));
                    }
                }
            })).booleanValue()) {
                d9aVar.i(new lv0((Object) vc0Var2, (Object) nd0Var2, j2, (byte) 11));
                return;
            }
            final byte b2 = 1;
            Iterable iterable = (Iterable) d9aVar.i(new vzb(vc0Var2) { // from class: puc
                public final /* synthetic */ vc0 b;

                {
                    this.b = vc0Var2;
                }

                @Override // vzb
                public final Object n() {
                    Boolean bool;
                    byte b22 = b2;
                    nd0 nd0Var3 = nd0Var2;
                    vc0 vc0Var3 = this.b;
                    switch (b22) {
                        case 0:
                            d9a d9aVar2 = (d9a) vc0Var3.c;
                            SQLiteDatabase a2 = d9aVar2.a();
                            a2.beginTransaction();
                            try {
                                Long b3 = d9a.b(a2, nd0Var3);
                                if (b3 == null) {
                                    bool = Boolean.FALSE;
                                } else {
                                    Cursor rawQuery = d9aVar2.a().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{b3.toString()});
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
                            d9a d9aVar3 = (d9a) vc0Var3.c;
                            d9aVar3.getClass();
                            return (Iterable) d9aVar3.d(new l8a(d9aVar3, nd0Var3, (byte) 2));
                    }
                }
            });
            if (!iterable.iterator().hasNext()) {
                return;
            }
            if (a == null) {
                wff.a(nd0Var2, "Uploader", "Unknown backend for %s, deleting event batch for it...");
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
                    d9a d9aVar2 = (d9a) vc0Var2.i;
                    Objects.requireNonNull(d9aVar2);
                    wn2 wn2Var = (wn2) d9aVar.i(new ouc(d9aVar2, b));
                    kc0 kc0Var = new kc0();
                    kc0Var.h = new HashMap();
                    kc0Var.f = Long.valueOf(((do2) vc0Var2.g).u());
                    kc0Var.g = Long.valueOf(((do2) vc0Var2.h).u());
                    kc0Var.a = "GDT_CLIENT_METRICS";
                    pa4 pa4Var = new pa4("proto");
                    wn2Var.getClass();
                    kd9 kd9Var = cd9.a;
                    kd9Var.getClass();
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        kd9Var.a(wn2Var, byteArrayOutputStream);
                    } catch (IOException unused) {
                    }
                    kc0Var.e = new ia4(pa4Var, byteArrayOutputStream.toByteArray());
                    arrayList.add(((vg1) a).a(kc0Var.b()));
                }
                vg1 vg1Var = (vg1) a;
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
                    if9 if9Var = if9.a;
                    long u = vg1Var.f.u();
                    long u2 = vg1Var.e.u();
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
                        ia4 ia4Var = lc0Var3.c;
                        byte[] bArr3 = bArr2;
                        byte[] bArr4 = lc0Var3.j;
                        pa4 pa4Var2 = ia4Var.a;
                        byte[] bArr5 = ia4Var.b;
                        long j3 = j2;
                        if (pa4Var2.equals(new pa4("proto"))) {
                            vc0Var = new vc0();
                            vc0Var.f = bArr5;
                        } else if (pa4Var2.equals(new pa4("json"))) {
                            String str5 = new String(bArr5, Charset.forName("UTF-8"));
                            vc0 vc0Var3 = new vc0();
                            vc0Var3.g = str5;
                            vc0Var = vc0Var3;
                        } else {
                            String c = wff.c("CctTransportBackend");
                            if (Log.isLoggable(c, 5)) {
                                Log.w(c, "Received event of unsupported encoding " + pa4Var2 + ". Skipping...");
                            }
                            bArr2 = bArr3;
                            j2 = j3;
                        }
                        vc0Var.a = Long.valueOf(lc0Var3.d);
                        vc0Var.b = Long.valueOf(lc0Var3.e);
                        String str6 = (String) lc0Var3.f.get("tz-offset");
                        vc0Var.c = Long.valueOf(str6 == null ? 0L : Long.valueOf(str6).longValue());
                        vc0Var.h = new zc0((wy7) wy7.a.get(lc0Var3.b("net-type")), (vy7) vy7.a.get(lc0Var3.b("mobile-subtype")));
                        Integer num2 = lc0Var3.b;
                        if (num2 != null) {
                            vc0Var.d = num2;
                        }
                        Integer num3 = lc0Var3.g;
                        if (num3 != null) {
                            pc0 pc0Var = new pc0(new oc0(num3));
                            ru2 ru2Var = ru2.a;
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
                                qac.g("Missing required properties:".concat(str3));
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
                URL url = vg1Var.d;
                if (bArr != null) {
                    try {
                        r81 a2 = r81.a(bArr);
                        String str7 = a2.b;
                        if (str7 == null) {
                            str7 = null;
                        }
                        String str8 = a2.a;
                        if (str8 != null) {
                            url = vg1.b(str8);
                        }
                        str = str7;
                    } catch (IllegalArgumentException unused3) {
                        ra0Var = new ra0(3, -1L);
                    }
                } else {
                    str = null;
                }
                try {
                    ma7 ma7Var = new ma7(url, sa0Var, str, false, (byte) 18);
                    ye1 ye1Var = new ye1((Object) vg1Var, (byte) 2);
                    int i4 = 5;
                    ma7 ma7Var2 = ma7Var;
                    do {
                        f = ye1Var.f(ma7Var2);
                        URL url2 = (URL) f.c;
                        if (url2 != null) {
                            wff.a(url2, "CctTransportBackend", "Following redirect to: %s");
                            ma7Var2 = new ma7(url2, (sa0) ma7Var2.c, (String) ma7Var2.d, false, (byte) 18);
                        } else {
                            ma7Var2 = null;
                        }
                        if (ma7Var2 == null) {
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
                    wff.b("CctTransportBackend", "Could not make request to the backend", e);
                    i2 = 2;
                    ra0Var2 = new ra0(2, -1L);
                }
            }
            i2 = 2;
            int i6 = ra0Var2.a;
            if (i6 == i2) {
                d9aVar.i(new tq1((Object) this, (Object) iterable, (Object) nd0Var, j, (byte) 10));
                ((z63) this.d).A(nd0Var, i + 1, true);
                return;
            }
            vc0Var2 = this;
            nd0Var2 = nd0Var;
            j2 = j;
            d9aVar.i(new l8a((Object) vc0Var2, (Object) iterable, (byte) 25));
            if (i6 == 1) {
                j2 = Math.max(j2, ra0Var2.b);
                if (bArr != null) {
                    d9aVar.i(new p0c((Object) vc0Var2, (byte) 16));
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
                d9aVar.i(new l8a((Object) vc0Var2, (Object) hashMap2, (byte) 26));
            }
            bArr2 = bArr;
        }
    }
}
