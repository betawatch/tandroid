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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class y59 implements jz7 {
    public static final Charset e = Charset.forName("UTF-8");
    public static final se4 f = new se4("key", o40.o(o40.n(v59.class, new ty(1))));
    public static final se4 g = new se4("value", o40.o(o40.n(v59.class, new ty(2))));
    public static final h36 h = new h36((byte) 1);
    public OutputStream a;
    public final HashMap b;
    public final HashMap c;
    public final a69 d = new a69(this, (byte) 0);

    public y59(ByteArrayOutputStream byteArrayOutputStream, HashMap hashMap, HashMap hashMap2) {
        this.a = byteArrayOutputStream;
        this.b = hashMap;
        this.c = hashMap2;
    }

    public static int k(se4 se4Var) {
        v59 v59Var = (v59) se4Var.b(v59.class);
        if (v59Var != null) {
            return v59Var.tag();
        }
        throw new p64("Field has no @Protobuf config");
    }

    @Override // jz7
    public final jz7 a(se4 se4Var, Object obj) {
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
        v59 v59Var = (v59) se4Var.b(v59.class);
        if (v59Var == null) {
            throw new p64("Field has no @Protobuf config");
        }
        int ordinal = v59Var.intEncoding().ordinal();
        if (ordinal == 0) {
            l(v59Var.tag() << 3);
            l(i);
        } else if (ordinal == 1) {
            l(v59Var.tag() << 3);
            l((i << 1) ^ (i >> 31));
        } else {
            if (ordinal != 2) {
                return;
            }
            l((v59Var.tag() << 3) | 5);
            this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putInt(i).array());
        }
    }

    @Override // jz7
    public final jz7 d(se4 se4Var, boolean z) {
        c(se4Var, z ? 1 : 0, true);
        return this;
    }

    @Override // jz7
    public final jz7 e(se4 se4Var, int i) {
        c(se4Var, i, true);
        return this;
    }

    @Override // jz7
    public final jz7 f(se4 se4Var, double d) {
        b(se4Var, d, true);
        return this;
    }

    @Override // jz7
    public final jz7 g(se4 se4Var, long j) {
        h(se4Var, j, true);
        return this;
    }

    public final void h(se4 se4Var, long j, boolean z) {
        if (z && j == 0) {
            return;
        }
        v59 v59Var = (v59) se4Var.b(v59.class);
        if (v59Var == null) {
            throw new p64("Field has no @Protobuf config");
        }
        int ordinal = v59Var.intEncoding().ordinal();
        if (ordinal == 0) {
            l(v59Var.tag() << 3);
            m(j);
        } else if (ordinal == 1) {
            l(v59Var.tag() << 3);
            m((j << 1) ^ (j >> 63));
        } else {
            if (ordinal != 2) {
                return;
            }
            l((v59Var.tag() << 3) | 1);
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
            iz7 iz7Var = (iz7) this.b.get(obj.getClass());
            if (iz7Var != null) {
                j(iz7Var, se4Var, obj, z);
                return;
            }
            lnc lncVar = (lnc) this.c.get(obj.getClass());
            if (lncVar != null) {
                a69 a69Var = this.d;
                a69Var.b = false;
                a69Var.d = se4Var;
                a69Var.c = z;
                lncVar.a(obj, a69Var);
                return;
            }
            if (obj instanceof t59) {
                c(se4Var, ((t59) obj).a(), true);
            } else if (obj instanceof Enum) {
                c(se4Var, ((Enum) obj).ordinal(), true);
            } else {
                j(ksd.a, se4Var, obj, z);
            }
        }
    }

    public final void j(iz7 iz7Var, se4 se4Var, Object obj, boolean z) {
        j96 j96Var = new j96((byte) 0);
        j96Var.b = 0L;
        try {
            OutputStream outputStream = this.a;
            this.a = j96Var;
            try {
                iz7Var.a(obj, this);
                this.a = outputStream;
                long j = j96Var.b;
                j96Var.close();
                if (z && j == 0) {
                    return;
                }
                l((k(se4Var) << 3) | 2);
                m(j);
                iz7Var.a(obj, this);
            } catch (Throwable th) {
                this.a = outputStream;
                throw th;
            }
        } catch (Throwable th2) {
            try {
                j96Var.close();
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
                outputStream.write(i & uv7.K1);
                return;
            } else {
                outputStream.write((i & uv7.K1) | 128);
                i >>>= 7;
            }
        }
    }

    public final void m(long j) {
        while (true) {
            long j2 = (-128) & j;
            OutputStream outputStream = this.a;
            if (j2 == 0) {
                outputStream.write(((int) j) & uv7.K1);
                return;
            } else {
                outputStream.write((((int) j) & uv7.K1) | 128);
                j >>>= 7;
            }
        }
    }
}
