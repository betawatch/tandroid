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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class vkg implements nz7 {
    public static final Charset e = Charset.forName("UTF-8");
    public static final kf4 f = new kf4("key", h50.o(fhg.h(mkg.class, new hig(1))));
    public static final kf4 g = new kf4("value", h50.o(fhg.h(mkg.class, new hig(2))));
    public static final bag h = bag.f;
    public OutputStream a;
    public final HashMap b;
    public final HashMap c;
    public final k59 d = new k59(this, (byte) 3);

    public vkg(ByteArrayOutputStream byteArrayOutputStream, HashMap hashMap, HashMap hashMap2) {
        this.a = byteArrayOutputStream;
        this.b = hashMap;
        this.c = hashMap2;
    }

    public static int j(kf4 kf4Var) {
        mkg mkgVar = (mkg) kf4Var.b(mkg.class);
        if (mkgVar != null) {
            return mkgVar.zza();
        }
        throw new w64("Field has no @Protobuf config");
    }

    @Override // nz7
    public final nz7 a(kf4 kf4Var, Object obj) {
        c(kf4Var, obj, true);
        return this;
    }

    public final void b(kf4 kf4Var, double d, boolean z) {
        if (z && d == 0.0d) {
            return;
        }
        l((j(kf4Var) << 3) | 1);
        this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putDouble(d).array());
    }

    public final void c(kf4 kf4Var, Object obj, boolean z) {
        if (obj != null) {
            if (obj instanceof CharSequence) {
                CharSequence charSequence = (CharSequence) obj;
                if (z && charSequence.length() == 0) {
                    return;
                }
                l((j(kf4Var) << 3) | 2);
                byte[] bytes = charSequence.toString().getBytes(e);
                l(bytes.length);
                this.a.write(bytes);
                return;
            }
            if (obj instanceof Collection) {
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    c(kf4Var, it.next(), false);
                }
                return;
            }
            if (obj instanceof Map) {
                Iterator it2 = ((Map) obj).entrySet().iterator();
                while (it2.hasNext()) {
                    k(h, kf4Var, (Map.Entry) it2.next(), false);
                }
                return;
            }
            if (obj instanceof Double) {
                b(kf4Var, ((Double) obj).doubleValue(), z);
                return;
            }
            if (obj instanceof Float) {
                float floatValue = ((Float) obj).floatValue();
                if (z && floatValue == 0.0f) {
                    return;
                }
                l((j(kf4Var) << 3) | 5);
                this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putFloat(floatValue).array());
                return;
            }
            if (obj instanceof Number) {
                i(kf4Var, ((Number) obj).longValue(), z);
                return;
            }
            if (obj instanceof Boolean) {
                h(kf4Var, ((Boolean) obj).booleanValue() ? 1 : 0, z);
                return;
            }
            if (obj instanceof byte[]) {
                byte[] bArr = (byte[]) obj;
                if (z && bArr.length == 0) {
                    return;
                }
                l((j(kf4Var) << 3) | 2);
                l(bArr.length);
                this.a.write(bArr);
                return;
            }
            mz7 mz7Var = (mz7) this.b.get(obj.getClass());
            if (mz7Var != null) {
                k(mz7Var, kf4Var, obj, z);
                return;
            }
            m8f m8fVar = (m8f) this.c.get(obj.getClass());
            if (m8fVar != null) {
                k59 k59Var = this.d;
                k59Var.b = false;
                k59Var.d = kf4Var;
                k59Var.c = z;
                m8fVar.a(obj, k59Var);
                return;
            }
            if (obj instanceof zjg) {
                h(kf4Var, ((zjg) obj).zza(), true);
            } else if (obj instanceof Enum) {
                h(kf4Var, ((Enum) obj).ordinal(), true);
            } else {
                k(bag.g, kf4Var, obj, z);
            }
        }
    }

    @Override // nz7
    public final /* synthetic */ nz7 d(kf4 kf4Var, boolean z) {
        h(kf4Var, z ? 1 : 0, true);
        return this;
    }

    @Override // nz7
    public final /* synthetic */ nz7 e(kf4 kf4Var, int i) {
        h(kf4Var, i, true);
        return this;
    }

    @Override // nz7
    public final nz7 f(kf4 kf4Var, double d) {
        b(kf4Var, d, true);
        return this;
    }

    @Override // nz7
    public final /* synthetic */ nz7 g(kf4 kf4Var, long j) {
        i(kf4Var, j, true);
        return this;
    }

    public final void h(kf4 kf4Var, int i, boolean z) {
        if (z && i == 0) {
            return;
        }
        mkg mkgVar = (mkg) kf4Var.b(mkg.class);
        if (mkgVar == null) {
            throw new w64("Field has no @Protobuf config");
        }
        int ordinal = mkgVar.zzb().ordinal();
        if (ordinal == 0) {
            l(mkgVar.zza() << 3);
            l(i);
        } else if (ordinal == 1) {
            l(mkgVar.zza() << 3);
            l((i << 1) ^ (i >> 31));
        } else {
            if (ordinal != 2) {
                return;
            }
            l((mkgVar.zza() << 3) | 5);
            this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putInt(i).array());
        }
    }

    public final void i(kf4 kf4Var, long j, boolean z) {
        if (z && j == 0) {
            return;
        }
        mkg mkgVar = (mkg) kf4Var.b(mkg.class);
        if (mkgVar == null) {
            throw new w64("Field has no @Protobuf config");
        }
        int ordinal = mkgVar.zzb().ordinal();
        if (ordinal == 0) {
            l(mkgVar.zza() << 3);
            m(j);
        } else if (ordinal == 1) {
            l(mkgVar.zza() << 3);
            m((j << 1) ^ (j >> 63));
        } else {
            if (ordinal != 2) {
                return;
            }
            l((mkgVar.zza() << 3) | 1);
            this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(j).array());
        }
    }

    public final void k(mz7 mz7Var, kf4 kf4Var, Object obj, boolean z) {
        m96 m96Var = new m96((byte) 3);
        m96Var.b = 0L;
        try {
            OutputStream outputStream = this.a;
            this.a = m96Var;
            try {
                mz7Var.a(obj, this);
                this.a = outputStream;
                long j = m96Var.b;
                m96Var.close();
                if (z && j == 0) {
                    return;
                }
                l((j(kf4Var) << 3) | 2);
                m(j);
                mz7Var.a(obj, this);
            } catch (Throwable th) {
                this.a = outputStream;
                throw th;
            }
        } catch (Throwable th2) {
            try {
                m96Var.close();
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
            int i2 = i & yv7.K1;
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
            int i = ((int) j) & yv7.K1;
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
