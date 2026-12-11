// default package

import java.io.Serializable;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class z93 extends hob implements dv4 {
    public Object a;
    public Serializable b;
    public Object c;
    public Object d;
    public Iterator e;
    public int f;
    public byte h;
    public final /* synthetic */ va3 n;
    public final /* synthetic */ mga r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z93(va3 va3Var, mga mgaVar, dz2 dz2Var) {
        super(1, dz2Var);
        this.n = va3Var;
        this.r = mgaVar;
    }

    @Override // yg0
    public final dz2 create(dz2 dz2Var) {
        return new z93(this.n, this.r, dz2Var);
    }

    @Override // dv4
    public final Object invoke(Object obj) {
        return ((z93) create((dz2) obj)).invokeSuspend(mhc.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00d8  */
    @Override // yg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        ip7 kp7Var;
        gg9 gg9Var;
        jg9 jg9Var;
        jg9 jg9Var2;
        Iterator it;
        ip7 ip7Var;
        gg9 gg9Var2;
        jg9 jg9Var3;
        y93 y93Var;
        kp7 kp7Var2;
        jg9 jg9Var4;
        gg9 gg9Var3;
        Object obj2;
        int hashCode;
        Object b;
        Object obj3;
        byte b2 = this.h;
        mga mgaVar = this.r;
        va3 va3Var = this.n;
        zz2 zz2Var = zz2.a;
        if (b2 == 0) {
            w6f.b(obj);
            kp7Var = new kp7();
            gg9Var = new gg9();
            jg9Var = new jg9();
            this.a = kp7Var;
            this.b = gg9Var;
            this.c = jg9Var;
            this.d = jg9Var;
            this.h = (byte) 1;
            obj = va3Var.h(true, this);
            if (obj != zz2Var) {
                jg9Var2 = jg9Var;
            }
            return zz2Var;
        }
        if (b2 != 1) {
            if (b2 != 2) {
                if (b2 != 3) {
                    if (b2 != 4) {
                        xpb.d("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hashCode = this.f;
                    obj3 = this.a;
                    w6f.b(obj);
                    return new r83(hashCode, ((Number) obj).intValue(), obj3);
                }
                Object obj4 = (ip7) this.c;
                jg9Var4 = (jg9) this.b;
                gg9Var3 = (gg9) this.a;
                w6f.b(obj);
                obj2 = obj4;
                try {
                    gg9Var3.a = true;
                    ((kp7) obj2).f(null);
                    Object obj5 = jg9Var4.a;
                    hashCode = obj5 == null ? obj5.hashCode() : 0;
                    yw5 c = va3Var.c();
                    this.a = obj5;
                    this.b = null;
                    this.c = null;
                    this.f = hashCode;
                    this.h = (byte) 4;
                    b = c.b(this);
                    if (b != zz2Var) {
                        obj = b;
                        obj3 = obj5;
                        return new r83(hashCode, ((Number) obj).intValue(), obj3);
                    }
                    return zz2Var;
                } catch (Throwable th) {
                    ((kp7) obj2).f(null);
                    throw th;
                }
            }
            it = this.e;
            y93Var = (y93) this.d;
            jg9Var3 = (jg9) this.c;
            gg9Var2 = (gg9) this.b;
            ip7Var = (ip7) this.a;
            w6f.b(obj);
            while (it.hasNext()) {
                rv4 rv4Var = (rv4) it.next();
                this.a = ip7Var;
                this.b = gg9Var2;
                this.c = jg9Var3;
                this.d = y93Var;
                this.e = it;
                this.h = (byte) 2;
                if (rv4Var.invoke(y93Var, this) == zz2Var) {
                    break;
                }
            }
            jg9Var2 = jg9Var3;
            gg9Var = gg9Var2;
            kp7Var = ip7Var;
            mgaVar.d = null;
            this.a = gg9Var;
            this.b = jg9Var2;
            this.c = kp7Var;
            this.d = null;
            this.e = null;
            this.h = (byte) 3;
            kp7Var2 = (kp7) kp7Var;
            if (kp7Var2.d(this) != zz2Var) {
                jg9Var4 = jg9Var2;
                gg9Var3 = gg9Var;
                obj2 = kp7Var2;
                gg9Var3.a = true;
                ((kp7) obj2).f(null);
                Object obj52 = jg9Var4.a;
                if (obj52 == null) {
                }
                yw5 c2 = va3Var.c();
                this.a = obj52;
                this.b = null;
                this.c = null;
                this.f = hashCode;
                this.h = (byte) 4;
                b = c2.b(this);
                if (b != zz2Var) {
                }
            }
            return zz2Var;
        }
        jg9Var = (jg9) this.d;
        jg9Var2 = (jg9) this.c;
        gg9Var = (gg9) this.b;
        kp7Var = (ip7) this.a;
        w6f.b(obj);
        jg9Var.a = ((r83) obj).b;
        y93 y93Var2 = new y93(kp7Var, gg9Var, jg9Var2, va3Var);
        List list = (List) mgaVar.d;
        if (list != null) {
            it = list.iterator();
            ip7Var = kp7Var;
            gg9Var2 = gg9Var;
            jg9Var3 = jg9Var2;
            y93Var = y93Var2;
            while (it.hasNext()) {
            }
            jg9Var2 = jg9Var3;
            gg9Var = gg9Var2;
            kp7Var = ip7Var;
        }
        mgaVar.d = null;
        this.a = gg9Var;
        this.b = jg9Var2;
        this.c = kp7Var;
        this.d = null;
        this.e = null;
        this.h = (byte) 3;
        kp7Var2 = (kp7) kp7Var;
        if (kp7Var2.d(this) != zz2Var) {
        }
        return zz2Var;
    }
}
