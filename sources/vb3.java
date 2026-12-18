// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class vb3 extends gyb implements l05 {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vb3(Object obj, v03 v03Var, byte b) {
        super(2, v03Var);
        this.a = b;
        this.c = obj;
    }

    @Override // jh0
    public final v03 create(Object obj, v03 v03Var) {
        byte b = this.a;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                return new vb3((pc3) obj2, v03Var, (byte) 0);
            default:
                return new vb3((v66) obj2, v03Var, (byte) 1);
        }
    }

    @Override // l05
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        fsc fscVar = fsc.a;
        switch (b) {
            case 0:
                return ((vb3) create((eu4) obj, (v03) obj2)).invokeSuspend(fscVar);
            default:
                return ((vb3) create((q13) obj, (v03) obj2)).invokeSuspend(fscVar);
        }
    }

    @Override // jh0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        r13 r13Var = r13.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (!z) {
                    wjf.b(obj);
                    this.b = true;
                    if (((pc3) obj2).e(this) == r13Var) {
                        return r13Var;
                    }
                } else {
                    if (!z) {
                        wzb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    wjf.b(obj);
                }
                return fsc.a;
            default:
                boolean z2 = this.b;
                if (!z2) {
                    wjf.b(obj);
                    du4 data = ((v66) obj2).c.a.getData();
                    this.b = true;
                    obj = b9f.b(data, this);
                    if (obj == r13Var) {
                        return r13Var;
                    }
                } else {
                    if (!z2) {
                        wzb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    wjf.b(obj);
                }
                fw7 fw7Var = (fw7) obj;
                return fw7Var != null ? fw7Var.a() : s84.a;
        }
    }
}
