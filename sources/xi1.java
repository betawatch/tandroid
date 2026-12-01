// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class xi1 implements uu4 {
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

    @Override // uu4
    public final mo4 D(int i, j11 j11Var) {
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
                return new xi1((mo4) obj, qy2Var, i, j11Var2, (byte) 1);
        }
    }

    public final Object a(no4 no4Var, dy2 dy2Var) {
        Object b = ike.b(new vi1(no4Var, this, null, (byte) 0), dy2Var);
        return b == zy2.a ? b : jec.a;
    }

    public final String b() {
        ArrayList arrayList = new ArrayList(4);
        d44 d44Var = d44.a;
        qy2 qy2Var = this.a;
        if (qy2Var != d44Var) {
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

    @Override // mo4
    public final Object k(no4 no4Var, dy2 dy2Var) {
        Object a;
        switch (this.d) {
            case 1:
                int i = this.b;
                zy2 zy2Var = zy2.a;
                jec jecVar = jec.a;
                if (i == -3) {
                    qy2 context = dy2Var.getContext();
                    Boolean bool = Boolean.FALSE;
                    ao2 ao2Var = new ao2((byte) 2);
                    qy2 qy2Var = this.a;
                    qy2 plus = !((Boolean) qy2Var.fold(bool, ao2Var)).booleanValue() ? context.plus(qy2Var) : pje.a(context, qy2Var, false);
                    if (vu5.a(plus, context)) {
                        a = ((mo4) this.e).k(no4Var, dy2Var);
                        if (a != zy2Var) {
                            a = jecVar;
                        }
                        if (a != zy2Var) {
                            return jecVar;
                        }
                    } else {
                        tk2 tk2Var = tk2.b;
                        if (vu5.a(plus.get(tk2Var), context.get(tk2Var))) {
                            qy2 context2 = dy2Var.getContext();
                            if (!(no4Var instanceof ada)) {
                                no4Var = new yo4(no4Var, context2);
                            }
                            a = l1e.a(plus, no4Var, wnd.b(plus), new wi1(this, null, (byte) 1), dy2Var);
                            if (a != zy2Var) {
                                return jecVar;
                            }
                        }
                    }
                    return a;
                }
                a = a(no4Var, dy2Var);
                if (a != zy2Var) {
                    return jecVar;
                }
                return a;
            default:
                return a(no4Var, dy2Var);
        }
    }

    public final String toString() {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return "block[" + ((g93) obj) + "] -> " + b();
            default:
                return ((mo4) obj) + " -> " + b();
        }
    }
}
