// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class w93 extends hnb implements lv4 {
    public final /* synthetic */ byte a = 1;
    public boolean b;
    public /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w93(na3 na3Var, wy2 wy2Var) {
        super(3, wy2Var);
        this.c = na3Var;
    }

    @Override // lv4
    public final Object a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        vgc vgcVar = vgc.a;
        switch (b) {
            case 0:
                return new w93((na3) this.c, (wy2) obj3).invokeSuspend(vgcVar);
            default:
                ((Boolean) obj2).getClass();
                w93 w93Var = new w93(3, (wy2) obj3);
                w93Var.c = (of4) obj;
                return w93Var.invokeSuspend(vgcVar);
        }
    }

    @Override // og0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        sz2 sz2Var = sz2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (!z) {
                    e6f.b(obj);
                    na3 na3Var = (na3) this.c;
                    this.b = true;
                    if (na3Var.b(this) == sz2Var) {
                        return sz2Var;
                    }
                } else {
                    if (!z) {
                        xob.c("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    e6f.b(obj);
                }
                return vgc.a;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        e6f.b(obj);
                        return obj;
                    }
                    xob.c("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                e6f.b(obj);
                of4 of4Var = (of4) this.c;
                this.b = true;
                of4Var.getClass();
                Object a = of4.a(of4Var, this);
                return a == sz2Var ? sz2Var : a;
        }
    }

    public /* synthetic */ w93(int i, wy2 wy2Var) {
        super(i, wy2Var);
    }
}
