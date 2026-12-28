// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class xj1 implements xx4 {
    public final hz2 a;
    public final int b;
    public final q21 c;
    public final /* synthetic */ byte d;
    public final Object e;

    public xj1(Object obj, hz2 hz2Var, int i, q21 q21Var, byte b) {
        this.d = b;
        this.a = hz2Var;
        this.b = i;
        this.c = q21Var;
        this.e = obj;
    }

    public final Object a(fr4 fr4Var, uy2 uy2Var) {
        Object b = bfh.b(new vj1(fr4Var, this, null, (byte) 0), uy2Var);
        return b == qz2.a ? b : j4f.a;
    }

    public final String b() {
        ArrayList arrayList = new ArrayList(4);
        z54 z54Var = z54.a;
        hz2 hz2Var = this.a;
        if (hz2Var != z54Var) {
            arrayList.add("context=" + hz2Var);
        }
        int i = this.b;
        if (i != -3) {
            arrayList.add("capacity=" + i);
        }
        q21 q21Var = q21.a;
        q21 q21Var2 = this.c;
        if (q21Var2 != q21Var) {
            arrayList.add("onBufferOverflow=" + q21Var2);
        }
        return getClass().getSimpleName() + '[' + mn2.f(arrayList, ", ", null, null, null, 62) + ']';
    }

    @Override // er4
    public final Object f(fr4 fr4Var, uy2 uy2Var) {
        Object a;
        switch (this.d) {
            case 1:
                int i = this.b;
                qz2 qz2Var = qz2.a;
                j4f j4fVar = j4f.a;
                if (i == -3) {
                    hz2 context = uy2Var.getContext();
                    Boolean bool = Boolean.FALSE;
                    to2 to2Var = new to2((byte) 2);
                    hz2 hz2Var = this.a;
                    hz2 plus = !((Boolean) hz2Var.fold(bool, to2Var)).booleanValue() ? context.plus(hz2Var) : xdh.a(context, hz2Var, false);
                    if (uy5.a(plus, context)) {
                        a = ((er4) this.e).f(fr4Var, uy2Var);
                        if (a != qz2Var) {
                            a = j4fVar;
                        }
                        if (a != qz2Var) {
                            return j4fVar;
                        }
                    } else {
                        dm5 dm5Var = dm5.b;
                        if (uy5.a(plus.get(dm5Var), context.get(dm5Var))) {
                            hz2 context2 = uy2Var.getContext();
                            if (!(fr4Var instanceof gga)) {
                                fr4Var = new qr4(fr4Var, context2);
                            }
                            a = dvg.a(plus, fr4Var, wfg.b(plus), new wj1(this, null, (byte) 1), uy2Var);
                            if (a != qz2Var) {
                                return j4fVar;
                            }
                        }
                    }
                    return a;
                }
                a = a(fr4Var, uy2Var);
                if (a != qz2Var) {
                    return j4fVar;
                }
                return a;
            default:
                return a(fr4Var, uy2Var);
        }
    }

    @Override // xx4
    public final er4 l(int i, q21 q21Var) {
        q21 q21Var2;
        hz2 hz2Var = this.a;
        hz2Var.getClass();
        q21 q21Var3 = q21.a;
        q21 q21Var4 = this.c;
        int i2 = this.b;
        if (q21Var != q21Var3) {
            q21Var2 = q21Var;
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
            q21Var2 = q21Var4;
        }
        if (hz2Var.equals(hz2Var) && i == i2 && q21Var2 == q21Var4) {
            return this;
        }
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return new xj1((aa3) obj, hz2Var, i, q21Var2, (byte) 0);
            default:
                return new xj1((er4) obj, hz2Var, i, q21Var2, (byte) 1);
        }
    }

    public final String toString() {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return "block[" + ((aa3) obj) + "] -> " + b();
            default:
                return ((er4) obj) + " -> " + b();
        }
    }
}
