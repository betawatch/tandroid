// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class zc3 extends i0c implements q15 {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zc3(Object obj, x13 x13Var, byte b) {
        super(2, x13Var);
        this.a = b;
        this.c = obj;
    }

    @Override // ki0
    public final x13 create(Object obj, x13 x13Var) {
        byte b = this.a;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                return new zc3((td3) obj2, x13Var, (byte) 0);
            default:
                return new zc3((d86) obj2, x13Var, (byte) 1);
        }
    }

    @Override // q15
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        nuc nucVar = nuc.a;
        switch (b) {
            case 0:
                return ((zc3) create((jv4) obj, (x13) obj2)).invokeSuspend(nucVar);
            default:
                return ((zc3) create((s23) obj, (x13) obj2)).invokeSuspend(nucVar);
        }
    }

    @Override // ki0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        t23 t23Var = t23.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (!z) {
                    jmf.b(obj);
                    this.b = true;
                    if (((td3) obj2).e(this) == t23Var) {
                        return t23Var;
                    }
                } else {
                    if (!z) {
                        w5c.h("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    jmf.b(obj);
                }
                return nuc.a;
            default:
                boolean z2 = this.b;
                if (!z2) {
                    jmf.b(obj);
                    iv4 data = ((d86) obj2).c.a.getData();
                    this.b = true;
                    obj = obf.b(data, this);
                    if (obj == t23Var) {
                        return t23Var;
                    }
                } else {
                    if (!z2) {
                        w5c.h("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    jmf.b(obj);
                }
                qx7 qx7Var = (qx7) obj;
                return qx7Var != null ? qx7Var.a() : z94.a;
        }
    }
}
