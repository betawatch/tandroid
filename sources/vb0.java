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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class vb0 {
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
    public final void a(nc0 nc0Var, int i) {
        byte[] bArr;
        long j;
        r90 r90Var;
        String str;
        r90 r90Var2;
        int i2;
        xf1 f;
        String str2;
        Integer num;
        vb0 vb0Var;
        String str3;
        final vb0 vb0Var2 = this;
        final nc0 nc0Var2 = nc0Var;
        byte[] bArr2 = nc0Var2.b;
        p8a p8aVar = (p8a) vb0Var2.f;
        eoc a = ((fs7) vb0Var2.b).a(nc0Var2.a);
        long j2 = 0;
        while (true) {
            final byte b = 0;
            if (!((Boolean) p8aVar.h(new azb(vb0Var2) { // from class: qtc
                public final /* synthetic */ vb0 b;

                {
                    this.b = vb0Var2;
                }

                @Override // azb
                public final Object i() {
                    Boolean bool;
                    byte b2 = b;
                    nc0 nc0Var3 = nc0Var2;
                    vb0 vb0Var3 = this.b;
                    switch (b2) {
                        case 0:
                            p8a p8aVar2 = (p8a) vb0Var3.c;
                            SQLiteDatabase a2 = p8aVar2.a();
                            a2.beginTransaction();
                            try {
                                Long b3 = p8a.b(a2, nc0Var3);
                                if (b3 == null) {
                                    bool = Boolean.FALSE;
                                } else {
                                    Cursor rawQuery = p8aVar2.a().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{b3.toString()});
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
                            p8a p8aVar3 = (p8a) vb0Var3.c;
                            p8aVar3.getClass();
                            return (Iterable) p8aVar3.c(new g8a(p8aVar3, nc0Var3, (byte) 1));
                    }
                }
            })).booleanValue()) {
                p8aVar.h(new mu0((Object) vb0Var2, (Object) nc0Var2, j2, (byte) 11));
                return;
            }
            final byte b2 = 1;
            Iterable iterable = (Iterable) p8aVar.h(new azb(vb0Var2) { // from class: qtc
                public final /* synthetic */ vb0 b;

                {
                    this.b = vb0Var2;
                }

                @Override // azb
                public final Object i() {
                    Boolean bool;
                    byte b22 = b2;
                    nc0 nc0Var3 = nc0Var2;
                    vb0 vb0Var3 = this.b;
                    switch (b22) {
                        case 0:
                            p8a p8aVar2 = (p8a) vb0Var3.c;
                            SQLiteDatabase a2 = p8aVar2.a();
                            a2.beginTransaction();
                            try {
                                Long b3 = p8a.b(a2, nc0Var3);
                                if (b3 == null) {
                                    bool = Boolean.FALSE;
                                } else {
                                    Cursor rawQuery = p8aVar2.a().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{b3.toString()});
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
                            p8a p8aVar3 = (p8a) vb0Var3.c;
                            p8aVar3.getClass();
                            return (Iterable) p8aVar3.c(new g8a(p8aVar3, nc0Var3, (byte) 1));
                    }
                }
            });
            if (!iterable.iterator().hasNext()) {
                return;
            }
            if (a == null) {
                qef.a(nc0Var2, "Uploader", "Unknown backend for %s, deleting event batch for it...");
                r90Var2 = new r90(3, -1L);
                bArr = bArr2;
                j = j2;
            } else {
                ArrayList arrayList = new ArrayList();
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList.add(((ac0) it.next()).c);
                }
                if (bArr2 != null) {
                    p8a p8aVar2 = (p8a) vb0Var2.i;
                    Objects.requireNonNull(p8aVar2);
                    vm2 vm2Var = (vm2) p8aVar.h(new ptc(p8aVar2, b));
                    kb0 kb0Var = new kb0();
                    kb0Var.h = new HashMap();
                    kb0Var.f = Long.valueOf(((cn2) vb0Var2.g).u());
                    kb0Var.g = Long.valueOf(((cn2) vb0Var2.h).u());
                    kb0Var.a = "GDT_CLIENT_METRICS";
                    k94 k94Var = new k94("proto");
                    vm2Var.getClass();
                    rc9 rc9Var = kc9.a;
                    rc9Var.getClass();
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        rc9Var.b(vm2Var, byteArrayOutputStream);
                    } catch (IOException unused) {
                    }
                    kb0Var.e = new d94(k94Var, byteArrayOutputStream.toByteArray());
                    arrayList.add(((yf1) a).a(kb0Var.b()));
                }
                yf1 yf1Var = (yf1) a;
                HashMap hashMap = new HashMap();
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList.get(i3);
                    i3++;
                    lb0 lb0Var = (lb0) obj;
                    String str4 = lb0Var.a;
                    if (hashMap.containsKey(str4)) {
                        ((List) hashMap.get(str4)).add(lb0Var);
                    } else {
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(lb0Var);
                        hashMap.put(str4, arrayList2);
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                for (Map.Entry entry : hashMap.entrySet()) {
                    lb0 lb0Var2 = (lb0) ((List) entry.getValue()).get(0);
                    pe9 pe9Var = pe9.a;
                    long u = yf1Var.f.u();
                    long u2 = yf1Var.e.u();
                    t90 t90Var = new t90(new q90(Integer.valueOf(lb0Var2.b("sdk-version")), lb0Var2.a("model"), lb0Var2.a("hardware"), lb0Var2.a("device"), lb0Var2.a("product"), lb0Var2.a("os-uild"), lb0Var2.a("manufacturer"), lb0Var2.a("fingerprint"), lb0Var2.a("locale"), lb0Var2.a("country"), lb0Var2.a("mcc_mnc"), lb0Var2.a("application_build")));
                    try {
                        num = Integer.valueOf(Integer.parseInt((String) entry.getKey()));
                        str2 = null;
                    } catch (NumberFormatException unused2) {
                        str2 = (String) entry.getKey();
                        num = null;
                    }
                    ArrayList arrayList4 = new ArrayList();
                    for (lb0 lb0Var3 : (List) entry.getValue()) {
                        d94 d94Var = lb0Var3.c;
                        byte[] bArr3 = bArr2;
                        byte[] bArr4 = lb0Var3.j;
                        k94 k94Var2 = d94Var.a;
                        byte[] bArr5 = d94Var.b;
                        long j3 = j2;
                        if (k94Var2.equals(new k94("proto"))) {
                            vb0Var = new vb0();
                            vb0Var.f = bArr5;
                        } else if (k94Var2.equals(new k94("json"))) {
                            String str5 = new String(bArr5, Charset.forName("UTF-8"));
                            vb0 vb0Var3 = new vb0();
                            vb0Var3.g = str5;
                            vb0Var = vb0Var3;
                        } else {
                            String c = qef.c("CctTransportBackend");
                            if (Log.isLoggable(c, 5)) {
                                Log.w(c, "Received event of unsupported encoding " + k94Var2 + ". Skipping...");
                            }
                            bArr2 = bArr3;
                            j2 = j3;
                        }
                        vb0Var.a = Long.valueOf(lb0Var3.d);
                        vb0Var.b = Long.valueOf(lb0Var3.e);
                        String str6 = (String) lb0Var3.f.get("tz-offset");
                        vb0Var.c = Long.valueOf(str6 == null ? 0L : Long.valueOf(str6).longValue());
                        vb0Var.h = new zb0((zx7) zx7.a.get(lb0Var3.b("net-type")), (yx7) yx7.a.get(lb0Var3.b("mobile-subtype")));
                        Integer num2 = lb0Var3.b;
                        if (num2 != null) {
                            vb0Var.d = num2;
                        }
                        Integer num3 = lb0Var3.g;
                        if (num3 != null) {
                            pb0 pb0Var = new pb0(new ob0(num3));
                            qt2 qt2Var = qt2.a;
                            vb0Var.e = new u90(pb0Var);
                        }
                        byte[] bArr6 = lb0Var3.i;
                        if (bArr6 == null) {
                            if (bArr4 != null) {
                                bArr6 = null;
                            }
                            str3 = ((Long) vb0Var.a) != null ? " eventTimeMs" : "";
                            if (((Long) vb0Var.b) == null) {
                                str3 = str3.concat(" eventUptimeMs");
                            }
                            if (((Long) vb0Var.c) == null) {
                                str3 = str3.concat(" timezoneOffsetSeconds");
                            }
                            if (str3.isEmpty()) {
                                wzb.b("Missing required properties:".concat(str3));
                                return;
                            } else {
                                arrayList4.add(new wb0(((Long) vb0Var.a).longValue(), (Integer) vb0Var.d, (u90) vb0Var.e, ((Long) vb0Var.b).longValue(), (byte[]) vb0Var.f, (String) vb0Var.g, ((Long) vb0Var.c).longValue(), (zb0) vb0Var.h, (nb0) vb0Var.i));
                                bArr2 = bArr3;
                                j2 = j3;
                            }
                        }
                        vb0Var.i = new nb0(bArr6, bArr4 != null ? bArr4 : null);
                        if (((Long) vb0Var.a) != null) {
                        }
                        if (((Long) vb0Var.b) == null) {
                        }
                        if (((Long) vb0Var.c) == null) {
                        }
                        if (str3.isEmpty()) {
                        }
                    }
                    arrayList3.add(new xb0(u, u2, t90Var, num, str2, arrayList4));
                }
                bArr = bArr2;
                j = j2;
                s90 s90Var = new s90(arrayList3);
                URL url = yf1Var.d;
                if (bArr != null) {
                    try {
                        t71 a2 = t71.a(bArr);
                        String str7 = a2.b;
                        if (str7 == null) {
                            str7 = null;
                        }
                        String str8 = a2.a;
                        if (str8 != null) {
                            url = yf1.b(str8);
                        }
                        str = str7;
                    } catch (IllegalArgumentException unused3) {
                        r90Var = new r90(3, -1L);
                    }
                } else {
                    str = null;
                }
                try {
                    p97 p97Var = new p97(url, s90Var, str, false, (byte) 18);
                    wf1 wf1Var = new wf1((Object) yf1Var, (byte) 0);
                    int i4 = 5;
                    p97 p97Var2 = p97Var;
                    do {
                        f = wf1Var.f(p97Var2);
                        URL url2 = (URL) f.c;
                        if (url2 != null) {
                            qef.a(url2, "CctTransportBackend", "Following redirect to: %s");
                            p97Var2 = new p97(url2, (s90) p97Var2.c, (String) p97Var2.d, false, (byte) 18);
                        } else {
                            p97Var2 = null;
                        }
                        if (p97Var2 == null) {
                            break;
                        } else {
                            i4--;
                        }
                    } while (i4 >= 1);
                    int i5 = f.a;
                    if (i5 == 200) {
                        r90Var2 = new r90(1, f.b);
                    } else {
                        r90Var = (i5 >= 500 || i5 == 404) ? new r90(2, -1L) : i5 == 400 ? new r90(4, -1L) : new r90(3, -1L);
                        r90Var2 = r90Var;
                    }
                } catch (IOException e) {
                    qef.b("CctTransportBackend", "Could not make request to the backend", e);
                    i2 = 2;
                    r90Var2 = new r90(2, -1L);
                }
            }
            i2 = 2;
            int i6 = r90Var2.a;
            if (i6 == i2) {
                p8aVar.h(new yp1((Object) this, (Object) iterable, (Object) nc0Var, j, (byte) 10));
                ((re3) this.d).C(nc0Var, i + 1, true);
                return;
            }
            vb0Var2 = this;
            nc0Var2 = nc0Var;
            j2 = j;
            p8aVar.h(new g8a((Object) vb0Var2, (Object) iterable, (byte) 25));
            if (i6 == 1) {
                j2 = Math.max(j2, r90Var2.b);
                if (bArr != null) {
                    p8aVar.h(new t6c((Object) vb0Var2, (byte) 12));
                }
            } else if (i6 == 4) {
                HashMap hashMap2 = new HashMap();
                Iterator it2 = iterable.iterator();
                while (it2.hasNext()) {
                    String str9 = ((ac0) it2.next()).c.a;
                    if (hashMap2.containsKey(str9)) {
                        hashMap2.put(str9, Integer.valueOf(((Integer) hashMap2.get(str9)).intValue() + 1));
                    } else {
                        hashMap2.put(str9, 1);
                    }
                }
                p8aVar.h(new g8a((Object) vb0Var2, (Object) hashMap2, (byte) 26));
            }
            bArr2 = bArr;
        }
    }
}
