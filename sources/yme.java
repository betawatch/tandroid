// default package

import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.security.AccessController;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.telegram.tgnet.TLObject;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class yme implements ooe {
    public static final int[] j = new int[0];
    public static final Unsafe k;
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final h5e e;
    public final int[] f;
    public final int g;
    public final int h;
    public final ojd i;

    static {
        Unsafe unsafe;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new r2((byte) 4));
        } catch (Throwable unused) {
            unsafe = null;
        }
        k = unsafe;
    }

    public yme(int[] iArr, Object[] objArr, int i, int i2, h5e h5eVar, int[] iArr2, int i3, int i4, ojd ojdVar, ypd ypdVar) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        this.f = iArr2;
        this.g = i3;
        this.h = i4;
        this.i = ojdVar;
        this.e = h5eVar;
    }

    public static boolean m(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof rfe) {
            return ((rfe) obj).m();
        }
        return true;
    }

    public static int p(long j2, Object obj) {
        return ((Integer) ate.g(obj, j2)).intValue();
    }

    public static int r(int i) {
        return (i >>> 20) & ru7.d4;
    }

    public static long t(long j2, Object obj) {
        return ((Long) ate.g(obj, j2)).longValue();
    }

    public static Field z(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException e) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            String name = cls.getName();
            String arrays = Arrays.toString(declaredFields);
            StringBuilder l = gwb.l("Field ", str, " for ", name, " not found. Known fields are ");
            l.append(arrays);
            throw new RuntimeException(l.toString(), e);
        }
    }

    @Override // ooe
    public final void a(Object obj, r6d r6dVar) {
        int i;
        int i2;
        yme ymeVar = this;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        int i6 = 1048575;
        while (true) {
            int[] iArr = ymeVar.a;
            if (i4 >= iArr.length) {
                ((rfe) obj).zzc.d(r6dVar);
                return;
            }
            int s = ymeVar.s(i4);
            int r = r(s);
            int i7 = iArr[i4];
            Unsafe unsafe = k;
            if (r <= 17) {
                int i8 = iArr[i4 + 2];
                int i9 = i8 & i3;
                if (i9 != i6) {
                    i5 = i9 == i3 ? 0 : unsafe.getInt(obj, i9);
                    i6 = i9;
                }
                i = 1 << (i8 >>> 20);
            } else {
                i = 0;
            }
            long j2 = s & i3;
            switch (r) {
                case 0:
                    if (ymeVar.l(obj, i4, i6, i5, i)) {
                        ((r9e) r6dVar.b).h(i7, Double.doubleToRawLongBits(ate.c.k(obj, j2)));
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (ymeVar.l(obj, i4, i6, i5, i)) {
                        ((r9e) r6dVar.b).f(i7, Float.floatToRawIntBits(ate.c.p(obj, j2)));
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (ymeVar.l(obj, i4, i6, i5, i)) {
                        ((r9e) r6dVar.b).p(i7, unsafe.getLong(obj, j2));
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (ymeVar.l(obj, i4, i6, i5, i)) {
                        ((r9e) r6dVar.b).p(i7, unsafe.getLong(obj, j2));
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (ymeVar.l(obj, i4, i6, i5, i)) {
                        ((r9e) r6dVar.b).j(i7, unsafe.getInt(obj, j2));
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (ymeVar.l(obj, i4, i6, i5, i)) {
                        ((r9e) r6dVar.b).h(i7, unsafe.getLong(obj, j2));
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (ymeVar.l(obj, i4, i6, i5, i)) {
                        ((r9e) r6dVar.b).f(i7, unsafe.getInt(obj, j2));
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if (ymeVar.l(obj, i4, i6, i5, i)) {
                        byte x = ate.c.x(obj, j2);
                        r9e r9eVar = (r9e) r6dVar.b;
                        r9eVar.o(i7 << 3);
                        int i10 = r9eVar.d;
                        try {
                            int i11 = i10 + 1;
                            try {
                                r9eVar.b[i10] = x;
                                r9eVar.d = i11;
                                break;
                            } catch (IndexOutOfBoundsException e) {
                                e = e;
                                i10 = i11;
                                throw new wm2(i10, r9eVar.c, 1, e);
                            }
                        } catch (IndexOutOfBoundsException e2) {
                            e = e2;
                        }
                    } else {
                        continue;
                    }
                case 8:
                    if (ymeVar.l(obj, i4, i6, i5, i)) {
                        Object object = unsafe.getObject(obj, j2);
                        if (object instanceof String) {
                            ((r9e) r6dVar.b).l(i7, (String) object);
                            break;
                        } else {
                            ((r9e) r6dVar.b).e(i7, (o8e) object);
                            break;
                        }
                    } else {
                        break;
                    }
                case 9:
                    if (ymeVar.l(obj, i4, i6, i5, i)) {
                        r6dVar.i(i7, unsafe.getObject(obj, j2), ymeVar.v(i4));
                        break;
                    } else {
                        break;
                    }
                case 10:
                    if (ymeVar.l(obj, i4, i6, i5, i)) {
                        ((r9e) r6dVar.b).e(i7, (o8e) unsafe.getObject(obj, j2));
                        break;
                    } else {
                        break;
                    }
                case 11:
                    if (ymeVar.l(obj, i4, i6, i5, i)) {
                        ((r9e) r6dVar.b).n(i7, unsafe.getInt(obj, j2));
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if (ymeVar.l(obj, i4, i6, i5, i)) {
                        ((r9e) r6dVar.b).j(i7, unsafe.getInt(obj, j2));
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if (ymeVar.l(obj, i4, i6, i5, i)) {
                        ((r9e) r6dVar.b).f(i7, unsafe.getInt(obj, j2));
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if (ymeVar.l(obj, i4, i6, i5, i)) {
                        ((r9e) r6dVar.b).h(i7, unsafe.getLong(obj, j2));
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if (ymeVar.l(obj, i4, i6, i5, i)) {
                        int i12 = unsafe.getInt(obj, j2);
                        ((r9e) r6dVar.b).n(i7, (i12 << 1) ^ (i12 >> 31));
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if (ymeVar.l(obj, i4, i6, i5, i)) {
                        long j3 = unsafe.getLong(obj, j2);
                        ((r9e) r6dVar.b).p(i7, (j3 << 1) ^ (j3 >> 63));
                        break;
                    } else {
                        break;
                    }
                case 17:
                    if (ymeVar.l(obj, i4, i6, i5, i)) {
                        r6dVar.g(i7, unsafe.getObject(obj, j2), ymeVar.v(i4));
                        break;
                    } else {
                        break;
                    }
                case 18:
                    cpe.q(iArr[i4], (List) unsafe.getObject(obj, j2), r6dVar, false);
                    break;
                case 19:
                    cpe.u(iArr[i4], (List) unsafe.getObject(obj, j2), r6dVar, false);
                    break;
                case 20:
                    cpe.w(iArr[i4], (List) unsafe.getObject(obj, j2), r6dVar, false);
                    break;
                case 21:
                    cpe.d(iArr[i4], (List) unsafe.getObject(obj, j2), r6dVar, false);
                    break;
                case 22:
                    cpe.v(iArr[i4], (List) unsafe.getObject(obj, j2), r6dVar, false);
                    break;
                case 23:
                    cpe.t(iArr[i4], (List) unsafe.getObject(obj, j2), r6dVar, false);
                    break;
                case 24:
                    cpe.s(iArr[i4], (List) unsafe.getObject(obj, j2), r6dVar, false);
                    break;
                case 25:
                    cpe.p(iArr[i4], (List) unsafe.getObject(obj, j2), r6dVar, false);
                    break;
                case 26:
                    int i13 = iArr[i4];
                    List list = (List) unsafe.getObject(obj, j2);
                    ojd ojdVar = cpe.a;
                    if (list != null && !list.isEmpty()) {
                        r9e r9eVar2 = (r9e) r6dVar.b;
                        if (list instanceof vie) {
                            vie vieVar = (vie) list;
                            for (int i14 = 0; i14 < list.size(); i14++) {
                                Object zza = vieVar.zza();
                                if (zza instanceof String) {
                                    r9eVar2.l(i13, (String) zza);
                                } else {
                                    r9eVar2.e(i13, (o8e) zza);
                                }
                            }
                            break;
                        } else {
                            for (int i15 = 0; i15 < list.size(); i15++) {
                                r9eVar2.l(i13, (String) list.get(i15));
                            }
                            break;
                        }
                    }
                    break;
                case 27:
                    int i16 = iArr[i4];
                    List list2 = (List) unsafe.getObject(obj, j2);
                    ooe v = ymeVar.v(i4);
                    ojd ojdVar2 = cpe.a;
                    if (list2 != null && !list2.isEmpty()) {
                        for (int i17 = 0; i17 < list2.size(); i17++) {
                            r6dVar.i(i16, list2.get(i17), v);
                        }
                        break;
                    }
                    break;
                case 28:
                    int i18 = iArr[i4];
                    List list3 = (List) unsafe.getObject(obj, j2);
                    ojd ojdVar3 = cpe.a;
                    if (list3 != null && !list3.isEmpty()) {
                        r6dVar.getClass();
                        for (int i19 = 0; i19 < list3.size(); i19++) {
                            ((r9e) r6dVar.b).e(i18, (o8e) list3.get(i19));
                        }
                        break;
                    }
                    break;
                case 29:
                    cpe.c(iArr[i4], (List) unsafe.getObject(obj, j2), r6dVar, false);
                    break;
                case ru7.S /* 30 */:
                    cpe.r(iArr[i4], (List) unsafe.getObject(obj, j2), r6dVar, false);
                    break;
                case 31:
                    cpe.x(iArr[i4], (List) unsafe.getObject(obj, j2), r6dVar, false);
                    break;
                case 32:
                    cpe.y(iArr[i4], (List) unsafe.getObject(obj, j2), r6dVar, false);
                    break;
                case 33:
                    cpe.a(iArr[i4], (List) unsafe.getObject(obj, j2), r6dVar, false);
                    break;
                case 34:
                    cpe.b(iArr[i4], (List) unsafe.getObject(obj, j2), r6dVar, false);
                    break;
                case 35:
                    cpe.q(iArr[i4], (List) unsafe.getObject(obj, j2), r6dVar, true);
                    break;
                case 36:
                    cpe.u(iArr[i4], (List) unsafe.getObject(obj, j2), r6dVar, true);
                    break;
                case 37:
                    cpe.w(iArr[i4], (List) unsafe.getObject(obj, j2), r6dVar, true);
                    break;
                case 38:
                    cpe.d(iArr[i4], (List) unsafe.getObject(obj, j2), r6dVar, true);
                    break;
                case 39:
                    cpe.v(iArr[i4], (List) unsafe.getObject(obj, j2), r6dVar, true);
                    break;
                case 40:
                    cpe.t(iArr[i4], (List) unsafe.getObject(obj, j2), r6dVar, true);
                    break;
                case 41:
                    cpe.s(iArr[i4], (List) unsafe.getObject(obj, j2), r6dVar, true);
                    break;
                case 42:
                    cpe.p(iArr[i4], (List) unsafe.getObject(obj, j2), r6dVar, true);
                    break;
                case 43:
                    cpe.c(iArr[i4], (List) unsafe.getObject(obj, j2), r6dVar, true);
                    break;
                case 44:
                    cpe.r(iArr[i4], (List) unsafe.getObject(obj, j2), r6dVar, true);
                    break;
                case 45:
                    cpe.x(iArr[i4], (List) unsafe.getObject(obj, j2), r6dVar, true);
                    break;
                case 46:
                    cpe.y(iArr[i4], (List) unsafe.getObject(obj, j2), r6dVar, true);
                    break;
                case 47:
                    cpe.a(iArr[i4], (List) unsafe.getObject(obj, j2), r6dVar, true);
                    break;
                case 48:
                    cpe.b(iArr[i4], (List) unsafe.getObject(obj, j2), r6dVar, true);
                    break;
                case 49:
                    int i20 = iArr[i4];
                    List list4 = (List) unsafe.getObject(obj, j2);
                    ooe v2 = ymeVar.v(i4);
                    ojd ojdVar4 = cpe.a;
                    if (list4 != null && !list4.isEmpty()) {
                        for (int i21 = 0; i21 < list4.size(); i21++) {
                            r6dVar.g(i20, list4.get(i21), v2);
                        }
                        break;
                    }
                    break;
                case 50:
                    if (unsafe.getObject(obj, j2) != null) {
                        ymeVar.w(i4).getClass();
                        odc.d();
                        return;
                    }
                    break;
                case ru7.n0 /* 51 */:
                    if (ymeVar.n(i7, i4, obj)) {
                        ((r9e) r6dVar.b).h(i7, Double.doubleToRawLongBits(((Double) ate.g(obj, j2)).doubleValue()));
                        break;
                    } else {
                        break;
                    }
                case ru7.o0 /* 52 */:
                    if (ymeVar.n(i7, i4, obj)) {
                        ((r9e) r6dVar.b).f(i7, Float.floatToRawIntBits(((Float) ate.g(obj, j2)).floatValue()));
                        break;
                    } else {
                        break;
                    }
                case ru7.p0 /* 53 */:
                    if (ymeVar.n(i7, i4, obj)) {
                        ((r9e) r6dVar.b).p(i7, t(j2, obj));
                        break;
                    } else {
                        break;
                    }
                case ru7.q0 /* 54 */:
                    if (ymeVar.n(i7, i4, obj)) {
                        ((r9e) r6dVar.b).p(i7, t(j2, obj));
                        break;
                    } else {
                        break;
                    }
                case ru7.r0 /* 55 */:
                    if (ymeVar.n(i7, i4, obj)) {
                        ((r9e) r6dVar.b).j(i7, p(j2, obj));
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (ymeVar.n(i7, i4, obj)) {
                        ((r9e) r6dVar.b).h(i7, t(j2, obj));
                        break;
                    } else {
                        break;
                    }
                case ru7.t0 /* 57 */:
                    if (ymeVar.n(i7, i4, obj)) {
                        ((r9e) r6dVar.b).f(i7, p(j2, obj));
                        break;
                    } else {
                        break;
                    }
                case ru7.u0 /* 58 */:
                    if (ymeVar.n(i7, i4, obj)) {
                        byte booleanValue = ((Boolean) ate.g(obj, j2)).booleanValue();
                        r9e r9eVar3 = (r9e) r6dVar.b;
                        r9eVar3.o(i7 << 3);
                        int i22 = r9eVar3.d;
                        try {
                            i2 = i22 + 1;
                        } catch (IndexOutOfBoundsException e3) {
                            e = e3;
                        }
                        try {
                            r9eVar3.b[i22] = booleanValue;
                            r9eVar3.d = i2;
                            break;
                        } catch (IndexOutOfBoundsException e4) {
                            e = e4;
                            i22 = i2;
                            throw new wm2(i22, r9eVar3.c, 1, e);
                        }
                    } else {
                        continue;
                    }
                case ru7.v0 /* 59 */:
                    if (ymeVar.n(i7, i4, obj)) {
                        Object object2 = unsafe.getObject(obj, j2);
                        if (object2 instanceof String) {
                            ((r9e) r6dVar.b).l(i7, (String) object2);
                            break;
                        } else {
                            ((r9e) r6dVar.b).e(i7, (o8e) object2);
                            break;
                        }
                    } else {
                        break;
                    }
                case ru7.w0 /* 60 */:
                    if (ymeVar.n(i7, i4, obj)) {
                        r6dVar.i(i7, unsafe.getObject(obj, j2), ymeVar.v(i4));
                        break;
                    } else {
                        break;
                    }
                case ru7.x0 /* 61 */:
                    if (ymeVar.n(i7, i4, obj)) {
                        ((r9e) r6dVar.b).e(i7, (o8e) unsafe.getObject(obj, j2));
                        break;
                    } else {
                        break;
                    }
                case ru7.y0 /* 62 */:
                    if (ymeVar.n(i7, i4, obj)) {
                        ((r9e) r6dVar.b).n(i7, p(j2, obj));
                        break;
                    } else {
                        break;
                    }
                case ru7.z0 /* 63 */:
                    if (ymeVar.n(i7, i4, obj)) {
                        ((r9e) r6dVar.b).j(i7, p(j2, obj));
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (ymeVar.n(i7, i4, obj)) {
                        ((r9e) r6dVar.b).f(i7, p(j2, obj));
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (ymeVar.n(i7, i4, obj)) {
                        ((r9e) r6dVar.b).h(i7, t(j2, obj));
                        break;
                    } else {
                        break;
                    }
                case ru7.C0 /* 66 */:
                    if (ymeVar.n(i7, i4, obj)) {
                        int p = p(j2, obj);
                        ((r9e) r6dVar.b).n(i7, (p << 1) ^ (p >> 31));
                        break;
                    } else {
                        break;
                    }
                case ru7.D0 /* 67 */:
                    if (ymeVar.n(i7, i4, obj)) {
                        long t = t(j2, obj);
                        ((r9e) r6dVar.b).p(i7, (t << 1) ^ (t >> 63));
                        break;
                    } else {
                        break;
                    }
                case ru7.E0 /* 68 */:
                    if (ymeVar.n(i7, i4, obj)) {
                        r6dVar.g(i7, unsafe.getObject(obj, j2), ymeVar.v(i4));
                        break;
                    } else {
                        break;
                    }
            }
            i4 += 3;
            i3 = 1048575;
            ymeVar = this;
        }
    }

    @Override // ooe
    public final void b(Object obj, byte[] bArr, int i, int i2, lr6 lr6Var) {
        o(obj, bArr, i, i2, 0, lr6Var);
    }

    @Override // ooe
    public final boolean c(rfe rfeVar, rfe rfeVar2) {
        boolean e;
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i < iArr.length) {
                int s = s(i);
                long j2 = s & 1048575;
                switch (r(s)) {
                    case 0:
                        if (!j(rfeVar, rfeVar2, i)) {
                            break;
                        } else {
                            iic iicVar = ate.c;
                            if (Double.doubleToLongBits(iicVar.k(rfeVar, j2)) != Double.doubleToLongBits(iicVar.k(rfeVar2, j2))) {
                                break;
                            } else {
                                continue;
                                i += 3;
                            }
                        }
                    case 1:
                        if (!j(rfeVar, rfeVar2, i)) {
                            break;
                        } else {
                            iic iicVar2 = ate.c;
                            if (Float.floatToIntBits(iicVar2.p(rfeVar, j2)) != Float.floatToIntBits(iicVar2.p(rfeVar2, j2))) {
                                break;
                            } else {
                                continue;
                                i += 3;
                            }
                        }
                    case 2:
                        if (j(rfeVar, rfeVar2, i) && ate.f(rfeVar, j2) == ate.f(rfeVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 3:
                        if (j(rfeVar, rfeVar2, i) && ate.f(rfeVar, j2) == ate.f(rfeVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 4:
                        if (j(rfeVar, rfeVar2, i) && ate.e(rfeVar, j2) == ate.e(rfeVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 5:
                        if (j(rfeVar, rfeVar2, i) && ate.f(rfeVar, j2) == ate.f(rfeVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 6:
                        if (j(rfeVar, rfeVar2, i) && ate.e(rfeVar, j2) == ate.e(rfeVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 7:
                        if (!j(rfeVar, rfeVar2, i)) {
                            break;
                        } else {
                            iic iicVar3 = ate.c;
                            if (iicVar3.x(rfeVar, j2) != iicVar3.x(rfeVar2, j2)) {
                                break;
                            } else {
                                continue;
                                i += 3;
                            }
                        }
                    case 8:
                        if (j(rfeVar, rfeVar2, i) && cpe.e(ate.g(rfeVar, j2), ate.g(rfeVar2, j2))) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 9:
                        if (j(rfeVar, rfeVar2, i) && cpe.e(ate.g(rfeVar, j2), ate.g(rfeVar2, j2))) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 10:
                        if (j(rfeVar, rfeVar2, i) && cpe.e(ate.g(rfeVar, j2), ate.g(rfeVar2, j2))) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 11:
                        if (j(rfeVar, rfeVar2, i) && ate.e(rfeVar, j2) == ate.e(rfeVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 12:
                        if (j(rfeVar, rfeVar2, i) && ate.e(rfeVar, j2) == ate.e(rfeVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 13:
                        if (j(rfeVar, rfeVar2, i) && ate.e(rfeVar, j2) == ate.e(rfeVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 14:
                        if (j(rfeVar, rfeVar2, i) && ate.f(rfeVar, j2) == ate.f(rfeVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 15:
                        if (j(rfeVar, rfeVar2, i) && ate.e(rfeVar, j2) == ate.e(rfeVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 16:
                        if (j(rfeVar, rfeVar2, i) && ate.f(rfeVar, j2) == ate.f(rfeVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 17:
                        if (j(rfeVar, rfeVar2, i) && cpe.e(ate.g(rfeVar, j2), ate.g(rfeVar2, j2))) {
                            continue;
                            i += 3;
                        }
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
                    case ru7.S /* 30 */:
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
                        e = cpe.e(ate.g(rfeVar, j2), ate.g(rfeVar2, j2));
                        break;
                    case 50:
                        e = cpe.e(ate.g(rfeVar, j2), ate.g(rfeVar2, j2));
                        break;
                    case ru7.n0 /* 51 */:
                    case ru7.o0 /* 52 */:
                    case ru7.p0 /* 53 */:
                    case ru7.q0 /* 54 */:
                    case ru7.r0 /* 55 */:
                    case 56:
                    case ru7.t0 /* 57 */:
                    case ru7.u0 /* 58 */:
                    case ru7.v0 /* 59 */:
                    case ru7.w0 /* 60 */:
                    case ru7.x0 /* 61 */:
                    case ru7.y0 /* 62 */:
                    case ru7.z0 /* 63 */:
                    case 64:
                    case 65:
                    case ru7.C0 /* 66 */:
                    case ru7.D0 /* 67 */:
                    case ru7.E0 /* 68 */:
                        long j3 = iArr[i + 2] & 1048575;
                        if (ate.e(rfeVar, j3) == ate.e(rfeVar2, j3) && cpe.e(ate.g(rfeVar, j2), ate.g(rfeVar2, j2))) {
                            continue;
                            i += 3;
                        }
                        break;
                    default:
                        i += 3;
                }
                if (e) {
                    i += 3;
                }
            } else if (rfeVar.zzc.equals(rfeVar2.zzc)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:106:0x01e6, code lost:
    
        if (r2 != false) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00d9, code lost:
    
        if (r2 != false) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x01e9, code lost:
    
        r1 = r6 + r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x01e8, code lost:
    
        r6 = 1231;
     */
    @Override // ooe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int d(rfe rfeVar) {
        int i;
        long doubleToLongBits;
        int i2;
        int floatToIntBits;
        int i3;
        int i4;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            int[] iArr = this.a;
            if (i5 >= iArr.length) {
                return rfeVar.zzc.hashCode() + (i6 * 53);
            }
            int s = s(i5);
            int i7 = 1048575 & s;
            int r = r(s);
            int i8 = iArr[i5];
            long j2 = i7;
            int i9 = 1237;
            int i10 = 37;
            switch (r) {
                case 0:
                    i = i6 * 53;
                    doubleToLongBits = Double.doubleToLongBits(ate.c.k(rfeVar, j2));
                    Charset charset = wge.a;
                    i6 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case 1:
                    i2 = i6 * 53;
                    floatToIntBits = Float.floatToIntBits(ate.c.p(rfeVar, j2));
                    i6 = floatToIntBits + i2;
                    break;
                case 2:
                    i = i6 * 53;
                    doubleToLongBits = ate.f(rfeVar, j2);
                    Charset charset2 = wge.a;
                    i6 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case 3:
                    i = i6 * 53;
                    doubleToLongBits = ate.f(rfeVar, j2);
                    Charset charset3 = wge.a;
                    i6 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case 4:
                    i2 = i6 * 53;
                    floatToIntBits = ate.e(rfeVar, j2);
                    i6 = floatToIntBits + i2;
                    break;
                case 5:
                    i = i6 * 53;
                    doubleToLongBits = ate.f(rfeVar, j2);
                    Charset charset4 = wge.a;
                    i6 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case 6:
                    i2 = i6 * 53;
                    floatToIntBits = ate.e(rfeVar, j2);
                    i6 = floatToIntBits + i2;
                    break;
                case 7:
                    i3 = i6 * 53;
                    boolean x = ate.c.x(rfeVar, j2);
                    Charset charset5 = wge.a;
                    break;
                case 8:
                    i2 = i6 * 53;
                    floatToIntBits = ((String) ate.g(rfeVar, j2)).hashCode();
                    i6 = floatToIntBits + i2;
                    break;
                case 9:
                    i4 = i6 * 53;
                    Object g = ate.g(rfeVar, j2);
                    if (g != null) {
                        i10 = g.hashCode();
                    }
                    i6 = i4 + i10;
                    break;
                case 10:
                    i2 = i6 * 53;
                    floatToIntBits = ate.g(rfeVar, j2).hashCode();
                    i6 = floatToIntBits + i2;
                    break;
                case 11:
                    i2 = i6 * 53;
                    floatToIntBits = ate.e(rfeVar, j2);
                    i6 = floatToIntBits + i2;
                    break;
                case 12:
                    i2 = i6 * 53;
                    floatToIntBits = ate.e(rfeVar, j2);
                    i6 = floatToIntBits + i2;
                    break;
                case 13:
                    i2 = i6 * 53;
                    floatToIntBits = ate.e(rfeVar, j2);
                    i6 = floatToIntBits + i2;
                    break;
                case 14:
                    i = i6 * 53;
                    doubleToLongBits = ate.f(rfeVar, j2);
                    Charset charset6 = wge.a;
                    i6 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case 15:
                    i2 = i6 * 53;
                    floatToIntBits = ate.e(rfeVar, j2);
                    i6 = floatToIntBits + i2;
                    break;
                case 16:
                    i = i6 * 53;
                    doubleToLongBits = ate.f(rfeVar, j2);
                    Charset charset7 = wge.a;
                    i6 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case 17:
                    i4 = i6 * 53;
                    Object g2 = ate.g(rfeVar, j2);
                    if (g2 != null) {
                        i10 = g2.hashCode();
                    }
                    i6 = i4 + i10;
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
                case ru7.S /* 30 */:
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
                    i2 = i6 * 53;
                    floatToIntBits = ate.g(rfeVar, j2).hashCode();
                    i6 = floatToIntBits + i2;
                    break;
                case 50:
                    i2 = i6 * 53;
                    floatToIntBits = ate.g(rfeVar, j2).hashCode();
                    i6 = floatToIntBits + i2;
                    break;
                case ru7.n0 /* 51 */:
                    if (!n(i8, i5, rfeVar)) {
                        break;
                    } else {
                        i = i6 * 53;
                        doubleToLongBits = Double.doubleToLongBits(((Double) ate.g(rfeVar, j2)).doubleValue());
                        Charset charset8 = wge.a;
                        i6 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    }
                case ru7.o0 /* 52 */:
                    if (!n(i8, i5, rfeVar)) {
                        break;
                    } else {
                        i2 = i6 * 53;
                        floatToIntBits = Float.floatToIntBits(((Float) ate.g(rfeVar, j2)).floatValue());
                        i6 = floatToIntBits + i2;
                        break;
                    }
                case ru7.p0 /* 53 */:
                    if (!n(i8, i5, rfeVar)) {
                        break;
                    } else {
                        i = i6 * 53;
                        doubleToLongBits = t(j2, rfeVar);
                        Charset charset9 = wge.a;
                        i6 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    }
                case ru7.q0 /* 54 */:
                    if (!n(i8, i5, rfeVar)) {
                        break;
                    } else {
                        i = i6 * 53;
                        doubleToLongBits = t(j2, rfeVar);
                        Charset charset10 = wge.a;
                        i6 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    }
                case ru7.r0 /* 55 */:
                    if (!n(i8, i5, rfeVar)) {
                        break;
                    } else {
                        i2 = i6 * 53;
                        floatToIntBits = p(j2, rfeVar);
                        i6 = floatToIntBits + i2;
                        break;
                    }
                case 56:
                    if (!n(i8, i5, rfeVar)) {
                        break;
                    } else {
                        i = i6 * 53;
                        doubleToLongBits = t(j2, rfeVar);
                        Charset charset11 = wge.a;
                        i6 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    }
                case ru7.t0 /* 57 */:
                    if (!n(i8, i5, rfeVar)) {
                        break;
                    } else {
                        i2 = i6 * 53;
                        floatToIntBits = p(j2, rfeVar);
                        i6 = floatToIntBits + i2;
                        break;
                    }
                case ru7.u0 /* 58 */:
                    if (!n(i8, i5, rfeVar)) {
                        break;
                    } else {
                        i3 = i6 * 53;
                        boolean booleanValue = ((Boolean) ate.g(rfeVar, j2)).booleanValue();
                        Charset charset12 = wge.a;
                        break;
                    }
                case ru7.v0 /* 59 */:
                    if (!n(i8, i5, rfeVar)) {
                        break;
                    } else {
                        i2 = i6 * 53;
                        floatToIntBits = ((String) ate.g(rfeVar, j2)).hashCode();
                        i6 = floatToIntBits + i2;
                        break;
                    }
                case ru7.w0 /* 60 */:
                    if (!n(i8, i5, rfeVar)) {
                        break;
                    } else {
                        i2 = i6 * 53;
                        floatToIntBits = ate.g(rfeVar, j2).hashCode();
                        i6 = floatToIntBits + i2;
                        break;
                    }
                case ru7.x0 /* 61 */:
                    if (!n(i8, i5, rfeVar)) {
                        break;
                    } else {
                        i2 = i6 * 53;
                        floatToIntBits = ate.g(rfeVar, j2).hashCode();
                        i6 = floatToIntBits + i2;
                        break;
                    }
                case ru7.y0 /* 62 */:
                    if (!n(i8, i5, rfeVar)) {
                        break;
                    } else {
                        i2 = i6 * 53;
                        floatToIntBits = p(j2, rfeVar);
                        i6 = floatToIntBits + i2;
                        break;
                    }
                case ru7.z0 /* 63 */:
                    if (!n(i8, i5, rfeVar)) {
                        break;
                    } else {
                        i2 = i6 * 53;
                        floatToIntBits = p(j2, rfeVar);
                        i6 = floatToIntBits + i2;
                        break;
                    }
                case 64:
                    if (!n(i8, i5, rfeVar)) {
                        break;
                    } else {
                        i2 = i6 * 53;
                        floatToIntBits = p(j2, rfeVar);
                        i6 = floatToIntBits + i2;
                        break;
                    }
                case 65:
                    if (!n(i8, i5, rfeVar)) {
                        break;
                    } else {
                        i = i6 * 53;
                        doubleToLongBits = t(j2, rfeVar);
                        Charset charset13 = wge.a;
                        i6 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    }
                case ru7.C0 /* 66 */:
                    if (!n(i8, i5, rfeVar)) {
                        break;
                    } else {
                        i2 = i6 * 53;
                        floatToIntBits = p(j2, rfeVar);
                        i6 = floatToIntBits + i2;
                        break;
                    }
                case ru7.D0 /* 67 */:
                    if (!n(i8, i5, rfeVar)) {
                        break;
                    } else {
                        i = i6 * 53;
                        doubleToLongBits = t(j2, rfeVar);
                        Charset charset14 = wge.a;
                        i6 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    }
                case ru7.E0 /* 68 */:
                    if (!n(i8, i5, rfeVar)) {
                        break;
                    } else {
                        i2 = i6 * 53;
                        floatToIntBits = ate.g(rfeVar, j2).hashCode();
                        i6 = floatToIntBits + i2;
                        break;
                    }
            }
            i5 += 3;
        }
    }

    @Override // ooe
    public final boolean e(Object obj) {
        int i;
        int i2;
        int i3;
        int i4 = 0;
        int i5 = 0;
        int i6 = 1048575;
        while (i5 < this.g) {
            int i7 = this.f[i5];
            int[] iArr = this.a;
            int i8 = iArr[i7];
            int s = s(i7);
            int i9 = iArr[i7 + 2];
            int i10 = i9 & 1048575;
            int i11 = 1 << (i9 >>> 20);
            if (i10 != i6) {
                if (i10 != 1048575) {
                    i4 = k.getInt(obj, i10);
                }
                i2 = i7;
                i3 = i4;
                i = i10;
            } else {
                int i12 = i4;
                i = i6;
                i2 = i7;
                i3 = i12;
            }
            if ((268435456 & s) == 0 || l(obj, i2, i, i3, i11)) {
                int r = r(s);
                if (r == 9 || r == 17) {
                    if (l(obj, i2, i, i3, i11) && !v(i2).e(ate.g(obj, s & 1048575))) {
                    }
                    i5++;
                    i6 = i;
                    i4 = i3;
                } else {
                    if (r != 27) {
                        if (r == 60 || r == 68) {
                            if (n(i8, i2, obj) && !v(i2).e(ate.g(obj, s & 1048575))) {
                            }
                        } else if (r != 49) {
                            if (r == 50 && !((ele) ate.g(obj, s & 1048575)).isEmpty()) {
                                w(i2).getClass();
                                odc.d();
                                return false;
                            }
                        }
                        i5++;
                        i6 = i;
                        i4 = i3;
                    }
                    List list = (List) ate.g(obj, s & 1048575);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        ooe v = v(i2);
                        for (int i13 = 0; i13 < list.size(); i13++) {
                            if (v.e(list.get(i13))) {
                            }
                        }
                    }
                    i5++;
                    i6 = i;
                    i4 = i3;
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:275:0x0575, code lost:
    
        if (r0.l(r1, r2, r3, r4, r5) != false) goto L252;
     */
    /* JADX WARN: Code restructure failed: missing block: B:278:0x062d, code lost:
    
        r8 = gwb.g(r11 << 3, 8, r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:280:0x057d, code lost:
    
        if (r0.l(r1, r2, r3, r4, r5) != false) goto L264;
     */
    /* JADX WARN: Code restructure failed: missing block: B:281:0x067d, code lost:
    
        r8 = gwb.g(r11 << 3, 4, r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:313:0x0624, code lost:
    
        if (r0.l(r1, r2, r3, r4, r5) != false) goto L264;
     */
    /* JADX WARN: Code restructure failed: missing block: B:315:0x062b, code lost:
    
        if (r0.l(r1, r2, r3, r4, r5) != false) goto L252;
     */
    /* JADX WARN: Code restructure failed: missing block: B:329:0x067b, code lost:
    
        if (r0.l(r1, r2, r3, r4, r5) != false) goto L264;
     */
    @Override // ooe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int f(rfe rfeVar) {
        int i;
        int b;
        int c;
        int b2;
        int j2;
        int b3;
        int b4;
        int b5;
        int i2;
        int i3;
        int b6;
        int size;
        int n;
        int b7;
        int b8;
        int size2;
        int b9;
        int i4;
        int b10;
        int c2;
        int b11;
        int j3;
        yme ymeVar = this;
        rfe rfeVar2 = rfeVar;
        int i5 = 1048575;
        int i6 = 1048575;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        while (true) {
            int[] iArr = ymeVar.a;
            if (i7 >= iArr.length) {
                return rfeVar2.zzc.a() + i9;
            }
            int s = ymeVar.s(i7);
            int r = r(s);
            int i10 = iArr[i7];
            int i11 = iArr[i7 + 2];
            int i12 = i11 & i5;
            Unsafe unsafe = k;
            if (r <= 17) {
                if (i12 != i6) {
                    i8 = i12 == i5 ? 0 : unsafe.getInt(rfeVar2, i12);
                    i6 = i12;
                }
                i = 1 << (i11 >>> 20);
            } else {
                i = 0;
            }
            int i13 = s & i5;
            if (r >= sce.b.a) {
                byte b12 = sce.c.a;
            }
            long j4 = i13;
            switch (r) {
                case 0:
                    if (!ymeVar.l(rfeVar2, i7, i6, i8, i)) {
                        i7 += 3;
                        i5 = 1048575;
                        ymeVar = this;
                    }
                    i9 = gwb.g(i10 << 3, 8, i9);
                    i7 += 3;
                    i5 = 1048575;
                    ymeVar = this;
                case 1:
                    break;
                case 2:
                    if (ymeVar.l(rfeVar2, i7, i6, i8, i)) {
                        long j5 = unsafe.getLong(rfeVar2, j4);
                        b = r9e.b(i10 << 3);
                        c = r9e.c(j5);
                        i3 = c + b;
                        i9 += i3;
                        i7 += 3;
                        i5 = 1048575;
                        ymeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        ymeVar = this;
                    }
                case 3:
                    if (ymeVar.l(rfeVar2, i7, i6, i8, i)) {
                        long j6 = unsafe.getLong(rfeVar2, j4);
                        b = r9e.b(i10 << 3);
                        c = r9e.c(j6);
                        i3 = c + b;
                        i9 += i3;
                        i7 += 3;
                        i5 = 1048575;
                        ymeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        ymeVar = this;
                    }
                case 4:
                    if (ymeVar.l(rfeVar2, i7, i6, i8, i)) {
                        long j7 = unsafe.getInt(rfeVar2, j4);
                        b = r9e.b(i10 << 3);
                        c = r9e.c(j7);
                        i3 = c + b;
                        i9 += i3;
                        i7 += 3;
                        i5 = 1048575;
                        ymeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        ymeVar = this;
                    }
                case 5:
                    break;
                case 6:
                    break;
                case 7:
                    if (ymeVar.l(rfeVar2, i7, i6, i8, i)) {
                        i9 = gwb.g(i10 << 3, 1, i9);
                    }
                    rfeVar2 = rfeVar;
                    i7 += 3;
                    i5 = 1048575;
                    ymeVar = this;
                case 8:
                    if (ymeVar.l(rfeVar2, i7, i6, i8, i)) {
                        int i14 = i10 << 3;
                        Object object = unsafe.getObject(rfeVar2, j4);
                        if (object instanceof o8e) {
                            b2 = r9e.b(i14);
                            j2 = ((o8e) object).j();
                            i9 = gwb.h(j2, j2, b2, i9);
                        } else {
                            i9 += r9e.a((String) object) + r9e.b(i14);
                        }
                    }
                    i7 += 3;
                    i5 = 1048575;
                    ymeVar = this;
                case 9:
                    if (ymeVar.l(rfeVar2, i7, i6, i8, i)) {
                        Object object2 = unsafe.getObject(rfeVar2, j4);
                        ooe v = ymeVar.v(i7);
                        ojd ojdVar = cpe.a;
                        b3 = r9e.b(i10 << 3);
                        b4 = ((h5e) object2).b(v);
                        i9 = gwb.h(b4, b4, b3, i9);
                        i7 += 3;
                        i5 = 1048575;
                        ymeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        ymeVar = this;
                    }
                case 10:
                    if (ymeVar.l(rfeVar2, i7, i6, i8, i)) {
                        o8e o8eVar = (o8e) unsafe.getObject(rfeVar2, j4);
                        b2 = r9e.b(i10 << 3);
                        j2 = o8eVar.j();
                        i9 = gwb.h(j2, j2, b2, i9);
                        i7 += 3;
                        i5 = 1048575;
                        ymeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        ymeVar = this;
                    }
                case 11:
                    if (ymeVar.l(rfeVar2, i7, i6, i8, i)) {
                        i9 = gwb.g(unsafe.getInt(rfeVar2, j4), r9e.b(i10 << 3), i9);
                    }
                    i7 += 3;
                    i5 = 1048575;
                    ymeVar = this;
                case 12:
                    if (ymeVar.l(rfeVar2, i7, i6, i8, i)) {
                        long j8 = unsafe.getInt(rfeVar2, j4);
                        b = r9e.b(i10 << 3);
                        c = r9e.c(j8);
                        i3 = c + b;
                        i9 += i3;
                        i7 += 3;
                        i5 = 1048575;
                        ymeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        ymeVar = this;
                    }
                case 13:
                    break;
                case 14:
                    break;
                case 15:
                    if (ymeVar.l(rfeVar2, i7, i6, i8, i)) {
                        int i15 = unsafe.getInt(rfeVar2, j4);
                        b5 = r9e.b(i10 << 3);
                        i2 = (i15 << 1) ^ (i15 >> 31);
                        i9 = gwb.g(i2, b5, i9);
                        i7 += 3;
                        i5 = 1048575;
                        ymeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        ymeVar = this;
                    }
                case 16:
                    if (ymeVar.l(rfeVar2, i7, i6, i8, i)) {
                        long j9 = unsafe.getLong(rfeVar2, j4);
                        b = r9e.b(i10 << 3);
                        c = r9e.c((j9 << 1) ^ (j9 >> 63));
                        i3 = c + b;
                        i9 += i3;
                        i7 += 3;
                        i5 = 1048575;
                        ymeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        ymeVar = this;
                    }
                case 17:
                    if (ymeVar.l(rfeVar2, i7, i6, i8, i)) {
                        i3 = r9e.r(i10, (h5e) unsafe.getObject(rfeVar2, j4), ymeVar.v(i7));
                        i9 += i3;
                        i7 += 3;
                        i5 = 1048575;
                        ymeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        ymeVar = this;
                    }
                case 18:
                    i3 = cpe.h(i10, (List) unsafe.getObject(rfeVar2, j4));
                    i9 += i3;
                    i7 += 3;
                    i5 = 1048575;
                    ymeVar = this;
                case 19:
                    i3 = cpe.g(i10, (List) unsafe.getObject(rfeVar2, j4));
                    i9 += i3;
                    i7 += 3;
                    i5 = 1048575;
                    ymeVar = this;
                case 20:
                    List list = (List) unsafe.getObject(rfeVar2, j4);
                    ojd ojdVar2 = cpe.a;
                    if (list.size() != 0) {
                        b6 = (r9e.b(i10 << 3) * list.size()) + cpe.j(list);
                        i9 += b6;
                        i7 += 3;
                        i5 = 1048575;
                        ymeVar = this;
                    }
                    b6 = 0;
                    i9 += b6;
                    i7 += 3;
                    i5 = 1048575;
                    ymeVar = this;
                case 21:
                    List list2 = (List) unsafe.getObject(rfeVar2, j4);
                    ojd ojdVar3 = cpe.a;
                    size = list2.size();
                    if (size != 0) {
                        n = cpe.n(list2);
                        b7 = r9e.b(i10 << 3);
                        b6 = (b7 * size) + n;
                        i9 += b6;
                        i7 += 3;
                        i5 = 1048575;
                        ymeVar = this;
                    }
                    b6 = 0;
                    i9 += b6;
                    i7 += 3;
                    i5 = 1048575;
                    ymeVar = this;
                case 22:
                    List list3 = (List) unsafe.getObject(rfeVar2, j4);
                    ojd ojdVar4 = cpe.a;
                    size = list3.size();
                    if (size != 0) {
                        n = cpe.i(list3);
                        b7 = r9e.b(i10 << 3);
                        b6 = (b7 * size) + n;
                        i9 += b6;
                        i7 += 3;
                        i5 = 1048575;
                        ymeVar = this;
                    }
                    b6 = 0;
                    i9 += b6;
                    i7 += 3;
                    i5 = 1048575;
                    ymeVar = this;
                case 23:
                    i3 = cpe.h(i10, (List) unsafe.getObject(rfeVar2, j4));
                    i9 += i3;
                    i7 += 3;
                    i5 = 1048575;
                    ymeVar = this;
                case 24:
                    i3 = cpe.g(i10, (List) unsafe.getObject(rfeVar2, j4));
                    i9 += i3;
                    i7 += 3;
                    i5 = 1048575;
                    ymeVar = this;
                case 25:
                    List list4 = (List) unsafe.getObject(rfeVar2, j4);
                    ojd ojdVar5 = cpe.a;
                    int size3 = list4.size();
                    i9 += size3 == 0 ? 0 : (r9e.b(i10 << 3) + 1) * size3;
                    i7 += 3;
                    i5 = 1048575;
                    ymeVar = this;
                case 26:
                    List list5 = (List) unsafe.getObject(rfeVar2, j4);
                    ojd ojdVar6 = cpe.a;
                    int size4 = list5.size();
                    if (size4 != 0) {
                        b6 = r9e.b(i10 << 3) * size4;
                        if (list5 instanceof vie) {
                            vie vieVar = (vie) list5;
                            for (int i16 = 0; i16 < size4; i16++) {
                                Object zza = vieVar.zza();
                                if (zza instanceof o8e) {
                                    int j10 = ((o8e) zza).j();
                                    b6 = gwb.g(j10, j10, b6);
                                } else {
                                    b6 = r9e.a((String) zza) + b6;
                                }
                            }
                        } else {
                            for (int i17 = 0; i17 < size4; i17++) {
                                Object obj = list5.get(i17);
                                if (obj instanceof o8e) {
                                    int j11 = ((o8e) obj).j();
                                    b6 = gwb.g(j11, j11, b6);
                                } else {
                                    b6 = r9e.a((String) obj) + b6;
                                }
                            }
                        }
                        i9 += b6;
                        i7 += 3;
                        i5 = 1048575;
                        ymeVar = this;
                    }
                    b6 = 0;
                    i9 += b6;
                    i7 += 3;
                    i5 = 1048575;
                    ymeVar = this;
                case 27:
                    List list6 = (List) unsafe.getObject(rfeVar2, j4);
                    ooe v2 = ymeVar.v(i7);
                    ojd ojdVar7 = cpe.a;
                    int size5 = list6.size();
                    if (size5 == 0) {
                        b8 = 0;
                    } else {
                        b8 = r9e.b(i10 << 3) * size5;
                        for (int i18 = 0; i18 < size5; i18++) {
                            int b13 = ((h5e) list6.get(i18)).b(v2);
                            b8 = gwb.g(b13, b13, b8);
                        }
                    }
                    i9 += b8;
                    i7 += 3;
                    i5 = 1048575;
                    ymeVar = this;
                case 28:
                    List list7 = (List) unsafe.getObject(rfeVar2, j4);
                    ojd ojdVar8 = cpe.a;
                    int size6 = list7.size();
                    if (size6 != 0) {
                        b6 = r9e.b(i10 << 3) * size6;
                        for (int i19 = 0; i19 < list7.size(); i19++) {
                            int j12 = ((o8e) list7.get(i19)).j();
                            b6 = gwb.g(j12, j12, b6);
                        }
                        i9 += b6;
                        i7 += 3;
                        i5 = 1048575;
                        ymeVar = this;
                    }
                    b6 = 0;
                    i9 += b6;
                    i7 += 3;
                    i5 = 1048575;
                    ymeVar = this;
                case 29:
                    List list8 = (List) unsafe.getObject(rfeVar2, j4);
                    ojd ojdVar9 = cpe.a;
                    size = list8.size();
                    if (size != 0) {
                        n = cpe.m(list8);
                        b7 = r9e.b(i10 << 3);
                        b6 = (b7 * size) + n;
                        i9 += b6;
                        i7 += 3;
                        i5 = 1048575;
                        ymeVar = this;
                    }
                    b6 = 0;
                    i9 += b6;
                    i7 += 3;
                    i5 = 1048575;
                    ymeVar = this;
                case ru7.S /* 30 */:
                    List list9 = (List) unsafe.getObject(rfeVar2, j4);
                    ojd ojdVar10 = cpe.a;
                    size = list9.size();
                    if (size != 0) {
                        n = cpe.f(list9);
                        b7 = r9e.b(i10 << 3);
                        b6 = (b7 * size) + n;
                        i9 += b6;
                        i7 += 3;
                        i5 = 1048575;
                        ymeVar = this;
                    }
                    b6 = 0;
                    i9 += b6;
                    i7 += 3;
                    i5 = 1048575;
                    ymeVar = this;
                case 31:
                    i3 = cpe.g(i10, (List) unsafe.getObject(rfeVar2, j4));
                    i9 += i3;
                    i7 += 3;
                    i5 = 1048575;
                    ymeVar = this;
                case 32:
                    i3 = cpe.h(i10, (List) unsafe.getObject(rfeVar2, j4));
                    i9 += i3;
                    i7 += 3;
                    i5 = 1048575;
                    ymeVar = this;
                case 33:
                    List list10 = (List) unsafe.getObject(rfeVar2, j4);
                    ojd ojdVar11 = cpe.a;
                    size = list10.size();
                    if (size != 0) {
                        n = cpe.k(list10);
                        b7 = r9e.b(i10 << 3);
                        b6 = (b7 * size) + n;
                        i9 += b6;
                        i7 += 3;
                        i5 = 1048575;
                        ymeVar = this;
                    }
                    b6 = 0;
                    i9 += b6;
                    i7 += 3;
                    i5 = 1048575;
                    ymeVar = this;
                case 34:
                    List list11 = (List) unsafe.getObject(rfeVar2, j4);
                    ojd ojdVar12 = cpe.a;
                    size = list11.size();
                    if (size != 0) {
                        n = cpe.l(list11);
                        b7 = r9e.b(i10 << 3);
                        b6 = (b7 * size) + n;
                        i9 += b6;
                        i7 += 3;
                        i5 = 1048575;
                        ymeVar = this;
                    }
                    b6 = 0;
                    i9 += b6;
                    i7 += 3;
                    i5 = 1048575;
                    ymeVar = this;
                case 35:
                    List list12 = (List) unsafe.getObject(rfeVar2, j4);
                    ojd ojdVar13 = cpe.a;
                    size2 = list12.size() << 3;
                    if (size2 > 0) {
                        b9 = r9e.b(i10 << 3);
                        i9 = gwb.h(size2, b9, size2, i9);
                        i7 += 3;
                        i5 = 1048575;
                        ymeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        ymeVar = this;
                    }
                case 36:
                    List list13 = (List) unsafe.getObject(rfeVar2, j4);
                    ojd ojdVar14 = cpe.a;
                    size2 = list13.size() << 2;
                    if (size2 > 0) {
                        b9 = r9e.b(i10 << 3);
                        i9 = gwb.h(size2, b9, size2, i9);
                        i7 += 3;
                        i5 = 1048575;
                        ymeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        ymeVar = this;
                    }
                case 37:
                    size2 = cpe.j((List) unsafe.getObject(rfeVar2, j4));
                    if (size2 > 0) {
                        b9 = r9e.b(i10 << 3);
                        i9 = gwb.h(size2, b9, size2, i9);
                        i7 += 3;
                        i5 = 1048575;
                        ymeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        ymeVar = this;
                    }
                case 38:
                    size2 = cpe.n((List) unsafe.getObject(rfeVar2, j4));
                    if (size2 > 0) {
                        b9 = r9e.b(i10 << 3);
                        i9 = gwb.h(size2, b9, size2, i9);
                        i7 += 3;
                        i5 = 1048575;
                        ymeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        ymeVar = this;
                    }
                case 39:
                    size2 = cpe.i((List) unsafe.getObject(rfeVar2, j4));
                    if (size2 > 0) {
                        b9 = r9e.b(i10 << 3);
                        i9 = gwb.h(size2, b9, size2, i9);
                        i7 += 3;
                        i5 = 1048575;
                        ymeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        ymeVar = this;
                    }
                case 40:
                    List list14 = (List) unsafe.getObject(rfeVar2, j4);
                    ojd ojdVar15 = cpe.a;
                    size2 = list14.size() << 3;
                    if (size2 > 0) {
                        b9 = r9e.b(i10 << 3);
                        i9 = gwb.h(size2, b9, size2, i9);
                        i7 += 3;
                        i5 = 1048575;
                        ymeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        ymeVar = this;
                    }
                case 41:
                    List list15 = (List) unsafe.getObject(rfeVar2, j4);
                    ojd ojdVar16 = cpe.a;
                    size2 = list15.size() << 2;
                    if (size2 > 0) {
                        b9 = r9e.b(i10 << 3);
                        i9 = gwb.h(size2, b9, size2, i9);
                        i7 += 3;
                        i5 = 1048575;
                        ymeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        ymeVar = this;
                    }
                case 42:
                    List list16 = (List) unsafe.getObject(rfeVar2, j4);
                    ojd ojdVar17 = cpe.a;
                    size2 = list16.size();
                    if (size2 > 0) {
                        b9 = r9e.b(i10 << 3);
                        i9 = gwb.h(size2, b9, size2, i9);
                        i7 += 3;
                        i5 = 1048575;
                        ymeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        ymeVar = this;
                    }
                case 43:
                    size2 = cpe.m((List) unsafe.getObject(rfeVar2, j4));
                    if (size2 > 0) {
                        b9 = r9e.b(i10 << 3);
                        i9 = gwb.h(size2, b9, size2, i9);
                        i7 += 3;
                        i5 = 1048575;
                        ymeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        ymeVar = this;
                    }
                case 44:
                    size2 = cpe.f((List) unsafe.getObject(rfeVar2, j4));
                    if (size2 > 0) {
                        b9 = r9e.b(i10 << 3);
                        i9 = gwb.h(size2, b9, size2, i9);
                        i7 += 3;
                        i5 = 1048575;
                        ymeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        ymeVar = this;
                    }
                case 45:
                    List list17 = (List) unsafe.getObject(rfeVar2, j4);
                    ojd ojdVar18 = cpe.a;
                    size2 = list17.size() << 2;
                    if (size2 > 0) {
                        b9 = r9e.b(i10 << 3);
                        i9 = gwb.h(size2, b9, size2, i9);
                        i7 += 3;
                        i5 = 1048575;
                        ymeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        ymeVar = this;
                    }
                case 46:
                    List list18 = (List) unsafe.getObject(rfeVar2, j4);
                    ojd ojdVar19 = cpe.a;
                    size2 = list18.size() << 3;
                    if (size2 > 0) {
                        b9 = r9e.b(i10 << 3);
                        i9 = gwb.h(size2, b9, size2, i9);
                        i7 += 3;
                        i5 = 1048575;
                        ymeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        ymeVar = this;
                    }
                case 47:
                    size2 = cpe.k((List) unsafe.getObject(rfeVar2, j4));
                    if (size2 > 0) {
                        b9 = r9e.b(i10 << 3);
                        i9 = gwb.h(size2, b9, size2, i9);
                        i7 += 3;
                        i5 = 1048575;
                        ymeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        ymeVar = this;
                    }
                case 48:
                    size2 = cpe.l((List) unsafe.getObject(rfeVar2, j4));
                    if (size2 > 0) {
                        b9 = r9e.b(i10 << 3);
                        i9 = gwb.h(size2, b9, size2, i9);
                        i7 += 3;
                        i5 = 1048575;
                        ymeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        ymeVar = this;
                    }
                case 49:
                    List list19 = (List) unsafe.getObject(rfeVar2, j4);
                    ooe v3 = ymeVar.v(i7);
                    ojd ojdVar20 = cpe.a;
                    int size7 = list19.size();
                    if (size7 == 0) {
                        i4 = 0;
                    } else {
                        i4 = 0;
                        for (int i20 = 0; i20 < size7; i20++) {
                            i4 += r9e.r(i10, (h5e) list19.get(i20), v3);
                        }
                    }
                    i9 += i4;
                    i7 += 3;
                    i5 = 1048575;
                    ymeVar = this;
                case 50:
                    ele eleVar = (ele) unsafe.getObject(rfeVar2, j4);
                    if (ymeVar.w(i7) != null) {
                        odc.d();
                        return 0;
                    }
                    if (eleVar.isEmpty()) {
                        continue;
                    } else {
                        Iterator it = eleVar.entrySet().iterator();
                        if (it.hasNext()) {
                            Map.Entry entry = (Map.Entry) it.next();
                            entry.getKey();
                            entry.getValue();
                            throw null;
                        }
                    }
                    i7 += 3;
                    i5 = 1048575;
                    ymeVar = this;
                case ru7.n0 /* 51 */:
                    if (!ymeVar.n(i10, i7, rfeVar2)) {
                        i7 += 3;
                        i5 = 1048575;
                        ymeVar = this;
                    }
                    i9 = gwb.g(i10 << 3, 8, i9);
                    i7 += 3;
                    i5 = 1048575;
                    ymeVar = this;
                case ru7.o0 /* 52 */:
                    if (!ymeVar.n(i10, i7, rfeVar2)) {
                        i7 += 3;
                        i5 = 1048575;
                        ymeVar = this;
                    }
                    i9 = gwb.g(i10 << 3, 4, i9);
                    i7 += 3;
                    i5 = 1048575;
                    ymeVar = this;
                case ru7.p0 /* 53 */:
                    if (ymeVar.n(i10, i7, rfeVar2)) {
                        long t = t(j4, rfeVar2);
                        b10 = r9e.b(i10 << 3);
                        c2 = r9e.c(t);
                        i3 = c2 + b10;
                        i9 += i3;
                        i7 += 3;
                        i5 = 1048575;
                        ymeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        ymeVar = this;
                    }
                case ru7.q0 /* 54 */:
                    if (ymeVar.n(i10, i7, rfeVar2)) {
                        long t2 = t(j4, rfeVar2);
                        b10 = r9e.b(i10 << 3);
                        c2 = r9e.c(t2);
                        i3 = c2 + b10;
                        i9 += i3;
                        i7 += 3;
                        i5 = 1048575;
                        ymeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        ymeVar = this;
                    }
                case ru7.r0 /* 55 */:
                    if (ymeVar.n(i10, i7, rfeVar2)) {
                        long p = p(j4, rfeVar2);
                        b10 = r9e.b(i10 << 3);
                        c2 = r9e.c(p);
                        i3 = c2 + b10;
                        i9 += i3;
                        i7 += 3;
                        i5 = 1048575;
                        ymeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        ymeVar = this;
                    }
                case 56:
                    if (!ymeVar.n(i10, i7, rfeVar2)) {
                        i7 += 3;
                        i5 = 1048575;
                        ymeVar = this;
                    }
                    i9 = gwb.g(i10 << 3, 8, i9);
                    i7 += 3;
                    i5 = 1048575;
                    ymeVar = this;
                case ru7.t0 /* 57 */:
                    if (!ymeVar.n(i10, i7, rfeVar2)) {
                        i7 += 3;
                        i5 = 1048575;
                        ymeVar = this;
                    }
                    i9 = gwb.g(i10 << 3, 4, i9);
                    i7 += 3;
                    i5 = 1048575;
                    ymeVar = this;
                case ru7.u0 /* 58 */:
                    if (ymeVar.n(i10, i7, rfeVar2)) {
                        i9 = gwb.g(i10 << 3, 1, i9);
                    }
                    i7 += 3;
                    i5 = 1048575;
                    ymeVar = this;
                case ru7.v0 /* 59 */:
                    if (ymeVar.n(i10, i7, rfeVar2)) {
                        int i21 = i10 << 3;
                        Object object3 = unsafe.getObject(rfeVar2, j4);
                        if (object3 instanceof o8e) {
                            b11 = r9e.b(i21);
                            j3 = ((o8e) object3).j();
                            i9 = gwb.h(j3, j3, b11, i9);
                            i7 += 3;
                            i5 = 1048575;
                            ymeVar = this;
                        } else {
                            i3 = r9e.a((String) object3) + r9e.b(i21);
                            i9 += i3;
                            i7 += 3;
                            i5 = 1048575;
                            ymeVar = this;
                        }
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        ymeVar = this;
                    }
                case ru7.w0 /* 60 */:
                    if (ymeVar.n(i10, i7, rfeVar2)) {
                        Object object4 = unsafe.getObject(rfeVar2, j4);
                        ooe v4 = ymeVar.v(i7);
                        ojd ojdVar21 = cpe.a;
                        b3 = r9e.b(i10 << 3);
                        b4 = ((h5e) object4).b(v4);
                        i9 = gwb.h(b4, b4, b3, i9);
                        i7 += 3;
                        i5 = 1048575;
                        ymeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        ymeVar = this;
                    }
                case ru7.x0 /* 61 */:
                    if (ymeVar.n(i10, i7, rfeVar2)) {
                        o8e o8eVar2 = (o8e) unsafe.getObject(rfeVar2, j4);
                        b11 = r9e.b(i10 << 3);
                        j3 = o8eVar2.j();
                        i9 = gwb.h(j3, j3, b11, i9);
                        i7 += 3;
                        i5 = 1048575;
                        ymeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        ymeVar = this;
                    }
                case ru7.y0 /* 62 */:
                    if (ymeVar.n(i10, i7, rfeVar2)) {
                        i2 = p(j4, rfeVar2);
                        b5 = r9e.b(i10 << 3);
                        i9 = gwb.g(i2, b5, i9);
                        i7 += 3;
                        i5 = 1048575;
                        ymeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        ymeVar = this;
                    }
                case ru7.z0 /* 63 */:
                    if (ymeVar.n(i10, i7, rfeVar2)) {
                        long p2 = p(j4, rfeVar2);
                        b10 = r9e.b(i10 << 3);
                        c2 = r9e.c(p2);
                        i3 = c2 + b10;
                        i9 += i3;
                        i7 += 3;
                        i5 = 1048575;
                        ymeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        ymeVar = this;
                    }
                case 64:
                    if (!ymeVar.n(i10, i7, rfeVar2)) {
                        i7 += 3;
                        i5 = 1048575;
                        ymeVar = this;
                    }
                    i9 = gwb.g(i10 << 3, 4, i9);
                    i7 += 3;
                    i5 = 1048575;
                    ymeVar = this;
                case 65:
                    if (!ymeVar.n(i10, i7, rfeVar2)) {
                        i7 += 3;
                        i5 = 1048575;
                        ymeVar = this;
                    }
                    i9 = gwb.g(i10 << 3, 8, i9);
                    i7 += 3;
                    i5 = 1048575;
                    ymeVar = this;
                case ru7.C0 /* 66 */:
                    if (ymeVar.n(i10, i7, rfeVar2)) {
                        int p3 = p(j4, rfeVar2);
                        i9 = gwb.g((p3 << 1) ^ (p3 >> 31), r9e.b(i10 << 3), i9);
                    }
                    i7 += 3;
                    i5 = 1048575;
                    ymeVar = this;
                case ru7.D0 /* 67 */:
                    if (ymeVar.n(i10, i7, rfeVar2)) {
                        long t3 = t(j4, rfeVar2);
                        b10 = r9e.b(i10 << 3);
                        c2 = r9e.c((t3 << 1) ^ (t3 >> 63));
                        i3 = c2 + b10;
                        i9 += i3;
                        i7 += 3;
                        i5 = 1048575;
                        ymeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        ymeVar = this;
                    }
                case ru7.E0 /* 68 */:
                    if (ymeVar.n(i10, i7, rfeVar2)) {
                        i3 = r9e.r(i10, (h5e) unsafe.getObject(rfeVar2, j4), ymeVar.v(i7));
                        i9 += i3;
                        i7 += 3;
                        i5 = 1048575;
                        ymeVar = this;
                    } else {
                        i7 += 3;
                        i5 = 1048575;
                        ymeVar = this;
                    }
                default:
                    i7 += 3;
                    i5 = 1048575;
                    ymeVar = this;
            }
        }
    }

    public final void g(int i, Object obj, Object obj2) {
        if (k(i, obj2)) {
            long s = s(i) & 1048575;
            Unsafe unsafe = k;
            Object object = unsafe.getObject(obj2, s);
            if (object == null) {
                t8d.f(this.a[i], obj2);
                return;
            }
            ooe v = v(i);
            if (!k(i, obj)) {
                if (m(object)) {
                    rfe zze = v.zze();
                    v.zzg(zze, object);
                    unsafe.putObject(obj, s, zze);
                } else {
                    unsafe.putObject(obj, s, object);
                }
                i(i, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, s);
            if (!m(object2)) {
                rfe zze2 = v.zze();
                v.zzg(zze2, object2);
                unsafe.putObject(obj, s, zze2);
                object2 = zze2;
            }
            v.zzg(object2, object);
        }
    }

    public final void h(int i, Object obj, Object obj2) {
        int[] iArr = this.a;
        int i2 = iArr[i];
        if (n(i2, i, obj2)) {
            long s = s(i) & 1048575;
            Unsafe unsafe = k;
            Object object = unsafe.getObject(obj2, s);
            if (object == null) {
                t8d.f(iArr[i], obj2);
                return;
            }
            ooe v = v(i);
            if (!n(i2, i, obj)) {
                if (m(object)) {
                    rfe zze = v.zze();
                    v.zzg(zze, object);
                    unsafe.putObject(obj, s, zze);
                } else {
                    unsafe.putObject(obj, s, object);
                }
                ate.h(obj, iArr[i + 2] & 1048575, i2);
                return;
            }
            Object object2 = unsafe.getObject(obj, s);
            if (!m(object2)) {
                rfe zze2 = v.zze();
                v.zzg(zze2, object2);
                unsafe.putObject(obj, s, zze2);
                object2 = zze2;
            }
            v.zzg(object2, object);
        }
    }

    public final void i(int i, Object obj) {
        int i2 = this.a[i + 2];
        long j2 = 1048575 & i2;
        if (j2 == 1048575) {
            return;
        }
        ate.h(obj, j2, ate.e(obj, j2) | (1 << (i2 >>> 20)));
    }

    public final boolean j(rfe rfeVar, rfe rfeVar2, int i) {
        return k(i, rfeVar) == k(i, rfeVar2);
    }

    public final boolean k(int i, Object obj) {
        int i2 = this.a[i + 2];
        long j2 = i2 & 1048575;
        if (j2 != 1048575) {
            return (ate.e(obj, j2) & (1 << (i2 >>> 20))) != 0;
        }
        int s = s(i);
        long j3 = 1048575 & s;
        switch (r(s)) {
            case 0:
                if (Double.doubleToRawLongBits(ate.c.k(obj, j3)) != 0) {
                }
                break;
            case 1:
                if (Float.floatToRawIntBits(ate.c.p(obj, j3)) != 0) {
                }
                break;
            case 2:
                if (ate.f(obj, j3) != 0) {
                }
                break;
            case 3:
                if (ate.f(obj, j3) != 0) {
                }
                break;
            case 4:
                if (ate.e(obj, j3) != 0) {
                }
                break;
            case 5:
                if (ate.f(obj, j3) != 0) {
                }
                break;
            case 6:
                if (ate.e(obj, j3) != 0) {
                }
                break;
            case 7:
                break;
            case 8:
                Object g = ate.g(obj, j3);
                if (!(g instanceof String)) {
                    if (!(g instanceof o8e)) {
                        dc8.i();
                        break;
                    } else if (!o8e.c.equals(g)) {
                    }
                } else if (!((String) g).isEmpty()) {
                }
                break;
            case 9:
                if (ate.g(obj, j3) != null) {
                }
                break;
            case 10:
                if (!o8e.c.equals(ate.g(obj, j3))) {
                }
                break;
            case 11:
                if (ate.e(obj, j3) != 0) {
                }
                break;
            case 12:
                if (ate.e(obj, j3) != 0) {
                }
                break;
            case 13:
                if (ate.e(obj, j3) != 0) {
                }
                break;
            case 14:
                if (ate.f(obj, j3) != 0) {
                }
                break;
            case 15:
                if (ate.e(obj, j3) != 0) {
                }
                break;
            case 16:
                if (ate.f(obj, j3) != 0) {
                }
                break;
            case 17:
                if (ate.g(obj, j3) != null) {
                }
                break;
            default:
                dc8.i();
                break;
        }
        return false;
    }

    public final boolean l(Object obj, int i, int i2, int i3, int i4) {
        return i2 == 1048575 ? k(i, obj) : (i3 & i4) != 0;
    }

    public final boolean n(int i, int i2, Object obj) {
        return ate.e(obj, (long) (this.a[i2 + 2] & 1048575)) == i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:529:0x030f, code lost:
    
        t8d.l("Protocol message had invalid UTF-8.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:530:0x0314, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0d6b, code lost:
    
        if (r2 == 1048575) goto L549;
     */
    /* JADX WARN: Code restructure failed: missing block: B:562:0x0376, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0d6d, code lost:
    
        r10.putInt(r8, r2, r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:577:0x02bb, code lost:
    
        t8d.l("Protocol message had invalid UTF-8.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:578:0x02c0, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0d71, code lost:
    
        r3 = r37.g;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0d77, code lost:
    
        if (r3 >= r37.h) goto L683;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0d79, code lost:
    
        r4 = r37.f[r3];
        r6 = r30[r4];
        r6 = ate.g(r8, s(r4) & 1048575);
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0d8d, code lost:
    
        if (r6 == null) goto L684;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0d93, code lost:
    
        if (u(r4) != null) goto L682;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0d98, code lost:
    
        r6 = (ele) r6;
        w(r4).getClass();
        odc.d();
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0da6, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0d95, code lost:
    
        r3 = r3 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0dab, code lost:
    
        if (r0 != 0) goto L564;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0dad, code lost:
    
        if (r1 == r5) goto L566;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0daf, code lost:
    
        t8d.l("Failed to parse the message.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0db2, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0db7, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0db3, code lost:
    
        if (r1 > r5) goto L567;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0db5, code lost:
    
        if (r14 != r0) goto L567;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0db8, code lost:
    
        t8d.l("Failed to parse the message.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0dbb, code lost:
    
        return 0;
     */
    /* JADX WARN: Removed duplicated region for block: B:369:0x0d12 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:371:0x0d20 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x09c7 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x09d8 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:512:0x0275  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int o(Object obj, byte[] bArr, int i, int i2, int i3, lr6 lr6Var) {
        int i4;
        Unsafe unsafe;
        int[] iArr;
        Object obj2;
        int i5;
        int q;
        int i6;
        int i7;
        vre vreVar;
        lr6 lr6Var2;
        int i8;
        byte[] bArr2;
        int i9;
        int i10;
        int i11;
        int i12;
        byte[] bArr3;
        lr6 lr6Var3;
        int i13;
        int i14;
        int i15;
        int i16;
        Unsafe unsafe2;
        lr6 lr6Var4;
        Object obj3;
        Unsafe unsafe3;
        int i17;
        byte[] bArr4;
        lr6 lr6Var5;
        Object obj4;
        Unsafe unsafe4;
        int i18;
        int i19;
        int a;
        int f;
        int i20;
        int i21;
        int i22;
        int i23;
        ele eleVar;
        int i24;
        int i25;
        int i26;
        int i27;
        byte[] bArr5;
        lr6 lr6Var6;
        int i28;
        int a2;
        int f2;
        int i29;
        int i30;
        int i31;
        int d;
        int f3;
        int f4;
        int h;
        pge pgeVar;
        int i32;
        int i33;
        n4e n4eVar;
        int i34;
        yme ymeVar = this;
        Object obj5 = obj;
        byte[] bArr6 = bArr;
        int i35 = i2;
        lr6 lr6Var7 = lr6Var;
        if (!m(obj5)) {
            ih6.i("Mutating immutable message: ".concat(String.valueOf(obj5)));
            return 0;
        }
        int i36 = i;
        int i37 = -1;
        int i38 = 0;
        int i39 = 1048575;
        int i40 = 0;
        int i41 = 0;
        while (true) {
            int[] iArr2 = ymeVar.a;
            Unsafe unsafe5 = k;
            if (i36 < i35) {
                int i42 = i36 + 1;
                int i43 = bArr6[i36];
                if (i43 < 0) {
                    i42 = gff.g(i43, bArr6, i42, lr6Var7);
                    i43 = lr6Var7.b;
                }
                int i44 = i42;
                i41 = i43;
                int i45 = i41 >>> 3;
                int i46 = ymeVar.d;
                int i47 = ymeVar.c;
                if (i45 > i37) {
                    q = (i45 < i47 || i45 > i46) ? -1 : ymeVar.q(i45, i38 / 3);
                } else {
                    q = (i45 < i47 || i45 > i46) ? -1 : ymeVar.q(i45, 0);
                }
                vre vreVar2 = vre.f;
                if (q == -1) {
                    i4 = i3;
                    i6 = i39;
                    i7 = i40;
                    unsafe = unsafe5;
                    vreVar = vreVar2;
                    iArr = iArr2;
                    i38 = 0;
                    lr6Var2 = lr6Var;
                    i8 = i45;
                    obj2 = obj5;
                    bArr2 = bArr6;
                    i9 = i44;
                    i10 = i41;
                } else {
                    int i48 = i41 & 7;
                    int i49 = iArr2[q + 1];
                    int r = r(i49);
                    long j2 = i49 & 1048575;
                    Unsafe unsafe6 = k;
                    String str = "";
                    if (r <= 17) {
                        int i50 = iArr2[q + 2];
                        int i51 = 1 << (i50 >>> 20);
                        int i52 = i50 & 1048575;
                        if (i52 != i39) {
                            int i53 = 1048575;
                            i11 = i48;
                            if (i39 != 1048575) {
                                unsafe5.putInt(obj5, i39, i40);
                                i53 = 1048575;
                            }
                            i12 = i52;
                            i40 = i52 == i53 ? 0 : unsafe5.getInt(obj5, i52);
                        } else {
                            i11 = i48;
                            i12 = i39;
                        }
                        switch (r) {
                            case 0:
                                bArr3 = bArr;
                                lr6Var3 = lr6Var;
                                unsafe = unsafe5;
                                i13 = i44;
                                i14 = i41;
                                i15 = i45;
                                i16 = i40;
                                if (i11 != 1) {
                                    i4 = i3;
                                    bArr2 = bArr3;
                                    i9 = i13;
                                    vreVar = vreVar2;
                                    iArr = iArr2;
                                    i7 = i16;
                                    i10 = i14;
                                    i6 = i12;
                                    obj2 = obj5;
                                    lr6Var2 = lr6Var3;
                                    i38 = q;
                                    i8 = i15;
                                    break;
                                } else {
                                    ate.c.v(obj5, j2, Double.longBitsToDouble(gff.l(i13, bArr3)));
                                    i35 = i2;
                                    lr6Var7 = lr6Var3;
                                    bArr6 = bArr3;
                                    i36 = i13 + 8;
                                    i40 = i16 | i51;
                                    i38 = q;
                                    i37 = i15;
                                    i41 = i14;
                                    i39 = i12;
                                }
                            case 1:
                                bArr3 = bArr;
                                lr6Var3 = lr6Var;
                                unsafe = unsafe5;
                                i13 = i44;
                                i14 = i41;
                                i15 = i45;
                                i16 = i40;
                                if (i11 != 5) {
                                    i4 = i3;
                                    bArr2 = bArr3;
                                    i9 = i13;
                                    vreVar = vreVar2;
                                    iArr = iArr2;
                                    i7 = i16;
                                    i10 = i14;
                                    i6 = i12;
                                    obj2 = obj5;
                                    lr6Var2 = lr6Var3;
                                    i38 = q;
                                    i8 = i15;
                                    break;
                                } else {
                                    i36 = i13 + 4;
                                    i40 = i16 | i51;
                                    ate.c.w(obj5, j2, Float.intBitsToFloat(gff.b(bArr3, i13)));
                                    i35 = i2;
                                    lr6Var7 = lr6Var3;
                                    bArr6 = bArr3;
                                    i38 = q;
                                    i37 = i15;
                                    i41 = i14;
                                    i39 = i12;
                                }
                            case 2:
                            case 3:
                                bArr3 = bArr;
                                lr6Var3 = lr6Var;
                                unsafe2 = unsafe5;
                                i13 = i44;
                                i14 = i41;
                                i15 = i45;
                                i16 = i40;
                                if (i11 != 0) {
                                    unsafe = unsafe2;
                                    i4 = i3;
                                    bArr2 = bArr3;
                                    i9 = i13;
                                    vreVar = vreVar2;
                                    iArr = iArr2;
                                    i7 = i16;
                                    i10 = i14;
                                    i6 = i12;
                                    obj2 = obj5;
                                    lr6Var2 = lr6Var3;
                                    i38 = q;
                                    i8 = i15;
                                    break;
                                } else {
                                    i40 = i16 | i51;
                                    int i54 = gff.i(bArr3, i13, lr6Var3);
                                    unsafe2.putLong(obj5, j2, lr6Var3.a);
                                    i35 = i2;
                                    lr6Var7 = lr6Var3;
                                    bArr6 = bArr3;
                                    i36 = i54;
                                    i38 = q;
                                    i37 = i15;
                                    i41 = i14;
                                    i39 = i12;
                                }
                            case 4:
                            case 11:
                                bArr3 = bArr;
                                lr6Var3 = lr6Var;
                                unsafe2 = unsafe5;
                                i13 = i44;
                                i14 = i41;
                                i15 = i45;
                                i16 = i40;
                                if (i11 != 0) {
                                    unsafe = unsafe2;
                                    i4 = i3;
                                    bArr2 = bArr3;
                                    i9 = i13;
                                    vreVar = vreVar2;
                                    iArr = iArr2;
                                    i7 = i16;
                                    i10 = i14;
                                    i6 = i12;
                                    obj2 = obj5;
                                    lr6Var2 = lr6Var3;
                                    i38 = q;
                                    i8 = i15;
                                    break;
                                } else {
                                    i40 = i16 | i51;
                                    int f5 = gff.f(bArr3, i13, lr6Var3);
                                    unsafe2.putInt(obj5, j2, lr6Var3.b);
                                    i36 = f5;
                                    lr6Var7 = lr6Var3;
                                    bArr6 = bArr3;
                                    i38 = q;
                                    i37 = i15;
                                    i41 = i14;
                                    i39 = i12;
                                    i35 = i2;
                                }
                            case 5:
                            case 14:
                                bArr3 = bArr;
                                Object obj6 = obj5;
                                i13 = i44;
                                i14 = i41;
                                i15 = i45;
                                i16 = i40;
                                if (i11 != 1) {
                                    lr6Var3 = lr6Var;
                                    unsafe2 = unsafe5;
                                    obj5 = obj6;
                                    unsafe = unsafe2;
                                    i4 = i3;
                                    bArr2 = bArr3;
                                    i9 = i13;
                                    vreVar = vreVar2;
                                    iArr = iArr2;
                                    i7 = i16;
                                    i10 = i14;
                                    i6 = i12;
                                    obj2 = obj5;
                                    lr6Var2 = lr6Var3;
                                    i38 = q;
                                    i8 = i15;
                                    break;
                                } else {
                                    obj5 = obj6;
                                    unsafe5.putLong(obj5, j2, gff.l(i13, bArr3));
                                    i35 = i2;
                                    lr6Var7 = lr6Var;
                                    bArr6 = bArr3;
                                    i38 = q;
                                    i36 = i13 + 8;
                                    i37 = i15;
                                    i40 = i16 | i51;
                                    i41 = i14;
                                    i39 = i12;
                                }
                            case 6:
                            case 13:
                                bArr3 = bArr;
                                lr6Var4 = lr6Var;
                                obj3 = obj5;
                                unsafe3 = unsafe5;
                                i13 = i44;
                                i14 = i41;
                                i15 = i45;
                                i16 = i40;
                                if (i11 != 5) {
                                    unsafe = unsafe3;
                                    obj5 = obj3;
                                    lr6Var3 = lr6Var4;
                                    i4 = i3;
                                    bArr2 = bArr3;
                                    i9 = i13;
                                    vreVar = vreVar2;
                                    iArr = iArr2;
                                    i7 = i16;
                                    i10 = i14;
                                    i6 = i12;
                                    obj2 = obj5;
                                    lr6Var2 = lr6Var3;
                                    i38 = q;
                                    i8 = i15;
                                    break;
                                } else {
                                    unsafe3.putInt(obj3, j2, gff.b(bArr3, i13));
                                    i35 = i2;
                                    lr6Var7 = lr6Var4;
                                    i36 = i13 + 4;
                                    i40 = i16 | i51;
                                    obj5 = obj3;
                                    bArr6 = bArr3;
                                    i38 = q;
                                    i37 = i15;
                                    i41 = i14;
                                    i39 = i12;
                                }
                            case 7:
                                bArr3 = bArr;
                                lr6Var4 = lr6Var;
                                obj3 = obj5;
                                unsafe3 = unsafe5;
                                i13 = i44;
                                i14 = i41;
                                i15 = i45;
                                i16 = i40;
                                if (i11 != 0) {
                                    unsafe = unsafe3;
                                    obj5 = obj3;
                                    lr6Var3 = lr6Var4;
                                    i4 = i3;
                                    bArr2 = bArr3;
                                    i9 = i13;
                                    vreVar = vreVar2;
                                    iArr = iArr2;
                                    i7 = i16;
                                    i10 = i14;
                                    i6 = i12;
                                    obj2 = obj5;
                                    lr6Var2 = lr6Var3;
                                    i38 = q;
                                    i8 = i15;
                                    break;
                                } else {
                                    int i55 = i16 | i51;
                                    int i56 = gff.i(bArr3, i13, lr6Var4);
                                    ate.c.s(obj3, j2, lr6Var4.a != 0);
                                    i35 = i2;
                                    lr6Var7 = lr6Var4;
                                    i40 = i55;
                                    i36 = i56;
                                    obj5 = obj3;
                                    bArr6 = bArr3;
                                    i38 = q;
                                    i37 = i15;
                                    i41 = i14;
                                    i39 = i12;
                                }
                            case 8:
                                bArr3 = bArr;
                                lr6Var4 = lr6Var;
                                obj3 = obj5;
                                unsafe3 = unsafe5;
                                i13 = i44;
                                i14 = i41;
                                i15 = i45;
                                i16 = i40;
                                if (i11 != 2) {
                                    unsafe = unsafe3;
                                    obj5 = obj3;
                                    lr6Var3 = lr6Var4;
                                    i4 = i3;
                                    bArr2 = bArr3;
                                    i9 = i13;
                                    vreVar = vreVar2;
                                    iArr = iArr2;
                                    i7 = i16;
                                    i10 = i14;
                                    i6 = i12;
                                    obj2 = obj5;
                                    lr6Var2 = lr6Var3;
                                    i38 = q;
                                    i8 = i15;
                                    break;
                                } else {
                                    if ((i49 & TLObject.FLAG_29) != 0) {
                                        int i57 = i16 | i51;
                                        int f6 = gff.f(bArr3, i13, lr6Var4);
                                        int i58 = lr6Var4.b;
                                        if (i58 < 0) {
                                            t8d.l("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                            return 0;
                                        }
                                        if (i58 == 0) {
                                            lr6Var4.d = "";
                                            i21 = i57;
                                        } else {
                                            int i59 = pte.a;
                                            int length = bArr3.length;
                                            if ((f6 | i58 | ((length - f6) - i58)) < 0) {
                                                throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(length), Integer.valueOf(f6), Integer.valueOf(i58)));
                                            }
                                            int i60 = f6 + i58;
                                            char[] cArr = new char[i58];
                                            int i61 = 0;
                                            while (f6 < i60) {
                                                byte b = bArr3[f6];
                                                if (b >= 0) {
                                                    f6++;
                                                    cArr[i61] = (char) b;
                                                    i61++;
                                                } else {
                                                    while (f6 < i60) {
                                                        int i62 = f6 + 1;
                                                        byte b2 = bArr3[f6];
                                                        if (b2 >= 0) {
                                                            cArr[i61] = (char) b2;
                                                            i61++;
                                                            f6 = i62;
                                                            while (f6 < i60) {
                                                                byte b3 = bArr3[f6];
                                                                if (b3 >= 0) {
                                                                    f6++;
                                                                    cArr[i61] = (char) b3;
                                                                    i61++;
                                                                }
                                                            }
                                                        } else {
                                                            int i63 = i57;
                                                            if (b2 >= -32) {
                                                                int i64 = i60;
                                                                if (b2 < -16) {
                                                                    if (i62 >= i64 - 1) {
                                                                        t8d.l("Protocol message had invalid UTF-8.");
                                                                        return 0;
                                                                    }
                                                                    int i65 = i61 + 1;
                                                                    int i66 = f6 + 2;
                                                                    byte b4 = bArr3[i62];
                                                                    f6 += 3;
                                                                    byte b5 = bArr3[i66];
                                                                    if (!ggf.a(b4)) {
                                                                        if (b2 == -32) {
                                                                            if (b4 < -96) {
                                                                                break;
                                                                            } else {
                                                                                b2 = -32;
                                                                            }
                                                                        }
                                                                        if (b2 == -19) {
                                                                            if (b4 >= -96) {
                                                                                break;
                                                                            } else {
                                                                                b2 = -19;
                                                                            }
                                                                        }
                                                                        if (ggf.a(b5)) {
                                                                            break;
                                                                        } else {
                                                                            cArr[i61] = (char) (((b2 & 15) << 12) | ((b4 & 63) << 6) | (b5 & 63));
                                                                            i60 = i64;
                                                                            i57 = i63;
                                                                            i61 = i65;
                                                                        }
                                                                    } else {
                                                                        break;
                                                                    }
                                                                } else {
                                                                    if (i62 >= i64 - 2) {
                                                                        t8d.l("Protocol message had invalid UTF-8.");
                                                                        return 0;
                                                                    }
                                                                    byte b6 = bArr3[i62];
                                                                    int i67 = f6 + 3;
                                                                    byte b7 = bArr3[f6 + 2];
                                                                    f6 += 4;
                                                                    byte b8 = bArr3[i67];
                                                                    if (!ggf.a(b6) && (((b6 + 112) + (b2 << 28)) >> 30) == 0 && !ggf.a(b7) && !ggf.a(b8)) {
                                                                        int i68 = ((b2 & 7) << 18) | ((b6 & 63) << 12) | ((b7 & 63) << 6) | (b8 & 63);
                                                                        cArr[i61] = (char) ((i68 >>> 10) + 55232);
                                                                        cArr[i61 + 1] = (char) ((i68 & 1023) + 56320);
                                                                        i61 += 2;
                                                                        i60 = i64;
                                                                    }
                                                                }
                                                            } else {
                                                                if (i62 >= i60) {
                                                                    t8d.l("Protocol message had invalid UTF-8.");
                                                                    return 0;
                                                                }
                                                                int i69 = i61 + 1;
                                                                f6 += 2;
                                                                byte b9 = bArr3[i62];
                                                                int i70 = i60;
                                                                if (b2 >= -62 && !ggf.a(b9)) {
                                                                    cArr[i61] = (char) (((b2 & 31) << 6) | (b9 & 63));
                                                                    i60 = i70;
                                                                    i61 = i69;
                                                                }
                                                            }
                                                            i57 = i63;
                                                        }
                                                    }
                                                    int i71 = i60;
                                                    i21 = i57;
                                                    str = new String(cArr, 0, i61);
                                                    lr6Var4.d = str;
                                                    f6 = i71;
                                                }
                                            }
                                            while (f6 < i60) {
                                            }
                                            int i712 = i60;
                                            i21 = i57;
                                            str = new String(cArr, 0, i61);
                                            lr6Var4.d = str;
                                            f6 = i712;
                                        }
                                        f = f6;
                                        i20 = i21;
                                    } else {
                                        f = gff.f(bArr3, i13, lr6Var4);
                                        int i72 = lr6Var4.b;
                                        if (i72 < 0) {
                                            t8d.l("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                            return 0;
                                        }
                                        i20 = i16 | i51;
                                        if (i72 == 0) {
                                            lr6Var4.d = "";
                                        } else {
                                            str = new String(bArr3, f, i72, wge.a);
                                            lr6Var4.d = str;
                                            f += i72;
                                        }
                                    }
                                    unsafe3.putObject(obj3, j2, str);
                                    i35 = i2;
                                    i40 = i20;
                                    obj5 = obj3;
                                    bArr6 = bArr3;
                                    i38 = q;
                                    i39 = i12;
                                    lr6Var7 = lr6Var4;
                                    i36 = f;
                                    i37 = i15;
                                    i41 = i14;
                                }
                                break;
                            case 9:
                                Object obj7 = obj5;
                                i17 = i40;
                                if (i11 != 2) {
                                    bArr3 = bArr;
                                    i13 = i44;
                                    unsafe = unsafe5;
                                    obj5 = obj7;
                                    i14 = i41;
                                    i15 = i45;
                                    lr6Var3 = lr6Var;
                                    i16 = i17;
                                    i4 = i3;
                                    bArr2 = bArr3;
                                    i9 = i13;
                                    vreVar = vreVar2;
                                    iArr = iArr2;
                                    i7 = i16;
                                    i10 = i14;
                                    i6 = i12;
                                    obj2 = obj5;
                                    lr6Var2 = lr6Var3;
                                    i38 = q;
                                    i8 = i15;
                                    break;
                                } else {
                                    i40 = i17 | i51;
                                    Object x = ymeVar.x(q, obj7);
                                    lr6Var7 = lr6Var;
                                    int k2 = gff.k(x, ymeVar.v(q), bArr, i44, i2, lr6Var7);
                                    unsafe6.putObject(obj, ymeVar.s(q) & 1048575, x);
                                    ymeVar.i(q, obj);
                                    i35 = i2;
                                    i36 = k2;
                                    obj5 = obj;
                                    bArr6 = bArr;
                                    i38 = q;
                                    i37 = i45;
                                    i39 = i12;
                                }
                            case 10:
                                bArr4 = bArr;
                                lr6Var5 = lr6Var;
                                obj4 = obj5;
                                i17 = i40;
                                unsafe4 = unsafe5;
                                i18 = i44;
                                if (i11 != 2) {
                                    lr6 lr6Var8 = lr6Var5;
                                    bArr3 = bArr4;
                                    lr6Var3 = lr6Var8;
                                    unsafe = unsafe4;
                                    i13 = i18;
                                    i14 = i41;
                                    i15 = i45;
                                    obj5 = obj4;
                                    i16 = i17;
                                    i4 = i3;
                                    bArr2 = bArr3;
                                    i9 = i13;
                                    vreVar = vreVar2;
                                    iArr = iArr2;
                                    i7 = i16;
                                    i10 = i14;
                                    i6 = i12;
                                    obj2 = obj5;
                                    lr6Var2 = lr6Var3;
                                    i38 = q;
                                    i8 = i15;
                                    break;
                                } else {
                                    i19 = i17 | i51;
                                    a = gff.a(bArr4, i18, lr6Var5);
                                    unsafe4.putObject(obj4, j2, lr6Var5.d);
                                    i35 = i2;
                                    obj5 = obj4;
                                    i36 = a;
                                    i40 = i19;
                                    bArr6 = bArr4;
                                    lr6Var7 = lr6Var5;
                                    i38 = q;
                                    i37 = i45;
                                    i39 = i12;
                                }
                            case 12:
                                bArr4 = bArr;
                                lr6Var5 = lr6Var;
                                obj4 = obj5;
                                i17 = i40;
                                unsafe4 = unsafe5;
                                i18 = i44;
                                if (i11 != 0) {
                                    lr6 lr6Var82 = lr6Var5;
                                    bArr3 = bArr4;
                                    lr6Var3 = lr6Var82;
                                    unsafe = unsafe4;
                                    i13 = i18;
                                    i14 = i41;
                                    i15 = i45;
                                    obj5 = obj4;
                                    i16 = i17;
                                    i4 = i3;
                                    bArr2 = bArr3;
                                    i9 = i13;
                                    vreVar = vreVar2;
                                    iArr = iArr2;
                                    i7 = i16;
                                    i10 = i14;
                                    i6 = i12;
                                    obj2 = obj5;
                                    lr6Var2 = lr6Var3;
                                    i38 = q;
                                    i8 = i15;
                                    break;
                                } else {
                                    a = gff.f(bArr4, i18, lr6Var5);
                                    int i73 = lr6Var5.b;
                                    n4e u = ymeVar.u(q);
                                    if ((i49 & TLObject.FLAG_31) == 0 || u == null || u.a(i73)) {
                                        i19 = i17 | i51;
                                        unsafe4.putInt(obj4, j2, i73);
                                        i35 = i2;
                                        obj5 = obj4;
                                        i36 = a;
                                        i40 = i19;
                                        bArr6 = bArr4;
                                        lr6Var7 = lr6Var5;
                                        i38 = q;
                                        i37 = i45;
                                        i39 = i12;
                                    } else {
                                        rfe rfeVar = (rfe) obj4;
                                        vre vreVar3 = rfeVar.zzc;
                                        if (vreVar3 == vreVar2) {
                                            vreVar3 = vre.b();
                                            rfeVar.zzc = vreVar3;
                                        }
                                        vreVar3.c(i41, Long.valueOf(i73));
                                        i35 = i2;
                                        obj5 = obj4;
                                        i36 = a;
                                        i40 = i17;
                                        bArr6 = bArr4;
                                        lr6Var7 = lr6Var5;
                                        i38 = q;
                                        i37 = i45;
                                        i39 = i12;
                                    }
                                }
                            case 15:
                                bArr4 = bArr;
                                lr6Var5 = lr6Var;
                                obj4 = obj5;
                                i17 = i40;
                                unsafe4 = unsafe5;
                                i18 = i44;
                                if (i11 != 0) {
                                    lr6 lr6Var822 = lr6Var5;
                                    bArr3 = bArr4;
                                    lr6Var3 = lr6Var822;
                                    unsafe = unsafe4;
                                    i13 = i18;
                                    i14 = i41;
                                    i15 = i45;
                                    obj5 = obj4;
                                    i16 = i17;
                                    i4 = i3;
                                    bArr2 = bArr3;
                                    i9 = i13;
                                    vreVar = vreVar2;
                                    iArr = iArr2;
                                    i7 = i16;
                                    i10 = i14;
                                    i6 = i12;
                                    obj2 = obj5;
                                    lr6Var2 = lr6Var3;
                                    i38 = q;
                                    i8 = i15;
                                    break;
                                } else {
                                    i19 = i17 | i51;
                                    a = gff.f(bArr4, i18, lr6Var5);
                                    int i74 = lr6Var5.b;
                                    unsafe4.putInt(obj4, j2, (i74 >>> 1) ^ (-(i74 & 1)));
                                    i35 = i2;
                                    obj5 = obj4;
                                    i36 = a;
                                    i40 = i19;
                                    bArr6 = bArr4;
                                    lr6Var7 = lr6Var5;
                                    i38 = q;
                                    i37 = i45;
                                    i39 = i12;
                                }
                            case 16:
                                if (i11 != 0) {
                                    bArr3 = bArr;
                                    lr6Var3 = lr6Var;
                                    obj5 = obj5;
                                    unsafe = unsafe5;
                                    i14 = i41;
                                    i15 = i45;
                                    i13 = i44;
                                    i16 = i40;
                                    i4 = i3;
                                    bArr2 = bArr3;
                                    i9 = i13;
                                    vreVar = vreVar2;
                                    iArr = iArr2;
                                    i7 = i16;
                                    i10 = i14;
                                    i6 = i12;
                                    obj2 = obj5;
                                    lr6Var2 = lr6Var3;
                                    i38 = q;
                                    i8 = i15;
                                    break;
                                } else {
                                    i40 |= i51;
                                    int i75 = gff.i(bArr, i44, lr6Var);
                                    long j3 = lr6Var.a;
                                    unsafe5.putLong(obj5, j2, (-(j3 & 1)) ^ (j3 >>> 1));
                                    i35 = i2;
                                    bArr6 = bArr;
                                    lr6Var7 = lr6Var;
                                    i38 = q;
                                    i36 = i75;
                                    i37 = i45;
                                    i39 = i12;
                                }
                            default:
                                if (i11 != 3) {
                                    bArr3 = bArr;
                                    lr6Var3 = lr6Var;
                                    unsafe = unsafe5;
                                    i13 = i44;
                                    i14 = i41;
                                    i15 = i45;
                                    i16 = i40;
                                    i4 = i3;
                                    bArr2 = bArr3;
                                    i9 = i13;
                                    vreVar = vreVar2;
                                    iArr = iArr2;
                                    i7 = i16;
                                    i10 = i14;
                                    i6 = i12;
                                    obj2 = obj5;
                                    lr6Var2 = lr6Var3;
                                    i38 = q;
                                    i8 = i15;
                                    break;
                                } else {
                                    Object x2 = ymeVar.x(q, obj5);
                                    int j4 = gff.j(x2, ymeVar.v(q), bArr, i44, i2, (i45 << 3) | 4, lr6Var);
                                    bArr4 = bArr;
                                    lr6Var5 = lr6Var;
                                    unsafe6.putObject(obj5, ymeVar.s(q) & 1048575, x2);
                                    ymeVar.i(q, obj5);
                                    i35 = i2;
                                    i40 |= i51;
                                    i36 = j4;
                                    bArr6 = bArr4;
                                    lr6Var7 = lr6Var5;
                                    i38 = q;
                                    i37 = i45;
                                    i39 = i12;
                                }
                        }
                    } else {
                        i6 = i39;
                        unsafe = unsafe5;
                        i7 = i40;
                        if (r != 27) {
                            Object obj8 = obj5;
                            if (r > 49) {
                                i41 = i41;
                                i22 = i44;
                                i23 = i45;
                                iArr = iArr2;
                                if (r != 50) {
                                    obj2 = obj;
                                    long j5 = iArr[q + 2] & 1048575;
                                    switch (r) {
                                        case ru7.n0 /* 51 */:
                                            bArr2 = bArr;
                                            lr6Var2 = lr6Var;
                                            vreVar = vreVar2;
                                            i8 = i23;
                                            i24 = i22;
                                            i25 = q;
                                            i26 = i41;
                                            if (i48 == 1) {
                                                i27 = i24 + 8;
                                                unsafe.putObject(obj2, j2, Double.valueOf(Double.longBitsToDouble(gff.l(i24, bArr2))));
                                                unsafe.putInt(obj2, j5, i8);
                                                i36 = i27;
                                                if (i36 == i24) {
                                                    i4 = i3;
                                                    i9 = i36;
                                                    i38 = i25;
                                                    i10 = i26;
                                                    break;
                                                } else {
                                                    ymeVar = this;
                                                    i35 = i2;
                                                    obj5 = obj2;
                                                    bArr6 = bArr2;
                                                    lr6Var7 = lr6Var2;
                                                    i37 = i8;
                                                    i38 = i25;
                                                    i41 = i26;
                                                    break;
                                                }
                                            }
                                            i36 = i24;
                                            if (i36 == i24) {
                                            }
                                        case ru7.o0 /* 52 */:
                                            bArr2 = bArr;
                                            lr6Var2 = lr6Var;
                                            vreVar = vreVar2;
                                            i8 = i23;
                                            i24 = i22;
                                            i25 = q;
                                            i26 = i41;
                                            if (i48 == 5) {
                                                i27 = i24 + 4;
                                                unsafe.putObject(obj2, j2, Float.valueOf(Float.intBitsToFloat(gff.b(bArr2, i24))));
                                                unsafe.putInt(obj2, j5, i8);
                                                i36 = i27;
                                                if (i36 == i24) {
                                                }
                                            }
                                            i36 = i24;
                                            if (i36 == i24) {
                                            }
                                            break;
                                        case ru7.p0 /* 53 */:
                                        case ru7.q0 /* 54 */:
                                            bArr2 = bArr;
                                            lr6Var2 = lr6Var;
                                            vreVar = vreVar2;
                                            i8 = i23;
                                            i24 = i22;
                                            i25 = q;
                                            i26 = i41;
                                            if (i48 == 0) {
                                                i27 = gff.i(bArr2, i24, lr6Var2);
                                                unsafe.putObject(obj2, j2, Long.valueOf(lr6Var2.a));
                                                unsafe.putInt(obj2, j5, i8);
                                                i36 = i27;
                                                if (i36 == i24) {
                                                }
                                            }
                                            i36 = i24;
                                            if (i36 == i24) {
                                            }
                                            break;
                                        case ru7.r0 /* 55 */:
                                        case ru7.y0 /* 62 */:
                                            bArr2 = bArr;
                                            lr6Var2 = lr6Var;
                                            vreVar = vreVar2;
                                            i8 = i23;
                                            i24 = i22;
                                            i25 = q;
                                            i26 = i41;
                                            if (i48 == 0) {
                                                i27 = gff.f(bArr2, i24, lr6Var2);
                                                unsafe.putObject(obj2, j2, Integer.valueOf(lr6Var2.b));
                                                unsafe.putInt(obj2, j5, i8);
                                                i36 = i27;
                                                if (i36 == i24) {
                                                }
                                            }
                                            i36 = i24;
                                            if (i36 == i24) {
                                            }
                                            break;
                                        case 56:
                                        case 65:
                                            bArr2 = bArr;
                                            lr6Var2 = lr6Var;
                                            vreVar = vreVar2;
                                            i8 = i23;
                                            i24 = i22;
                                            i25 = q;
                                            i26 = i41;
                                            if (i48 == 1) {
                                                i27 = i24 + 8;
                                                unsafe.putObject(obj2, j2, Long.valueOf(gff.l(i24, bArr2)));
                                                unsafe.putInt(obj2, j5, i8);
                                                i36 = i27;
                                                if (i36 == i24) {
                                                }
                                            }
                                            i36 = i24;
                                            if (i36 == i24) {
                                            }
                                            break;
                                        case ru7.t0 /* 57 */:
                                        case 64:
                                            bArr2 = bArr;
                                            lr6Var2 = lr6Var;
                                            vreVar = vreVar2;
                                            i8 = i23;
                                            i24 = i22;
                                            i25 = q;
                                            i26 = i41;
                                            if (i48 == 5) {
                                                i27 = i24 + 4;
                                                unsafe.putObject(obj2, j2, Integer.valueOf(gff.b(bArr2, i24)));
                                                unsafe.putInt(obj2, j5, i8);
                                                i36 = i27;
                                                if (i36 == i24) {
                                                }
                                            }
                                            i36 = i24;
                                            if (i36 == i24) {
                                            }
                                            break;
                                        case ru7.u0 /* 58 */:
                                            bArr2 = bArr;
                                            lr6Var2 = lr6Var;
                                            i8 = i23;
                                            i24 = i22;
                                            i25 = q;
                                            if (i48 == 0) {
                                                i27 = gff.i(bArr2, i24, lr6Var2);
                                                vreVar = vreVar2;
                                                i26 = i41;
                                                unsafe.putObject(obj2, j2, Boolean.valueOf(lr6Var2.a != 0));
                                                unsafe.putInt(obj2, j5, i8);
                                                i36 = i27;
                                                if (i36 == i24) {
                                                }
                                            }
                                            vreVar = vreVar2;
                                            i26 = i41;
                                            i36 = i24;
                                            if (i36 == i24) {
                                            }
                                            break;
                                        case ru7.v0 /* 59 */:
                                            bArr2 = bArr;
                                            lr6Var2 = lr6Var;
                                            i8 = i23;
                                            i24 = i22;
                                            i25 = q;
                                            if (i48 == 2) {
                                                int f7 = gff.f(bArr2, i24, lr6Var2);
                                                int i76 = lr6Var2.b;
                                                if (i76 == 0) {
                                                    unsafe.putObject(obj2, j2, "");
                                                } else {
                                                    int i77 = f7 + i76;
                                                    if ((i49 & TLObject.FLAG_29) != 0 && !pte.d(f7, i77, bArr2)) {
                                                        t8d.l("Protocol message had invalid UTF-8.");
                                                        return 0;
                                                    }
                                                    unsafe.putObject(obj2, j2, new String(bArr2, f7, i76, wge.a));
                                                    f7 = i77;
                                                }
                                                unsafe.putInt(obj2, j5, i8);
                                                i36 = f7;
                                                vreVar = vreVar2;
                                                i26 = i41;
                                                if (i36 == i24) {
                                                }
                                            }
                                            vreVar = vreVar2;
                                            i26 = i41;
                                            i36 = i24;
                                            if (i36 == i24) {
                                            }
                                            break;
                                        case ru7.w0 /* 60 */:
                                            i8 = i23;
                                            if (i48 == 2) {
                                                Object y = ymeVar.y(i8, q, obj2);
                                                i24 = i22;
                                                int k3 = gff.k(y, ymeVar.v(q), bArr, i24, i2, lr6Var);
                                                unsafe6.putObject(obj2, ymeVar.s(q) & 1048575, y);
                                                ate.h(obj2, iArr[r9] & 1048575, i8);
                                                bArr2 = bArr;
                                                lr6Var2 = lr6Var;
                                                i36 = k3;
                                                i25 = q;
                                                vreVar = vreVar2;
                                                i26 = i41;
                                                if (i36 == i24) {
                                                }
                                            } else {
                                                bArr2 = bArr;
                                                lr6Var2 = lr6Var;
                                                vreVar = vreVar2;
                                                i26 = i41;
                                                i24 = i22;
                                                i25 = q;
                                                i36 = i24;
                                                if (i36 == i24) {
                                                }
                                            }
                                            break;
                                        case ru7.x0 /* 61 */:
                                            bArr5 = bArr;
                                            lr6Var6 = lr6Var;
                                            i8 = i23;
                                            i28 = i22;
                                            if (i48 == 2) {
                                                a2 = gff.a(bArr5, i28, lr6Var6);
                                                unsafe.putObject(obj2, j2, lr6Var6.d);
                                                unsafe.putInt(obj2, j5, i8);
                                                lr6Var2 = lr6Var6;
                                                i36 = a2;
                                                i24 = i28;
                                                i25 = q;
                                                vreVar = vreVar2;
                                                i26 = i41;
                                                bArr2 = bArr5;
                                                if (i36 == i24) {
                                                }
                                            }
                                            lr6Var2 = lr6Var6;
                                            i24 = i28;
                                            i25 = q;
                                            vreVar = vreVar2;
                                            i26 = i41;
                                            bArr2 = bArr5;
                                            i36 = i24;
                                            if (i36 == i24) {
                                            }
                                            break;
                                        case ru7.z0 /* 63 */:
                                            bArr5 = bArr;
                                            lr6Var6 = lr6Var;
                                            vreVar = vreVar2;
                                            i8 = i23;
                                            i28 = i22;
                                            if (i48 == 0) {
                                                a2 = gff.f(bArr5, i28, lr6Var6);
                                                int i78 = lr6Var6.b;
                                                n4e u2 = ymeVar.u(q);
                                                if (u2 == null || u2.a(i78)) {
                                                    vreVar2 = vreVar;
                                                    unsafe.putObject(obj2, j2, Integer.valueOf(i78));
                                                    unsafe.putInt(obj2, j5, i8);
                                                } else {
                                                    rfe rfeVar2 = (rfe) obj2;
                                                    vre vreVar4 = rfeVar2.zzc;
                                                    vreVar2 = vreVar;
                                                    if (vreVar4 == vreVar2) {
                                                        vreVar4 = vre.b();
                                                        rfeVar2.zzc = vreVar4;
                                                    }
                                                    vreVar4.c(i41, Long.valueOf(i78));
                                                }
                                                lr6Var2 = lr6Var6;
                                                i36 = a2;
                                                i24 = i28;
                                                i25 = q;
                                                vreVar = vreVar2;
                                                i26 = i41;
                                                bArr2 = bArr5;
                                                if (i36 == i24) {
                                                }
                                            }
                                            lr6Var2 = lr6Var6;
                                            i24 = i28;
                                            i25 = q;
                                            i26 = i41;
                                            bArr2 = bArr5;
                                            i36 = i24;
                                            if (i36 == i24) {
                                            }
                                            break;
                                        case ru7.C0 /* 66 */:
                                            bArr5 = bArr;
                                            lr6Var6 = lr6Var;
                                            vreVar = vreVar2;
                                            i8 = i23;
                                            i28 = i22;
                                            if (i48 == 0) {
                                                f2 = gff.f(bArr5, i28, lr6Var6);
                                                int i79 = lr6Var6.b;
                                                unsafe.putObject(obj2, j2, Integer.valueOf((i79 >>> 1) ^ (-(i79 & 1))));
                                                unsafe.putInt(obj2, j5, i8);
                                                lr6Var2 = lr6Var6;
                                                i36 = f2;
                                                i24 = i28;
                                                i25 = q;
                                                i26 = i41;
                                                bArr2 = bArr5;
                                                if (i36 == i24) {
                                                }
                                            }
                                            lr6Var2 = lr6Var6;
                                            i24 = i28;
                                            i25 = q;
                                            i26 = i41;
                                            bArr2 = bArr5;
                                            i36 = i24;
                                            if (i36 == i24) {
                                            }
                                            break;
                                        case ru7.D0 /* 67 */:
                                            bArr5 = bArr;
                                            lr6Var6 = lr6Var;
                                            i8 = i23;
                                            i28 = i22;
                                            if (i48 == 0) {
                                                f2 = gff.i(bArr5, i28, lr6Var6);
                                                vreVar = vreVar2;
                                                long j6 = lr6Var6.a;
                                                unsafe.putObject(obj2, j2, Long.valueOf((j6 >>> 1) ^ (-(j6 & 1))));
                                                unsafe.putInt(obj2, j5, i8);
                                                lr6Var2 = lr6Var6;
                                                i36 = f2;
                                                i24 = i28;
                                                i25 = q;
                                                i26 = i41;
                                                bArr2 = bArr5;
                                                if (i36 == i24) {
                                                }
                                            }
                                            lr6Var2 = lr6Var6;
                                            i24 = i28;
                                            i25 = q;
                                            vreVar = vreVar2;
                                            i26 = i41;
                                            bArr2 = bArr5;
                                            i36 = i24;
                                            if (i36 == i24) {
                                            }
                                            break;
                                        case ru7.E0 /* 68 */:
                                            if (i48 == 3) {
                                                i8 = i23;
                                                Object y2 = ymeVar.y(i8, q, obj2);
                                                int j7 = gff.j(y2, ymeVar.v(q), bArr, i22, i2, (i41 & (-8)) | 4, lr6Var);
                                                unsafe6.putObject(obj2, ymeVar.s(q) & 1048575, y2);
                                                ate.h(obj2, iArr[r9] & 1048575, i8);
                                                i36 = j7;
                                                bArr2 = bArr;
                                                lr6Var2 = lr6Var;
                                                vreVar = vreVar2;
                                                i26 = i41;
                                                i24 = i22;
                                                i25 = q;
                                                if (i36 == i24) {
                                                }
                                            } else {
                                                i8 = i23;
                                                bArr2 = bArr;
                                                lr6Var2 = lr6Var;
                                                i25 = q;
                                                vreVar = vreVar2;
                                                i24 = i22;
                                                i26 = i41;
                                                i36 = i24;
                                                if (i36 == i24) {
                                                }
                                            }
                                            break;
                                        default:
                                            bArr2 = bArr;
                                            lr6Var2 = lr6Var;
                                            vreVar = vreVar2;
                                            i8 = i23;
                                            i24 = i22;
                                            i25 = q;
                                            i26 = i41;
                                            i36 = i24;
                                            if (i36 == i24) {
                                            }
                                            break;
                                    }
                                } else {
                                    if (i48 == 2) {
                                        Object w = ymeVar.w(q);
                                        Object object = unsafe.getObject(obj, j2);
                                        if (!((ele) object).a) {
                                            ele eleVar2 = ele.b;
                                            if (eleVar2.isEmpty()) {
                                                eleVar = new ele();
                                            } else {
                                                ele eleVar3 = new ele(eleVar2);
                                                eleVar3.a = true;
                                                eleVar = eleVar3;
                                            }
                                            ypd.a(eleVar, object);
                                            unsafe.putObject(obj, j2, eleVar);
                                        }
                                        w.getClass();
                                        odc.d();
                                        return 0;
                                    }
                                    obj2 = obj;
                                    bArr2 = bArr;
                                    i4 = i3;
                                    lr6Var2 = lr6Var;
                                    i9 = i22;
                                }
                            } else {
                                iArr = iArr2;
                                long j8 = i49;
                                pge pgeVar2 = (pge) unsafe.getObject(obj8, j2);
                                if (!((r5e) pgeVar2).a) {
                                    pgeVar2 = pgeVar2.zzd(pgeVar2.size() << 1);
                                    unsafe.putObject(obj8, j2, pgeVar2);
                                }
                                pge pgeVar3 = pgeVar2;
                                switch (r) {
                                    case 18:
                                    case 35:
                                        i41 = i41;
                                        i29 = i44;
                                        i23 = i45;
                                        if (i48 == 2) {
                                            odc.d();
                                            return 0;
                                        }
                                        if (i48 == 1) {
                                            odc.d();
                                            return 0;
                                        }
                                        i36 = i29;
                                        if (i36 != i29) {
                                            obj2 = obj;
                                            bArr2 = bArr;
                                            i4 = i3;
                                            lr6Var2 = lr6Var;
                                            i9 = i36;
                                            break;
                                        } else {
                                            obj5 = obj;
                                            bArr6 = bArr;
                                            i35 = i2;
                                            lr6Var7 = lr6Var;
                                            i38 = q;
                                            i37 = i23;
                                            break;
                                        }
                                    case 19:
                                    case 36:
                                        i41 = i41;
                                        i29 = i44;
                                        i23 = i45;
                                        if (i48 == 2) {
                                            odc.d();
                                            return 0;
                                        }
                                        if (i48 == 5) {
                                            odc.d();
                                            return 0;
                                        }
                                        i36 = i29;
                                        if (i36 != i29) {
                                        }
                                        break;
                                    case 20:
                                    case 21:
                                    case 37:
                                    case 38:
                                        i41 = i41;
                                        i29 = i44;
                                        i23 = i45;
                                        if (i48 == 2) {
                                            odc.d();
                                            return 0;
                                        }
                                        if (i48 == 0) {
                                            odc.d();
                                            return 0;
                                        }
                                        i36 = i29;
                                        if (i36 != i29) {
                                        }
                                        break;
                                    case 22:
                                    case 29:
                                    case 39:
                                    case 43:
                                        i23 = i45;
                                        i30 = i44;
                                        i31 = i41;
                                        if (i48 == 2) {
                                            d = gff.d(bArr, i30, pgeVar3, lr6Var);
                                            i41 = i31;
                                            i36 = d;
                                            i29 = i30;
                                            if (i36 != i29) {
                                            }
                                        } else {
                                            if (i48 == 0) {
                                                i41 = i31;
                                                i29 = i30;
                                                i36 = gff.h(i31, bArr, i30, i2, pgeVar3, lr6Var);
                                                if (i36 != i29) {
                                                }
                                            }
                                            i41 = i31;
                                            i29 = i30;
                                            i36 = i29;
                                            if (i36 != i29) {
                                            }
                                        }
                                        break;
                                    case 23:
                                    case 32:
                                    case 40:
                                    case 46:
                                        i31 = i41;
                                        i30 = i44;
                                        i23 = i45;
                                        if (i48 == 2) {
                                            odc.d();
                                            return 0;
                                        }
                                        if (i48 == 1) {
                                            odc.d();
                                            return 0;
                                        }
                                        i41 = i31;
                                        i29 = i30;
                                        i36 = i29;
                                        if (i36 != i29) {
                                        }
                                        break;
                                    case 24:
                                    case 31:
                                    case 41:
                                    case 45:
                                        i23 = i45;
                                        i30 = i44;
                                        i31 = i41;
                                        if (i48 == 2) {
                                            wfe wfeVar = (wfe) pgeVar3;
                                            f3 = gff.f(bArr, i30, lr6Var);
                                            int i80 = lr6Var.b;
                                            int i81 = f3 + i80;
                                            if (i81 > bArr.length) {
                                                t8d.l("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                return 0;
                                            }
                                            int i82 = (i80 / 4) + wfeVar.c;
                                            int length2 = wfeVar.b.length;
                                            if (i82 > length2) {
                                                if (length2 != 0) {
                                                    while (length2 < i82) {
                                                        length2 = Math.max(((length2 * 3) / 2) + 1, 10);
                                                    }
                                                    wfeVar.b = Arrays.copyOf(wfeVar.b, length2);
                                                } else {
                                                    wfeVar.b = new int[Math.max(i82, 10)];
                                                }
                                            }
                                            while (f3 < i81) {
                                                wfeVar.j(gff.b(bArr, f3));
                                                f3 += 4;
                                            }
                                            if (f3 != i81) {
                                                t8d.l("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                return 0;
                                            }
                                            i41 = i31;
                                            i36 = f3;
                                            i29 = i30;
                                            if (i36 != i29) {
                                            }
                                        } else {
                                            if (i48 == 5) {
                                                d = i30 + 4;
                                                wfe wfeVar2 = (wfe) pgeVar3;
                                                wfeVar2.j(gff.b(bArr, i30));
                                                while (d < i2) {
                                                    int f8 = gff.f(bArr, d, lr6Var);
                                                    if (i31 == lr6Var.b) {
                                                        wfeVar2.j(gff.b(bArr, f8));
                                                        d = f8 + 4;
                                                    } else {
                                                        i41 = i31;
                                                        i36 = d;
                                                        i29 = i30;
                                                        if (i36 != i29) {
                                                        }
                                                    }
                                                }
                                                i41 = i31;
                                                i36 = d;
                                                i29 = i30;
                                                if (i36 != i29) {
                                                }
                                            }
                                            i41 = i31;
                                            i29 = i30;
                                            i36 = i29;
                                            if (i36 != i29) {
                                            }
                                        }
                                        break;
                                    case 25:
                                    case 42:
                                        i31 = i41;
                                        i30 = i44;
                                        i23 = i45;
                                        if (i48 == 2) {
                                            odc.d();
                                            return 0;
                                        }
                                        if (i48 == 0) {
                                            odc.d();
                                            return 0;
                                        }
                                        i41 = i31;
                                        i29 = i30;
                                        i36 = i29;
                                        if (i36 != i29) {
                                        }
                                        break;
                                    case 26:
                                        i23 = i45;
                                        i30 = i44;
                                        i31 = i41;
                                        if (i48 == 2) {
                                            if ((j8 & 536870912) == 0) {
                                                f4 = gff.f(bArr, i30, lr6Var);
                                                int i83 = lr6Var.b;
                                                if (i83 < 0) {
                                                    t8d.l("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                    return 0;
                                                }
                                                if (i83 == 0) {
                                                    pgeVar3.add("");
                                                } else {
                                                    pgeVar3.add(new String(bArr, f4, i83, wge.a));
                                                    f4 += i83;
                                                }
                                                while (f4 < i2) {
                                                    int f9 = gff.f(bArr, f4, lr6Var);
                                                    if (i31 == lr6Var.b) {
                                                        f4 = gff.f(bArr, f9, lr6Var);
                                                        int i84 = lr6Var.b;
                                                        if (i84 < 0) {
                                                            t8d.l("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                            return 0;
                                                        }
                                                        if (i84 == 0) {
                                                            pgeVar3.add("");
                                                        } else {
                                                            pgeVar3.add(new String(bArr, f4, i84, wge.a));
                                                            f4 += i84;
                                                        }
                                                    }
                                                }
                                            } else {
                                                f4 = gff.f(bArr, i30, lr6Var);
                                                int i85 = lr6Var.b;
                                                if (i85 < 0) {
                                                    t8d.l("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                    return 0;
                                                }
                                                if (i85 == 0) {
                                                    pgeVar3.add("");
                                                } else {
                                                    int i86 = f4 + i85;
                                                    if (!pte.d(f4, i86, bArr)) {
                                                        t8d.l("Protocol message had invalid UTF-8.");
                                                        return 0;
                                                    }
                                                    pgeVar3.add(new String(bArr, f4, i85, wge.a));
                                                    f4 = i86;
                                                }
                                                while (f4 < i2) {
                                                    int f10 = gff.f(bArr, f4, lr6Var);
                                                    if (i31 == lr6Var.b) {
                                                        f4 = gff.f(bArr, f10, lr6Var);
                                                        int i87 = lr6Var.b;
                                                        if (i87 < 0) {
                                                            t8d.l("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                            return 0;
                                                        }
                                                        if (i87 == 0) {
                                                            pgeVar3.add("");
                                                        } else {
                                                            int i88 = f4 + i87;
                                                            if (!pte.d(f4, i88, bArr)) {
                                                                t8d.l("Protocol message had invalid UTF-8.");
                                                                return 0;
                                                            }
                                                            pgeVar3.add(new String(bArr, f4, i87, wge.a));
                                                            f4 = i88;
                                                        }
                                                    }
                                                }
                                            }
                                            i41 = i31;
                                            i36 = f4;
                                            i29 = i30;
                                            if (i36 != i29) {
                                            }
                                        }
                                        i41 = i31;
                                        i29 = i30;
                                        i36 = i29;
                                        if (i36 != i29) {
                                        }
                                        break;
                                    case 27:
                                        i30 = i44;
                                        i23 = i45;
                                        if (i48 == 2) {
                                            int c = gff.c(ymeVar.v(q), i41, bArr, i30, i2, pgeVar3, lr6Var);
                                            i41 = i41;
                                            i36 = c;
                                            i29 = i30;
                                            if (i36 != i29) {
                                            }
                                        } else {
                                            i31 = i41;
                                            i41 = i31;
                                            i29 = i30;
                                            i36 = i29;
                                            if (i36 != i29) {
                                            }
                                        }
                                        break;
                                    case 28:
                                        i30 = i44;
                                        i23 = i45;
                                        if (i48 == 2) {
                                            f3 = gff.f(bArr, i30, lr6Var);
                                            int i89 = lr6Var.b;
                                            if (i89 < 0) {
                                                t8d.l("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                return 0;
                                            }
                                            if (i89 > bArr.length - f3) {
                                                t8d.l("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                return 0;
                                            }
                                            if (i89 == 0) {
                                                pgeVar3.add(o8e.c);
                                            } else {
                                                pgeVar3.add(o8e.l(f3, i89, bArr));
                                                f3 += i89;
                                            }
                                            while (f3 < i2) {
                                                int f11 = gff.f(bArr, f3, lr6Var);
                                                if (i41 == lr6Var.b) {
                                                    f3 = gff.f(bArr, f11, lr6Var);
                                                    int i90 = lr6Var.b;
                                                    if (i90 < 0) {
                                                        t8d.l("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                        return 0;
                                                    }
                                                    if (i90 > bArr.length - f3) {
                                                        t8d.l("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                        return 0;
                                                    }
                                                    if (i90 == 0) {
                                                        pgeVar3.add(o8e.c);
                                                    } else {
                                                        pgeVar3.add(o8e.l(f3, i90, bArr));
                                                        f3 += i90;
                                                    }
                                                } else {
                                                    i41 = i41;
                                                    i36 = f3;
                                                    i29 = i30;
                                                    if (i36 != i29) {
                                                    }
                                                }
                                            }
                                            i41 = i41;
                                            i36 = f3;
                                            i29 = i30;
                                            if (i36 != i29) {
                                            }
                                        } else {
                                            i41 = i41;
                                            i29 = i30;
                                            i36 = i29;
                                            if (i36 != i29) {
                                            }
                                        }
                                        break;
                                    case ru7.S /* 30 */:
                                    case 44:
                                        i41 = i41;
                                        i29 = i44;
                                        if (i48 == 2) {
                                            h = gff.d(bArr, i29, pgeVar3, lr6Var);
                                            i30 = i29;
                                            i32 = i41;
                                            pgeVar = pgeVar3;
                                        } else {
                                            if (i48 == 0) {
                                                h = gff.h(i41, bArr, i29, i2, pgeVar3, lr6Var);
                                                i30 = i29;
                                                pgeVar = pgeVar3;
                                                i32 = i41;
                                            }
                                            i23 = i45;
                                            i36 = i29;
                                            if (i36 != i29) {
                                            }
                                        }
                                        n4e u3 = ymeVar.u(q);
                                        ojd ojdVar = cpe.a;
                                        if (u3 != null) {
                                            int size = pgeVar.size();
                                            vre vreVar5 = null;
                                            i33 = h;
                                            i23 = i45;
                                            int i91 = 0;
                                            int i92 = 0;
                                            while (i91 < size) {
                                                vre vreVar6 = vreVar5;
                                                Integer num = (Integer) pgeVar.get(i91);
                                                int intValue = num.intValue();
                                                if (u3.a(intValue)) {
                                                    if (i91 != i92) {
                                                        pgeVar.set(i92, num);
                                                    }
                                                    i92++;
                                                    n4eVar = u3;
                                                    vreVar5 = vreVar6;
                                                    i34 = i91;
                                                } else {
                                                    if (vreVar6 == null) {
                                                        ymeVar.i.getClass();
                                                        rfe rfeVar3 = (rfe) obj;
                                                        n4eVar = u3;
                                                        vre vreVar7 = rfeVar3.zzc;
                                                        if (vreVar7 == vreVar2) {
                                                            vreVar7 = vre.b();
                                                            rfeVar3.zzc = vreVar7;
                                                        }
                                                        vreVar5 = vreVar7;
                                                    } else {
                                                        n4eVar = u3;
                                                        vreVar5 = vreVar6;
                                                    }
                                                    i34 = i91;
                                                    vreVar5.c(i23 << 3, Long.valueOf(intValue));
                                                }
                                                i91 = i34 + 1;
                                                u3 = n4eVar;
                                            }
                                            if (i92 != size) {
                                                pgeVar.subList(i92, size).clear();
                                            }
                                        } else {
                                            i33 = h;
                                            i23 = i45;
                                        }
                                        i36 = i33;
                                        i41 = i32;
                                        i29 = i30;
                                        if (i36 != i29) {
                                        }
                                        break;
                                    case 33:
                                    case 47:
                                        i41 = i41;
                                        i29 = i44;
                                        if (i48 == 2) {
                                            wfe wfeVar3 = (wfe) pgeVar3;
                                            i36 = gff.f(bArr, i29, lr6Var);
                                            int i93 = lr6Var.b + i36;
                                            while (i36 < i93) {
                                                int f12 = gff.f(bArr, i36, lr6Var);
                                                int i94 = lr6Var.b;
                                                wfeVar3.j((i94 >>> 1) ^ (-(i94 & 1)));
                                                i36 = f12;
                                            }
                                            if (i36 != i93) {
                                                t8d.l("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                return 0;
                                            }
                                        } else {
                                            if (i48 == 0) {
                                                wfe wfeVar4 = (wfe) pgeVar3;
                                                i36 = gff.f(bArr, i29, lr6Var);
                                                int i95 = lr6Var.b;
                                                wfeVar4.j((i95 >>> 1) ^ (-(i95 & 1)));
                                                while (i36 < i2) {
                                                    int f13 = gff.f(bArr, i36, lr6Var);
                                                    if (i41 == lr6Var.b) {
                                                        i36 = gff.f(bArr, f13, lr6Var);
                                                        int i96 = lr6Var.b;
                                                        wfeVar4.j((i96 >>> 1) ^ (-(i96 & 1)));
                                                    }
                                                }
                                            }
                                            i23 = i45;
                                            i36 = i29;
                                            if (i36 != i29) {
                                            }
                                        }
                                        i23 = i45;
                                        if (i36 != i29) {
                                        }
                                        break;
                                    case 34:
                                    case 48:
                                        i41 = i41;
                                        if (i48 == 2) {
                                            odc.d();
                                            return 0;
                                        }
                                        if (i48 == 0) {
                                            odc.d();
                                            return 0;
                                        }
                                        i29 = i44;
                                        i23 = i45;
                                        i36 = i29;
                                        if (i36 != i29) {
                                        }
                                        break;
                                    default:
                                        if (i48 == 3) {
                                            int i97 = (i41 & (-8)) | 4;
                                            ooe v = ymeVar.v(q);
                                            rfe zze = v.zze();
                                            int i98 = i44;
                                            i41 = i41;
                                            int j9 = gff.j(zze, v, bArr, i98, i2, i97, lr6Var);
                                            int i99 = i97;
                                            lr6 lr6Var9 = lr6Var;
                                            v.zzf(zze);
                                            lr6Var9.d = zze;
                                            pgeVar3.add(zze);
                                            while (true) {
                                                if (j9 < i2) {
                                                    int i100 = i98;
                                                    int f14 = gff.f(bArr, j9, lr6Var9);
                                                    if (i41 == lr6Var9.b) {
                                                        int i101 = i99;
                                                        rfe zze2 = v.zze();
                                                        j9 = gff.j(zze2, v, bArr, f14, i2, i101, lr6Var);
                                                        i99 = i101;
                                                        lr6Var9 = lr6Var;
                                                        v.zzf(zze2);
                                                        lr6Var9.d = zze2;
                                                        pgeVar3.add(zze2);
                                                        i98 = i100;
                                                    } else {
                                                        i98 = i100;
                                                    }
                                                }
                                            }
                                            i29 = i98;
                                            i23 = i45;
                                            i36 = j9;
                                            if (i36 != i29) {
                                            }
                                        } else {
                                            i41 = i41;
                                            i29 = i44;
                                            i23 = i45;
                                            i36 = i29;
                                            if (i36 != i29) {
                                            }
                                        }
                                        break;
                                }
                            }
                            i39 = i6;
                            i40 = i7;
                        } else if (i48 == 2) {
                            pge pgeVar4 = (pge) unsafe.getObject(obj5, j2);
                            if (!((r5e) pgeVar4).a) {
                                int size2 = pgeVar4.size();
                                pgeVar4 = pgeVar4.zzd(size2 == 0 ? 10 : size2 << 1);
                                unsafe.putObject(obj5, j2, pgeVar4);
                            }
                            bArr6 = bArr;
                            i35 = i2;
                            i36 = gff.c(ymeVar.v(q), i41, bArr6, i44, i35, pgeVar4, lr6Var);
                            lr6Var7 = lr6Var;
                            i38 = q;
                            i37 = i45;
                            i40 = i7;
                            i41 = i41;
                            obj5 = obj5;
                            i39 = i6;
                        } else {
                            obj2 = obj5;
                            iArr = iArr2;
                            i22 = i44;
                            i23 = i45;
                            i41 = i41;
                            bArr2 = bArr;
                            i4 = i3;
                            lr6Var2 = lr6Var;
                            i9 = i22;
                        }
                        i38 = q;
                        vreVar = vreVar2;
                        i10 = i41;
                        i8 = i23;
                    }
                }
                if (i10 != i4 || i4 == 0) {
                    rfe rfeVar4 = (rfe) obj2;
                    vre vreVar8 = rfeVar4.zzc;
                    if (vreVar8 == vreVar) {
                        vreVar8 = vre.b();
                        rfeVar4.zzc = vreVar8;
                    }
                    ymeVar = this;
                    lr6Var7 = lr6Var;
                    i41 = i10;
                    i36 = gff.e(i10, bArr2, i9, i2, vreVar8, lr6Var2);
                    i35 = i2;
                    obj5 = obj2;
                    i37 = i8;
                    i39 = i6;
                    i40 = i7;
                    bArr6 = bArr;
                } else {
                    i35 = i2;
                    i41 = i10;
                    i36 = i9;
                    i5 = i6;
                    i40 = i7;
                }
            } else {
                i4 = i3;
                int i102 = i39;
                unsafe = unsafe5;
                iArr = iArr2;
                obj2 = obj5;
                i5 = i102;
            }
        }
    }

    public final int q(int i, int i2) {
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

    public final int s(int i) {
        return this.a[i + 1];
    }

    public final n4e u(int i) {
        return (n4e) this.b[((i / 3) << 1) + 1];
    }

    public final ooe v(int i) {
        int i2 = (i / 3) << 1;
        Object[] objArr = this.b;
        ooe ooeVar = (ooe) objArr[i2];
        if (ooeVar != null) {
            return ooeVar;
        }
        ooe a = wne.c.a((Class) objArr[i2 + 1]);
        objArr[i2] = a;
        return a;
    }

    public final Object w(int i) {
        return this.b[(i / 3) << 1];
    }

    public final Object x(int i, Object obj) {
        ooe v = v(i);
        int s = s(i) & 1048575;
        if (!k(i, obj)) {
            return v.zze();
        }
        Object object = k.getObject(obj, s);
        if (m(object)) {
            return object;
        }
        rfe zze = v.zze();
        if (object != null) {
            v.zzg(zze, object);
        }
        return zze;
    }

    public final Object y(int i, int i2, Object obj) {
        ooe v = v(i2);
        if (!n(i, i2, obj)) {
            return v.zze();
        }
        Object object = k.getObject(obj, s(i2) & 1048575);
        if (m(object)) {
            return object;
        }
        rfe zze = v.zze();
        if (object != null) {
            v.zzg(zze, object);
        }
        return zze;
    }

    @Override // ooe
    public final rfe zze() {
        return (rfe) ((rfe) this.e).d(4);
    }

    @Override // ooe
    public final void zzf(Object obj) {
        if (!m(obj)) {
            return;
        }
        if (obj instanceof rfe) {
            rfe rfeVar = (rfe) obj;
            rfeVar.l();
            rfeVar.zza = 0;
            rfeVar.j();
        }
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i >= iArr.length) {
                this.i.getClass();
                vre vreVar = ((rfe) obj).zzc;
                if (vreVar.e) {
                    vreVar.e = false;
                    return;
                }
                return;
            }
            int s = s(i);
            int i2 = 1048575 & s;
            int r = r(s);
            long j2 = i2;
            Unsafe unsafe = k;
            if (r != 9) {
                if (r != 60 && r != 68) {
                    switch (r) {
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
                        case ru7.S /* 30 */:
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
                            r5e r5eVar = (r5e) ((pge) ate.g(obj, j2));
                            if (!r5eVar.a) {
                                break;
                            } else {
                                r5eVar.a = false;
                                break;
                            }
                        case 50:
                            Object object = unsafe.getObject(obj, j2);
                            if (object == null) {
                                break;
                            } else {
                                ((ele) object).a = false;
                                unsafe.putObject(obj, j2, object);
                                break;
                            }
                    }
                } else if (n(iArr[i], i, obj)) {
                    v(i).zzf(unsafe.getObject(obj, j2));
                }
                i += 3;
            }
            if (k(i, obj)) {
                v(i).zzf(unsafe.getObject(obj, j2));
            }
            i += 3;
        }
    }

    @Override // ooe
    public final void zzg(Object obj, Object obj2) {
        Object obj3;
        if (!m(obj)) {
            ih6.i("Mutating immutable message: ".concat(String.valueOf(obj)));
            return;
        }
        obj2.getClass();
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i >= iArr.length) {
                cpe.o(obj, obj2);
                return;
            }
            int s = s(i);
            int i2 = s & 1048575;
            int r = r(s);
            int i3 = iArr[i];
            long j2 = i2;
            switch (r) {
                case 0:
                    obj3 = obj;
                    if (!k(i, obj2)) {
                        break;
                    } else {
                        iic iicVar = ate.c;
                        iicVar.v(obj3, j2, iicVar.k(obj2, j2));
                        i(i, obj3);
                        continue;
                    }
                case 1:
                    obj3 = obj;
                    if (k(i, obj2)) {
                        iic iicVar2 = ate.c;
                        iicVar2.w(obj3, j2, iicVar2.p(obj2, j2));
                        i(i, obj3);
                        break;
                    } else {
                        continue;
                    }
                case 2:
                    obj3 = obj;
                    if (k(i, obj2)) {
                        ate.c.a.putLong(obj3, j2, ate.f(obj2, j2));
                        i(i, obj3);
                        break;
                    } else {
                        continue;
                    }
                case 3:
                    obj3 = obj;
                    if (k(i, obj2)) {
                        ate.c.a.putLong(obj3, j2, ate.f(obj2, j2));
                        i(i, obj3);
                        break;
                    } else {
                        continue;
                    }
                case 4:
                    obj3 = obj;
                    if (k(i, obj2)) {
                        ate.h(obj3, j2, ate.e(obj2, j2));
                        i(i, obj3);
                        break;
                    } else {
                        continue;
                    }
                case 5:
                    obj3 = obj;
                    if (k(i, obj2)) {
                        ate.c.a.putLong(obj3, j2, ate.f(obj2, j2));
                        i(i, obj3);
                        break;
                    } else {
                        continue;
                    }
                case 6:
                    obj3 = obj;
                    if (k(i, obj2)) {
                        ate.h(obj3, j2, ate.e(obj2, j2));
                        i(i, obj3);
                        break;
                    } else {
                        continue;
                    }
                case 7:
                    obj3 = obj;
                    if (k(i, obj2)) {
                        iic iicVar3 = ate.c;
                        iicVar3.s(obj3, j2, iicVar3.x(obj2, j2));
                        i(i, obj3);
                        break;
                    } else {
                        continue;
                    }
                case 8:
                    obj3 = obj;
                    if (k(i, obj2)) {
                        ate.i(obj3, j2, ate.g(obj2, j2));
                        i(i, obj3);
                        break;
                    } else {
                        continue;
                    }
                case 9:
                    obj3 = obj;
                    g(i, obj3, obj2);
                    continue;
                case 10:
                    obj3 = obj;
                    if (k(i, obj2)) {
                        ate.i(obj3, j2, ate.g(obj2, j2));
                        i(i, obj3);
                        break;
                    } else {
                        continue;
                    }
                case 11:
                    obj3 = obj;
                    if (k(i, obj2)) {
                        ate.h(obj3, j2, ate.e(obj2, j2));
                        i(i, obj3);
                        break;
                    } else {
                        continue;
                    }
                case 12:
                    obj3 = obj;
                    if (k(i, obj2)) {
                        ate.h(obj3, j2, ate.e(obj2, j2));
                        i(i, obj3);
                        break;
                    } else {
                        continue;
                    }
                case 13:
                    obj3 = obj;
                    if (k(i, obj2)) {
                        ate.h(obj3, j2, ate.e(obj2, j2));
                        i(i, obj3);
                        break;
                    } else {
                        continue;
                    }
                case 14:
                    obj3 = obj;
                    if (k(i, obj2)) {
                        ate.c.a.putLong(obj3, j2, ate.f(obj2, j2));
                        i(i, obj3);
                        break;
                    } else {
                        continue;
                    }
                case 15:
                    obj3 = obj;
                    if (k(i, obj2)) {
                        ate.h(obj3, j2, ate.e(obj2, j2));
                        i(i, obj3);
                        break;
                    } else {
                        continue;
                    }
                case 16:
                    if (k(i, obj2)) {
                        obj3 = obj;
                        ate.c.a.putLong(obj3, j2, ate.f(obj2, j2));
                        i(i, obj3);
                        break;
                    }
                    break;
                case 17:
                    g(i, obj, obj2);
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
                case ru7.S /* 30 */:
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
                    pge pgeVar = (pge) ate.g(obj, j2);
                    pge pgeVar2 = (pge) ate.g(obj2, j2);
                    int size = pgeVar.size();
                    int size2 = pgeVar2.size();
                    if (size > 0 && size2 > 0) {
                        if (!((r5e) pgeVar).a) {
                            pgeVar = pgeVar.zzd(size2 + size);
                        }
                        pgeVar.addAll(pgeVar2);
                    }
                    if (size > 0) {
                        pgeVar2 = pgeVar;
                    }
                    ate.i(obj, j2, pgeVar2);
                    break;
                case 50:
                    ojd ojdVar = cpe.a;
                    ate.i(obj, j2, ypd.a(ate.g(obj, j2), ate.g(obj2, j2)));
                    break;
                case ru7.n0 /* 51 */:
                case ru7.o0 /* 52 */:
                case ru7.p0 /* 53 */:
                case ru7.q0 /* 54 */:
                case ru7.r0 /* 55 */:
                case 56:
                case ru7.t0 /* 57 */:
                case ru7.u0 /* 58 */:
                case ru7.v0 /* 59 */:
                    if (n(i3, i, obj2)) {
                        ate.i(obj, j2, ate.g(obj2, j2));
                        ate.h(obj, iArr[i + 2] & 1048575, i3);
                        break;
                    }
                    break;
                case ru7.w0 /* 60 */:
                    h(i, obj, obj2);
                    break;
                case ru7.x0 /* 61 */:
                case ru7.y0 /* 62 */:
                case ru7.z0 /* 63 */:
                case 64:
                case 65:
                case ru7.C0 /* 66 */:
                case ru7.D0 /* 67 */:
                    if (n(i3, i, obj2)) {
                        ate.i(obj, j2, ate.g(obj2, j2));
                        ate.h(obj, iArr[i + 2] & 1048575, i3);
                        break;
                    }
                    break;
                case ru7.E0 /* 68 */:
                    h(i, obj, obj2);
                    break;
            }
            obj3 = obj;
            i += 3;
            obj = obj3;
        }
    }
}
