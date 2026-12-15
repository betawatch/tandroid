// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class xq4 implements lq4 {
    public final /* synthetic */ byte a = 1;
    public final Object b;
    public final Object c;
    public final dqb d;

    public xq4(lq4 lq4Var, d03 d03Var) {
        this.b = d03Var;
        this.c = gtd.b(d03Var);
        this.d = new uj1(lq4Var, null, (byte) 8);
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0076, code lost:
    
        if (r13 != r2) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0056  */
    @Override // lq4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Object obj, qz2 qz2Var) {
        wq4 wq4Var;
        Object obj2;
        int i;
        byte b = this.a;
        ojc ojcVar = ojc.a;
        m03 m03Var = m03.a;
        dqb dqbVar = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                if (qz2Var instanceof wq4) {
                    wq4Var = (wq4) qz2Var;
                    int i2 = wq4Var.e;
                    if ((i2 & TLObject.FLAG_31) != 0) {
                        wq4Var.e = i2 - TLObject.FLAG_31;
                        obj2 = wq4Var.c;
                        i = wq4Var.e;
                        if (i == 0) {
                            if (i != 1) {
                                if (i == 2) {
                                    obj = wq4Var.b;
                                    this = wq4Var.a;
                                    c9f.b(obj2);
                                } else if (i != 3) {
                                    trb.b("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                            }
                            c9f.b(obj2);
                            return ojcVar;
                        }
                        c9f.b(obj2);
                        if (!((mh9) obj4).a) {
                            wq4Var.a = this;
                            wq4Var.b = obj;
                            wq4Var.e = 2;
                            obj2 = ((ra3) dqbVar).invoke(obj, wq4Var);
                            break;
                        } else {
                            wq4Var.e = 1;
                            if (((lq4) obj3).c(obj, wq4Var) != m03Var) {
                                return ojcVar;
                            }
                        }
                        return m03Var;
                        if (!((Boolean) obj2).booleanValue()) {
                            return ojcVar;
                        }
                        ((mh9) this.b).a = true;
                        lq4 lq4Var = (lq4) this.c;
                        wq4Var.a = null;
                        wq4Var.b = null;
                        wq4Var.e = 3;
                        if (lq4Var.c(obj, wq4Var) != m03Var) {
                            return ojcVar;
                        }
                        return m03Var;
                    }
                }
                wq4Var = new wq4(this, qz2Var);
                obj2 = wq4Var.c;
                i = wq4Var.e;
                if (i == 0) {
                }
                if (!((Boolean) obj2).booleanValue()) {
                }
            default:
                Object a = w6e.a((d03) obj4, obj, obj3, (uj1) dqbVar, qz2Var);
                return a == m03Var ? a : ojcVar;
        }
    }

    public xq4(mh9 mh9Var, lq4 lq4Var, ra3 ra3Var) {
        this.b = mh9Var;
        this.c = lq4Var;
        this.d = ra3Var;
    }
}
