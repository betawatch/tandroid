// default package

import java.util.NoSuchElementException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class wve {
    /* JADX WARN: Removed duplicated region for block: B:14:0x0061 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(up4 up4Var, ez2 ez2Var) {
        lq4 lq4Var;
        int i;
        qv2 qv2Var;
        jg9 jg9Var;
        j1 e;
        kq4 kq4Var;
        Object obj;
        if (ez2Var instanceof lq4) {
            lq4Var = (lq4) ez2Var;
            int i2 = lq4Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                lq4Var.d = i2 - TLObject.FLAG_31;
                Object obj2 = lq4Var.c;
                i = lq4Var.d;
                qv2Var = jpd.a;
                if (i != 0) {
                    w6f.b(obj2);
                    jg9 jg9Var2 = new jg9();
                    jg9Var2.a = qv2Var;
                    kq4 kq4Var2 = new kq4(jg9Var2, (byte) 0);
                    try {
                        lq4Var.a = jg9Var2;
                        lq4Var.b = kq4Var2;
                        lq4Var.d = 1;
                        Object i3 = up4Var.i(kq4Var2, lq4Var);
                        Object obj3 = zz2.a;
                        if (i3 == obj3) {
                            return obj3;
                        }
                        jg9Var = jg9Var2;
                    } catch (j1 e2) {
                        jg9Var = jg9Var2;
                        e = e2;
                        kq4Var = kq4Var2;
                        if (e.a != kq4Var) {
                            throw e;
                        }
                        obj = jg9Var.a;
                        if (obj == qv2Var) {
                        }
                    }
                } else {
                    if (i != 1) {
                        xpb.d("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kq4Var = lq4Var.b;
                    jg9Var = lq4Var.a;
                    try {
                        w6f.b(obj2);
                    } catch (j1 e3) {
                        e = e3;
                        if (e.a != kq4Var) {
                        }
                        obj = jg9Var.a;
                        if (obj == qv2Var) {
                        }
                    }
                }
                obj = jg9Var.a;
                if (obj == qv2Var) {
                    return obj;
                }
                throw new NoSuchElementException("Expected at least one element");
            }
        }
        lq4Var = new lq4(ez2Var);
        Object obj22 = lq4Var.c;
        i = lq4Var.d;
        qv2Var = jpd.a;
        if (i != 0) {
        }
        obj = jg9Var.a;
        if (obj == qv2Var) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object b(up4 up4Var, ez2 ez2Var) {
        mq4 mq4Var;
        int i;
        jg9 jg9Var;
        j1 e;
        kq4 kq4Var;
        if (ez2Var instanceof mq4) {
            mq4Var = (mq4) ez2Var;
            int i2 = mq4Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                mq4Var.d = i2 - TLObject.FLAG_31;
                Object obj = mq4Var.c;
                i = mq4Var.d;
                if (i != 0) {
                    w6f.b(obj);
                    jg9 jg9Var2 = new jg9();
                    kq4 kq4Var2 = new kq4(jg9Var2, (byte) 1);
                    try {
                        mq4Var.a = jg9Var2;
                        mq4Var.b = kq4Var2;
                        mq4Var.d = 1;
                        Object i3 = up4Var.i(kq4Var2, mq4Var);
                        Object obj2 = zz2.a;
                        if (i3 == obj2) {
                            return obj2;
                        }
                        jg9Var = jg9Var2;
                    } catch (j1 e2) {
                        jg9Var = jg9Var2;
                        e = e2;
                        kq4Var = kq4Var2;
                        if (e.a != kq4Var) {
                        }
                        return jg9Var.a;
                    }
                } else {
                    if (i != 1) {
                        xpb.d("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kq4Var = mq4Var.b;
                    jg9Var = mq4Var.a;
                    try {
                        w6f.b(obj);
                    } catch (j1 e3) {
                        e = e3;
                        if (e.a != kq4Var) {
                            throw e;
                        }
                        return jg9Var.a;
                    }
                }
                return jg9Var.a;
            }
        }
        mq4Var = new mq4(ez2Var);
        Object obj3 = mq4Var.c;
        i = mq4Var.d;
        if (i != 0) {
        }
        return jg9Var.a;
    }
}
