// default package

import android.net.Uri;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class wn8 {
    public static volatile wn8 j;
    public final boolean a;
    public final HashMap b;
    public final HashMap c;
    public final HashMap d;
    public final Object e;
    public Object f;
    public Serializable g;
    public Serializable h;
    public Serializable i;

    public wn8() {
        InputStream inputStream;
        ByteArrayOutputStream byteArrayOutputStream;
        this.a = false;
        ByteArrayOutputStream byteArrayOutputStream2 = null;
        try {
            inputStream = a.b.getAssets().open("PhoneFormats.dat");
            try {
                try {
                    byteArrayOutputStream = new ByteArrayOutputStream();
                } catch (Exception e) {
                    e = e;
                }
            } catch (Throwable th) {
                th = th;
            }
            try {
                byte[] bArr = new byte[1024];
                while (true) {
                    int read = inputStream.read(bArr, 0, 1024);
                    if (read == -1) {
                        break;
                    } else {
                        byteArrayOutputStream.write(bArr, 0, read);
                    }
                }
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                this.e = byteArray;
                ByteBuffer wrap = ByteBuffer.wrap(byteArray);
                this.f = wrap;
                wrap.order(ByteOrder.LITTLE_ENDIAN);
                try {
                    byteArrayOutputStream.close();
                } catch (Exception e2) {
                    mk4.g(e2, true);
                }
                try {
                    inputStream.close();
                } catch (Exception e3) {
                    mk4.g(e3, true);
                }
                this.g = Locale.getDefault().getCountry().toLowerCase();
                this.b = new HashMap(e38.d4);
                this.c = new HashMap(e38.d4);
                this.d = new HashMap(10);
                this.i = new HashMap(e38.d4);
                int l = l(0);
                int i = 4;
                int i2 = (l * 12) + 4;
                for (int i3 = 0; i3 < l; i3++) {
                    String m = m(i);
                    String m2 = m(i + 4);
                    int l2 = l(i + 8) + i2;
                    i += 12;
                    if (m2.equals((String) this.g)) {
                        this.h = m;
                    }
                    ((HashMap) this.i).put(m2, m);
                    this.b.put(m, Integer.valueOf(l2));
                    ArrayList arrayList = (ArrayList) this.c.get(m);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        this.c.put(m, arrayList);
                    }
                    arrayList.add(m2);
                }
                String str = (String) this.h;
                if (str != null) {
                    a(str);
                }
                this.a = true;
            } catch (Exception e4) {
                e = e4;
                byteArrayOutputStream2 = byteArrayOutputStream;
                e.printStackTrace();
                if (byteArrayOutputStream2 != null) {
                    try {
                        byteArrayOutputStream2.close();
                    } catch (Exception e5) {
                        mk4.g(e5, true);
                    }
                }
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (Exception e6) {
                        mk4.g(e6, true);
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                byteArrayOutputStream2 = byteArrayOutputStream;
                if (byteArrayOutputStream2 != null) {
                    try {
                        byteArrayOutputStream2.close();
                    } catch (Exception e7) {
                        mk4.g(e7, true);
                    }
                }
                if (inputStream == null) {
                    throw th;
                }
                try {
                    inputStream.close();
                    throw th;
                } catch (Exception e8) {
                    mk4.g(e8, true);
                    throw th;
                }
            }
        } catch (Exception e9) {
            e = e9;
            inputStream = null;
        } catch (Throwable th3) {
            th = th3;
            inputStream = null;
        }
    }

    public static wn8 g() {
        wn8 wn8Var;
        wn8 wn8Var2 = j;
        if (wn8Var2 != null) {
            return wn8Var2;
        }
        synchronized (wn8.class) {
            wn8Var = j;
            if (wn8Var == null) {
                wn8Var = new wn8();
                j = wn8Var;
            }
        }
        return wn8Var;
    }

    public static String i(String str, boolean z) {
        if (str == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder(str);
        String str2 = z ? "0123456789+" : "0123456789";
        for (int length = sb.length() - 1; length >= 0; length--) {
            if (!str2.contains(sb.substring(length, length + 1))) {
                sb.deleteCharAt(length);
            }
        }
        return sb.toString();
    }

    public static void j(String str, String str2, HashMap hashMap) {
        if (!hashMap.containsKey(str) || str2.equals(hashMap.get(str))) {
            hashMap.put(str, str2);
            return;
        }
        throw we8.b("The group ID " + str + " is associated with more than one pathway from variants", null);
    }

    public final uc1 a(String str) {
        Integer num;
        wn8 wn8Var = this;
        HashMap hashMap = wn8Var.d;
        uc1 uc1Var = (uc1) hashMap.get(str);
        if (uc1Var != null || (num = (Integer) wn8Var.b.get(str)) == null) {
            return uc1Var;
        }
        byte[] bArr = (byte[]) wn8Var.e;
        int intValue = num.intValue();
        uc1 uc1Var2 = new uc1();
        uc1Var2.a = new ArrayList();
        uc1Var2.b = "";
        uc1Var2.c = new ArrayList();
        uc1Var2.d = new ArrayList();
        uc1Var2.e = new ArrayList();
        uc1Var2.b = str;
        uc1Var2.a = (ArrayList) wn8Var.c.get(str);
        hashMap.put(str, uc1Var2);
        short k = wn8Var.k(intValue);
        short k2 = wn8Var.k(intValue + 4);
        short k3 = wn8Var.k(intValue + 8);
        int i = intValue + 12;
        ArrayList arrayList = new ArrayList(5);
        while (true) {
            String m = wn8Var.m(i);
            if (m.length() == 0) {
                break;
            }
            arrayList.add(m);
            i += m.length() + 1;
        }
        uc1Var2.c = arrayList;
        int i2 = i + 1;
        ArrayList arrayList2 = new ArrayList(5);
        while (true) {
            String m2 = wn8Var.m(i2);
            if (m2.length() == 0) {
                break;
            }
            arrayList2.add(m2);
            i2 += m2.length() + 1;
        }
        uc1Var2.d = arrayList2;
        ArrayList arrayList3 = new ArrayList(k3);
        int i3 = intValue + k;
        int i4 = i3;
        int i5 = 0;
        while (i5 < k3) {
            q9a q9aVar = new q9a();
            q9aVar.b = new ArrayList();
            q9aVar.a = wn8Var.k(i4);
            short k4 = wn8Var.k(i4 + 2);
            i4 += 4;
            ArrayList arrayList4 = new ArrayList(k4);
            int i6 = 0;
            while (i6 < k4) {
                xn8 xn8Var = new xn8();
                xn8Var.a = wn8Var.l(i4);
                xn8Var.b = wn8Var.l(i4 + 4);
                byte b = bArr[i4 + 8];
                xn8Var.c = bArr[i4 + 9];
                byte b2 = bArr[i4 + 10];
                byte b3 = bArr[i4 + 11];
                xn8Var.d = bArr[i4 + 12];
                byte b4 = bArr[i4 + 13];
                short k5 = wn8Var.k(i4 + 14);
                i4 += 16;
                String m3 = wn8Var.m(i3 + k2 + k5);
                xn8Var.e = m3;
                int indexOf = m3.indexOf("[[");
                if (indexOf != -1) {
                    xn8Var.e = xn8Var.e.substring(0, indexOf).concat(xn8Var.e.substring(xn8Var.e.indexOf("]]") + 2));
                }
                arrayList4.add(xn8Var);
                i6++;
                wn8Var = this;
            }
            q9aVar.b = arrayList4;
            arrayList3.add(q9aVar);
            i5++;
            wn8Var = this;
        }
        uc1Var2.e = arrayList3;
        return uc1Var2;
    }

    public final t06 b(List list, HashMap hashMap) {
        boolean z;
        wn8 wn8Var;
        ArrayList arrayList = new ArrayList();
        HashMap hashMap2 = new HashMap();
        HashMap hashMap3 = new HashMap();
        int i = 0;
        while (true) {
            int size = list.size();
            z = this.a;
            String str = null;
            if (i >= size) {
                break;
            }
            jt5 jt5Var = (jt5) list.get(i);
            Uri uri = jt5Var.a;
            rt5 rt5Var = new rt5(jt5Var.b, jt5Var.e, jt5Var.d);
            if (z && (str = (String) hashMap.get(jt5Var.c)) == null) {
                wn8Var = this;
            } else {
                Uri uri2 = jt5Var.a;
                wn8Var = this;
                wn8Var.h(uri2, str, i, arrayList, rt5Var, hashMap2, hashMap3);
            }
            i++;
            this = wn8Var;
        }
        wn8 wn8Var2 = this;
        if (z) {
            st5 st5Var = (st5) ((t06) wn8Var2.f).get(0);
            st5Var.getClass();
            f16 a = st5Var.a();
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (!((st5) arrayList.get(i2)).a().equals(a)) {
                    throw we8.b("The set of available pathway IDs of a rendition redundant group is inconsistent with variant redundant groups", null);
                }
            }
        }
        return t06.q(arrayList);
    }

    public final t06 c(int i) {
        lt5 lt5Var = (lt5) this.e;
        d();
        if (i == 1) {
            t06 t06Var = (t06) this.g;
            if (t06Var != null) {
                return t06Var;
            }
            t06 b = b(lt5Var.f, this.b);
            this.g = b;
            return b;
        }
        if (i == 2) {
            t06 t06Var2 = (t06) this.h;
            if (t06Var2 != null) {
                return t06Var2;
            }
            t06 b2 = b(lt5Var.g, this.c);
            this.h = b2;
            return b2;
        }
        if (i != 3) {
            po6.j("Invalid type for creating rendition redundant group list");
            return null;
        }
        t06 t06Var3 = (t06) this.i;
        if (t06Var3 != null) {
            return t06Var3;
        }
        t06 b3 = b(lt5Var.h, this.d);
        this.i = b3;
        return b3;
    }

    public final void d() {
        boolean z;
        lt5 lt5Var = (lt5) this.e;
        if (((t06) this.f) == null) {
            ArrayList arrayList = new ArrayList();
            HashMap hashMap = new HashMap();
            HashMap hashMap2 = new HashMap();
            int i = 0;
            while (true) {
                int size = lt5Var.e.size();
                z = this.a;
                if (i >= size) {
                    break;
                }
                kt5 kt5Var = (kt5) lt5Var.e.get(i);
                wn8 wn8Var = this;
                String h = wn8Var.h(kt5Var.a, kt5Var.g, i, arrayList, new rt5(kt5Var.b, kt5Var.h, null), hashMap, hashMap2);
                if (z) {
                    String str = kt5Var.c;
                    if (str != null) {
                        j(str, h, wn8Var.b);
                    }
                    String str2 = kt5Var.d;
                    if (str2 != null) {
                        j(str2, h, wn8Var.c);
                    }
                    String str3 = kt5Var.e;
                    if (str3 != null) {
                        j(str3, h, wn8Var.d);
                    }
                }
                i++;
                this = wn8Var;
            }
            wn8 wn8Var2 = this;
            t06 q = t06.q(arrayList);
            wn8Var2.f = q;
            if (z) {
                st5 st5Var = (st5) q.get(0);
                st5Var.getClass();
                f16 a = st5Var.a();
                for (int i2 = 1; i2 < ((t06) wn8Var2.f).size(); i2++) {
                    if (!((st5) ((t06) wn8Var2.f).get(i2)).a().equals(a)) {
                        throw we8.b("The set of available pathway IDs is inconsistent among variant redundant groups", null);
                    }
                }
            }
        }
    }

    public final uc1 e(String str) {
        uc1 uc1Var = null;
        int i = 0;
        while (i < 3 && i < str.length()) {
            i++;
            uc1Var = a(str.substring(0, i));
            if (uc1Var != null) {
                break;
            }
        }
        return uc1Var;
    }

    public final String f(String str) {
        String str2;
        if (this.a) {
            try {
                StringBuilder sb = new StringBuilder(str);
                for (int length = sb.length() - 1; length >= 0; length--) {
                    if (!"0123456789+*#".contains(sb.substring(length, length + 1))) {
                        sb.deleteCharAt(length);
                    }
                }
                String sb2 = sb.toString();
                if (sb2.startsWith("+")) {
                    String substring = sb2.substring(1);
                    uc1 e = e(substring);
                    if (e != null) {
                        return "+" + e.a(substring);
                    }
                } else {
                    uc1 a = a((String) this.h);
                    if (a != null) {
                        ArrayList arrayList = a.d;
                        int size = arrayList.size();
                        int i = 0;
                        while (true) {
                            if (i >= size) {
                                str2 = null;
                                break;
                            }
                            Object obj = arrayList.get(i);
                            i++;
                            str2 = (String) obj;
                            if (sb2.startsWith(str2)) {
                                break;
                            }
                        }
                        if (str2 == null) {
                            return a.a(sb2);
                        }
                        String substring2 = sb2.substring(str2.length());
                        uc1 e2 = e(substring2);
                        if (e2 != null) {
                            substring2 = e2.a(substring2);
                        }
                        if (substring2.length() == 0) {
                            return str2;
                        }
                        return str2 + " " + substring2;
                    }
                }
            } catch (Exception e3) {
                mk4.g(e3, true);
                return str;
            }
        }
        return str;
    }

    public final String h(Uri uri, String str, int i, ArrayList arrayList, rt5 rt5Var, HashMap hashMap, HashMap hashMap2) {
        int i2;
        String str2;
        Integer num = (Integer) hashMap.get(rt5Var);
        int i3 = 1;
        if (num == null) {
            if (str == null) {
                hashMap2.put(rt5Var, 1);
                str = ".";
            } else {
                hashMap2.put(rt5Var, 0);
            }
            st5 st5Var = new st5(rt5Var, str, uri, i);
            hashMap.put(rt5Var, Integer.valueOf(arrayList.size()));
            arrayList.add(st5Var);
            return str;
        }
        if (str == null) {
            Integer num2 = (Integer) hashMap2.get(rt5Var);
            num2.getClass();
            int intValue = num2.intValue();
            if (this.a && intValue >= 1) {
                throw we8.b("At most one playlist URL within an HlsRedundantGroup can have an undefined pathway when Content Steering is enabled", null);
            }
            int i4 = intValue + 1;
            if (i4 <= 1) {
                i4h.c(i4, "invalid count: %s", i4 >= 0);
                str2 = i4 == 0 ? "" : ".";
            } else {
                long j2 = i4;
                int i5 = (int) j2;
                if (i5 != j2) {
                    throw new ArrayIndexOutOfBoundsException(qz6.m(j2, "Required array size too large: "));
                }
                char[] cArr = new char[i5];
                ".".getChars(0, 1, cArr, 0);
                while (true) {
                    i2 = i5 - i3;
                    if (i3 >= i2) {
                        break;
                    }
                    System.arraycopy(cArr, 0, cArr, i3, i3);
                    i3 <<= 1;
                }
                System.arraycopy(cArr, 0, cArr, i3, i2);
                str2 = new String(cArr);
            }
            hashMap2.put(rt5Var, Integer.valueOf(i4));
            str = str2;
        }
        st5 st5Var2 = (st5) arrayList.get(num.intValue());
        Uri uri2 = (Uri) st5Var2.b.get(str);
        if (uri2 == null || uri.equals(uri2)) {
            st5Var2.b.put(str, uri);
            if (i != -1) {
                st5Var2.c.add(Integer.valueOf(i));
            }
            return str;
        }
        throw we8.b("Different playlist URLs are found for pathway ID " + str + " within the HlsRedundantGroup", null);
    }

    public final short k(int i) {
        if (i + 2 > ((byte[]) this.e).length) {
            return (short) 0;
        }
        ((ByteBuffer) this.f).position(i);
        return ((ByteBuffer) this.f).getShort();
    }

    public final int l(int i) {
        if (i + 4 > ((byte[]) this.e).length) {
            return 0;
        }
        ((ByteBuffer) this.f).position(i);
        return ((ByteBuffer) this.f).getInt();
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x000f, code lost:
    
        if (r5 != r1) goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0011, code lost:
    
        return "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0017, code lost:
    
        return new java.lang.String(r2, r5, r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x000e, code lost:
    
        r1 = r1 - r5;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String m(int i) {
        int i2 = i;
        while (true) {
            try {
                byte[] bArr = (byte[]) this.e;
                if (i2 >= bArr.length) {
                    return "";
                }
                if (bArr[i2] == 0) {
                    break;
                }
                i2++;
            } catch (Exception e) {
                e.printStackTrace();
                return "";
            }
        }
    }

    public wn8(lt5 lt5Var) {
        this.e = lt5Var;
        this.a = lt5Var.n != null;
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new HashMap();
    }
}
