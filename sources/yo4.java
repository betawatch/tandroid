// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class yo4 implements no4 {
    public final /* synthetic */ byte a = 0;
    public final Object b;
    public final Object c;
    public final alb d;

    public yo4(no4 no4Var, qy2 qy2Var) {
        this.b = qy2Var;
        this.c = wnd.b(qy2Var);
        this.d = new wi1(no4Var, null, (byte) 8);
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0076, code lost:
    
        if (r13 != r2) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0056  */
    @Override // no4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Object obj, dy2 dy2Var) {
        xo4 xo4Var;
        Object obj2;
        int i;
        byte b = this.a;
        jec jecVar = jec.a;
        zy2 zy2Var = zy2.a;
        alb albVar = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                if (dy2Var instanceof xo4) {
                    xo4Var = (xo4) dy2Var;
                    int i2 = xo4Var.e;
                    if ((i2 & TLObject.FLAG_31) != 0) {
                        xo4Var.e = i2 - TLObject.FLAG_31;
                        obj2 = xo4Var.c;
                        i = xo4Var.e;
                        if (i == 0) {
                            if (i != 1) {
                                if (i == 2) {
                                    obj = xo4Var.b;
                                    this = xo4Var.a;
                                    l3f.b(obj2);
                                } else if (i != 3) {
                                    qmb.g("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                            }
                            l3f.b(obj2);
                            return jecVar;
                        }
                        l3f.b(obj2);
                        if (!((fd9) obj4).a) {
                            xo4Var.a = this;
                            xo4Var.b = obj;
                            xo4Var.e = 2;
                            obj2 = ((c93) albVar).invoke(obj, xo4Var);
                            break;
                        } else {
                            xo4Var.e = 1;
                            if (((no4) obj3).c(obj, xo4Var) != zy2Var) {
                                return jecVar;
                            }
                        }
                        return zy2Var;
                        if (!((Boolean) obj2).booleanValue()) {
                            return jecVar;
                        }
                        ((fd9) this.b).a = true;
                        no4 no4Var = (no4) this.c;
                        xo4Var.a = null;
                        xo4Var.b = null;
                        xo4Var.e = 3;
                        if (no4Var.c(obj, xo4Var) != zy2Var) {
                            return jecVar;
                        }
                        return zy2Var;
                    }
                }
                xo4Var = new xo4(this, dy2Var);
                obj2 = xo4Var.c;
                i = xo4Var.e;
                if (i == 0) {
                }
                if (!((Boolean) obj2).booleanValue()) {
                }
            default:
                Object a = l1e.a((qy2) obj4, obj, obj3, (wi1) albVar, dy2Var);
                return a == zy2Var ? a : jecVar;
        }
    }

    public yo4(fd9 fd9Var, no4 no4Var, c93 c93Var) {
        this.b = fd9Var;
        this.c = no4Var;
        this.d = c93Var;
    }
}
