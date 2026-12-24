// default package

import java.util.Collection;
import java.util.Iterator;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public abstract class y6e {
    public static final Object a(kg3[] kg3VarArr, lsb lsbVar) {
        if (kg3VarArr.length == 0) {
            return w54.a;
        }
        he0 he0Var = new he0(kg3VarArr);
        gc1 gc1Var = new gc1(1, m4f.a(lsbVar));
        gc1Var.s();
        int length = kg3VarArr.length;
        fe0[] fe0VarArr = new fe0[length];
        for (int i = 0; i < length; i++) {
            kg3 kg3Var = kg3VarArr[i];
            kg3Var.start();
            fe0 fe0Var = new fe0(he0Var, gc1Var);
            fe0Var.f = y4f.c(kg3Var, true, fe0Var);
            fe0VarArr[i] = fe0Var;
        }
        ge0 ge0Var = new ge0(fe0VarArr);
        for (int i2 = 0; i2 < length; i2++) {
            fe0 fe0Var2 = fe0VarArr[i2];
            fe0Var2.getClass();
            cy.a.putObjectVolatile(fe0Var2, fe0.n, ge0Var);
        }
        if (gc1Var.r() instanceof fw7) {
            gc1Var.v(ge0Var);
        } else {
            ge0Var.b();
        }
        return gc1Var.q();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object b(Collection collection, oz2 oz2Var) {
        je0 je0Var;
        int i;
        Iterator it;
        if (oz2Var instanceof je0) {
            je0Var = (je0) oz2Var;
            int i2 = je0Var.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                je0Var.c = i2 - TLObject.FLAG_31;
                Object obj = je0Var.b;
                i = je0Var.c;
                if (i != 0) {
                    jcf.b(obj);
                    it = collection.iterator();
                } else {
                    if (i != 1) {
                        cub.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    it = je0Var.a;
                    jcf.b(obj);
                }
                while (it.hasNext()) {
                    f26 f26Var = (f26) it.next();
                    je0Var.a = it;
                    je0Var.c = 1;
                    Object join = f26Var.join(je0Var);
                    j03 j03Var = j03.a;
                    if (join == j03Var) {
                        return j03Var;
                    }
                }
                return emc.a;
            }
        }
        je0Var = new je0(oz2Var);
        Object obj2 = je0Var.b;
        i = je0Var.c;
        if (i != 0) {
        }
        while (it.hasNext()) {
        }
        return emc.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x004f -> B:10:0x0052). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object c(f26[] f26VarArr, oz2 oz2Var) {
        ie0 ie0Var;
        int i;
        int i2;
        f26[] f26VarArr2;
        int length;
        if (oz2Var instanceof ie0) {
            ie0Var = (ie0) oz2Var;
            int i3 = ie0Var.e;
            if ((i3 & TLObject.FLAG_31) != 0) {
                ie0Var.e = i3 - TLObject.FLAG_31;
                Object obj = ie0Var.d;
                i = ie0Var.e;
                if (i != 0) {
                    jcf.b(obj);
                    i2 = 0;
                    f26VarArr2 = f26VarArr;
                    length = f26VarArr.length;
                    if (i2 < length) {
                    }
                } else {
                    if (i != 1) {
                        cub.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    length = ie0Var.c;
                    i2 = ie0Var.b;
                    f26[] f26VarArr3 = (f26[]) ie0Var.a;
                    jcf.b(obj);
                    f26VarArr2 = f26VarArr3;
                    i2++;
                    if (i2 < length) {
                        f26 f26Var = f26VarArr2[i2];
                        ie0Var.a = f26VarArr2;
                        ie0Var.b = i2;
                        ie0Var.c = length;
                        ie0Var.e = 1;
                        Object join = f26Var.join(ie0Var);
                        j03 j03Var = j03.a;
                        if (join == j03Var) {
                            return j03Var;
                        }
                        i2++;
                        if (i2 < length) {
                            return emc.a;
                        }
                    }
                }
            }
        }
        ie0Var = new ie0(oz2Var);
        Object obj2 = ie0Var.d;
        i = ie0Var.e;
        if (i != 0) {
        }
    }
}
