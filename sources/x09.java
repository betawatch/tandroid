// default package

import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class x09 extends i0c implements q15 {
    public final /* synthetic */ byte a;
    public boolean b;
    public /* synthetic */ Object c;
    public final /* synthetic */ q15 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x09(q15 q15Var, x13 x13Var, byte b) {
        super(2, x13Var);
        this.a = b;
        this.d = q15Var;
    }

    @Override // ki0
    public final x13 create(Object obj, x13 x13Var) {
        byte b = this.a;
        q15 q15Var = this.d;
        switch (b) {
            case 0:
                x09 x09Var = new x09(q15Var, x13Var, (byte) 0);
                x09Var.c = obj;
                return x09Var;
            default:
                x09 x09Var2 = new x09(q15Var, x13Var, (byte) 1);
                x09Var2.c = obj;
                return x09Var2;
        }
    }

    @Override // q15
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        nuc nucVar = nuc.a;
        qx7 qx7Var = (qx7) obj;
        x13 x13Var = (x13) obj2;
        switch (b) {
        }
        return ((x09) create(qx7Var, x13Var)).invokeSuspend(nucVar);
    }

    @Override // ki0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        q15 q15Var = this.d;
        t23 t23Var = t23.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (!z) {
                    jmf.b(obj);
                    qx7 qx7Var = (qx7) this.c;
                    this.b = true;
                    obj = q15Var.invoke(qx7Var, this);
                    if (obj == t23Var) {
                        return t23Var;
                    }
                } else {
                    if (!z) {
                        w5c.h("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    jmf.b(obj);
                }
                qx7 qx7Var2 = (qx7) obj;
                qx7Var2.getClass();
                ((AtomicBoolean) qx7Var2.b.a).set(true);
                return qx7Var2;
            default:
                boolean z2 = this.b;
                if (!z2) {
                    jmf.b(obj);
                    qx7 qx7Var3 = new qx7(new LinkedHashMap(((qx7) this.c).a()), false);
                    this.c = qx7Var3;
                    this.b = true;
                    return q15Var.invoke(qx7Var3, this) == t23Var ? t23Var : qx7Var3;
                }
                if (!z2) {
                    w5c.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                qx7 qx7Var4 = (qx7) this.c;
                jmf.b(obj);
                return qx7Var4;
        }
    }
}
