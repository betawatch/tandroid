// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class x93 extends ulb implements dv4 {
    public final /* synthetic */ byte a = 1;
    public boolean b;
    public /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x93(oa3 oa3Var, xy2 xy2Var) {
        super(3, xy2Var);
        this.c = oa3Var;
    }

    @Override // dv4
    public final Object a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        gfc gfcVar = gfc.a;
        switch (b) {
            case 0:
                return new x93((oa3) this.c, (xy2) obj3).invokeSuspend(gfcVar);
            default:
                ((Boolean) obj2).getClass();
                x93 x93Var = new x93(3, (xy2) obj3);
                x93Var.c = (ff4) obj;
                return x93Var.invokeSuspend(gfcVar);
        }
    }

    @Override // og0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        tz2 tz2Var = tz2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (!z) {
                    j4f.b(obj);
                    oa3 oa3Var = (oa3) this.c;
                    this.b = true;
                    if (oa3Var.b(this) == tz2Var) {
                        return tz2Var;
                    }
                } else {
                    if (!z) {
                        knb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    j4f.b(obj);
                }
                return gfc.a;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        j4f.b(obj);
                        return obj;
                    }
                    knb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j4f.b(obj);
                ff4 ff4Var = (ff4) this.c;
                this.b = true;
                ff4Var.getClass();
                Object a = ff4.a(ff4Var, this);
                return a == tz2Var ? tz2Var : a;
        }
    }

    public /* synthetic */ x93(int i, xy2 xy2Var) {
        super(i, xy2Var);
    }
}
