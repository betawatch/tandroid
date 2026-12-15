// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class wq4 implements kq4 {
    public final /* synthetic */ byte a = 1;
    public final Object b;
    public final Object c;
    public final zpb d;

    public wq4(kq4 kq4Var, d03 d03Var) {
        this.b = d03Var;
        this.c = etd.b(d03Var);
        this.d = new uj1(kq4Var, null, (byte) 8);
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0076, code lost:
    
        if (r13 != r2) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0056  */
    @Override // kq4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Object obj, qz2 qz2Var) {
        vq4 vq4Var;
        Object obj2;
        int i;
        byte b = this.a;
        mjc mjcVar = mjc.a;
        m03 m03Var = m03.a;
        zpb zpbVar = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                if (qz2Var instanceof vq4) {
                    vq4Var = (vq4) qz2Var;
                    int i2 = vq4Var.e;
                    if ((i2 & TLObject.FLAG_31) != 0) {
                        vq4Var.e = i2 - TLObject.FLAG_31;
                        obj2 = vq4Var.c;
                        i = vq4Var.e;
                        if (i == 0) {
                            if (i != 1) {
                                if (i == 2) {
                                    obj = vq4Var.b;
                                    this = vq4Var.a;
                                    a9f.b(obj2);
                                } else if (i != 3) {
                                    prb.b("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                            }
                            a9f.b(obj2);
                            return mjcVar;
                        }
                        a9f.b(obj2);
                        if (!((lh9) obj4).a) {
                            vq4Var.a = this;
                            vq4Var.b = obj;
                            vq4Var.e = 2;
                            obj2 = ((ra3) zpbVar).invoke(obj, vq4Var);
                            break;
                        } else {
                            vq4Var.e = 1;
                            if (((kq4) obj3).c(obj, vq4Var) != m03Var) {
                                return mjcVar;
                            }
                        }
                        return m03Var;
                        if (!((Boolean) obj2).booleanValue()) {
                            return mjcVar;
                        }
                        ((lh9) this.b).a = true;
                        kq4 kq4Var = (kq4) this.c;
                        vq4Var.a = null;
                        vq4Var.b = null;
                        vq4Var.e = 3;
                        if (kq4Var.c(obj, vq4Var) != m03Var) {
                            return mjcVar;
                        }
                        return m03Var;
                    }
                }
                vq4Var = new vq4(this, qz2Var);
                obj2 = vq4Var.c;
                i = vq4Var.e;
                if (i == 0) {
                }
                if (!((Boolean) obj2).booleanValue()) {
                }
            default:
                Object a = u6e.a((d03) obj4, obj, obj3, (uj1) zpbVar, qz2Var);
                return a == m03Var ? a : mjcVar;
        }
    }

    public wq4(lh9 lh9Var, kq4 kq4Var, ra3 ra3Var) {
        this.b = lh9Var;
        this.c = kq4Var;
        this.d = ra3Var;
    }
}
