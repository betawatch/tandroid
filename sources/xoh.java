// default package

import java.util.concurrent.CancellationException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class xoh {
    /* JADX WARN: Code restructure failed: missing block: B:28:0x009a, code lost:
    
        if (r1.c(r11, r0) == r5) goto L37;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0071 A[Catch: all -> 0x00a9, TryCatch #0 {all -> 0x00a9, blocks: (B:12:0x002f, B:14:0x0056, B:17:0x0069, B:19:0x0071, B:21:0x0077, B:23:0x007d, B:24:0x0085, B:27:0x008c, B:29:0x0086, B:38:0x0041, B:41:0x004c), top: B:7:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x009a -> B:13:0x009d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(gr4 gr4Var, vy8 vy8Var, boolean z, xy2 xy2Var) {
        hr4 hr4Var;
        int i;
        s21 s21Var;
        s21 s21Var2;
        gr4 gr4Var2;
        try {
            if (xy2Var instanceof hr4) {
                hr4Var = (hr4) xy2Var;
                int i2 = hr4Var.f;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    hr4Var.f = i2 - TLObject.FLAG_31;
                    Object obj = hr4Var.e;
                    i = hr4Var.f;
                    CancellationException cancellationException = null;
                    sz2 sz2Var = sz2.a;
                    if (i != 0) {
                        wzh.b(obj);
                        if (gr4Var instanceof hpe) {
                            throw ((hpe) gr4Var).a;
                        }
                        t21 t21Var = vy8Var.e;
                        t21Var.getClass();
                        s21Var = new s21(t21Var);
                        hr4Var.a = gr4Var;
                        hr4Var.b = vy8Var;
                        hr4Var.c = s21Var;
                        hr4Var.d = z;
                        hr4Var.f = 1;
                        obj = s21Var.b(hr4Var);
                        if (obj != sz2Var) {
                        }
                        return sz2Var;
                    }
                    if (i != 1) {
                        if (i != 2) {
                            rfe.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        z = hr4Var.d;
                        s21Var2 = hr4Var.c;
                        vy8Var = hr4Var.b;
                        gr4Var2 = hr4Var.a;
                        wzh.b(obj);
                        gr4 gr4Var3 = gr4Var2;
                        s21Var = s21Var2;
                        gr4Var = gr4Var3;
                        hr4Var.a = gr4Var;
                        hr4Var.b = vy8Var;
                        hr4Var.c = s21Var;
                        hr4Var.d = z;
                        hr4Var.f = 1;
                        obj = s21Var.b(hr4Var);
                        if (obj != sz2Var) {
                            s21 s21Var3 = s21Var;
                            gr4Var2 = gr4Var;
                            s21Var2 = s21Var3;
                            if (!((Boolean) obj).booleanValue()) {
                                if (z) {
                                    vy8Var.cancel(null);
                                }
                                return a8f.a;
                            }
                            Object obj2 = s21Var2.a;
                            mv2 mv2Var = v21.p;
                            if (obj2 != mv2Var) {
                                s21Var2.a = mv2Var;
                                if (obj2 == v21.l) {
                                    Throwable l = s21Var2.c.l();
                                    int i3 = i0b.a;
                                    throw l;
                                }
                            } else {
                                rfe.b("`hasNext()` has not been invoked");
                                obj2 = null;
                            }
                            hr4Var.a = gr4Var2;
                            hr4Var.b = vy8Var;
                            hr4Var.c = s21Var2;
                            hr4Var.d = z;
                            hr4Var.f = 2;
                        }
                        return sz2Var;
                    }
                    z = hr4Var.d;
                    s21Var2 = hr4Var.c;
                    vy8Var = hr4Var.b;
                    gr4Var2 = hr4Var.a;
                    wzh.b(obj);
                    if (!((Boolean) obj).booleanValue()) {
                    }
                }
            }
            if (i != 0) {
            }
        } finally {
        }
        hr4Var = new hr4(xy2Var);
        Object obj3 = hr4Var.e;
        i = hr4Var.f;
        CancellationException cancellationException2 = null;
        sz2 sz2Var2 = sz2.a;
    }
}
