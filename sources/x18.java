// default package

import java.util.HashSet;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x18 implements kyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b28 b;

    public /* synthetic */ x18(b28 b28Var, byte b) {
        this.a = b;
        this.b = b28Var;
    }

    @Override // kyc
    public final void a(Object obj) {
        byte b = this.a;
        b28 b28Var = this.b;
        switch (b) {
            case 0:
                b28Var.m0((HashSet) obj);
                break;
            case 1:
                b28Var.s0((String) obj);
                break;
            case 2:
                int parseInt = Integer.parseInt((String) obj);
                HashSet hashSet = b28Var.s;
                if (!hashSet.remove(Integer.valueOf(parseInt))) {
                    hashSet.add(Integer.valueOf(parseInt));
                }
                b28Var.k0();
                break;
            case 3:
                b28Var.n0((String) obj);
                break;
            case 4:
                b28Var.o0((String) obj);
                break;
            default:
                b28Var.f = true;
                b28Var.L = ((Integer) obj).intValue();
                break;
        }
    }
}
