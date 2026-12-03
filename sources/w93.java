// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class w93 extends tlb implements bv4 {
    public final /* synthetic */ byte a = 1;
    public boolean b;
    public /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w93(na3 na3Var, wy2 wy2Var) {
        super(3, wy2Var);
        this.c = na3Var;
    }

    @Override // bv4
    public final Object a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        ffc ffcVar = ffc.a;
        switch (b) {
            case 0:
                return new w93((na3) this.c, (wy2) obj3).invokeSuspend(ffcVar);
            default:
                ((Boolean) obj2).getClass();
                w93 w93Var = new w93(3, (wy2) obj3);
                w93Var.c = (df4) obj;
                return w93Var.invokeSuspend(ffcVar);
        }
    }

    @Override // ng0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        sz2 sz2Var = sz2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (!z) {
                    j4f.b(obj);
                    na3 na3Var = (na3) this.c;
                    this.b = true;
                    if (na3Var.b(this) == sz2Var) {
                        return sz2Var;
                    }
                } else {
                    if (!z) {
                        jnb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    j4f.b(obj);
                }
                return ffc.a;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        j4f.b(obj);
                        return obj;
                    }
                    jnb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j4f.b(obj);
                df4 df4Var = (df4) this.c;
                this.b = true;
                df4Var.getClass();
                Object a = df4.a(df4Var, this);
                return a == sz2Var ? sz2Var : a;
        }
    }

    public /* synthetic */ w93(int i, wy2 wy2Var) {
        super(i, wy2Var);
    }
}
