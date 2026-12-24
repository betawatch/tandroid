// default package

import java.util.Collection;
import java.util.Iterator;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class wge {
    public static final Object a(gk3[] gk3VarArr, i0c i0cVar) {
        if (gk3VarArr.length == 0) {
            return y94.a;
        }
        sf0 sf0Var = new sf0(gk3VarArr);
        zd1 zd1Var = new zd1(1, jef.a(i0cVar));
        zd1Var.s();
        int length = gk3VarArr.length;
        qf0[] qf0VarArr = new qf0[length];
        for (int i = 0; i < length; i++) {
            gk3 gk3Var = gk3VarArr[i];
            gk3Var.start();
            qf0 qf0Var = new qf0(sf0Var, zd1Var);
            qf0Var.f = qff.c(gk3Var, true, qf0Var);
            qf0VarArr[i] = qf0Var;
        }
        rf0 rf0Var = new rf0(qf0VarArr);
        for (int i2 = 0; i2 < length; i2++) {
            qf0 qf0Var2 = qf0VarArr[i2];
            qf0Var2.getClass();
            ez.a.putObjectVolatile(qf0Var2, qf0.n, rf0Var);
        }
        if (zd1Var.r() instanceof q28) {
            zd1Var.v(rf0Var);
        } else {
            rf0Var.b();
        }
        return zd1Var.q();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object b(Collection collection, y13 y13Var) {
        uf0 uf0Var;
        int i;
        Iterator it;
        if (y13Var instanceof uf0) {
            uf0Var = (uf0) y13Var;
            int i2 = uf0Var.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                uf0Var.c = i2 - TLObject.FLAG_31;
                Object obj = uf0Var.b;
                i = uf0Var.c;
                if (i != 0) {
                    jmf.b(obj);
                    it = collection.iterator();
                } else {
                    if (i != 1) {
                        w5c.h("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    it = uf0Var.a;
                    jmf.b(obj);
                }
                while (it.hasNext()) {
                    h86 h86Var = (h86) it.next();
                    uf0Var.a = it;
                    uf0Var.c = 1;
                    Object join = h86Var.join(uf0Var);
                    t23 t23Var = t23.a;
                    if (join == t23Var) {
                        return t23Var;
                    }
                }
                return nuc.a;
            }
        }
        uf0Var = new uf0(y13Var);
        Object obj2 = uf0Var.b;
        i = uf0Var.c;
        if (i != 0) {
        }
        while (it.hasNext()) {
        }
        return nuc.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x004f -> B:10:0x0052). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object c(h86[] h86VarArr, y13 y13Var) {
        tf0 tf0Var;
        int i;
        int i2;
        h86[] h86VarArr2;
        int length;
        if (y13Var instanceof tf0) {
            tf0Var = (tf0) y13Var;
            int i3 = tf0Var.e;
            if ((i3 & TLObject.FLAG_31) != 0) {
                tf0Var.e = i3 - TLObject.FLAG_31;
                Object obj = tf0Var.d;
                i = tf0Var.e;
                if (i != 0) {
                    jmf.b(obj);
                    i2 = 0;
                    h86VarArr2 = h86VarArr;
                    length = h86VarArr.length;
                    if (i2 < length) {
                    }
                } else {
                    if (i != 1) {
                        w5c.h("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    length = tf0Var.c;
                    i2 = tf0Var.b;
                    h86[] h86VarArr3 = (h86[]) tf0Var.a;
                    jmf.b(obj);
                    h86VarArr2 = h86VarArr3;
                    i2++;
                    if (i2 < length) {
                        h86 h86Var = h86VarArr2[i2];
                        tf0Var.a = h86VarArr2;
                        tf0Var.b = i2;
                        tf0Var.c = length;
                        tf0Var.e = 1;
                        Object join = h86Var.join(tf0Var);
                        t23 t23Var = t23.a;
                        if (join == t23Var) {
                            return t23Var;
                        }
                        i2++;
                        if (i2 < length) {
                            return nuc.a;
                        }
                    }
                }
            }
        }
        tf0Var = new tf0(y13Var);
        Object obj2 = tf0Var.d;
        i = tf0Var.e;
        if (i != 0) {
        }
    }
}
