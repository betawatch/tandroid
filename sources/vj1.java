// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class vj1 implements tw4 {
    public final d03 a;
    public final int b;
    public final g21 c;
    public final /* synthetic */ byte d;
    public final Object e;

    public vj1(Object obj, d03 d03Var, int i, g21 g21Var, byte b) {
        this.d = b;
        this.a = d03Var;
        this.b = i;
        this.c = g21Var;
        this.e = obj;
    }

    public final Object a(kq4 kq4Var, qz2 qz2Var) {
        Object b = vpe.b(new tj1(kq4Var, this, null, (byte) 0), qz2Var);
        return b == m03.a ? b : mjc.a;
    }

    public final String b() {
        ArrayList arrayList = new ArrayList(4);
        u54 u54Var = u54.a;
        d03 d03Var = this.a;
        if (d03Var != u54Var) {
            arrayList.add("context=" + d03Var);
        }
        int i = this.b;
        if (i != -3) {
            arrayList.add("capacity=" + i);
        }
        g21 g21Var = g21.a;
        g21 g21Var2 = this.c;
        if (g21Var2 != g21Var) {
            arrayList.add("onBufferOverflow=" + g21Var2);
        }
        return getClass().getSimpleName() + '[' + eo2.f(arrayList, ", ", null, null, null, 62) + ']';
    }

    @Override // jq4
    public final Object g(kq4 kq4Var, qz2 qz2Var) {
        Object a;
        switch (this.d) {
            case 1:
                int i = this.b;
                m03 m03Var = m03.a;
                mjc mjcVar = mjc.a;
                if (i == -3) {
                    d03 context = qz2Var.getContext();
                    Boolean bool = Boolean.FALSE;
                    jp2 jp2Var = new jp2((byte) 2);
                    d03 d03Var = this.a;
                    d03 plus = !((Boolean) d03Var.fold(bool, jp2Var)).booleanValue() ? context.plus(d03Var) : dpe.a(context, d03Var, false);
                    if (dy5.a(plus, context)) {
                        a = ((jq4) this.e).g(kq4Var, qz2Var);
                        if (a != m03Var) {
                            a = mjcVar;
                        }
                        if (a != m03Var) {
                            return mjcVar;
                        }
                    } else {
                        bm2 bm2Var = bm2.b;
                        if (dy5.a(plus.get(bm2Var), context.get(bm2Var))) {
                            d03 context2 = qz2Var.getContext();
                            if (!(kq4Var instanceof dha)) {
                                kq4Var = new wq4(kq4Var, context2);
                            }
                            a = u6e.a(plus, kq4Var, etd.b(plus), new uj1(this, null, (byte) 1), qz2Var);
                            if (a != m03Var) {
                                return mjcVar;
                            }
                        }
                    }
                    return a;
                }
                a = a(kq4Var, qz2Var);
                if (a != m03Var) {
                    return mjcVar;
                }
                return a;
            default:
                return a(kq4Var, qz2Var);
        }
    }

    @Override // tw4
    public final jq4 m(int i, g21 g21Var) {
        g21 g21Var2;
        d03 d03Var = this.a;
        d03Var.getClass();
        g21 g21Var3 = g21.a;
        g21 g21Var4 = this.c;
        int i2 = this.b;
        if (g21Var != g21Var3) {
            g21Var2 = g21Var;
        } else {
            if (i2 != -3) {
                if (i != -3) {
                    if (i2 != -2) {
                        if (i != -2) {
                            i += i2;
                            if (i < 0) {
                                i = ConnectionsManager.DEFAULT_DATACENTER_ID;
                            }
                        }
                    }
                }
                i = i2;
            }
            g21Var2 = g21Var4;
        }
        if (d03Var.equals(d03Var) && i == i2 && g21Var2 == g21Var4) {
            return this;
        }
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return new vj1((va3) obj, d03Var, i, g21Var2, (byte) 0);
            default:
                return new vj1((jq4) obj, d03Var, i, g21Var2, (byte) 1);
        }
    }

    public final String toString() {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return "block[" + ((va3) obj) + "] -> " + b();
            default:
                return ((jq4) obj) + " -> " + b();
        }
    }
}
