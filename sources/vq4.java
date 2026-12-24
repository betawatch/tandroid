// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class vq4 implements kq4 {
    public final /* synthetic */ byte a = 0;
    public final Object b;
    public final Object c;
    public final lsb d;

    public vq4(kq4 kq4Var, a03 a03Var) {
        this.b = a03Var;
        this.c = qwd.b(a03Var);
        this.d = new rj1(kq4Var, null, (byte) 8);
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
    public final Object c(Object obj, nz2 nz2Var) {
        uq4 uq4Var;
        Object obj2;
        int i;
        byte b = this.a;
        emc emcVar = emc.a;
        j03 j03Var = j03.a;
        lsb lsbVar = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                if (nz2Var instanceof uq4) {
                    uq4Var = (uq4) nz2Var;
                    int i2 = uq4Var.e;
                    if ((i2 & TLObject.FLAG_31) != 0) {
                        uq4Var.e = i2 - TLObject.FLAG_31;
                        obj2 = uq4Var.c;
                        i = uq4Var.e;
                        if (i == 0) {
                            if (i != 1) {
                                if (i == 2) {
                                    obj = uq4Var.b;
                                    this = uq4Var.a;
                                    jcf.b(obj2);
                                } else if (i != 3) {
                                    cub.b("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                            }
                            jcf.b(obj2);
                            return emcVar;
                        }
                        jcf.b(obj2);
                        if (!((jj9) obj4).a) {
                            uq4Var.a = this;
                            uq4Var.b = obj;
                            uq4Var.e = 2;
                            obj2 = ((ma3) lsbVar).invoke(obj, uq4Var);
                            break;
                        } else {
                            uq4Var.e = 1;
                            if (((kq4) obj3).c(obj, uq4Var) != j03Var) {
                                return emcVar;
                            }
                        }
                        return j03Var;
                        if (!((Boolean) obj2).booleanValue()) {
                            return emcVar;
                        }
                        ((jj9) this.b).a = true;
                        kq4 kq4Var = (kq4) this.c;
                        uq4Var.a = null;
                        uq4Var.b = null;
                        uq4Var.e = 3;
                        if (kq4Var.c(obj, uq4Var) != j03Var) {
                            return emcVar;
                        }
                        return j03Var;
                    }
                }
                uq4Var = new uq4(this, nz2Var);
                obj2 = uq4Var.c;
                i = uq4Var.e;
                if (i == 0) {
                }
                if (!((Boolean) obj2).booleanValue()) {
                }
            default:
                Object a = z9e.a((a03) obj4, obj, obj3, (rj1) lsbVar, nz2Var);
                return a == j03Var ? a : emcVar;
        }
    }

    public vq4(jj9 jj9Var, kq4 kq4Var, ma3 ma3Var) {
        this.b = jj9Var;
        this.c = kq4Var;
        this.d = ma3Var;
    }
}
