// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class xc3 extends bzb implements o15 {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xc3(Object obj, v13 v13Var, byte b) {
        super(2, v13Var);
        this.a = b;
        this.c = obj;
    }

    @Override // ki0
    public final v13 create(Object obj, v13 v13Var) {
        byte b = this.a;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                return new xc3((rd3) obj2, v13Var, (byte) 0);
            default:
                return new xc3((a86) obj2, v13Var, (byte) 1);
        }
    }

    @Override // o15
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        etc etcVar = etc.a;
        switch (b) {
            case 0:
                return ((xc3) create((hv4) obj, (v13) obj2)).invokeSuspend(etcVar);
            default:
                return ((xc3) create((q23) obj, (v13) obj2)).invokeSuspend(etcVar);
        }
    }

    @Override // ki0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        r23 r23Var = r23.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (!z) {
                    blf.b(obj);
                    this.b = true;
                    if (((rd3) obj2).e(this) == r23Var) {
                        return r23Var;
                    }
                } else {
                    if (!z) {
                        qac.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    blf.b(obj);
                }
                return etc.a;
            default:
                boolean z2 = this.b;
                if (!z2) {
                    blf.b(obj);
                    gv4 data = ((a86) obj2).c.a.getData();
                    this.b = true;
                    obj = gaf.b(data, this);
                    if (obj == r23Var) {
                        return r23Var;
                    }
                } else {
                    if (!z2) {
                        qac.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    blf.b(obj);
                }
                cx7 cx7Var = (cx7) obj;
                return cx7Var != null ? cx7Var.a() : x94.a;
        }
    }
}
