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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class xvg implements wt7 {
    public static final Charset e = Charset.forName("UTF-8");
    public static final ob4 f = new ob4("key", b50.o(zlg.i(ovg.class, new jtg(1))));
    public static final ob4 g = new ob4("value", b50.o(zlg.i(ovg.class, new jtg(2))));
    public static final elg h = elg.f;
    public OutputStream a;
    public final HashMap b;
    public final HashMap c;
    public final ly8 d = new ly8(this, (byte) 3);

    public xvg(ByteArrayOutputStream byteArrayOutputStream, HashMap hashMap, HashMap hashMap2) {
        this.a = byteArrayOutputStream;
        this.b = hashMap;
        this.c = hashMap2;
    }

    public static int j(ob4 ob4Var) {
        ovg ovgVar = (ovg) ob4Var.b(ovg.class);
        if (ovgVar != null) {
            return ovgVar.zza();
        }
        throw new h34("Field has no @Protobuf config");
    }

    @Override // wt7
    public final wt7 a(ob4 ob4Var, Object obj) {
        c(ob4Var, obj, true);
        return this;
    }

    public final void b(ob4 ob4Var, double d, boolean z) {
        if (z && d == 0.0d) {
            return;
        }
        l((j(ob4Var) << 3) | 1);
        this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putDouble(d).array());
    }

    public final void c(ob4 ob4Var, Object obj, boolean z) {
        if (obj != null) {
            if (obj instanceof CharSequence) {
                CharSequence charSequence = (CharSequence) obj;
                if (z && charSequence.length() == 0) {
                    return;
                }
                l((j(ob4Var) << 3) | 2);
                byte[] bytes = charSequence.toString().getBytes(e);
                l(bytes.length);
                this.a.write(bytes);
                return;
            }
            if (obj instanceof Collection) {
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    c(ob4Var, it.next(), false);
                }
                return;
            }
            if (obj instanceof Map) {
                Iterator it2 = ((Map) obj).entrySet().iterator();
                while (it2.hasNext()) {
                    k(h, ob4Var, (Map.Entry) it2.next(), false);
                }
                return;
            }
            if (obj instanceof Double) {
                b(ob4Var, ((Double) obj).doubleValue(), z);
                return;
            }
            if (obj instanceof Float) {
                float floatValue = ((Float) obj).floatValue();
                if (z && floatValue == 0.0f) {
                    return;
                }
                l((j(ob4Var) << 3) | 5);
                this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putFloat(floatValue).array());
                return;
            }
            if (obj instanceof Number) {
                i(ob4Var, ((Number) obj).longValue(), z);
                return;
            }
            if (obj instanceof Boolean) {
                h(ob4Var, ((Boolean) obj).booleanValue() ? 1 : 0, z);
                return;
            }
            if (obj instanceof byte[]) {
                byte[] bArr = (byte[]) obj;
                if (z && bArr.length == 0) {
                    return;
                }
                l((j(ob4Var) << 3) | 2);
                l(bArr.length);
                this.a.write(bArr);
                return;
            }
            vt7 vt7Var = (vt7) this.b.get(obj.getClass());
            if (vt7Var != null) {
                k(vt7Var, ob4Var, obj, z);
                return;
            }
            gkf gkfVar = (gkf) this.c.get(obj.getClass());
            if (gkfVar != null) {
                ly8 ly8Var = this.d;
                ly8Var.b = false;
                ly8Var.d = ob4Var;
                ly8Var.c = z;
                gkfVar.a(obj, ly8Var);
                return;
            }
            if (obj instanceof bvg) {
                h(ob4Var, ((bvg) obj).zza(), true);
            } else if (obj instanceof Enum) {
                h(ob4Var, ((Enum) obj).ordinal(), true);
            } else {
                k(elg.g, ob4Var, obj, z);
            }
        }
    }

    @Override // wt7
    public final /* synthetic */ wt7 d(ob4 ob4Var, boolean z) {
        h(ob4Var, z ? 1 : 0, true);
        return this;
    }

    @Override // wt7
    public final /* synthetic */ wt7 e(ob4 ob4Var, int i) {
        h(ob4Var, i, true);
        return this;
    }

    @Override // wt7
    public final wt7 f(ob4 ob4Var, double d) {
        b(ob4Var, d, true);
        return this;
    }

    @Override // wt7
    public final /* synthetic */ wt7 g(ob4 ob4Var, long j) {
        i(ob4Var, j, true);
        return this;
    }

    public final void h(ob4 ob4Var, int i, boolean z) {
        if (z && i == 0) {
            return;
        }
        ovg ovgVar = (ovg) ob4Var.b(ovg.class);
        if (ovgVar == null) {
            throw new h34("Field has no @Protobuf config");
        }
        int ordinal = ovgVar.zzb().ordinal();
        if (ordinal == 0) {
            l(ovgVar.zza() << 3);
            l(i);
        } else if (ordinal == 1) {
            l(ovgVar.zza() << 3);
            l((i << 1) ^ (i >> 31));
        } else {
            if (ordinal != 2) {
                return;
            }
            l((ovgVar.zza() << 3) | 5);
            this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putInt(i).array());
        }
    }

    public final void i(ob4 ob4Var, long j, boolean z) {
        if (z && j == 0) {
            return;
        }
        ovg ovgVar = (ovg) ob4Var.b(ovg.class);
        if (ovgVar == null) {
            throw new h34("Field has no @Protobuf config");
        }
        int ordinal = ovgVar.zzb().ordinal();
        if (ordinal == 0) {
            l(ovgVar.zza() << 3);
            m(j);
        } else if (ordinal == 1) {
            l(ovgVar.zza() << 3);
            m((j << 1) ^ (j >> 63));
        } else {
            if (ordinal != 2) {
                return;
            }
            l((ovgVar.zza() << 3) | 1);
            this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(j).array());
        }
    }

    public final void k(vt7 vt7Var, ob4 ob4Var, Object obj, boolean z) {
        a46 a46Var = new a46((byte) 3);
        a46Var.b = 0L;
        try {
            OutputStream outputStream = this.a;
            this.a = a46Var;
            try {
                vt7Var.a(obj, this);
                this.a = outputStream;
                long j = a46Var.b;
                a46Var.close();
                if (z && j == 0) {
                    return;
                }
                l((j(ob4Var) << 3) | 2);
                m(j);
                vt7Var.a(obj, this);
            } catch (Throwable th) {
                this.a = outputStream;
                throw th;
            }
        } catch (Throwable th2) {
            try {
                a46Var.close();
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
            int i2 = i & jq7.K1;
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
            int i = ((int) j) & jq7.K1;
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
