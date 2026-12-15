// default package

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class xwa extends zm9 implements gw4 {
    public Object b;
    public Iterator c;
    public int d;
    public int e;
    public byte f;
    public /* synthetic */ Object h;
    public final /* synthetic */ Iterator n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xwa(Iterator it, qz2 qz2Var) {
        super(2, qz2Var);
        this.n = it;
    }

    @Override // yg0
    public final qz2 create(Object obj, qz2 qz2Var) {
        xwa xwaVar = new xwa(this.n, qz2Var);
        xwaVar.h = obj;
        return xwaVar;
    }

    @Override // gw4
    public final Object invoke(Object obj, Object obj2) {
        return ((xwa) create((gha) obj, (qz2) obj2)).invokeSuspend(mjc.a);
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        byte b;
        int i;
        int i2;
        ArrayList arrayList;
        Iterator it;
        int i3;
        int i4;
        int i5;
        qv9 qv9Var;
        gha ghaVar = (gha) this.h;
        byte b2 = this.f;
        boolean z = true;
        m03 m03Var = m03.a;
        if (b2 == 0) {
            b = 1;
            a9f.b(obj);
            i = 0;
            i2 = 0;
            arrayList = new ArrayList(20);
            it = this.n;
            i3 = 20;
        } else {
            if (b2 != 1) {
                if (b2 != 2) {
                    if (b2 == 3) {
                        i4 = this.e;
                        int i6 = this.d;
                        Iterator it2 = this.c;
                        qv9 qv9Var2 = (qv9) this.b;
                        a9f.b(obj);
                        qv9Var2.i();
                        while (true) {
                            int i7 = qv9Var2.b;
                            Object[] objArr = qv9Var2.a;
                            if (!it2.hasNext()) {
                                i5 = i6;
                                qv9Var = qv9Var2;
                                break;
                            }
                            Object next = it2.next();
                            boolean z2 = z;
                            if (qv9Var2.h() == i7) {
                                prb.b("ring buffer is full");
                                return null;
                            }
                            int i8 = qv9Var2.c;
                            int i9 = qv9Var2.d;
                            objArr[(i8 + i9) % i7] = next;
                            qv9Var2.d = i9 + 1;
                            if (qv9Var2.h() == i7) {
                                if (qv9Var2.d >= 20) {
                                    ArrayList arrayList2 = new ArrayList(qv9Var2);
                                    this.h = ghaVar;
                                    this.b = qv9Var2;
                                    this.c = it2;
                                    this.d = i6;
                                    this.e = i4;
                                    this.f = (byte) 3;
                                    ghaVar.c(arrayList2, this);
                                    return m03Var;
                                }
                                int i10 = i7 + (i7 >> 1) + 1;
                                if (i10 > 20) {
                                    i10 = 20;
                                }
                                qv9Var2 = new qv9(qv9Var2.d, qv9Var2.c == 0 ? Arrays.copyOf(objArr, i10) : qv9Var2.toArray(new Object[i10]));
                            }
                            z = z2;
                        }
                    } else if (b2 == 4) {
                        i4 = this.e;
                        i5 = this.d;
                        qv9Var = (qv9) this.b;
                        a9f.b(obj);
                        qv9Var.i();
                    } else {
                        if (b2 != 5) {
                            prb.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                    }
                    if (qv9Var.d > 20) {
                        ArrayList arrayList3 = new ArrayList(qv9Var);
                        this.h = ghaVar;
                        this.b = qv9Var;
                        this.c = null;
                        this.d = i5;
                        this.e = i4;
                        this.f = (byte) 4;
                        ghaVar.c(arrayList3, this);
                        return m03Var;
                    }
                    if (!qv9Var.isEmpty()) {
                        this.h = null;
                        this.b = null;
                        this.c = null;
                        this.d = i5;
                        this.e = i4;
                        this.f = (byte) 5;
                        ghaVar.c(qv9Var, this);
                        return m03Var;
                    }
                    return mjc.a;
                }
                a9f.b(obj);
                return mjc.a;
            }
            b = 1;
            i = this.e;
            int i11 = this.d;
            Iterator it3 = this.c;
            a9f.b(obj);
            arrayList = new ArrayList(20);
            it = it3;
            i3 = i11;
            i2 = i;
        }
        while (it.hasNext()) {
            Object next2 = it.next();
            if (i > 0) {
                i--;
            } else {
                arrayList.add(next2);
                if (arrayList.size() == 20) {
                    this.h = ghaVar;
                    this.b = arrayList;
                    this.c = it;
                    this.d = i3;
                    this.e = i2;
                    this.f = b;
                    ghaVar.c(arrayList, this);
                    return m03Var;
                }
            }
        }
        if (!arrayList.isEmpty()) {
            this.h = null;
            this.b = null;
            this.c = null;
            this.d = i3;
            this.e = i2;
            this.f = (byte) 2;
            ghaVar.c(arrayList, this);
            return m03Var;
        }
        return mjc.a;
    }
}
