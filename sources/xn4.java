// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class xn4 implements kn4 {
    public final /* synthetic */ byte a = 1;
    public final Object b;
    public final Object c;
    public final oib d;

    public xn4(kn4 kn4Var, vx2 vx2Var) {
        this.b = vx2Var;
        this.c = ukd.b(vx2Var);
        this.d = new ki1(kn4Var, null, (byte) 8);
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0076, code lost:
    
        if (r13 != r2) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0056  */
    @Override // kn4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Object obj, ix2 ix2Var) {
        wn4 wn4Var;
        Object obj2;
        int i;
        byte b = this.a;
        xbc xbcVar = xbc.a;
        ey2 ey2Var = ey2.a;
        oib oibVar = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                if (ix2Var instanceof wn4) {
                    wn4Var = (wn4) ix2Var;
                    int i2 = wn4Var.e;
                    if ((i2 & TLObject.FLAG_31) != 0) {
                        wn4Var.e = i2 - TLObject.FLAG_31;
                        obj2 = wn4Var.c;
                        i = wn4Var.e;
                        if (i == 0) {
                            if (i != 1) {
                                if (i == 2) {
                                    obj = wn4Var.b;
                                    this = wn4Var.a;
                                    k0f.b(obj2);
                                } else if (i != 3) {
                                    wtb.i("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                            }
                            k0f.b(obj2);
                            return xbcVar;
                        }
                        k0f.b(obj2);
                        if (!((ua9) obj4).a) {
                            wn4Var.a = this;
                            wn4Var.b = obj;
                            wn4Var.e = 2;
                            obj2 = ((f83) oibVar).invoke(obj, wn4Var);
                            break;
                        } else {
                            wn4Var.e = 1;
                            if (((kn4) obj3).c(obj, wn4Var) != ey2Var) {
                                return xbcVar;
                            }
                        }
                        return ey2Var;
                        if (!((Boolean) obj2).booleanValue()) {
                            return xbcVar;
                        }
                        ((ua9) this.b).a = true;
                        kn4 kn4Var = (kn4) this.c;
                        wn4Var.a = null;
                        wn4Var.b = null;
                        wn4Var.e = 3;
                        if (kn4Var.c(obj, wn4Var) != ey2Var) {
                            return xbcVar;
                        }
                        return ey2Var;
                    }
                }
                wn4Var = new wn4(this, ix2Var);
                obj2 = wn4Var.c;
                i = wn4Var.e;
                if (i == 0) {
                }
                if (!((Boolean) obj2).booleanValue()) {
                }
            default:
                Object a = gyd.a((vx2) obj4, obj, obj3, (ki1) oibVar, ix2Var);
                return a == ey2Var ? a : xbcVar;
        }
    }

    public xn4(ua9 ua9Var, kn4 kn4Var, f83 f83Var) {
        this.b = ua9Var;
        this.c = kn4Var;
        this.d = f83Var;
    }
}
