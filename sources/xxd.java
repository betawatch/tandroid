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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class xxd implements dz7 {
    public static final Charset e = Charset.forName("UTF-8");
    public static final pe4 f = new pe4("key", o40.o(c4c.p(nxd.class, new ivd(1))));
    public static final pe4 g = new pe4("value", o40.o(c4c.p(nxd.class, new ivd(2))));
    public static final cnd h = cnd.f;
    public OutputStream a;
    public final HashMap b;
    public final HashMap c;
    public final u59 d = new u59(this, (byte) 3);

    public xxd(ByteArrayOutputStream byteArrayOutputStream, HashMap hashMap, HashMap hashMap2) {
        this.a = byteArrayOutputStream;
        this.b = hashMap;
        this.c = hashMap2;
    }

    public static int j(pe4 pe4Var) {
        nxd nxdVar = (nxd) pe4Var.b(nxd.class);
        if (nxdVar != null) {
            return nxdVar.zza();
        }
        throw new m64("Field has no @Protobuf config");
    }

    @Override // dz7
    public final dz7 a(pe4 pe4Var, Object obj) {
        c(pe4Var, obj, true);
        return this;
    }

    public final void b(pe4 pe4Var, double d, boolean z) {
        if (z && d == 0.0d) {
            return;
        }
        l((j(pe4Var) << 3) | 1);
        this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putDouble(d).array());
    }

    public final void c(pe4 pe4Var, Object obj, boolean z) {
        if (obj != null) {
            if (obj instanceof CharSequence) {
                CharSequence charSequence = (CharSequence) obj;
                if (z && charSequence.length() == 0) {
                    return;
                }
                l((j(pe4Var) << 3) | 2);
                byte[] bytes = charSequence.toString().getBytes(e);
                l(bytes.length);
                this.a.write(bytes);
                return;
            }
            if (obj instanceof Collection) {
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    c(pe4Var, it.next(), false);
                }
                return;
            }
            if (obj instanceof Map) {
                Iterator it2 = ((Map) obj).entrySet().iterator();
                while (it2.hasNext()) {
                    k(h, pe4Var, (Map.Entry) it2.next(), false);
                }
                return;
            }
            if (obj instanceof Double) {
                b(pe4Var, ((Double) obj).doubleValue(), z);
                return;
            }
            if (obj instanceof Float) {
                float floatValue = ((Float) obj).floatValue();
                if (z && floatValue == 0.0f) {
                    return;
                }
                l((j(pe4Var) << 3) | 5);
                this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putFloat(floatValue).array());
                return;
            }
            if (obj instanceof Number) {
                i(pe4Var, ((Number) obj).longValue(), z);
                return;
            }
            if (obj instanceof Boolean) {
                h(pe4Var, ((Boolean) obj).booleanValue() ? 1 : 0, z);
                return;
            }
            if (obj instanceof byte[]) {
                byte[] bArr = (byte[]) obj;
                if (z && bArr.length == 0) {
                    return;
                }
                l((j(pe4Var) << 3) | 2);
                l(bArr.length);
                this.a.write(bArr);
                return;
            }
            cz7 cz7Var = (cz7) this.b.get(obj.getClass());
            if (cz7Var != null) {
                k(cz7Var, pe4Var, obj, z);
                return;
            }
            zmc zmcVar = (zmc) this.c.get(obj.getClass());
            if (zmcVar != null) {
                u59 u59Var = this.d;
                u59Var.b = false;
                u59Var.d = pe4Var;
                u59Var.c = z;
                zmcVar.a(obj, u59Var);
                return;
            }
            if (obj instanceof axd) {
                h(pe4Var, ((axd) obj).zza(), true);
            } else if (obj instanceof Enum) {
                h(pe4Var, ((Enum) obj).ordinal(), true);
            } else {
                k(cnd.g, pe4Var, obj, z);
            }
        }
    }

    @Override // dz7
    public final /* synthetic */ dz7 d(pe4 pe4Var, boolean z) {
        h(pe4Var, z ? 1 : 0, true);
        return this;
    }

    @Override // dz7
    public final /* synthetic */ dz7 e(pe4 pe4Var, int i) {
        h(pe4Var, i, true);
        return this;
    }

    @Override // dz7
    public final dz7 f(pe4 pe4Var, double d) {
        b(pe4Var, d, true);
        return this;
    }

    @Override // dz7
    public final /* synthetic */ dz7 g(pe4 pe4Var, long j) {
        i(pe4Var, j, true);
        return this;
    }

    public final void h(pe4 pe4Var, int i, boolean z) {
        if (z && i == 0) {
            return;
        }
        nxd nxdVar = (nxd) pe4Var.b(nxd.class);
        if (nxdVar == null) {
            throw new m64("Field has no @Protobuf config");
        }
        int ordinal = nxdVar.zzb().ordinal();
        if (ordinal == 0) {
            l(nxdVar.zza() << 3);
            l(i);
        } else if (ordinal == 1) {
            l(nxdVar.zza() << 3);
            l((i << 1) ^ (i >> 31));
        } else {
            if (ordinal != 2) {
                return;
            }
            l((nxdVar.zza() << 3) | 5);
            this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putInt(i).array());
        }
    }

    public final void i(pe4 pe4Var, long j, boolean z) {
        if (z && j == 0) {
            return;
        }
        nxd nxdVar = (nxd) pe4Var.b(nxd.class);
        if (nxdVar == null) {
            throw new m64("Field has no @Protobuf config");
        }
        int ordinal = nxdVar.zzb().ordinal();
        if (ordinal == 0) {
            l(nxdVar.zza() << 3);
            m(j);
        } else if (ordinal == 1) {
            l(nxdVar.zza() << 3);
            m((j << 1) ^ (j >> 63));
        } else {
            if (ordinal != 2) {
                return;
            }
            l((nxdVar.zza() << 3) | 1);
            this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(j).array());
        }
    }

    public final void k(cz7 cz7Var, pe4 pe4Var, Object obj, boolean z) {
        e96 e96Var = new e96((byte) 3);
        e96Var.b = 0L;
        try {
            OutputStream outputStream = this.a;
            this.a = e96Var;
            try {
                cz7Var.a(obj, this);
                this.a = outputStream;
                long j = e96Var.b;
                e96Var.close();
                if (z && j == 0) {
                    return;
                }
                l((j(pe4Var) << 3) | 2);
                m(j);
                cz7Var.a(obj, this);
            } catch (Throwable th) {
                this.a = outputStream;
                throw th;
            }
        } catch (Throwable th2) {
            try {
                e96Var.close();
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
            int i2 = i & ov7.K1;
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
            int i = ((int) j) & ov7.K1;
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
