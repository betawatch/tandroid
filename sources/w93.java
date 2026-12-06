// default package

import java.io.Serializable;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class w93 extends pnb implements av4 {
    public Object a;
    public Serializable b;
    public Object c;
    public Object d;
    public Iterator e;
    public int f;
    public byte h;
    public final /* synthetic */ sa3 n;
    public final /* synthetic */ zfa r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w93(sa3 sa3Var, zfa zfaVar, bz2 bz2Var) {
        super(1, bz2Var);
        this.n = sa3Var;
        this.r = zfaVar;
    }

    @Override // tg0
    public final bz2 create(bz2 bz2Var) {
        return new w93(this.n, this.r, bz2Var);
    }

    @Override // av4
    public final Object invoke(Object obj) {
        return ((w93) create((bz2) obj)).invokeSuspend(chc.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00d8  */
    @Override // tg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        oo7 qo7Var;
        lf9 lf9Var;
        of9 of9Var;
        of9 of9Var2;
        Iterator it;
        oo7 oo7Var;
        lf9 lf9Var2;
        of9 of9Var3;
        v93 v93Var;
        qo7 qo7Var2;
        of9 of9Var4;
        lf9 lf9Var3;
        Object obj2;
        int hashCode;
        Object b;
        Object obj3;
        byte b2 = this.h;
        zfa zfaVar = this.r;
        sa3 sa3Var = this.n;
        xz2 xz2Var = xz2.a;
        if (b2 == 0) {
            i6f.b(obj);
            qo7Var = new qo7();
            lf9Var = new lf9();
            of9Var = new of9();
            this.a = qo7Var;
            this.b = lf9Var;
            this.c = of9Var;
            this.d = of9Var;
            this.h = (byte) 1;
            obj = sa3Var.h(true, this);
            if (obj != xz2Var) {
                of9Var2 = of9Var;
            }
            return xz2Var;
        }
        if (b2 != 1) {
            if (b2 != 2) {
                if (b2 != 3) {
                    if (b2 != 4) {
                        fpb.c("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hashCode = this.f;
                    obj3 = this.a;
                    i6f.b(obj);
                    return new o83(hashCode, ((Number) obj).intValue(), obj3);
                }
                Object obj4 = (oo7) this.c;
                of9Var4 = (of9) this.b;
                lf9Var3 = (lf9) this.a;
                i6f.b(obj);
                obj2 = obj4;
                try {
                    lf9Var3.a = true;
                    ((qo7) obj2).f(null);
                    Object obj5 = of9Var4.a;
                    hashCode = obj5 == null ? obj5.hashCode() : 0;
                    wv5 c = sa3Var.c();
                    this.a = obj5;
                    this.b = null;
                    this.c = null;
                    this.f = hashCode;
                    this.h = (byte) 4;
                    b = c.b(this);
                    if (b != xz2Var) {
                        obj = b;
                        obj3 = obj5;
                        return new o83(hashCode, ((Number) obj).intValue(), obj3);
                    }
                    return xz2Var;
                } catch (Throwable th) {
                    ((qo7) obj2).f(null);
                    throw th;
                }
            }
            it = this.e;
            v93Var = (v93) this.d;
            of9Var3 = (of9) this.c;
            lf9Var2 = (lf9) this.b;
            oo7Var = (oo7) this.a;
            i6f.b(obj);
            while (it.hasNext()) {
                ov4 ov4Var = (ov4) it.next();
                this.a = oo7Var;
                this.b = lf9Var2;
                this.c = of9Var3;
                this.d = v93Var;
                this.e = it;
                this.h = (byte) 2;
                if (ov4Var.invoke(v93Var, this) == xz2Var) {
                    break;
                }
            }
            of9Var2 = of9Var3;
            lf9Var = lf9Var2;
            qo7Var = oo7Var;
            zfaVar.c = null;
            this.a = lf9Var;
            this.b = of9Var2;
            this.c = qo7Var;
            this.d = null;
            this.e = null;
            this.h = (byte) 3;
            qo7Var2 = (qo7) qo7Var;
            if (qo7Var2.d(this) != xz2Var) {
                of9Var4 = of9Var2;
                lf9Var3 = lf9Var;
                obj2 = qo7Var2;
                lf9Var3.a = true;
                ((qo7) obj2).f(null);
                Object obj52 = of9Var4.a;
                if (obj52 == null) {
                }
                wv5 c2 = sa3Var.c();
                this.a = obj52;
                this.b = null;
                this.c = null;
                this.f = hashCode;
                this.h = (byte) 4;
                b = c2.b(this);
                if (b != xz2Var) {
                }
            }
            return xz2Var;
        }
        of9Var = (of9) this.d;
        of9Var2 = (of9) this.c;
        lf9Var = (lf9) this.b;
        qo7Var = (oo7) this.a;
        i6f.b(obj);
        of9Var.a = ((o83) obj).b;
        v93 v93Var2 = new v93(qo7Var, lf9Var, of9Var2, sa3Var);
        List list = (List) zfaVar.c;
        if (list != null) {
            it = list.iterator();
            oo7Var = qo7Var;
            lf9Var2 = lf9Var;
            of9Var3 = of9Var2;
            v93Var = v93Var2;
            while (it.hasNext()) {
            }
            of9Var2 = of9Var3;
            lf9Var = lf9Var2;
            qo7Var = oo7Var;
        }
        zfaVar.c = null;
        this.a = lf9Var;
        this.b = of9Var2;
        this.c = qo7Var;
        this.d = null;
        this.e = null;
        this.h = (byte) 3;
        qo7Var2 = (qo7) qo7Var;
        if (qo7Var2.d(this) != xz2Var) {
        }
        return xz2Var;
    }
}
