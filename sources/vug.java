// default package

import java.util.NoSuchElementException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class vug {
    /* JADX WARN: Removed duplicated region for block: B:14:0x0061 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(cv4 cv4Var, q13 q13Var) {
        sv4 sv4Var;
        int i;
        dy2 dy2Var;
        zp9 zp9Var;
        i1 e;
        rv4 rv4Var;
        Object obj;
        if (q13Var instanceof sv4) {
            sv4Var = (sv4) q13Var;
            int i2 = sv4Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                sv4Var.d = i2 - TLObject.FLAG_31;
                Object obj2 = sv4Var.c;
                i = sv4Var.d;
                dy2Var = wnf.a;
                if (i != 0) {
                    q5h.b(obj2);
                    zp9 zp9Var2 = new zp9();
                    zp9Var2.a = dy2Var;
                    rv4 rv4Var2 = new rv4(zp9Var2, (byte) 0);
                    try {
                        sv4Var.a = zp9Var2;
                        sv4Var.b = rv4Var2;
                        sv4Var.d = 1;
                        Object f = cv4Var.f(rv4Var2, sv4Var);
                        Object obj3 = l23.a;
                        if (f == obj3) {
                            return obj3;
                        }
                        zp9Var = zp9Var2;
                    } catch (i1 e2) {
                        zp9Var = zp9Var2;
                        e = e2;
                        rv4Var = rv4Var2;
                        if (e.a != rv4Var) {
                        }
                        obj = zp9Var.a;
                        if (obj == dy2Var) {
                        }
                    }
                } else {
                    if (i != 1) {
                        dld.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    rv4Var = sv4Var.b;
                    zp9Var = sv4Var.a;
                    try {
                        q5h.b(obj2);
                    } catch (i1 e3) {
                        e = e3;
                        if (e.a != rv4Var) {
                            throw e;
                        }
                        obj = zp9Var.a;
                        if (obj == dy2Var) {
                        }
                    }
                }
                obj = zp9Var.a;
                if (obj == dy2Var) {
                    return obj;
                }
                throw new NoSuchElementException("Expected at least one element");
            }
        }
        sv4Var = new sv4(q13Var);
        Object obj22 = sv4Var.c;
        i = sv4Var.d;
        dy2Var = wnf.a;
        if (i != 0) {
        }
        obj = zp9Var.a;
        if (obj == dy2Var) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object b(cv4 cv4Var, q13 q13Var) {
        tv4 tv4Var;
        int i;
        zp9 zp9Var;
        i1 e;
        rv4 rv4Var;
        if (q13Var instanceof tv4) {
            tv4Var = (tv4) q13Var;
            int i2 = tv4Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                tv4Var.d = i2 - TLObject.FLAG_31;
                Object obj = tv4Var.c;
                i = tv4Var.d;
                if (i != 0) {
                    q5h.b(obj);
                    zp9 zp9Var2 = new zp9();
                    rv4 rv4Var2 = new rv4(zp9Var2, (byte) 1);
                    try {
                        tv4Var.a = zp9Var2;
                        tv4Var.b = rv4Var2;
                        tv4Var.d = 1;
                        Object f = cv4Var.f(rv4Var2, tv4Var);
                        Object obj2 = l23.a;
                        if (f == obj2) {
                            return obj2;
                        }
                        zp9Var = zp9Var2;
                    } catch (i1 e2) {
                        zp9Var = zp9Var2;
                        e = e2;
                        rv4Var = rv4Var2;
                        if (e.a != rv4Var) {
                        }
                        return zp9Var.a;
                    }
                } else {
                    if (i != 1) {
                        dld.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    rv4Var = tv4Var.b;
                    zp9Var = tv4Var.a;
                    try {
                        q5h.b(obj);
                    } catch (i1 e3) {
                        e = e3;
                        if (e.a != rv4Var) {
                            throw e;
                        }
                        return zp9Var.a;
                    }
                }
                return zp9Var.a;
            }
        }
        tv4Var = new tv4(q13Var);
        Object obj3 = tv4Var.c;
        i = tv4Var.d;
        if (i != 0) {
        }
        return zp9Var.a;
    }
}
