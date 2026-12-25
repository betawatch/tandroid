// default package

import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.security.AccessController;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;
import java.util.logging.Level;
import org.telegram.tgnet.TLObject;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class wlf implements bof {
    public static final int[] n = new int[0];
    public static final Unsafe o;
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final v4f e;
    public final boolean f;
    public final int[] g;
    public final int h;
    public final int i;
    public final ymf j;
    public final eif k;
    public final qqf l;
    public final nkf m;

    static {
        Unsafe unsafe;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new q2((byte) 5));
        } catch (Throwable unused) {
            unsafe = null;
        }
        o = unsafe;
    }

    public wlf(int[] iArr, Object[] objArr, int i, int i2, v4f v4fVar, boolean z, int[] iArr2, int i3, int i4, ymf ymfVar, eif eifVar, qqf qqfVar, bcf bcfVar, nkf nkfVar) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        this.f = z;
        this.g = iArr2;
        this.h = i3;
        this.i = i4;
        this.j = ymfVar;
        this.k = eifVar;
        this.l = qqfVar;
        this.e = v4fVar;
        this.m = nkfVar;
    }

    public static long A(long j, Object obj) {
        return ((Long) nrf.l(obj, j)).longValue();
    }

    public static uqf B(Object obj) {
        sef sefVar = (sef) obj;
        uqf uqfVar = sefVar.zzb;
        if (uqfVar != uqf.f) {
            return uqfVar;
        }
        uqf b = uqf.b();
        sefVar.zzb = b;
        return b;
    }

    public static Field k(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            String name = cls.getName();
            String arrays = Arrays.toString(declaredFields);
            StringBuilder sb = new StringBuilder(String.valueOf(arrays).length() + name.length() + String.valueOf(str).length() + 40);
            sb.append("Field ");
            sb.append(str);
            sb.append(" for ");
            sb.append(name);
            hr4.g(y50.k(sb, " not found. Known fields are ", arrays));
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x027d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static wlf l(wnf wnfVar, ymf ymfVar, eif eifVar, qqf qqfVar, bcf bcfVar, nkf nkfVar) {
        int i;
        int charAt;
        int charAt2;
        int charAt3;
        int i2;
        int i3;
        int i4;
        int[] iArr;
        int i5;
        int i6;
        char charAt4;
        int i7;
        char charAt5;
        int i8;
        char charAt6;
        int i9;
        char charAt7;
        int i10;
        char charAt8;
        int i11;
        char charAt9;
        int i12;
        char charAt10;
        int i13;
        char charAt11;
        Object[] objArr;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        Field k;
        char charAt12;
        int i24;
        int i25;
        int i26;
        Object obj;
        Field k2;
        Object obj2;
        Field k3;
        int i27;
        char charAt13;
        int i28;
        int i29;
        char charAt14;
        int i30;
        int i31;
        char charAt15;
        int i32;
        char charAt16;
        if (!(wnfVar instanceof wnf)) {
            qac.n();
            return null;
        }
        boolean z = (wnfVar.d & 1) != 1;
        String str = wnfVar.b;
        int length = str.length();
        if (str.charAt(0) >= 55296) {
            int i33 = 1;
            while (true) {
                i = i33 + 1;
                if (str.charAt(i33) < 55296) {
                    break;
                }
                i33 = i;
            }
        } else {
            i = 1;
        }
        int i34 = i + 1;
        int charAt17 = str.charAt(i);
        if (charAt17 >= 55296) {
            int i35 = charAt17 & 8191;
            int i36 = 13;
            while (true) {
                i32 = i34 + 1;
                charAt16 = str.charAt(i34);
                if (charAt16 < 55296) {
                    break;
                }
                i35 |= (charAt16 & 8191) << i36;
                i36 += 13;
                i34 = i32;
            }
            charAt17 = i35 | (charAt16 << i36);
            i34 = i32;
        }
        if (charAt17 == 0) {
            i5 = 0;
            charAt = 0;
            charAt2 = 0;
            i2 = 0;
            charAt3 = 0;
            iArr = n;
            i3 = 0;
            i4 = 0;
        } else {
            int i37 = i34 + 1;
            int charAt18 = str.charAt(i34);
            if (charAt18 >= 55296) {
                int i38 = charAt18 & 8191;
                int i39 = 13;
                while (true) {
                    i13 = i37 + 1;
                    charAt11 = str.charAt(i37);
                    if (charAt11 < 55296) {
                        break;
                    }
                    i38 |= (charAt11 & 8191) << i39;
                    i39 += 13;
                    i37 = i13;
                }
                charAt18 = i38 | (charAt11 << i39);
                i37 = i13;
            }
            int i40 = i37 + 1;
            int charAt19 = str.charAt(i37);
            if (charAt19 >= 55296) {
                int i41 = charAt19 & 8191;
                int i42 = 13;
                while (true) {
                    i12 = i40 + 1;
                    charAt10 = str.charAt(i40);
                    if (charAt10 < 55296) {
                        break;
                    }
                    i41 |= (charAt10 & 8191) << i42;
                    i42 += 13;
                    i40 = i12;
                }
                charAt19 = i41 | (charAt10 << i42);
                i40 = i12;
            }
            int i43 = i40 + 1;
            int charAt20 = str.charAt(i40);
            if (charAt20 >= 55296) {
                int i44 = charAt20 & 8191;
                int i45 = 13;
                while (true) {
                    i11 = i43 + 1;
                    charAt9 = str.charAt(i43);
                    if (charAt9 < 55296) {
                        break;
                    }
                    i44 |= (charAt9 & 8191) << i45;
                    i45 += 13;
                    i43 = i11;
                }
                charAt20 = i44 | (charAt9 << i45);
                i43 = i11;
            }
            int i46 = i43 + 1;
            int charAt21 = str.charAt(i43);
            if (charAt21 >= 55296) {
                int i47 = charAt21 & 8191;
                int i48 = 13;
                while (true) {
                    i10 = i46 + 1;
                    charAt8 = str.charAt(i46);
                    if (charAt8 < 55296) {
                        break;
                    }
                    i47 |= (charAt8 & 8191) << i48;
                    i48 += 13;
                    i46 = i10;
                }
                charAt21 = i47 | (charAt8 << i48);
                i46 = i10;
            }
            int i49 = i46 + 1;
            charAt = str.charAt(i46);
            if (charAt >= 55296) {
                int i50 = charAt & 8191;
                int i51 = 13;
                while (true) {
                    i9 = i49 + 1;
                    charAt7 = str.charAt(i49);
                    if (charAt7 < 55296) {
                        break;
                    }
                    i50 |= (charAt7 & 8191) << i51;
                    i51 += 13;
                    i49 = i9;
                }
                charAt = i50 | (charAt7 << i51);
                i49 = i9;
            }
            int i52 = i49 + 1;
            charAt2 = str.charAt(i49);
            if (charAt2 >= 55296) {
                int i53 = charAt2 & 8191;
                int i54 = 13;
                while (true) {
                    i8 = i52 + 1;
                    charAt6 = str.charAt(i52);
                    if (charAt6 < 55296) {
                        break;
                    }
                    i53 |= (charAt6 & 8191) << i54;
                    i54 += 13;
                    i52 = i8;
                }
                charAt2 = i53 | (charAt6 << i54);
                i52 = i8;
            }
            int i55 = i52 + 1;
            int charAt22 = str.charAt(i52);
            if (charAt22 >= 55296) {
                int i56 = charAt22 & 8191;
                int i57 = 13;
                while (true) {
                    i7 = i55 + 1;
                    charAt5 = str.charAt(i55);
                    if (charAt5 < 55296) {
                        break;
                    }
                    i56 |= (charAt5 & 8191) << i57;
                    i57 += 13;
                    i55 = i7;
                }
                charAt22 = i56 | (charAt5 << i57);
                i55 = i7;
            }
            int i58 = i55 + 1;
            charAt3 = str.charAt(i55);
            if (charAt3 >= 55296) {
                int i59 = charAt3 & 8191;
                int i60 = i58;
                int i61 = 13;
                while (true) {
                    i6 = i60 + 1;
                    charAt4 = str.charAt(i60);
                    if (charAt4 < 55296) {
                        break;
                    }
                    i59 |= (charAt4 & 8191) << i61;
                    i61 += 13;
                    i60 = i6;
                }
                charAt3 = i59 | (charAt4 << i61);
                i58 = i6;
            }
            int[] iArr2 = new int[charAt3 + charAt2 + charAt22];
            i2 = (charAt18 << 1) + charAt19;
            i3 = charAt20;
            i4 = charAt21;
            iArr = iArr2;
            i5 = charAt18;
            i34 = i58;
        }
        Object[] objArr2 = wnfVar.c;
        Class<?> cls = wnfVar.a.getClass();
        int[] iArr3 = new int[charAt * 3];
        Object[] objArr3 = new Object[charAt << 1];
        int i62 = charAt2 + charAt3;
        int i63 = i62;
        int i64 = charAt3;
        int i65 = 0;
        int i66 = 0;
        while (i34 < length) {
            int i67 = i34 + 1;
            int charAt23 = str.charAt(i34);
            int i68 = i5;
            if (charAt23 >= 55296) {
                int i69 = charAt23 & 8191;
                int i70 = i67;
                int i71 = 13;
                while (true) {
                    i31 = i70 + 1;
                    charAt15 = str.charAt(i70);
                    objArr = objArr2;
                    if (charAt15 < 55296) {
                        break;
                    }
                    i69 |= (charAt15 & 8191) << i71;
                    i71 += 13;
                    i70 = i31;
                    objArr2 = objArr;
                }
                charAt23 = i69 | (charAt15 << i71);
                i14 = i31;
            } else {
                objArr = objArr2;
                i14 = i67;
            }
            int i72 = i14 + 1;
            int charAt24 = str.charAt(i14);
            if (charAt24 >= 55296) {
                int i73 = charAt24 & 8191;
                int i74 = i72;
                int i75 = 13;
                while (true) {
                    i29 = i74 + 1;
                    charAt14 = str.charAt(i74);
                    i30 = i73;
                    if (charAt14 < 55296) {
                        break;
                    }
                    i73 = i30 | ((charAt14 & 8191) << i75);
                    i75 += 13;
                    i74 = i29;
                }
                charAt24 = i30 | (charAt14 << i75);
                i15 = i29;
            } else {
                i15 = i72;
            }
            int i76 = length;
            int i77 = charAt24 & v28.d4;
            int i78 = charAt23;
            if ((charAt24 & 1024) != 0) {
                iArr[i65] = i66;
                i65++;
            }
            int[] iArr4 = iArr3;
            Unsafe unsafe = o;
            if (i77 >= 51) {
                int i79 = i15 + 1;
                int charAt25 = str.charAt(i15);
                if (charAt25 >= 55296) {
                    int i80 = charAt25 & 8191;
                    int i81 = i79;
                    int i82 = 13;
                    while (true) {
                        i27 = i81 + 1;
                        charAt13 = str.charAt(i81);
                        i28 = i80;
                        if (charAt13 < 55296) {
                            break;
                        }
                        i80 = i28 | ((charAt13 & 8191) << i82);
                        i82 += 13;
                        i81 = i27;
                    }
                    charAt25 = i28 | (charAt13 << i82);
                    i25 = i27;
                } else {
                    i25 = i79;
                }
                int i83 = charAt25;
                int i84 = i77 - 51;
                int i85 = i25;
                if (i84 == 9 || i84 == 17) {
                    i26 = i2 + 1;
                    objArr3[((i66 / 3) << 1) + 1] = objArr[i2];
                } else {
                    if (i84 == 12 && !z) {
                        i26 = i2 + 1;
                        objArr3[((i66 / 3) << 1) + 1] = objArr[i2];
                    }
                    int i86 = i83 << 1;
                    obj = objArr[i86];
                    if (obj instanceof Field) {
                        k2 = k(cls, (String) obj);
                        objArr[i86] = k2;
                    } else {
                        k2 = (Field) obj;
                    }
                    i16 = i3;
                    i17 = i4;
                    i23 = (int) unsafe.objectFieldOffset(k2);
                    int i87 = i86 + 1;
                    obj2 = objArr[i87];
                    if (obj2 instanceof Field) {
                        k3 = k(cls, (String) obj2);
                        objArr[i87] = k3;
                    } else {
                        k3 = (Field) obj2;
                    }
                    i21 = (int) unsafe.objectFieldOffset(k3);
                    i19 = i85;
                    i22 = 0;
                }
                i2 = i26;
                int i862 = i83 << 1;
                obj = objArr[i862];
                if (obj instanceof Field) {
                }
                i16 = i3;
                i17 = i4;
                i23 = (int) unsafe.objectFieldOffset(k2);
                int i872 = i862 + 1;
                obj2 = objArr[i872];
                if (obj2 instanceof Field) {
                }
                i21 = (int) unsafe.objectFieldOffset(k3);
                i19 = i85;
                i22 = 0;
            } else {
                i16 = i3;
                i17 = i4;
                int i88 = i2 + 1;
                Field k4 = k(cls, (String) objArr[i2]);
                if (i77 == 9 || i77 == 17) {
                    objArr3[((i66 / 3) << 1) + 1] = k4.getType();
                } else {
                    if (i77 == 27 || i77 == 49) {
                        i24 = i2 + 2;
                        objArr3[((i66 / 3) << 1) + 1] = objArr[i88];
                    } else if (i77 == 12 || i77 == 30 || i77 == 44) {
                        if (!z) {
                            i24 = i2 + 2;
                            objArr3[((i66 / 3) << 1) + 1] = objArr[i88];
                        }
                    } else if (i77 == 50) {
                        int i89 = i64 + 1;
                        iArr[i64] = i66;
                        int i90 = (i66 / 3) << 1;
                        int i91 = i2 + 2;
                        objArr3[i90] = objArr[i88];
                        if ((charAt24 & 2048) != 0) {
                            i88 = i2 + 3;
                            objArr3[i90 + 1] = objArr[i91];
                            i64 = i89;
                        } else {
                            i64 = i89;
                            i88 = i91;
                        }
                    }
                    i88 = i24;
                }
                int objectFieldOffset = (int) unsafe.objectFieldOffset(k4);
                if ((charAt24 & TLObject.FLAG_12) != 4096 || i77 > 17) {
                    i2 = i88;
                    i18 = 1048575;
                    i19 = i15;
                    i20 = 0;
                } else {
                    int i92 = i15 + 1;
                    int charAt26 = str.charAt(i15);
                    if (charAt26 >= 55296) {
                        int i93 = charAt26 & 8191;
                        int i94 = 13;
                        while (true) {
                            i19 = i92 + 1;
                            charAt12 = str.charAt(i92);
                            if (charAt12 < 55296) {
                                break;
                            }
                            i93 |= (charAt12 & 8191) << i94;
                            i94 += 13;
                            i92 = i19;
                        }
                        charAt26 = i93 | (charAt12 << i94);
                    } else {
                        i19 = i92;
                    }
                    int i95 = (charAt26 / 32) + (i68 << 1);
                    Object obj3 = objArr[i95];
                    if (obj3 instanceof Field) {
                        k = (Field) obj3;
                    } else {
                        k = k(cls, (String) obj3);
                        objArr[i95] = k;
                    }
                    i2 = i88;
                    i18 = (int) unsafe.objectFieldOffset(k);
                    i20 = charAt26 % 32;
                }
                if (i77 >= 18 && i77 <= 49) {
                    iArr[i63] = objectFieldOffset;
                    i63++;
                }
                i21 = i18;
                i22 = i20;
                i23 = objectFieldOffset;
            }
            int i96 = i66 + 1;
            iArr4[i66] = i78;
            int i97 = i66 + 2;
            String str2 = str;
            iArr4[i96] = ((charAt24 & 512) != 0 ? TLObject.FLAG_29 : 0) | ((charAt24 & 256) != 0 ? TLObject.FLAG_28 : 0) | (i77 << 20) | i23;
            i66 += 3;
            iArr4[i97] = (i22 << 20) | i21;
            str = str2;
            length = i76;
            i5 = i68;
            objArr2 = objArr;
            i34 = i19;
            iArr3 = iArr4;
            i3 = i16;
            i4 = i17;
        }
        return new wlf(iArr3, objArr3, i3, i4, wnfVar.a, z, iArr, charAt3, i62, ymfVar, eifVar, qqfVar, bcfVar, nkfVar);
    }

    public static void n(int i, Object obj, yce yceVar) {
        if (!(obj instanceof String)) {
            yceVar.h(i, (x9f) obj);
            return;
        }
        String str = (String) obj;
        qaf qafVar = (qaf) yceVar.b;
        qafVar.c(i, 2);
        byte[] bArr = qafVar.b;
        int i2 = qafVar.d;
        try {
            int t = qaf.t(str.length() * 3);
            int t2 = qaf.t(str.length());
            if (t2 != t) {
                qafVar.g(vrf.a(str));
                qafVar.d = vrf.a.b(str, bArr, qafVar.d, qafVar.e());
                return;
            }
            int i3 = i2 + t2;
            qafVar.d = i3;
            int b = vrf.a.b(str, bArr, i3, qafVar.e());
            qafVar.d = i2;
            qafVar.g((b - i2) - t2);
            qafVar.d = b;
        } catch (esf e) {
            qafVar.d = i2;
            qaf.e.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e);
            byte[] bytes = str.getBytes(lff.a);
            try {
                qafVar.g(bytes.length);
                qafVar.k(bytes, 0, bytes.length);
            } catch (IndexOutOfBoundsException e2) {
                throw new raf(e2);
            } catch (raf e3) {
                throw e3;
            }
        } catch (IndexOutOfBoundsException e4) {
            throw new raf(e4);
        }
    }

    public static int z(long j, Object obj) {
        return ((Integer) nrf.l(obj, j)).intValue();
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x00e1, code lost:
    
        return false;
     */
    @Override // bof
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(Object obj) {
        int i = 1048575;
        int i2 = 0;
        int i3 = 0;
        loop0: while (true) {
            boolean z = true;
            if (i2 >= this.h) {
                return true;
            }
            int i4 = this.g[i2];
            int[] iArr = this.a;
            int i5 = iArr[i4];
            int y = y(i4);
            int i6 = iArr[i4 + 2];
            int i7 = i6 & 1048575;
            int i8 = 1 << (i6 >>> 20);
            if (i7 != i) {
                if (i7 != 1048575) {
                    i3 = o.getInt(obj, i7);
                }
                i = i7;
            }
            if ((268435456 & y) != 0) {
                if (!(i == 1048575 ? r(i4, obj) : (i3 & i8) != 0)) {
                    break;
                }
            }
            int i9 = (267386880 & y) >>> 20;
            if (i9 == 9 || i9 == 17) {
                if (i == 1048575) {
                    z = r(i4, obj);
                } else if ((i8 & i3) == 0) {
                    z = false;
                }
                if (z && !m(i4).a(nrf.l(obj, y & 1048575))) {
                    break;
                }
                i2++;
            } else {
                if (i9 != 27) {
                    if (i9 == 60 || i9 == 68) {
                        if (q(i5, i4, obj) && !m(i4).a(nrf.l(obj, y & 1048575))) {
                            break;
                        }
                    } else if (i9 != 49) {
                        if (i9 == 50) {
                            Object l = nrf.l(obj, y & 1048575);
                            this.m.getClass();
                            if (!((fkf) l).isEmpty()) {
                                if (t(i4) == null) {
                                    throw new NoSuchMethodError();
                                }
                                qac.n();
                                return false;
                            }
                        } else {
                            continue;
                        }
                    }
                    i2++;
                }
                List list = (List) nrf.l(obj, y & 1048575);
                if (!list.isEmpty()) {
                    bof m = m(i4);
                    for (int i10 = 0; i10 < list.size(); i10++) {
                        if (!m.a(list.get(i10))) {
                            break loop0;
                        }
                    }
                } else {
                    continue;
                }
                i2++;
            }
        }
    }

    @Override // bof
    public final void b(Object obj) {
        int[] iArr;
        int i;
        int i2 = this.h;
        while (true) {
            iArr = this.g;
            i = this.i;
            if (i2 >= i) {
                break;
            }
            long y = y(iArr[i2]) & 1048575;
            Object l = nrf.l(obj, y);
            if (l != null) {
                this.m.getClass();
                ((fkf) l).a = false;
                nrf.d(y, obj, l);
            }
            i2++;
        }
        int length = iArr.length;
        while (i < length) {
            this.k.b(iArr[i], obj);
            i++;
        }
        this.l.getClass();
        ((sef) obj).zzb.e = false;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:81:0x009f. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // bof
    public final void c(Object obj, byte[] bArr, int i, int i2, d2e d2eVar) {
        int i3;
        int i4;
        int i5;
        Object obj2;
        int i6;
        int i7;
        int i8;
        int i9;
        Object obj3;
        int i10;
        int i11;
        Object obj4;
        int i12;
        int i13;
        int i14;
        wlf wlfVar = this;
        Object obj5 = obj;
        byte[] bArr2 = bArr;
        int i15 = i2;
        d2e d2eVar2 = d2eVar;
        if (!wlfVar.f) {
            j(obj5, bArr, i, i15, 0, d2eVar);
            return;
        }
        int i16 = i;
        int i17 = -1;
        int i18 = 0;
        int i19 = 1048575;
        int i20 = 0;
        while (true) {
            Unsafe unsafe = o;
            if (i16 >= i15) {
                int i21 = i15;
                int i22 = i19;
                int i23 = i20;
                Object obj6 = obj5;
                if (i22 != 1048575) {
                    unsafe.putInt(obj6, i22, i23);
                }
                if (i16 != i21) {
                    throw new kgf("Failed to parse the message.");
                }
                return;
            }
            int i24 = i16 + 1;
            int i25 = bArr2[i16];
            if (i25 < 0) {
                i24 = jvf.d(i25, bArr2, i24, d2eVar2);
                i25 = d2eVar2.a;
            }
            int i26 = i24;
            int i27 = i25 >>> 3;
            int i28 = i25 & 7;
            int i29 = wlfVar.d;
            int i30 = wlfVar.c;
            if (i27 > i17) {
                i4 = (i27 < i30 || i27 > i29) ? -1 : wlfVar.s(i27, i18 / 3);
                i3 = 0;
            } else if (i27 < i30 || i27 > i29) {
                i3 = 0;
                i4 = -1;
            } else {
                i3 = 0;
                i4 = wlfVar.s(i27, 0);
            }
            int i31 = i4;
            if (i31 == -1) {
                i5 = i25;
                obj2 = obj5;
                i6 = i20;
                i7 = i26;
                i8 = i3;
            } else {
                int[] iArr = wlfVar.a;
                int i32 = iArr[i31 + 1];
                int i33 = (i32 & 267386880) >>> 20;
                int i34 = i25;
                long j = i32 & 1048575;
                if (i33 <= 17) {
                    int i35 = iArr[i31 + 2];
                    int i36 = 1 << (i35 >>> 20);
                    int i37 = i35 & 1048575;
                    if (i37 != i19) {
                        int i38 = 1048575;
                        i9 = 1;
                        if (i19 != 1048575) {
                            unsafe.putInt(obj5, i19, i20);
                            i38 = 1048575;
                        }
                        if (i37 != i38) {
                            i20 = unsafe.getInt(obj5, i37);
                        }
                        i19 = i37;
                    } else {
                        i9 = 1;
                    }
                    switch (i33) {
                        case 0:
                            i10 = i27;
                            if (i28 != i9) {
                                obj3 = obj5;
                                obj2 = obj3;
                                i6 = i20;
                                i7 = i26;
                                i8 = i31;
                                i27 = i10;
                                i5 = i34;
                                break;
                            } else {
                                nrf.c.m(obj5, j, Double.longBitsToDouble(jvf.j(i26, bArr2)));
                                i20 |= i36;
                                obj5 = obj5;
                                i16 = i26 + 8;
                                i18 = i31;
                                i17 = i10;
                                break;
                            }
                        case 1:
                            i10 = i27;
                            if (i28 != 5) {
                                obj3 = obj5;
                                obj2 = obj3;
                                i6 = i20;
                                i7 = i26;
                                i8 = i31;
                                i27 = i10;
                                i5 = i34;
                                break;
                            } else {
                                nrf.c.n(obj5, j, Float.intBitsToFloat(jvf.a(i26, bArr2)));
                                i16 = i26 + 4;
                                i20 |= i36;
                                i18 = i31;
                                i17 = i10;
                                break;
                            }
                        case 2:
                        case 3:
                            i10 = i27;
                            if (i28 != 0) {
                                obj3 = obj5;
                                obj2 = obj3;
                                i6 = i20;
                                i7 = i26;
                                i8 = i31;
                                i27 = i10;
                                i5 = i34;
                                break;
                            } else {
                                i11 = jvf.i(bArr2, i26, d2eVar2);
                                unsafe.putLong(obj5, j, d2eVar2.b);
                                i20 |= i36;
                                i16 = i11;
                                i18 = i31;
                                i17 = i10;
                                break;
                            }
                        case 4:
                        case 11:
                            i10 = i27;
                            if (i28 != 0) {
                                obj3 = obj5;
                                obj2 = obj3;
                                i6 = i20;
                                i7 = i26;
                                i8 = i31;
                                i27 = i10;
                                i5 = i34;
                                break;
                            } else {
                                int h = jvf.h(bArr2, i26, d2eVar2);
                                unsafe.putInt(obj5, j, d2eVar2.a);
                                i20 |= i36;
                                i16 = h;
                                i18 = i31;
                                i17 = i10;
                                break;
                            }
                        case 5:
                        case 14:
                            i10 = i27;
                            if (i28 != i9) {
                                obj3 = obj5;
                                obj2 = obj3;
                                i6 = i20;
                                i7 = i26;
                                i8 = i31;
                                i27 = i10;
                                i5 = i34;
                                break;
                            } else {
                                unsafe.putLong(obj5, j, jvf.j(i26, bArr2));
                                i16 = i26 + 8;
                                i20 |= i36;
                                i18 = i31;
                                i17 = i10;
                                break;
                            }
                        case 6:
                        case 13:
                            i10 = i27;
                            if (i28 != 5) {
                                obj3 = obj5;
                                obj2 = obj3;
                                i6 = i20;
                                i7 = i26;
                                i8 = i31;
                                i27 = i10;
                                i5 = i34;
                                break;
                            } else {
                                unsafe.putInt(obj5, j, jvf.a(i26, bArr2));
                                i16 = i26 + 4;
                                i20 |= i36;
                                i18 = i31;
                                i17 = i10;
                                break;
                            }
                        case 7:
                            i10 = i27;
                            if (i28 != 0) {
                                obj3 = obj5;
                                obj2 = obj3;
                                i6 = i20;
                                i7 = i26;
                                i8 = i31;
                                i27 = i10;
                                i5 = i34;
                                break;
                            } else {
                                i16 = jvf.i(bArr2, i26, d2eVar2);
                                nrf.c.o(obj5, j, d2eVar2.b != 0 ? i9 : 0);
                                i20 |= i36;
                                i18 = i31;
                                i17 = i10;
                                break;
                            }
                        case 8:
                            i10 = i27;
                            if (i28 != 2) {
                                obj3 = obj5;
                                obj2 = obj3;
                                i6 = i20;
                                i7 = i26;
                                i8 = i31;
                                i27 = i10;
                                i5 = i34;
                                break;
                            } else {
                                i16 = (i32 & TLObject.FLAG_29) == 0 ? jvf.k(bArr2, i26, d2eVar2) : jvf.l(bArr2, i26, d2eVar2);
                                unsafe.putObject(obj5, j, d2eVar2.c);
                                i20 |= i36;
                                i18 = i31;
                                i17 = i10;
                                break;
                            }
                        case 9:
                            i10 = i27;
                            if (i28 != 2) {
                                obj3 = obj5;
                                obj2 = obj3;
                                i6 = i20;
                                i7 = i26;
                                i8 = i31;
                                i27 = i10;
                                i5 = i34;
                                break;
                            } else {
                                i16 = jvf.g(wlfVar.m(i31), bArr2, i26, i15, d2eVar2);
                                Object object = unsafe.getObject(obj5, j);
                                Object obj7 = d2eVar2.c;
                                if (object == null) {
                                    unsafe.putObject(obj5, j, obj7);
                                } else {
                                    unsafe.putObject(obj5, j, lff.b(object, obj7));
                                }
                                i20 |= i36;
                                i18 = i31;
                                i17 = i10;
                                break;
                            }
                        case 10:
                            i10 = i27;
                            if (i28 != 2) {
                                obj3 = obj5;
                                obj2 = obj3;
                                i6 = i20;
                                i7 = i26;
                                i8 = i31;
                                i27 = i10;
                                i5 = i34;
                                break;
                            } else {
                                i16 = jvf.m(bArr2, i26, d2eVar2);
                                unsafe.putObject(obj5, j, d2eVar2.c);
                                i20 |= i36;
                                i18 = i31;
                                i17 = i10;
                                break;
                            }
                        case 12:
                            i10 = i27;
                            if (i28 != 0) {
                                obj3 = obj5;
                                obj2 = obj3;
                                i6 = i20;
                                i7 = i26;
                                i8 = i31;
                                i27 = i10;
                                i5 = i34;
                                break;
                            } else {
                                i16 = jvf.h(bArr2, i26, d2eVar2);
                                unsafe.putInt(obj5, j, d2eVar2.a);
                                i20 |= i36;
                                i18 = i31;
                                i17 = i10;
                                break;
                            }
                        case 15:
                            i10 = i27;
                            if (i28 != 0) {
                                obj3 = obj5;
                                obj2 = obj3;
                                i6 = i20;
                                i7 = i26;
                                i8 = i31;
                                i27 = i10;
                                i5 = i34;
                                break;
                            } else {
                                i16 = jvf.h(bArr2, i26, d2eVar2);
                                unsafe.putInt(obj5, j, tvf.a(d2eVar2.a));
                                i20 |= i36;
                                i18 = i31;
                                i17 = i10;
                                break;
                            }
                        case 16:
                            if (i28 != 0) {
                                i10 = i27;
                                obj3 = obj5;
                                obj2 = obj3;
                                i6 = i20;
                                i7 = i26;
                                i8 = i31;
                                i27 = i10;
                                i5 = i34;
                                break;
                            } else {
                                i11 = jvf.i(bArr2, i26, d2eVar2);
                                long j2 = d2eVar2.b;
                                i10 = i27;
                                unsafe.putLong(obj5, j, (j2 >>> i9) ^ (-(j2 & 1)));
                                i20 |= i36;
                                i16 = i11;
                                i18 = i31;
                                i17 = i10;
                                break;
                            }
                        default:
                            obj3 = obj5;
                            i10 = i27;
                            obj2 = obj3;
                            i6 = i20;
                            i7 = i26;
                            i8 = i31;
                            i27 = i10;
                            i5 = i34;
                            break;
                    }
                } else {
                    Object obj8 = obj5;
                    i10 = i27;
                    if (i33 != 27) {
                        i5 = i34;
                        if (i33 <= 49) {
                            i6 = i20;
                            i13 = i19;
                            i27 = i10;
                            i14 = wlfVar.i(obj, bArr, i26, i2, i5, i27, i28, i31, i32, i33, j, d2eVar);
                            obj5 = obj;
                            i8 = i31;
                            if (i14 == i26) {
                                obj2 = obj5;
                                i7 = i14;
                            } else {
                                i15 = i2;
                                d2eVar2 = d2eVar;
                                i17 = i27;
                                i16 = i14;
                                i18 = i8;
                                i19 = i13;
                                i20 = i6;
                                bArr2 = bArr;
                            }
                        } else {
                            obj4 = obj;
                            i6 = i20;
                            i8 = i31;
                            i13 = i19;
                            i12 = i26;
                            i27 = i10;
                            if (i33 != 50) {
                                i14 = wlfVar.h(obj4, bArr, i12, i2, i5, i27, i28, i32, i33, j, i8, d2eVar);
                                obj2 = obj4;
                                if (i14 == i12) {
                                    i7 = i14;
                                } else {
                                    wlfVar = this;
                                    d2eVar2 = d2eVar;
                                    i17 = i27;
                                    i16 = i14;
                                    obj5 = obj2;
                                    i18 = i8;
                                    i19 = i13;
                                    i20 = i6;
                                    bArr2 = bArr;
                                    i15 = i2;
                                }
                            } else if (i28 == 2) {
                                wlfVar.o(j, obj4, i8);
                                throw null;
                            }
                        }
                        i19 = i13;
                    } else if (i28 == 2) {
                        pgf pgfVar = (pgf) unsafe.getObject(obj8, j);
                        if (!pgfVar.zza()) {
                            int size = pgfVar.size();
                            pgfVar = pgfVar.zza(size == 0 ? 10 : size << 1);
                            unsafe.putObject(obj8, j, pgfVar);
                        }
                        i16 = jvf.e(wlfVar.m(i31), i34, bArr2, i26, i15, pgfVar, d2eVar2);
                        obj5 = obj;
                        bArr2 = bArr;
                        i15 = i2;
                        d2eVar2 = d2eVar;
                        i18 = i31;
                        i17 = i10;
                    } else {
                        obj4 = obj;
                        i6 = i20;
                        i12 = i26;
                        i8 = i31;
                        i27 = i10;
                        i5 = i34;
                        i13 = i19;
                    }
                    obj2 = obj4;
                    i7 = i12;
                    i19 = i13;
                }
            }
            bArr2 = bArr;
            d2eVar2 = d2eVar;
            i16 = jvf.c(i5, bArr, i7, i2, B(obj2), d2eVar);
            obj5 = obj2;
            i18 = i8;
            i20 = i6;
            wlfVar = this;
            i15 = i2;
            i17 = i27;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // bof
    public final void d(Object obj, yce yceVar) {
        int i;
        int i2;
        int i3;
        int i4;
        yceVar.getClass();
        qaf qafVar = (qaf) yceVar.b;
        boolean z = this.f;
        qqf qqfVar = this.l;
        nkf nkfVar = this.m;
        int[] iArr = this.a;
        int i5 = 1;
        int i6 = 1048575;
        if (z) {
            int length = iArr.length;
            for (int i7 = 0; i7 < length; i7 += 3) {
                int y = y(i7);
                int i8 = iArr[i7];
                switch ((y & 267386880) >>> 20) {
                    case 0:
                        if (r(i7, obj)) {
                            long doubleToRawLongBits = Double.doubleToRawLongBits(nrf.c.t(y & 1048575, obj));
                            qafVar.c(i8, 1);
                            qafVar.j(doubleToRawLongBits);
                            break;
                        } else {
                            break;
                        }
                    case 1:
                        if (r(i7, obj)) {
                            int floatToRawIntBits = Float.floatToRawIntBits(nrf.c.r(y & 1048575, obj));
                            qafVar.c(i8, 5);
                            qafVar.l(floatToRawIntBits);
                            break;
                        } else {
                            break;
                        }
                    case 2:
                        if (r(i7, obj)) {
                            long g = nrf.g(y & 1048575, obj);
                            qafVar.c(i8, 0);
                            qafVar.d(g);
                            break;
                        } else {
                            break;
                        }
                    case 3:
                        if (r(i7, obj)) {
                            long g2 = nrf.g(y & 1048575, obj);
                            qafVar.c(i8, 0);
                            qafVar.d(g2);
                            break;
                        } else {
                            break;
                        }
                    case 4:
                        if (r(i7, obj)) {
                            int b = nrf.b(y & 1048575, obj);
                            qafVar.c(i8, 0);
                            qafVar.b(b);
                            break;
                        } else {
                            break;
                        }
                    case 5:
                        if (r(i7, obj)) {
                            long g3 = nrf.g(y & 1048575, obj);
                            qafVar.c(i8, 1);
                            qafVar.j(g3);
                            break;
                        } else {
                            break;
                        }
                    case 6:
                        if (r(i7, obj)) {
                            int b2 = nrf.b(y & 1048575, obj);
                            qafVar.c(i8, 5);
                            qafVar.l(b2);
                            break;
                        } else {
                            break;
                        }
                    case 7:
                        if (r(i7, obj)) {
                            boolean q = nrf.c.q(y & 1048575, obj);
                            qafVar.c(i8, 0);
                            qafVar.a(q ? (byte) 1 : (byte) 0);
                            break;
                        } else {
                            break;
                        }
                    case 8:
                        if (r(i7, obj)) {
                            n(i8, nrf.l(obj, y & 1048575), yceVar);
                            break;
                        } else {
                            break;
                        }
                    case 9:
                        if (r(i7, obj)) {
                            yceVar.g(i8, nrf.l(obj, y & 1048575), m(i7));
                            break;
                        } else {
                            break;
                        }
                    case 10:
                        if (r(i7, obj)) {
                            yceVar.h(i8, (x9f) nrf.l(obj, y & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 11:
                        if (r(i7, obj)) {
                            int b3 = nrf.b(y & 1048575, obj);
                            qafVar.c(i8, 0);
                            qafVar.g(b3);
                            break;
                        } else {
                            break;
                        }
                    case 12:
                        if (r(i7, obj)) {
                            int b4 = nrf.b(y & 1048575, obj);
                            qafVar.c(i8, 0);
                            qafVar.b(b4);
                            break;
                        } else {
                            break;
                        }
                    case 13:
                        if (r(i7, obj)) {
                            int b5 = nrf.b(y & 1048575, obj);
                            qafVar.c(i8, 5);
                            qafVar.l(b5);
                            break;
                        } else {
                            break;
                        }
                    case 14:
                        if (r(i7, obj)) {
                            long g4 = nrf.g(y & 1048575, obj);
                            qafVar.c(i8, 1);
                            qafVar.j(g4);
                            break;
                        } else {
                            break;
                        }
                    case 15:
                        if (r(i7, obj)) {
                            int b6 = nrf.b(y & 1048575, obj);
                            qafVar.c(i8, 0);
                            qafVar.g((b6 << 1) ^ (b6 >> 31));
                            break;
                        } else {
                            break;
                        }
                    case 16:
                        if (r(i7, obj)) {
                            long g5 = nrf.g(y & 1048575, obj);
                            qafVar.c(i8, 0);
                            qafVar.d((g5 << 1) ^ (g5 >> 63));
                            break;
                        } else {
                            break;
                        }
                    case 17:
                        if (r(i7, obj)) {
                            yceVar.i(i8, nrf.l(obj, y & 1048575), m(i7));
                            break;
                        } else {
                            break;
                        }
                    case 18:
                        jof.g(i8, (List) nrf.l(obj, y & 1048575), yceVar, false);
                        break;
                    case 19:
                        jof.n(i8, (List) nrf.l(obj, y & 1048575), yceVar, false);
                        break;
                    case 20:
                        jof.q(i8, (List) nrf.l(obj, y & 1048575), yceVar, false);
                        break;
                    case 21:
                        jof.s(i8, (List) nrf.l(obj, y & 1048575), yceVar, false);
                        break;
                    case 22:
                        jof.B(i8, (List) nrf.l(obj, y & 1048575), yceVar, false);
                        break;
                    case 23:
                        jof.w(i8, (List) nrf.l(obj, y & 1048575), yceVar, false);
                        break;
                    case 24:
                        jof.G(i8, (List) nrf.l(obj, y & 1048575), yceVar, false);
                        break;
                    case 25:
                        jof.J(i8, (List) nrf.l(obj, y & 1048575), yceVar, false);
                        break;
                    case 26:
                        jof.e(i8, (List) nrf.l(obj, y & 1048575), yceVar);
                        break;
                    case 27:
                        jof.f(i8, (List) nrf.l(obj, y & 1048575), yceVar, m(i7));
                        break;
                    case 28:
                        jof.l(i8, (List) nrf.l(obj, y & 1048575), yceVar);
                        break;
                    case 29:
                        jof.E(i8, (List) nrf.l(obj, y & 1048575), yceVar, false);
                        break;
                    case v28.S /* 30 */:
                        jof.I(i8, (List) nrf.l(obj, y & 1048575), yceVar, false);
                        break;
                    case 31:
                        jof.H(i8, (List) nrf.l(obj, y & 1048575), yceVar, false);
                        break;
                    case 32:
                        jof.y(i8, (List) nrf.l(obj, y & 1048575), yceVar, false);
                        break;
                    case 33:
                        jof.F(i8, (List) nrf.l(obj, y & 1048575), yceVar, false);
                        break;
                    case 34:
                        jof.u(i8, (List) nrf.l(obj, y & 1048575), yceVar, false);
                        break;
                    case 35:
                        jof.g(i8, (List) nrf.l(obj, y & 1048575), yceVar, true);
                        break;
                    case 36:
                        jof.n(i8, (List) nrf.l(obj, y & 1048575), yceVar, true);
                        break;
                    case 37:
                        jof.q(i8, (List) nrf.l(obj, y & 1048575), yceVar, true);
                        break;
                    case 38:
                        jof.s(i8, (List) nrf.l(obj, y & 1048575), yceVar, true);
                        break;
                    case 39:
                        jof.B(i8, (List) nrf.l(obj, y & 1048575), yceVar, true);
                        break;
                    case 40:
                        jof.w(i8, (List) nrf.l(obj, y & 1048575), yceVar, true);
                        break;
                    case 41:
                        jof.G(i8, (List) nrf.l(obj, y & 1048575), yceVar, true);
                        break;
                    case 42:
                        jof.J(i8, (List) nrf.l(obj, y & 1048575), yceVar, true);
                        break;
                    case 43:
                        jof.E(i8, (List) nrf.l(obj, y & 1048575), yceVar, true);
                        break;
                    case 44:
                        jof.I(i8, (List) nrf.l(obj, y & 1048575), yceVar, true);
                        break;
                    case 45:
                        jof.H(i8, (List) nrf.l(obj, y & 1048575), yceVar, true);
                        break;
                    case 46:
                        jof.y(i8, (List) nrf.l(obj, y & 1048575), yceVar, true);
                        break;
                    case 47:
                        jof.F(i8, (List) nrf.l(obj, y & 1048575), yceVar, true);
                        break;
                    case 48:
                        jof.u(i8, (List) nrf.l(obj, y & 1048575), yceVar, true);
                        break;
                    case 49:
                        jof.m(i8, (List) nrf.l(obj, y & 1048575), yceVar, m(i7));
                        break;
                    case 50:
                        if (nrf.l(obj, y & 1048575) != null) {
                            Object t = t(i7);
                            nkfVar.getClass();
                            if (t == null) {
                                throw new NoSuchMethodError();
                            }
                            qac.n();
                            return;
                        }
                        break;
                    case v28.n0 /* 51 */:
                        if (q(i8, i7, obj)) {
                            long doubleToRawLongBits2 = Double.doubleToRawLongBits(((Double) nrf.l(obj, y & 1048575)).doubleValue());
                            qafVar.c(i8, 1);
                            qafVar.j(doubleToRawLongBits2);
                            break;
                        } else {
                            break;
                        }
                    case v28.o0 /* 52 */:
                        if (q(i8, i7, obj)) {
                            int floatToRawIntBits2 = Float.floatToRawIntBits(((Float) nrf.l(obj, y & 1048575)).floatValue());
                            qafVar.c(i8, 5);
                            qafVar.l(floatToRawIntBits2);
                            break;
                        } else {
                            break;
                        }
                    case v28.p0 /* 53 */:
                        if (q(i8, i7, obj)) {
                            long A = A(y & 1048575, obj);
                            qafVar.c(i8, 0);
                            qafVar.d(A);
                            break;
                        } else {
                            break;
                        }
                    case v28.q0 /* 54 */:
                        if (q(i8, i7, obj)) {
                            long A2 = A(y & 1048575, obj);
                            qafVar.c(i8, 0);
                            qafVar.d(A2);
                            break;
                        } else {
                            break;
                        }
                    case v28.r0 /* 55 */:
                        if (q(i8, i7, obj)) {
                            int z2 = z(y & 1048575, obj);
                            qafVar.c(i8, 0);
                            qafVar.b(z2);
                            break;
                        } else {
                            break;
                        }
                    case 56:
                        if (q(i8, i7, obj)) {
                            long A3 = A(y & 1048575, obj);
                            qafVar.c(i8, 1);
                            qafVar.j(A3);
                            break;
                        } else {
                            break;
                        }
                    case v28.t0 /* 57 */:
                        if (q(i8, i7, obj)) {
                            int z3 = z(y & 1048575, obj);
                            qafVar.c(i8, 5);
                            qafVar.l(z3);
                            break;
                        } else {
                            break;
                        }
                    case v28.u0 /* 58 */:
                        if (q(i8, i7, obj)) {
                            boolean booleanValue = ((Boolean) nrf.l(obj, y & 1048575)).booleanValue();
                            qafVar.c(i8, 0);
                            qafVar.a(booleanValue ? (byte) 1 : (byte) 0);
                            break;
                        } else {
                            break;
                        }
                    case v28.v0 /* 59 */:
                        if (q(i8, i7, obj)) {
                            n(i8, nrf.l(obj, y & 1048575), yceVar);
                            break;
                        } else {
                            break;
                        }
                    case v28.w0 /* 60 */:
                        if (q(i8, i7, obj)) {
                            yceVar.g(i8, nrf.l(obj, y & 1048575), m(i7));
                            break;
                        } else {
                            break;
                        }
                    case v28.x0 /* 61 */:
                        if (q(i8, i7, obj)) {
                            yceVar.h(i8, (x9f) nrf.l(obj, y & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case v28.y0 /* 62 */:
                        if (q(i8, i7, obj)) {
                            int z4 = z(y & 1048575, obj);
                            qafVar.c(i8, 0);
                            qafVar.g(z4);
                            break;
                        } else {
                            break;
                        }
                    case v28.z0 /* 63 */:
                        if (q(i8, i7, obj)) {
                            int z5 = z(y & 1048575, obj);
                            qafVar.c(i8, 0);
                            qafVar.b(z5);
                            break;
                        } else {
                            break;
                        }
                    case 64:
                        if (q(i8, i7, obj)) {
                            int z6 = z(y & 1048575, obj);
                            qafVar.c(i8, 5);
                            qafVar.l(z6);
                            break;
                        } else {
                            break;
                        }
                    case 65:
                        if (q(i8, i7, obj)) {
                            long A4 = A(y & 1048575, obj);
                            qafVar.c(i8, 1);
                            qafVar.j(A4);
                            break;
                        } else {
                            break;
                        }
                    case v28.C0 /* 66 */:
                        if (q(i8, i7, obj)) {
                            int z7 = z(y & 1048575, obj);
                            qafVar.c(i8, 0);
                            qafVar.g((z7 << 1) ^ (z7 >> 31));
                            break;
                        } else {
                            break;
                        }
                    case v28.D0 /* 67 */:
                        if (q(i8, i7, obj)) {
                            long A5 = A(y & 1048575, obj);
                            qafVar.c(i8, 0);
                            qafVar.d((A5 << 1) ^ (A5 >> 63));
                            break;
                        } else {
                            break;
                        }
                    case v28.E0 /* 68 */:
                        if (q(i8, i7, obj)) {
                            yceVar.i(i8, nrf.l(obj, y & 1048575), m(i7));
                            break;
                        } else {
                            break;
                        }
                }
            }
            qqfVar.getClass();
            ((sef) obj).zzb.c(yceVar);
            return;
        }
        int length2 = iArr.length;
        int i9 = 0;
        int i10 = 0;
        int i11 = 1048575;
        while (i9 < length2) {
            int y2 = y(i9);
            int i12 = iArr[i9];
            int i13 = i6;
            int i14 = (y2 & 267386880) >>> 20;
            int i15 = i5;
            Unsafe unsafe = o;
            if (i14 <= 17) {
                int i16 = iArr[i9 + 2];
                i = length2;
                int i17 = i16 & i13;
                if (i17 != i11) {
                    i10 = unsafe.getInt(obj, i17);
                    i11 = i17;
                }
                i2 = i15 << (i16 >>> 20);
            } else {
                i = length2;
                i2 = 0;
            }
            int i18 = i2;
            qqf qqfVar2 = qqfVar;
            long j = y2 & i13;
            switch (i14) {
                case 0:
                    if ((i10 & i18) != 0) {
                        long doubleToRawLongBits3 = Double.doubleToRawLongBits(nrf.c.t(j, obj));
                        i3 = 1;
                        qafVar.c(i12, 1);
                        qafVar.j(doubleToRawLongBits3);
                        i9 += 3;
                        qqfVar = qqfVar2;
                        i5 = i3;
                        i6 = i13;
                        length2 = i;
                    }
                    i3 = 1;
                    i9 += 3;
                    qqfVar = qqfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 1:
                    if ((i10 & i18) != 0) {
                        int floatToRawIntBits3 = Float.floatToRawIntBits(nrf.c.r(j, obj));
                        qafVar.c(i12, 5);
                        qafVar.l(floatToRawIntBits3);
                    }
                    i3 = 1;
                    i9 += 3;
                    qqfVar = qqfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 2:
                    if ((i10 & i18) != 0) {
                        long j2 = unsafe.getLong(obj, j);
                        qafVar.c(i12, 0);
                        qafVar.d(j2);
                    }
                    i3 = 1;
                    i9 += 3;
                    qqfVar = qqfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 3:
                    if ((i10 & i18) != 0) {
                        long j3 = unsafe.getLong(obj, j);
                        qafVar.c(i12, 0);
                        qafVar.d(j3);
                    }
                    i3 = 1;
                    i9 += 3;
                    qqfVar = qqfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 4:
                    if ((i10 & i18) != 0) {
                        int i19 = unsafe.getInt(obj, j);
                        qafVar.c(i12, 0);
                        qafVar.b(i19);
                    }
                    i3 = 1;
                    i9 += 3;
                    qqfVar = qqfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 5:
                    if ((i10 & i18) != 0) {
                        long j4 = unsafe.getLong(obj, j);
                        qafVar.c(i12, 1);
                        qafVar.j(j4);
                    }
                    i3 = 1;
                    i9 += 3;
                    qqfVar = qqfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 6:
                    if ((i10 & i18) != 0) {
                        int i20 = unsafe.getInt(obj, j);
                        qafVar.c(i12, 5);
                        qafVar.l(i20);
                    }
                    i3 = 1;
                    i9 += 3;
                    qqfVar = qqfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 7:
                    if ((i10 & i18) != 0) {
                        boolean q2 = nrf.c.q(j, obj);
                        qafVar.c(i12, 0);
                        qafVar.a(q2 ? (byte) 1 : (byte) 0);
                    }
                    i3 = 1;
                    i9 += 3;
                    qqfVar = qqfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 8:
                    if ((i10 & i18) != 0) {
                        n(i12, unsafe.getObject(obj, j), yceVar);
                    }
                    i3 = 1;
                    i9 += 3;
                    qqfVar = qqfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 9:
                    if ((i10 & i18) != 0) {
                        yceVar.g(i12, unsafe.getObject(obj, j), m(i9));
                    }
                    i3 = 1;
                    i9 += 3;
                    qqfVar = qqfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 10:
                    if ((i10 & i18) != 0) {
                        yceVar.h(i12, (x9f) unsafe.getObject(obj, j));
                    }
                    i3 = 1;
                    i9 += 3;
                    qqfVar = qqfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 11:
                    if ((i10 & i18) != 0) {
                        int i21 = unsafe.getInt(obj, j);
                        qafVar.c(i12, 0);
                        qafVar.g(i21);
                    }
                    i3 = 1;
                    i9 += 3;
                    qqfVar = qqfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 12:
                    if ((i10 & i18) != 0) {
                        int i22 = unsafe.getInt(obj, j);
                        qafVar.c(i12, 0);
                        qafVar.b(i22);
                    }
                    i3 = 1;
                    i9 += 3;
                    qqfVar = qqfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 13:
                    if ((i10 & i18) != 0) {
                        int i23 = unsafe.getInt(obj, j);
                        qafVar.c(i12, 5);
                        qafVar.l(i23);
                    }
                    i3 = 1;
                    i9 += 3;
                    qqfVar = qqfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 14:
                    if ((i10 & i18) != 0) {
                        long j5 = unsafe.getLong(obj, j);
                        qafVar.c(i12, 1);
                        qafVar.j(j5);
                    }
                    i3 = 1;
                    i9 += 3;
                    qqfVar = qqfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 15:
                    if ((i10 & i18) != 0) {
                        int i24 = unsafe.getInt(obj, j);
                        qafVar.c(i12, 0);
                        qafVar.g((i24 << 1) ^ (i24 >> 31));
                    }
                    i3 = 1;
                    i9 += 3;
                    qqfVar = qqfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 16:
                    if ((i10 & i18) != 0) {
                        long j6 = unsafe.getLong(obj, j);
                        qafVar.c(i12, 0);
                        qafVar.d((j6 << 1) ^ (j6 >> 63));
                    }
                    i3 = 1;
                    i9 += 3;
                    qqfVar = qqfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 17:
                    if ((i10 & i18) != 0) {
                        yceVar.i(i12, unsafe.getObject(obj, j), m(i9));
                    }
                    i3 = 1;
                    i9 += 3;
                    qqfVar = qqfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 18:
                    jof.g(iArr[i9], (List) unsafe.getObject(obj, j), yceVar, false);
                    i3 = 1;
                    i9 += 3;
                    qqfVar = qqfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 19:
                    jof.n(iArr[i9], (List) unsafe.getObject(obj, j), yceVar, false);
                    i3 = 1;
                    i9 += 3;
                    qqfVar = qqfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 20:
                    jof.q(iArr[i9], (List) unsafe.getObject(obj, j), yceVar, false);
                    i3 = 1;
                    i9 += 3;
                    qqfVar = qqfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 21:
                    jof.s(iArr[i9], (List) unsafe.getObject(obj, j), yceVar, false);
                    i3 = 1;
                    i9 += 3;
                    qqfVar = qqfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 22:
                    jof.B(iArr[i9], (List) unsafe.getObject(obj, j), yceVar, false);
                    i3 = 1;
                    i9 += 3;
                    qqfVar = qqfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 23:
                    jof.w(iArr[i9], (List) unsafe.getObject(obj, j), yceVar, false);
                    i3 = 1;
                    i9 += 3;
                    qqfVar = qqfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 24:
                    jof.G(iArr[i9], (List) unsafe.getObject(obj, j), yceVar, false);
                    i3 = 1;
                    i9 += 3;
                    qqfVar = qqfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 25:
                    jof.J(iArr[i9], (List) unsafe.getObject(obj, j), yceVar, false);
                    i3 = 1;
                    i9 += 3;
                    qqfVar = qqfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 26:
                    jof.e(iArr[i9], (List) unsafe.getObject(obj, j), yceVar);
                    i3 = 1;
                    i9 += 3;
                    qqfVar = qqfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 27:
                    jof.f(iArr[i9], (List) unsafe.getObject(obj, j), yceVar, m(i9));
                    i3 = 1;
                    i9 += 3;
                    qqfVar = qqfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 28:
                    jof.l(iArr[i9], (List) unsafe.getObject(obj, j), yceVar);
                    i3 = 1;
                    i9 += 3;
                    qqfVar = qqfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 29:
                    jof.E(iArr[i9], (List) unsafe.getObject(obj, j), yceVar, false);
                    i3 = 1;
                    i9 += 3;
                    qqfVar = qqfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case v28.S /* 30 */:
                    jof.I(iArr[i9], (List) unsafe.getObject(obj, j), yceVar, false);
                    i3 = 1;
                    i9 += 3;
                    qqfVar = qqfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 31:
                    jof.H(iArr[i9], (List) unsafe.getObject(obj, j), yceVar, false);
                    i3 = 1;
                    i9 += 3;
                    qqfVar = qqfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 32:
                    jof.y(iArr[i9], (List) unsafe.getObject(obj, j), yceVar, false);
                    i3 = 1;
                    i9 += 3;
                    qqfVar = qqfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 33:
                    jof.F(iArr[i9], (List) unsafe.getObject(obj, j), yceVar, false);
                    i3 = 1;
                    i9 += 3;
                    qqfVar = qqfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 34:
                    jof.u(iArr[i9], (List) unsafe.getObject(obj, j), yceVar, false);
                    i3 = 1;
                    i9 += 3;
                    qqfVar = qqfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 35:
                    boolean z8 = i15;
                    jof.g(iArr[i9], (List) unsafe.getObject(obj, j), yceVar, z8);
                    i4 = z8;
                    i3 = i4;
                    i9 += 3;
                    qqfVar = qqfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 36:
                    boolean z9 = i15;
                    jof.n(iArr[i9], (List) unsafe.getObject(obj, j), yceVar, z9);
                    i4 = z9;
                    i3 = i4;
                    i9 += 3;
                    qqfVar = qqfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 37:
                    boolean z10 = i15;
                    jof.q(iArr[i9], (List) unsafe.getObject(obj, j), yceVar, z10);
                    i4 = z10;
                    i3 = i4;
                    i9 += 3;
                    qqfVar = qqfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 38:
                    boolean z11 = i15;
                    jof.s(iArr[i9], (List) unsafe.getObject(obj, j), yceVar, z11);
                    i4 = z11;
                    i3 = i4;
                    i9 += 3;
                    qqfVar = qqfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 39:
                    boolean z12 = i15;
                    jof.B(iArr[i9], (List) unsafe.getObject(obj, j), yceVar, z12);
                    i4 = z12;
                    i3 = i4;
                    i9 += 3;
                    qqfVar = qqfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 40:
                    boolean z13 = i15;
                    jof.w(iArr[i9], (List) unsafe.getObject(obj, j), yceVar, z13);
                    i4 = z13;
                    i3 = i4;
                    i9 += 3;
                    qqfVar = qqfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 41:
                    boolean z14 = i15;
                    jof.G(iArr[i9], (List) unsafe.getObject(obj, j), yceVar, z14);
                    i4 = z14;
                    i3 = i4;
                    i9 += 3;
                    qqfVar = qqfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 42:
                    boolean z15 = i15;
                    jof.J(iArr[i9], (List) unsafe.getObject(obj, j), yceVar, z15);
                    i4 = z15;
                    i3 = i4;
                    i9 += 3;
                    qqfVar = qqfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 43:
                    boolean z16 = i15;
                    jof.E(iArr[i9], (List) unsafe.getObject(obj, j), yceVar, z16);
                    i4 = z16;
                    i3 = i4;
                    i9 += 3;
                    qqfVar = qqfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 44:
                    boolean z17 = i15;
                    jof.I(iArr[i9], (List) unsafe.getObject(obj, j), yceVar, z17);
                    i4 = z17;
                    i3 = i4;
                    i9 += 3;
                    qqfVar = qqfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 45:
                    boolean z18 = i15;
                    jof.H(iArr[i9], (List) unsafe.getObject(obj, j), yceVar, z18);
                    i4 = z18;
                    i3 = i4;
                    i9 += 3;
                    qqfVar = qqfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 46:
                    boolean z19 = i15;
                    jof.y(iArr[i9], (List) unsafe.getObject(obj, j), yceVar, z19);
                    i4 = z19;
                    i3 = i4;
                    i9 += 3;
                    qqfVar = qqfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 47:
                    boolean z20 = i15;
                    jof.F(iArr[i9], (List) unsafe.getObject(obj, j), yceVar, z20);
                    i4 = z20;
                    i3 = i4;
                    i9 += 3;
                    qqfVar = qqfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 48:
                    i4 = 1;
                    jof.u(iArr[i9], (List) unsafe.getObject(obj, j), yceVar, true);
                    i3 = i4;
                    i9 += 3;
                    qqfVar = qqfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 49:
                    jof.m(iArr[i9], (List) unsafe.getObject(obj, j), yceVar, m(i9));
                    i3 = 1;
                    i9 += 3;
                    qqfVar = qqfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 50:
                    if (unsafe.getObject(obj, j) != null) {
                        Object t2 = t(i9);
                        nkfVar.getClass();
                        if (t2 == null) {
                            throw new NoSuchMethodError();
                        }
                        qac.n();
                        return;
                    }
                    i3 = 1;
                    i9 += 3;
                    qqfVar = qqfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case v28.n0 /* 51 */:
                    if (q(i12, i9, obj)) {
                        long doubleToRawLongBits4 = Double.doubleToRawLongBits(((Double) nrf.l(obj, j)).doubleValue());
                        qafVar.c(i12, 1);
                        qafVar.j(doubleToRawLongBits4);
                    }
                    i3 = 1;
                    i9 += 3;
                    qqfVar = qqfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case v28.o0 /* 52 */:
                    if (q(i12, i9, obj)) {
                        int floatToRawIntBits4 = Float.floatToRawIntBits(((Float) nrf.l(obj, j)).floatValue());
                        qafVar.c(i12, 5);
                        qafVar.l(floatToRawIntBits4);
                    }
                    i3 = 1;
                    i9 += 3;
                    qqfVar = qqfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case v28.p0 /* 53 */:
                    if (q(i12, i9, obj)) {
                        long A6 = A(j, obj);
                        qafVar.c(i12, 0);
                        qafVar.d(A6);
                    }
                    i3 = 1;
                    i9 += 3;
                    qqfVar = qqfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case v28.q0 /* 54 */:
                    if (q(i12, i9, obj)) {
                        long A7 = A(j, obj);
                        qafVar.c(i12, 0);
                        qafVar.d(A7);
                    }
                    i3 = 1;
                    i9 += 3;
                    qqfVar = qqfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case v28.r0 /* 55 */:
                    if (q(i12, i9, obj)) {
                        int z21 = z(j, obj);
                        qafVar.c(i12, 0);
                        qafVar.b(z21);
                    }
                    i3 = 1;
                    i9 += 3;
                    qqfVar = qqfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 56:
                    if (q(i12, i9, obj)) {
                        long A8 = A(j, obj);
                        qafVar.c(i12, 1);
                        qafVar.j(A8);
                    }
                    i3 = 1;
                    i9 += 3;
                    qqfVar = qqfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case v28.t0 /* 57 */:
                    if (q(i12, i9, obj)) {
                        int z22 = z(j, obj);
                        qafVar.c(i12, 5);
                        qafVar.l(z22);
                    }
                    i3 = 1;
                    i9 += 3;
                    qqfVar = qqfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case v28.u0 /* 58 */:
                    if (q(i12, i9, obj)) {
                        boolean booleanValue2 = ((Boolean) nrf.l(obj, j)).booleanValue();
                        qafVar.c(i12, 0);
                        qafVar.a(booleanValue2 ? (byte) 1 : (byte) 0);
                    }
                    i3 = 1;
                    i9 += 3;
                    qqfVar = qqfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case v28.v0 /* 59 */:
                    if (q(i12, i9, obj)) {
                        n(i12, unsafe.getObject(obj, j), yceVar);
                    }
                    i3 = 1;
                    i9 += 3;
                    qqfVar = qqfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case v28.w0 /* 60 */:
                    if (q(i12, i9, obj)) {
                        yceVar.g(i12, unsafe.getObject(obj, j), m(i9));
                    }
                    i3 = 1;
                    i9 += 3;
                    qqfVar = qqfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case v28.x0 /* 61 */:
                    if (q(i12, i9, obj)) {
                        yceVar.h(i12, (x9f) unsafe.getObject(obj, j));
                    }
                    i3 = 1;
                    i9 += 3;
                    qqfVar = qqfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case v28.y0 /* 62 */:
                    if (q(i12, i9, obj)) {
                        int z23 = z(j, obj);
                        qafVar.c(i12, 0);
                        qafVar.g(z23);
                    }
                    i3 = 1;
                    i9 += 3;
                    qqfVar = qqfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case v28.z0 /* 63 */:
                    if (q(i12, i9, obj)) {
                        int z24 = z(j, obj);
                        qafVar.c(i12, 0);
                        qafVar.b(z24);
                    }
                    i3 = 1;
                    i9 += 3;
                    qqfVar = qqfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 64:
                    if (q(i12, i9, obj)) {
                        int z25 = z(j, obj);
                        qafVar.c(i12, 5);
                        qafVar.l(z25);
                    }
                    i3 = 1;
                    i9 += 3;
                    qqfVar = qqfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case 65:
                    if (q(i12, i9, obj)) {
                        long A9 = A(j, obj);
                        qafVar.c(i12, i15);
                        qafVar.j(A9);
                    }
                    i3 = 1;
                    i9 += 3;
                    qqfVar = qqfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case v28.C0 /* 66 */:
                    if (q(i12, i9, obj)) {
                        int z26 = z(j, obj);
                        qafVar.c(i12, 0);
                        qafVar.g((z26 << 1) ^ (z26 >> 31));
                    }
                    i3 = i15;
                    i9 += 3;
                    qqfVar = qqfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case v28.D0 /* 67 */:
                    if (q(i12, i9, obj)) {
                        long A10 = A(j, obj);
                        qafVar.c(i12, 0);
                        qafVar.d((A10 << i15) ^ (A10 >> 63));
                    }
                    i3 = i15;
                    i9 += 3;
                    qqfVar = qqfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                case v28.E0 /* 68 */:
                    if (q(i12, i9, obj)) {
                        yceVar.i(i12, unsafe.getObject(obj, j), m(i9));
                    }
                    i3 = i15;
                    i9 += 3;
                    qqfVar = qqfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
                default:
                    i3 = i15;
                    i9 += 3;
                    qqfVar = qqfVar2;
                    i5 = i3;
                    i6 = i13;
                    length2 = i;
            }
        }
        qqfVar.getClass();
        ((sef) obj).zzb.c(yceVar);
    }

    @Override // bof
    public final void e(sef sefVar, sef sefVar2) {
        sef sefVar3;
        sefVar2.getClass();
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i >= iArr.length) {
                jof.h(this.l, sefVar, sefVar2);
                return;
            }
            int y = y(i);
            long j = y & 1048575;
            int i2 = iArr[i];
            switch ((y & 267386880) >>> 20) {
                case 0:
                    sefVar3 = sefVar;
                    if (!r(i, sefVar2)) {
                        break;
                    } else {
                        duc ducVar = nrf.c;
                        ducVar.m(sefVar3, j, ducVar.t(j, sefVar2));
                        u(sefVar3, i);
                        continue;
                    }
                case 1:
                    sefVar3 = sefVar;
                    if (r(i, sefVar2)) {
                        duc ducVar2 = nrf.c;
                        ducVar2.n(sefVar3, j, ducVar2.r(j, sefVar2));
                        u(sefVar3, i);
                        break;
                    } else {
                        continue;
                    }
                case 2:
                    sefVar3 = sefVar;
                    if (r(i, sefVar2)) {
                        nrf.c.a.putLong(sefVar3, j, nrf.g(j, sefVar2));
                        u(sefVar3, i);
                        break;
                    } else {
                        continue;
                    }
                case 3:
                    sefVar3 = sefVar;
                    if (r(i, sefVar2)) {
                        nrf.c.a.putLong(sefVar3, j, nrf.g(j, sefVar2));
                        u(sefVar3, i);
                        break;
                    } else {
                        continue;
                    }
                case 4:
                    sefVar3 = sefVar;
                    if (r(i, sefVar2)) {
                        nrf.c(j, sefVar3, nrf.b(j, sefVar2));
                        u(sefVar3, i);
                        break;
                    } else {
                        continue;
                    }
                case 5:
                    sefVar3 = sefVar;
                    if (r(i, sefVar2)) {
                        nrf.c.a.putLong(sefVar3, j, nrf.g(j, sefVar2));
                        u(sefVar3, i);
                        break;
                    } else {
                        continue;
                    }
                case 6:
                    sefVar3 = sefVar;
                    if (r(i, sefVar2)) {
                        nrf.c(j, sefVar3, nrf.b(j, sefVar2));
                        u(sefVar3, i);
                        break;
                    } else {
                        continue;
                    }
                case 7:
                    sefVar3 = sefVar;
                    if (r(i, sefVar2)) {
                        duc ducVar3 = nrf.c;
                        ducVar3.o(sefVar3, j, ducVar3.q(j, sefVar2));
                        u(sefVar3, i);
                        break;
                    } else {
                        continue;
                    }
                case 8:
                    sefVar3 = sefVar;
                    if (r(i, sefVar2)) {
                        nrf.d(j, sefVar3, nrf.l(sefVar2, j));
                        u(sefVar3, i);
                        break;
                    } else {
                        continue;
                    }
                case 9:
                    sefVar3 = sefVar;
                    p(sefVar3, sefVar2, i);
                    continue;
                case 10:
                    sefVar3 = sefVar;
                    if (r(i, sefVar2)) {
                        nrf.d(j, sefVar3, nrf.l(sefVar2, j));
                        u(sefVar3, i);
                        break;
                    } else {
                        continue;
                    }
                case 11:
                    sefVar3 = sefVar;
                    if (r(i, sefVar2)) {
                        nrf.c(j, sefVar3, nrf.b(j, sefVar2));
                        u(sefVar3, i);
                        break;
                    } else {
                        continue;
                    }
                case 12:
                    sefVar3 = sefVar;
                    if (r(i, sefVar2)) {
                        nrf.c(j, sefVar3, nrf.b(j, sefVar2));
                        u(sefVar3, i);
                        break;
                    } else {
                        continue;
                    }
                case 13:
                    sefVar3 = sefVar;
                    if (r(i, sefVar2)) {
                        nrf.c(j, sefVar3, nrf.b(j, sefVar2));
                        u(sefVar3, i);
                        break;
                    } else {
                        continue;
                    }
                case 14:
                    sefVar3 = sefVar;
                    if (r(i, sefVar2)) {
                        nrf.c.a.putLong(sefVar3, j, nrf.g(j, sefVar2));
                        u(sefVar3, i);
                        break;
                    } else {
                        continue;
                    }
                case 15:
                    sefVar3 = sefVar;
                    if (r(i, sefVar2)) {
                        nrf.c(j, sefVar3, nrf.b(j, sefVar2));
                        u(sefVar3, i);
                        break;
                    } else {
                        continue;
                    }
                case 16:
                    if (r(i, sefVar2)) {
                        sefVar3 = sefVar;
                        nrf.c.a.putLong(sefVar3, j, nrf.g(j, sefVar2));
                        u(sefVar3, i);
                        break;
                    }
                    break;
                case 17:
                    p(sefVar, sefVar2, i);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case v28.S /* 30 */:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    this.k.a(sefVar, sefVar2, j);
                    break;
                case 50:
                    Class cls = jof.a;
                    Object l = nrf.l(sefVar, j);
                    Object l2 = nrf.l(sefVar2, j);
                    this.m.getClass();
                    nrf.d(j, sefVar, nkf.a(l, l2));
                    break;
                case v28.n0 /* 51 */:
                case v28.o0 /* 52 */:
                case v28.p0 /* 53 */:
                case v28.q0 /* 54 */:
                case v28.r0 /* 55 */:
                case 56:
                case v28.t0 /* 57 */:
                case v28.u0 /* 58 */:
                case v28.v0 /* 59 */:
                    if (q(i2, i, sefVar2)) {
                        nrf.d(j, sefVar, nrf.l(sefVar2, j));
                        nrf.c(iArr[i + 2] & 1048575, sefVar, i2);
                        break;
                    }
                    break;
                case v28.w0 /* 60 */:
                    v(sefVar, sefVar2, i);
                    break;
                case v28.x0 /* 61 */:
                case v28.y0 /* 62 */:
                case v28.z0 /* 63 */:
                case 64:
                case 65:
                case v28.C0 /* 66 */:
                case v28.D0 /* 67 */:
                    if (q(i2, i, sefVar2)) {
                        nrf.d(j, sefVar, nrf.l(sefVar2, j));
                        nrf.c(iArr[i + 2] & 1048575, sefVar, i2);
                        break;
                    }
                    break;
                case v28.E0 /* 68 */:
                    v(sefVar, sefVar2, i);
                    break;
            }
            sefVar3 = sefVar;
            i += 3;
            sefVar = sefVar3;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x006a, code lost:
    
        if (jof.i(nrf.l(r12, r7), nrf.l(r13, r7)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x007e, code lost:
    
        if (nrf.g(r7, r12) == nrf.g(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0090, code lost:
    
        if (nrf.b(r7, r12) == nrf.b(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00a4, code lost:
    
        if (nrf.g(r7, r12) == nrf.g(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00b6, code lost:
    
        if (nrf.b(r7, r12) == nrf.b(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00c8, code lost:
    
        if (nrf.b(r7, r12) == nrf.b(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00da, code lost:
    
        if (nrf.b(r7, r12) == nrf.b(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00f0, code lost:
    
        if (jof.i(nrf.l(r12, r7), nrf.l(r13, r7)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0106, code lost:
    
        if (jof.i(nrf.l(r12, r7), nrf.l(r13, r7)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x011c, code lost:
    
        if (jof.i(nrf.l(r12, r7), nrf.l(r13, r7)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0130, code lost:
    
        if (r5.q(r7, r12) != r5.q(r7, r13)) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0142, code lost:
    
        if (nrf.b(r7, r12) == nrf.b(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0156, code lost:
    
        if (nrf.g(r7, r12) == nrf.g(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0168, code lost:
    
        if (nrf.b(r7, r12) == nrf.b(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x017b, code lost:
    
        if (nrf.g(r7, r12) == nrf.g(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x018e, code lost:
    
        if (nrf.g(r7, r12) == nrf.g(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01a9, code lost:
    
        if (java.lang.Float.floatToIntBits(r5.r(r7, r12)) != java.lang.Float.floatToIntBits(r5.r(r7, r13))) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x01c6, code lost:
    
        if (java.lang.Double.doubleToLongBits(r5.t(r7, r12)) != java.lang.Double.doubleToLongBits(r5.t(r7, r13))) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0038, code lost:
    
        if (jof.i(nrf.l(r12, r7), nrf.l(r13, r7)) != false) goto L105;
     */
    @Override // bof
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean f(sef sefVar, sef sefVar2) {
        int[] iArr = this.a;
        int length = iArr.length;
        int i = 0;
        while (true) {
            boolean z = true;
            if (i < length) {
                int y = y(i);
                long j = y & 1048575;
                switch ((y & 267386880) >>> 20) {
                    case 0:
                        if (x(sefVar, sefVar2, i)) {
                            duc ducVar = nrf.c;
                            break;
                        }
                        z = false;
                        break;
                    case 1:
                        if (x(sefVar, sefVar2, i)) {
                            duc ducVar2 = nrf.c;
                            break;
                        }
                        z = false;
                        break;
                    case 2:
                        if (x(sefVar, sefVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 3:
                        if (x(sefVar, sefVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 4:
                        if (x(sefVar, sefVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 5:
                        if (x(sefVar, sefVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 6:
                        if (x(sefVar, sefVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 7:
                        if (x(sefVar, sefVar2, i)) {
                            duc ducVar3 = nrf.c;
                            break;
                        }
                        z = false;
                        break;
                    case 8:
                        if (x(sefVar, sefVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 9:
                        if (x(sefVar, sefVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 10:
                        if (x(sefVar, sefVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 11:
                        if (x(sefVar, sefVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 12:
                        if (x(sefVar, sefVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 13:
                        if (x(sefVar, sefVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 14:
                        if (x(sefVar, sefVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 15:
                        if (x(sefVar, sefVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 16:
                        if (x(sefVar, sefVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 17:
                        if (x(sefVar, sefVar2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                    case 24:
                    case 25:
                    case 26:
                    case 27:
                    case 28:
                    case 29:
                    case v28.S /* 30 */:
                    case 31:
                    case 32:
                    case 33:
                    case 34:
                    case 35:
                    case 36:
                    case 37:
                    case 38:
                    case 39:
                    case 40:
                    case 41:
                    case 42:
                    case 43:
                    case 44:
                    case 45:
                    case 46:
                    case 47:
                    case 48:
                    case 49:
                        z = jof.i(nrf.l(sefVar, j), nrf.l(sefVar2, j));
                        break;
                    case 50:
                        z = jof.i(nrf.l(sefVar, j), nrf.l(sefVar2, j));
                        break;
                    case v28.n0 /* 51 */:
                    case v28.o0 /* 52 */:
                    case v28.p0 /* 53 */:
                    case v28.q0 /* 54 */:
                    case v28.r0 /* 55 */:
                    case 56:
                    case v28.t0 /* 57 */:
                    case v28.u0 /* 58 */:
                    case v28.v0 /* 59 */:
                    case v28.w0 /* 60 */:
                    case v28.x0 /* 61 */:
                    case v28.y0 /* 62 */:
                    case v28.z0 /* 63 */:
                    case 64:
                    case 65:
                    case v28.C0 /* 66 */:
                    case v28.D0 /* 67 */:
                    case v28.E0 /* 68 */:
                        long j2 = iArr[i + 2] & 1048575;
                        if (nrf.b(j2, sefVar) == nrf.b(j2, sefVar2)) {
                            break;
                        }
                        z = false;
                        break;
                }
                if (z) {
                    i += 3;
                }
            } else {
                this.l.getClass();
                if (sefVar.zzb.equals(sefVar2.zzb)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:103:0x01ee, code lost:
    
        if (r4 != false) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00d6, code lost:
    
        if (r4 != false) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x01f1, code lost:
    
        r3 = r8 + r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x01f0, code lost:
    
        r8 = 1231;
     */
    @Override // bof
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int g(sef sefVar) {
        int i;
        int a;
        int i2;
        int[] iArr = this.a;
        int length = iArr.length;
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4 += 3) {
            int y = y(i4);
            int i5 = iArr[i4];
            long j = 1048575 & y;
            int i6 = 1237;
            int i7 = 37;
            switch ((y & 267386880) >>> 20) {
                case 0:
                    i = i3 * 53;
                    a = lff.a(Double.doubleToLongBits(nrf.c.t(j, sefVar)));
                    i3 = a + i;
                    break;
                case 1:
                    i = i3 * 53;
                    a = Float.floatToIntBits(nrf.c.r(j, sefVar));
                    i3 = a + i;
                    break;
                case 2:
                    i = i3 * 53;
                    a = lff.a(nrf.g(j, sefVar));
                    i3 = a + i;
                    break;
                case 3:
                    i = i3 * 53;
                    a = lff.a(nrf.g(j, sefVar));
                    i3 = a + i;
                    break;
                case 4:
                    i = i3 * 53;
                    a = nrf.b(j, sefVar);
                    i3 = a + i;
                    break;
                case 5:
                    i = i3 * 53;
                    a = lff.a(nrf.g(j, sefVar));
                    i3 = a + i;
                    break;
                case 6:
                    i = i3 * 53;
                    a = nrf.b(j, sefVar);
                    i3 = a + i;
                    break;
                case 7:
                    i2 = i3 * 53;
                    boolean q = nrf.c.q(j, sefVar);
                    Charset charset = lff.a;
                    break;
                case 8:
                    i = i3 * 53;
                    a = ((String) nrf.l(sefVar, j)).hashCode();
                    i3 = a + i;
                    break;
                case 9:
                    Object l = nrf.l(sefVar, j);
                    if (l != null) {
                        i7 = l.hashCode();
                    }
                    i3 = (i3 * 53) + i7;
                    break;
                case 10:
                    i = i3 * 53;
                    a = nrf.l(sefVar, j).hashCode();
                    i3 = a + i;
                    break;
                case 11:
                    i = i3 * 53;
                    a = nrf.b(j, sefVar);
                    i3 = a + i;
                    break;
                case 12:
                    i = i3 * 53;
                    a = nrf.b(j, sefVar);
                    i3 = a + i;
                    break;
                case 13:
                    i = i3 * 53;
                    a = nrf.b(j, sefVar);
                    i3 = a + i;
                    break;
                case 14:
                    i = i3 * 53;
                    a = lff.a(nrf.g(j, sefVar));
                    i3 = a + i;
                    break;
                case 15:
                    i = i3 * 53;
                    a = nrf.b(j, sefVar);
                    i3 = a + i;
                    break;
                case 16:
                    i = i3 * 53;
                    a = lff.a(nrf.g(j, sefVar));
                    i3 = a + i;
                    break;
                case 17:
                    Object l2 = nrf.l(sefVar, j);
                    if (l2 != null) {
                        i7 = l2.hashCode();
                    }
                    i3 = (i3 * 53) + i7;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case v28.S /* 30 */:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    i = i3 * 53;
                    a = nrf.l(sefVar, j).hashCode();
                    i3 = a + i;
                    break;
                case 50:
                    i = i3 * 53;
                    a = nrf.l(sefVar, j).hashCode();
                    i3 = a + i;
                    break;
                case v28.n0 /* 51 */:
                    if (q(i5, i4, sefVar)) {
                        i = i3 * 53;
                        a = lff.a(Double.doubleToLongBits(((Double) nrf.l(sefVar, j)).doubleValue()));
                        i3 = a + i;
                        break;
                    } else {
                        break;
                    }
                case v28.o0 /* 52 */:
                    if (q(i5, i4, sefVar)) {
                        i = i3 * 53;
                        a = Float.floatToIntBits(((Float) nrf.l(sefVar, j)).floatValue());
                        i3 = a + i;
                        break;
                    } else {
                        break;
                    }
                case v28.p0 /* 53 */:
                    if (q(i5, i4, sefVar)) {
                        i = i3 * 53;
                        a = lff.a(A(j, sefVar));
                        i3 = a + i;
                        break;
                    } else {
                        break;
                    }
                case v28.q0 /* 54 */:
                    if (q(i5, i4, sefVar)) {
                        i = i3 * 53;
                        a = lff.a(A(j, sefVar));
                        i3 = a + i;
                        break;
                    } else {
                        break;
                    }
                case v28.r0 /* 55 */:
                    if (q(i5, i4, sefVar)) {
                        i = i3 * 53;
                        a = z(j, sefVar);
                        i3 = a + i;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (q(i5, i4, sefVar)) {
                        i = i3 * 53;
                        a = lff.a(A(j, sefVar));
                        i3 = a + i;
                        break;
                    } else {
                        break;
                    }
                case v28.t0 /* 57 */:
                    if (q(i5, i4, sefVar)) {
                        i = i3 * 53;
                        a = z(j, sefVar);
                        i3 = a + i;
                        break;
                    } else {
                        break;
                    }
                case v28.u0 /* 58 */:
                    if (q(i5, i4, sefVar)) {
                        i2 = i3 * 53;
                        boolean booleanValue = ((Boolean) nrf.l(sefVar, j)).booleanValue();
                        Charset charset2 = lff.a;
                        break;
                    } else {
                        break;
                    }
                case v28.v0 /* 59 */:
                    if (q(i5, i4, sefVar)) {
                        i = i3 * 53;
                        a = ((String) nrf.l(sefVar, j)).hashCode();
                        i3 = a + i;
                        break;
                    } else {
                        break;
                    }
                case v28.w0 /* 60 */:
                    if (q(i5, i4, sefVar)) {
                        i = i3 * 53;
                        a = nrf.l(sefVar, j).hashCode();
                        i3 = a + i;
                        break;
                    } else {
                        break;
                    }
                case v28.x0 /* 61 */:
                    if (q(i5, i4, sefVar)) {
                        i = i3 * 53;
                        a = nrf.l(sefVar, j).hashCode();
                        i3 = a + i;
                        break;
                    } else {
                        break;
                    }
                case v28.y0 /* 62 */:
                    if (q(i5, i4, sefVar)) {
                        i = i3 * 53;
                        a = z(j, sefVar);
                        i3 = a + i;
                        break;
                    } else {
                        break;
                    }
                case v28.z0 /* 63 */:
                    if (q(i5, i4, sefVar)) {
                        i = i3 * 53;
                        a = z(j, sefVar);
                        i3 = a + i;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (q(i5, i4, sefVar)) {
                        i = i3 * 53;
                        a = z(j, sefVar);
                        i3 = a + i;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (q(i5, i4, sefVar)) {
                        i = i3 * 53;
                        a = lff.a(A(j, sefVar));
                        i3 = a + i;
                        break;
                    } else {
                        break;
                    }
                case v28.C0 /* 66 */:
                    if (q(i5, i4, sefVar)) {
                        i = i3 * 53;
                        a = z(j, sefVar);
                        i3 = a + i;
                        break;
                    } else {
                        break;
                    }
                case v28.D0 /* 67 */:
                    if (q(i5, i4, sefVar)) {
                        i = i3 * 53;
                        a = lff.a(A(j, sefVar));
                        i3 = a + i;
                        break;
                    } else {
                        break;
                    }
                case v28.E0 /* 68 */:
                    if (q(i5, i4, sefVar)) {
                        i = i3 * 53;
                        a = nrf.l(sefVar, j).hashCode();
                        i3 = a + i;
                        break;
                    } else {
                        break;
                    }
            }
        }
        this.l.getClass();
        return sefVar.zzb.hashCode() + (i3 * 53);
    }

    public final int h(Object obj, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, int i8, d2e d2eVar) {
        int i9;
        int i10;
        int i11;
        Object object;
        long j2 = this.a[i8 + 2] & 1048575;
        Unsafe unsafe = o;
        switch (i7) {
            case v28.n0 /* 51 */:
                i9 = i;
                if (i5 != 1) {
                    return i9;
                }
                unsafe.putObject(obj, j, Double.valueOf(Double.longBitsToDouble(jvf.j(i9, bArr))));
                i11 = i9 + 8;
                unsafe.putInt(obj, j2, i4);
                return i11;
            case v28.o0 /* 52 */:
                i10 = i;
                if (i5 != 5) {
                    return i10;
                }
                unsafe.putObject(obj, j, Float.valueOf(Float.intBitsToFloat(jvf.a(i10, bArr))));
                i11 = i10 + 4;
                unsafe.putInt(obj, j2, i4);
                return i11;
            case v28.p0 /* 53 */:
            case v28.q0 /* 54 */:
                if (i5 != 0) {
                    return i;
                }
                i11 = jvf.i(bArr, i, d2eVar);
                unsafe.putObject(obj, j, Long.valueOf(d2eVar.b));
                unsafe.putInt(obj, j2, i4);
                return i11;
            case v28.r0 /* 55 */:
            case v28.y0 /* 62 */:
                if (i5 != 0) {
                    return i;
                }
                i11 = jvf.h(bArr, i, d2eVar);
                unsafe.putObject(obj, j, Integer.valueOf(d2eVar.a));
                unsafe.putInt(obj, j2, i4);
                return i11;
            case 56:
            case 65:
                i9 = i;
                if (i5 != 1) {
                    return i9;
                }
                unsafe.putObject(obj, j, Long.valueOf(jvf.j(i9, bArr)));
                i11 = i9 + 8;
                unsafe.putInt(obj, j2, i4);
                return i11;
            case v28.t0 /* 57 */:
            case 64:
                i10 = i;
                if (i5 != 5) {
                    return i10;
                }
                unsafe.putObject(obj, j, Integer.valueOf(jvf.a(i10, bArr)));
                i11 = i10 + 4;
                unsafe.putInt(obj, j2, i4);
                return i11;
            case v28.u0 /* 58 */:
                if (i5 != 0) {
                    return i;
                }
                i11 = jvf.i(bArr, i, d2eVar);
                unsafe.putObject(obj, j, Boolean.valueOf(d2eVar.b != 0));
                unsafe.putInt(obj, j2, i4);
                return i11;
            case v28.v0 /* 59 */:
                if (i5 != 2) {
                    return i;
                }
                int h = jvf.h(bArr, i, d2eVar);
                int i12 = d2eVar.a;
                if (i12 == 0) {
                    unsafe.putObject(obj, j, "");
                } else {
                    if ((i6 & TLObject.FLAG_29) != 0) {
                        if (!vrf.a.c(h, h + i12, bArr)) {
                            throw kgf.c();
                        }
                    }
                    unsafe.putObject(obj, j, new String(bArr, h, i12, lff.a));
                    h += i12;
                }
                unsafe.putInt(obj, j2, i4);
                return h;
            case v28.w0 /* 60 */:
                if (i5 != 2) {
                    return i;
                }
                int g = jvf.g(m(i8), bArr, i, i2, d2eVar);
                object = unsafe.getInt(obj, j2) == i4 ? unsafe.getObject(obj, j) : null;
                Object obj2 = d2eVar.c;
                if (object == null) {
                    unsafe.putObject(obj, j, obj2);
                } else {
                    unsafe.putObject(obj, j, lff.b(object, obj2));
                }
                unsafe.putInt(obj, j2, i4);
                return g;
            case v28.x0 /* 61 */:
                if (i5 != 2) {
                    return i;
                }
                i11 = jvf.m(bArr, i, d2eVar);
                unsafe.putObject(obj, j, d2eVar.c);
                unsafe.putInt(obj, j2, i4);
                return i11;
            case v28.z0 /* 63 */:
                if (i5 != 0) {
                    return i;
                }
                int h2 = jvf.h(bArr, i, d2eVar);
                int i13 = d2eVar.a;
                iue w = w(i8);
                if (w != null && !w.a(i13)) {
                    B(obj).a(i3, Long.valueOf(i13));
                    return h2;
                }
                unsafe.putObject(obj, j, Integer.valueOf(i13));
                i11 = h2;
                unsafe.putInt(obj, j2, i4);
                return i11;
            case v28.C0 /* 66 */:
                if (i5 != 0) {
                    return i;
                }
                i11 = jvf.h(bArr, i, d2eVar);
                unsafe.putObject(obj, j, Integer.valueOf(tvf.a(d2eVar.a)));
                unsafe.putInt(obj, j2, i4);
                return i11;
            case v28.D0 /* 67 */:
                if (i5 != 0) {
                    return i;
                }
                i11 = jvf.i(bArr, i, d2eVar);
                long j3 = d2eVar.b;
                unsafe.putObject(obj, j, Long.valueOf((j3 >>> 1) ^ (-(j3 & 1))));
                unsafe.putInt(obj, j2, i4);
                return i11;
            case v28.E0 /* 68 */:
                if (i5 == 3) {
                    i11 = jvf.f(m(i8), bArr, i, i2, (i3 & (-8)) | 4, d2eVar);
                    object = unsafe.getInt(obj, j2) == i4 ? unsafe.getObject(obj, j) : null;
                    Object obj3 = d2eVar.c;
                    if (object == null) {
                        unsafe.putObject(obj, j, obj3);
                    } else {
                        unsafe.putObject(obj, j, lff.b(object, obj3));
                    }
                    unsafe.putInt(obj, j2, i4);
                    return i11;
                }
            default:
                return i;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final int i(Object obj, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, long j, int i7, long j2, d2e d2eVar) {
        int b;
        Unsafe unsafe = o;
        pgf pgfVar = (pgf) unsafe.getObject(obj, j2);
        if (!pgfVar.zza()) {
            int size = pgfVar.size();
            pgfVar = pgfVar.zza(size == 0 ? 10 : size << 1);
            unsafe.putObject(obj, j2, pgfVar);
        }
        pgf pgfVar2 = pgfVar;
        switch (i7) {
            case 18:
            case 35:
                if (i5 != 2) {
                    if (i5 == 1) {
                        jvf.j(i, bArr);
                        throw null;
                    }
                    return i;
                }
                int h = jvf.h(bArr, i, d2eVar);
                int i8 = d2eVar.a + h;
                if (h < i8) {
                    jvf.j(h, bArr);
                    throw null;
                }
                if (h == i8) {
                    return h;
                }
                throw kgf.a();
            case 19:
            case 36:
                if (i5 != 2) {
                    if (i5 == 5) {
                        jvf.a(i, bArr);
                        throw null;
                    }
                    return i;
                }
                int h2 = jvf.h(bArr, i, d2eVar);
                int i9 = d2eVar.a + h2;
                if (h2 < i9) {
                    jvf.a(h2, bArr);
                    throw null;
                }
                if (h2 == i9) {
                    return h2;
                }
                throw kgf.a();
            case 20:
            case 21:
            case 37:
            case 38:
                if (i5 != 2) {
                    if (i5 == 0) {
                        jvf.i(bArr, i, d2eVar);
                        throw null;
                    }
                    return i;
                }
                int h3 = jvf.h(bArr, i, d2eVar);
                int i10 = d2eVar.a + h3;
                if (h3 < i10) {
                    jvf.i(bArr, h3, d2eVar);
                    throw null;
                }
                if (h3 == i10) {
                    return h3;
                }
                throw kgf.a();
            case 22:
            case 29:
            case 39:
            case 43:
                if (i5 != 2) {
                    if (i5 == 0) {
                        return jvf.b(i3, bArr, i, i2, pgfVar2, d2eVar);
                    }
                    return i;
                }
                bff bffVar = (bff) pgfVar2;
                int h4 = jvf.h(bArr, i, d2eVar);
                int i11 = d2eVar.a + h4;
                while (h4 < i11) {
                    h4 = jvf.h(bArr, h4, d2eVar);
                    bffVar.g(d2eVar.a);
                }
                if (h4 == i11) {
                    return h4;
                }
                throw kgf.a();
            case 23:
            case 32:
            case 40:
            case 46:
                if (i5 != 2) {
                    if (i5 == 1) {
                        jvf.j(i, bArr);
                        throw null;
                    }
                    return i;
                }
                int h5 = jvf.h(bArr, i, d2eVar);
                int i12 = d2eVar.a + h5;
                if (h5 < i12) {
                    jvf.j(h5, bArr);
                    throw null;
                }
                if (h5 == i12) {
                    return h5;
                }
                throw kgf.a();
            case 24:
            case 31:
            case 41:
            case 45:
                if (i5 == 2) {
                    bff bffVar2 = (bff) pgfVar2;
                    int h6 = jvf.h(bArr, i, d2eVar);
                    int i13 = d2eVar.a + h6;
                    while (h6 < i13) {
                        bffVar2.g(jvf.a(h6, bArr));
                        h6 += 4;
                    }
                    if (h6 == i13) {
                        return h6;
                    }
                    throw kgf.a();
                }
                if (i5 == 5) {
                    bff bffVar3 = (bff) pgfVar2;
                    bffVar3.g(jvf.a(i, bArr));
                    int i14 = i + 4;
                    while (i14 < i2) {
                        int h7 = jvf.h(bArr, i14, d2eVar);
                        if (i3 != d2eVar.a) {
                            return i14;
                        }
                        bffVar3.g(jvf.a(h7, bArr));
                        i14 = h7 + 4;
                    }
                    return i14;
                }
                return i;
            case 25:
            case 42:
                if (i5 != 2) {
                    if (i5 == 0) {
                        jvf.i(bArr, i, d2eVar);
                        throw null;
                    }
                    return i;
                }
                int h8 = jvf.h(bArr, i, d2eVar);
                int i15 = d2eVar.a + h8;
                if (h8 < i15) {
                    jvf.i(bArr, h8, d2eVar);
                    throw null;
                }
                if (h8 == i15) {
                    return h8;
                }
                throw kgf.a();
            case 26:
                if (i5 == 2) {
                    if ((j & 536870912) == 0) {
                        int h9 = jvf.h(bArr, i, d2eVar);
                        int i16 = d2eVar.a;
                        if (i16 < 0) {
                            throw kgf.b();
                        }
                        if (i16 == 0) {
                            pgfVar2.add("");
                        } else {
                            pgfVar2.add(new String(bArr, h9, i16, lff.a));
                            h9 += i16;
                        }
                        while (h9 < i2) {
                            int h10 = jvf.h(bArr, h9, d2eVar);
                            if (i3 != d2eVar.a) {
                                return h9;
                            }
                            h9 = jvf.h(bArr, h10, d2eVar);
                            int i17 = d2eVar.a;
                            if (i17 < 0) {
                                throw kgf.b();
                            }
                            if (i17 == 0) {
                                pgfVar2.add("");
                            } else {
                                pgfVar2.add(new String(bArr, h9, i17, lff.a));
                                h9 += i17;
                            }
                        }
                        return h9;
                    }
                    int h11 = jvf.h(bArr, i, d2eVar);
                    int i18 = d2eVar.a;
                    if (i18 < 0) {
                        throw kgf.b();
                    }
                    if (i18 == 0) {
                        pgfVar2.add("");
                    } else {
                        int i19 = h11 + i18;
                        if (!vrf.a.c(h11, i19, bArr)) {
                            throw kgf.c();
                        }
                        pgfVar2.add(new String(bArr, h11, i18, lff.a));
                        h11 = i19;
                    }
                    while (h11 < i2) {
                        int h12 = jvf.h(bArr, h11, d2eVar);
                        if (i3 != d2eVar.a) {
                            return h11;
                        }
                        h11 = jvf.h(bArr, h12, d2eVar);
                        int i20 = d2eVar.a;
                        if (i20 < 0) {
                            throw kgf.b();
                        }
                        if (i20 == 0) {
                            pgfVar2.add("");
                        } else {
                            int i21 = h11 + i20;
                            if (!vrf.a.c(h11, i21, bArr)) {
                                throw kgf.c();
                            }
                            pgfVar2.add(new String(bArr, h11, i20, lff.a));
                            h11 = i21;
                        }
                    }
                    return h11;
                }
                return i;
            case 27:
                if (i5 == 2) {
                    return jvf.e(m(i6), i3, bArr, i, i2, pgfVar2, d2eVar);
                }
                return i;
            case 28:
                if (i5 == 2) {
                    int h13 = jvf.h(bArr, i, d2eVar);
                    int i22 = d2eVar.a;
                    if (i22 < 0) {
                        throw kgf.b();
                    }
                    if (i22 > bArr.length - h13) {
                        throw kgf.a();
                    }
                    if (i22 == 0) {
                        pgfVar2.add(x9f.c);
                    } else {
                        pgfVar2.add(x9f.h(h13, i22, bArr));
                        h13 += i22;
                    }
                    while (h13 < i2) {
                        int h14 = jvf.h(bArr, h13, d2eVar);
                        if (i3 != d2eVar.a) {
                            return h13;
                        }
                        h13 = jvf.h(bArr, h14, d2eVar);
                        int i23 = d2eVar.a;
                        if (i23 < 0) {
                            throw kgf.b();
                        }
                        if (i23 > bArr.length - h13) {
                            throw kgf.a();
                        }
                        if (i23 == 0) {
                            pgfVar2.add(x9f.c);
                        } else {
                            pgfVar2.add(x9f.h(h13, i23, bArr));
                            h13 += i23;
                        }
                    }
                    return h13;
                }
                return i;
            case v28.S /* 30 */:
            case 44:
                if (i5 != 2) {
                    if (i5 == 0) {
                        b = jvf.b(i3, bArr, i, i2, pgfVar2, d2eVar);
                    }
                    return i;
                }
                bff bffVar4 = (bff) pgfVar2;
                b = jvf.h(bArr, i, d2eVar);
                int i24 = d2eVar.a + b;
                while (b < i24) {
                    b = jvf.h(bArr, b, d2eVar);
                    bffVar4.g(d2eVar.a);
                }
                if (b != i24) {
                    throw kgf.a();
                }
                sef sefVar = (sef) obj;
                uqf uqfVar = sefVar.zzb;
                uqf uqfVar2 = uqfVar != uqf.f ? uqfVar : null;
                iue w = w(i6);
                Class cls = jof.a;
                if (w != null) {
                    boolean z = pgfVar2 instanceof RandomAccess;
                    qqf qqfVar = this.l;
                    if (z) {
                        int size2 = pgfVar2.size();
                        int i25 = 0;
                        for (int i26 = 0; i26 < size2; i26++) {
                            Integer num = (Integer) pgfVar2.get(i26);
                            int intValue = num.intValue();
                            if (w.a(intValue)) {
                                if (i26 != i25) {
                                    pgfVar2.set(i25, num);
                                }
                                i25++;
                            } else {
                                if (uqfVar2 == null) {
                                    qqfVar.getClass();
                                    uqfVar2 = uqf.b();
                                }
                                qqfVar.getClass();
                                uqfVar2.a(i4 << 3, Long.valueOf(intValue));
                            }
                        }
                        if (i25 != size2) {
                            pgfVar2.subList(i25, size2).clear();
                        }
                    } else {
                        Iterator it = pgfVar2.iterator();
                        while (it.hasNext()) {
                            int intValue2 = ((Integer) it.next()).intValue();
                            if (!w.a(intValue2)) {
                                if (uqfVar2 == null) {
                                    qqfVar.getClass();
                                    uqfVar2 = uqf.b();
                                }
                                qqfVar.getClass();
                                uqfVar2.a(i4 << 3, Long.valueOf(intValue2));
                                it.remove();
                            }
                        }
                    }
                }
                if (uqfVar2 != null) {
                    sefVar.zzb = uqfVar2;
                }
                return b;
            case 33:
            case 47:
                if (i5 == 2) {
                    bff bffVar5 = (bff) pgfVar2;
                    int h15 = jvf.h(bArr, i, d2eVar);
                    int i27 = d2eVar.a + h15;
                    while (h15 < i27) {
                        h15 = jvf.h(bArr, h15, d2eVar);
                        bffVar5.g(tvf.a(d2eVar.a));
                    }
                    if (h15 == i27) {
                        return h15;
                    }
                    throw kgf.a();
                }
                if (i5 == 0) {
                    bff bffVar6 = (bff) pgfVar2;
                    int h16 = jvf.h(bArr, i, d2eVar);
                    bffVar6.g(tvf.a(d2eVar.a));
                    while (h16 < i2) {
                        int h17 = jvf.h(bArr, h16, d2eVar);
                        if (i3 != d2eVar.a) {
                            return h16;
                        }
                        h16 = jvf.h(bArr, h17, d2eVar);
                        bffVar6.g(tvf.a(d2eVar.a));
                    }
                    return h16;
                }
                return i;
            case 34:
            case 48:
                if (i5 != 2) {
                    if (i5 == 0) {
                        jvf.i(bArr, i, d2eVar);
                        throw null;
                    }
                    return i;
                }
                int h18 = jvf.h(bArr, i, d2eVar);
                int i28 = d2eVar.a + h18;
                if (h18 < i28) {
                    jvf.i(bArr, h18, d2eVar);
                    throw null;
                }
                if (h18 == i28) {
                    return h18;
                }
                throw kgf.a();
            case 49:
                if (i5 == 3) {
                    bof m = m(i6);
                    int i29 = (i3 & (-8)) | 4;
                    int f = jvf.f(m, bArr, i, i2, i29, d2eVar);
                    int i30 = i2;
                    int i31 = i29;
                    d2e d2eVar2 = d2eVar;
                    pgfVar2.add(d2eVar2.c);
                    while (f < i30) {
                        int h19 = jvf.h(bArr, f, d2eVar2);
                        if (i3 != d2eVar2.a) {
                            return f;
                        }
                        int i32 = i31;
                        int i33 = i30;
                        d2e d2eVar3 = d2eVar2;
                        f = jvf.f(m, bArr, h19, i33, i32, d2eVar3);
                        pgfVar2.add(d2eVar3.c);
                        i31 = i32;
                        i30 = i33;
                        d2eVar2 = d2eVar3;
                    }
                    return f;
                }
                return i;
            default:
                return i;
        }
    }

    public final int j(Object obj, byte[] bArr, int i, int i2, int i3, d2e d2eVar) {
        int i4;
        Unsafe unsafe;
        int[] iArr;
        int i5;
        wlf wlfVar;
        Object obj2;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int[] iArr2;
        int i12;
        int i13;
        Unsafe unsafe2;
        byte[] bArr2;
        d2e d2eVar2;
        int i14;
        int i15;
        byte[] bArr3;
        int i16;
        Object obj3;
        int i17;
        int i18;
        int i19;
        int h;
        wlf wlfVar2 = this;
        Object obj4 = obj;
        byte[] bArr4 = bArr;
        int i20 = i2;
        d2e d2eVar3 = d2eVar;
        int i21 = i;
        int i22 = -1;
        int i23 = 0;
        int i24 = 0;
        int i25 = 1048575;
        int i26 = 0;
        while (true) {
            int[] iArr3 = wlfVar2.a;
            Unsafe unsafe3 = o;
            if (i21 < i20) {
                int i27 = i21 + 1;
                int i28 = bArr4[i21];
                if (i28 < 0) {
                    i27 = jvf.d(i28, bArr4, i27, d2eVar3);
                    i28 = d2eVar3.a;
                }
                int i29 = i27;
                int i30 = i28;
                int i31 = i30 >>> 3;
                int i32 = i30 & 7;
                int i33 = wlfVar2.d;
                int i34 = wlfVar2.c;
                if (i31 > i22) {
                    i7 = (i31 < i34 || i31 > i33) ? -1 : wlfVar2.s(i31, i23 / 3);
                    i6 = 0;
                } else if (i31 < i34 || i31 > i33) {
                    i6 = 0;
                    i7 = -1;
                } else {
                    i6 = 0;
                    i7 = wlfVar2.s(i31, 0);
                }
                if (i7 == -1) {
                    iArr = iArr3;
                    i8 = i30;
                    i4 = i25;
                    unsafe = unsafe3;
                    i5 = i6;
                    i9 = i31;
                    wlfVar = wlfVar2;
                    obj2 = obj4;
                    i10 = i29;
                    i11 = i5;
                } else {
                    int i35 = iArr3[i7 + 1];
                    int i36 = (i35 & 267386880) >>> 20;
                    long j = i35 & 1048575;
                    if (i36 <= 17) {
                        int i37 = iArr3[i7 + 2];
                        int i38 = 1 << (i37 >>> 20);
                        int i39 = i37 & 1048575;
                        if (i39 != i25) {
                            iArr2 = iArr3;
                            if (i25 != 1048575) {
                                unsafe3.putInt(obj4, i25, i26);
                            }
                            i13 = i39;
                            i12 = unsafe3.getInt(obj4, i39);
                        } else {
                            iArr2 = iArr3;
                            i12 = i26;
                            i13 = i25;
                        }
                        switch (i36) {
                            case 0:
                                bArr2 = bArr;
                                i8 = i30;
                                d2eVar2 = d2eVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i14 = i29;
                                if (i32 != 1) {
                                    int i40 = i14;
                                    obj2 = obj4;
                                    i10 = i40;
                                    wlfVar = wlfVar2;
                                    unsafe = unsafe2;
                                    iArr = iArr2;
                                    i9 = i31;
                                    i4 = i13;
                                    i26 = i12;
                                    i5 = 0;
                                    break;
                                } else {
                                    nrf.c.m(obj4, j, Double.longBitsToDouble(jvf.j(i14, bArr2)));
                                    i21 = i14 + 8;
                                    int i41 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr2;
                                    i25 = i41;
                                    i20 = i2;
                                    d2eVar3 = d2eVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                }
                            case 1:
                                bArr2 = bArr;
                                i8 = i30;
                                d2eVar2 = d2eVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i14 = i29;
                                if (i32 != 5) {
                                    int i402 = i14;
                                    obj2 = obj4;
                                    i10 = i402;
                                    wlfVar = wlfVar2;
                                    unsafe = unsafe2;
                                    iArr = iArr2;
                                    i9 = i31;
                                    i4 = i13;
                                    i26 = i12;
                                    i5 = 0;
                                    break;
                                } else {
                                    nrf.c.n(obj4, j, Float.intBitsToFloat(jvf.a(i14, bArr2)));
                                    i21 = i14 + 4;
                                    int i412 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr2;
                                    i25 = i412;
                                    i20 = i2;
                                    d2eVar3 = d2eVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                }
                            case 2:
                            case 3:
                                i8 = i30;
                                d2eVar2 = d2eVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i14 = i29;
                                if (i32 != 0) {
                                    int i4022 = i14;
                                    obj2 = obj4;
                                    i10 = i4022;
                                    wlfVar = wlfVar2;
                                    unsafe = unsafe2;
                                    iArr = iArr2;
                                    i9 = i31;
                                    i4 = i13;
                                    i26 = i12;
                                    i5 = 0;
                                    break;
                                } else {
                                    int i42 = jvf.i(bArr, i14, d2eVar2);
                                    unsafe2.putLong(obj4, j, d2eVar2.b);
                                    int i43 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr;
                                    i25 = i43;
                                    i20 = i2;
                                    i21 = i42;
                                    d2eVar3 = d2eVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                }
                            case 4:
                            case 11:
                                i8 = i30;
                                d2eVar2 = d2eVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i14 = i29;
                                if (i32 != 0) {
                                    int i40222 = i14;
                                    obj2 = obj4;
                                    i10 = i40222;
                                    wlfVar = wlfVar2;
                                    unsafe = unsafe2;
                                    iArr = iArr2;
                                    i9 = i31;
                                    i4 = i13;
                                    i26 = i12;
                                    i5 = 0;
                                    break;
                                } else {
                                    int h2 = jvf.h(bArr, i14, d2eVar2);
                                    unsafe2.putInt(obj4, j, d2eVar2.a);
                                    int i44 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr;
                                    i25 = i44;
                                    i20 = i2;
                                    i21 = h2;
                                    d2eVar3 = d2eVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                }
                            case 5:
                            case 14:
                                bArr2 = bArr;
                                i8 = i30;
                                d2eVar2 = d2eVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i14 = i29;
                                if (i32 != 1) {
                                    int i402222 = i14;
                                    obj2 = obj4;
                                    i10 = i402222;
                                    wlfVar = wlfVar2;
                                    unsafe = unsafe2;
                                    iArr = iArr2;
                                    i9 = i31;
                                    i4 = i13;
                                    i26 = i12;
                                    i5 = 0;
                                    break;
                                } else {
                                    unsafe2.putLong(obj4, j, jvf.j(i14, bArr2));
                                    i21 = i14 + 8;
                                    int i4122 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr2;
                                    i25 = i4122;
                                    i20 = i2;
                                    d2eVar3 = d2eVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                }
                            case 6:
                            case 13:
                                bArr2 = bArr;
                                i8 = i30;
                                d2eVar2 = d2eVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i14 = i29;
                                if (i32 != 5) {
                                    int i4022222 = i14;
                                    obj2 = obj4;
                                    i10 = i4022222;
                                    wlfVar = wlfVar2;
                                    unsafe = unsafe2;
                                    iArr = iArr2;
                                    i9 = i31;
                                    i4 = i13;
                                    i26 = i12;
                                    i5 = 0;
                                    break;
                                } else {
                                    unsafe2.putInt(obj4, j, jvf.a(i14, bArr2));
                                    i21 = i14 + 4;
                                    int i41222 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr2;
                                    i25 = i41222;
                                    i20 = i2;
                                    d2eVar3 = d2eVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                }
                            case 7:
                                bArr2 = bArr;
                                i8 = i30;
                                i15 = i29;
                                d2eVar2 = d2eVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                if (i32 != 0) {
                                    i14 = i15;
                                    int i40222222 = i14;
                                    obj2 = obj4;
                                    i10 = i40222222;
                                    wlfVar = wlfVar2;
                                    unsafe = unsafe2;
                                    iArr = iArr2;
                                    i9 = i31;
                                    i4 = i13;
                                    i26 = i12;
                                    i5 = 0;
                                    break;
                                } else {
                                    i21 = jvf.i(bArr2, i15, d2eVar2);
                                    nrf.c.o(obj4, j, d2eVar2.b != 0);
                                    int i412222 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr2;
                                    i25 = i412222;
                                    i20 = i2;
                                    d2eVar3 = d2eVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                }
                            case 8:
                                bArr2 = bArr;
                                i8 = i30;
                                i15 = i29;
                                d2eVar2 = d2eVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                if (i32 != 2) {
                                    i14 = i15;
                                    int i402222222 = i14;
                                    obj2 = obj4;
                                    i10 = i402222222;
                                    wlfVar = wlfVar2;
                                    unsafe = unsafe2;
                                    iArr = iArr2;
                                    i9 = i31;
                                    i4 = i13;
                                    i26 = i12;
                                    i5 = 0;
                                    break;
                                } else {
                                    i21 = (i35 & TLObject.FLAG_29) == 0 ? jvf.k(bArr2, i15, d2eVar2) : jvf.l(bArr2, i15, d2eVar2);
                                    unsafe2.putObject(obj4, j, d2eVar2.c);
                                    int i4122222 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr2;
                                    i25 = i4122222;
                                    i20 = i2;
                                    d2eVar3 = d2eVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                }
                            case 9:
                                bArr3 = bArr;
                                i8 = i30;
                                i15 = i29;
                                d2eVar2 = d2eVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i16 = i2;
                                if (i32 != 2) {
                                    i14 = i15;
                                    int i4022222222 = i14;
                                    obj2 = obj4;
                                    i10 = i4022222222;
                                    wlfVar = wlfVar2;
                                    unsafe = unsafe2;
                                    iArr = iArr2;
                                    i9 = i31;
                                    i4 = i13;
                                    i26 = i12;
                                    i5 = 0;
                                    break;
                                } else {
                                    i21 = jvf.g(wlfVar2.m(i11), bArr3, i15, i16, d2eVar2);
                                    if ((i12 & i38) == 0) {
                                        unsafe2.putObject(obj4, j, d2eVar2.c);
                                    } else {
                                        unsafe2.putObject(obj4, j, lff.b(unsafe2.getObject(obj4, j), d2eVar2.c));
                                    }
                                    int i45 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr3;
                                    i25 = i45;
                                    i20 = i16;
                                    d2eVar3 = d2eVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                }
                            case 10:
                                bArr3 = bArr;
                                i8 = i30;
                                i15 = i29;
                                d2eVar2 = d2eVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i16 = i2;
                                if (i32 != 2) {
                                    i14 = i15;
                                    int i40222222222 = i14;
                                    obj2 = obj4;
                                    i10 = i40222222222;
                                    wlfVar = wlfVar2;
                                    unsafe = unsafe2;
                                    iArr = iArr2;
                                    i9 = i31;
                                    i4 = i13;
                                    i26 = i12;
                                    i5 = 0;
                                    break;
                                } else {
                                    i21 = jvf.m(bArr3, i15, d2eVar2);
                                    unsafe2.putObject(obj4, j, d2eVar2.c);
                                    int i452 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr3;
                                    i25 = i452;
                                    i20 = i16;
                                    d2eVar3 = d2eVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                }
                            case 12:
                                bArr3 = bArr;
                                i8 = i30;
                                i15 = i29;
                                d2eVar2 = d2eVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i16 = i2;
                                if (i32 != 0) {
                                    i14 = i15;
                                    int i402222222222 = i14;
                                    obj2 = obj4;
                                    i10 = i402222222222;
                                    wlfVar = wlfVar2;
                                    unsafe = unsafe2;
                                    iArr = iArr2;
                                    i9 = i31;
                                    i4 = i13;
                                    i26 = i12;
                                    i5 = 0;
                                    break;
                                } else {
                                    i21 = jvf.h(bArr3, i15, d2eVar2);
                                    int i46 = d2eVar2.a;
                                    iue w = wlfVar2.w(i11);
                                    if (w == null || w.a(i46)) {
                                        unsafe2.putInt(obj4, j, i46);
                                        int i4522 = i13;
                                        i26 = i12 | i38;
                                        bArr4 = bArr3;
                                        i25 = i4522;
                                        i20 = i16;
                                        d2eVar3 = d2eVar2;
                                        i23 = i11;
                                        i24 = i8;
                                        i22 = i31;
                                    } else {
                                        B(obj4).a(i8, Long.valueOf(i46));
                                        bArr4 = bArr3;
                                        i20 = i16;
                                        i23 = i11;
                                        i25 = i13;
                                        i26 = i12;
                                        i24 = i8;
                                        i22 = i31;
                                        d2eVar3 = d2eVar2;
                                    }
                                }
                                break;
                            case 15:
                                bArr3 = bArr;
                                i8 = i30;
                                i15 = i29;
                                d2eVar2 = d2eVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i16 = i2;
                                if (i32 != 0) {
                                    i14 = i15;
                                    int i4022222222222 = i14;
                                    obj2 = obj4;
                                    i10 = i4022222222222;
                                    wlfVar = wlfVar2;
                                    unsafe = unsafe2;
                                    iArr = iArr2;
                                    i9 = i31;
                                    i4 = i13;
                                    i26 = i12;
                                    i5 = 0;
                                    break;
                                } else {
                                    i21 = jvf.h(bArr3, i15, d2eVar2);
                                    unsafe2.putInt(obj4, j, tvf.a(d2eVar2.a));
                                    int i45222 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr3;
                                    i25 = i45222;
                                    i20 = i16;
                                    d2eVar3 = d2eVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                }
                            case 16:
                                i8 = i30;
                                i15 = i29;
                                if (i32 != 0) {
                                    i11 = i7;
                                    unsafe2 = unsafe3;
                                    i14 = i15;
                                    int i40222222222222 = i14;
                                    obj2 = obj4;
                                    i10 = i40222222222222;
                                    wlfVar = wlfVar2;
                                    unsafe = unsafe2;
                                    iArr = iArr2;
                                    i9 = i31;
                                    i4 = i13;
                                    i26 = i12;
                                    i5 = 0;
                                    break;
                                } else {
                                    int i47 = jvf.i(bArr, i15, d2eVar);
                                    int i48 = i7;
                                    long j2 = d2eVar.b;
                                    d2eVar2 = d2eVar;
                                    obj4 = obj;
                                    i11 = i48;
                                    i16 = i2;
                                    unsafe3.putLong(obj4, j, (j2 >>> 1) ^ (-(j2 & 1)));
                                    int i49 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr;
                                    i25 = i49;
                                    i21 = i47;
                                    i20 = i16;
                                    d2eVar3 = d2eVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                }
                            case 17:
                                if (i32 != 3) {
                                    i8 = i30;
                                    i11 = i7;
                                    unsafe2 = unsafe3;
                                    i14 = i29;
                                    int i402222222222222 = i14;
                                    obj2 = obj4;
                                    i10 = i402222222222222;
                                    wlfVar = wlfVar2;
                                    unsafe = unsafe2;
                                    iArr = iArr2;
                                    i9 = i31;
                                    i4 = i13;
                                    i26 = i12;
                                    i5 = 0;
                                    break;
                                } else {
                                    i21 = jvf.f(wlfVar2.m(i7), bArr, i29, i2, (i31 << 3) | 4, d2eVar);
                                    if ((i12 & i38) == 0) {
                                        unsafe3.putObject(obj4, j, d2eVar.c);
                                    } else {
                                        unsafe3.putObject(obj4, j, lff.b(unsafe3.getObject(obj4, j), d2eVar.c));
                                    }
                                    int i50 = i12 | i38;
                                    i23 = i7;
                                    d2eVar3 = d2eVar;
                                    bArr4 = bArr;
                                    i25 = i13;
                                    i24 = i30;
                                    i22 = i31;
                                    i26 = i50;
                                    i20 = i2;
                                }
                            default:
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i8 = i30;
                                i14 = i29;
                                int i4022222222222222 = i14;
                                obj2 = obj4;
                                i10 = i4022222222222222;
                                wlfVar = wlfVar2;
                                unsafe = unsafe2;
                                iArr = iArr2;
                                i9 = i31;
                                i4 = i13;
                                i26 = i12;
                                i5 = 0;
                                break;
                        }
                    } else {
                        d2e d2eVar4 = d2eVar3;
                        i8 = i30;
                        i11 = i7;
                        if (i36 == 27) {
                            if (i32 == 2) {
                                pgf pgfVar = (pgf) unsafe3.getObject(obj4, j);
                                if (!pgfVar.zza()) {
                                    int size = pgfVar.size();
                                    pgfVar = pgfVar.zza(size == 0 ? 10 : size << 1);
                                    unsafe3.putObject(obj4, j, pgfVar);
                                }
                                obj4 = obj;
                                i20 = i2;
                                d2eVar3 = d2eVar;
                                i21 = jvf.e(wlfVar2.m(i11), i8, bArr, i29, i2, pgfVar, d2eVar4);
                                i23 = i11;
                                i24 = i8;
                                i22 = i31;
                                bArr4 = bArr;
                            } else {
                                obj3 = obj;
                                unsafe = unsafe3;
                                i17 = i29;
                                i18 = i26;
                                iArr = iArr3;
                                i19 = i31;
                                i4 = i25;
                                i5 = 0;
                                wlfVar = wlfVar2;
                                obj2 = obj3;
                                i10 = i17;
                                i9 = i19;
                            }
                        } else if (i36 <= 49) {
                            unsafe = unsafe3;
                            i18 = i26;
                            iArr = iArr3;
                            i4 = i25;
                            i5 = 0;
                            h = wlfVar2.i(obj, bArr, i29, i2, i8, i31, i32, i11, i35, i36, j, d2eVar);
                            obj4 = obj;
                            i8 = i8;
                            i22 = i31;
                            i11 = i11;
                            if (h == i29) {
                                wlfVar = wlfVar2;
                                obj2 = obj4;
                                i9 = i22;
                                i10 = h;
                            } else {
                                bArr4 = bArr;
                                i20 = i2;
                                d2eVar3 = d2eVar;
                                i21 = h;
                                i23 = i11;
                                i24 = i8;
                                i25 = i4;
                                i26 = i18;
                            }
                        } else {
                            obj3 = obj;
                            unsafe = unsafe3;
                            i18 = i26;
                            iArr = iArr3;
                            i4 = i25;
                            i17 = i29;
                            i19 = i31;
                            i5 = 0;
                            if (i36 == 50) {
                                if (i32 == 2) {
                                    wlfVar2.o(j, obj3, i11);
                                    throw null;
                                }
                                wlfVar = wlfVar2;
                                obj2 = obj3;
                                i10 = i17;
                                i9 = i19;
                            } else {
                                i9 = i19;
                                h = wlfVar2.h(obj3, bArr, i17, i2, i8, i9, i32, i35, i36, j, i11, d2eVar);
                                wlfVar = wlfVar2;
                                obj2 = obj3;
                                i11 = i11;
                                if (h == i17) {
                                    i10 = h;
                                } else {
                                    bArr4 = bArr;
                                    i20 = i2;
                                    d2eVar3 = d2eVar;
                                    i22 = i9;
                                    i21 = h;
                                    wlfVar2 = wlfVar;
                                    obj4 = obj2;
                                    i23 = i11;
                                    i24 = i8;
                                    i25 = i4;
                                    i26 = i18;
                                }
                            }
                        }
                        i26 = i18;
                    }
                }
                if (i8 != i3 || i3 == 0) {
                    bArr4 = bArr;
                    d2eVar3 = d2eVar;
                    i20 = i2;
                    i22 = i9;
                    wlfVar2 = wlfVar;
                    i23 = i11;
                    i24 = i8;
                    i25 = i4;
                    i21 = jvf.c(i8, bArr4, i10, i2, B(obj2), d2eVar);
                    obj4 = obj2;
                } else {
                    i20 = i2;
                    i21 = i10;
                    i24 = i8;
                }
            } else {
                i4 = i25;
                unsafe = unsafe3;
                iArr = iArr3;
                i5 = 0;
                wlfVar = wlfVar2;
                obj2 = obj4;
            }
        }
        int i51 = i4;
        if (i51 != 1048575) {
            unsafe.putInt(obj2, i51, i26);
        }
        for (int i52 = wlfVar.h; i52 < wlfVar.i; i52++) {
            int i53 = wlfVar.g[i52];
            int i54 = iArr[i53];
            Object l = nrf.l(obj2, wlfVar.y(i53) & 1048575);
            if (l != null && wlfVar.w(i53) != null) {
                wlfVar.m.getClass();
                if (wlfVar.t(i53) == null) {
                    throw new NoSuchMethodError();
                }
                qac.n();
                return i5;
            }
        }
        if (i3 == 0) {
            if (i21 != i20) {
                throw new kgf("Failed to parse the message.");
            }
        } else if (i21 > i20 || i24 != i3) {
            throw new kgf("Failed to parse the message.");
        }
        return i21;
    }

    public final bof m(int i) {
        int i2 = (i / 3) << 1;
        Object[] objArr = this.b;
        bof bofVar = (bof) objArr[i2];
        if (bofVar != null) {
            return bofVar;
        }
        bof a = jnf.c.a((Class) objArr[i2 + 1]);
        objArr[i2] = a;
        return a;
    }

    public final void o(long j, Object obj, int i) {
        fkf fkfVar;
        Object t = t(i);
        Unsafe unsafe = o;
        Object object = unsafe.getObject(obj, j);
        this.m.getClass();
        if (!((fkf) object).a) {
            fkf fkfVar2 = fkf.b;
            if (fkfVar2.isEmpty()) {
                fkfVar = new fkf();
            } else {
                fkf fkfVar3 = new fkf(fkfVar2);
                fkfVar3.a = true;
                fkfVar = fkfVar3;
            }
            nkf.a(fkfVar, object);
            unsafe.putObject(obj, j, fkfVar);
        }
        if (t != null) {
            throw new ClassCastException();
        }
        throw new NoSuchMethodError();
    }

    public final void p(sef sefVar, sef sefVar2, int i) {
        long y = y(i) & 1048575;
        if (r(i, sefVar2)) {
            Object l = nrf.l(sefVar, y);
            Object l2 = nrf.l(sefVar2, y);
            if (l != null && l2 != null) {
                nrf.d(y, sefVar, lff.b(l, l2));
                u(sefVar, i);
            } else if (l2 != null) {
                nrf.d(y, sefVar, l2);
                u(sefVar, i);
            }
        }
    }

    public final boolean q(int i, int i2, Object obj) {
        return nrf.b((long) (this.a[i2 + 2] & 1048575), obj) == i;
    }

    public final boolean r(int i, Object obj) {
        int i2 = this.a[i + 2];
        long j = i2 & 1048575;
        if (j != 1048575) {
            return (nrf.b(j, obj) & (1 << (i2 >>> 20))) != 0;
        }
        int y = y(i);
        long j2 = 1048575 & y;
        switch ((y & 267386880) >>> 20) {
            case 0:
                if (nrf.c.t(j2, obj) != 0.0d) {
                }
                break;
            case 1:
                if (nrf.c.r(j2, obj) != 0.0f) {
                }
                break;
            case 2:
                if (nrf.g(j2, obj) != 0) {
                }
                break;
            case 3:
                if (nrf.g(j2, obj) != 0) {
                }
                break;
            case 4:
                if (nrf.b(j2, obj) != 0) {
                }
                break;
            case 5:
                if (nrf.g(j2, obj) != 0) {
                }
                break;
            case 6:
                if (nrf.b(j2, obj) != 0) {
                }
                break;
            case 7:
                break;
            case 8:
                Object l = nrf.l(obj, j2);
                if (!(l instanceof String)) {
                    if (!(l instanceof x9f)) {
                        qe8.d();
                        break;
                    } else if (!x9f.c.equals(l)) {
                    }
                } else if (!((String) l).isEmpty()) {
                }
                break;
            case 9:
                if (nrf.l(obj, j2) != null) {
                }
                break;
            case 10:
                if (!x9f.c.equals(nrf.l(obj, j2))) {
                }
                break;
            case 11:
                if (nrf.b(j2, obj) != 0) {
                }
                break;
            case 12:
                if (nrf.b(j2, obj) != 0) {
                }
                break;
            case 13:
                if (nrf.b(j2, obj) != 0) {
                }
                break;
            case 14:
                if (nrf.g(j2, obj) != 0) {
                }
                break;
            case 15:
                if (nrf.b(j2, obj) != 0) {
                }
                break;
            case 16:
                if (nrf.g(j2, obj) != 0) {
                }
                break;
            case 17:
                if (nrf.l(obj, j2) != null) {
                }
                break;
            default:
                qe8.d();
                break;
        }
        return false;
    }

    public final int s(int i, int i2) {
        int[] iArr = this.a;
        int length = (iArr.length / 3) - 1;
        while (i2 <= length) {
            int i3 = (length + i2) >>> 1;
            int i4 = i3 * 3;
            int i5 = iArr[i4];
            if (i == i5) {
                return i4;
            }
            if (i < i5) {
                length = i3 - 1;
            } else {
                i2 = i3 + 1;
            }
        }
        return -1;
    }

    public final Object t(int i) {
        return this.b[(i / 3) << 1];
    }

    public final void u(sef sefVar, int i) {
        int i2 = this.a[i + 2];
        long j = 1048575 & i2;
        if (j == 1048575) {
            return;
        }
        nrf.c(j, sefVar, nrf.b(j, sefVar) | (1 << (i2 >>> 20)));
    }

    public final void v(sef sefVar, sef sefVar2, int i) {
        int y = y(i);
        int i2 = this.a[i];
        long j = y & 1048575;
        if (q(i2, i, sefVar2)) {
            Object l = q(i2, i, sefVar) ? nrf.l(sefVar, j) : null;
            Object l2 = nrf.l(sefVar2, j);
            if (l != null && l2 != null) {
                nrf.d(j, sefVar, lff.b(l, l2));
                nrf.c(r1[i + 2] & 1048575, sefVar, i2);
            } else if (l2 != null) {
                nrf.d(j, sefVar, l2);
                nrf.c(r1[i + 2] & 1048575, sefVar, i2);
            }
        }
    }

    public final iue w(int i) {
        return (iue) this.b[((i / 3) << 1) + 1];
    }

    public final boolean x(sef sefVar, sef sefVar2, int i) {
        return r(i, sefVar) == r(i, sefVar2);
    }

    public final int y(int i) {
        return this.a[i + 1];
    }

    @Override // bof
    public final Object zza() {
        this.j.getClass();
        return ((sef) this.e).d(4);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // bof
    public final int zzb(Object obj) {
        qqf qqfVar;
        int i;
        int i2;
        int o2;
        int t;
        int f;
        int i3;
        int i4;
        int t2;
        int f2;
        int i5;
        int t3;
        int o3;
        int n2;
        int i6;
        qqf qqfVar2 = this.l;
        nkf nkfVar = this.m;
        int i7 = 267386880;
        int i8 = 1048575;
        int[] iArr = this.a;
        int i9 = 1;
        boolean z = this.f;
        Unsafe unsafe = o;
        if (z) {
            int i10 = 0;
            int i11 = 0;
            while (i10 < iArr.length) {
                int y = y(i10);
                int i12 = (y & i7) >>> 20;
                int i13 = i7;
                int i14 = iArr[i10];
                int i15 = i8;
                int[] iArr2 = iArr;
                long j = y & i8;
                if (i12 >= ddf.b.a && i12 <= ddf.c.a) {
                    int i16 = iArr2[i10 + 2];
                }
                switch (i12) {
                    case 0:
                        if (r(i10, obj)) {
                            i11 = u9e.l(i14 << 3, 8, i11);
                            break;
                        } else {
                            break;
                        }
                    case 1:
                        if (r(i10, obj)) {
                            i11 = u9e.l(i14 << 3, 4, i11);
                            break;
                        } else {
                            break;
                        }
                    case 2:
                        if (r(i10, obj)) {
                            long g = nrf.g(j, obj);
                            t3 = qaf.t(i14 << 3);
                            o3 = qaf.o(g);
                            i11 += o3 + t3;
                            break;
                        } else {
                            break;
                        }
                    case 3:
                        if (r(i10, obj)) {
                            n2 = qaf.n(i14, nrf.g(j, obj));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 4:
                        if (r(i10, obj)) {
                            int b = nrf.b(j, obj);
                            t3 = qaf.t(i14 << 3);
                            o3 = qaf.p(b);
                            i11 += o3 + t3;
                            break;
                        } else {
                            break;
                        }
                    case 5:
                        if (r(i10, obj)) {
                            n2 = qaf.r(i14);
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 6:
                        if (r(i10, obj)) {
                            n2 = qaf.v(i14);
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 7:
                        if (r(i10, obj)) {
                            i11 = u9e.l(i14 << 3, 1, i11);
                            break;
                        } else {
                            break;
                        }
                    case 8:
                        if (r(i10, obj)) {
                            Object l = nrf.l(obj, j);
                            if (l instanceof x9f) {
                                n2 = qaf.i(i14, (x9f) l);
                                i11 += n2;
                                break;
                            } else {
                                t3 = qaf.t(i14 << 3);
                                o3 = qaf.f((String) l);
                                i11 += o3 + t3;
                                break;
                            }
                        } else {
                            break;
                        }
                    case 9:
                        if (r(i10, obj)) {
                            n2 = jof.a(i14, nrf.l(obj, j), m(i10));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 10:
                        if (r(i10, obj)) {
                            n2 = qaf.i(i14, (x9f) nrf.l(obj, j));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 11:
                        if (r(i10, obj)) {
                            n2 = qaf.s(i14, nrf.b(j, obj));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 12:
                        if (r(i10, obj)) {
                            int b2 = nrf.b(j, obj);
                            t3 = qaf.t(i14 << 3);
                            o3 = qaf.p(b2);
                            i11 += o3 + t3;
                            break;
                        } else {
                            break;
                        }
                    case 13:
                        if (r(i10, obj)) {
                            i11 = u9e.l(i14 << 3, 4, i11);
                            break;
                        } else {
                            break;
                        }
                    case 14:
                        if (r(i10, obj)) {
                            i11 = u9e.l(i14 << 3, 8, i11);
                            break;
                        } else {
                            break;
                        }
                    case 15:
                        if (r(i10, obj)) {
                            n2 = qaf.u(i14, nrf.b(j, obj));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 16:
                        if (r(i10, obj)) {
                            n2 = qaf.q(i14, nrf.g(j, obj));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 17:
                        if (r(i10, obj)) {
                            n2 = qaf.h(i14, (v4f) nrf.l(obj, j), m(i10));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 18:
                        n2 = jof.C(i14, (List) nrf.l(obj, j));
                        i11 += n2;
                        break;
                    case 19:
                        n2 = jof.z(i14, (List) nrf.l(obj, j));
                        i11 += n2;
                        break;
                    case 20:
                        List list = (List) nrf.l(obj, j);
                        Class cls = jof.a;
                        if (list.size() != 0) {
                            n2 = u9e.n(i14, list.size(), jof.c(list));
                            i11 += n2;
                            break;
                        }
                        n2 = 0;
                        i11 += n2;
                    case 21:
                        List list2 = (List) nrf.l(obj, j);
                        Class cls2 = jof.a;
                        int size = list2.size();
                        if (size != 0) {
                            n2 = u9e.n(i14, size, jof.k(list2));
                            i11 += n2;
                            break;
                        }
                        n2 = 0;
                        i11 += n2;
                    case 22:
                        List list3 = (List) nrf.l(obj, j);
                        Class cls3 = jof.a;
                        int size2 = list3.size();
                        if (size2 != 0) {
                            n2 = u9e.n(i14, size2, jof.t(list3));
                            i11 += n2;
                            break;
                        }
                        n2 = 0;
                        i11 += n2;
                    case 23:
                        n2 = jof.C(i14, (List) nrf.l(obj, j));
                        i11 += n2;
                        break;
                    case 24:
                        n2 = jof.z(i14, (List) nrf.l(obj, j));
                        i11 += n2;
                        break;
                    case 25:
                        List list4 = (List) nrf.l(obj, j);
                        Class cls4 = jof.a;
                        int size3 = list4.size();
                        if (size3 != 0) {
                            n2 = (qaf.t(i14 << 3) + 1) * size3;
                            i11 += n2;
                            break;
                        }
                        n2 = 0;
                        i11 += n2;
                    case 26:
                        n2 = jof.j(i14, (List) nrf.l(obj, j));
                        i11 += n2;
                        break;
                    case 27:
                        n2 = jof.b(i14, (List) nrf.l(obj, j), m(i10));
                        i11 += n2;
                        break;
                    case 28:
                        n2 = jof.o(i14, (List) nrf.l(obj, j));
                        i11 += n2;
                        break;
                    case 29:
                        List list5 = (List) nrf.l(obj, j);
                        Class cls5 = jof.a;
                        int size4 = list5.size();
                        if (size4 != 0) {
                            n2 = u9e.n(i14, size4, jof.v(list5));
                            i11 += n2;
                            break;
                        }
                        n2 = 0;
                        i11 += n2;
                    case v28.S /* 30 */:
                        List list6 = (List) nrf.l(obj, j);
                        Class cls6 = jof.a;
                        int size5 = list6.size();
                        if (size5 != 0) {
                            n2 = u9e.n(i14, size5, jof.r(list6));
                            i11 += n2;
                            break;
                        }
                        n2 = 0;
                        i11 += n2;
                    case 31:
                        n2 = jof.z(i14, (List) nrf.l(obj, j));
                        i11 += n2;
                        break;
                    case 32:
                        n2 = jof.C(i14, (List) nrf.l(obj, j));
                        i11 += n2;
                        break;
                    case 33:
                        List list7 = (List) nrf.l(obj, j);
                        Class cls7 = jof.a;
                        int size6 = list7.size();
                        if (size6 != 0) {
                            n2 = u9e.n(i14, size6, jof.x(list7));
                            i11 += n2;
                            break;
                        }
                        n2 = 0;
                        i11 += n2;
                    case 34:
                        List list8 = (List) nrf.l(obj, j);
                        Class cls8 = jof.a;
                        int size7 = list8.size();
                        if (size7 != 0) {
                            n2 = u9e.n(i14, size7, jof.p(list8));
                            i11 += n2;
                            break;
                        }
                        n2 = 0;
                        i11 += n2;
                    case 35:
                        int D = jof.D((List) unsafe.getObject(obj, j));
                        if (D > 0) {
                            i11 = u9e.m(D, qaf.m(i14), D, i11);
                            break;
                        } else {
                            break;
                        }
                    case 36:
                        int A = jof.A((List) unsafe.getObject(obj, j));
                        if (A > 0) {
                            i11 = u9e.m(A, qaf.m(i14), A, i11);
                            break;
                        } else {
                            break;
                        }
                    case 37:
                        int c = jof.c((List) unsafe.getObject(obj, j));
                        if (c > 0) {
                            i11 = u9e.m(c, qaf.m(i14), c, i11);
                            break;
                        } else {
                            break;
                        }
                    case 38:
                        int k = jof.k((List) unsafe.getObject(obj, j));
                        if (k > 0) {
                            i11 = u9e.m(k, qaf.m(i14), k, i11);
                            break;
                        } else {
                            break;
                        }
                    case 39:
                        int t4 = jof.t((List) unsafe.getObject(obj, j));
                        if (t4 > 0) {
                            i11 = u9e.m(t4, qaf.m(i14), t4, i11);
                            break;
                        } else {
                            break;
                        }
                    case 40:
                        int D2 = jof.D((List) unsafe.getObject(obj, j));
                        if (D2 > 0) {
                            i11 = u9e.m(D2, qaf.m(i14), D2, i11);
                            break;
                        } else {
                            break;
                        }
                    case 41:
                        int A2 = jof.A((List) unsafe.getObject(obj, j));
                        if (A2 > 0) {
                            i11 = u9e.m(A2, qaf.m(i14), A2, i11);
                            break;
                        } else {
                            break;
                        }
                    case 42:
                        List list9 = (List) unsafe.getObject(obj, j);
                        Class cls9 = jof.a;
                        int size8 = list9.size();
                        if (size8 > 0) {
                            i11 = u9e.m(size8, qaf.m(i14), size8, i11);
                            break;
                        } else {
                            break;
                        }
                    case 43:
                        int v = jof.v((List) unsafe.getObject(obj, j));
                        if (v > 0) {
                            i11 = u9e.m(v, qaf.m(i14), v, i11);
                            break;
                        } else {
                            break;
                        }
                    case 44:
                        int r = jof.r((List) unsafe.getObject(obj, j));
                        if (r > 0) {
                            i11 = u9e.m(r, qaf.m(i14), r, i11);
                            break;
                        } else {
                            break;
                        }
                    case 45:
                        int A3 = jof.A((List) unsafe.getObject(obj, j));
                        if (A3 > 0) {
                            i11 = u9e.m(A3, qaf.m(i14), A3, i11);
                            break;
                        } else {
                            break;
                        }
                    case 46:
                        int D3 = jof.D((List) unsafe.getObject(obj, j));
                        if (D3 > 0) {
                            i11 = u9e.m(D3, qaf.m(i14), D3, i11);
                            break;
                        } else {
                            break;
                        }
                    case 47:
                        int x = jof.x((List) unsafe.getObject(obj, j));
                        if (x > 0) {
                            i11 = u9e.m(x, qaf.m(i14), x, i11);
                            break;
                        } else {
                            break;
                        }
                    case 48:
                        int p = jof.p((List) unsafe.getObject(obj, j));
                        if (p > 0) {
                            i11 = u9e.m(p, qaf.m(i14), p, i11);
                            break;
                        } else {
                            break;
                        }
                    case 49:
                        List list10 = (List) nrf.l(obj, j);
                        bof m = m(i10);
                        Class cls10 = jof.a;
                        int size9 = list10.size();
                        if (size9 == 0) {
                            i6 = 0;
                        } else {
                            i6 = 0;
                            for (int i17 = 0; i17 < size9; i17++) {
                                i6 = qaf.h(i14, (v4f) list10.get(i17), m) + i6;
                            }
                        }
                        i11 = i6 + i11;
                        break;
                    case 50:
                        Object l2 = nrf.l(obj, j);
                        Object t5 = t(i10);
                        nkfVar.getClass();
                        nkf.b(l2, t5);
                        break;
                    case v28.n0 /* 51 */:
                        if (q(i14, i10, obj)) {
                            i11 = u9e.l(i14 << 3, 8, i11);
                            break;
                        } else {
                            break;
                        }
                    case v28.o0 /* 52 */:
                        if (q(i14, i10, obj)) {
                            i11 = u9e.l(i14 << 3, 4, i11);
                            break;
                        } else {
                            break;
                        }
                    case v28.p0 /* 53 */:
                        if (q(i14, i10, obj)) {
                            long A4 = A(j, obj);
                            t3 = qaf.t(i14 << 3);
                            o3 = qaf.o(A4);
                            i11 += o3 + t3;
                            break;
                        } else {
                            break;
                        }
                    case v28.q0 /* 54 */:
                        if (q(i14, i10, obj)) {
                            n2 = qaf.n(i14, A(j, obj));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case v28.r0 /* 55 */:
                        if (q(i14, i10, obj)) {
                            int z2 = z(j, obj);
                            t3 = qaf.t(i14 << 3);
                            o3 = qaf.p(z2);
                            i11 += o3 + t3;
                            break;
                        } else {
                            break;
                        }
                    case 56:
                        if (q(i14, i10, obj)) {
                            n2 = qaf.r(i14);
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case v28.t0 /* 57 */:
                        if (q(i14, i10, obj)) {
                            n2 = qaf.v(i14);
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case v28.u0 /* 58 */:
                        if (q(i14, i10, obj)) {
                            i11 = u9e.l(i14 << 3, 1, i11);
                            break;
                        } else {
                            break;
                        }
                    case v28.v0 /* 59 */:
                        if (q(i14, i10, obj)) {
                            Object l3 = nrf.l(obj, j);
                            if (l3 instanceof x9f) {
                                n2 = qaf.i(i14, (x9f) l3);
                                i11 += n2;
                                break;
                            } else {
                                t3 = qaf.t(i14 << 3);
                                o3 = qaf.f((String) l3);
                                i11 += o3 + t3;
                                break;
                            }
                        } else {
                            break;
                        }
                    case v28.w0 /* 60 */:
                        if (q(i14, i10, obj)) {
                            n2 = jof.a(i14, nrf.l(obj, j), m(i10));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case v28.x0 /* 61 */:
                        if (q(i14, i10, obj)) {
                            n2 = qaf.i(i14, (x9f) nrf.l(obj, j));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case v28.y0 /* 62 */:
                        if (q(i14, i10, obj)) {
                            n2 = qaf.s(i14, z(j, obj));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case v28.z0 /* 63 */:
                        if (q(i14, i10, obj)) {
                            int z3 = z(j, obj);
                            t3 = qaf.t(i14 << 3);
                            o3 = qaf.p(z3);
                            i11 += o3 + t3;
                            break;
                        } else {
                            break;
                        }
                    case 64:
                        if (q(i14, i10, obj)) {
                            i11 = u9e.l(i14 << 3, 4, i11);
                            break;
                        } else {
                            break;
                        }
                    case 65:
                        if (q(i14, i10, obj)) {
                            i11 = u9e.l(i14 << 3, 8, i11);
                            break;
                        } else {
                            break;
                        }
                    case v28.C0 /* 66 */:
                        if (q(i14, i10, obj)) {
                            n2 = qaf.u(i14, z(j, obj));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case v28.D0 /* 67 */:
                        if (q(i14, i10, obj)) {
                            n2 = qaf.q(i14, A(j, obj));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case v28.E0 /* 68 */:
                        if (q(i14, i10, obj)) {
                            n2 = qaf.h(i14, (v4f) nrf.l(obj, j), m(i10));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                }
                i10 += 3;
                i7 = i13;
                i8 = i15;
                iArr = iArr2;
            }
            qqfVar2.getClass();
            return ((sef) obj).zzb.d() + i11;
        }
        int i18 = 1048575;
        int i19 = 0;
        int i20 = 0;
        int i21 = 0;
        while (i19 < iArr.length) {
            int y2 = y(i19);
            int i22 = iArr[i19];
            int i23 = (y2 & 267386880) >>> 20;
            int i24 = i9;
            if (i23 <= 17) {
                int i25 = iArr[i19 + 2];
                int i26 = i25 & 1048575;
                i = i24 << (i25 >>> 20);
                qqfVar = qqfVar2;
                if (i26 != i18) {
                    i21 = unsafe.getInt(obj, i26);
                    i18 = i26;
                }
            } else {
                qqfVar = qqfVar2;
                i = 0;
            }
            long j2 = y2 & 1048575;
            switch (i23) {
                case 0:
                    i2 = i24;
                    if ((i & i21) != 0) {
                        i20 = u9e.l(i22 << 3, 8, i20);
                        break;
                    } else {
                        break;
                    }
                case 1:
                    i2 = i24;
                    if ((i & i21) != 0) {
                        i20 = u9e.l(i22 << 3, 4, i20);
                        break;
                    } else {
                        break;
                    }
                case 2:
                    i2 = i24;
                    if ((i & i21) != 0) {
                        o2 = qaf.o(unsafe.getLong(obj, j2)) + qaf.t(i22 << 3);
                        i20 += o2;
                        break;
                    } else {
                        break;
                    }
                case 3:
                    i2 = i24;
                    if ((i & i21) != 0) {
                        o2 = qaf.n(i22, unsafe.getLong(obj, j2));
                        i20 += o2;
                        break;
                    } else {
                        break;
                    }
                case 4:
                    i2 = i24;
                    if ((i & i21) != 0) {
                        o2 = qaf.p(unsafe.getInt(obj, j2)) + qaf.t(i22 << 3);
                        i20 += o2;
                        break;
                    } else {
                        break;
                    }
                case 5:
                    i2 = i24;
                    if ((i & i21) != 0) {
                        o2 = qaf.r(i22);
                        i20 += o2;
                        break;
                    } else {
                        break;
                    }
                case 6:
                    i2 = i24;
                    if ((i & i21) != 0) {
                        o2 = qaf.v(i22);
                        i20 += o2;
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if ((i & i21) != 0) {
                        i2 = 1;
                        i20 = u9e.l(i22 << 3, 1, i20);
                        break;
                    }
                    i2 = 1;
                    break;
                case 8:
                    if ((i & i21) != 0) {
                        Object object = unsafe.getObject(obj, j2);
                        if (object instanceof x9f) {
                            i3 = qaf.i(i22, (x9f) object);
                            i20 += i3;
                        } else {
                            t = qaf.t(i22 << 3);
                            f = qaf.f((String) object);
                            i3 = f + t;
                            i20 += i3;
                        }
                    }
                    i2 = 1;
                    break;
                case 9:
                    if ((i & i21) != 0) {
                        i3 = jof.a(i22, unsafe.getObject(obj, j2), m(i19));
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 10:
                    if ((i & i21) != 0) {
                        i3 = qaf.i(i22, (x9f) unsafe.getObject(obj, j2));
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 11:
                    if ((i & i21) != 0) {
                        i3 = qaf.s(i22, unsafe.getInt(obj, j2));
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 12:
                    if ((i & i21) != 0) {
                        int i27 = unsafe.getInt(obj, j2);
                        t = qaf.t(i22 << 3);
                        f = qaf.p(i27);
                        i3 = f + t;
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 13:
                    if ((i & i21) != 0) {
                        i20 = u9e.l(i22 << 3, 4, i20);
                    }
                    i2 = 1;
                    break;
                case 14:
                    if ((i & i21) != 0) {
                        i20 = u9e.l(i22 << 3, 8, i20);
                    }
                    i2 = 1;
                    break;
                case 15:
                    if ((i & i21) != 0) {
                        i3 = qaf.u(i22, unsafe.getInt(obj, j2));
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 16:
                    if ((i & i21) != 0) {
                        i3 = qaf.q(i22, unsafe.getLong(obj, j2));
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 17:
                    if ((i & i21) != 0) {
                        i3 = qaf.h(i22, (v4f) unsafe.getObject(obj, j2), m(i19));
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 18:
                    i3 = jof.C(i22, (List) unsafe.getObject(obj, j2));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 19:
                    i3 = jof.z(i22, (List) unsafe.getObject(obj, j2));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 20:
                    List list11 = (List) unsafe.getObject(obj, j2);
                    Class cls11 = jof.a;
                    if (list11.size() != 0) {
                        i3 = u9e.n(i22, list11.size(), jof.c(list11));
                        i20 += i3;
                        i2 = 1;
                        break;
                    }
                    i3 = 0;
                    i20 += i3;
                    i2 = 1;
                case 21:
                    List list12 = (List) unsafe.getObject(obj, j2);
                    Class cls12 = jof.a;
                    int size10 = list12.size();
                    if (size10 != 0) {
                        i3 = u9e.n(i22, size10, jof.k(list12));
                        i20 += i3;
                        i2 = 1;
                        break;
                    }
                    i3 = 0;
                    i20 += i3;
                    i2 = 1;
                case 22:
                    List list13 = (List) unsafe.getObject(obj, j2);
                    Class cls13 = jof.a;
                    int size11 = list13.size();
                    if (size11 != 0) {
                        i3 = u9e.n(i22, size11, jof.t(list13));
                        i20 += i3;
                        i2 = 1;
                        break;
                    }
                    i3 = 0;
                    i20 += i3;
                    i2 = 1;
                case 23:
                    i3 = jof.C(i22, (List) unsafe.getObject(obj, j2));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 24:
                    i3 = jof.z(i22, (List) unsafe.getObject(obj, j2));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 25:
                    List list14 = (List) unsafe.getObject(obj, j2);
                    Class cls14 = jof.a;
                    int size12 = list14.size();
                    i20 += size12 == 0 ? 0 : (qaf.t(i22 << 3) + 1) * size12;
                    i2 = 1;
                    break;
                case 26:
                    i3 = jof.j(i22, (List) unsafe.getObject(obj, j2));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 27:
                    i3 = jof.b(i22, (List) unsafe.getObject(obj, j2), m(i19));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 28:
                    i3 = jof.o(i22, (List) unsafe.getObject(obj, j2));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 29:
                    List list15 = (List) unsafe.getObject(obj, j2);
                    Class cls15 = jof.a;
                    int size13 = list15.size();
                    if (size13 != 0) {
                        i3 = u9e.n(i22, size13, jof.v(list15));
                        i20 += i3;
                        i2 = 1;
                        break;
                    }
                    i3 = 0;
                    i20 += i3;
                    i2 = 1;
                case v28.S /* 30 */:
                    List list16 = (List) unsafe.getObject(obj, j2);
                    Class cls16 = jof.a;
                    int size14 = list16.size();
                    if (size14 != 0) {
                        i3 = u9e.n(i22, size14, jof.r(list16));
                        i20 += i3;
                        i2 = 1;
                        break;
                    }
                    i3 = 0;
                    i20 += i3;
                    i2 = 1;
                case 31:
                    i3 = jof.z(i22, (List) unsafe.getObject(obj, j2));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 32:
                    i3 = jof.C(i22, (List) unsafe.getObject(obj, j2));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 33:
                    List list17 = (List) unsafe.getObject(obj, j2);
                    Class cls17 = jof.a;
                    int size15 = list17.size();
                    if (size15 != 0) {
                        i3 = u9e.n(i22, size15, jof.x(list17));
                        i20 += i3;
                        i2 = 1;
                        break;
                    }
                    i3 = 0;
                    i20 += i3;
                    i2 = 1;
                case 34:
                    List list18 = (List) unsafe.getObject(obj, j2);
                    Class cls18 = jof.a;
                    int size16 = list18.size();
                    if (size16 != 0) {
                        i3 = u9e.n(i22, size16, jof.p(list18));
                        i20 += i3;
                        i2 = 1;
                        break;
                    }
                    i3 = 0;
                    i20 += i3;
                    i2 = 1;
                case 35:
                    int D4 = jof.D((List) unsafe.getObject(obj, j2));
                    if (D4 > 0) {
                        i20 = u9e.m(D4, qaf.m(i22), D4, i20);
                    }
                    i2 = 1;
                    break;
                case 36:
                    int A5 = jof.A((List) unsafe.getObject(obj, j2));
                    if (A5 > 0) {
                        i20 = u9e.m(A5, qaf.m(i22), A5, i20);
                    }
                    i2 = 1;
                    break;
                case 37:
                    int c2 = jof.c((List) unsafe.getObject(obj, j2));
                    if (c2 > 0) {
                        i20 = u9e.m(c2, qaf.m(i22), c2, i20);
                    }
                    i2 = 1;
                    break;
                case 38:
                    int k2 = jof.k((List) unsafe.getObject(obj, j2));
                    if (k2 > 0) {
                        i20 = u9e.m(k2, qaf.m(i22), k2, i20);
                    }
                    i2 = 1;
                    break;
                case 39:
                    int t6 = jof.t((List) unsafe.getObject(obj, j2));
                    if (t6 > 0) {
                        i20 = u9e.m(t6, qaf.m(i22), t6, i20);
                    }
                    i2 = 1;
                    break;
                case 40:
                    int D5 = jof.D((List) unsafe.getObject(obj, j2));
                    if (D5 > 0) {
                        i20 = u9e.m(D5, qaf.m(i22), D5, i20);
                    }
                    i2 = 1;
                    break;
                case 41:
                    int A6 = jof.A((List) unsafe.getObject(obj, j2));
                    if (A6 > 0) {
                        i20 = u9e.m(A6, qaf.m(i22), A6, i20);
                    }
                    i2 = 1;
                    break;
                case 42:
                    List list19 = (List) unsafe.getObject(obj, j2);
                    Class cls19 = jof.a;
                    int size17 = list19.size();
                    if (size17 > 0) {
                        i20 = u9e.m(size17, qaf.m(i22), size17, i20);
                    }
                    i2 = 1;
                    break;
                case 43:
                    int v2 = jof.v((List) unsafe.getObject(obj, j2));
                    if (v2 > 0) {
                        i20 = u9e.m(v2, qaf.m(i22), v2, i20);
                    }
                    i2 = 1;
                    break;
                case 44:
                    int r2 = jof.r((List) unsafe.getObject(obj, j2));
                    if (r2 > 0) {
                        i20 = u9e.m(r2, qaf.m(i22), r2, i20);
                    }
                    i2 = 1;
                    break;
                case 45:
                    int A7 = jof.A((List) unsafe.getObject(obj, j2));
                    if (A7 > 0) {
                        i20 = u9e.m(A7, qaf.m(i22), A7, i20);
                    }
                    i2 = 1;
                    break;
                case 46:
                    int D6 = jof.D((List) unsafe.getObject(obj, j2));
                    if (D6 > 0) {
                        i20 = u9e.m(D6, qaf.m(i22), D6, i20);
                    }
                    i2 = 1;
                    break;
                case 47:
                    int x2 = jof.x((List) unsafe.getObject(obj, j2));
                    if (x2 > 0) {
                        i20 = u9e.m(x2, qaf.m(i22), x2, i20);
                    }
                    i2 = 1;
                    break;
                case 48:
                    int p2 = jof.p((List) unsafe.getObject(obj, j2));
                    if (p2 > 0) {
                        i20 = u9e.m(p2, qaf.m(i22), p2, i20);
                    }
                    i2 = 1;
                    break;
                case 49:
                    List list20 = (List) unsafe.getObject(obj, j2);
                    bof m2 = m(i19);
                    Class cls20 = jof.a;
                    int size18 = list20.size();
                    if (size18 == 0) {
                        i4 = 0;
                    } else {
                        i4 = 0;
                        for (int i28 = 0; i28 < size18; i28++) {
                            i4 += qaf.h(i22, (v4f) list20.get(i28), m2);
                        }
                    }
                    i20 += i4;
                    i2 = 1;
                    break;
                case 50:
                    Object object2 = unsafe.getObject(obj, j2);
                    Object t7 = t(i19);
                    nkfVar.getClass();
                    nkf.b(object2, t7);
                    i2 = 1;
                    break;
                case v28.n0 /* 51 */:
                    if (q(i22, i19, obj)) {
                        i20 = u9e.l(i22 << 3, 8, i20);
                    }
                    i2 = 1;
                    break;
                case v28.o0 /* 52 */:
                    if (q(i22, i19, obj)) {
                        i20 = u9e.l(i22 << 3, 4, i20);
                    }
                    i2 = 1;
                    break;
                case v28.p0 /* 53 */:
                    if (q(i22, i19, obj)) {
                        i3 = qaf.o(A(j2, obj)) + qaf.t(i22 << 3);
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case v28.q0 /* 54 */:
                    if (q(i22, i19, obj)) {
                        i3 = qaf.n(i22, A(j2, obj));
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case v28.r0 /* 55 */:
                    if (q(i22, i19, obj)) {
                        int z4 = z(j2, obj);
                        t = qaf.t(i22 << 3);
                        f = qaf.p(z4);
                        i3 = f + t;
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 56:
                    if (q(i22, i19, obj)) {
                        i3 = qaf.r(i22);
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case v28.t0 /* 57 */:
                    if (q(i22, i19, obj)) {
                        i3 = qaf.v(i22);
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case v28.u0 /* 58 */:
                    if (q(i22, i19, obj)) {
                        i20 = u9e.l(i22 << 3, i24, i20);
                        i2 = i24;
                        break;
                    }
                    i2 = 1;
                    break;
                case v28.v0 /* 59 */:
                    if (q(i22, i19, obj)) {
                        Object object3 = unsafe.getObject(obj, j2);
                        if (object3 instanceof x9f) {
                            i5 = qaf.i(i22, (x9f) object3);
                            i20 += i5;
                        } else {
                            t2 = qaf.t(i22 << 3);
                            f2 = qaf.f((String) object3);
                            i5 = f2 + t2;
                            i20 += i5;
                        }
                    }
                    i2 = i24;
                    break;
                case v28.w0 /* 60 */:
                    if (q(i22, i19, obj)) {
                        i5 = jof.a(i22, unsafe.getObject(obj, j2), m(i19));
                        i20 += i5;
                    }
                    i2 = i24;
                    break;
                case v28.x0 /* 61 */:
                    if (q(i22, i19, obj)) {
                        i5 = qaf.i(i22, (x9f) unsafe.getObject(obj, j2));
                        i20 += i5;
                    }
                    i2 = i24;
                    break;
                case v28.y0 /* 62 */:
                    if (q(i22, i19, obj)) {
                        i5 = qaf.s(i22, z(j2, obj));
                        i20 += i5;
                    }
                    i2 = i24;
                    break;
                case v28.z0 /* 63 */:
                    if (q(i22, i19, obj)) {
                        int z5 = z(j2, obj);
                        t2 = qaf.t(i22 << 3);
                        f2 = qaf.p(z5);
                        i5 = f2 + t2;
                        i20 += i5;
                    }
                    i2 = i24;
                    break;
                case 64:
                    if (q(i22, i19, obj)) {
                        i20 = u9e.l(i22 << 3, 4, i20);
                    }
                    i2 = i24;
                    break;
                case 65:
                    if (q(i22, i19, obj)) {
                        i20 = u9e.l(i22 << 3, 8, i20);
                    }
                    i2 = i24;
                    break;
                case v28.C0 /* 66 */:
                    if (q(i22, i19, obj)) {
                        i5 = qaf.u(i22, z(j2, obj));
                        i20 += i5;
                    }
                    i2 = i24;
                    break;
                case v28.D0 /* 67 */:
                    if (q(i22, i19, obj)) {
                        i5 = qaf.q(i22, A(j2, obj));
                        i20 += i5;
                    }
                    i2 = i24;
                    break;
                case v28.E0 /* 68 */:
                    if (q(i22, i19, obj)) {
                        i5 = qaf.h(i22, (v4f) unsafe.getObject(obj, j2), m(i19));
                        i20 += i5;
                    }
                    i2 = i24;
                    break;
                default:
                    i2 = i24;
                    break;
            }
            i19 += 3;
            i9 = i2;
            qqfVar2 = qqfVar;
        }
        qqfVar2.getClass();
        return ((sef) obj).zzb.d() + i20;
    }
}
