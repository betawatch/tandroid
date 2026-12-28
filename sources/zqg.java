// default package

import java.util.Collection;
import java.util.Iterator;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class zqg {
    public static final Object a(ch3[] ch3VarArr, dob dobVar) {
        if (ch3VarArr.length == 0) {
            return c64.a;
        }
        xe0 xe0Var = new xe0(ch3VarArr);
        lc1 lc1Var = new lc1(1, dph.a(dobVar));
        lc1Var.s();
        int length = ch3VarArr.length;
        ve0[] ve0VarArr = new ve0[length];
        for (int i = 0; i < length; i++) {
            ch3 ch3Var = ch3VarArr[i];
            ch3Var.start();
            ve0 ve0Var = new ve0(xe0Var, lc1Var);
            ve0Var.f = tph.c(ch3Var, true, ve0Var);
            ve0VarArr[i] = ve0Var;
        }
        we0 we0Var = new we0(ve0VarArr);
        for (int i2 = 0; i2 < length; i2++) {
            ve0 ve0Var2 = ve0VarArr[i2];
            ve0Var2.getClass();
            ny.a.putObjectVolatile(ve0Var2, ve0.n, we0Var);
        }
        if (lc1Var.r() instanceof gv7) {
            lc1Var.v(we0Var);
        } else {
            we0Var.b();
        }
        return lc1Var.q();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object b(Collection collection, vy2 vy2Var) {
        ze0 ze0Var;
        int i;
        Iterator it;
        if (vy2Var instanceof ze0) {
            ze0Var = (ze0) vy2Var;
            int i2 = ze0Var.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                ze0Var.c = i2 - TLObject.FLAG_31;
                Object obj = ze0Var.b;
                i = ze0Var.c;
                if (i != 0) {
                    gwh.b(obj);
                    it = collection.iterator();
                } else {
                    if (i != 1) {
                        vce.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    it = ze0Var.a;
                    gwh.b(obj);
                }
                while (it.hasNext()) {
                    h26 h26Var = (h26) it.next();
                    ze0Var.a = it;
                    ze0Var.c = 1;
                    Object join = h26Var.join(ze0Var);
                    qz2 qz2Var = qz2.a;
                    if (join == qz2Var) {
                        return qz2Var;
                    }
                }
                return j4f.a;
            }
        }
        ze0Var = new ze0(vy2Var);
        Object obj2 = ze0Var.b;
        i = ze0Var.c;
        if (i != 0) {
        }
        while (it.hasNext()) {
        }
        return j4f.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x004f -> B:10:0x0052). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object c(h26[] h26VarArr, vy2 vy2Var) {
        ye0 ye0Var;
        int i;
        int i2;
        h26[] h26VarArr2;
        int length;
        if (vy2Var instanceof ye0) {
            ye0Var = (ye0) vy2Var;
            int i3 = ye0Var.e;
            if ((i3 & TLObject.FLAG_31) != 0) {
                ye0Var.e = i3 - TLObject.FLAG_31;
                Object obj = ye0Var.d;
                i = ye0Var.e;
                if (i != 0) {
                    gwh.b(obj);
                    i2 = 0;
                    h26VarArr2 = h26VarArr;
                    length = h26VarArr.length;
                    if (i2 < length) {
                    }
                } else {
                    if (i != 1) {
                        vce.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    length = ye0Var.c;
                    i2 = ye0Var.b;
                    h26[] h26VarArr3 = (h26[]) ye0Var.a;
                    gwh.b(obj);
                    h26VarArr2 = h26VarArr3;
                    i2++;
                    if (i2 < length) {
                        h26 h26Var = h26VarArr2[i2];
                        ye0Var.a = h26VarArr2;
                        ye0Var.b = i2;
                        ye0Var.c = length;
                        ye0Var.e = 1;
                        Object join = h26Var.join(ye0Var);
                        qz2 qz2Var = qz2.a;
                        if (join == qz2Var) {
                            return qz2Var;
                        }
                        i2++;
                        if (i2 < length) {
                            return j4f.a;
                        }
                    }
                }
            }
        }
        ye0Var = new ye0(vy2Var);
        Object obj2 = ye0Var.d;
        i = ye0Var.e;
        if (i != 0) {
        }
    }
}
