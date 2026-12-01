// default package

import java.io.Serializable;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class wo4 implements no4 {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ no4 b;
    public final /* synthetic */ Serializable c;

    public wo4(no4 no4Var, id9 id9Var) {
        this.b = no4Var;
        this.c = id9Var;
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
    @Override // no4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Object obj, dy2 dy2Var) {
        vo4 vo4Var;
        int i;
        bp4 bp4Var;
        Object obj2;
        int i2;
        ?? r9;
        wo4 wo4Var;
        byte b = this.a;
        Object obj3 = jec.a;
        Object obj4 = zy2.a;
        boolean z = true;
        switch (b) {
            case 0:
                try {
                    if (dy2Var instanceof vo4) {
                        vo4Var = (vo4) dy2Var;
                        int i3 = vo4Var.d;
                        if ((i3 & TLObject.FLAG_31) != 0) {
                            vo4Var.d = i3 - TLObject.FLAG_31;
                            Object obj5 = vo4Var.b;
                            i = vo4Var.d;
                            if (i != 0) {
                                l3f.b(obj5);
                                no4 no4Var = this.b;
                                vo4Var.a = this;
                                vo4Var.d = 1;
                                Object c = no4Var.c(obj, vo4Var);
                                this = c;
                                if (c == obj4) {
                                    obj3 = obj4;
                                    this = c;
                                }
                            } else {
                                if (i != 1) {
                                    qmb.g("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                wo4 wo4Var2 = vo4Var.a;
                                l3f.b(obj5);
                                this = wo4Var2;
                            }
                            return obj3;
                        }
                    }
                    if (i != 0) {
                    }
                    return obj3;
                } catch (Throwable th) {
                    ((id9) this.c).a = th;
                    throw th;
                }
                vo4Var = new vo4(this, dy2Var);
                Object obj52 = vo4Var.b;
                i = vo4Var.d;
            default:
                if (dy2Var instanceof bp4) {
                    bp4Var = (bp4) dy2Var;
                    int i4 = bp4Var.c;
                    if ((i4 & TLObject.FLAG_31) != 0) {
                        bp4Var.c = i4 - TLObject.FLAG_31;
                        obj2 = bp4Var.b;
                        i2 = bp4Var.c;
                        if (i2 != 0) {
                            l3f.b(obj2);
                            b93 b93Var = (b93) this.c;
                            bp4Var.a = this;
                            bp4Var.e = obj;
                            bp4Var.c = 1;
                            obj2 = b93Var.invoke(obj, bp4Var);
                            this = this;
                            break;
                        } else {
                            if (i2 != 1) {
                                if (i2 != 2) {
                                    qmb.g("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                wo4 wo4Var3 = bp4Var.a;
                                l3f.b(obj2);
                                wo4Var = wo4Var3;
                                if (z) {
                                    return obj3;
                                }
                                throw new j1(wo4Var);
                            }
                            obj = bp4Var.e;
                            wo4 wo4Var4 = bp4Var.a;
                            l3f.b(obj2);
                            r9 = wo4Var4;
                        }
                        if (!((Boolean) obj2).booleanValue()) {
                            no4 no4Var2 = r9.b;
                            bp4Var.a = r9;
                            bp4Var.e = null;
                            bp4Var.c = 2;
                            wo4Var = r9;
                            break;
                        } else {
                            z = false;
                            wo4Var = r9;
                        }
                        if (z) {
                        }
                    }
                }
                bp4Var = new bp4(this, dy2Var);
                obj2 = bp4Var.b;
                i2 = bp4Var.c;
                if (i2 != 0) {
                }
                if (!((Boolean) obj2).booleanValue()) {
                }
                if (z) {
                }
        }
    }

    public wo4(b93 b93Var, no4 no4Var) {
        this.c = b93Var;
        this.b = no4Var;
    }
}
