// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class xo4 implements mo4 {
    public final /* synthetic */ byte a = 0;
    public final Object b;
    public final Object c;
    public final blb d;

    public xo4(mo4 mo4Var, qy2 qy2Var) {
        this.b = qy2Var;
        this.c = xnd.b(qy2Var);
        this.d = new wi1(mo4Var, null, (byte) 8);
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0076, code lost:
    
        if (r13 != r2) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0056  */
    @Override // mo4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Object obj, dy2 dy2Var) {
        wo4 wo4Var;
        Object obj2;
        int i;
        byte b = this.a;
        lec lecVar = lec.a;
        zy2 zy2Var = zy2.a;
        blb blbVar = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                if (dy2Var instanceof wo4) {
                    wo4Var = (wo4) dy2Var;
                    int i2 = wo4Var.e;
                    if ((i2 & TLObject.FLAG_31) != 0) {
                        wo4Var.e = i2 - TLObject.FLAG_31;
                        obj2 = wo4Var.c;
                        i = wo4Var.e;
                        if (i == 0) {
                            if (i != 1) {
                                if (i == 2) {
                                    obj = wo4Var.b;
                                    this = wo4Var.a;
                                    m3f.b(obj2);
                                } else if (i != 3) {
                                    rmb.g("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                            }
                            m3f.b(obj2);
                            return lecVar;
                        }
                        m3f.b(obj2);
                        if (!((gd9) obj4).a) {
                            wo4Var.a = this;
                            wo4Var.b = obj;
                            wo4Var.e = 2;
                            obj2 = ((c93) blbVar).invoke(obj, wo4Var);
                            break;
                        } else {
                            wo4Var.e = 1;
                            if (((mo4) obj3).c(obj, wo4Var) != zy2Var) {
                                return lecVar;
                            }
                        }
                        return zy2Var;
                        if (!((Boolean) obj2).booleanValue()) {
                            return lecVar;
                        }
                        ((gd9) this.b).a = true;
                        mo4 mo4Var = (mo4) this.c;
                        wo4Var.a = null;
                        wo4Var.b = null;
                        wo4Var.e = 3;
                        if (mo4Var.c(obj, wo4Var) != zy2Var) {
                            return lecVar;
                        }
                        return zy2Var;
                    }
                }
                wo4Var = new wo4(this, dy2Var);
                obj2 = wo4Var.c;
                i = wo4Var.e;
                if (i == 0) {
                }
                if (!((Boolean) obj2).booleanValue()) {
                }
            default:
                Object a = m1e.a((qy2) obj4, obj, obj3, (wi1) blbVar, dy2Var);
                return a == zy2Var ? a : lecVar;
        }
    }

    public xo4(gd9 gd9Var, mo4 mo4Var, c93 c93Var) {
        this.b = gd9Var;
        this.c = mo4Var;
        this.d = c93Var;
    }
}
