// default package

import java.util.Arrays;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class z16 extends lsb implements ow4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ b26 c;
    public final /* synthetic */ mu8 d;
    public final /* synthetic */ Long e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z16(b26 b26Var, mu8 mu8Var, Long l, nz2 nz2Var, byte b) {
        super(2, nz2Var);
        this.a = b;
        this.c = b26Var;
        this.d = mu8Var;
        this.e = l;
    }

    @Override // yg0
    public final nz2 create(Object obj, nz2 nz2Var) {
        switch (this.a) {
            case 0:
                return new z16(this.c, this.d, this.e, nz2Var, (byte) 0);
            default:
                return new z16(this.c, this.d, this.e, nz2Var, (byte) 1);
        }
    }

    @Override // ow4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        emc emcVar = emc.a;
        i03 i03Var = (i03) obj;
        nz2 nz2Var = (nz2) obj2;
        switch (b) {
        }
        return ((z16) create(i03Var, nz2Var)).invokeSuspend(emcVar);
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Long l = this.e;
        mu8 mu8Var = this.d;
        b26 b26Var = this.c;
        j03 j03Var = j03.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (!z) {
                    icf.b(obj);
                    jq4 data = b26Var.c.a.getData();
                    this.b = true;
                    obj = k1f.b(data, this);
                    if (obj == j03Var) {
                        return j03Var;
                    }
                } else {
                    if (!z) {
                        cub.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    icf.b(obj);
                }
                ir7 ir7Var = (ir7) obj;
                if (ir7Var == null) {
                    return l;
                }
                mu8Var.getClass();
                Object obj2 = ir7Var.a.get(mu8Var);
                if (obj2 instanceof byte[]) {
                    byte[] bArr = (byte[]) obj2;
                    obj2 = Arrays.copyOf(bArr, bArr.length);
                }
                return obj2 != null ? obj2 : l;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        icf.b(obj);
                        return obj;
                    }
                    cub.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                icf.b(obj);
                ku8 ku8Var = b26Var.c;
                a26 a26Var = new a26(mu8Var, l, null);
                this.b = true;
                Object a = ku8Var.a(new ju8(a26Var, null, (byte) 1), this);
                return a == j03Var ? j03Var : a;
        }
    }
}
