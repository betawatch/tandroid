// default package

import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ytd implements xv7 {
    public static final Charset e = Charset.forName("UTF-8");
    public static final kd4 f = new kd4("key", z00.n(ttb.p(ptd.class, new krd(1))));
    public static final kd4 g = new kd4("value", z00.n(ttb.p(ptd.class, new krd(2))));
    public static final cjd h = cjd.f;
    public OutputStream a;
    public final HashMap b;
    public final HashMap c;
    public final b29 d = new b29(this, (byte) 3);

    public ytd(ByteArrayOutputStream byteArrayOutputStream, HashMap hashMap, HashMap hashMap2) {
        this.a = byteArrayOutputStream;
        this.b = hashMap;
        this.c = hashMap2;
    }

    public static int j(kd4 kd4Var) {
        ptd ptdVar = (ptd) kd4Var.b(ptd.class);
        if (ptdVar != null) {
            return ptdVar.zza();
        }
        throw new r54("Field has no @Protobuf config");
    }

    @Override // xv7
    public final xv7 a(kd4 kd4Var, Object obj) {
        c(kd4Var, obj, true);
        return this;
    }

    public final void b(kd4 kd4Var, double d, boolean z) {
        if (z && d == 0.0d) {
            return;
        }
        l((j(kd4Var) << 3) | 1);
        this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putDouble(d).array());
    }

    public final void c(kd4 kd4Var, Object obj, boolean z) {
        if (obj != null) {
            if (obj instanceof CharSequence) {
                CharSequence charSequence = (CharSequence) obj;
                if (z && charSequence.length() == 0) {
                    return;
                }
                l((j(kd4Var) << 3) | 2);
                byte[] bytes = charSequence.toString().getBytes(e);
                l(bytes.length);
                this.a.write(bytes);
                return;
            }
            if (obj instanceof Collection) {
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    c(kd4Var, it.next(), false);
                }
                return;
            }
            if (obj instanceof Map) {
                Iterator it2 = ((Map) obj).entrySet().iterator();
                while (it2.hasNext()) {
                    k(h, kd4Var, (Map.Entry) it2.next(), false);
                }
                return;
            }
            if (obj instanceof Double) {
                b(kd4Var, ((Double) obj).doubleValue(), z);
                return;
            }
            if (obj instanceof Float) {
                float floatValue = ((Float) obj).floatValue();
                if (z && floatValue == 0.0f) {
                    return;
                }
                l((j(kd4Var) << 3) | 5);
                this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putFloat(floatValue).array());
                return;
            }
            if (obj instanceof Number) {
                i(kd4Var, ((Number) obj).longValue(), z);
                return;
            }
            if (obj instanceof Boolean) {
                h(kd4Var, ((Boolean) obj).booleanValue() ? 1 : 0, z);
                return;
            }
            if (obj instanceof byte[]) {
                byte[] bArr = (byte[]) obj;
                if (z && bArr.length == 0) {
                    return;
                }
                l((j(kd4Var) << 3) | 2);
                l(bArr.length);
                this.a.write(bArr);
                return;
            }
            wv7 wv7Var = (wv7) this.b.get(obj.getClass());
            if (wv7Var != null) {
                k(wv7Var, kd4Var, obj, z);
                return;
            }
            yic yicVar = (yic) this.c.get(obj.getClass());
            if (yicVar != null) {
                b29 b29Var = this.d;
                b29Var.b = false;
                b29Var.d = kd4Var;
                b29Var.c = z;
                yicVar.a(obj, b29Var);
                return;
            }
            if (obj instanceof ctd) {
                h(kd4Var, ((ctd) obj).zza(), true);
            } else if (obj instanceof Enum) {
                h(kd4Var, ((Enum) obj).ordinal(), true);
            } else {
                k(cjd.g, kd4Var, obj, z);
            }
        }
    }

    @Override // xv7
    public final /* synthetic */ xv7 d(kd4 kd4Var, boolean z) {
        h(kd4Var, z ? 1 : 0, true);
        return this;
    }

    @Override // xv7
    public final /* synthetic */ xv7 e(kd4 kd4Var, int i) {
        h(kd4Var, i, true);
        return this;
    }

    @Override // xv7
    public final xv7 f(kd4 kd4Var, double d) {
        b(kd4Var, d, true);
        return this;
    }

    @Override // xv7
    public final /* synthetic */ xv7 g(kd4 kd4Var, long j) {
        i(kd4Var, j, true);
        return this;
    }

    public final void h(kd4 kd4Var, int i, boolean z) {
        if (z && i == 0) {
            return;
        }
        ptd ptdVar = (ptd) kd4Var.b(ptd.class);
        if (ptdVar == null) {
            throw new r54("Field has no @Protobuf config");
        }
        int ordinal = ptdVar.zzb().ordinal();
        if (ordinal == 0) {
            l(ptdVar.zza() << 3);
            l(i);
        } else if (ordinal == 1) {
            l(ptdVar.zza() << 3);
            l((i << 1) ^ (i >> 31));
        } else {
            if (ordinal != 2) {
                return;
            }
            l((ptdVar.zza() << 3) | 5);
            this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putInt(i).array());
        }
    }

    public final void i(kd4 kd4Var, long j, boolean z) {
        if (z && j == 0) {
            return;
        }
        ptd ptdVar = (ptd) kd4Var.b(ptd.class);
        if (ptdVar == null) {
            throw new r54("Field has no @Protobuf config");
        }
        int ordinal = ptdVar.zzb().ordinal();
        if (ordinal == 0) {
            l(ptdVar.zza() << 3);
            m(j);
        } else if (ordinal == 1) {
            l(ptdVar.zza() << 3);
            m((j << 1) ^ (j >> 63));
        } else {
            if (ordinal != 2) {
                return;
            }
            l((ptdVar.zza() << 3) | 1);
            this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(j).array());
        }
    }

    public final void k(wv7 wv7Var, kd4 kd4Var, Object obj, boolean z) {
        n66 n66Var = new n66((byte) 3);
        n66Var.b = 0L;
        try {
            OutputStream outputStream = this.a;
            this.a = n66Var;
            try {
                wv7Var.a(obj, this);
                this.a = outputStream;
                long j = n66Var.b;
                n66Var.close();
                if (z && j == 0) {
                    return;
                }
                l((j(kd4Var) << 3) | 2);
                m(j);
                wv7Var.a(obj, this);
            } catch (Throwable th) {
                this.a = outputStream;
                throw th;
            }
        } catch (Throwable th2) {
            try {
                n66Var.close();
            } catch (Throwable th3) {
                try {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th2, th3);
                } catch (Exception unused) {
                }
            }
            throw th2;
        }
    }

    public final void l(int i) {
        while (true) {
            long j = i & (-128);
            int i2 = i & ds7.K1;
            OutputStream outputStream = this.a;
            if (j == 0) {
                outputStream.write(i2);
                return;
            } else {
                outputStream.write(i2 | 128);
                i >>>= 7;
            }
        }
    }

    public final void m(long j) {
        while (true) {
            long j2 = (-128) & j;
            int i = ((int) j) & ds7.K1;
            OutputStream outputStream = this.a;
            if (j2 == 0) {
                outputStream.write(i);
                return;
            } else {
                outputStream.write(i | 128);
                j >>>= 7;
            }
        }
    }
}
