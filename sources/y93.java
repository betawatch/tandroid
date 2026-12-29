// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class y93 extends lqb implements nx4 {
    public final /* synthetic */ byte a = 1;
    public boolean b;
    public /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y93(pa3 pa3Var, wy2 wy2Var) {
        super(3, wy2Var);
        this.c = pa3Var;
    }

    @Override // nx4
    public final Object a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        a8f a8fVar = a8f.a;
        switch (b) {
            case 0:
                return new y93((pa3) this.c, (wy2) obj3).invokeSuspend(a8fVar);
            default:
                ((Boolean) obj2).getClass();
                y93 y93Var = new y93(3, (wy2) obj3);
                y93Var.c = (fh4) obj;
                return y93Var.invokeSuspend(a8fVar);
        }
    }

    @Override // oh0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        sz2 sz2Var = sz2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (!z) {
                    wzh.b(obj);
                    pa3 pa3Var = (pa3) this.c;
                    this.b = true;
                    if (pa3Var.b(this) == sz2Var) {
                        return sz2Var;
                    }
                } else {
                    if (!z) {
                        rfe.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    wzh.b(obj);
                }
                return a8f.a;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        wzh.b(obj);
                        return obj;
                    }
                    rfe.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                wzh.b(obj);
                fh4 fh4Var = (fh4) this.c;
                this.b = true;
                fh4Var.getClass();
                Object a = fh4.a(fh4Var, this);
                return a == sz2Var ? sz2Var : a;
        }
    }

    public /* synthetic */ y93(int i, wy2 wy2Var) {
        super(i, wy2Var);
    }
}
