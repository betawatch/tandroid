// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class yxe {
    /* JADX WARN: Removed duplicated region for block: B:18:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(p1c p1cVar, sa3 sa3Var, Throwable th, qz2 qz2Var) {
        mq4 mq4Var;
        int i;
        try {
            if (qz2Var instanceof mq4) {
                mq4Var = (mq4) qz2Var;
                int i2 = mq4Var.c;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    mq4Var.c = i2 - TLObject.FLAG_31;
                    Object obj = mq4Var.b;
                    i = mq4Var.c;
                    if (i != 0) {
                        a9f.b(obj);
                        mq4Var.a = th;
                        mq4Var.c = 1;
                        Object a = sa3Var.a(p1cVar, th, mq4Var);
                        Object obj2 = m03.a;
                        if (a == obj2) {
                            return obj2;
                        }
                    } else {
                        if (i != 1) {
                            prb.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        th = mq4Var.a;
                        a9f.b(obj);
                    }
                    return mjc.a;
                }
            }
            if (i != 0) {
            }
            return mjc.a;
        } catch (Throwable th2) {
            if (th != null && th != th2) {
                uve.a(th2, th);
            }
            throw th2;
        }
        mq4Var = new mq4(qz2Var);
        Object obj3 = mq4Var.b;
        i = mq4Var.c;
    }
}
