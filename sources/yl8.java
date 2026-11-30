// default package

import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class yl8 extends oib implements ft4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public /* synthetic */ Object c;
    public final /* synthetic */ ft4 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yl8(ft4 ft4Var, ix2 ix2Var, byte b) {
        super(2, ix2Var);
        this.a = b;
        this.d = ft4Var;
    }

    @Override // qf0
    public final ix2 create(Object obj, ix2 ix2Var) {
        byte b = this.a;
        ft4 ft4Var = this.d;
        switch (b) {
            case 0:
                yl8 yl8Var = new yl8(ft4Var, ix2Var, (byte) 0);
                yl8Var.c = obj;
                return yl8Var;
            default:
                yl8 yl8Var2 = new yl8(ft4Var, ix2Var, (byte) 1);
                yl8Var2.c = obj;
                return yl8Var2;
        }
    }

    @Override // ft4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        xbc xbcVar = xbc.a;
        bl7 bl7Var = (bl7) obj;
        ix2 ix2Var = (ix2) obj2;
        switch (b) {
        }
        return ((yl8) create(bl7Var, ix2Var)).invokeSuspend(xbcVar);
    }

    @Override // qf0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        ft4 ft4Var = this.d;
        ey2 ey2Var = ey2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (!z) {
                    k0f.b(obj);
                    bl7 bl7Var = (bl7) this.c;
                    this.b = true;
                    obj = ft4Var.invoke(bl7Var, this);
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
                bl7 bl7Var2 = (bl7) obj;
                bl7Var2.getClass();
                ((AtomicBoolean) bl7Var2.b.b).set(true);
                return bl7Var2;
            default:
                boolean z2 = this.b;
                if (!z2) {
                    k0f.b(obj);
                    bl7 bl7Var3 = new bl7(new LinkedHashMap(((bl7) this.c).a()), false);
                    this.c = bl7Var3;
                    this.b = true;
                    return ft4Var.invoke(bl7Var3, this) == ey2Var ? ey2Var : bl7Var3;
                }
                if (!z2) {
                    wtb.i("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                bl7 bl7Var4 = (bl7) this.c;
                k0f.b(obj);
                return bl7Var4;
        }
    }
}
