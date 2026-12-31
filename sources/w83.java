// default package

import java.io.Serializable;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class w83 extends ajb implements hu4 {
    public final /* synthetic */ byte a = 1;
    public byte b;
    public final /* synthetic */ a93 c;
    public Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w83(cd9 cd9Var, a93 a93Var, ad9 ad9Var, hx2 hx2Var) {
        super(1, hx2Var);
        this.e = cd9Var;
        this.c = a93Var;
        this.f = ad9Var;
    }

    @Override // ih0
    public final hx2 create(hx2 hx2Var) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        a93 a93Var = this.c;
        switch (b) {
            case 0:
                return new w83((cd9) obj2, a93Var, (ad9) obj, hx2Var);
            default:
                return new w83(a93Var, (ux2) obj2, (vu4) obj, hx2Var);
        }
    }

    @Override // hu4
    public final Object invoke(Object obj) {
        byte b = this.a;
        fgf fgfVar = fgf.a;
        hx2 hx2Var = (hx2) obj;
        switch (b) {
        }
        return ((w83) create(hx2Var)).invokeSuspend(fgfVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005f  */
    @Override // ih0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        cd9 cd9Var;
        ad9 ad9Var;
        w63 w63Var;
        Object obj2;
        byte b = this.a;
        Object obj3 = this.f;
        Object obj4 = this.e;
        dy2 dy2Var = dy2.a;
        a93 a93Var = this.c;
        switch (b) {
            case 0:
                ad9 ad9Var2 = (ad9) obj3;
                cd9 cd9Var2 = (cd9) obj4;
                byte b2 = this.b;
                try {
                } catch (hy2 unused) {
                    Object obj5 = cd9Var2.a;
                    this.d = ad9Var2;
                    this.b = (byte) 3;
                    obj = a93Var.i(obj5, true, this);
                    if (obj == dy2Var) {
                        return dy2Var;
                    }
                }
                if (b2 == 0) {
                    x7i.b(obj);
                    this.d = cd9Var2;
                    this.b = (byte) 1;
                    obj = ((vf4) a93Var.j.getValue()).a(new j83(3, (hx2) null), this);
                    if (obj == dy2Var) {
                        return dy2Var;
                    }
                    cd9Var = cd9Var2;
                } else {
                    if (b2 != 1) {
                        if (b2 == 2) {
                            ad9Var = (ad9) ((Serializable) this.d);
                            x7i.b(obj);
                            ad9Var.a = ((Number) obj).intValue();
                            return fgf.a;
                        }
                        if (b2 != 3) {
                            une.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ad9Var2 = (ad9) ((Serializable) this.d);
                        x7i.b(obj);
                        ad9Var2.a = ((Number) obj).intValue();
                        return fgf.a;
                    }
                    cd9Var = (cd9) ((Serializable) this.d);
                    x7i.b(obj);
                }
                cd9Var.a = obj;
                ev5 c = a93Var.c();
                this.d = ad9Var2;
                this.b = (byte) 2;
                obj = c.b(this);
                if (obj == dy2Var) {
                    return dy2Var;
                }
                ad9Var = ad9Var2;
                ad9Var.a = ((Number) obj).intValue();
                return fgf.a;
            default:
                byte b3 = this.b;
                if (b3 == 0) {
                    x7i.b(obj);
                    this.b = (byte) 1;
                    obj = a93Var.h(true, this);
                    if (obj == dy2Var) {
                        return dy2Var;
                    }
                } else {
                    if (b3 != 1) {
                        if (b3 != 2) {
                            if (b3 != 3) {
                                une.b("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            Object obj6 = this.d;
                            x7i.b(obj);
                            return obj6;
                        }
                        w63Var = (w63) this.d;
                        x7i.b(obj);
                        obj2 = w63Var.b;
                        if ((obj2 == null ? obj2.hashCode() : 0) == w63Var.c) {
                            une.b("Data in DataStore was mutated but DataStore is only compatible with Immutable types.");
                            return null;
                        }
                        if (!lv5.a(w63Var.b, obj)) {
                            this.d = obj;
                            this.b = (byte) 3;
                            if (a93Var.i(obj, true, this) == dy2Var) {
                                return dy2Var;
                            }
                        }
                        return obj;
                    }
                    x7i.b(obj);
                }
                w63Var = (w63) obj;
                gj1 gj1Var = new gj1((vu4) obj3, w63Var, null, (byte) 4);
                this.d = w63Var;
                this.b = (byte) 2;
                obj = w4h.c((ux2) obj4, gj1Var, this);
                if (obj == dy2Var) {
                    return dy2Var;
                }
                obj2 = w63Var.b;
                if ((obj2 == null ? obj2.hashCode() : 0) == w63Var.c) {
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w83(a93 a93Var, ux2 ux2Var, vu4 vu4Var, hx2 hx2Var) {
        super(1, hx2Var);
        this.c = a93Var;
        this.e = ux2Var;
        this.f = vu4Var;
    }
}
