// default package

import java.io.Serializable;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class zn4 implements qn4 {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ qn4 b;
    public final /* synthetic */ Serializable c;

    public zn4(qn4 qn4Var, hb9 hb9Var) {
        this.b = qn4Var;
        this.c = hb9Var;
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
    @Override // qn4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Object obj, fy2 fy2Var) {
        yn4 yn4Var;
        int i;
        eo4 eo4Var;
        Object obj2;
        int i2;
        ?? r9;
        zn4 zn4Var;
        byte b = this.a;
        Object obj3 = icc.a;
        Object obj4 = bz2.a;
        boolean z = true;
        switch (b) {
            case 0:
                try {
                    if (fy2Var instanceof yn4) {
                        yn4Var = (yn4) fy2Var;
                        int i3 = yn4Var.d;
                        if ((i3 & TLObject.FLAG_31) != 0) {
                            yn4Var.d = i3 - TLObject.FLAG_31;
                            Object obj5 = yn4Var.b;
                            i = yn4Var.d;
                            if (i != 0) {
                                w0f.b(obj5);
                                qn4 qn4Var = this.b;
                                yn4Var.a = this;
                                yn4Var.d = 1;
                                Object c = qn4Var.c(obj, yn4Var);
                                this = c;
                                if (c == obj4) {
                                    obj3 = obj4;
                                    this = c;
                                }
                            } else {
                                if (i != 1) {
                                    okb.g("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                zn4 zn4Var2 = yn4Var.a;
                                w0f.b(obj5);
                                this = zn4Var2;
                            }
                            return obj3;
                        }
                    }
                    if (i != 0) {
                    }
                    return obj3;
                } catch (Throwable th) {
                    ((hb9) this.c).a = th;
                    throw th;
                }
                yn4Var = new yn4(this, fy2Var);
                Object obj52 = yn4Var.b;
                i = yn4Var.d;
            default:
                if (fy2Var instanceof eo4) {
                    eo4Var = (eo4) fy2Var;
                    int i4 = eo4Var.c;
                    if ((i4 & TLObject.FLAG_31) != 0) {
                        eo4Var.c = i4 - TLObject.FLAG_31;
                        obj2 = eo4Var.b;
                        i2 = eo4Var.c;
                        if (i2 != 0) {
                            w0f.b(obj2);
                            d93 d93Var = (d93) this.c;
                            eo4Var.a = this;
                            eo4Var.e = obj;
                            eo4Var.c = 1;
                            obj2 = d93Var.invoke(obj, eo4Var);
                            this = this;
                            break;
                        } else {
                            if (i2 != 1) {
                                if (i2 != 2) {
                                    okb.g("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                zn4 zn4Var3 = eo4Var.a;
                                w0f.b(obj2);
                                zn4Var = zn4Var3;
                                if (z) {
                                    return obj3;
                                }
                                throw new j1(zn4Var);
                            }
                            obj = eo4Var.e;
                            zn4 zn4Var4 = eo4Var.a;
                            w0f.b(obj2);
                            r9 = zn4Var4;
                        }
                        if (!((Boolean) obj2).booleanValue()) {
                            qn4 qn4Var2 = r9.b;
                            eo4Var.a = r9;
                            eo4Var.e = null;
                            eo4Var.c = 2;
                            zn4Var = r9;
                            break;
                        } else {
                            z = false;
                            zn4Var = r9;
                        }
                        if (z) {
                        }
                    }
                }
                eo4Var = new eo4(this, fy2Var);
                obj2 = eo4Var.b;
                i2 = eo4Var.c;
                if (i2 != 0) {
                }
                if (!((Boolean) obj2).booleanValue()) {
                }
                if (z) {
                }
        }
    }

    public zn4(d93 d93Var, qn4 qn4Var) {
        this.c = d93Var;
        this.b = qn4Var;
    }
}
