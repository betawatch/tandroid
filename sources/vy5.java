// default package

import java.util.Arrays;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class vy5 extends ulb implements av4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ xy5 c;
    public final /* synthetic */ fp8 d;
    public final /* synthetic */ Long e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vy5(xy5 xy5Var, fp8 fp8Var, Long l, wy2 wy2Var, byte b) {
        super(2, wy2Var);
        this.a = b;
        this.c = xy5Var;
        this.d = fp8Var;
        this.e = l;
    }

    @Override // ng0
    public final wy2 create(Object obj, wy2 wy2Var) {
        switch (this.a) {
            case 0:
                return new vy5(this.c, this.d, this.e, wy2Var, (byte) 0);
            default:
                return new vy5(this.c, this.d, this.e, wy2Var, (byte) 1);
        }
    }

    @Override // av4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        gfc gfcVar = gfc.a;
        rz2 rz2Var = (rz2) obj;
        wy2 wy2Var = (wy2) obj2;
        switch (b) {
        }
        return ((vy5) create(rz2Var, wy2Var)).invokeSuspend(gfcVar);
    }

    @Override // ng0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Long l = this.e;
        fp8 fp8Var = this.d;
        xy5 xy5Var = this.c;
        sz2 sz2Var = sz2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (!z) {
                    k4f.b(obj);
                    fp4 data = xy5Var.c.a.getData();
                    this.b = true;
                    obj = rte.b(data, this);
                    if (obj == sz2Var) {
                        return sz2Var;
                    }
                } else {
                    if (!z) {
                        knb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    k4f.b(obj);
                }
                tn7 tn7Var = (tn7) obj;
                if (tn7Var == null) {
                    return l;
                }
                fp8Var.getClass();
                Object obj2 = tn7Var.a.get(fp8Var);
                if (obj2 instanceof byte[]) {
                    byte[] bArr = (byte[]) obj2;
                    obj2 = Arrays.copyOf(bArr, bArr.length);
                }
                return obj2 != null ? obj2 : l;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        k4f.b(obj);
                        return obj;
                    }
                    knb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                k4f.b(obj);
                dp8 dp8Var = xy5Var.c;
                wy5 wy5Var = new wy5(fp8Var, l, null);
                this.b = true;
                Object a = dp8Var.a(new cp8(wy5Var, null, (byte) 1), this);
                return a == sz2Var ? sz2Var : a;
        }
    }
}
