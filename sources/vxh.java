// default package

import java.util.NoSuchElementException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class vxh {
    /* JADX WARN: Removed duplicated region for block: B:14:0x0061 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(zm4 zm4Var, jw2 jw2Var) {
        pn4 pn4Var;
        int i;
        za4 za4Var;
        j99 j99Var;
        i1 e;
        on4 on4Var;
        Object obj;
        if (jw2Var instanceof pn4) {
            pn4Var = (pn4) jw2Var;
            int i2 = pn4Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                pn4Var.d = i2 - TLObject.FLAG_31;
                Object obj2 = pn4Var.c;
                i = pn4Var.d;
                za4Var = ipg.a;
                if (i != 0) {
                    d8i.b(obj2);
                    j99 j99Var2 = new j99();
                    j99Var2.a = za4Var;
                    on4 on4Var2 = new on4(j99Var2, (byte) 0);
                    try {
                        pn4Var.a = j99Var2;
                        pn4Var.b = on4Var2;
                        pn4Var.d = 1;
                        Object q = zm4Var.q(on4Var2, pn4Var);
                        Object obj3 = dx2.a;
                        if (q == obj3) {
                            return obj3;
                        }
                        j99Var = j99Var2;
                    } catch (i1 e2) {
                        j99Var = j99Var2;
                        e = e2;
                        on4Var = on4Var2;
                        if (e.a != on4Var) {
                        }
                        obj = j99Var.a;
                        if (obj == za4Var) {
                        }
                    }
                } else {
                    if (i != 1) {
                        fce.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    on4Var = pn4Var.b;
                    j99Var = pn4Var.a;
                    try {
                        d8i.b(obj2);
                    } catch (i1 e3) {
                        e = e3;
                        if (e.a != on4Var) {
                            throw e;
                        }
                        obj = j99Var.a;
                        if (obj == za4Var) {
                        }
                    }
                }
                obj = j99Var.a;
                if (obj == za4Var) {
                    return obj;
                }
                throw new NoSuchElementException("Expected at least one element");
            }
        }
        pn4Var = new pn4(jw2Var);
        Object obj22 = pn4Var.c;
        i = pn4Var.d;
        za4Var = ipg.a;
        if (i != 0) {
        }
        obj = j99Var.a;
        if (obj == za4Var) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object b(zm4 zm4Var, jw2 jw2Var) {
        qn4 qn4Var;
        int i;
        j99 j99Var;
        i1 e;
        on4 on4Var;
        if (jw2Var instanceof qn4) {
            qn4Var = (qn4) jw2Var;
            int i2 = qn4Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                qn4Var.d = i2 - TLObject.FLAG_31;
                Object obj = qn4Var.c;
                i = qn4Var.d;
                if (i != 0) {
                    d8i.b(obj);
                    j99 j99Var2 = new j99();
                    on4 on4Var2 = new on4(j99Var2, (byte) 1);
                    try {
                        qn4Var.a = j99Var2;
                        qn4Var.b = on4Var2;
                        qn4Var.d = 1;
                        Object q = zm4Var.q(on4Var2, qn4Var);
                        Object obj2 = dx2.a;
                        if (q == obj2) {
                            return obj2;
                        }
                        j99Var = j99Var2;
                    } catch (i1 e2) {
                        j99Var = j99Var2;
                        e = e2;
                        on4Var = on4Var2;
                        if (e.a != on4Var) {
                        }
                        return j99Var.a;
                    }
                } else {
                    if (i != 1) {
                        fce.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    on4Var = qn4Var.b;
                    j99Var = qn4Var.a;
                    try {
                        d8i.b(obj);
                    } catch (i1 e3) {
                        e = e3;
                        if (e.a != on4Var) {
                            throw e;
                        }
                        return j99Var.a;
                    }
                }
                return j99Var.a;
            }
        }
        qn4Var = new qn4(jw2Var);
        Object obj3 = qn4Var.c;
        i = qn4Var.d;
        if (i != 0) {
        }
        return j99Var.a;
    }
}
