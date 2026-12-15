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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class w59 implements hz7 {
    public static final Charset e = Charset.forName("UTF-8");
    public static final se4 f = new se4("key", o40.o(o40.n(t59.class, new ty(1))));
    public static final se4 g = new se4("value", o40.o(o40.n(t59.class, new ty(2))));
    public static final f36 h = new f36((byte) 1);
    public OutputStream a;
    public final HashMap b;
    public final HashMap c;
    public final y59 d = new y59(this, (byte) 0);

    public w59(ByteArrayOutputStream byteArrayOutputStream, HashMap hashMap, HashMap hashMap2) {
        this.a = byteArrayOutputStream;
        this.b = hashMap;
        this.c = hashMap2;
    }

    public static int k(se4 se4Var) {
        t59 t59Var = (t59) se4Var.b(t59.class);
        if (t59Var != null) {
            return t59Var.tag();
        }
        throw new p64("Field has no @Protobuf config");
    }

    @Override // hz7
    public final hz7 a(se4 se4Var, Object obj) {
        i(se4Var, obj, true);
        return this;
    }

    public final void b(se4 se4Var, double d, boolean z) {
        if (z && d == 0.0d) {
            return;
        }
        l((k(se4Var) << 3) | 1);
        this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putDouble(d).array());
    }

    public final void c(se4 se4Var, int i, boolean z) {
        if (z && i == 0) {
            return;
        }
        t59 t59Var = (t59) se4Var.b(t59.class);
        if (t59Var == null) {
            throw new p64("Field has no @Protobuf config");
        }
        int ordinal = t59Var.intEncoding().ordinal();
        if (ordinal == 0) {
            l(t59Var.tag() << 3);
            l(i);
        } else if (ordinal == 1) {
            l(t59Var.tag() << 3);
            l((i << 1) ^ (i >> 31));
        } else {
            if (ordinal != 2) {
                return;
            }
            l((t59Var.tag() << 3) | 5);
            this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putInt(i).array());
        }
    }

    @Override // hz7
    public final hz7 d(se4 se4Var, boolean z) {
        c(se4Var, z ? 1 : 0, true);
        return this;
    }

    @Override // hz7
    public final hz7 e(se4 se4Var, int i) {
        c(se4Var, i, true);
        return this;
    }

    @Override // hz7
    public final hz7 f(se4 se4Var, double d) {
        b(se4Var, d, true);
        return this;
    }

    @Override // hz7
    public final hz7 g(se4 se4Var, long j) {
        h(se4Var, j, true);
        return this;
    }

    public final void h(se4 se4Var, long j, boolean z) {
        if (z && j == 0) {
            return;
        }
        t59 t59Var = (t59) se4Var.b(t59.class);
        if (t59Var == null) {
            throw new p64("Field has no @Protobuf config");
        }
        int ordinal = t59Var.intEncoding().ordinal();
        if (ordinal == 0) {
            l(t59Var.tag() << 3);
            m(j);
        } else if (ordinal == 1) {
            l(t59Var.tag() << 3);
            m((j << 1) ^ (j >> 63));
        } else {
            if (ordinal != 2) {
                return;
            }
            l((t59Var.tag() << 3) | 1);
            this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(j).array());
        }
    }

    public final void i(se4 se4Var, Object obj, boolean z) {
        if (obj != null) {
            if (obj instanceof CharSequence) {
                CharSequence charSequence = (CharSequence) obj;
                if (z && charSequence.length() == 0) {
                    return;
                }
                l((k(se4Var) << 3) | 2);
                byte[] bytes = charSequence.toString().getBytes(e);
                l(bytes.length);
                this.a.write(bytes);
                return;
            }
            if (obj instanceof Collection) {
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    i(se4Var, it.next(), false);
                }
                return;
            }
            if (obj instanceof Map) {
                Iterator it2 = ((Map) obj).entrySet().iterator();
                while (it2.hasNext()) {
                    j(h, se4Var, (Map.Entry) it2.next(), false);
                }
                return;
            }
            if (obj instanceof Double) {
                b(se4Var, ((Double) obj).doubleValue(), z);
                return;
            }
            if (obj instanceof Float) {
                float floatValue = ((Float) obj).floatValue();
                if (z && floatValue == 0.0f) {
                    return;
                }
                l((k(se4Var) << 3) | 5);
                this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putFloat(floatValue).array());
                return;
            }
            if (obj instanceof Number) {
                h(se4Var, ((Number) obj).longValue(), z);
                return;
            }
            if (obj instanceof Boolean) {
                c(se4Var, ((Boolean) obj).booleanValue() ? 1 : 0, z);
                return;
            }
            if (obj instanceof byte[]) {
                byte[] bArr = (byte[]) obj;
                if (z && bArr.length == 0) {
                    return;
                }
                l((k(se4Var) << 3) | 2);
                l(bArr.length);
                this.a.write(bArr);
                return;
            }
            gz7 gz7Var = (gz7) this.b.get(obj.getClass());
            if (gz7Var != null) {
                j(gz7Var, se4Var, obj, z);
                return;
            }
            inc incVar = (inc) this.c.get(obj.getClass());
            if (incVar != null) {
                y59 y59Var = this.d;
                y59Var.b = false;
                y59Var.d = se4Var;
                y59Var.c = z;
                incVar.a(obj, y59Var);
                return;
            }
            if (obj instanceof r59) {
                c(se4Var, ((r59) obj).a(), true);
            } else if (obj instanceof Enum) {
                c(se4Var, ((Enum) obj).ordinal(), true);
            } else {
                j(isd.a, se4Var, obj, z);
            }
        }
    }

    public final void j(gz7 gz7Var, se4 se4Var, Object obj, boolean z) {
        h96 h96Var = new h96((byte) 0);
        h96Var.b = 0L;
        try {
            OutputStream outputStream = this.a;
            this.a = h96Var;
            try {
                gz7Var.a(obj, this);
                this.a = outputStream;
                long j = h96Var.b;
                h96Var.close();
                if (z && j == 0) {
                    return;
                }
                l((k(se4Var) << 3) | 2);
                m(j);
                gz7Var.a(obj, this);
            } catch (Throwable th) {
                this.a = outputStream;
                throw th;
            }
        } catch (Throwable th2) {
            try {
                h96Var.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    public final void l(int i) {
        while (true) {
            long j = i & (-128);
            OutputStream outputStream = this.a;
            if (j == 0) {
                outputStream.write(i & sv7.K1);
                return;
            } else {
                outputStream.write((i & sv7.K1) | 128);
                i >>>= 7;
            }
        }
    }

    public final void m(long j) {
        while (true) {
            long j2 = (-128) & j;
            OutputStream outputStream = this.a;
            if (j2 == 0) {
                outputStream.write(((int) j) & sv7.K1);
                return;
            } else {
                outputStream.write((((int) j) & sv7.K1) | 128);
                j >>>= 7;
            }
        }
    }
}
