// default package

import java.io.Serializable;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class yp4 implements pp4 {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ pp4 b;
    public final /* synthetic */ Serializable c;

    public yp4(pp4 pp4Var, ef9 ef9Var) {
        this.b = pp4Var;
        this.c = ef9Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x006a, code lost:
    
        if (r11.c(r10, r0) == r3) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:?, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0054, code lost:
    
        if (r11 != r3) goto L19;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a1  */
    /* JADX WARN: Type inference failed for: r9v14 */
    @Override // pp4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Object obj, wy2 wy2Var) {
        xp4 xp4Var;
        int i;
        dq4 dq4Var;
        Object obj2;
        int i2;
        ?? r9;
        yp4 yp4Var;
        byte b = this.a;
        Object obj3 = vgc.a;
        Object obj4 = sz2.a;
        boolean z = true;
        switch (b) {
            case 0:
                try {
                    if (wy2Var instanceof xp4) {
                        xp4Var = (xp4) wy2Var;
                        int i3 = xp4Var.d;
                        if ((i3 & TLObject.FLAG_31) != 0) {
                            xp4Var.d = i3 - TLObject.FLAG_31;
                            Object obj5 = xp4Var.b;
                            i = xp4Var.d;
                            if (i != 0) {
                                e6f.b(obj5);
                                pp4 pp4Var = this.b;
                                xp4Var.a = this;
                                xp4Var.d = 1;
                                Object c = pp4Var.c(obj, xp4Var);
                                this = c;
                                if (c == obj4) {
                                    obj3 = obj4;
                                    this = c;
                                }
                            } else {
                                if (i != 1) {
                                    xob.c("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                yp4 yp4Var2 = xp4Var.a;
                                e6f.b(obj5);
                                this = yp4Var2;
                            }
                            return obj3;
                        }
                    }
                    if (i != 0) {
                    }
                    return obj3;
                } catch (Throwable th) {
                    ((ef9) this.c).a = th;
                    throw th;
                }
                xp4Var = new xp4(this, wy2Var);
                Object obj52 = xp4Var.b;
                i = xp4Var.d;
            default:
                if (wy2Var instanceof dq4) {
                    dq4Var = (dq4) wy2Var;
                    int i4 = dq4Var.c;
                    if ((i4 & TLObject.FLAG_31) != 0) {
                        dq4Var.c = i4 - TLObject.FLAG_31;
                        obj2 = dq4Var.b;
                        i2 = dq4Var.c;
                        if (i2 != 0) {
                            e6f.b(obj2);
                            u93 u93Var = (u93) this.c;
                            dq4Var.a = this;
                            dq4Var.e = obj;
                            dq4Var.c = 1;
                            obj2 = u93Var.invoke(obj, dq4Var);
                            this = this;
                            break;
                        } else {
                            if (i2 != 1) {
                                if (i2 != 2) {
                                    xob.c("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                yp4 yp4Var3 = dq4Var.a;
                                e6f.b(obj2);
                                yp4Var = yp4Var3;
                                if (z) {
                                    return obj3;
                                }
                                throw new j1(yp4Var);
                            }
                            obj = dq4Var.e;
                            yp4 yp4Var4 = dq4Var.a;
                            e6f.b(obj2);
                            r9 = yp4Var4;
                        }
                        if (!((Boolean) obj2).booleanValue()) {
                            pp4 pp4Var2 = r9.b;
                            dq4Var.a = r9;
                            dq4Var.e = null;
                            dq4Var.c = 2;
                            yp4Var = r9;
                            break;
                        } else {
                            z = false;
                            yp4Var = r9;
                        }
                        if (z) {
                        }
                    }
                }
                dq4Var = new dq4(this, wy2Var);
                obj2 = dq4Var.b;
                i2 = dq4Var.c;
                if (i2 != 0) {
                }
                if (!((Boolean) obj2).booleanValue()) {
                }
                if (z) {
                }
        }
    }

    public yp4(u93 u93Var, pp4 pp4Var) {
        this.c = u93Var;
        this.b = pp4Var;
    }
}
