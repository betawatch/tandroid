// default package

import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.security.AccessController;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class zb7 implements j2a {
    public static final int[] n = new int[0];
    public static final Unsafe o;
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final b05 e;
    public final boolean f;
    public final int[] g;
    public final int h;
    public final int i;
    public final ms7 j;
    public final ce6 k;
    public final w4f l;
    public final cr6 m;

    static {
        Unsafe unsafe;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new q2((byte) 1));
        } catch (Throwable unused) {
            unsafe = null;
        }
        o = unsafe;
    }

    public zb7(int[] iArr, Object[] objArr, int i, int i2, b05 b05Var, int[] iArr2, int i3, int i4, ms7 ms7Var, ce6 ce6Var, w4f w4fVar, nb4 nb4Var, cr6 cr6Var) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        this.f = vs8.B(b05Var);
        this.g = iArr2;
        this.h = i3;
        this.i = i4;
        this.j = ms7Var;
        this.k = ce6Var;
        this.l = w4fVar;
        this.e = b05Var;
        this.m = cr6Var;
    }

    public static Field F(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            StringBuilder p = vs8.p("Field ", str, " for ");
            p.append(cls.getName());
            p.append(" not found. Known fields are ");
            p.append(Arrays.toString(declaredFields));
            throw new RuntimeException(p.toString());
        }
    }

    public static int I(int i) {
        return (i & 267386880) >>> 20;
    }

    public static boolean p(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof b05) {
            return ((b05) obj).g();
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x032f  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0386  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0270  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static zb7 w(kb9 kb9Var, ms7 ms7Var, ce6 ce6Var, w4f w4fVar, nb4 nb4Var, cr6 cr6Var) {
        int i;
        int charAt;
        int i2;
        int i3;
        int i4;
        int[] iArr;
        int i5;
        int i6;
        int i7;
        int i8;
        char charAt2;
        int i9;
        char charAt3;
        int i10;
        char charAt4;
        int i11;
        char charAt5;
        int i12;
        char charAt6;
        int i13;
        char charAt7;
        int i14;
        char charAt8;
        int i15;
        char charAt9;
        int i16;
        int i17;
        int i18;
        int[] iArr2;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        Field F;
        char charAt10;
        int i27;
        int i28;
        int i29;
        Object obj;
        Field F2;
        Object obj2;
        Field F3;
        int i30;
        char charAt11;
        int i31;
        int i32;
        char charAt12;
        int i33;
        char charAt13;
        int i34;
        char charAt14;
        if (!(kb9Var instanceof kb9)) {
            wte.g();
            return null;
        }
        String str = kb9Var.b;
        int length = str.length();
        char c = 55296;
        if (str.charAt(0) >= 55296) {
            int i35 = 1;
            while (true) {
                i = i35 + 1;
                if (str.charAt(i35) < 55296) {
                    break;
                }
                i35 = i;
            }
        } else {
            i = 1;
        }
        int i36 = i + 1;
        int charAt15 = str.charAt(i);
        if (charAt15 >= 55296) {
            int i37 = charAt15 & 8191;
            int i38 = 13;
            while (true) {
                i34 = i36 + 1;
                charAt14 = str.charAt(i36);
                if (charAt14 < 55296) {
                    break;
                }
                i37 |= (charAt14 & 8191) << i38;
                i38 += 13;
                i36 = i34;
            }
            charAt15 = i37 | (charAt14 << i38);
            i36 = i34;
        }
        if (charAt15 == 0) {
            i3 = 0;
            i6 = 0;
            charAt = 0;
            i2 = 0;
            i5 = 0;
            i7 = 0;
            iArr = n;
            i4 = 0;
        } else {
            int i39 = i36 + 1;
            int charAt16 = str.charAt(i36);
            if (charAt16 >= 55296) {
                int i40 = charAt16 & 8191;
                int i41 = 13;
                while (true) {
                    i15 = i39 + 1;
                    charAt9 = str.charAt(i39);
                    if (charAt9 < 55296) {
                        break;
                    }
                    i40 |= (charAt9 & 8191) << i41;
                    i41 += 13;
                    i39 = i15;
                }
                charAt16 = i40 | (charAt9 << i41);
                i39 = i15;
            }
            int i42 = i39 + 1;
            int charAt17 = str.charAt(i39);
            if (charAt17 >= 55296) {
                int i43 = charAt17 & 8191;
                int i44 = 13;
                while (true) {
                    i14 = i42 + 1;
                    charAt8 = str.charAt(i42);
                    if (charAt8 < 55296) {
                        break;
                    }
                    i43 |= (charAt8 & 8191) << i44;
                    i44 += 13;
                    i42 = i14;
                }
                charAt17 = i43 | (charAt8 << i44);
                i42 = i14;
            }
            int i45 = i42 + 1;
            int charAt18 = str.charAt(i42);
            if (charAt18 >= 55296) {
                int i46 = charAt18 & 8191;
                int i47 = 13;
                while (true) {
                    i13 = i45 + 1;
                    charAt7 = str.charAt(i45);
                    if (charAt7 < 55296) {
                        break;
                    }
                    i46 |= (charAt7 & 8191) << i47;
                    i47 += 13;
                    i45 = i13;
                }
                charAt18 = i46 | (charAt7 << i47);
                i45 = i13;
            }
            int i48 = i45 + 1;
            int charAt19 = str.charAt(i45);
            if (charAt19 >= 55296) {
                int i49 = charAt19 & 8191;
                int i50 = 13;
                while (true) {
                    i12 = i48 + 1;
                    charAt6 = str.charAt(i48);
                    if (charAt6 < 55296) {
                        break;
                    }
                    i49 |= (charAt6 & 8191) << i50;
                    i50 += 13;
                    i48 = i12;
                }
                charAt19 = i49 | (charAt6 << i50);
                i48 = i12;
            }
            int i51 = i48 + 1;
            charAt = str.charAt(i48);
            if (charAt >= 55296) {
                int i52 = charAt & 8191;
                int i53 = 13;
                while (true) {
                    i11 = i51 + 1;
                    charAt5 = str.charAt(i51);
                    if (charAt5 < 55296) {
                        break;
                    }
                    i52 |= (charAt5 & 8191) << i53;
                    i53 += 13;
                    i51 = i11;
                }
                charAt = i52 | (charAt5 << i53);
                i51 = i11;
            }
            int i54 = i51 + 1;
            int charAt20 = str.charAt(i51);
            if (charAt20 >= 55296) {
                int i55 = charAt20 & 8191;
                int i56 = 13;
                while (true) {
                    i10 = i54 + 1;
                    charAt4 = str.charAt(i54);
                    if (charAt4 < 55296) {
                        break;
                    }
                    i55 |= (charAt4 & 8191) << i56;
                    i56 += 13;
                    i54 = i10;
                }
                charAt20 = i55 | (charAt4 << i56);
                i54 = i10;
            }
            int i57 = i54 + 1;
            int charAt21 = str.charAt(i54);
            if (charAt21 >= 55296) {
                int i58 = charAt21 & 8191;
                int i59 = 13;
                while (true) {
                    i9 = i57 + 1;
                    charAt3 = str.charAt(i57);
                    if (charAt3 < 55296) {
                        break;
                    }
                    i58 |= (charAt3 & 8191) << i59;
                    i59 += 13;
                    i57 = i9;
                }
                charAt21 = i58 | (charAt3 << i59);
                i57 = i9;
            }
            int i60 = i57 + 1;
            int charAt22 = str.charAt(i57);
            if (charAt22 >= 55296) {
                int i61 = charAt22 & 8191;
                int i62 = 13;
                while (true) {
                    i8 = i60 + 1;
                    charAt2 = str.charAt(i60);
                    if (charAt2 < 55296) {
                        break;
                    }
                    i61 |= (charAt2 & 8191) << i62;
                    i62 += 13;
                    i60 = i8;
                }
                charAt22 = i61 | (charAt2 << i62);
                i60 = i8;
            }
            int[] iArr3 = new int[charAt22 + charAt20 + charAt21];
            int i63 = (charAt16 << 1) + charAt17;
            int i64 = charAt20;
            i2 = charAt18;
            i3 = i64;
            i4 = charAt16;
            i36 = i60;
            iArr = iArr3;
            i5 = charAt19;
            i6 = i63;
            i7 = charAt22;
        }
        Object[] objArr = kb9Var.c;
        Class<?> cls = kb9Var.a.getClass();
        int[] iArr4 = new int[charAt * 3];
        Object[] objArr2 = new Object[charAt << 1];
        int i65 = i7 + i3;
        int i66 = i65;
        int i67 = i7;
        int i68 = 0;
        int i69 = 0;
        while (i36 < length) {
            int i70 = i36 + 1;
            int charAt23 = str.charAt(i36);
            if (charAt23 >= c) {
                int i71 = charAt23 & 8191;
                int i72 = i70;
                int i73 = 13;
                while (true) {
                    i33 = i72 + 1;
                    charAt13 = str.charAt(i72);
                    if (charAt13 < c) {
                        break;
                    }
                    i71 |= (charAt13 & 8191) << i73;
                    i73 += 13;
                    i72 = i33;
                }
                charAt23 = i71 | (charAt13 << i73);
                i16 = i33;
            } else {
                i16 = i70;
            }
            int i74 = i16 + 1;
            int charAt24 = str.charAt(i16);
            if (charAt24 >= c) {
                int i75 = charAt24 & 8191;
                int i76 = i74;
                int i77 = 13;
                while (true) {
                    i32 = i76 + 1;
                    charAt12 = str.charAt(i76);
                    i17 = length;
                    if (charAt12 < 55296) {
                        break;
                    }
                    i75 |= (charAt12 & 8191) << i77;
                    i77 += 13;
                    i76 = i32;
                    length = i17;
                }
                charAt24 = i75 | (charAt12 << i77);
                i18 = i32;
            } else {
                i17 = length;
                i18 = i74;
            }
            int i78 = charAt24 & yv7.d4;
            int i79 = charAt23;
            if ((charAt24 & 1024) != 0) {
                iArr[i68] = i69;
                i68++;
            }
            int i80 = i4;
            Unsafe unsafe = o;
            if (i78 >= 51) {
                int i81 = i18 + 1;
                int charAt25 = str.charAt(i18);
                if (charAt25 >= 55296) {
                    int i82 = charAt25 & 8191;
                    int i83 = i81;
                    int i84 = 13;
                    while (true) {
                        i30 = i83 + 1;
                        charAt11 = str.charAt(i83);
                        i31 = i82;
                        if (charAt11 < 55296) {
                            break;
                        }
                        i82 = i31 | ((charAt11 & 8191) << i84);
                        i84 += 13;
                        i83 = i30;
                    }
                    charAt25 = i31 | (charAt11 << i84);
                    i28 = i30;
                } else {
                    i28 = i81;
                }
                int i85 = charAt25;
                int i86 = i78 - 51;
                int i87 = i28;
                if (i86 == 9 || i86 == 17) {
                    i29 = i6 + 1;
                    objArr2[((i69 / 3) << 1) + 1] = objArr[i6];
                } else {
                    if (i86 == 12 && (vs8.c(kb9Var.a(), 1) || (charAt24 & 2048) != 0)) {
                        i29 = i6 + 1;
                        objArr2[((i69 / 3) << 1) + 1] = objArr[i6];
                    }
                    int i88 = i85 << 1;
                    obj = objArr[i88];
                    if (obj instanceof Field) {
                        F2 = F(cls, (String) obj);
                        objArr[i88] = F2;
                    } else {
                        F2 = (Field) obj;
                    }
                    iArr2 = iArr4;
                    i19 = i65;
                    i26 = (int) unsafe.objectFieldOffset(F2);
                    int i89 = i88 + 1;
                    obj2 = objArr[i89];
                    if (obj2 instanceof Field) {
                        F3 = F(cls, (String) obj2);
                        objArr[i89] = F3;
                    } else {
                        F3 = (Field) obj2;
                    }
                    i22 = (int) unsafe.objectFieldOffset(F3);
                    i23 = i87;
                    i25 = 0;
                }
                i6 = i29;
                int i882 = i85 << 1;
                obj = objArr[i882];
                if (obj instanceof Field) {
                }
                iArr2 = iArr4;
                i19 = i65;
                i26 = (int) unsafe.objectFieldOffset(F2);
                int i892 = i882 + 1;
                obj2 = objArr[i892];
                if (obj2 instanceof Field) {
                }
                i22 = (int) unsafe.objectFieldOffset(F3);
                i23 = i87;
                i25 = 0;
            } else {
                iArr2 = iArr4;
                i19 = i65;
                int i90 = i6 + 1;
                Field F4 = F(cls, (String) objArr[i6]);
                if (i78 == 9 || i78 == 17) {
                    i20 = i90;
                    objArr2[((i69 / 3) << 1) + 1] = F4.getType();
                } else {
                    if (i78 == 27 || i78 == 49) {
                        i27 = i6 + 2;
                        objArr2[((i69 / 3) << 1) + 1] = objArr[i90];
                    } else if (i78 == 12 || i78 == 30 || i78 == 44) {
                        i20 = i90;
                        if (kb9Var.a() == 1 || (charAt24 & 2048) != 0) {
                            i27 = i6 + 2;
                            objArr2[((i69 / 3) << 1) + 1] = objArr[i20];
                        }
                    } else if (i78 == 50) {
                        int i91 = i67 + 1;
                        iArr[i67] = i69;
                        int i92 = (i69 / 3) << 1;
                        i20 = i6 + 2;
                        objArr2[i92] = objArr[i90];
                        if ((charAt24 & 2048) != 0) {
                            i21 = i6 + 3;
                            objArr2[i92 + 1] = objArr[i20];
                            i67 = i91;
                            int objectFieldOffset = (int) unsafe.objectFieldOffset(F4);
                            if ((charAt24 & TLObject.FLAG_12) != 0 || i78 > 17) {
                                i22 = 1048575;
                                i23 = i18;
                                i24 = 0;
                            } else {
                                int i93 = i18 + 1;
                                int charAt26 = str.charAt(i18);
                                if (charAt26 >= 55296) {
                                    int i94 = charAt26 & 8191;
                                    int i95 = 13;
                                    while (true) {
                                        i23 = i93 + 1;
                                        charAt10 = str.charAt(i93);
                                        if (charAt10 < 55296) {
                                            break;
                                        }
                                        i94 |= (charAt10 & 8191) << i95;
                                        i95 += 13;
                                        i93 = i23;
                                    }
                                    charAt26 = i94 | (charAt10 << i95);
                                } else {
                                    i23 = i93;
                                }
                                int i96 = (charAt26 / 32) + (i80 << 1);
                                Object obj3 = objArr[i96];
                                if (obj3 instanceof Field) {
                                    F = (Field) obj3;
                                } else {
                                    F = F(cls, (String) obj3);
                                    objArr[i96] = F;
                                }
                                i22 = (int) unsafe.objectFieldOffset(F);
                                i24 = charAt26 % 32;
                            }
                            if (i78 >= 18 || i78 > 49) {
                                i6 = i21;
                            } else {
                                iArr[i66] = objectFieldOffset;
                                i6 = i21;
                                i66++;
                            }
                            i25 = i24;
                            i26 = objectFieldOffset;
                        } else {
                            i67 = i91;
                        }
                    } else {
                        i20 = i90;
                    }
                    i21 = i27;
                    int objectFieldOffset2 = (int) unsafe.objectFieldOffset(F4);
                    if ((charAt24 & TLObject.FLAG_12) != 0) {
                    }
                    i22 = 1048575;
                    i23 = i18;
                    i24 = 0;
                    if (i78 >= 18) {
                    }
                    i6 = i21;
                    i25 = i24;
                    i26 = objectFieldOffset2;
                }
                i21 = i20;
                int objectFieldOffset22 = (int) unsafe.objectFieldOffset(F4);
                if ((charAt24 & TLObject.FLAG_12) != 0) {
                }
                i22 = 1048575;
                i23 = i18;
                i24 = 0;
                if (i78 >= 18) {
                }
                i6 = i21;
                i25 = i24;
                i26 = objectFieldOffset22;
            }
            int i97 = i69 + 1;
            iArr2[i69] = i79;
            int i98 = i69 + 2;
            String str2 = str;
            iArr2[i97] = ((charAt24 & 512) != 0 ? TLObject.FLAG_29 : 0) | ((charAt24 & 256) != 0 ? TLObject.FLAG_28 : 0) | ((charAt24 & 2048) != 0 ? TLObject.FLAG_31 : 0) | (i78 << 20) | i26;
            i69 += 3;
            iArr2[i98] = (i25 << 20) | i22;
            str = str2;
            i36 = i23;
            length = i17;
            i4 = i80;
            iArr4 = iArr2;
            i65 = i19;
            c = 55296;
        }
        return new zb7(iArr4, objArr2, i2, i5, kb9Var.a, iArr, i7, i65, ms7Var, ce6Var, w4fVar, nb4Var, cr6Var);
    }

    public static long x(int i) {
        return i & 1048575;
    }

    public static int y(long j, Object obj) {
        return ((Integer) j5f.h(j, obj)).intValue();
    }

    public static long z(long j, Object obj) {
        return ((Long) j5f.h(j, obj)).longValue();
    }

    public final int A(int i) {
        if (i < this.c || i > this.d) {
            return -1;
        }
        int[] iArr = this.a;
        int length = (iArr.length / 3) - 1;
        int i2 = 0;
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

    public final void B(Object obj, long j, bh0 bh0Var, j2a j2aVar, mb4 mb4Var) {
        int u;
        this.k.getClass();
        oy5 a = ce6.a(j, obj);
        pm2 pm2Var = (pm2) bh0Var.d;
        int i = bh0Var.a;
        if ((i & 7) != 3) {
            throw dz5.b();
        }
        do {
            b05 a2 = j2aVar.a();
            bh0Var.e(a2, j2aVar, mb4Var);
            j2aVar.c(a2);
            a.add(a2);
            if (pm2Var.c() || bh0Var.c != 0) {
                return;
            } else {
                u = pm2Var.u();
            }
        } while (u == i);
        bh0Var.c = u;
    }

    public final void C(Object obj, int i, bh0 bh0Var, j2a j2aVar, mb4 mb4Var) {
        int u;
        this.k.getClass();
        oy5 a = ce6.a(i & 1048575, obj);
        pm2 pm2Var = (pm2) bh0Var.d;
        int i2 = bh0Var.a;
        if ((i2 & 7) != 2) {
            throw dz5.b();
        }
        do {
            b05 a2 = j2aVar.a();
            bh0Var.f(a2, j2aVar, mb4Var);
            j2aVar.c(a2);
            a.add(a2);
            if (pm2Var.c() || bh0Var.c != 0) {
                return;
            } else {
                u = pm2Var.u();
            }
        } while (u == i2);
        bh0Var.c = u;
    }

    public final void D(int i, bh0 bh0Var, Object obj) {
        pm2 pm2Var = (pm2) bh0Var.d;
        if ((536870912 & i) != 0) {
            bh0Var.B(2);
            j5f.o(i & 1048575, obj, pm2Var.t());
            return;
        }
        int i2 = i & 1048575;
        if (!this.f) {
            j5f.o(i2, obj, bh0Var.h());
        } else {
            bh0Var.B(2);
            j5f.o(i2, obj, pm2Var.s());
        }
    }

    public final void E(int i, bh0 bh0Var, Object obj) {
        boolean z = (536870912 & i) != 0;
        ce6 ce6Var = this.k;
        int i2 = i & 1048575;
        if (z) {
            ce6Var.getClass();
            bh0Var.v(ce6.a(i2, obj), true);
        } else {
            ce6Var.getClass();
            bh0Var.v(ce6.a(i2, obj), false);
        }
    }

    public final void G(int i, Object obj) {
        int i2 = this.a[i + 2];
        long j = 1048575 & i2;
        if (j == 1048575) {
            return;
        }
        j5f.m(j, obj, j5f.f(j, obj) | (1 << (i2 >>> 20)));
    }

    public final void H(int i, int i2, Object obj) {
        j5f.m(this.a[i2 + 2] & 1048575, obj, i);
    }

    public final int J(int i) {
        return this.a[i + 1];
    }

    @Override // j2a
    public final b05 a() {
        this.j.getClass();
        return this.e.i();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // j2a
    public final void b(Object obj, Object obj2) {
        Object obj3;
        if (!p(obj)) {
            ji6.j(obj, "Mutating immutable message: ");
            return;
        }
        obj2.getClass();
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i >= iArr.length) {
                m2a.k(this.l, obj, obj2);
                return;
            }
            int J = J(i);
            long j = 1048575 & J;
            int i2 = iArr[i];
            switch (I(J)) {
                case 0:
                    if (n(i, obj2)) {
                        i5f i5fVar = j5f.c;
                        obj3 = obj;
                        i5fVar.f(obj3, j, i5fVar.b(j, obj2));
                        G(i, obj3);
                        break;
                    }
                    obj3 = obj;
                    break;
                case 1:
                    if (n(i, obj2)) {
                        i5f i5fVar2 = j5f.c;
                        i5fVar2.g(obj, j, i5fVar2.c(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 2:
                    if (n(i, obj2)) {
                        j5f.n(obj, j, j5f.g(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 3:
                    if (n(i, obj2)) {
                        j5f.n(obj, j, j5f.g(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 4:
                    if (n(i, obj2)) {
                        j5f.m(j, obj, j5f.f(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 5:
                    if (n(i, obj2)) {
                        j5f.n(obj, j, j5f.g(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 6:
                    if (n(i, obj2)) {
                        j5f.m(j, obj, j5f.f(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 7:
                    if (n(i, obj2)) {
                        i5f i5fVar3 = j5f.c;
                        i5fVar3.d(obj, j, i5fVar3.a(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 8:
                    if (n(i, obj2)) {
                        j5f.o(j, obj, j5f.h(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 9:
                    s(i, obj, obj2);
                    obj3 = obj;
                    break;
                case 10:
                    if (n(i, obj2)) {
                        j5f.o(j, obj, j5f.h(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 11:
                    if (n(i, obj2)) {
                        j5f.m(j, obj, j5f.f(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 12:
                    if (n(i, obj2)) {
                        j5f.m(j, obj, j5f.f(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 13:
                    if (n(i, obj2)) {
                        j5f.m(j, obj, j5f.f(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 14:
                    if (n(i, obj2)) {
                        j5f.n(obj, j, j5f.g(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 15:
                    if (n(i, obj2)) {
                        j5f.m(j, obj, j5f.f(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 16:
                    if (n(i, obj2)) {
                        j5f.n(obj, j, j5f.g(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 17:
                    s(i, obj, obj2);
                    obj3 = obj;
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
                case yv7.S /* 30 */:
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
                    this.k.getClass();
                    oy5 oy5Var = (oy5) j5f.h(j, obj);
                    oy5 oy5Var2 = (oy5) j5f.h(j, obj2);
                    int size = oy5Var.size();
                    int size2 = oy5Var2.size();
                    if (size > 0 && size2 > 0) {
                        if (!((t3) oy5Var).a) {
                            oy5Var = ((h59) oy5Var).h(size2 + size);
                        }
                        oy5Var.addAll(oy5Var2);
                    }
                    if (size > 0) {
                        oy5Var2 = oy5Var;
                    }
                    j5f.o(j, obj, oy5Var2);
                    obj3 = obj;
                    break;
                case 50:
                    Class cls = m2a.a;
                    Object h = j5f.h(j, obj);
                    Object h2 = j5f.h(j, obj2);
                    this.m.getClass();
                    j5f.o(j, obj, cr6.a(h, h2));
                    obj3 = obj;
                    break;
                case yv7.n0 /* 51 */:
                case yv7.o0 /* 52 */:
                case yv7.p0 /* 53 */:
                case yv7.q0 /* 54 */:
                case yv7.r0 /* 55 */:
                case 56:
                case yv7.t0 /* 57 */:
                case yv7.u0 /* 58 */:
                case yv7.v0 /* 59 */:
                    if (q(i2, i, obj2)) {
                        j5f.o(j, obj, j5f.h(j, obj2));
                        H(i2, i, obj);
                    }
                    obj3 = obj;
                    break;
                case yv7.w0 /* 60 */:
                    t(i, obj, obj2);
                    obj3 = obj;
                    break;
                case yv7.x0 /* 61 */:
                case yv7.y0 /* 62 */:
                case yv7.z0 /* 63 */:
                case 64:
                case 65:
                case yv7.C0 /* 66 */:
                case yv7.D0 /* 67 */:
                    if (q(i2, i, obj2)) {
                        j5f.o(j, obj, j5f.h(j, obj2));
                        H(i2, i, obj);
                    }
                    obj3 = obj;
                    break;
                case yv7.E0 /* 68 */:
                    t(i, obj, obj2);
                    obj3 = obj;
                    break;
                default:
                    obj3 = obj;
                    break;
            }
            i += 3;
            obj = obj3;
        }
    }

    @Override // j2a
    public final void c(Object obj) {
        if (p(obj)) {
            if (obj instanceof b05) {
                b05 b05Var = (b05) obj;
                b05Var.k(ConnectionsManager.DEFAULT_DATACENTER_ID);
                b05Var.memoizedHashCode = 0;
                b05Var.h();
            }
            int[] iArr = this.a;
            int length = iArr.length;
            for (int i = 0; i < length; i += 3) {
                int J = J(i);
                long j = 1048575 & J;
                int I = I(J);
                Unsafe unsafe = o;
                if (I != 9) {
                    if (I != 60 && I != 68) {
                        switch (I) {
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
                            case yv7.S /* 30 */:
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
                                this.k.getClass();
                                t3 t3Var = (t3) ((oy5) j5f.h(j, obj));
                                if (t3Var.a) {
                                    t3Var.a = false;
                                    break;
                                } else {
                                    break;
                                }
                            case 50:
                                Object object = unsafe.getObject(obj, j);
                                if (object != null) {
                                    this.m.getClass();
                                    ((br6) object).a = false;
                                    unsafe.putObject(obj, j, object);
                                    break;
                                } else {
                                    break;
                                }
                        }
                    } else if (q(iArr[i], i, obj)) {
                        m(i).c(unsafe.getObject(obj, j));
                    }
                }
                if (n(i, obj)) {
                    m(i).c(unsafe.getObject(obj, j));
                }
            }
            this.l.getClass();
            v4f v4fVar = ((b05) obj).unknownFields;
            if (v4fVar.e) {
                v4fVar.e = false;
            }
        }
    }

    @Override // j2a
    public final boolean d(Object obj) {
        int i;
        int i2;
        int i3;
        int i4 = 1048575;
        int i5 = 0;
        int i6 = 0;
        while (i6 < this.h) {
            int i7 = this.g[i6];
            int[] iArr = this.a;
            int i8 = iArr[i7];
            int J = J(i7);
            int i9 = iArr[i7 + 2];
            int i10 = i9 & 1048575;
            int i11 = 1 << (i9 >>> 20);
            if (i10 != i4) {
                if (i10 != 1048575) {
                    i5 = o.getInt(obj, i10);
                }
                i2 = i7;
                i3 = i5;
                i = i10;
            } else {
                int i12 = i5;
                i = i4;
                i2 = i7;
                i3 = i12;
            }
            if ((268435456 & J) == 0 || o(obj, i2, i, i3, i11)) {
                int I = I(J);
                if (I == 9 || I == 17) {
                    if (o(obj, i2, i, i3, i11) && !m(i2).d(j5f.h(J & 1048575, obj))) {
                    }
                    i6++;
                    i4 = i;
                    i5 = i3;
                } else {
                    if (I != 27) {
                        if (I == 60 || I == 68) {
                            if (q(i8, i2, obj) && !m(i2).d(j5f.h(J & 1048575, obj))) {
                            }
                            i6++;
                            i4 = i;
                            i5 = i3;
                        } else if (I != 49) {
                            if (I == 50) {
                                Object h = j5f.h(J & 1048575, obj);
                                this.m.getClass();
                                br6 br6Var = (br6) h;
                                if (br6Var.isEmpty()) {
                                    continue;
                                } else {
                                    if (((r0g) ((ar6) this.b[(i2 / 3) << 1]).a.c).a == u0g.r) {
                                        j2a j2aVar = null;
                                        for (Object obj2 : br6Var.values()) {
                                            if (j2aVar == null) {
                                                j2aVar = f59.c.a(obj2.getClass());
                                            }
                                            if (!j2aVar.d(obj2)) {
                                            }
                                        }
                                    } else {
                                        continue;
                                    }
                                }
                            } else {
                                continue;
                            }
                            i6++;
                            i4 = i;
                            i5 = i3;
                        }
                    }
                    List list = (List) j5f.h(J & 1048575, obj);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        j2a m = m(i2);
                        for (int i13 = 0; i13 < list.size(); i13++) {
                            if (m.d(list.get(i13))) {
                            }
                        }
                    }
                    i6++;
                    i4 = i;
                    i5 = i3;
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0069, code lost:
    
        if (m2a.l(j5f.h(r7, r12), j5f.h(r7, r13)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x007d, code lost:
    
        if (j5f.g(r7, r12) == j5f.g(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x008f, code lost:
    
        if (j5f.f(r7, r12) == j5f.f(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00a3, code lost:
    
        if (j5f.g(r7, r12) == j5f.g(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00b5, code lost:
    
        if (j5f.f(r7, r12) == j5f.f(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00c7, code lost:
    
        if (j5f.f(r7, r12) == j5f.f(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00d9, code lost:
    
        if (j5f.f(r7, r12) == j5f.f(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00ef, code lost:
    
        if (m2a.l(j5f.h(r7, r12), j5f.h(r7, r13)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0105, code lost:
    
        if (m2a.l(j5f.h(r7, r12), j5f.h(r7, r13)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x011b, code lost:
    
        if (m2a.l(j5f.h(r7, r12), j5f.h(r7, r13)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x012f, code lost:
    
        if (r5.a(r7, r12) == r5.a(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0141, code lost:
    
        if (j5f.f(r7, r12) == j5f.f(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0155, code lost:
    
        if (j5f.g(r7, r12) == j5f.g(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0167, code lost:
    
        if (j5f.f(r7, r12) == j5f.f(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x017a, code lost:
    
        if (j5f.g(r7, r12) == j5f.g(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x018d, code lost:
    
        if (j5f.g(r7, r12) == j5f.g(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01a8, code lost:
    
        if (java.lang.Float.floatToIntBits(r5.c(r7, r12)) == java.lang.Float.floatToIntBits(r5.c(r7, r13))) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x01c5, code lost:
    
        if (java.lang.Double.doubleToLongBits(r5.b(r7, r12)) != java.lang.Double.doubleToLongBits(r5.b(r7, r13))) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0037, code lost:
    
        if (m2a.l(j5f.h(r7, r12), j5f.h(r7, r13)) != false) goto L105;
     */
    @Override // j2a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean e(b05 b05Var, b05 b05Var2) {
        int[] iArr = this.a;
        int length = iArr.length;
        int i = 0;
        while (true) {
            boolean z = true;
            if (i < length) {
                int J = J(i);
                long j = J & 1048575;
                switch (I(J)) {
                    case 0:
                        if (j(b05Var, b05Var2, i)) {
                            i5f i5fVar = j5f.c;
                            break;
                        }
                        z = false;
                        break;
                    case 1:
                        if (j(b05Var, b05Var2, i)) {
                            i5f i5fVar2 = j5f.c;
                            break;
                        }
                        z = false;
                        break;
                    case 2:
                        if (j(b05Var, b05Var2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 3:
                        if (j(b05Var, b05Var2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 4:
                        if (j(b05Var, b05Var2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 5:
                        if (j(b05Var, b05Var2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 6:
                        if (j(b05Var, b05Var2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 7:
                        if (j(b05Var, b05Var2, i)) {
                            i5f i5fVar3 = j5f.c;
                            break;
                        }
                        z = false;
                        break;
                    case 8:
                        if (j(b05Var, b05Var2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 9:
                        if (j(b05Var, b05Var2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 10:
                        if (j(b05Var, b05Var2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 11:
                        if (j(b05Var, b05Var2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 12:
                        if (j(b05Var, b05Var2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 13:
                        if (j(b05Var, b05Var2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 14:
                        if (j(b05Var, b05Var2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 15:
                        if (j(b05Var, b05Var2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 16:
                        if (j(b05Var, b05Var2, i)) {
                            break;
                        }
                        z = false;
                        break;
                    case 17:
                        if (j(b05Var, b05Var2, i)) {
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
                    case yv7.S /* 30 */:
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
                        z = m2a.l(j5f.h(j, b05Var), j5f.h(j, b05Var2));
                        break;
                    case 50:
                        z = m2a.l(j5f.h(j, b05Var), j5f.h(j, b05Var2));
                        break;
                    case yv7.n0 /* 51 */:
                    case yv7.o0 /* 52 */:
                    case yv7.p0 /* 53 */:
                    case yv7.q0 /* 54 */:
                    case yv7.r0 /* 55 */:
                    case 56:
                    case yv7.t0 /* 57 */:
                    case yv7.u0 /* 58 */:
                    case yv7.v0 /* 59 */:
                    case yv7.w0 /* 60 */:
                    case yv7.x0 /* 61 */:
                    case yv7.y0 /* 62 */:
                    case yv7.z0 /* 63 */:
                    case 64:
                    case 65:
                    case yv7.C0 /* 66 */:
                    case yv7.D0 /* 67 */:
                    case yv7.E0 /* 68 */:
                        long j2 = iArr[i + 2] & 1048575;
                        if (j5f.f(j2, b05Var) == j5f.f(j2, b05Var2)) {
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
                if (b05Var.unknownFields.equals(b05Var2.unknownFields)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:103:0x01ed, code lost:
    
        if (r4 != false) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00d5, code lost:
    
        if (r4 != false) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x01f0, code lost:
    
        r3 = r8 + r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x01ef, code lost:
    
        r8 = 1231;
     */
    @Override // j2a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int f(b05 b05Var) {
        int i;
        int b;
        int i2;
        int[] iArr = this.a;
        int length = iArr.length;
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4 += 3) {
            int J = J(i4);
            int i5 = iArr[i4];
            long j = 1048575 & J;
            int i6 = 1237;
            int i7 = 37;
            switch (I(J)) {
                case 0:
                    i = i3 * 53;
                    b = py5.b(Double.doubleToLongBits(j5f.c.b(j, b05Var)));
                    i3 = b + i;
                    break;
                case 1:
                    i = i3 * 53;
                    b = Float.floatToIntBits(j5f.c.c(j, b05Var));
                    i3 = b + i;
                    break;
                case 2:
                    i = i3 * 53;
                    b = py5.b(j5f.g(j, b05Var));
                    i3 = b + i;
                    break;
                case 3:
                    i = i3 * 53;
                    b = py5.b(j5f.g(j, b05Var));
                    i3 = b + i;
                    break;
                case 4:
                    i = i3 * 53;
                    b = j5f.f(j, b05Var);
                    i3 = b + i;
                    break;
                case 5:
                    i = i3 * 53;
                    b = py5.b(j5f.g(j, b05Var));
                    i3 = b + i;
                    break;
                case 6:
                    i = i3 * 53;
                    b = j5f.f(j, b05Var);
                    i3 = b + i;
                    break;
                case 7:
                    i2 = i3 * 53;
                    boolean a = j5f.c.a(j, b05Var);
                    Charset charset = py5.a;
                    break;
                case 8:
                    i = i3 * 53;
                    b = ((String) j5f.h(j, b05Var)).hashCode();
                    i3 = b + i;
                    break;
                case 9:
                    Object h = j5f.h(j, b05Var);
                    if (h != null) {
                        i7 = h.hashCode();
                    }
                    i3 = (i3 * 53) + i7;
                    break;
                case 10:
                    i = i3 * 53;
                    b = j5f.h(j, b05Var).hashCode();
                    i3 = b + i;
                    break;
                case 11:
                    i = i3 * 53;
                    b = j5f.f(j, b05Var);
                    i3 = b + i;
                    break;
                case 12:
                    i = i3 * 53;
                    b = j5f.f(j, b05Var);
                    i3 = b + i;
                    break;
                case 13:
                    i = i3 * 53;
                    b = j5f.f(j, b05Var);
                    i3 = b + i;
                    break;
                case 14:
                    i = i3 * 53;
                    b = py5.b(j5f.g(j, b05Var));
                    i3 = b + i;
                    break;
                case 15:
                    i = i3 * 53;
                    b = j5f.f(j, b05Var);
                    i3 = b + i;
                    break;
                case 16:
                    i = i3 * 53;
                    b = py5.b(j5f.g(j, b05Var));
                    i3 = b + i;
                    break;
                case 17:
                    Object h2 = j5f.h(j, b05Var);
                    if (h2 != null) {
                        i7 = h2.hashCode();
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
                case yv7.S /* 30 */:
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
                    b = j5f.h(j, b05Var).hashCode();
                    i3 = b + i;
                    break;
                case 50:
                    i = i3 * 53;
                    b = j5f.h(j, b05Var).hashCode();
                    i3 = b + i;
                    break;
                case yv7.n0 /* 51 */:
                    if (q(i5, i4, b05Var)) {
                        i = i3 * 53;
                        b = py5.b(Double.doubleToLongBits(((Double) j5f.h(j, b05Var)).doubleValue()));
                        i3 = b + i;
                        break;
                    } else {
                        break;
                    }
                case yv7.o0 /* 52 */:
                    if (q(i5, i4, b05Var)) {
                        i = i3 * 53;
                        b = Float.floatToIntBits(((Float) j5f.h(j, b05Var)).floatValue());
                        i3 = b + i;
                        break;
                    } else {
                        break;
                    }
                case yv7.p0 /* 53 */:
                    if (q(i5, i4, b05Var)) {
                        i = i3 * 53;
                        b = py5.b(z(j, b05Var));
                        i3 = b + i;
                        break;
                    } else {
                        break;
                    }
                case yv7.q0 /* 54 */:
                    if (q(i5, i4, b05Var)) {
                        i = i3 * 53;
                        b = py5.b(z(j, b05Var));
                        i3 = b + i;
                        break;
                    } else {
                        break;
                    }
                case yv7.r0 /* 55 */:
                    if (q(i5, i4, b05Var)) {
                        i = i3 * 53;
                        b = y(j, b05Var);
                        i3 = b + i;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (q(i5, i4, b05Var)) {
                        i = i3 * 53;
                        b = py5.b(z(j, b05Var));
                        i3 = b + i;
                        break;
                    } else {
                        break;
                    }
                case yv7.t0 /* 57 */:
                    if (q(i5, i4, b05Var)) {
                        i = i3 * 53;
                        b = y(j, b05Var);
                        i3 = b + i;
                        break;
                    } else {
                        break;
                    }
                case yv7.u0 /* 58 */:
                    if (q(i5, i4, b05Var)) {
                        i2 = i3 * 53;
                        boolean booleanValue = ((Boolean) j5f.h(j, b05Var)).booleanValue();
                        Charset charset2 = py5.a;
                        break;
                    } else {
                        break;
                    }
                case yv7.v0 /* 59 */:
                    if (q(i5, i4, b05Var)) {
                        i = i3 * 53;
                        b = ((String) j5f.h(j, b05Var)).hashCode();
                        i3 = b + i;
                        break;
                    } else {
                        break;
                    }
                case yv7.w0 /* 60 */:
                    if (q(i5, i4, b05Var)) {
                        i = i3 * 53;
                        b = j5f.h(j, b05Var).hashCode();
                        i3 = b + i;
                        break;
                    } else {
                        break;
                    }
                case yv7.x0 /* 61 */:
                    if (q(i5, i4, b05Var)) {
                        i = i3 * 53;
                        b = j5f.h(j, b05Var).hashCode();
                        i3 = b + i;
                        break;
                    } else {
                        break;
                    }
                case yv7.y0 /* 62 */:
                    if (q(i5, i4, b05Var)) {
                        i = i3 * 53;
                        b = y(j, b05Var);
                        i3 = b + i;
                        break;
                    } else {
                        break;
                    }
                case yv7.z0 /* 63 */:
                    if (q(i5, i4, b05Var)) {
                        i = i3 * 53;
                        b = y(j, b05Var);
                        i3 = b + i;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (q(i5, i4, b05Var)) {
                        i = i3 * 53;
                        b = y(j, b05Var);
                        i3 = b + i;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (q(i5, i4, b05Var)) {
                        i = i3 * 53;
                        b = py5.b(z(j, b05Var));
                        i3 = b + i;
                        break;
                    } else {
                        break;
                    }
                case yv7.C0 /* 66 */:
                    if (q(i5, i4, b05Var)) {
                        i = i3 * 53;
                        b = y(j, b05Var);
                        i3 = b + i;
                        break;
                    } else {
                        break;
                    }
                case yv7.D0 /* 67 */:
                    if (q(i5, i4, b05Var)) {
                        i = i3 * 53;
                        b = py5.b(z(j, b05Var));
                        i3 = b + i;
                        break;
                    } else {
                        break;
                    }
                case yv7.E0 /* 68 */:
                    if (q(i5, i4, b05Var)) {
                        i = i3 * 53;
                        b = j5f.h(j, b05Var).hashCode();
                        i3 = b + i;
                        break;
                    } else {
                        break;
                    }
            }
        }
        this.l.getClass();
        return b05Var.unknownFields.hashCode() + (i3 * 53);
    }

    @Override // j2a
    public final void g(Object obj, u6g u6gVar) {
        int i;
        int i2;
        int i3;
        zb7 zb7Var = this;
        u6gVar.getClass();
        rm2 rm2Var = (rm2) u6gVar.a;
        int[] iArr = zb7Var.a;
        int length = iArr.length;
        int i4 = 1048575;
        int i5 = 1048575;
        int i6 = 0;
        int i7 = 0;
        while (i6 < length) {
            int J = zb7Var.J(i6);
            int i8 = iArr[i6];
            int I = I(J);
            Unsafe unsafe = o;
            if (I <= 17) {
                int i9 = iArr[i6 + 2];
                i = 1;
                int i10 = i9 & i4;
                if (i10 != i5) {
                    i7 = i10 == i4 ? 0 : unsafe.getInt(obj, i10);
                    i5 = i10;
                }
                int i11 = 1 << (i9 >>> 20);
                i2 = J;
                i3 = i11;
            } else {
                i = 1;
                i2 = J;
                i3 = 0;
            }
            long j = i2 & i4;
            switch (I) {
                case 0:
                    if (!zb7Var.o(obj, i6, i5, i7, i3)) {
                        break;
                    } else {
                        rm2Var.s(i8, Double.doubleToRawLongBits(j5f.c.b(j, obj)));
                        continue;
                    }
                case 1:
                    if (zb7Var.o(obj, i6, i5, i7, i3)) {
                        rm2Var.q(i8, Float.floatToRawIntBits(j5f.c.c(j, obj)));
                        break;
                    }
                    break;
                case 2:
                    if (zb7Var.o(obj, i6, i5, i7, i3)) {
                        rm2Var.D(i8, unsafe.getLong(obj, j));
                        break;
                    }
                    break;
                case 3:
                    if (zb7Var.o(obj, i6, i5, i7, i3)) {
                        rm2Var.D(i8, unsafe.getLong(obj, j));
                        break;
                    }
                    break;
                case 4:
                    if (zb7Var.o(obj, i6, i5, i7, i3)) {
                        rm2Var.u(i8, unsafe.getInt(obj, j));
                        break;
                    }
                    break;
                case 5:
                    if (zb7Var.o(obj, i6, i5, i7, i3)) {
                        rm2Var.s(i8, unsafe.getLong(obj, j));
                        break;
                    }
                    break;
                case 6:
                    if (zb7Var.o(obj, i6, i5, i7, i3)) {
                        rm2Var.q(i8, unsafe.getInt(obj, j));
                        break;
                    }
                    break;
                case 7:
                    if (zb7Var.o(obj, i6, i5, i7, i3)) {
                        rm2Var.n(i8, j5f.c.a(j, obj));
                        break;
                    }
                    break;
                case 8:
                    if (zb7Var.o(obj, i6, i5, i7, i3)) {
                        Object object = unsafe.getObject(obj, j);
                        if (object instanceof String) {
                            rm2Var.y(i8, (String) object);
                            break;
                        } else {
                            rm2Var.o(i8, (g71) object);
                            break;
                        }
                    }
                    break;
                case 9:
                    if (zb7Var.o(obj, i6, i5, i7, i3)) {
                        rm2Var.x(i8, (p3) unsafe.getObject(obj, j), zb7Var.m(i6));
                        break;
                    } else {
                        continue;
                    }
                case 10:
                    if (zb7Var.o(obj, i6, i5, i7, i3)) {
                        rm2Var.o(i8, (g71) unsafe.getObject(obj, j));
                        break;
                    }
                    break;
                case 11:
                    if (zb7Var.o(obj, i6, i5, i7, i3)) {
                        rm2Var.B(i8, unsafe.getInt(obj, j));
                        break;
                    }
                    break;
                case 12:
                    if (zb7Var.o(obj, i6, i5, i7, i3)) {
                        rm2Var.u(i8, unsafe.getInt(obj, j));
                        break;
                    }
                    break;
                case 13:
                    if (zb7Var.o(obj, i6, i5, i7, i3)) {
                        rm2Var.q(i8, unsafe.getInt(obj, j));
                        break;
                    }
                    break;
                case 14:
                    if (zb7Var.o(obj, i6, i5, i7, i3)) {
                        rm2Var.s(i8, unsafe.getLong(obj, j));
                        break;
                    }
                    break;
                case 15:
                    if (zb7Var.o(obj, i6, i5, i7, i3)) {
                        int i12 = unsafe.getInt(obj, j);
                        rm2Var.B(i8, (i12 << 1) ^ (i12 >> 31));
                        break;
                    }
                    break;
                case 16:
                    if (zb7Var.o(obj, i6, i5, i7, i3)) {
                        long j2 = unsafe.getLong(obj, j);
                        rm2Var.D(i8, (j2 << 1) ^ (j2 >> 63));
                        break;
                    }
                    break;
                case 17:
                    if (zb7Var.o(obj, i6, i5, i7, i3)) {
                        u6gVar.i1(i8, unsafe.getObject(obj, j), zb7Var.m(i6));
                        break;
                    } else {
                        continue;
                    }
                case 18:
                    m2a.n(iArr[i6], (List) unsafe.getObject(obj, j), u6gVar, false);
                    continue;
                case 19:
                    m2a.r(iArr[i6], (List) unsafe.getObject(obj, j), u6gVar, false);
                    continue;
                case 20:
                    m2a.t(iArr[i6], (List) unsafe.getObject(obj, j), u6gVar, false);
                    continue;
                case 21:
                    m2a.z(iArr[i6], (List) unsafe.getObject(obj, j), u6gVar, false);
                    continue;
                case 22:
                    m2a.s(iArr[i6], (List) unsafe.getObject(obj, j), u6gVar, false);
                    continue;
                case 23:
                    m2a.q(iArr[i6], (List) unsafe.getObject(obj, j), u6gVar, false);
                    continue;
                case 24:
                    m2a.p(iArr[i6], (List) unsafe.getObject(obj, j), u6gVar, false);
                    continue;
                case 25:
                    m2a.m(iArr[i6], (List) unsafe.getObject(obj, j), u6gVar, false);
                    continue;
                case 26:
                    int i13 = iArr[i6];
                    List list = (List) unsafe.getObject(obj, j);
                    Class cls = m2a.a;
                    if (list != null) {
                        if (list.isEmpty()) {
                            break;
                        } else if (list instanceof g96) {
                            g96 g96Var = (g96) list;
                            for (int i14 = 0; i14 < list.size(); i14++) {
                                Object a = g96Var.a();
                                if (a instanceof String) {
                                    rm2Var.y(i13, (String) a);
                                } else {
                                    rm2Var.o(i13, (g71) a);
                                }
                            }
                            break;
                        } else {
                            for (int i15 = 0; i15 < list.size(); i15++) {
                                rm2Var.y(i13, (String) list.get(i15));
                            }
                            break;
                        }
                    } else {
                        continue;
                    }
                case 27:
                    int i16 = iArr[i6];
                    List list2 = (List) unsafe.getObject(obj, j);
                    j2a m = zb7Var.m(i6);
                    Class cls2 = m2a.a;
                    if (list2 != null) {
                        if (list2.isEmpty()) {
                            break;
                        } else {
                            for (int i17 = 0; i17 < list2.size(); i17++) {
                                rm2Var.x(i16, (p3) list2.get(i17), m);
                            }
                            break;
                        }
                    } else {
                        continue;
                    }
                case 28:
                    int i18 = iArr[i6];
                    List list3 = (List) unsafe.getObject(obj, j);
                    Class cls3 = m2a.a;
                    if (list3 != null) {
                        if (list3.isEmpty()) {
                            break;
                        } else {
                            for (int i19 = 0; i19 < list3.size(); i19++) {
                                rm2Var.o(i18, (g71) list3.get(i19));
                            }
                            break;
                        }
                    } else {
                        continue;
                    }
                case 29:
                    m2a.y(iArr[i6], (List) unsafe.getObject(obj, j), u6gVar, false);
                    continue;
                case yv7.S /* 30 */:
                    m2a.o(iArr[i6], (List) unsafe.getObject(obj, j), u6gVar, false);
                    continue;
                case 31:
                    m2a.u(iArr[i6], (List) unsafe.getObject(obj, j), u6gVar, false);
                    continue;
                case 32:
                    m2a.v(iArr[i6], (List) unsafe.getObject(obj, j), u6gVar, false);
                    continue;
                case 33:
                    m2a.w(iArr[i6], (List) unsafe.getObject(obj, j), u6gVar, false);
                    continue;
                case 34:
                    m2a.x(iArr[i6], (List) unsafe.getObject(obj, j), u6gVar, false);
                    continue;
                case 35:
                    m2a.n(iArr[i6], (List) unsafe.getObject(obj, j), u6gVar, i == true ? 1 : 0);
                    continue;
                case 36:
                    m2a.r(iArr[i6], (List) unsafe.getObject(obj, j), u6gVar, i == true ? 1 : 0);
                    continue;
                case 37:
                    m2a.t(iArr[i6], (List) unsafe.getObject(obj, j), u6gVar, i == true ? 1 : 0);
                    continue;
                case 38:
                    m2a.z(iArr[i6], (List) unsafe.getObject(obj, j), u6gVar, i == true ? 1 : 0);
                    continue;
                case 39:
                    m2a.s(iArr[i6], (List) unsafe.getObject(obj, j), u6gVar, i == true ? 1 : 0);
                    continue;
                case 40:
                    m2a.q(iArr[i6], (List) unsafe.getObject(obj, j), u6gVar, i == true ? 1 : 0);
                    continue;
                case 41:
                    m2a.p(iArr[i6], (List) unsafe.getObject(obj, j), u6gVar, i == true ? 1 : 0);
                    continue;
                case 42:
                    m2a.m(iArr[i6], (List) unsafe.getObject(obj, j), u6gVar, i == true ? 1 : 0);
                    continue;
                case 43:
                    m2a.y(iArr[i6], (List) unsafe.getObject(obj, j), u6gVar, i == true ? 1 : 0);
                    continue;
                case 44:
                    m2a.o(iArr[i6], (List) unsafe.getObject(obj, j), u6gVar, i == true ? 1 : 0);
                    continue;
                case 45:
                    m2a.u(iArr[i6], (List) unsafe.getObject(obj, j), u6gVar, i == true ? 1 : 0);
                    continue;
                case 46:
                    m2a.v(iArr[i6], (List) unsafe.getObject(obj, j), u6gVar, i == true ? 1 : 0);
                    continue;
                case 47:
                    m2a.w(iArr[i6], (List) unsafe.getObject(obj, j), u6gVar, i == true ? 1 : 0);
                    continue;
                case 48:
                    m2a.x(iArr[i6], (List) unsafe.getObject(obj, j), u6gVar, true);
                    continue;
                case 49:
                    int i20 = iArr[i6];
                    List list4 = (List) unsafe.getObject(obj, j);
                    j2a m2 = zb7Var.m(i6);
                    Class cls4 = m2a.a;
                    if (list4 != null) {
                        if (list4.isEmpty()) {
                            break;
                        } else {
                            for (int i21 = 0; i21 < list4.size(); i21++) {
                                u6gVar.i1(i20, list4.get(i21), m2);
                            }
                            break;
                        }
                    } else {
                        continue;
                    }
                case 50:
                    Object object2 = unsafe.getObject(obj, j);
                    if (object2 != null) {
                        Object obj2 = zb7Var.b[(i6 / 3) << 1];
                        zb7Var.m.getClass();
                        bl2 bl2Var = ((ar6) obj2).a;
                        for (Map.Entry entry : ((br6) object2).entrySet()) {
                            rm2Var.A(i8, 2);
                            rm2Var.C(ar6.a(bl2Var, entry.getKey(), entry.getValue()));
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            lf4.b(rm2Var, (p0g) bl2Var.b, i, key);
                            lf4.b(rm2Var, (r0g) bl2Var.c, 2, value);
                            i = 1;
                        }
                        break;
                    } else {
                        continue;
                    }
                case yv7.n0 /* 51 */:
                    if (zb7Var.q(i8, i6, obj)) {
                        rm2Var.s(i8, Double.doubleToRawLongBits(((Double) j5f.h(j, obj)).doubleValue()));
                        break;
                    } else {
                        continue;
                    }
                case yv7.o0 /* 52 */:
                    if (zb7Var.q(i8, i6, obj)) {
                        rm2Var.q(i8, Float.floatToRawIntBits(((Float) j5f.h(j, obj)).floatValue()));
                        break;
                    } else {
                        continue;
                    }
                case yv7.p0 /* 53 */:
                    if (zb7Var.q(i8, i6, obj)) {
                        rm2Var.D(i8, z(j, obj));
                        break;
                    } else {
                        continue;
                    }
                case yv7.q0 /* 54 */:
                    if (zb7Var.q(i8, i6, obj)) {
                        rm2Var.D(i8, z(j, obj));
                        break;
                    } else {
                        continue;
                    }
                case yv7.r0 /* 55 */:
                    if (zb7Var.q(i8, i6, obj)) {
                        rm2Var.u(i8, y(j, obj));
                        break;
                    } else {
                        continue;
                    }
                case 56:
                    if (zb7Var.q(i8, i6, obj)) {
                        rm2Var.s(i8, z(j, obj));
                        break;
                    } else {
                        continue;
                    }
                case yv7.t0 /* 57 */:
                    if (zb7Var.q(i8, i6, obj)) {
                        rm2Var.q(i8, y(j, obj));
                        break;
                    } else {
                        continue;
                    }
                case yv7.u0 /* 58 */:
                    if (zb7Var.q(i8, i6, obj)) {
                        rm2Var.n(i8, ((Boolean) j5f.h(j, obj)).booleanValue());
                        break;
                    } else {
                        continue;
                    }
                case yv7.v0 /* 59 */:
                    if (zb7Var.q(i8, i6, obj)) {
                        Object object3 = unsafe.getObject(obj, j);
                        if (object3 instanceof String) {
                            rm2Var.y(i8, (String) object3);
                            break;
                        } else {
                            rm2Var.o(i8, (g71) object3);
                            break;
                        }
                    } else {
                        continue;
                    }
                case yv7.w0 /* 60 */:
                    if (zb7Var.q(i8, i6, obj)) {
                        rm2Var.x(i8, (p3) unsafe.getObject(obj, j), zb7Var.m(i6));
                        break;
                    } else {
                        continue;
                    }
                case yv7.x0 /* 61 */:
                    if (zb7Var.q(i8, i6, obj)) {
                        rm2Var.o(i8, (g71) unsafe.getObject(obj, j));
                        break;
                    } else {
                        continue;
                    }
                case yv7.y0 /* 62 */:
                    if (zb7Var.q(i8, i6, obj)) {
                        rm2Var.B(i8, y(j, obj));
                        break;
                    } else {
                        continue;
                    }
                case yv7.z0 /* 63 */:
                    if (zb7Var.q(i8, i6, obj)) {
                        rm2Var.u(i8, y(j, obj));
                        break;
                    } else {
                        continue;
                    }
                case 64:
                    if (zb7Var.q(i8, i6, obj)) {
                        rm2Var.q(i8, y(j, obj));
                        break;
                    } else {
                        continue;
                    }
                case 65:
                    if (zb7Var.q(i8, i6, obj)) {
                        rm2Var.s(i8, z(j, obj));
                        break;
                    } else {
                        continue;
                    }
                case yv7.C0 /* 66 */:
                    if (zb7Var.q(i8, i6, obj)) {
                        int y = y(j, obj);
                        rm2Var.B(i8, (y << 1) ^ (y >> 31));
                        break;
                    } else {
                        continue;
                    }
                case yv7.D0 /* 67 */:
                    if (zb7Var.q(i8, i6, obj)) {
                        long z = z(j, obj);
                        rm2Var.D(i8, (z << (i == true ? 1L : 0L)) ^ (z >> 63));
                        break;
                    } else {
                        continue;
                    }
                case yv7.E0 /* 68 */:
                    if (zb7Var.q(i8, i6, obj)) {
                        u6gVar.i1(i8, unsafe.getObject(obj, j), zb7Var.m(i6));
                        break;
                    } else {
                        continue;
                    }
            }
            zb7Var = this;
            i6 += 3;
            i4 = 1048575;
        }
        zb7Var.l.getClass();
        ((b05) obj).unknownFields.d(u6gVar);
    }

    @Override // j2a
    public final int h(b05 b05Var) {
        int i;
        int g;
        int g2;
        int g3;
        int i2;
        int g4;
        int i3;
        int g5;
        int g6;
        int f;
        int g7;
        int a;
        int g8;
        int a2;
        int c;
        int g9;
        int size;
        int i4;
        int g10;
        int g11;
        int size2;
        int g12;
        int i5;
        int g13;
        int g14;
        int i6;
        int g15;
        int i7;
        int f2;
        zb7 zb7Var = this;
        b05 b05Var2 = b05Var;
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        int i11 = 1048575;
        while (true) {
            int[] iArr = zb7Var.a;
            if (i8 >= iArr.length) {
                zb7Var.l.getClass();
                return b05Var2.unknownFields.b() + i10;
            }
            int J = zb7Var.J(i8);
            int I = I(J);
            int i12 = iArr[i8];
            int i13 = iArr[i8 + 2];
            int i14 = i13 & 1048575;
            Unsafe unsafe = o;
            if (I <= 17) {
                if (i14 != i11) {
                    i9 = i14 == 1048575 ? 0 : unsafe.getInt(b05Var2, i14);
                    i11 = i14;
                }
                i = 1 << (i13 >>> 20);
            } else {
                i = 0;
            }
            long j = J & 1048575;
            if (I >= mf4.b.a) {
                byte b = mf4.c.a;
            }
            switch (I) {
                case 0:
                    if (zb7Var.o(b05Var2, i8, i11, i9, i)) {
                        g = rm2.g(i12);
                        c = g + 8;
                        i10 += c;
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (zb7Var.o(b05Var2, i8, i11, i9, i)) {
                        g2 = rm2.g(i12);
                        g6 = g2 + 4;
                        i10 += g6;
                    }
                    zb7Var = this;
                    b05Var2 = b05Var;
                    break;
                case 2:
                    if (zb7Var.o(b05Var2, i8, i11, i9, i)) {
                        long j2 = unsafe.getLong(b05Var2, j);
                        g3 = rm2.g(i12);
                        i2 = rm2.i(j2);
                        i10 += i2 + g3;
                    }
                    zb7Var = this;
                    break;
                case 3:
                    if (zb7Var.o(b05Var2, i8, i11, i9, i)) {
                        long j3 = unsafe.getLong(b05Var2, j);
                        g3 = rm2.g(i12);
                        i2 = rm2.i(j3);
                        i10 += i2 + g3;
                    }
                    zb7Var = this;
                    break;
                case 4:
                    if (zb7Var.o(b05Var2, i8, i11, i9, i)) {
                        int i15 = unsafe.getInt(b05Var2, j);
                        g4 = rm2.g(i12);
                        i3 = rm2.i(i15);
                        i10 += i3 + g4;
                    }
                    zb7Var = this;
                    break;
                case 5:
                    if (zb7Var.o(b05Var2, i8, i11, i9, i)) {
                        g5 = rm2.g(i12);
                        g6 = g5 + 8;
                        i10 += g6;
                    }
                    zb7Var = this;
                    b05Var2 = b05Var;
                    break;
                case 6:
                    if (zb7Var.o(b05Var2, i8, i11, i9, i)) {
                        g2 = rm2.g(i12);
                        g6 = g2 + 4;
                        i10 += g6;
                    }
                    zb7Var = this;
                    b05Var2 = b05Var;
                    break;
                case 7:
                    if (zb7Var.o(b05Var2, i8, i11, i9, i)) {
                        g6 = rm2.g(i12) + 1;
                        i10 += g6;
                    }
                    zb7Var = this;
                    b05Var2 = b05Var;
                    break;
                case 8:
                    if (zb7Var.o(b05Var2, i8, i11, i9, i)) {
                        Object object = unsafe.getObject(b05Var2, j);
                        if (object instanceof g71) {
                            int g16 = rm2.g(i12);
                            int size3 = ((g71) object).size();
                            f = ss6.f(size3, size3, g16, i10);
                        } else {
                            f = rm2.f((String) object) + rm2.g(i12) + i10;
                        }
                        i10 = f;
                    }
                    zb7Var = this;
                    break;
                case 9:
                    if (zb7Var.o(b05Var2, i8, i11, i9, i)) {
                        Object object2 = unsafe.getObject(b05Var2, j);
                        j2a m = zb7Var.m(i8);
                        Class cls = m2a.a;
                        g7 = rm2.g(i12);
                        a = ((p3) object2).a(m);
                        i10 = ss6.f(a, a, g7, i10);
                        break;
                    } else {
                        break;
                    }
                case 10:
                    if (zb7Var.o(b05Var2, i8, i11, i9, i)) {
                        g71 g71Var = (g71) unsafe.getObject(b05Var2, j);
                        int g17 = rm2.g(i12);
                        int size4 = g71Var.size();
                        i10 = ss6.f(size4, size4, g17, i10);
                    }
                    zb7Var = this;
                    break;
                case 11:
                    if (zb7Var.o(b05Var2, i8, i11, i9, i)) {
                        int i16 = unsafe.getInt(b05Var2, j);
                        g4 = rm2.g(i12);
                        i3 = rm2.h(i16);
                        i10 += i3 + g4;
                    }
                    zb7Var = this;
                    break;
                case 12:
                    if (zb7Var.o(b05Var2, i8, i11, i9, i)) {
                        int i17 = unsafe.getInt(b05Var2, j);
                        g4 = rm2.g(i12);
                        i3 = rm2.i(i17);
                        i10 += i3 + g4;
                    }
                    zb7Var = this;
                    break;
                case 13:
                    if (zb7Var.o(b05Var2, i8, i11, i9, i)) {
                        g2 = rm2.g(i12);
                        g6 = g2 + 4;
                        i10 += g6;
                    }
                    zb7Var = this;
                    b05Var2 = b05Var;
                    break;
                case 14:
                    if (zb7Var.o(b05Var2, i8, i11, i9, i)) {
                        g5 = rm2.g(i12);
                        g6 = g5 + 8;
                        i10 += g6;
                    }
                    zb7Var = this;
                    b05Var2 = b05Var;
                    break;
                case 15:
                    if (zb7Var.o(b05Var2, i8, i11, i9, i)) {
                        int i18 = unsafe.getInt(b05Var2, j);
                        g4 = rm2.g(i12);
                        i3 = rm2.h((i18 << 1) ^ (i18 >> 31));
                        i10 += i3 + g4;
                    }
                    zb7Var = this;
                    break;
                case 16:
                    if (zb7Var.o(b05Var2, i8, i11, i9, i)) {
                        long j4 = unsafe.getLong(b05Var2, j);
                        g3 = rm2.g(i12);
                        i2 = rm2.i((j4 << 1) ^ (j4 >> 63));
                        i10 += i2 + g3;
                    }
                    zb7Var = this;
                    break;
                case 17:
                    if (zb7Var.o(b05Var2, i8, i11, i9, i)) {
                        p3 p3Var = (p3) unsafe.getObject(b05Var2, j);
                        j2a m2 = zb7Var.m(i8);
                        g8 = rm2.g(i12) << 1;
                        a2 = p3Var.a(m2);
                        c = a2 + g8;
                        i10 += c;
                        break;
                    } else {
                        break;
                    }
                case 18:
                    c = m2a.c(i12, (List) unsafe.getObject(b05Var2, j));
                    i10 += c;
                    break;
                case 19:
                    c = m2a.b(i12, (List) unsafe.getObject(b05Var2, j));
                    i10 += c;
                    break;
                case 20:
                    List list = (List) unsafe.getObject(b05Var2, j);
                    Class cls2 = m2a.a;
                    if (list.size() != 0) {
                        g9 = (rm2.g(i12) * list.size()) + m2a.e(list);
                        i10 += g9;
                        break;
                    }
                    g9 = 0;
                    i10 += g9;
                case 21:
                    List list2 = (List) unsafe.getObject(b05Var2, j);
                    Class cls3 = m2a.a;
                    size = list2.size();
                    if (size != 0) {
                        i4 = m2a.i(list2);
                        g10 = rm2.g(i12);
                        g9 = (g10 * size) + i4;
                        i10 += g9;
                        break;
                    }
                    g9 = 0;
                    i10 += g9;
                case 22:
                    List list3 = (List) unsafe.getObject(b05Var2, j);
                    Class cls4 = m2a.a;
                    size = list3.size();
                    if (size != 0) {
                        i4 = m2a.d(list3);
                        g10 = rm2.g(i12);
                        g9 = (g10 * size) + i4;
                        i10 += g9;
                        break;
                    }
                    g9 = 0;
                    i10 += g9;
                case 23:
                    c = m2a.c(i12, (List) unsafe.getObject(b05Var2, j));
                    i10 += c;
                    break;
                case 24:
                    c = m2a.b(i12, (List) unsafe.getObject(b05Var2, j));
                    i10 += c;
                    break;
                case 25:
                    List list4 = (List) unsafe.getObject(b05Var2, j);
                    Class cls5 = m2a.a;
                    int size5 = list4.size();
                    i10 += size5 == 0 ? 0 : (rm2.g(i12) + 1) * size5;
                    break;
                case 26:
                    List list5 = (List) unsafe.getObject(b05Var2, j);
                    Class cls6 = m2a.a;
                    int size6 = list5.size();
                    if (size6 != 0) {
                        g9 = rm2.g(i12) * size6;
                        if (list5 instanceof g96) {
                            g96 g96Var = (g96) list5;
                            for (int i19 = 0; i19 < size6; i19++) {
                                Object a3 = g96Var.a();
                                if (a3 instanceof g71) {
                                    int size7 = ((g71) a3).size();
                                    g9 = rm2.h(size7) + size7 + g9;
                                } else {
                                    g9 = rm2.f((String) a3) + g9;
                                }
                            }
                        } else {
                            for (int i20 = 0; i20 < size6; i20++) {
                                Object obj = list5.get(i20);
                                if (obj instanceof g71) {
                                    int size8 = ((g71) obj).size();
                                    g9 = rm2.h(size8) + size8 + g9;
                                } else {
                                    g9 = rm2.f((String) obj) + g9;
                                }
                            }
                        }
                        i10 += g9;
                        break;
                    }
                    g9 = 0;
                    i10 += g9;
                case 27:
                    List list6 = (List) unsafe.getObject(b05Var2, j);
                    j2a m3 = zb7Var.m(i8);
                    Class cls7 = m2a.a;
                    int size9 = list6.size();
                    if (size9 == 0) {
                        g11 = 0;
                    } else {
                        g11 = rm2.g(i12) * size9;
                        for (int i21 = 0; i21 < size9; i21++) {
                            int a4 = ((p3) list6.get(i21)).a(m3);
                            g11 += rm2.h(a4) + a4;
                        }
                    }
                    i10 += g11;
                    break;
                case 28:
                    List list7 = (List) unsafe.getObject(b05Var2, j);
                    Class cls8 = m2a.a;
                    int size10 = list7.size();
                    if (size10 != 0) {
                        g9 = rm2.g(i12) * size10;
                        for (int i22 = 0; i22 < list7.size(); i22++) {
                            int size11 = ((g71) list7.get(i22)).size();
                            g9 += rm2.h(size11) + size11;
                        }
                        i10 += g9;
                        break;
                    }
                    g9 = 0;
                    i10 += g9;
                case 29:
                    List list8 = (List) unsafe.getObject(b05Var2, j);
                    Class cls9 = m2a.a;
                    size = list8.size();
                    if (size != 0) {
                        i4 = m2a.h(list8);
                        g10 = rm2.g(i12);
                        g9 = (g10 * size) + i4;
                        i10 += g9;
                        break;
                    }
                    g9 = 0;
                    i10 += g9;
                case yv7.S /* 30 */:
                    List list9 = (List) unsafe.getObject(b05Var2, j);
                    Class cls10 = m2a.a;
                    size = list9.size();
                    if (size != 0) {
                        i4 = m2a.a(list9);
                        g10 = rm2.g(i12);
                        g9 = (g10 * size) + i4;
                        i10 += g9;
                        break;
                    }
                    g9 = 0;
                    i10 += g9;
                case 31:
                    c = m2a.b(i12, (List) unsafe.getObject(b05Var2, j));
                    i10 += c;
                    break;
                case 32:
                    c = m2a.c(i12, (List) unsafe.getObject(b05Var2, j));
                    i10 += c;
                    break;
                case 33:
                    List list10 = (List) unsafe.getObject(b05Var2, j);
                    Class cls11 = m2a.a;
                    size = list10.size();
                    if (size != 0) {
                        i4 = m2a.f(list10);
                        g10 = rm2.g(i12);
                        g9 = (g10 * size) + i4;
                        i10 += g9;
                        break;
                    }
                    g9 = 0;
                    i10 += g9;
                case 34:
                    List list11 = (List) unsafe.getObject(b05Var2, j);
                    Class cls12 = m2a.a;
                    size = list11.size();
                    if (size != 0) {
                        i4 = m2a.g(list11);
                        g10 = rm2.g(i12);
                        g9 = (g10 * size) + i4;
                        i10 += g9;
                        break;
                    }
                    g9 = 0;
                    i10 += g9;
                case 35:
                    List list12 = (List) unsafe.getObject(b05Var2, j);
                    Class cls13 = m2a.a;
                    size2 = list12.size() << 3;
                    if (size2 > 0) {
                        g12 = rm2.g(i12);
                        i10 = ss6.f(size2, g12, size2, i10);
                        break;
                    } else {
                        break;
                    }
                case 36:
                    List list13 = (List) unsafe.getObject(b05Var2, j);
                    Class cls14 = m2a.a;
                    size2 = list13.size() << 2;
                    if (size2 > 0) {
                        g12 = rm2.g(i12);
                        i10 = ss6.f(size2, g12, size2, i10);
                        break;
                    } else {
                        break;
                    }
                case 37:
                    size2 = m2a.e((List) unsafe.getObject(b05Var2, j));
                    if (size2 > 0) {
                        g12 = rm2.g(i12);
                        i10 = ss6.f(size2, g12, size2, i10);
                        break;
                    } else {
                        break;
                    }
                case 38:
                    size2 = m2a.i((List) unsafe.getObject(b05Var2, j));
                    if (size2 > 0) {
                        g12 = rm2.g(i12);
                        i10 = ss6.f(size2, g12, size2, i10);
                        break;
                    } else {
                        break;
                    }
                case 39:
                    size2 = m2a.d((List) unsafe.getObject(b05Var2, j));
                    if (size2 > 0) {
                        g12 = rm2.g(i12);
                        i10 = ss6.f(size2, g12, size2, i10);
                        break;
                    } else {
                        break;
                    }
                case 40:
                    List list14 = (List) unsafe.getObject(b05Var2, j);
                    Class cls15 = m2a.a;
                    size2 = list14.size() << 3;
                    if (size2 > 0) {
                        g12 = rm2.g(i12);
                        i10 = ss6.f(size2, g12, size2, i10);
                        break;
                    } else {
                        break;
                    }
                case 41:
                    List list15 = (List) unsafe.getObject(b05Var2, j);
                    Class cls16 = m2a.a;
                    size2 = list15.size() << 2;
                    if (size2 > 0) {
                        g12 = rm2.g(i12);
                        i10 = ss6.f(size2, g12, size2, i10);
                        break;
                    } else {
                        break;
                    }
                case 42:
                    List list16 = (List) unsafe.getObject(b05Var2, j);
                    Class cls17 = m2a.a;
                    size2 = list16.size();
                    if (size2 > 0) {
                        g12 = rm2.g(i12);
                        i10 = ss6.f(size2, g12, size2, i10);
                        break;
                    } else {
                        break;
                    }
                case 43:
                    size2 = m2a.h((List) unsafe.getObject(b05Var2, j));
                    if (size2 > 0) {
                        g12 = rm2.g(i12);
                        i10 = ss6.f(size2, g12, size2, i10);
                        break;
                    } else {
                        break;
                    }
                case 44:
                    size2 = m2a.a((List) unsafe.getObject(b05Var2, j));
                    if (size2 > 0) {
                        g12 = rm2.g(i12);
                        i10 = ss6.f(size2, g12, size2, i10);
                        break;
                    } else {
                        break;
                    }
                case 45:
                    List list17 = (List) unsafe.getObject(b05Var2, j);
                    Class cls18 = m2a.a;
                    size2 = list17.size() << 2;
                    if (size2 > 0) {
                        g12 = rm2.g(i12);
                        i10 = ss6.f(size2, g12, size2, i10);
                        break;
                    } else {
                        break;
                    }
                case 46:
                    List list18 = (List) unsafe.getObject(b05Var2, j);
                    Class cls19 = m2a.a;
                    size2 = list18.size() << 3;
                    if (size2 > 0) {
                        g12 = rm2.g(i12);
                        i10 = ss6.f(size2, g12, size2, i10);
                        break;
                    } else {
                        break;
                    }
                case 47:
                    size2 = m2a.f((List) unsafe.getObject(b05Var2, j));
                    if (size2 > 0) {
                        g12 = rm2.g(i12);
                        i10 = ss6.f(size2, g12, size2, i10);
                        break;
                    } else {
                        break;
                    }
                case 48:
                    size2 = m2a.g((List) unsafe.getObject(b05Var2, j));
                    if (size2 > 0) {
                        g12 = rm2.g(i12);
                        i10 = ss6.f(size2, g12, size2, i10);
                        break;
                    } else {
                        break;
                    }
                case 49:
                    List list19 = (List) unsafe.getObject(b05Var2, j);
                    j2a m4 = zb7Var.m(i8);
                    Class cls20 = m2a.a;
                    int size12 = list19.size();
                    if (size12 == 0) {
                        i5 = 0;
                    } else {
                        i5 = 0;
                        for (int i23 = 0; i23 < size12; i23++) {
                            i5 += ((p3) list19.get(i23)).a(m4) + (rm2.g(i12) << 1);
                        }
                    }
                    i10 += i5;
                    break;
                case 50:
                    Object object3 = unsafe.getObject(b05Var2, j);
                    Object obj2 = zb7Var.b[(i8 / 3) << 1];
                    zb7Var.m.getClass();
                    br6 br6Var = (br6) object3;
                    ar6 ar6Var = (ar6) obj2;
                    if (!br6Var.isEmpty()) {
                        g9 = 0;
                        for (Map.Entry entry : br6Var.entrySet()) {
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            ar6Var.getClass();
                            int g18 = rm2.g(i12);
                            int a5 = ar6.a(ar6Var.a, key, value);
                            g9 = ss6.f(a5, a5, g18, g9);
                        }
                        i10 += g9;
                        break;
                    }
                    g9 = 0;
                    i10 += g9;
                case yv7.n0 /* 51 */:
                    if (zb7Var.q(i12, i8, b05Var2)) {
                        g = rm2.g(i12);
                        c = g + 8;
                        i10 += c;
                        break;
                    } else {
                        break;
                    }
                case yv7.o0 /* 52 */:
                    if (zb7Var.q(i12, i8, b05Var2)) {
                        g13 = rm2.g(i12);
                        c = g13 + 4;
                        i10 += c;
                        break;
                    } else {
                        break;
                    }
                case yv7.p0 /* 53 */:
                    if (zb7Var.q(i12, i8, b05Var2)) {
                        long z = z(j, b05Var2);
                        g14 = rm2.g(i12);
                        i6 = rm2.i(z);
                        i10 += i6 + g14;
                        break;
                    } else {
                        break;
                    }
                case yv7.q0 /* 54 */:
                    if (zb7Var.q(i12, i8, b05Var2)) {
                        long z2 = z(j, b05Var2);
                        g14 = rm2.g(i12);
                        i6 = rm2.i(z2);
                        i10 += i6 + g14;
                        break;
                    } else {
                        break;
                    }
                case yv7.r0 /* 55 */:
                    if (zb7Var.q(i12, i8, b05Var2)) {
                        int y = y(j, b05Var2);
                        g15 = rm2.g(i12);
                        i7 = rm2.i(y);
                        c = i7 + g15;
                        i10 += c;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (zb7Var.q(i12, i8, b05Var2)) {
                        g = rm2.g(i12);
                        c = g + 8;
                        i10 += c;
                        break;
                    } else {
                        break;
                    }
                case yv7.t0 /* 57 */:
                    if (zb7Var.q(i12, i8, b05Var2)) {
                        g13 = rm2.g(i12);
                        c = g13 + 4;
                        i10 += c;
                        break;
                    } else {
                        break;
                    }
                case yv7.u0 /* 58 */:
                    if (zb7Var.q(i12, i8, b05Var2)) {
                        c = rm2.g(i12) + 1;
                        i10 += c;
                        break;
                    } else {
                        break;
                    }
                case yv7.v0 /* 59 */:
                    if (zb7Var.q(i12, i8, b05Var2)) {
                        Object object4 = unsafe.getObject(b05Var2, j);
                        if (object4 instanceof g71) {
                            int g19 = rm2.g(i12);
                            int size13 = ((g71) object4).size();
                            f2 = ss6.f(size13, size13, g19, i10);
                        } else {
                            f2 = rm2.f((String) object4) + rm2.g(i12) + i10;
                        }
                        i10 = f2;
                        break;
                    } else {
                        break;
                    }
                case yv7.w0 /* 60 */:
                    if (zb7Var.q(i12, i8, b05Var2)) {
                        Object object5 = unsafe.getObject(b05Var2, j);
                        j2a m5 = zb7Var.m(i8);
                        Class cls21 = m2a.a;
                        g7 = rm2.g(i12);
                        a = ((p3) object5).a(m5);
                        i10 = ss6.f(a, a, g7, i10);
                        break;
                    } else {
                        break;
                    }
                case yv7.x0 /* 61 */:
                    if (zb7Var.q(i12, i8, b05Var2)) {
                        g71 g71Var2 = (g71) unsafe.getObject(b05Var2, j);
                        int g20 = rm2.g(i12);
                        int size14 = g71Var2.size();
                        i10 = ss6.f(size14, size14, g20, i10);
                        break;
                    } else {
                        break;
                    }
                case yv7.y0 /* 62 */:
                    if (zb7Var.q(i12, i8, b05Var2)) {
                        int y2 = y(j, b05Var2);
                        g15 = rm2.g(i12);
                        i7 = rm2.h(y2);
                        c = i7 + g15;
                        i10 += c;
                        break;
                    } else {
                        break;
                    }
                case yv7.z0 /* 63 */:
                    if (zb7Var.q(i12, i8, b05Var2)) {
                        int y3 = y(j, b05Var2);
                        g15 = rm2.g(i12);
                        i7 = rm2.i(y3);
                        c = i7 + g15;
                        i10 += c;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (zb7Var.q(i12, i8, b05Var2)) {
                        g13 = rm2.g(i12);
                        c = g13 + 4;
                        i10 += c;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (zb7Var.q(i12, i8, b05Var2)) {
                        g = rm2.g(i12);
                        c = g + 8;
                        i10 += c;
                        break;
                    } else {
                        break;
                    }
                case yv7.C0 /* 66 */:
                    if (zb7Var.q(i12, i8, b05Var2)) {
                        int y4 = y(j, b05Var2);
                        g15 = rm2.g(i12);
                        i7 = rm2.h((y4 << 1) ^ (y4 >> 31));
                        c = i7 + g15;
                        i10 += c;
                        break;
                    } else {
                        break;
                    }
                case yv7.D0 /* 67 */:
                    if (zb7Var.q(i12, i8, b05Var2)) {
                        long z3 = z(j, b05Var2);
                        g14 = rm2.g(i12);
                        i6 = rm2.i((z3 << 1) ^ (z3 >> 63));
                        i10 += i6 + g14;
                        break;
                    } else {
                        break;
                    }
                case yv7.E0 /* 68 */:
                    if (zb7Var.q(i12, i8, b05Var2)) {
                        p3 p3Var2 = (p3) unsafe.getObject(b05Var2, j);
                        j2a m6 = zb7Var.m(i8);
                        g8 = rm2.g(i12) << 1;
                        a2 = p3Var2.a(m6);
                        c = a2 + g8;
                        i10 += c;
                        break;
                    } else {
                        break;
                    }
            }
            i8 += 3;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x082c A[Catch: all -> 0x0852, TryCatch #8 {all -> 0x0852, blocks: (B:57:0x0827, B:59:0x082c, B:60:0x0831, B:124:0x04f9, B:127:0x04fe, B:128:0x0516, B:129:0x052e, B:130:0x0546, B:131:0x055e, B:132:0x0576, B:133:0x058e, B:134:0x05a6, B:135:0x05be, B:136:0x05e6, B:137:0x0606, B:138:0x0626, B:139:0x0647, B:140:0x0668, B:141:0x068b, B:142:0x06ab, B:143:0x06c4, B:144:0x06ec, B:145:0x06fd, B:146:0x071f, B:147:0x0740, B:148:0x0761, B:149:0x0781, B:150:0x07a1, B:151:0x07c1, B:152:0x07e4, B:160:0x0806), top: B:56:0x0827 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0837 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x085a A[LOOP:3: B:73:0x0858->B:74:0x085a, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0864  */
    @Override // j2a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(Object obj, bh0 bh0Var, mb4 mb4Var) {
        zb7 zb7Var;
        int[] iArr;
        int i;
        int i2;
        bh0 bh0Var2;
        mb4 mb4Var2;
        int I;
        Unsafe unsafe;
        ce6 ce6Var;
        zb7 zb7Var2 = this;
        Object obj2 = obj;
        bh0 bh0Var3 = bh0Var;
        mb4 mb4Var3 = mb4Var;
        mb4Var3.getClass();
        if (!p(obj2)) {
            ji6.j(obj2, "Mutating immutable message: ");
            return;
        }
        w4f w4fVar = zb7Var2.l;
        int[] iArr2 = zb7Var2.g;
        int i3 = zb7Var2.i;
        int i4 = zb7Var2.h;
        v4f v4fVar = null;
        while (true) {
            try {
                int c = bh0Var3.c();
                int A = zb7Var2.A(c);
                if (A >= 0) {
                    int J = zb7Var2.J(A);
                    try {
                        try {
                            I = I(J);
                            unsafe = o;
                            ce6Var = zb7Var2.k;
                        } catch (cz5 unused) {
                            zb7Var = zb7Var2;
                            iArr = iArr2;
                            i2 = i3;
                        }
                        switch (I) {
                            case 0:
                                iArr = iArr2;
                                i2 = i3;
                                zb7Var = zb7Var2;
                                bh0Var2 = bh0Var3;
                                mb4Var2 = mb4Var3;
                                long x = x(J);
                                bh0Var2.B(1);
                                try {
                                    try {
                                        j5f.c.f(obj, x, ((pm2) bh0Var2.d).h());
                                        obj2 = obj;
                                        zb7Var.G(A, obj2);
                                    } catch (cz5 unused2) {
                                        obj2 = obj;
                                        try {
                                            w4fVar.getClass();
                                            if (v4fVar == null) {
                                            }
                                            if (!w4f.b(0, bh0Var2, v4fVar)) {
                                            }
                                            bh0Var3 = bh0Var2;
                                            mb4Var3 = mb4Var2;
                                            iArr2 = iArr;
                                            i3 = i2;
                                            zb7Var2 = zb7Var;
                                        } catch (Throwable th) {
                                            th = th;
                                            i = i2;
                                            while (i4 < i) {
                                            }
                                            if (v4fVar != null) {
                                            }
                                            throw th;
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        obj2 = obj;
                                        i = i2;
                                        while (i4 < i) {
                                        }
                                        if (v4fVar != null) {
                                        }
                                        throw th;
                                    }
                                } catch (cz5 unused3) {
                                    obj2 = obj;
                                } catch (Throwable th3) {
                                    th = th3;
                                    obj2 = obj;
                                }
                                bh0Var3 = bh0Var2;
                                mb4Var3 = mb4Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                zb7Var2 = zb7Var;
                                break;
                            case 1:
                                iArr = iArr2;
                                i2 = i3;
                                zb7Var = zb7Var2;
                                bh0Var2 = bh0Var3;
                                mb4Var2 = mb4Var3;
                                long x2 = x(J);
                                bh0Var2.B(5);
                                j5f.c.g(obj2, x2, ((pm2) bh0Var2.d).l());
                                zb7Var.G(A, obj2);
                                bh0Var3 = bh0Var2;
                                mb4Var3 = mb4Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                zb7Var2 = zb7Var;
                            case 2:
                                iArr = iArr2;
                                i2 = i3;
                                zb7Var = zb7Var2;
                                bh0Var2 = bh0Var3;
                                mb4Var2 = mb4Var3;
                                long x3 = x(J);
                                bh0Var2.B(0);
                                j5f.n(obj2, x3, ((pm2) bh0Var2.d).n());
                                zb7Var.G(A, obj2);
                                bh0Var3 = bh0Var2;
                                mb4Var3 = mb4Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                zb7Var2 = zb7Var;
                            case 3:
                                iArr = iArr2;
                                i2 = i3;
                                zb7Var = zb7Var2;
                                bh0Var2 = bh0Var3;
                                mb4Var2 = mb4Var3;
                                long x4 = x(J);
                                bh0Var2.B(0);
                                j5f.n(obj2, x4, ((pm2) bh0Var2.d).w());
                                zb7Var.G(A, obj2);
                                bh0Var3 = bh0Var2;
                                mb4Var3 = mb4Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                zb7Var2 = zb7Var;
                            case 4:
                                iArr = iArr2;
                                i2 = i3;
                                zb7Var = zb7Var2;
                                bh0Var2 = bh0Var3;
                                mb4Var2 = mb4Var3;
                                long x5 = x(J);
                                bh0Var2.B(0);
                                j5f.m(x5, obj2, ((pm2) bh0Var2.d).m());
                                zb7Var.G(A, obj2);
                                bh0Var3 = bh0Var2;
                                mb4Var3 = mb4Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                zb7Var2 = zb7Var;
                            case 5:
                                iArr = iArr2;
                                i2 = i3;
                                zb7Var = zb7Var2;
                                bh0Var2 = bh0Var3;
                                mb4Var2 = mb4Var3;
                                long x6 = x(J);
                                bh0Var2.B(1);
                                j5f.n(obj2, x6, ((pm2) bh0Var2.d).k());
                                zb7Var.G(A, obj2);
                                bh0Var3 = bh0Var2;
                                mb4Var3 = mb4Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                zb7Var2 = zb7Var;
                            case 6:
                                iArr = iArr2;
                                i2 = i3;
                                zb7Var = zb7Var2;
                                bh0Var2 = bh0Var3;
                                mb4Var2 = mb4Var3;
                                long x7 = x(J);
                                bh0Var2.B(5);
                                j5f.m(x7, obj2, ((pm2) bh0Var2.d).j());
                                zb7Var.G(A, obj2);
                                bh0Var3 = bh0Var2;
                                mb4Var3 = mb4Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                zb7Var2 = zb7Var;
                            case 7:
                                iArr = iArr2;
                                i2 = i3;
                                zb7Var = zb7Var2;
                                bh0Var2 = bh0Var3;
                                mb4Var2 = mb4Var3;
                                long x8 = x(J);
                                bh0Var2.B(0);
                                j5f.c.d(obj2, x8, ((pm2) bh0Var2.d).f());
                                zb7Var.G(A, obj2);
                                bh0Var3 = bh0Var2;
                                mb4Var3 = mb4Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                zb7Var2 = zb7Var;
                            case 8:
                                iArr = iArr2;
                                i2 = i3;
                                zb7Var = zb7Var2;
                                bh0Var2 = bh0Var3;
                                mb4Var2 = mb4Var3;
                                zb7Var.D(J, bh0Var2, obj2);
                                zb7Var.G(A, obj2);
                                bh0Var3 = bh0Var2;
                                mb4Var3 = mb4Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                zb7Var2 = zb7Var;
                            case 9:
                                zb7Var = zb7Var2;
                                iArr = iArr2;
                                i2 = i3;
                                bh0Var2 = bh0Var3;
                                mb4Var2 = mb4Var3;
                                p3 p3Var = (p3) zb7Var.u(A, obj2);
                                j2a m = zb7Var.m(A);
                                bh0Var2.B(2);
                                bh0Var2.f(p3Var, m, mb4Var2);
                                unsafe.putObject(obj2, zb7Var.J(A) & 1048575, p3Var);
                                zb7Var.G(A, obj2);
                                bh0Var3 = bh0Var2;
                                mb4Var3 = mb4Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                zb7Var2 = zb7Var;
                            case 10:
                                iArr = iArr2;
                                i2 = i3;
                                zb7Var = zb7Var2;
                                bh0Var2 = bh0Var3;
                                mb4Var2 = mb4Var3;
                                j5f.o(x(J), obj2, bh0Var2.h());
                                zb7Var.G(A, obj2);
                                bh0Var3 = bh0Var2;
                                mb4Var3 = mb4Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                zb7Var2 = zb7Var;
                            case 11:
                                iArr = iArr2;
                                i2 = i3;
                                zb7Var = zb7Var2;
                                bh0Var2 = bh0Var3;
                                mb4Var2 = mb4Var3;
                                long x9 = x(J);
                                bh0Var2.B(0);
                                j5f.m(x9, obj2, ((pm2) bh0Var2.d).v());
                                zb7Var.G(A, obj2);
                                bh0Var3 = bh0Var2;
                                mb4Var3 = mb4Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                zb7Var2 = zb7Var;
                            case 12:
                                iArr = iArr2;
                                i2 = i3;
                                zb7Var = zb7Var2;
                                bh0Var2 = bh0Var3;
                                mb4Var2 = mb4Var3;
                                bh0Var2.B(0);
                                int i5 = ((pm2) bh0Var2.d).i();
                                zb7Var.l(A);
                                j5f.m(x(J), obj2, i5);
                                zb7Var.G(A, obj2);
                                bh0Var3 = bh0Var2;
                                mb4Var3 = mb4Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                zb7Var2 = zb7Var;
                            case 13:
                                iArr = iArr2;
                                i2 = i3;
                                zb7Var = zb7Var2;
                                bh0Var2 = bh0Var3;
                                mb4Var2 = mb4Var3;
                                long x10 = x(J);
                                bh0Var2.B(5);
                                j5f.m(x10, obj2, ((pm2) bh0Var2.d).o());
                                zb7Var.G(A, obj2);
                                bh0Var3 = bh0Var2;
                                mb4Var3 = mb4Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                zb7Var2 = zb7Var;
                            case 14:
                                iArr = iArr2;
                                i2 = i3;
                                zb7Var = zb7Var2;
                                bh0Var2 = bh0Var3;
                                mb4Var2 = mb4Var3;
                                long x11 = x(J);
                                bh0Var2.B(1);
                                j5f.n(obj2, x11, ((pm2) bh0Var2.d).p());
                                zb7Var.G(A, obj2);
                                bh0Var3 = bh0Var2;
                                mb4Var3 = mb4Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                zb7Var2 = zb7Var;
                            case 15:
                                iArr = iArr2;
                                i2 = i3;
                                zb7Var = zb7Var2;
                                bh0Var2 = bh0Var3;
                                mb4Var2 = mb4Var3;
                                long x12 = x(J);
                                bh0Var2.B(0);
                                j5f.m(x12, obj2, ((pm2) bh0Var2.d).q());
                                zb7Var.G(A, obj2);
                                bh0Var3 = bh0Var2;
                                mb4Var3 = mb4Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                zb7Var2 = zb7Var;
                            case 16:
                                iArr = iArr2;
                                i2 = i3;
                                zb7Var = zb7Var2;
                                bh0Var2 = bh0Var3;
                                mb4Var2 = mb4Var3;
                                long x13 = x(J);
                                bh0Var2.B(0);
                                j5f.n(obj2, x13, ((pm2) bh0Var2.d).r());
                                zb7Var.G(A, obj2);
                                bh0Var3 = bh0Var2;
                                mb4Var3 = mb4Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                zb7Var2 = zb7Var;
                            case 17:
                                zb7Var = zb7Var2;
                                iArr = iArr2;
                                i2 = i3;
                                bh0Var2 = bh0Var3;
                                mb4Var2 = mb4Var3;
                                p3 p3Var2 = (p3) zb7Var.u(A, obj2);
                                j2a m2 = zb7Var.m(A);
                                bh0Var2.B(3);
                                bh0Var2.e(p3Var2, m2, mb4Var2);
                                unsafe.putObject(obj2, zb7Var.J(A) & 1048575, p3Var2);
                                zb7Var.G(A, obj2);
                                bh0Var3 = bh0Var2;
                                mb4Var3 = mb4Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                zb7Var2 = zb7Var;
                            case 18:
                                iArr = iArr2;
                                i2 = i3;
                                zb7Var = zb7Var2;
                                bh0Var2 = bh0Var3;
                                mb4Var2 = mb4Var3;
                                long x14 = x(J);
                                ce6Var.getClass();
                                bh0Var2.j(ce6.a(x14, obj2));
                                bh0Var3 = bh0Var2;
                                mb4Var3 = mb4Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                zb7Var2 = zb7Var;
                            case 19:
                                iArr = iArr2;
                                i2 = i3;
                                zb7Var = zb7Var2;
                                bh0Var2 = bh0Var3;
                                mb4Var2 = mb4Var3;
                                long x15 = x(J);
                                ce6Var.getClass();
                                bh0Var2.o(ce6.a(x15, obj2));
                                bh0Var3 = bh0Var2;
                                mb4Var3 = mb4Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                zb7Var2 = zb7Var;
                            case 20:
                                iArr = iArr2;
                                i2 = i3;
                                zb7Var = zb7Var2;
                                bh0Var2 = bh0Var3;
                                mb4Var2 = mb4Var3;
                                long x16 = x(J);
                                ce6Var.getClass();
                                bh0Var2.q(ce6.a(x16, obj2));
                                bh0Var3 = bh0Var2;
                                mb4Var3 = mb4Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                zb7Var2 = zb7Var;
                            case 21:
                                iArr = iArr2;
                                i2 = i3;
                                zb7Var = zb7Var2;
                                bh0Var2 = bh0Var3;
                                mb4Var2 = mb4Var3;
                                long x17 = x(J);
                                ce6Var.getClass();
                                bh0Var2.x(ce6.a(x17, obj2));
                                bh0Var3 = bh0Var2;
                                mb4Var3 = mb4Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                zb7Var2 = zb7Var;
                            case 22:
                                iArr = iArr2;
                                i2 = i3;
                                zb7Var = zb7Var2;
                                bh0Var2 = bh0Var3;
                                mb4Var2 = mb4Var3;
                                long x18 = x(J);
                                ce6Var.getClass();
                                bh0Var2.p(ce6.a(x18, obj2));
                                bh0Var3 = bh0Var2;
                                mb4Var3 = mb4Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                zb7Var2 = zb7Var;
                            case 23:
                                iArr = iArr2;
                                i2 = i3;
                                zb7Var = zb7Var2;
                                bh0Var2 = bh0Var3;
                                mb4Var2 = mb4Var3;
                                long x19 = x(J);
                                ce6Var.getClass();
                                bh0Var2.n(ce6.a(x19, obj2));
                                bh0Var3 = bh0Var2;
                                mb4Var3 = mb4Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                zb7Var2 = zb7Var;
                            case 24:
                                iArr = iArr2;
                                i2 = i3;
                                zb7Var = zb7Var2;
                                bh0Var2 = bh0Var3;
                                mb4Var2 = mb4Var3;
                                long x20 = x(J);
                                ce6Var.getClass();
                                bh0Var2.m(ce6.a(x20, obj2));
                                bh0Var3 = bh0Var2;
                                mb4Var3 = mb4Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                zb7Var2 = zb7Var;
                            case 25:
                                iArr = iArr2;
                                i2 = i3;
                                zb7Var = zb7Var2;
                                bh0Var2 = bh0Var3;
                                mb4Var2 = mb4Var3;
                                long x21 = x(J);
                                ce6Var.getClass();
                                bh0Var2.g(ce6.a(x21, obj2));
                                bh0Var3 = bh0Var2;
                                mb4Var3 = mb4Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                zb7Var2 = zb7Var;
                            case 26:
                                iArr = iArr2;
                                i2 = i3;
                                zb7Var = zb7Var2;
                                bh0Var2 = bh0Var3;
                                mb4Var2 = mb4Var3;
                                try {
                                    zb7Var.E(J, bh0Var2, obj2);
                                } catch (cz5 unused4) {
                                    w4fVar.getClass();
                                    if (v4fVar == null) {
                                    }
                                    if (!w4f.b(0, bh0Var2, v4fVar)) {
                                    }
                                    bh0Var3 = bh0Var2;
                                    mb4Var3 = mb4Var2;
                                    iArr2 = iArr;
                                    i3 = i2;
                                    zb7Var2 = zb7Var;
                                }
                                bh0Var3 = bh0Var2;
                                mb4Var3 = mb4Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                zb7Var2 = zb7Var;
                                break;
                            case 27:
                                iArr = iArr2;
                                i2 = i3;
                                try {
                                    zb7Var2.C(obj2, J, bh0Var3, zb7Var2.m(A), mb4Var);
                                    bh0Var2 = bh0Var3;
                                    mb4Var2 = mb4Var;
                                    zb7Var = zb7Var2;
                                } catch (cz5 unused5) {
                                    bh0Var2 = bh0Var3;
                                    mb4Var2 = mb4Var;
                                    zb7Var = zb7Var2;
                                    w4fVar.getClass();
                                    if (v4fVar == null) {
                                    }
                                    if (!w4f.b(0, bh0Var2, v4fVar)) {
                                    }
                                    bh0Var3 = bh0Var2;
                                    mb4Var3 = mb4Var2;
                                    iArr2 = iArr;
                                    i3 = i2;
                                    zb7Var2 = zb7Var;
                                }
                                bh0Var3 = bh0Var2;
                                mb4Var3 = mb4Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                zb7Var2 = zb7Var;
                                break;
                            case 28:
                                iArr = iArr2;
                                i2 = i3;
                                long x22 = x(J);
                                ce6Var.getClass();
                                bh0Var3.i(ce6.a(x22, obj2));
                                mb4Var2 = mb4Var;
                                zb7Var = zb7Var2;
                                bh0Var2 = bh0Var3;
                                bh0Var3 = bh0Var2;
                                mb4Var3 = mb4Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                zb7Var2 = zb7Var;
                            case 29:
                                iArr = iArr2;
                                i2 = i3;
                                long x23 = x(J);
                                ce6Var.getClass();
                                bh0Var3.w(ce6.a(x23, obj2));
                                mb4Var2 = mb4Var;
                                zb7Var = zb7Var2;
                                bh0Var2 = bh0Var3;
                                bh0Var3 = bh0Var2;
                                mb4Var3 = mb4Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                zb7Var2 = zb7Var;
                            case yv7.S /* 30 */:
                                iArr = iArr2;
                                i2 = i3;
                                long x24 = x(J);
                                ce6Var.getClass();
                                oy5 a = ce6.a(x24, obj2);
                                bh0Var3.k(a);
                                zb7Var2.l(A);
                                m2a.j(obj2, c, a, v4fVar, w4fVar);
                                mb4Var2 = mb4Var;
                                zb7Var = zb7Var2;
                                bh0Var2 = bh0Var3;
                                bh0Var3 = bh0Var2;
                                mb4Var3 = mb4Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                zb7Var2 = zb7Var;
                            case 31:
                                iArr = iArr2;
                                i2 = i3;
                                long x25 = x(J);
                                ce6Var.getClass();
                                bh0Var3.r(ce6.a(x25, obj2));
                                mb4Var2 = mb4Var;
                                zb7Var = zb7Var2;
                                bh0Var2 = bh0Var3;
                                bh0Var3 = bh0Var2;
                                mb4Var3 = mb4Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                zb7Var2 = zb7Var;
                            case 32:
                                iArr = iArr2;
                                i2 = i3;
                                long x26 = x(J);
                                ce6Var.getClass();
                                bh0Var3.s(ce6.a(x26, obj2));
                                mb4Var2 = mb4Var;
                                zb7Var = zb7Var2;
                                bh0Var2 = bh0Var3;
                                bh0Var3 = bh0Var2;
                                mb4Var3 = mb4Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                zb7Var2 = zb7Var;
                            case 33:
                                iArr = iArr2;
                                i2 = i3;
                                long x27 = x(J);
                                ce6Var.getClass();
                                bh0Var3.t(ce6.a(x27, obj2));
                                mb4Var2 = mb4Var;
                                zb7Var = zb7Var2;
                                bh0Var2 = bh0Var3;
                                bh0Var3 = bh0Var2;
                                mb4Var3 = mb4Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                zb7Var2 = zb7Var;
                            case 34:
                                iArr = iArr2;
                                i2 = i3;
                                long x28 = x(J);
                                ce6Var.getClass();
                                bh0Var3.u(ce6.a(x28, obj2));
                                mb4Var2 = mb4Var;
                                zb7Var = zb7Var2;
                                bh0Var2 = bh0Var3;
                                bh0Var3 = bh0Var2;
                                mb4Var3 = mb4Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                zb7Var2 = zb7Var;
                            case 35:
                                iArr = iArr2;
                                i2 = i3;
                                long x29 = x(J);
                                ce6Var.getClass();
                                bh0Var3.j(ce6.a(x29, obj2));
                                mb4Var2 = mb4Var;
                                zb7Var = zb7Var2;
                                bh0Var2 = bh0Var3;
                                bh0Var3 = bh0Var2;
                                mb4Var3 = mb4Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                zb7Var2 = zb7Var;
                            case 36:
                                iArr = iArr2;
                                i2 = i3;
                                long x30 = x(J);
                                ce6Var.getClass();
                                bh0Var3.o(ce6.a(x30, obj2));
                                mb4Var2 = mb4Var;
                                zb7Var = zb7Var2;
                                bh0Var2 = bh0Var3;
                                bh0Var3 = bh0Var2;
                                mb4Var3 = mb4Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                zb7Var2 = zb7Var;
                            case 37:
                                iArr = iArr2;
                                i2 = i3;
                                long x31 = x(J);
                                ce6Var.getClass();
                                bh0Var3.q(ce6.a(x31, obj2));
                                mb4Var2 = mb4Var;
                                zb7Var = zb7Var2;
                                bh0Var2 = bh0Var3;
                                bh0Var3 = bh0Var2;
                                mb4Var3 = mb4Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                zb7Var2 = zb7Var;
                            case 38:
                                iArr = iArr2;
                                i2 = i3;
                                long x32 = x(J);
                                ce6Var.getClass();
                                bh0Var3.x(ce6.a(x32, obj2));
                                mb4Var2 = mb4Var;
                                zb7Var = zb7Var2;
                                bh0Var2 = bh0Var3;
                                bh0Var3 = bh0Var2;
                                mb4Var3 = mb4Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                zb7Var2 = zb7Var;
                            case 39:
                                iArr = iArr2;
                                i2 = i3;
                                long x33 = x(J);
                                ce6Var.getClass();
                                bh0Var3.p(ce6.a(x33, obj2));
                                mb4Var2 = mb4Var;
                                zb7Var = zb7Var2;
                                bh0Var2 = bh0Var3;
                                bh0Var3 = bh0Var2;
                                mb4Var3 = mb4Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                zb7Var2 = zb7Var;
                            case 40:
                                iArr = iArr2;
                                i2 = i3;
                                long x34 = x(J);
                                ce6Var.getClass();
                                bh0Var3.n(ce6.a(x34, obj2));
                                mb4Var2 = mb4Var;
                                zb7Var = zb7Var2;
                                bh0Var2 = bh0Var3;
                                bh0Var3 = bh0Var2;
                                mb4Var3 = mb4Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                zb7Var2 = zb7Var;
                            case 41:
                                iArr = iArr2;
                                i2 = i3;
                                long x35 = x(J);
                                ce6Var.getClass();
                                bh0Var3.m(ce6.a(x35, obj2));
                                mb4Var2 = mb4Var;
                                zb7Var = zb7Var2;
                                bh0Var2 = bh0Var3;
                                bh0Var3 = bh0Var2;
                                mb4Var3 = mb4Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                zb7Var2 = zb7Var;
                            case 42:
                                iArr = iArr2;
                                i2 = i3;
                                long x36 = x(J);
                                ce6Var.getClass();
                                bh0Var3.g(ce6.a(x36, obj2));
                                mb4Var2 = mb4Var;
                                zb7Var = zb7Var2;
                                bh0Var2 = bh0Var3;
                                bh0Var3 = bh0Var2;
                                mb4Var3 = mb4Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                zb7Var2 = zb7Var;
                            case 43:
                                iArr = iArr2;
                                i2 = i3;
                                long x37 = x(J);
                                ce6Var.getClass();
                                bh0Var3.w(ce6.a(x37, obj2));
                                mb4Var2 = mb4Var;
                                zb7Var = zb7Var2;
                                bh0Var2 = bh0Var3;
                                bh0Var3 = bh0Var2;
                                mb4Var3 = mb4Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                zb7Var2 = zb7Var;
                            case 44:
                                iArr = iArr2;
                                i2 = i3;
                                long x38 = x(J);
                                ce6Var.getClass();
                                oy5 a2 = ce6.a(x38, obj2);
                                bh0Var3.k(a2);
                                zb7Var2.l(A);
                                m2a.j(obj2, c, a2, v4fVar, w4fVar);
                                mb4Var2 = mb4Var;
                                zb7Var = zb7Var2;
                                bh0Var2 = bh0Var3;
                                bh0Var3 = bh0Var2;
                                mb4Var3 = mb4Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                zb7Var2 = zb7Var;
                            case 45:
                                iArr = iArr2;
                                i2 = i3;
                                long x39 = x(J);
                                ce6Var.getClass();
                                bh0Var3.r(ce6.a(x39, obj2));
                                mb4Var2 = mb4Var;
                                zb7Var = zb7Var2;
                                bh0Var2 = bh0Var3;
                                bh0Var3 = bh0Var2;
                                mb4Var3 = mb4Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                zb7Var2 = zb7Var;
                            case 46:
                                iArr = iArr2;
                                i2 = i3;
                                long x40 = x(J);
                                ce6Var.getClass();
                                bh0Var3.s(ce6.a(x40, obj2));
                                mb4Var2 = mb4Var;
                                zb7Var = zb7Var2;
                                bh0Var2 = bh0Var3;
                                bh0Var3 = bh0Var2;
                                mb4Var3 = mb4Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                zb7Var2 = zb7Var;
                            case 47:
                                iArr = iArr2;
                                i2 = i3;
                                long x41 = x(J);
                                ce6Var.getClass();
                                bh0Var3.t(ce6.a(x41, obj2));
                                mb4Var2 = mb4Var;
                                zb7Var = zb7Var2;
                                bh0Var2 = bh0Var3;
                                bh0Var3 = bh0Var2;
                                mb4Var3 = mb4Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                zb7Var2 = zb7Var;
                            case 48:
                                iArr = iArr2;
                                i2 = i3;
                                try {
                                    long x42 = x(J);
                                    ce6Var.getClass();
                                    bh0Var3.u(ce6.a(x42, obj2));
                                    mb4Var2 = mb4Var;
                                    zb7Var = zb7Var2;
                                    bh0Var2 = bh0Var3;
                                } catch (cz5 unused6) {
                                    mb4Var2 = mb4Var;
                                    zb7Var = zb7Var2;
                                    bh0Var2 = bh0Var3;
                                    w4fVar.getClass();
                                    if (v4fVar == null) {
                                        v4fVar = w4f.a(obj2);
                                    }
                                    if (!w4f.b(0, bh0Var2, v4fVar)) {
                                        int i6 = i2;
                                        while (i4 < i6) {
                                            zb7Var.k(iArr[i4], obj2, v4fVar);
                                            i4++;
                                        }
                                        if (v4fVar == null) {
                                            return;
                                        }
                                        ((b05) obj2).unknownFields = v4fVar;
                                        return;
                                    }
                                    bh0Var3 = bh0Var2;
                                    mb4Var3 = mb4Var2;
                                    iArr2 = iArr;
                                    i3 = i2;
                                    zb7Var2 = zb7Var;
                                }
                                bh0Var3 = bh0Var2;
                                mb4Var3 = mb4Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                zb7Var2 = zb7Var;
                            case 49:
                                iArr = iArr2;
                                i2 = i3;
                                obj2 = obj;
                                try {
                                    zb7Var2.B(obj2, x(J), bh0Var, zb7Var2.m(A), mb4Var);
                                    bh0Var3 = bh0Var;
                                    mb4Var2 = mb4Var;
                                    zb7Var = zb7Var2;
                                    bh0Var2 = bh0Var3;
                                } catch (cz5 unused7) {
                                    mb4Var2 = mb4Var;
                                    zb7Var = zb7Var2;
                                    bh0Var2 = bh0Var;
                                    w4fVar.getClass();
                                    if (v4fVar == null) {
                                    }
                                    if (!w4f.b(0, bh0Var2, v4fVar)) {
                                    }
                                    bh0Var3 = bh0Var2;
                                    mb4Var3 = mb4Var2;
                                    iArr2 = iArr;
                                    i3 = i2;
                                    zb7Var2 = zb7Var;
                                }
                                bh0Var3 = bh0Var2;
                                mb4Var3 = mb4Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                zb7Var2 = zb7Var;
                                break;
                            case 50:
                                iArr = iArr2;
                                i2 = i3;
                                try {
                                    zb7Var2.r(obj2, A, zb7Var2.b[(A / 3) << 1], mb4Var3, bh0Var3);
                                    obj2 = obj;
                                    bh0Var2 = bh0Var;
                                    mb4Var2 = mb4Var;
                                    zb7Var = zb7Var2;
                                } catch (cz5 unused8) {
                                    obj2 = obj;
                                    bh0Var2 = bh0Var;
                                    mb4Var2 = mb4Var;
                                    zb7Var = zb7Var2;
                                    w4fVar.getClass();
                                    if (v4fVar == null) {
                                    }
                                    if (!w4f.b(0, bh0Var2, v4fVar)) {
                                    }
                                    bh0Var3 = bh0Var2;
                                    mb4Var3 = mb4Var2;
                                    iArr2 = iArr;
                                    i3 = i2;
                                    zb7Var2 = zb7Var;
                                } catch (Throwable th4) {
                                    th = th4;
                                    obj2 = obj;
                                    zb7Var = zb7Var2;
                                    i = i2;
                                    while (i4 < i) {
                                    }
                                    if (v4fVar != null) {
                                    }
                                    throw th;
                                }
                                bh0Var3 = bh0Var2;
                                mb4Var3 = mb4Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                zb7Var2 = zb7Var;
                                break;
                            case yv7.n0 /* 51 */:
                                iArr = iArr2;
                                i2 = i3;
                                long x43 = x(J);
                                bh0Var3.B(1);
                                j5f.o(x43, obj2, Double.valueOf(((pm2) bh0Var3.d).h()));
                                zb7Var2.H(c, A, obj2);
                                zb7Var = zb7Var2;
                                bh0Var2 = bh0Var3;
                                mb4Var2 = mb4Var3;
                                bh0Var3 = bh0Var2;
                                mb4Var3 = mb4Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                zb7Var2 = zb7Var;
                            case yv7.o0 /* 52 */:
                                iArr = iArr2;
                                i2 = i3;
                                long x44 = x(J);
                                bh0Var3.B(5);
                                j5f.o(x44, obj2, Float.valueOf(((pm2) bh0Var3.d).l()));
                                zb7Var2.H(c, A, obj2);
                                zb7Var = zb7Var2;
                                bh0Var2 = bh0Var3;
                                mb4Var2 = mb4Var3;
                                bh0Var3 = bh0Var2;
                                mb4Var3 = mb4Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                zb7Var2 = zb7Var;
                            case yv7.p0 /* 53 */:
                                iArr = iArr2;
                                i2 = i3;
                                long x45 = x(J);
                                bh0Var3.B(0);
                                j5f.o(x45, obj2, Long.valueOf(((pm2) bh0Var3.d).n()));
                                zb7Var2.H(c, A, obj2);
                                zb7Var = zb7Var2;
                                bh0Var2 = bh0Var3;
                                mb4Var2 = mb4Var3;
                                bh0Var3 = bh0Var2;
                                mb4Var3 = mb4Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                zb7Var2 = zb7Var;
                            case yv7.q0 /* 54 */:
                                iArr = iArr2;
                                i2 = i3;
                                long x46 = x(J);
                                bh0Var3.B(0);
                                j5f.o(x46, obj2, Long.valueOf(((pm2) bh0Var3.d).w()));
                                zb7Var2.H(c, A, obj2);
                                zb7Var = zb7Var2;
                                bh0Var2 = bh0Var3;
                                mb4Var2 = mb4Var3;
                                bh0Var3 = bh0Var2;
                                mb4Var3 = mb4Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                zb7Var2 = zb7Var;
                            case yv7.r0 /* 55 */:
                                iArr = iArr2;
                                i2 = i3;
                                long x47 = x(J);
                                bh0Var3.B(0);
                                j5f.o(x47, obj2, Integer.valueOf(((pm2) bh0Var3.d).m()));
                                zb7Var2.H(c, A, obj2);
                                zb7Var = zb7Var2;
                                bh0Var2 = bh0Var3;
                                mb4Var2 = mb4Var3;
                                bh0Var3 = bh0Var2;
                                mb4Var3 = mb4Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                zb7Var2 = zb7Var;
                            case 56:
                                iArr = iArr2;
                                i2 = i3;
                                long x48 = x(J);
                                bh0Var3.B(1);
                                j5f.o(x48, obj2, Long.valueOf(((pm2) bh0Var3.d).k()));
                                zb7Var2.H(c, A, obj2);
                                zb7Var = zb7Var2;
                                bh0Var2 = bh0Var3;
                                mb4Var2 = mb4Var3;
                                bh0Var3 = bh0Var2;
                                mb4Var3 = mb4Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                zb7Var2 = zb7Var;
                            case yv7.t0 /* 57 */:
                                iArr = iArr2;
                                i2 = i3;
                                long x49 = x(J);
                                bh0Var3.B(5);
                                j5f.o(x49, obj2, Integer.valueOf(((pm2) bh0Var3.d).j()));
                                zb7Var2.H(c, A, obj2);
                                zb7Var = zb7Var2;
                                bh0Var2 = bh0Var3;
                                mb4Var2 = mb4Var3;
                                bh0Var3 = bh0Var2;
                                mb4Var3 = mb4Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                zb7Var2 = zb7Var;
                            case yv7.u0 /* 58 */:
                                iArr = iArr2;
                                i2 = i3;
                                long x50 = x(J);
                                bh0Var3.B(0);
                                j5f.o(x50, obj2, Boolean.valueOf(((pm2) bh0Var3.d).f()));
                                zb7Var2.H(c, A, obj2);
                                zb7Var = zb7Var2;
                                bh0Var2 = bh0Var3;
                                mb4Var2 = mb4Var3;
                                bh0Var3 = bh0Var2;
                                mb4Var3 = mb4Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                zb7Var2 = zb7Var;
                            case yv7.v0 /* 59 */:
                                iArr = iArr2;
                                i2 = i3;
                                zb7Var2.D(J, bh0Var3, obj2);
                                zb7Var2.H(c, A, obj2);
                                zb7Var = zb7Var2;
                                bh0Var2 = bh0Var3;
                                mb4Var2 = mb4Var3;
                                bh0Var3 = bh0Var2;
                                mb4Var3 = mb4Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                zb7Var2 = zb7Var;
                            case yv7.w0 /* 60 */:
                                iArr = iArr2;
                                i2 = i3;
                                p3 p3Var3 = (p3) zb7Var2.v(c, A, obj2);
                                j2a m3 = zb7Var2.m(A);
                                bh0Var3.B(2);
                                bh0Var3.f(p3Var3, m3, mb4Var3);
                                unsafe.putObject(obj2, zb7Var2.J(A) & 1048575, p3Var3);
                                zb7Var2.H(c, A, obj2);
                                zb7Var = zb7Var2;
                                bh0Var2 = bh0Var3;
                                mb4Var2 = mb4Var3;
                                bh0Var3 = bh0Var2;
                                mb4Var3 = mb4Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                zb7Var2 = zb7Var;
                            case yv7.x0 /* 61 */:
                                iArr = iArr2;
                                i2 = i3;
                                j5f.o(x(J), obj2, bh0Var3.h());
                                zb7Var2.H(c, A, obj2);
                                zb7Var = zb7Var2;
                                bh0Var2 = bh0Var3;
                                mb4Var2 = mb4Var3;
                                bh0Var3 = bh0Var2;
                                mb4Var3 = mb4Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                zb7Var2 = zb7Var;
                            case yv7.y0 /* 62 */:
                                iArr = iArr2;
                                i2 = i3;
                                long x51 = x(J);
                                bh0Var3.B(0);
                                j5f.o(x51, obj2, Integer.valueOf(((pm2) bh0Var3.d).v()));
                                zb7Var2.H(c, A, obj2);
                                zb7Var = zb7Var2;
                                bh0Var2 = bh0Var3;
                                mb4Var2 = mb4Var3;
                                bh0Var3 = bh0Var2;
                                mb4Var3 = mb4Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                zb7Var2 = zb7Var;
                            case yv7.z0 /* 63 */:
                                iArr = iArr2;
                                i2 = i3;
                                bh0Var3.B(0);
                                int i7 = ((pm2) bh0Var3.d).i();
                                zb7Var2.l(A);
                                j5f.o(x(J), obj2, Integer.valueOf(i7));
                                zb7Var2.H(c, A, obj2);
                                zb7Var = zb7Var2;
                                bh0Var2 = bh0Var3;
                                mb4Var2 = mb4Var3;
                                bh0Var3 = bh0Var2;
                                mb4Var3 = mb4Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                zb7Var2 = zb7Var;
                            case 64:
                                iArr = iArr2;
                                i2 = i3;
                                long x52 = x(J);
                                bh0Var3.B(5);
                                j5f.o(x52, obj2, Integer.valueOf(((pm2) bh0Var3.d).o()));
                                zb7Var2.H(c, A, obj2);
                                zb7Var = zb7Var2;
                                bh0Var2 = bh0Var3;
                                mb4Var2 = mb4Var3;
                                bh0Var3 = bh0Var2;
                                mb4Var3 = mb4Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                zb7Var2 = zb7Var;
                            case 65:
                                iArr = iArr2;
                                i2 = i3;
                                long x53 = x(J);
                                bh0Var3.B(1);
                                j5f.o(x53, obj2, Long.valueOf(((pm2) bh0Var3.d).p()));
                                zb7Var2.H(c, A, obj2);
                                zb7Var = zb7Var2;
                                bh0Var2 = bh0Var3;
                                mb4Var2 = mb4Var3;
                                bh0Var3 = bh0Var2;
                                mb4Var3 = mb4Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                zb7Var2 = zb7Var;
                            case yv7.C0 /* 66 */:
                                iArr = iArr2;
                                i2 = i3;
                                long x54 = x(J);
                                bh0Var3.B(0);
                                j5f.o(x54, obj2, Integer.valueOf(((pm2) bh0Var3.d).q()));
                                zb7Var2.H(c, A, obj2);
                                zb7Var = zb7Var2;
                                bh0Var2 = bh0Var3;
                                mb4Var2 = mb4Var3;
                                bh0Var3 = bh0Var2;
                                mb4Var3 = mb4Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                zb7Var2 = zb7Var;
                            case yv7.D0 /* 67 */:
                                iArr = iArr2;
                                i2 = i3;
                                long x55 = x(J);
                                bh0Var3.B(0);
                                j5f.o(x55, obj2, Long.valueOf(((pm2) bh0Var3.d).r()));
                                zb7Var2.H(c, A, obj2);
                                zb7Var = zb7Var2;
                                bh0Var2 = bh0Var3;
                                mb4Var2 = mb4Var3;
                                bh0Var3 = bh0Var2;
                                mb4Var3 = mb4Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                zb7Var2 = zb7Var;
                            case yv7.E0 /* 68 */:
                                try {
                                    p3 p3Var4 = (p3) zb7Var2.v(c, A, obj2);
                                    j2a m4 = zb7Var2.m(A);
                                    bh0Var3.B(3);
                                    bh0Var3.e(p3Var4, m4, mb4Var3);
                                    iArr = iArr2;
                                    i2 = i3;
                                    try {
                                        try {
                                            unsafe.putObject(obj2, zb7Var2.J(A) & 1048575, p3Var4);
                                            zb7Var2.H(c, A, obj2);
                                            zb7Var = zb7Var2;
                                            bh0Var2 = bh0Var3;
                                            mb4Var2 = mb4Var3;
                                        } catch (Throwable th5) {
                                            th = th5;
                                            zb7Var = zb7Var2;
                                            i = i2;
                                            while (i4 < i) {
                                                zb7Var.k(iArr[i4], obj2, v4fVar);
                                                i4++;
                                            }
                                            if (v4fVar != null) {
                                                w4fVar.getClass();
                                                ((b05) obj2).unknownFields = v4fVar;
                                            }
                                            throw th;
                                        }
                                    } catch (cz5 unused9) {
                                        zb7Var = zb7Var2;
                                        bh0Var2 = bh0Var3;
                                        mb4Var2 = mb4Var3;
                                        w4fVar.getClass();
                                        if (v4fVar == null) {
                                        }
                                        if (!w4f.b(0, bh0Var2, v4fVar)) {
                                        }
                                        bh0Var3 = bh0Var2;
                                        mb4Var3 = mb4Var2;
                                        iArr2 = iArr;
                                        i3 = i2;
                                        zb7Var2 = zb7Var;
                                    }
                                } catch (cz5 unused10) {
                                    iArr = iArr2;
                                    i2 = i3;
                                } catch (Throwable th6) {
                                    th = th6;
                                    iArr = iArr2;
                                    i2 = i3;
                                }
                                bh0Var3 = bh0Var2;
                                mb4Var3 = mb4Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                zb7Var2 = zb7Var;
                                break;
                            default:
                                if (v4fVar == null) {
                                    w4fVar.getClass();
                                    v4fVar = w4f.a(obj2);
                                }
                                w4fVar.getClass();
                                if (w4f.b(0, bh0Var3, v4fVar)) {
                                    zb7Var = zb7Var2;
                                    iArr = iArr2;
                                    i2 = i3;
                                    bh0Var2 = bh0Var3;
                                    mb4Var2 = mb4Var3;
                                    bh0Var3 = bh0Var2;
                                    mb4Var3 = mb4Var2;
                                    iArr2 = iArr;
                                    i3 = i2;
                                    zb7Var2 = zb7Var;
                                } else {
                                    while (i4 < i3) {
                                        zb7Var2.k(iArr2[i4], obj2, v4fVar);
                                        i4++;
                                    }
                                    if (v4fVar == null) {
                                        return;
                                    }
                                }
                                break;
                        }
                    } catch (Throwable th7) {
                        th = th7;
                        zb7Var = zb7Var2;
                        iArr = iArr2;
                        i2 = i3;
                    }
                } else if (c == Integer.MAX_VALUE) {
                    while (i4 < i3) {
                        zb7Var2.k(iArr2[i4], obj2, v4fVar);
                        i4++;
                    }
                    if (v4fVar == null) {
                        return;
                    } else {
                        w4fVar.getClass();
                    }
                } else {
                    w4fVar.getClass();
                    if (v4fVar == null) {
                        v4fVar = w4f.a(obj2);
                    }
                    if (!w4f.b(0, bh0Var3, v4fVar)) {
                        while (i4 < i3) {
                            zb7Var2.k(iArr2[i4], obj2, v4fVar);
                            i4++;
                        }
                        if (v4fVar == null) {
                            return;
                        }
                    }
                }
            } catch (Throwable th8) {
                th = th8;
                zb7Var = zb7Var2;
                iArr = iArr2;
                i = i3;
            }
        }
    }

    public final boolean j(b05 b05Var, b05 b05Var2, int i) {
        return n(i, b05Var) == n(i, b05Var2);
    }

    public final void k(int i, Object obj, Object obj2) {
        int i2 = this.a[i];
        if (j5f.h(J(i) & 1048575, obj) == null) {
            return;
        }
        l(i);
    }

    public final void l(int i) {
        if (this.b[((i / 3) << 1) + 1] == null) {
            return;
        }
        wte.g();
    }

    public final j2a m(int i) {
        int i2 = (i / 3) << 1;
        Object[] objArr = this.b;
        j2a j2aVar = (j2a) objArr[i2];
        if (j2aVar != null) {
            return j2aVar;
        }
        j2a a = f59.c.a((Class) objArr[i2 + 1]);
        objArr[i2] = a;
        return a;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x00f0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:11:0x00ef A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean n(int i, Object obj) {
        int i2 = this.a[i + 2];
        long j = i2 & 1048575;
        if (j == 1048575) {
            int J = J(i);
            long j2 = 1048575 & J;
            switch (I(J)) {
                case 0:
                    return Double.doubleToRawLongBits(j5f.c.b(j2, obj)) != 0;
                case 1:
                    if (Float.floatToRawIntBits(j5f.c.c(j2, obj)) != 0) {
                    }
                    break;
                case 2:
                    if (j5f.g(j2, obj) != 0) {
                    }
                    break;
                case 3:
                    if (j5f.g(j2, obj) != 0) {
                    }
                    break;
                case 4:
                    if (j5f.f(j2, obj) != 0) {
                    }
                    break;
                case 5:
                    if (j5f.g(j2, obj) != 0) {
                    }
                    break;
                case 6:
                    if (j5f.f(j2, obj) != 0) {
                    }
                    break;
                case 7:
                    return j5f.c.a(j2, obj);
                case 8:
                    Object h = j5f.h(j2, obj);
                    if (h instanceof String) {
                        return !((String) h).isEmpty();
                    }
                    if (h instanceof g71) {
                        return !g71.c.equals(h);
                    }
                    q78.d();
                    return false;
                case 9:
                    if (j5f.h(j2, obj) != null) {
                    }
                    break;
                case 10:
                    return !g71.c.equals(j5f.h(j2, obj));
                case 11:
                    if (j5f.f(j2, obj) != 0) {
                    }
                    break;
                case 12:
                    if (j5f.f(j2, obj) != 0) {
                    }
                    break;
                case 13:
                    if (j5f.f(j2, obj) != 0) {
                    }
                    break;
                case 14:
                    if (j5f.g(j2, obj) != 0) {
                    }
                    break;
                case 15:
                    if (j5f.f(j2, obj) != 0) {
                    }
                    break;
                case 16:
                    if (j5f.g(j2, obj) != 0) {
                    }
                    break;
                case 17:
                    if (j5f.h(j2, obj) != null) {
                    }
                    break;
                default:
                    q78.d();
                    return false;
            }
        } else {
            if ((j5f.f(j, obj) & (1 << (i2 >>> 20))) != 0) {
            }
        }
    }

    public final boolean o(Object obj, int i, int i2, int i3, int i4) {
        return i2 == 1048575 ? n(i, obj) : (i3 & i4) != 0;
    }

    public final boolean q(int i, int i2, Object obj) {
        return j5f.f((long) (this.a[i2 + 2] & 1048575), obj) == i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x009a, code lost:
    
        r9.put(r2, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00a0, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void r(Object obj, int i, Object obj2, mb4 mb4Var, bh0 bh0Var) {
        long J = J(i) & 1048575;
        Object h = j5f.h(J, obj);
        cr6 cr6Var = this.m;
        if (h == null) {
            cr6Var.getClass();
            h = br6.b.c();
            j5f.o(J, obj, h);
        } else {
            cr6Var.getClass();
            if (!((br6) h).a) {
                Object c = br6.b.c();
                cr6.a(c, h);
                j5f.o(J, obj, c);
                h = c;
            }
        }
        cr6Var.getClass();
        br6 br6Var = (br6) h;
        bl2 bl2Var = ((ar6) obj2).a;
        bh0Var.B(2);
        pm2 pm2Var = (pm2) bh0Var.d;
        int e = pm2Var.e(pm2Var.v());
        ws8 ws8Var = (ws8) bl2Var.d;
        Object obj3 = "";
        Object obj4 = ws8Var;
        while (true) {
            try {
                int c2 = bh0Var.c();
                if (c2 == Integer.MAX_VALUE || pm2Var.c()) {
                    break;
                }
                if (c2 == 1) {
                    obj3 = bh0Var.l((p0g) bl2Var.b, null, null);
                } else if (c2 != 2) {
                    try {
                        if (!bh0Var.D()) {
                            throw new dz5("Unable to parse map entry.");
                        }
                        continue;
                    } catch (cz5 unused) {
                        if (!bh0Var.D()) {
                            throw new dz5("Unable to parse map entry.");
                        }
                    }
                } else {
                    obj4 = bh0Var.l((r0g) bl2Var.c, ws8Var.getClass(), mb4Var);
                }
            } finally {
                pm2Var.d(e);
            }
        }
    }

    public final void s(int i, Object obj, Object obj2) {
        if (n(i, obj2)) {
            long J = J(i) & 1048575;
            Unsafe unsafe = o;
            Object object = unsafe.getObject(obj2, J);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.a[i] + " is present but null: " + obj2);
            }
            j2a m = m(i);
            if (!n(i, obj)) {
                if (p(object)) {
                    b05 a = m.a();
                    m.b(a, object);
                    unsafe.putObject(obj, J, a);
                } else {
                    unsafe.putObject(obj, J, object);
                }
                G(i, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, J);
            if (!p(object2)) {
                b05 a2 = m.a();
                m.b(a2, object2);
                unsafe.putObject(obj, J, a2);
                object2 = a2;
            }
            m.b(object2, object);
        }
    }

    public final void t(int i, Object obj, Object obj2) {
        int[] iArr = this.a;
        int i2 = iArr[i];
        if (q(i2, i, obj2)) {
            long J = J(i) & 1048575;
            Unsafe unsafe = o;
            Object object = unsafe.getObject(obj2, J);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + iArr[i] + " is present but null: " + obj2);
            }
            j2a m = m(i);
            if (!q(i2, i, obj)) {
                if (p(object)) {
                    b05 a = m.a();
                    m.b(a, object);
                    unsafe.putObject(obj, J, a);
                } else {
                    unsafe.putObject(obj, J, object);
                }
                H(i2, i, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, J);
            if (!p(object2)) {
                b05 a2 = m.a();
                m.b(a2, object2);
                unsafe.putObject(obj, J, a2);
                object2 = a2;
            }
            m.b(object2, object);
        }
    }

    public final Object u(int i, Object obj) {
        j2a m = m(i);
        long J = J(i) & 1048575;
        if (!n(i, obj)) {
            return m.a();
        }
        Object object = o.getObject(obj, J);
        if (p(object)) {
            return object;
        }
        b05 a = m.a();
        if (object != null) {
            m.b(a, object);
        }
        return a;
    }

    public final Object v(int i, int i2, Object obj) {
        j2a m = m(i2);
        if (!q(i, i2, obj)) {
            return m.a();
        }
        Object object = o.getObject(obj, J(i2) & 1048575);
        if (p(object)) {
            return object;
        }
        b05 a = m.a();
        if (object != null) {
            m.b(a, object);
        }
        return a;
    }
}
