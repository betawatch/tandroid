// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class x93 extends dob implements mx4 {
    public final /* synthetic */ byte a = 1;
    public boolean b;
    public /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x93(oa3 oa3Var, uy2 uy2Var) {
        super(3, uy2Var);
        this.c = oa3Var;
    }

    @Override // mx4
    public final Object a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        j4f j4fVar = j4f.a;
        switch (b) {
            case 0:
                return new x93((oa3) this.c, (uy2) obj3).invokeSuspend(j4fVar);
            default:
                ((Boolean) obj2).getClass();
                x93 x93Var = new x93(3, (uy2) obj3);
                x93Var.c = (eh4) obj;
                return x93Var.invokeSuspend(j4fVar);
        }
    }

    @Override // oh0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        qz2 qz2Var = qz2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (!z) {
                    gwh.b(obj);
                    oa3 oa3Var = (oa3) this.c;
                    this.b = true;
                    if (oa3Var.b(this) == qz2Var) {
                        return qz2Var;
                    }
                } else {
                    if (!z) {
                        vce.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    gwh.b(obj);
                }
                return j4f.a;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        gwh.b(obj);
                        return obj;
                    }
                    vce.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                gwh.b(obj);
                eh4 eh4Var = (eh4) this.c;
                this.b = true;
                eh4Var.getClass();
                Object a = eh4.a(eh4Var, this);
                return a == qz2Var ? qz2Var : a;
        }
    }

    public /* synthetic */ x93(int i, uy2 uy2Var) {
        super(i, uy2Var);
    }
}
