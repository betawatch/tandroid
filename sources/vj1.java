// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class vj1 implements uw4 {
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

    public final Object a(lq4 lq4Var, qz2 qz2Var) {
        Object b = xpe.b(new tj1(lq4Var, this, null, (byte) 0), qz2Var);
        return b == m03.a ? b : ojc.a;
    }

    public final String b() {
        ArrayList arrayList = new ArrayList(4);
        v54 v54Var = v54.a;
        d03 d03Var = this.a;
        if (d03Var != v54Var) {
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

    @Override // kq4
    public final Object g(lq4 lq4Var, qz2 qz2Var) {
        Object a;
        switch (this.d) {
            case 1:
                int i = this.b;
                m03 m03Var = m03.a;
                ojc ojcVar = ojc.a;
                if (i == -3) {
                    d03 context = qz2Var.getContext();
                    Boolean bool = Boolean.FALSE;
                    jp2 jp2Var = new jp2((byte) 2);
                    d03 d03Var = this.a;
                    d03 plus = !((Boolean) d03Var.fold(bool, jp2Var)).booleanValue() ? context.plus(d03Var) : fpe.a(context, d03Var, false);
                    if (ey5.a(plus, context)) {
                        a = ((kq4) this.e).g(lq4Var, qz2Var);
                        if (a != m03Var) {
                            a = ojcVar;
                        }
                        if (a != m03Var) {
                            return ojcVar;
                        }
                    } else {
                        bm2 bm2Var = bm2.b;
                        if (ey5.a(plus.get(bm2Var), context.get(bm2Var))) {
                            d03 context2 = qz2Var.getContext();
                            if (!(lq4Var instanceof eha)) {
                                lq4Var = new xq4(lq4Var, context2);
                            }
                            a = w6e.a(plus, lq4Var, gtd.b(plus), new uj1(this, null, (byte) 1), qz2Var);
                            if (a != m03Var) {
                                return ojcVar;
                            }
                        }
                    }
                    return a;
                }
                a = a(lq4Var, qz2Var);
                if (a != m03Var) {
                    return ojcVar;
                }
                return a;
            default:
                return a(lq4Var, qz2Var);
        }
    }

    @Override // uw4
    public final kq4 m(int i, g21 g21Var) {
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
                return new vj1((kq4) obj, d03Var, i, g21Var2, (byte) 1);
        }
    }

    public final String toString() {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return "block[" + ((va3) obj) + "] -> " + b();
            default:
                return ((kq4) obj) + " -> " + b();
        }
    }
}
