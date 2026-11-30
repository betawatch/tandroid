// default package

import java.io.Serializable;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class zn4 implements pn4 {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ pn4 b;
    public final /* synthetic */ Serializable c;

    public zn4(pn4 pn4Var, ec9 ec9Var) {
        this.b = pn4Var;
        this.c = ec9Var;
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
    @Override // pn4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Object obj, kx2 kx2Var) {
        yn4 yn4Var;
        int i;
        eo4 eo4Var;
        Object obj2;
        int i2;
        ?? r9;
        zn4 zn4Var;
        byte b = this.a;
        Object obj3 = edc.a;
        Object obj4 = gy2.a;
        boolean z = true;
        switch (b) {
            case 0:
                try {
                    if (kx2Var instanceof yn4) {
                        yn4Var = (yn4) kx2Var;
                        int i3 = yn4Var.d;
                        if ((i3 & TLObject.FLAG_31) != 0) {
                            yn4Var.d = i3 - TLObject.FLAG_31;
                            Object obj5 = yn4Var.b;
                            i = yn4Var.d;
                            if (i != 0) {
                                e2f.b(obj5);
                                pn4 pn4Var = this.b;
                                yn4Var.a = this;
                                yn4Var.d = 1;
                                Object c = pn4Var.c(obj, yn4Var);
                                this = c;
                                if (c == obj4) {
                                    obj3 = obj4;
                                    this = c;
                                }
                            } else {
                                if (i != 1) {
                                    llb.g("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                zn4 zn4Var2 = yn4Var.a;
                                e2f.b(obj5);
                                this = zn4Var2;
                            }
                            return obj3;
                        }
                    }
                    if (i != 0) {
                    }
                    return obj3;
                } catch (Throwable th) {
                    ((ec9) this.c).a = th;
                    throw th;
                }
                yn4Var = new yn4(this, kx2Var);
                Object obj52 = yn4Var.b;
                i = yn4Var.d;
            default:
                if (kx2Var instanceof eo4) {
                    eo4Var = (eo4) kx2Var;
                    int i4 = eo4Var.c;
                    if ((i4 & TLObject.FLAG_31) != 0) {
                        eo4Var.c = i4 - TLObject.FLAG_31;
                        obj2 = eo4Var.b;
                        i2 = eo4Var.c;
                        if (i2 != 0) {
                            e2f.b(obj2);
                            h83 h83Var = (h83) this.c;
                            eo4Var.a = this;
                            eo4Var.e = obj;
                            eo4Var.c = 1;
                            obj2 = h83Var.invoke(obj, eo4Var);
                            this = this;
                            break;
                        } else {
                            if (i2 != 1) {
                                if (i2 != 2) {
                                    llb.g("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                zn4 zn4Var3 = eo4Var.a;
                                e2f.b(obj2);
                                zn4Var = zn4Var3;
                                if (z) {
                                    return obj3;
                                }
                                throw new j1(zn4Var);
                            }
                            obj = eo4Var.e;
                            zn4 zn4Var4 = eo4Var.a;
                            e2f.b(obj2);
                            r9 = zn4Var4;
                        }
                        if (!((Boolean) obj2).booleanValue()) {
                            pn4 pn4Var2 = r9.b;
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
                eo4Var = new eo4(this, kx2Var);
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

    public zn4(h83 h83Var, pn4 pn4Var) {
        this.c = h83Var;
        this.b = pn4Var;
    }
}
