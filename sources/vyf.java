// default package

import java.util.Collection;
import java.util.Iterator;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class vyf {
    public static final Object a(wj3[] wj3VarArr, uyb uybVar) {
        if (wj3VarArr.length == 0) {
            return r94.a;
        }
        qf0 qf0Var = new qf0(wj3VarArr);
        sd1 sd1Var = new sd1(1, hwg.a(uybVar));
        sd1Var.s();
        int length = wj3VarArr.length;
        of0[] of0VarArr = new of0[length];
        for (int i = 0; i < length; i++) {
            wj3 wj3Var = wj3VarArr[i];
            wj3Var.start();
            of0 of0Var = new of0(qf0Var, sd1Var);
            of0Var.f = pxg.c(wj3Var, true, of0Var);
            of0VarArr[i] = of0Var;
        }
        pf0 pf0Var = new pf0(of0VarArr);
        for (int i2 = 0; i2 < length; i2++) {
            of0 of0Var2 = of0VarArr[i2];
            of0Var2.getClass();
            cz.a.putObjectVolatile(of0Var2, of0.n, pf0Var);
        }
        if (sd1Var.r() instanceof x18) {
            sd1Var.v(pf0Var);
        } else {
            pf0Var.b();
        }
        return sd1Var.q();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object b(Collection collection, p13 p13Var) {
        sf0 sf0Var;
        int i;
        Iterator it;
        if (p13Var instanceof sf0) {
            sf0Var = (sf0) p13Var;
            int i2 = sf0Var.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                sf0Var.c = i2 - TLObject.FLAG_31;
                Object obj = sf0Var.b;
                i = sf0Var.c;
                if (i != 0) {
                    c4h.b(obj);
                    it = collection.iterator();
                } else {
                    if (i != 1) {
                        ujd.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    it = sf0Var.a;
                    c4h.b(obj);
                }
                while (it.hasNext()) {
                    x76 x76Var = (x76) it.next();
                    sf0Var.a = it;
                    sf0Var.c = 1;
                    Object join = x76Var.join(sf0Var);
                    k23 k23Var = k23.a;
                    if (join == k23Var) {
                        return k23Var;
                    }
                }
                return fce.a;
            }
        }
        sf0Var = new sf0(p13Var);
        Object obj2 = sf0Var.b;
        i = sf0Var.c;
        if (i != 0) {
        }
        while (it.hasNext()) {
        }
        return fce.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x004f -> B:10:0x0052). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object c(x76[] x76VarArr, p13 p13Var) {
        rf0 rf0Var;
        int i;
        int i2;
        x76[] x76VarArr2;
        int length;
        if (p13Var instanceof rf0) {
            rf0Var = (rf0) p13Var;
            int i3 = rf0Var.e;
            if ((i3 & TLObject.FLAG_31) != 0) {
                rf0Var.e = i3 - TLObject.FLAG_31;
                Object obj = rf0Var.d;
                i = rf0Var.e;
                if (i != 0) {
                    c4h.b(obj);
                    i2 = 0;
                    x76VarArr2 = x76VarArr;
                    length = x76VarArr.length;
                    if (i2 < length) {
                    }
                } else {
                    if (i != 1) {
                        ujd.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    length = rf0Var.c;
                    i2 = rf0Var.b;
                    x76[] x76VarArr3 = (x76[]) rf0Var.a;
                    c4h.b(obj);
                    x76VarArr2 = x76VarArr3;
                    i2++;
                    if (i2 < length) {
                        x76 x76Var = x76VarArr2[i2];
                        rf0Var.a = x76VarArr2;
                        rf0Var.b = i2;
                        rf0Var.c = length;
                        rf0Var.e = 1;
                        Object join = x76Var.join(rf0Var);
                        k23 k23Var = k23.a;
                        if (join == k23Var) {
                            return k23Var;
                        }
                        i2++;
                        if (i2 < length) {
                            return fce.a;
                        }
                    }
                }
            }
        }
        rf0Var = new rf0(p13Var);
        Object obj2 = rf0Var.d;
        i = rf0Var.e;
        if (i != 0) {
        }
    }
}
