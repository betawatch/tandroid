// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class yb3 extends gyb implements n05 {
    public final /* synthetic */ byte a = 1;
    public boolean b;
    public /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yb3(pc3 pc3Var, v03 v03Var) {
        super(3, v03Var);
        this.c = pc3Var;
    }

    @Override // n05
    public final Object a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        fsc fscVar = fsc.a;
        switch (b) {
            case 0:
                return new yb3((pc3) this.c, (v03) obj3).invokeSuspend(fscVar);
            default:
                ((Boolean) obj2).getClass();
                yb3 yb3Var = new yb3(3, (v03) obj3);
                yb3Var.c = (ak4) obj;
                return yb3Var.invokeSuspend(fscVar);
        }
    }

    @Override // jh0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        r13 r13Var = r13.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (!z) {
                    wjf.b(obj);
                    pc3 pc3Var = (pc3) this.c;
                    this.b = true;
                    if (pc3Var.b(this) == r13Var) {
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
                if (z2) {
                    if (z2) {
                        wjf.b(obj);
                        return obj;
                    }
                    wzb.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                wjf.b(obj);
                ak4 ak4Var = (ak4) this.c;
                this.b = true;
                ak4Var.getClass();
                Object a = ak4.a(ak4Var, this);
                return a == r13Var ? r13Var : a;
        }
    }

    public /* synthetic */ yb3(int i, v03 v03Var) {
        super(i, v03Var);
    }
}
