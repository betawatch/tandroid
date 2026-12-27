// default package

import android.net.Uri;
import android.os.Bundle;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class x57 {
    public static final x57 g = new k57().a();
    public static final String h = "0";
    public static final String i = "1";
    public static final String j = "2";
    public static final String k = "3";
    public static final String l = "4";
    public static final String m = "5";
    public final String a;
    public final s57 b;
    public final r57 c;
    public final f67 d;
    public final n57 e;
    public final t57 f;

    public x57(String str, n57 n57Var, s57 s57Var, r57 r57Var, f67 f67Var, t57 t57Var) {
        this.a = str;
        this.b = s57Var;
        this.c = r57Var;
        this.d = f67Var;
        this.e = n57Var;
        this.f = t57Var;
    }

    public static x57 a(int i2, Bundle bundle) {
        r57 r57Var;
        n57 n57Var;
        t57 t57Var;
        Map b;
        p57 p57Var;
        j57 j57Var;
        up9 g2;
        up9 b2;
        s57 s57Var;
        String string = bundle.getString(h, "");
        string.getClass();
        Bundle bundle2 = bundle.getBundle(i);
        if (bundle2 == null) {
            r57Var = r57.f;
        } else {
            q57 q57Var = new q57();
            String str = r57.g;
            r57 r57Var2 = r57.f;
            q57Var.a = bundle2.getLong(str, r57Var2.a);
            q57Var.b = bundle2.getLong(r57.h, r57Var2.b);
            q57Var.c = bundle2.getLong(r57.i, r57Var2.c);
            q57Var.d = bundle2.getFloat(r57.j, r57Var2.d);
            q57Var.e = bundle2.getFloat(r57.k, r57Var2.e);
            r57Var = new r57(q57Var);
        }
        r57 r57Var3 = r57Var;
        Bundle bundle3 = bundle.getBundle(j);
        f67 b3 = bundle3 == null ? f67.M : f67.b(i2, bundle3);
        Bundle bundle4 = bundle.getBundle(k);
        boolean z = false;
        if (bundle4 == null) {
            n57Var = n57.r;
        } else {
            l57 l57Var = new l57();
            String str2 = m57.j;
            m57 m57Var = m57.i;
            long j2 = m57Var.a;
            long j3 = m57Var.d;
            long j4 = m57Var.b;
            long X = ufe.X(bundle4.getLong(str2, j2));
            v2h.f(X >= 0);
            l57Var.a = X;
            l57Var.a(ufe.X(bundle4.getLong(m57.k, m57Var.c)));
            l57Var.c = bundle4.getBoolean(m57.l, m57Var.e);
            l57Var.d = bundle4.getBoolean(m57.m, m57Var.f);
            l57Var.e = bundle4.getBoolean(m57.n, m57Var.g);
            l57Var.f = bundle4.getBoolean(m57.q, m57Var.h);
            long j5 = bundle4.getLong(m57.o, j4);
            if (j5 != j4) {
                v2h.f(j5 >= 0);
                l57Var.a = j5;
            }
            long j6 = bundle4.getLong(m57.p, j3);
            if (j6 != j3) {
                l57Var.a(j6);
            }
            n57Var = new n57(l57Var);
        }
        n57 n57Var2 = n57Var;
        Bundle bundle5 = bundle.getBundle(l);
        if (bundle5 == null) {
            t57Var = t57.d;
        } else {
            s63 s63Var = new s63((byte) 22, z);
            s63Var.b = (Uri) bundle5.getParcelable(t57.e);
            s63Var.c = bundle5.getString(t57.f);
            s63Var.d = ufe.p(bundle5.getBundle(t57.g));
            t57Var = new t57(s63Var);
        }
        t57 t57Var2 = t57Var;
        Bundle bundle6 = bundle.getBundle(m);
        if (bundle6 == null) {
            s57Var = null;
        } else {
            Bundle bundle7 = bundle6.getBundle(s57.k);
            if (bundle7 == null) {
                p57Var = null;
            } else {
                String string2 = bundle7.getString(p57.i);
                string2.getClass();
                UUID fromString = UUID.fromString(string2);
                Uri uri = (Uri) bundle7.getParcelable(p57.j);
                String str3 = p57.k;
                Bundle bundle8 = Bundle.EMPTY;
                Bundle bundle9 = bundle7.getBundle(str3);
                if (bundle9 == null) {
                    bundle9 = bundle8;
                }
                if (bundle9 == bundle8) {
                    b = zp9.h;
                } else {
                    HashMap hashMap = new HashMap();
                    if (bundle9 != bundle8) {
                        for (String str4 : bundle9.keySet()) {
                            String string3 = bundle9.getString(str4);
                            if (string3 != null) {
                                hashMap.put(str4, string3);
                            }
                        }
                    }
                    b = v06.b(hashMap);
                }
                boolean z2 = bundle7.getBoolean(p57.l, false);
                boolean z3 = bundle7.getBoolean(p57.m, false);
                boolean z4 = bundle7.getBoolean(p57.n, false);
                String str5 = p57.o;
                ArrayList<Integer> arrayList = new ArrayList<>();
                ArrayList<Integer> integerArrayList = bundle7.getIntegerArrayList(str5);
                if (integerArrayList != null) {
                    arrayList = integerArrayList;
                }
                r06 q = r06.q(arrayList);
                byte[] byteArray = bundle7.getByteArray(p57.p);
                o57 o57Var = new o57();
                o57Var.a = fromString;
                o57Var.b = uri;
                o57Var.c = v06.b(b);
                o57Var.d = z2;
                o57Var.f = z4;
                o57Var.e = z3;
                o57Var.g = r06.q(q);
                o57Var.h = byteArray != null ? Arrays.copyOf(byteArray, byteArray.length) : null;
                p57Var = new p57(o57Var);
            }
            Bundle bundle10 = bundle6.getBundle(s57.l);
            if (bundle10 == null) {
                j57Var = null;
            } else {
                Uri uri2 = (Uri) bundle10.getParcelable(j57.b);
                uri2.getClass();
                jc5 jc5Var = new jc5((byte) 9);
                jc5Var.b = uri2;
                j57Var = new j57(jc5Var);
            }
            ArrayList parcelableArrayList = bundle6.getParcelableArrayList(s57.m);
            if (parcelableArrayList == null) {
                uv4 uv4Var = r06.b;
                g2 = up9.e;
            } else {
                p06 p = r06.p();
                int i3 = 0;
                while (i3 < parcelableArrayList.size()) {
                    Bundle bundle11 = (Bundle) parcelableArrayList.get(i3);
                    bundle11.getClass();
                    p.c(new nvb(bundle11.getInt(nvb.d, 0), bundle11.getInt(nvb.e, 0), bundle11.getInt(nvb.f, 0)));
                    i3++;
                    parcelableArrayList = parcelableArrayList;
                }
                g2 = p.g();
            }
            up9 up9Var = g2;
            ArrayList parcelableArrayList2 = bundle6.getParcelableArrayList(s57.o);
            if (parcelableArrayList2 == null) {
                uv4 uv4Var2 = r06.b;
                b2 = up9.e;
            } else {
                b2 = x51.b(new i61((byte) 11), parcelableArrayList2);
            }
            up9 up9Var2 = b2;
            long j7 = bundle6.getLong(s57.p, -9223372036854775807L);
            Uri uri3 = (Uri) bundle6.getParcelable(s57.i);
            uri3.getClass();
            s57Var = new s57(uri3, bundle6.getString(s57.j), p57Var, j57Var, up9Var, bundle6.getString(s57.n), up9Var2, j7);
        }
        return new x57(string, n57Var2, s57Var, r57Var3, b3, t57Var2);
    }

    public final Bundle b(int i2, boolean z) {
        s57 s57Var;
        Bundle bundle = new Bundle();
        String str = this.a;
        if (!str.equals("")) {
            bundle.putString(h, str);
        }
        r57 r57Var = r57.f;
        r57 r57Var2 = this.c;
        if (!r57Var2.equals(r57Var)) {
            bundle.putBundle(i, r57Var2.b());
        }
        f67 f67Var = f67.M;
        f67 f67Var2 = this.d;
        if (!f67Var2.equals(f67Var)) {
            bundle.putBundle(j, f67Var2.c(i2));
        }
        m57 m57Var = m57.i;
        n57 n57Var = this.e;
        if (!n57Var.equals(m57Var)) {
            Bundle bundle2 = new Bundle();
            long j2 = n57Var.a;
            if (j2 != m57Var.a) {
                bundle2.putLong(m57.j, j2);
            }
            long j3 = n57Var.c;
            if (j3 != m57Var.c) {
                bundle2.putLong(m57.k, j3);
            }
            long j4 = n57Var.b;
            if (j4 != m57Var.b) {
                bundle2.putLong(m57.o, j4);
            }
            long j5 = n57Var.d;
            if (j5 != m57Var.d) {
                bundle2.putLong(m57.p, j5);
            }
            boolean z2 = n57Var.e;
            if (z2 != m57Var.e) {
                bundle2.putBoolean(m57.l, z2);
            }
            boolean z3 = n57Var.f;
            if (z3 != m57Var.f) {
                bundle2.putBoolean(m57.m, z3);
            }
            boolean z4 = n57Var.g;
            if (z4 != m57Var.g) {
                bundle2.putBoolean(m57.n, z4);
            }
            boolean z5 = n57Var.h;
            if (z5 != m57Var.h) {
                bundle2.putBoolean(m57.q, z5);
            }
            bundle.putBundle(k, bundle2);
        }
        t57 t57Var = t57.d;
        t57 t57Var2 = this.f;
        if (!t57Var2.equals(t57Var)) {
            Bundle bundle3 = new Bundle();
            Uri uri = t57Var2.a;
            if (uri != null) {
                bundle3.putParcelable(t57.e, uri);
            }
            String str2 = t57Var2.b;
            if (str2 != null) {
                bundle3.putString(t57.f, str2);
            }
            Bundle bundle4 = t57Var2.c;
            if (bundle4 != null) {
                bundle3.putBundle(t57.g, bundle4);
            }
            bundle.putBundle(l, bundle3);
        }
        if (z && (s57Var = this.b) != null) {
            r06 r06Var = s57Var.g;
            List list = s57Var.e;
            Bundle bundle5 = new Bundle();
            bundle5.putParcelable(s57.i, s57Var.a);
            String str3 = s57Var.b;
            if (str3 != null) {
                bundle5.putString(s57.j, str3);
            }
            p57 p57Var = s57Var.c;
            if (p57Var != null) {
                String str4 = s57.k;
                r06 r06Var2 = p57Var.g;
                v06 v06Var = p57Var.c;
                Bundle bundle6 = new Bundle();
                bundle6.putString(p57.i, p57Var.a.toString());
                Uri uri2 = p57Var.b;
                if (uri2 != null) {
                    bundle6.putParcelable(p57.j, uri2);
                }
                if (!v06Var.isEmpty()) {
                    String str5 = p57.k;
                    Bundle bundle7 = new Bundle();
                    for (Map.Entry entry : v06Var.entrySet()) {
                        bundle7.putString((String) entry.getKey(), (String) entry.getValue());
                    }
                    bundle6.putBundle(str5, bundle7);
                }
                boolean z6 = p57Var.d;
                if (z6) {
                    bundle6.putBoolean(p57.l, z6);
                }
                boolean z7 = p57Var.e;
                if (z7) {
                    bundle6.putBoolean(p57.m, z7);
                }
                boolean z8 = p57Var.f;
                if (z8) {
                    bundle6.putBoolean(p57.n, z8);
                }
                if (!r06Var2.isEmpty()) {
                    bundle6.putIntegerArrayList(p57.o, new ArrayList<>(r06Var2));
                }
                byte[] bArr = p57Var.h;
                if (bArr != null) {
                    bundle6.putByteArray(p57.p, bArr);
                }
                bundle5.putBundle(str4, bundle6);
            }
            j57 j57Var = s57Var.d;
            if (j57Var != null) {
                String str6 = s57.l;
                Bundle bundle8 = new Bundle();
                bundle8.putParcelable(j57.b, j57Var.a);
                bundle5.putBundle(str6, bundle8);
            }
            if (!list.isEmpty()) {
                bundle5.putParcelableArrayList(s57.m, x51.e(list, new i61((byte) 9)));
            }
            String str7 = s57Var.f;
            if (str7 != null) {
                bundle5.putString(s57.n, str7);
            }
            if (!r06Var.isEmpty()) {
                bundle5.putParcelableArrayList(s57.o, x51.e(r06Var, new i61((byte) 10)));
            }
            long j6 = s57Var.h;
            if (j6 != -9223372036854775807L) {
                bundle5.putLong(s57.p, j6);
            }
            bundle.putBundle(m, bundle5);
        }
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x57)) {
            return false;
        }
        x57 x57Var = (x57) obj;
        return Objects.equals(this.a, x57Var.a) && this.e.equals(x57Var.e) && Objects.equals(this.b, x57Var.b) && this.c.equals(x57Var.c) && Objects.equals(this.d, x57Var.d) && Objects.equals(this.f, x57Var.f);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        s57 s57Var = this.b;
        return this.f.hashCode() + ((this.d.hashCode() + ((this.e.hashCode() + ((this.c.hashCode() + ((hashCode + (s57Var != null ? s57Var.hashCode() : 0)) * 31)) * 31)) * 31)) * 31);
    }
}
