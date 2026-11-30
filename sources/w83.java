// default package

import java.io.Serializable;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class w83 extends vjb implements ws4 {
    public final /* synthetic */ byte a = 1;
    public byte b;
    public final /* synthetic */ a93 c;
    public Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w83(ec9 ec9Var, a93 a93Var, cc9 cc9Var, kx2 kx2Var) {
        super(1, kx2Var);
        this.e = ec9Var;
        this.c = a93Var;
        this.f = cc9Var;
    }

    @Override // qf0
    public final kx2 create(kx2 kx2Var) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        a93 a93Var = this.c;
        switch (b) {
            case 0:
                return new w83((ec9) obj2, a93Var, (cc9) obj, kx2Var);
            default:
                return new w83(a93Var, (xx2) obj2, (kt4) obj, kx2Var);
        }
    }

    @Override // ws4
    public final Object invoke(Object obj) {
        byte b = this.a;
        edc edcVar = edc.a;
        kx2 kx2Var = (kx2) obj;
        switch (b) {
        }
        return ((w83) create(kx2Var)).invokeSuspend(edcVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005f  */
    @Override // qf0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        ec9 ec9Var;
        cc9 cc9Var;
        w63 w63Var;
        Object obj2;
        byte b = this.a;
        Object obj3 = this.f;
        Object obj4 = this.e;
        gy2 gy2Var = gy2.a;
        a93 a93Var = this.c;
        switch (b) {
            case 0:
                cc9 cc9Var2 = (cc9) obj3;
                ec9 ec9Var2 = (ec9) obj4;
                byte b2 = this.b;
                try {
                } catch (ky2 unused) {
                    Object obj5 = ec9Var2.a;
                    this.d = cc9Var2;
                    this.b = (byte) 3;
                    obj = a93Var.i(obj5, true, this);
                    if (obj == gy2Var) {
                        return gy2Var;
                    }
                }
                if (b2 == 0) {
                    e2f.b(obj);
                    this.d = ec9Var2;
                    this.b = (byte) 1;
                    obj = ((ge4) a93Var.j.getValue()).a(new j83(3, (kx2) null), this);
                    if (obj == gy2Var) {
                        return gy2Var;
                    }
                    ec9Var = ec9Var2;
                } else {
                    if (b2 != 1) {
                        if (b2 == 2) {
                            cc9Var = (cc9) ((Serializable) this.d);
                            e2f.b(obj);
                            cc9Var.a = ((Number) obj).intValue();
                            return edc.a;
                        }
                        if (b2 != 3) {
                            llb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        cc9Var2 = (cc9) ((Serializable) this.d);
                        e2f.b(obj);
                        cc9Var2.a = ((Number) obj).intValue();
                        return edc.a;
                    }
                    ec9Var = (ec9) ((Serializable) this.d);
                    e2f.b(obj);
                }
                ec9Var.a = obj;
                qt5 c = a93Var.c();
                this.d = cc9Var2;
                this.b = (byte) 2;
                obj = c.b(this);
                if (obj == gy2Var) {
                    return gy2Var;
                }
                cc9Var = cc9Var2;
                cc9Var.a = ((Number) obj).intValue();
                return edc.a;
            default:
                byte b3 = this.b;
                if (b3 == 0) {
                    e2f.b(obj);
                    this.b = (byte) 1;
                    obj = a93Var.h(true, this);
                    if (obj == gy2Var) {
                        return gy2Var;
                    }
                } else {
                    if (b3 != 1) {
                        if (b3 != 2) {
                            if (b3 != 3) {
                                llb.g("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            Object obj6 = this.d;
                            e2f.b(obj);
                            return obj6;
                        }
                        w63Var = (w63) this.d;
                        e2f.b(obj);
                        obj2 = w63Var.b;
                        if ((obj2 == null ? obj2.hashCode() : 0) == w63Var.c) {
                            llb.g("Data in DataStore was mutated but DataStore is only compatible with Immutable types.");
                            return null;
                        }
                        if (!xt5.a(w63Var.b, obj)) {
                            this.d = obj;
                            this.b = (byte) 3;
                            if (a93Var.i(obj, true, this) == gy2Var) {
                                return gy2Var;
                            }
                        }
                        return obj;
                    }
                    e2f.b(obj);
                }
                w63Var = (w63) obj;
                ki1 ki1Var = new ki1((kt4) obj3, w63Var, null, (byte) 4);
                this.d = w63Var;
                this.b = (byte) 2;
                obj = czd.c((xx2) obj4, ki1Var, this);
                if (obj == gy2Var) {
                    return gy2Var;
                }
                obj2 = w63Var.b;
                if ((obj2 == null ? obj2.hashCode() : 0) == w63Var.c) {
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w83(a93 a93Var, xx2 xx2Var, kt4 kt4Var, kx2 kx2Var) {
        super(1, kx2Var);
        this.c = a93Var;
        this.e = xx2Var;
        this.f = kt4Var;
    }
}
