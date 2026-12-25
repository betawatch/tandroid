// default package

import java.io.Serializable;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class vc3 extends bzb implements a15 {
    public Object a;
    public Serializable b;
    public Object c;
    public Object d;
    public Iterator e;
    public int f;
    public byte h;
    public final /* synthetic */ rd3 n;
    public final /* synthetic */ qqa r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vc3(rd3 rd3Var, qqa qqaVar, v13 v13Var) {
        super(1, v13Var);
        this.n = rd3Var;
        this.r = qqaVar;
    }

    @Override // ki0
    public final v13 create(v13 v13Var) {
        return new vc3(this.n, this.r, v13Var);
    }

    @Override // a15
    public final Object invoke(Object obj) {
        return ((vc3) create((v13) obj)).invokeSuspend(etc.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00d8  */
    @Override // ki0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        gx7 ix7Var;
        cp9 cp9Var;
        fp9 fp9Var;
        fp9 fp9Var2;
        Iterator it;
        gx7 gx7Var;
        cp9 cp9Var2;
        fp9 fp9Var3;
        uc3 uc3Var;
        ix7 ix7Var2;
        fp9 fp9Var4;
        cp9 cp9Var3;
        Object obj2;
        int hashCode;
        Object b;
        Object obj3;
        byte b2 = this.h;
        qqa qqaVar = this.r;
        rd3 rd3Var = this.n;
        r23 r23Var = r23.a;
        if (b2 == 0) {
            blf.b(obj);
            ix7Var = new ix7();
            cp9Var = new cp9();
            fp9Var = new fp9();
            this.a = ix7Var;
            this.b = cp9Var;
            this.c = fp9Var;
            this.d = fp9Var;
            this.h = (byte) 1;
            obj = rd3Var.h(true, this);
            if (obj != r23Var) {
                fp9Var2 = fp9Var;
            }
            return r23Var;
        }
        if (b2 != 1) {
            if (b2 != 2) {
                if (b2 != 3) {
                    if (b2 != 4) {
                        qac.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hashCode = this.f;
                    obj3 = this.a;
                    blf.b(obj);
                    return new nb3(hashCode, ((Number) obj).intValue(), obj3);
                }
                Object obj4 = (gx7) this.c;
                fp9Var4 = (fp9) this.b;
                cp9Var3 = (cp9) this.a;
                blf.b(obj);
                obj2 = obj4;
                try {
                    cp9Var3.a = true;
                    ((ix7) obj2).f(null);
                    Object obj5 = fp9Var4.a;
                    hashCode = obj5 == null ? obj5.hashCode() : 0;
                    g46 c = rd3Var.c();
                    this.a = obj5;
                    this.b = null;
                    this.c = null;
                    this.f = hashCode;
                    this.h = (byte) 4;
                    b = c.b(this);
                    if (b != r23Var) {
                        obj = b;
                        obj3 = obj5;
                        return new nb3(hashCode, ((Number) obj).intValue(), obj3);
                    }
                    return r23Var;
                } catch (Throwable th) {
                    ((ix7) obj2).f(null);
                    throw th;
                }
            }
            it = this.e;
            uc3Var = (uc3) this.d;
            fp9Var3 = (fp9) this.c;
            cp9Var2 = (cp9) this.b;
            gx7Var = (gx7) this.a;
            blf.b(obj);
            while (it.hasNext()) {
                o15 o15Var = (o15) it.next();
                this.a = gx7Var;
                this.b = cp9Var2;
                this.c = fp9Var3;
                this.d = uc3Var;
                this.e = it;
                this.h = (byte) 2;
                if (o15Var.invoke(uc3Var, this) == r23Var) {
                    break;
                }
            }
            fp9Var2 = fp9Var3;
            cp9Var = cp9Var2;
            ix7Var = gx7Var;
            qqaVar.d = null;
            this.a = cp9Var;
            this.b = fp9Var2;
            this.c = ix7Var;
            this.d = null;
            this.e = null;
            this.h = (byte) 3;
            ix7Var2 = (ix7) ix7Var;
            if (ix7Var2.d(this) != r23Var) {
                fp9Var4 = fp9Var2;
                cp9Var3 = cp9Var;
                obj2 = ix7Var2;
                cp9Var3.a = true;
                ((ix7) obj2).f(null);
                Object obj52 = fp9Var4.a;
                if (obj52 == null) {
                }
                g46 c2 = rd3Var.c();
                this.a = obj52;
                this.b = null;
                this.c = null;
                this.f = hashCode;
                this.h = (byte) 4;
                b = c2.b(this);
                if (b != r23Var) {
                }
            }
            return r23Var;
        }
        fp9Var = (fp9) this.d;
        fp9Var2 = (fp9) this.c;
        cp9Var = (cp9) this.b;
        ix7Var = (gx7) this.a;
        blf.b(obj);
        fp9Var.a = ((nb3) obj).b;
        uc3 uc3Var2 = new uc3(ix7Var, cp9Var, fp9Var2, rd3Var);
        List list = (List) qqaVar.d;
        if (list != null) {
            it = list.iterator();
            gx7Var = ix7Var;
            cp9Var2 = cp9Var;
            fp9Var3 = fp9Var2;
            uc3Var = uc3Var2;
            while (it.hasNext()) {
            }
            fp9Var2 = fp9Var3;
            cp9Var = cp9Var2;
            ix7Var = gx7Var;
        }
        qqaVar.d = null;
        this.a = cp9Var;
        this.b = fp9Var2;
        this.c = ix7Var;
        this.d = null;
        this.e = null;
        this.h = (byte) 3;
        ix7Var2 = (ix7) ix7Var;
        if (ix7Var2.d(this) != r23Var) {
        }
        return r23Var;
    }
}
