// default package

import java.io.Serializable;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class vo4 implements mo4 {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ mo4 b;
    public final /* synthetic */ Serializable c;

    public vo4(mo4 mo4Var, jd9 jd9Var) {
        this.b = mo4Var;
        this.c = jd9Var;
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
    @Override // mo4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Object obj, dy2 dy2Var) {
        uo4 uo4Var;
        int i;
        ap4 ap4Var;
        Object obj2;
        int i2;
        ?? r9;
        vo4 vo4Var;
        byte b = this.a;
        Object obj3 = lec.a;
        Object obj4 = zy2.a;
        boolean z = true;
        switch (b) {
            case 0:
                try {
                    if (dy2Var instanceof uo4) {
                        uo4Var = (uo4) dy2Var;
                        int i3 = uo4Var.d;
                        if ((i3 & TLObject.FLAG_31) != 0) {
                            uo4Var.d = i3 - TLObject.FLAG_31;
                            Object obj5 = uo4Var.b;
                            i = uo4Var.d;
                            if (i != 0) {
                                m3f.b(obj5);
                                mo4 mo4Var = this.b;
                                uo4Var.a = this;
                                uo4Var.d = 1;
                                Object c = mo4Var.c(obj, uo4Var);
                                this = c;
                                if (c == obj4) {
                                    obj3 = obj4;
                                    this = c;
                                }
                            } else {
                                if (i != 1) {
                                    rmb.g("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                vo4 vo4Var2 = uo4Var.a;
                                m3f.b(obj5);
                                this = vo4Var2;
                            }
                            return obj3;
                        }
                    }
                    if (i != 0) {
                    }
                    return obj3;
                } catch (Throwable th) {
                    ((jd9) this.c).a = th;
                    throw th;
                }
                uo4Var = new uo4(this, dy2Var);
                Object obj52 = uo4Var.b;
                i = uo4Var.d;
            default:
                if (dy2Var instanceof ap4) {
                    ap4Var = (ap4) dy2Var;
                    int i4 = ap4Var.c;
                    if ((i4 & TLObject.FLAG_31) != 0) {
                        ap4Var.c = i4 - TLObject.FLAG_31;
                        obj2 = ap4Var.b;
                        i2 = ap4Var.c;
                        if (i2 != 0) {
                            m3f.b(obj2);
                            b93 b93Var = (b93) this.c;
                            ap4Var.a = this;
                            ap4Var.e = obj;
                            ap4Var.c = 1;
                            obj2 = b93Var.invoke(obj, ap4Var);
                            this = this;
                            break;
                        } else {
                            if (i2 != 1) {
                                if (i2 != 2) {
                                    rmb.g("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                vo4 vo4Var3 = ap4Var.a;
                                m3f.b(obj2);
                                vo4Var = vo4Var3;
                                if (z) {
                                    return obj3;
                                }
                                throw new j1(vo4Var);
                            }
                            obj = ap4Var.e;
                            vo4 vo4Var4 = ap4Var.a;
                            m3f.b(obj2);
                            r9 = vo4Var4;
                        }
                        if (!((Boolean) obj2).booleanValue()) {
                            mo4 mo4Var2 = r9.b;
                            ap4Var.a = r9;
                            ap4Var.e = null;
                            ap4Var.c = 2;
                            vo4Var = r9;
                            break;
                        } else {
                            z = false;
                            vo4Var = r9;
                        }
                        if (z) {
                        }
                    }
                }
                ap4Var = new ap4(this, dy2Var);
                obj2 = ap4Var.b;
                i2 = ap4Var.c;
                if (i2 != 0) {
                }
                if (!((Boolean) obj2).booleanValue()) {
                }
                if (z) {
                }
        }
    }

    public vo4(b93 b93Var, mo4 mo4Var) {
        this.c = b93Var;
        this.b = mo4Var;
    }
}
