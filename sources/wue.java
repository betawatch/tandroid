// default package

import java.util.concurrent.CancellationException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class wue {
    /* JADX WARN: Code restructure failed: missing block: B:24:0x008b, code lost:
    
        if (r1.c(r11, r0) == r5) goto L34;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0071 A[Catch: all -> 0x00ab, TryCatch #0 {all -> 0x00ab, blocks: (B:12:0x002f, B:14:0x0056, B:17:0x0069, B:19:0x0071, B:21:0x0077, B:23:0x007d, B:25:0x0092, B:26:0x009a, B:28:0x009b, B:29:0x00a2, B:38:0x0041, B:41:0x004c), top: B:7:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x008b -> B:13:0x008e). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(pp4 pp4Var, jv8 jv8Var, boolean z, xy2 xy2Var) {
        qp4 qp4Var;
        int i;
        x11 x11Var;
        x11 x11Var2;
        pp4 pp4Var2;
        try {
            if (xy2Var instanceof qp4) {
                qp4Var = (qp4) xy2Var;
                int i2 = qp4Var.f;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    qp4Var.f = i2 - TLObject.FLAG_31;
                    Object obj = qp4Var.e;
                    i = qp4Var.f;
                    sz2 sz2Var = sz2.a;
                    if (i != 0) {
                        e6f.b(obj);
                        if (pp4Var instanceof vyb) {
                            throw ((vyb) pp4Var).a;
                        }
                        y11 y11Var = jv8Var.e;
                        y11Var.getClass();
                        x11Var = new x11(y11Var);
                        qp4Var.a = pp4Var;
                        qp4Var.b = jv8Var;
                        qp4Var.c = x11Var;
                        qp4Var.d = z;
                        qp4Var.f = 1;
                        obj = x11Var.b(qp4Var);
                        if (obj != sz2Var) {
                        }
                        return sz2Var;
                    }
                    if (i != 1) {
                        if (i != 2) {
                            xob.c("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        z = qp4Var.d;
                        x11Var2 = qp4Var.c;
                        jv8Var = qp4Var.b;
                        pp4Var2 = qp4Var.a;
                        e6f.b(obj);
                        pp4 pp4Var3 = pp4Var2;
                        x11Var = x11Var2;
                        pp4Var = pp4Var3;
                        qp4Var.a = pp4Var;
                        qp4Var.b = jv8Var;
                        qp4Var.c = x11Var;
                        qp4Var.d = z;
                        qp4Var.f = 1;
                        obj = x11Var.b(qp4Var);
                        if (obj != sz2Var) {
                            x11 x11Var3 = x11Var;
                            pp4Var2 = pp4Var;
                            x11Var2 = x11Var3;
                            if (!((Boolean) obj).booleanValue()) {
                                if (z) {
                                    jv8Var.cancel(null);
                                }
                                return vgc.a;
                            }
                            Object obj2 = x11Var2.a;
                            ct8 ct8Var = a21.p;
                            if (obj2 == ct8Var) {
                                throw new IllegalStateException("`hasNext()` has not been invoked");
                            }
                            x11Var2.a = ct8Var;
                            if (obj2 == a21.l) {
                                Throwable l = x11Var2.c.l();
                                int i3 = qxa.a;
                                throw l;
                            }
                            qp4Var.a = pp4Var2;
                            qp4Var.b = jv8Var;
                            qp4Var.c = x11Var2;
                            qp4Var.d = z;
                            qp4Var.f = 2;
                        }
                        return sz2Var;
                    }
                    z = qp4Var.d;
                    x11Var2 = qp4Var.c;
                    jv8Var = qp4Var.b;
                    pp4Var2 = qp4Var.a;
                    e6f.b(obj);
                    if (!((Boolean) obj).booleanValue()) {
                    }
                }
            }
            if (i != 0) {
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                if (z) {
                    CancellationException cancellationException = th instanceof CancellationException ? th : null;
                    if (cancellationException == null) {
                        cancellationException = new CancellationException("Channel was consumed, consumer had failed");
                        cancellationException.initCause(th);
                    }
                    jv8Var.cancel(cancellationException);
                }
                throw th2;
            }
        }
        qp4Var = new qp4(xy2Var);
        Object obj3 = qp4Var.e;
        i = qp4Var.f;
        sz2 sz2Var2 = sz2.a;
    }
}
