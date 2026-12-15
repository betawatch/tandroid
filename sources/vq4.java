// default package

import java.io.Serializable;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class vq4 implements lq4 {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ lq4 b;
    public final /* synthetic */ Serializable c;

    public vq4(lq4 lq4Var, ph9 ph9Var) {
        this.b = lq4Var;
        this.c = ph9Var;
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
    @Override // lq4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Object obj, qz2 qz2Var) {
        uq4 uq4Var;
        int i;
        zq4 zq4Var;
        Object obj2;
        int i2;
        ?? r9;
        vq4 vq4Var;
        byte b = this.a;
        Object obj3 = ojc.a;
        Object obj4 = m03.a;
        boolean z = true;
        switch (b) {
            case 0:
                try {
                    if (qz2Var instanceof uq4) {
                        uq4Var = (uq4) qz2Var;
                        int i3 = uq4Var.d;
                        if ((i3 & TLObject.FLAG_31) != 0) {
                            uq4Var.d = i3 - TLObject.FLAG_31;
                            Object obj5 = uq4Var.b;
                            i = uq4Var.d;
                            if (i != 0) {
                                c9f.b(obj5);
                                lq4 lq4Var = this.b;
                                uq4Var.a = this;
                                uq4Var.d = 1;
                                Object c = lq4Var.c(obj, uq4Var);
                                this = c;
                                if (c == obj4) {
                                    obj3 = obj4;
                                    this = c;
                                }
                            } else {
                                if (i != 1) {
                                    trb.b("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                vq4 vq4Var2 = uq4Var.a;
                                c9f.b(obj5);
                                this = vq4Var2;
                            }
                            return obj3;
                        }
                    }
                    if (i != 0) {
                    }
                    return obj3;
                } catch (Throwable th) {
                    ((ph9) this.c).a = th;
                    throw th;
                }
                uq4Var = new uq4(this, qz2Var);
                Object obj52 = uq4Var.b;
                i = uq4Var.d;
            default:
                if (qz2Var instanceof zq4) {
                    zq4Var = (zq4) qz2Var;
                    int i4 = zq4Var.c;
                    if ((i4 & TLObject.FLAG_31) != 0) {
                        zq4Var.c = i4 - TLObject.FLAG_31;
                        obj2 = zq4Var.b;
                        i2 = zq4Var.c;
                        if (i2 != 0) {
                            c9f.b(obj2);
                            qa3 qa3Var = (qa3) this.c;
                            zq4Var.a = this;
                            zq4Var.e = obj;
                            zq4Var.c = 1;
                            obj2 = qa3Var.invoke(obj, zq4Var);
                            this = this;
                            break;
                        } else {
                            if (i2 != 1) {
                                if (i2 != 2) {
                                    trb.b("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                vq4 vq4Var3 = zq4Var.a;
                                c9f.b(obj2);
                                vq4Var = vq4Var3;
                                if (z) {
                                    return obj3;
                                }
                                throw new j1(vq4Var);
                            }
                            obj = zq4Var.e;
                            vq4 vq4Var4 = zq4Var.a;
                            c9f.b(obj2);
                            r9 = vq4Var4;
                        }
                        if (!((Boolean) obj2).booleanValue()) {
                            lq4 lq4Var2 = r9.b;
                            zq4Var.a = r9;
                            zq4Var.e = null;
                            zq4Var.c = 2;
                            vq4Var = r9;
                            break;
                        } else {
                            z = false;
                            vq4Var = r9;
                        }
                        if (z) {
                        }
                    }
                }
                zq4Var = new zq4(this, qz2Var);
                obj2 = zq4Var.b;
                i2 = zq4Var.c;
                if (i2 != 0) {
                }
                if (!((Boolean) obj2).booleanValue()) {
                }
                if (z) {
                }
        }
    }

    public vq4(qa3 qa3Var, lq4 lq4Var) {
        this.c = qa3Var;
        this.b = lq4Var;
    }
}
