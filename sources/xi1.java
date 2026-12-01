// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class xi1 implements tu4 {
    public final qy2 a;
    public final int b;
    public final j11 c;
    public final /* synthetic */ byte d;
    public final Object e;

    public xi1(Object obj, qy2 qy2Var, int i, j11 j11Var, byte b) {
        this.d = b;
        this.a = qy2Var;
        this.b = i;
        this.c = j11Var;
        this.e = obj;
    }

    @Override // tu4
    public final lo4 D(int i, j11 j11Var) {
        j11 j11Var2;
        qy2 qy2Var = this.a;
        qy2Var.getClass();
        j11 j11Var3 = j11.a;
        j11 j11Var4 = this.c;
        int i2 = this.b;
        if (j11Var != j11Var3) {
            j11Var2 = j11Var;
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
            j11Var2 = j11Var4;
        }
        if (qy2Var.equals(qy2Var) && i == i2 && j11Var2 == j11Var4) {
            return this;
        }
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return new xi1((g93) obj, qy2Var, i, j11Var2, (byte) 0);
            default:
                return new xi1((lo4) obj, qy2Var, i, j11Var2, (byte) 1);
        }
    }

    public final Object a(mo4 mo4Var, dy2 dy2Var) {
        Object b = jke.b(new vi1(mo4Var, this, null, (byte) 0), dy2Var);
        return b == zy2.a ? b : lec.a;
    }

    public final String b() {
        ArrayList arrayList = new ArrayList(4);
        c44 c44Var = c44.a;
        qy2 qy2Var = this.a;
        if (qy2Var != c44Var) {
            arrayList.add("context=" + qy2Var);
        }
        int i = this.b;
        if (i != -3) {
            arrayList.add("capacity=" + i);
        }
        j11 j11Var = j11.a;
        j11 j11Var2 = this.c;
        if (j11Var2 != j11Var) {
            arrayList.add("onBufferOverflow=" + j11Var2);
        }
        return getClass().getSimpleName() + '[' + vm2.f(arrayList, ", ", null, null, null, 62) + ']';
    }

    @Override // lo4
    public final Object k(mo4 mo4Var, dy2 dy2Var) {
        Object a;
        switch (this.d) {
            case 1:
                int i = this.b;
                zy2 zy2Var = zy2.a;
                lec lecVar = lec.a;
                if (i == -3) {
                    qy2 context = dy2Var.getContext();
                    Boolean bool = Boolean.FALSE;
                    ao2 ao2Var = new ao2((byte) 2);
                    qy2 qy2Var = this.a;
                    qy2 plus = !((Boolean) qy2Var.fold(bool, ao2Var)).booleanValue() ? context.plus(qy2Var) : qje.a(context, qy2Var, false);
                    if (uu5.a(plus, context)) {
                        a = ((lo4) this.e).k(mo4Var, dy2Var);
                        if (a != zy2Var) {
                            a = lecVar;
                        }
                        if (a != zy2Var) {
                            return lecVar;
                        }
                    } else {
                        tk2 tk2Var = tk2.b;
                        if (uu5.a(plus.get(tk2Var), context.get(tk2Var))) {
                            qy2 context2 = dy2Var.getContext();
                            if (!(mo4Var instanceof bda)) {
                                mo4Var = new xo4(mo4Var, context2);
                            }
                            a = m1e.a(plus, mo4Var, xnd.b(plus), new wi1(this, null, (byte) 1), dy2Var);
                            if (a != zy2Var) {
                                return lecVar;
                            }
                        }
                    }
                    return a;
                }
                a = a(mo4Var, dy2Var);
                if (a != zy2Var) {
                    return lecVar;
                }
                return a;
            default:
                return a(mo4Var, dy2Var);
        }
    }

    public final String toString() {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return "block[" + ((g93) obj) + "] -> " + b();
            default:
                return ((lo4) obj) + " -> " + b();
        }
    }
}
