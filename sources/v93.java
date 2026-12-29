// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class v93 extends lqb implements lx4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v93(Object obj, wy2 wy2Var, byte b) {
        super(2, wy2Var);
        this.a = b;
        this.c = obj;
    }

    @Override // oh0
    public final wy2 create(Object obj, wy2 wy2Var) {
        byte b = this.a;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                return new v93((pa3) obj2, wy2Var, (byte) 0);
            default:
                return new v93((e26) obj2, wy2Var, (byte) 1);
        }
    }

    @Override // lx4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        a8f a8fVar = a8f.a;
        switch (b) {
            case 0:
                return ((v93) create((gr4) obj, (wy2) obj2)).invokeSuspend(a8fVar);
            default:
                return ((v93) create((rz2) obj, (wy2) obj2)).invokeSuspend(a8fVar);
        }
    }

    @Override // oh0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        sz2 sz2Var = sz2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (!z) {
                    wzh.b(obj);
                    this.b = true;
                    if (((pa3) obj2).e(this) == sz2Var) {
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
                if (!z2) {
                    wzh.b(obj);
                    fr4 data = ((e26) obj2).c.a.getData();
                    this.b = true;
                    obj = lph.b(data, this);
                    if (obj == sz2Var) {
                        return sz2Var;
                    }
                } else {
                    if (!z2) {
                        rfe.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    wzh.b(obj);
                }
                nr7 nr7Var = (nr7) obj;
                return nr7Var != null ? nr7Var.a() : e64.a;
        }
    }
}
