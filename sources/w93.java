// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class w93 extends ulb implements cv4 {
    public final /* synthetic */ byte a = 1;
    public boolean b;
    public /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w93(na3 na3Var, wy2 wy2Var) {
        super(3, wy2Var);
        this.c = na3Var;
    }

    @Override // cv4
    public final Object a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        gfc gfcVar = gfc.a;
        switch (b) {
            case 0:
                return new w93((na3) this.c, (wy2) obj3).invokeSuspend(gfcVar);
            default:
                ((Boolean) obj2).getClass();
                w93 w93Var = new w93(3, (wy2) obj3);
                w93Var.c = (ef4) obj;
                return w93Var.invokeSuspend(gfcVar);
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
                    k4f.b(obj);
                    na3 na3Var = (na3) this.c;
                    this.b = true;
                    if (na3Var.b(this) == sz2Var) {
                        return sz2Var;
                    }
                } else {
                    if (!z) {
                        knb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    k4f.b(obj);
                }
                return gfc.a;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        k4f.b(obj);
                        return obj;
                    }
                    knb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                k4f.b(obj);
                ef4 ef4Var = (ef4) this.c;
                this.b = true;
                ef4Var.getClass();
                Object a = ef4.a(ef4Var, this);
                return a == sz2Var ? sz2Var : a;
        }
    }

    public /* synthetic */ w93(int i, wy2 wy2Var) {
        super(i, wy2Var);
    }
}
