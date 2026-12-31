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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class yb0 {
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
    public final void a(qc0 qc0Var, int i) {
        byte[] bArr;
        long j;
        u90 u90Var;
        String str;
        u90 u90Var2;
        int i2;
        te1 e;
        String str2;
        Integer num;
        yb0 yb0Var;
        String str3;
        final yb0 yb0Var2 = this;
        final qc0 qc0Var2 = qc0Var;
        byte[] bArr2 = qc0Var2.b;
        cw9 cw9Var = (cw9) yb0Var2.f;
        kcf a = ((jj7) yb0Var2.b).a(qc0Var2.a);
        long j2 = 0;
        while (true) {
            final byte b = 0;
            if (!((Boolean) cw9Var.i(new ujb(yb0Var2) { // from class: phf
                public final /* synthetic */ yb0 b;

                {
                    this.b = yb0Var2;
                }

                @Override // ujb
                public final Object l() {
                    Boolean bool;
                    byte b2 = b;
                    qc0 qc0Var3 = qc0Var2;
                    yb0 yb0Var3 = this.b;
                    switch (b2) {
                        case 0:
                            cw9 cw9Var2 = (cw9) yb0Var3.c;
                            SQLiteDatabase a2 = cw9Var2.a();
                            a2.beginTransaction();
                            try {
                                Long b3 = cw9.b(a2, qc0Var3);
                                if (b3 == null) {
                                    bool = Boolean.FALSE;
                                } else {
                                    Cursor rawQuery = cw9Var2.a().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{b3.toString()});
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
                            cw9 cw9Var3 = (cw9) yb0Var3.c;
                            cw9Var3.getClass();
                            return (Iterable) cw9Var3.d(new zs9(cw9Var3, qc0Var3, (byte) 3));
                    }
                }
            })).booleanValue()) {
                cw9Var.i(new wt0((Object) yb0Var2, (Object) qc0Var2, j2, (byte) 11));
                return;
            }
            final byte b2 = 1;
            Iterable iterable = (Iterable) cw9Var.i(new ujb(yb0Var2) { // from class: phf
                public final /* synthetic */ yb0 b;

                {
                    this.b = yb0Var2;
                }

                @Override // ujb
                public final Object l() {
                    Boolean bool;
                    byte b22 = b2;
                    qc0 qc0Var3 = qc0Var2;
                    yb0 yb0Var3 = this.b;
                    switch (b22) {
                        case 0:
                            cw9 cw9Var2 = (cw9) yb0Var3.c;
                            SQLiteDatabase a2 = cw9Var2.a();
                            a2.beginTransaction();
                            try {
                                Long b3 = cw9.b(a2, qc0Var3);
                                if (b3 == null) {
                                    bool = Boolean.FALSE;
                                } else {
                                    Cursor rawQuery = cw9Var2.a().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{b3.toString()});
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
                            cw9 cw9Var3 = (cw9) yb0Var3.c;
                            cw9Var3.getClass();
                            return (Iterable) cw9Var3.d(new zs9(cw9Var3, qc0Var3, (byte) 3));
                    }
                }
            });
            if (!iterable.iterator().hasNext()) {
                return;
            }
            if (a == null) {
                b3i.a(qc0Var2, "Uploader", "Unknown backend for %s, deleting event batch for it...");
                u90Var2 = new u90(3, -1L);
                bArr = bArr2;
                j = j2;
            } else {
                ArrayList arrayList = new ArrayList();
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList.add(((dc0) it.next()).c);
                }
                if (bArr2 != null) {
                    cw9 cw9Var2 = (cw9) yb0Var2.i;
                    Objects.requireNonNull(cw9Var2);
                    pj2 pj2Var = (pj2) cw9Var.i(new ohf(cw9Var2, b));
                    nb0 nb0Var = new nb0();
                    nb0Var.h = new HashMap();
                    nb0Var.f = Long.valueOf(((wj2) yb0Var2.g).a());
                    nb0Var.g = Long.valueOf(((wj2) yb0Var2.h).a());
                    nb0Var.a = "GDT_CLIENT_METRICS";
                    y44 y44Var = new y44("proto");
                    pj2Var.getClass();
                    t19 t19Var = m19.a;
                    t19Var.getClass();
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        t19Var.b(pj2Var, byteArrayOutputStream);
                    } catch (IOException unused) {
                    }
                    nb0Var.e = new r44(y44Var, byteArrayOutputStream.toByteArray());
                    arrayList.add(((ue1) a).a(nb0Var.b()));
                }
                ue1 ue1Var = (ue1) a;
                HashMap hashMap = new HashMap();
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList.get(i3);
                    i3++;
                    ob0 ob0Var = (ob0) obj;
                    String str4 = ob0Var.a;
                    if (hashMap.containsKey(str4)) {
                        ((List) hashMap.get(str4)).add(ob0Var);
                    } else {
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(ob0Var);
                        hashMap.put(str4, arrayList2);
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                for (Map.Entry entry : hashMap.entrySet()) {
                    ob0 ob0Var2 = (ob0) ((List) entry.getValue()).get(0);
                    o39 o39Var = o39.a;
                    long a2 = ue1Var.f.a();
                    long a3 = ue1Var.e.a();
                    w90 w90Var = new w90(new t90(Integer.valueOf(ob0Var2.b("sdk-version")), ob0Var2.a("model"), ob0Var2.a("hardware"), ob0Var2.a("device"), ob0Var2.a("product"), ob0Var2.a("os-uild"), ob0Var2.a("manufacturer"), ob0Var2.a("fingerprint"), ob0Var2.a("locale"), ob0Var2.a("country"), ob0Var2.a("mcc_mnc"), ob0Var2.a("application_build")));
                    try {
                        num = Integer.valueOf(Integer.parseInt((String) entry.getKey()));
                        str2 = null;
                    } catch (NumberFormatException unused2) {
                        str2 = (String) entry.getKey();
                        num = null;
                    }
                    ArrayList arrayList4 = new ArrayList();
                    for (ob0 ob0Var3 : (List) entry.getValue()) {
                        r44 r44Var = ob0Var3.c;
                        byte[] bArr3 = bArr2;
                        byte[] bArr4 = ob0Var3.j;
                        y44 y44Var2 = r44Var.a;
                        byte[] bArr5 = r44Var.b;
                        long j3 = j2;
                        if (y44Var2.equals(new y44("proto"))) {
                            yb0Var = new yb0();
                            yb0Var.f = bArr5;
                        } else if (y44Var2.equals(new y44("json"))) {
                            String str5 = new String(bArr5, Charset.forName("UTF-8"));
                            yb0 yb0Var3 = new yb0();
                            yb0Var3.g = str5;
                            yb0Var = yb0Var3;
                        } else {
                            String c = b3i.c("CctTransportBackend");
                            if (Log.isLoggable(c, 5)) {
                                Log.w(c, "Received event of unsupported encoding " + y44Var2 + ". Skipping...");
                            }
                            bArr2 = bArr3;
                            j2 = j3;
                        }
                        yb0Var.a = Long.valueOf(ob0Var3.d);
                        yb0Var.b = Long.valueOf(ob0Var3.e);
                        String str6 = (String) ob0Var3.f.get("tz-offset");
                        yb0Var.c = Long.valueOf(str6 == null ? 0L : Long.valueOf(str6).longValue());
                        yb0Var.h = new cc0((ap7) ap7.a.get(ob0Var3.b("net-type")), (zo7) zo7.a.get(ob0Var3.b("mobile-subtype")));
                        Integer num2 = ob0Var3.b;
                        if (num2 != null) {
                            yb0Var.d = num2;
                        }
                        Integer num3 = ob0Var3.g;
                        if (num3 != null) {
                            sb0 sb0Var = new sb0(new rb0(num3));
                            hq2 hq2Var = hq2.a;
                            yb0Var.e = new x90(sb0Var);
                        }
                        byte[] bArr6 = ob0Var3.i;
                        if (bArr6 == null) {
                            if (bArr4 != null) {
                                bArr6 = null;
                            }
                            str3 = ((Long) yb0Var.a) != null ? " eventTimeMs" : "";
                            if (((Long) yb0Var.b) == null) {
                                str3 = str3.concat(" eventUptimeMs");
                            }
                            if (((Long) yb0Var.c) == null) {
                                str3 = str3.concat(" timezoneOffsetSeconds");
                            }
                            if (str3.isEmpty()) {
                                une.b("Missing required properties:".concat(str3));
                                return;
                            } else {
                                arrayList4.add(new zb0(((Long) yb0Var.a).longValue(), (Integer) yb0Var.d, (x90) yb0Var.e, ((Long) yb0Var.b).longValue(), (byte[]) yb0Var.f, (String) yb0Var.g, ((Long) yb0Var.c).longValue(), (cc0) yb0Var.h, (qb0) yb0Var.i));
                                bArr2 = bArr3;
                                j2 = j3;
                            }
                        }
                        yb0Var.i = new qb0(bArr6, bArr4 != null ? bArr4 : null);
                        if (((Long) yb0Var.a) != null) {
                        }
                        if (((Long) yb0Var.b) == null) {
                        }
                        if (((Long) yb0Var.c) == null) {
                        }
                        if (str3.isEmpty()) {
                        }
                    }
                    arrayList3.add(new ac0(a2, a3, w90Var, num, str2, arrayList4));
                }
                bArr = bArr2;
                j = j2;
                v90 v90Var = new v90(arrayList3);
                URL url = ue1Var.d;
                if (bArr != null) {
                    try {
                        y61 a4 = y61.a(bArr);
                        String str7 = a4.b;
                        if (str7 == null) {
                            str7 = null;
                        }
                        String str8 = a4.a;
                        if (str8 != null) {
                            url = ue1.b(str8);
                        }
                        str = str7;
                    } catch (IllegalArgumentException unused3) {
                        u90Var = new u90(3, -1L);
                    }
                } else {
                    str = null;
                }
                try {
                    f17 f17Var = new f17(url, v90Var, str, false, (byte) 20);
                    xc1 xc1Var = new xc1((Object) ue1Var, (byte) 2);
                    int i4 = 5;
                    f17 f17Var2 = f17Var;
                    do {
                        e = xc1Var.e(f17Var2);
                        URL url2 = (URL) e.c;
                        if (url2 != null) {
                            b3i.a(url2, "CctTransportBackend", "Following redirect to: %s");
                            f17Var2 = new f17(url2, (v90) f17Var2.c, (String) f17Var2.d, false, (byte) 20);
                        } else {
                            f17Var2 = null;
                        }
                        if (f17Var2 == null) {
                            break;
                        } else {
                            i4--;
                        }
                    } while (i4 >= 1);
                    int i5 = e.a;
                    if (i5 == 200) {
                        u90Var2 = new u90(1, e.b);
                    } else {
                        u90Var = (i5 >= 500 || i5 == 404) ? new u90(2, -1L) : i5 == 400 ? new u90(4, -1L) : new u90(3, -1L);
                        u90Var2 = u90Var;
                    }
                } catch (IOException e2) {
                    b3i.b("CctTransportBackend", "Could not make request to the backend", e2);
                    i2 = 2;
                    u90Var2 = new u90(2, -1L);
                }
            }
            i2 = 2;
            int i6 = u90Var2.a;
            if (i6 == i2) {
                cw9Var.i(new bo1((Object) this, (Object) iterable, (Object) qc0Var, j, (byte) 10));
                ((oh2) this.d).K(qc0Var, i + 1, true);
                return;
            }
            yb0Var2 = this;
            qc0Var2 = qc0Var;
            j2 = j;
            cw9Var.i(new zs9((Object) yb0Var2, (Object) iterable, (byte) 26));
            if (i6 == 1) {
                j2 = Math.max(j2, u90Var2.b);
                if (bArr != null) {
                    cw9Var.i(new i9b((Object) yb0Var2, (byte) 22));
                }
            } else if (i6 == 4) {
                HashMap hashMap2 = new HashMap();
                Iterator it2 = iterable.iterator();
                while (it2.hasNext()) {
                    String str9 = ((dc0) it2.next()).c.a;
                    if (hashMap2.containsKey(str9)) {
                        hashMap2.put(str9, Integer.valueOf(((Integer) hashMap2.get(str9)).intValue() + 1));
                    } else {
                        hashMap2.put(str9, 1);
                    }
                }
                cw9Var.i(new zs9((Object) yb0Var2, (Object) hashMap2, (byte) 27));
            }
            bArr2 = bArr;
        }
    }
}
