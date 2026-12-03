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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class ztd implements yv7 {
    public static final Charset e = Charset.forName("UTF-8");
    public static final ld4 f = new ld4("key", z00.n(utb.p(qtd.class, new lrd(1))));
    public static final ld4 g = new ld4("value", z00.n(utb.p(qtd.class, new lrd(2))));
    public static final djd h = djd.f;
    public OutputStream a;
    public final HashMap b;
    public final HashMap c;
    public final c29 d = new c29(this, (byte) 3);

    public ztd(ByteArrayOutputStream byteArrayOutputStream, HashMap hashMap, HashMap hashMap2) {
        this.a = byteArrayOutputStream;
        this.b = hashMap;
        this.c = hashMap2;
    }

    public static int j(ld4 ld4Var) {
        qtd qtdVar = (qtd) ld4Var.b(qtd.class);
        if (qtdVar != null) {
            return qtdVar.zza();
        }
        throw new r54("Field has no @Protobuf config");
    }

    @Override // yv7
    public final yv7 a(ld4 ld4Var, Object obj) {
        c(ld4Var, obj, true);
        return this;
    }

    public final void b(ld4 ld4Var, double d, boolean z) {
        if (z && d == 0.0d) {
            return;
        }
        l((j(ld4Var) << 3) | 1);
        this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putDouble(d).array());
    }

    public final void c(ld4 ld4Var, Object obj, boolean z) {
        if (obj != null) {
            if (obj instanceof CharSequence) {
                CharSequence charSequence = (CharSequence) obj;
                if (z && charSequence.length() == 0) {
                    return;
                }
                l((j(ld4Var) << 3) | 2);
                byte[] bytes = charSequence.toString().getBytes(e);
                l(bytes.length);
                this.a.write(bytes);
                return;
            }
            if (obj instanceof Collection) {
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    c(ld4Var, it.next(), false);
                }
                return;
            }
            if (obj instanceof Map) {
                Iterator it2 = ((Map) obj).entrySet().iterator();
                while (it2.hasNext()) {
                    k(h, ld4Var, (Map.Entry) it2.next(), false);
                }
                return;
            }
            if (obj instanceof Double) {
                b(ld4Var, ((Double) obj).doubleValue(), z);
                return;
            }
            if (obj instanceof Float) {
                float floatValue = ((Float) obj).floatValue();
                if (z && floatValue == 0.0f) {
                    return;
                }
                l((j(ld4Var) << 3) | 5);
                this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putFloat(floatValue).array());
                return;
            }
            if (obj instanceof Number) {
                i(ld4Var, ((Number) obj).longValue(), z);
                return;
            }
            if (obj instanceof Boolean) {
                h(ld4Var, ((Boolean) obj).booleanValue() ? 1 : 0, z);
                return;
            }
            if (obj instanceof byte[]) {
                byte[] bArr = (byte[]) obj;
                if (z && bArr.length == 0) {
                    return;
                }
                l((j(ld4Var) << 3) | 2);
                l(bArr.length);
                this.a.write(bArr);
                return;
            }
            xv7 xv7Var = (xv7) this.b.get(obj.getClass());
            if (xv7Var != null) {
                k(xv7Var, ld4Var, obj, z);
                return;
            }
            zic zicVar = (zic) this.c.get(obj.getClass());
            if (zicVar != null) {
                c29 c29Var = this.d;
                c29Var.b = false;
                c29Var.d = ld4Var;
                c29Var.c = z;
                zicVar.a(obj, c29Var);
                return;
            }
            if (obj instanceof dtd) {
                h(ld4Var, ((dtd) obj).zza(), true);
            } else if (obj instanceof Enum) {
                h(ld4Var, ((Enum) obj).ordinal(), true);
            } else {
                k(djd.g, ld4Var, obj, z);
            }
        }
    }

    @Override // yv7
    public final /* synthetic */ yv7 d(ld4 ld4Var, boolean z) {
        h(ld4Var, z ? 1 : 0, true);
        return this;
    }

    @Override // yv7
    public final /* synthetic */ yv7 e(ld4 ld4Var, int i) {
        h(ld4Var, i, true);
        return this;
    }

    @Override // yv7
    public final yv7 f(ld4 ld4Var, double d) {
        b(ld4Var, d, true);
        return this;
    }

    @Override // yv7
    public final /* synthetic */ yv7 g(ld4 ld4Var, long j) {
        i(ld4Var, j, true);
        return this;
    }

    public final void h(ld4 ld4Var, int i, boolean z) {
        if (z && i == 0) {
            return;
        }
        qtd qtdVar = (qtd) ld4Var.b(qtd.class);
        if (qtdVar == null) {
            throw new r54("Field has no @Protobuf config");
        }
        int ordinal = qtdVar.zzb().ordinal();
        if (ordinal == 0) {
            l(qtdVar.zza() << 3);
            l(i);
        } else if (ordinal == 1) {
            l(qtdVar.zza() << 3);
            l((i << 1) ^ (i >> 31));
        } else {
            if (ordinal != 2) {
                return;
            }
            l((qtdVar.zza() << 3) | 5);
            this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putInt(i).array());
        }
    }

    public final void i(ld4 ld4Var, long j, boolean z) {
        if (z && j == 0) {
            return;
        }
        qtd qtdVar = (qtd) ld4Var.b(qtd.class);
        if (qtdVar == null) {
            throw new r54("Field has no @Protobuf config");
        }
        int ordinal = qtdVar.zzb().ordinal();
        if (ordinal == 0) {
            l(qtdVar.zza() << 3);
            m(j);
        } else if (ordinal == 1) {
            l(qtdVar.zza() << 3);
            m((j << 1) ^ (j >> 63));
        } else {
            if (ordinal != 2) {
                return;
            }
            l((qtdVar.zza() << 3) | 1);
            this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(j).array());
        }
    }

    public final void k(xv7 xv7Var, ld4 ld4Var, Object obj, boolean z) {
        o66 o66Var = new o66((byte) 3);
        o66Var.b = 0L;
        try {
            OutputStream outputStream = this.a;
            this.a = o66Var;
            try {
                xv7Var.a(obj, this);
                this.a = outputStream;
                long j = o66Var.b;
                o66Var.close();
                if (z && j == 0) {
                    return;
                }
                l((j(ld4Var) << 3) | 2);
                m(j);
                xv7Var.a(obj, this);
            } catch (Throwable th) {
                this.a = outputStream;
                throw th;
            }
        } catch (Throwable th2) {
            try {
                o66Var.close();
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
            int i2 = i & es7.K1;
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
            int i = ((int) j) & es7.K1;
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
