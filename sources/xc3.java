// default package

import java.io.Serializable;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class xc3 extends i0c implements c15 {
    public Object a;
    public Serializable b;
    public Object c;
    public Object d;
    public Iterator e;
    public int f;
    public byte h;
    public final /* synthetic */ td3 n;
    public final /* synthetic */ qra r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xc3(td3 td3Var, qra qraVar, x13 x13Var) {
        super(1, x13Var);
        this.n = td3Var;
        this.r = qraVar;
    }

    @Override // ki0
    public final x13 create(x13 x13Var) {
        return new xc3(this.n, this.r, x13Var);
    }

    @Override // c15
    public final Object invoke(Object obj) {
        return ((xc3) create((x13) obj)).invokeSuspend(nuc.a);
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
        ux7 wx7Var;
        cq9 cq9Var;
        fq9 fq9Var;
        fq9 fq9Var2;
        Iterator it;
        ux7 ux7Var;
        cq9 cq9Var2;
        fq9 fq9Var3;
        wc3 wc3Var;
        wx7 wx7Var2;
        fq9 fq9Var4;
        cq9 cq9Var3;
        Object obj2;
        int hashCode;
        Object b;
        Object obj3;
        byte b2 = this.h;
        qra qraVar = this.r;
        td3 td3Var = this.n;
        t23 t23Var = t23.a;
        if (b2 == 0) {
            jmf.b(obj);
            wx7Var = new wx7();
            cq9Var = new cq9();
            fq9Var = new fq9();
            this.a = wx7Var;
            this.b = cq9Var;
            this.c = fq9Var;
            this.d = fq9Var;
            this.h = (byte) 1;
            obj = td3Var.h(true, this);
            if (obj != t23Var) {
                fq9Var2 = fq9Var;
            }
            return t23Var;
        }
        if (b2 != 1) {
            if (b2 != 2) {
                if (b2 != 3) {
                    if (b2 != 4) {
                        w5c.h("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hashCode = this.f;
                    obj3 = this.a;
                    jmf.b(obj);
                    return new pb3(hashCode, ((Number) obj).intValue(), obj3);
                }
                Object obj4 = (ux7) this.c;
                fq9Var4 = (fq9) this.b;
                cq9Var3 = (cq9) this.a;
                jmf.b(obj);
                obj2 = obj4;
                try {
                    cq9Var3.a = true;
                    ((wx7) obj2).f(null);
                    Object obj5 = fq9Var4.a;
                    hashCode = obj5 == null ? obj5.hashCode() : 0;
                    j46 c = td3Var.c();
                    this.a = obj5;
                    this.b = null;
                    this.c = null;
                    this.f = hashCode;
                    this.h = (byte) 4;
                    b = c.b(this);
                    if (b != t23Var) {
                        obj = b;
                        obj3 = obj5;
                        return new pb3(hashCode, ((Number) obj).intValue(), obj3);
                    }
                    return t23Var;
                } catch (Throwable th) {
                    ((wx7) obj2).f(null);
                    throw th;
                }
            }
            it = this.e;
            wc3Var = (wc3) this.d;
            fq9Var3 = (fq9) this.c;
            cq9Var2 = (cq9) this.b;
            ux7Var = (ux7) this.a;
            jmf.b(obj);
            while (it.hasNext()) {
                q15 q15Var = (q15) it.next();
                this.a = ux7Var;
                this.b = cq9Var2;
                this.c = fq9Var3;
                this.d = wc3Var;
                this.e = it;
                this.h = (byte) 2;
                if (q15Var.invoke(wc3Var, this) == t23Var) {
                    break;
                }
            }
            fq9Var2 = fq9Var3;
            cq9Var = cq9Var2;
            wx7Var = ux7Var;
            qraVar.d = null;
            this.a = cq9Var;
            this.b = fq9Var2;
            this.c = wx7Var;
            this.d = null;
            this.e = null;
            this.h = (byte) 3;
            wx7Var2 = (wx7) wx7Var;
            if (wx7Var2.d(this) != t23Var) {
                fq9Var4 = fq9Var2;
                cq9Var3 = cq9Var;
                obj2 = wx7Var2;
                cq9Var3.a = true;
                ((wx7) obj2).f(null);
                Object obj52 = fq9Var4.a;
                if (obj52 == null) {
                }
                j46 c2 = td3Var.c();
                this.a = obj52;
                this.b = null;
                this.c = null;
                this.f = hashCode;
                this.h = (byte) 4;
                b = c2.b(this);
                if (b != t23Var) {
                }
            }
            return t23Var;
        }
        fq9Var = (fq9) this.d;
        fq9Var2 = (fq9) this.c;
        cq9Var = (cq9) this.b;
        wx7Var = (ux7) this.a;
        jmf.b(obj);
        fq9Var.a = ((pb3) obj).b;
        wc3 wc3Var2 = new wc3(wx7Var, cq9Var, fq9Var2, td3Var);
        List list = (List) qraVar.d;
        if (list != null) {
            it = list.iterator();
            ux7Var = wx7Var;
            cq9Var2 = cq9Var;
            fq9Var3 = fq9Var2;
            wc3Var = wc3Var2;
            while (it.hasNext()) {
            }
            fq9Var2 = fq9Var3;
            cq9Var = cq9Var2;
            wx7Var = ux7Var;
        }
        qraVar.d = null;
        this.a = cq9Var;
        this.b = fq9Var2;
        this.c = wx7Var;
        this.d = null;
        this.e = null;
        this.h = (byte) 3;
        wx7Var2 = (wx7) wx7Var;
        if (wx7Var2.d(this) != t23Var) {
        }
        return t23Var;
    }
}
