// default package

import java.util.Arrays;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class zv5 extends oib implements ft4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ bw5 c;
    public final /* synthetic */ bm8 d;
    public final /* synthetic */ Long e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zv5(bw5 bw5Var, bm8 bm8Var, Long l, ix2 ix2Var, byte b) {
        super(2, ix2Var);
        this.a = b;
        this.c = bw5Var;
        this.d = bm8Var;
        this.e = l;
    }

    @Override // qf0
    public final ix2 create(Object obj, ix2 ix2Var) {
        switch (this.a) {
            case 0:
                return new zv5(this.c, this.d, this.e, ix2Var, (byte) 0);
            default:
                return new zv5(this.c, this.d, this.e, ix2Var, (byte) 1);
        }
    }

    @Override // ft4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        xbc xbcVar = xbc.a;
        dy2 dy2Var = (dy2) obj;
        ix2 ix2Var = (ix2) obj2;
        switch (b) {
        }
        return ((zv5) create(dy2Var, ix2Var)).invokeSuspend(xbcVar);
    }

    @Override // qf0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Long l = this.e;
        bm8 bm8Var = this.d;
        bw5 bw5Var = this.c;
        ey2 ey2Var = ey2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (!z) {
                    k0f.b(obj);
                    jn4 data = bw5Var.c.a.getData();
                    this.b = true;
                    obj = npe.b(data, this);
                    if (obj == ey2Var) {
                        return ey2Var;
                    }
                } else {
                    if (!z) {
                        wtb.i("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    k0f.b(obj);
                }
                bl7 bl7Var = (bl7) obj;
                if (bl7Var == null) {
                    return l;
                }
                bm8Var.getClass();
                Object obj2 = bl7Var.a.get(bm8Var);
                if (obj2 instanceof byte[]) {
                    byte[] bArr = (byte[]) obj2;
                    obj2 = Arrays.copyOf(bArr, bArr.length);
                }
                return obj2 != null ? obj2 : l;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        k0f.b(obj);
                        return obj;
                    }
                    wtb.i("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                k0f.b(obj);
                zl8 zl8Var = bw5Var.c;
                aw5 aw5Var = new aw5(bm8Var, l, null);
                this.b = true;
                Object a = zl8Var.a(new yl8(aw5Var, null, (byte) 1), this);
                return a == ey2Var ? ey2Var : a;
        }
    }
}
