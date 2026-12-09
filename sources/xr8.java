// default package

import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class xr8 extends lob implements tv4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public /* synthetic */ Object c;
    public final /* synthetic */ tv4 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xr8(tv4 tv4Var, gz2 gz2Var, byte b) {
        super(2, gz2Var);
        this.a = b;
        this.d = tv4Var;
    }

    @Override // yg0
    public final gz2 create(Object obj, gz2 gz2Var) {
        byte b = this.a;
        tv4 tv4Var = this.d;
        switch (b) {
            case 0:
                xr8 xr8Var = new xr8(tv4Var, gz2Var, (byte) 0);
                xr8Var.c = obj;
                return xr8Var;
            default:
                xr8 xr8Var2 = new xr8(tv4Var, gz2Var, (byte) 1);
                xr8Var2.c = obj;
                return xr8Var2;
        }
    }

    @Override // tv4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        whc whcVar = whc.a;
        rp7 rp7Var = (rp7) obj;
        gz2 gz2Var = (gz2) obj2;
        switch (b) {
        }
        return ((xr8) create(rp7Var, gz2Var)).invokeSuspend(whcVar);
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        tv4 tv4Var = this.d;
        c03 c03Var = c03.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (!z) {
                    f7f.b(obj);
                    rp7 rp7Var = (rp7) this.c;
                    this.b = true;
                    obj = tv4Var.invoke(rp7Var, this);
                    if (obj == c03Var) {
                        return c03Var;
                    }
                } else {
                    if (!z) {
                        bqb.d("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    f7f.b(obj);
                }
                rp7 rp7Var2 = (rp7) obj;
                rp7Var2.getClass();
                ((AtomicBoolean) rp7Var2.b.a).set(true);
                return rp7Var2;
            default:
                boolean z2 = this.b;
                if (!z2) {
                    f7f.b(obj);
                    rp7 rp7Var3 = new rp7(new LinkedHashMap(((rp7) this.c).a()), false);
                    this.c = rp7Var3;
                    this.b = true;
                    return tv4Var.invoke(rp7Var3, this) == c03Var ? c03Var : rp7Var3;
                }
                if (!z2) {
                    bqb.d("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                rp7 rp7Var4 = (rp7) this.c;
                f7f.b(obj);
                return rp7Var4;
        }
    }
}
