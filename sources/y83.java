// default package

import java.io.Serializable;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class y83 extends alb implements tt4 {
    public Object a;
    public Serializable b;
    public Object c;
    public Object d;
    public Iterator e;
    public int f;
    public byte h;
    public final /* synthetic */ u93 n;
    public final /* synthetic */ rda r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y83(u93 u93Var, rda rdaVar, dy2 dy2Var) {
        super(1, dy2Var);
        this.n = u93Var;
        this.r = rdaVar;
    }

    @Override // ag0
    public final dy2 create(dy2 dy2Var) {
        return new y83(this.n, this.r, dy2Var);
    }

    @Override // tt4
    public final Object invoke(Object obj) {
        return ((y83) create((dy2) obj)).invokeSuspend(jec.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00d8  */
    @Override // ag0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        hn7 jn7Var;
        fd9 fd9Var;
        id9 id9Var;
        id9 id9Var2;
        Iterator it;
        hn7 hn7Var;
        fd9 fd9Var2;
        id9 id9Var3;
        x83 x83Var;
        jn7 jn7Var2;
        id9 id9Var4;
        fd9 fd9Var3;
        Object obj2;
        int hashCode;
        Object b;
        Object obj3;
        byte b2 = this.h;
        rda rdaVar = this.r;
        u93 u93Var = this.n;
        zy2 zy2Var = zy2.a;
        if (b2 == 0) {
            l3f.b(obj);
            jn7Var = new jn7();
            fd9Var = new fd9();
            id9Var = new id9();
            this.a = jn7Var;
            this.b = fd9Var;
            this.c = id9Var;
            this.d = id9Var;
            this.h = (byte) 1;
            obj = u93Var.h(true, this);
            if (obj != zy2Var) {
                id9Var2 = id9Var;
            }
            return zy2Var;
        }
        if (b2 != 1) {
            if (b2 != 2) {
                if (b2 != 3) {
                    if (b2 != 4) {
                        qmb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hashCode = this.f;
                    obj3 = this.a;
                    l3f.b(obj);
                    return new q73(hashCode, ((Number) obj).intValue(), obj3);
                }
                Object obj4 = (hn7) this.c;
                id9Var4 = (id9) this.b;
                fd9Var3 = (fd9) this.a;
                l3f.b(obj);
                obj2 = obj4;
                try {
                    fd9Var3.a = true;
                    ((jn7) obj2).f(null);
                    Object obj5 = id9Var4.a;
                    hashCode = obj5 == null ? obj5.hashCode() : 0;
                    ou5 c = u93Var.c();
                    this.a = obj5;
                    this.b = null;
                    this.c = null;
                    this.f = hashCode;
                    this.h = (byte) 4;
                    b = c.b(this);
                    if (b != zy2Var) {
                        obj = b;
                        obj3 = obj5;
                        return new q73(hashCode, ((Number) obj).intValue(), obj3);
                    }
                    return zy2Var;
                } catch (Throwable th) {
                    ((jn7) obj2).f(null);
                    throw th;
                }
            }
            it = this.e;
            x83Var = (x83) this.d;
            id9Var3 = (id9) this.c;
            fd9Var2 = (fd9) this.b;
            hn7Var = (hn7) this.a;
            l3f.b(obj);
            while (it.hasNext()) {
                hu4 hu4Var = (hu4) it.next();
                this.a = hn7Var;
                this.b = fd9Var2;
                this.c = id9Var3;
                this.d = x83Var;
                this.e = it;
                this.h = (byte) 2;
                if (hu4Var.invoke(x83Var, this) == zy2Var) {
                    break;
                }
            }
            id9Var2 = id9Var3;
            fd9Var = fd9Var2;
            jn7Var = hn7Var;
            rdaVar.c = null;
            this.a = fd9Var;
            this.b = id9Var2;
            this.c = jn7Var;
            this.d = null;
            this.e = null;
            this.h = (byte) 3;
            jn7Var2 = (jn7) jn7Var;
            if (jn7Var2.d(this) != zy2Var) {
                id9Var4 = id9Var2;
                fd9Var3 = fd9Var;
                obj2 = jn7Var2;
                fd9Var3.a = true;
                ((jn7) obj2).f(null);
                Object obj52 = id9Var4.a;
                if (obj52 == null) {
                }
                ou5 c2 = u93Var.c();
                this.a = obj52;
                this.b = null;
                this.c = null;
                this.f = hashCode;
                this.h = (byte) 4;
                b = c2.b(this);
                if (b != zy2Var) {
                }
            }
            return zy2Var;
        }
        id9Var = (id9) this.d;
        id9Var2 = (id9) this.c;
        fd9Var = (fd9) this.b;
        jn7Var = (hn7) this.a;
        l3f.b(obj);
        id9Var.a = ((q73) obj).b;
        x83 x83Var2 = new x83(jn7Var, fd9Var, id9Var2, u93Var);
        List list = (List) rdaVar.c;
        if (list != null) {
            it = list.iterator();
            hn7Var = jn7Var;
            fd9Var2 = fd9Var;
            id9Var3 = id9Var2;
            x83Var = x83Var2;
            while (it.hasNext()) {
            }
            id9Var2 = id9Var3;
            fd9Var = fd9Var2;
            jn7Var = hn7Var;
        }
        rdaVar.c = null;
        this.a = fd9Var;
        this.b = id9Var2;
        this.c = jn7Var;
        this.d = null;
        this.e = null;
        this.h = (byte) 3;
        jn7Var2 = (jn7) jn7Var;
        if (jn7Var2.d(this) != zy2Var) {
        }
        return zy2Var;
    }
}
