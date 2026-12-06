// default package

import java.util.Collection;
import java.util.Iterator;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class y0e {
    public static final Object a(xf3[] xf3VarArr, pnb pnbVar) {
        if (xf3VarArr.length == 0) {
            return f54.a;
        }
        be0 be0Var = new be0(xf3VarArr);
        bc1 bc1Var = new bc1(1, lye.a(pnbVar));
        bc1Var.s();
        int length = xf3VarArr.length;
        zd0[] zd0VarArr = new zd0[length];
        for (int i = 0; i < length; i++) {
            xf3 xf3Var = xf3VarArr[i];
            xf3Var.start();
            zd0 zd0Var = new zd0(be0Var, bc1Var);
            zd0Var.f = xye.c(xf3Var, true, zd0Var);
            zd0VarArr[i] = zd0Var;
        }
        ae0 ae0Var = new ae0(zd0VarArr);
        for (int i2 = 0; i2 < length; i2++) {
            zd0 zd0Var2 = zd0VarArr[i2];
            zd0Var2.getClass();
            wx.a.putObjectVolatile(zd0Var2, zd0.n, ae0Var);
        }
        if (bc1Var.r() instanceof ht7) {
            bc1Var.v(ae0Var);
        } else {
            ae0Var.b();
        }
        return bc1Var.q();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object b(Collection collection, cz2 cz2Var) {
        de0 de0Var;
        int i;
        Iterator it;
        if (cz2Var instanceof de0) {
            de0Var = (de0) cz2Var;
            int i2 = de0Var.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                de0Var.c = i2 - TLObject.FLAG_31;
                Object obj = de0Var.b;
                i = de0Var.c;
                if (i != 0) {
                    i6f.b(obj);
                    it = collection.iterator();
                } else {
                    if (i != 1) {
                        fpb.c("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    it = de0Var.a;
                    i6f.b(obj);
                }
                while (it.hasNext()) {
                    rz5 rz5Var = (rz5) it.next();
                    de0Var.a = it;
                    de0Var.c = 1;
                    Object join = rz5Var.join(de0Var);
                    xz2 xz2Var = xz2.a;
                    if (join == xz2Var) {
                        return xz2Var;
                    }
                }
                return chc.a;
            }
        }
        de0Var = new de0(cz2Var);
        Object obj2 = de0Var.b;
        i = de0Var.c;
        if (i != 0) {
        }
        while (it.hasNext()) {
        }
        return chc.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x004f -> B:10:0x0052). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object c(rz5[] rz5VarArr, cz2 cz2Var) {
        ce0 ce0Var;
        int i;
        int i2;
        rz5[] rz5VarArr2;
        int length;
        if (cz2Var instanceof ce0) {
            ce0Var = (ce0) cz2Var;
            int i3 = ce0Var.e;
            if ((i3 & TLObject.FLAG_31) != 0) {
                ce0Var.e = i3 - TLObject.FLAG_31;
                Object obj = ce0Var.d;
                i = ce0Var.e;
                if (i != 0) {
                    i6f.b(obj);
                    i2 = 0;
                    rz5VarArr2 = rz5VarArr;
                    length = rz5VarArr.length;
                    if (i2 < length) {
                    }
                } else {
                    if (i != 1) {
                        fpb.c("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    length = ce0Var.c;
                    i2 = ce0Var.b;
                    rz5[] rz5VarArr3 = (rz5[]) ce0Var.a;
                    i6f.b(obj);
                    rz5VarArr2 = rz5VarArr3;
                    i2++;
                    if (i2 < length) {
                        rz5 rz5Var = rz5VarArr2[i2];
                        ce0Var.a = rz5VarArr2;
                        ce0Var.b = i2;
                        ce0Var.c = length;
                        ce0Var.e = 1;
                        Object join = rz5Var.join(ce0Var);
                        xz2 xz2Var = xz2.a;
                        if (join == xz2Var) {
                            return xz2Var;
                        }
                        i2++;
                        if (i2 < length) {
                            return chc.a;
                        }
                    }
                }
            }
        }
        ce0Var = new ce0(cz2Var);
        Object obj2 = ce0Var.d;
        i = ce0Var.e;
        if (i != 0) {
        }
    }
}
