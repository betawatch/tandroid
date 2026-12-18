// default package

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class w4b extends bu9 implements l05 {
    public Object b;
    public Iterator c;
    public int d;
    public int e;
    public byte f;
    public /* synthetic */ Object h;
    public final /* synthetic */ Iterator n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w4b(Iterator it, v03 v03Var) {
        super(2, v03Var);
        this.n = it;
    }

    @Override // jh0
    public final v03 create(Object obj, v03 v03Var) {
        w4b w4bVar = new w4b(this.n, v03Var);
        w4bVar.h = obj;
        return w4bVar;
    }

    @Override // l05
    public final Object invoke(Object obj, Object obj2) {
        return ((w4b) create((gpa) obj, (v03) obj2)).invokeSuspend(fsc.a);
    }

    @Override // jh0
    public final Object invokeSuspend(Object obj) {
        byte b;
        int i;
        int i2;
        ArrayList arrayList;
        Iterator it;
        int i3;
        int i4;
        int i5;
        q2a q2aVar;
        gpa gpaVar = (gpa) this.h;
        byte b2 = this.f;
        boolean z = true;
        r13 r13Var = r13.a;
        if (b2 == 0) {
            b = 1;
            wjf.b(obj);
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
                        q2a q2aVar2 = (q2a) this.b;
                        wjf.b(obj);
                        q2aVar2.g();
                        while (true) {
                            int i7 = q2aVar2.b;
                            Object[] objArr = q2aVar2.a;
                            if (!it2.hasNext()) {
                                i5 = i6;
                                q2aVar = q2aVar2;
                                break;
                            }
                            Object next = it2.next();
                            boolean z2 = z;
                            if (q2aVar2.f() == i7) {
                                wzb.b("ring buffer is full");
                                return null;
                            }
                            int i8 = q2aVar2.c;
                            int i9 = q2aVar2.d;
                            objArr[(i8 + i9) % i7] = next;
                            q2aVar2.d = i9 + 1;
                            if (q2aVar2.f() == i7) {
                                if (q2aVar2.d >= 20) {
                                    ArrayList arrayList2 = new ArrayList(q2aVar2);
                                    this.h = gpaVar;
                                    this.b = q2aVar2;
                                    this.c = it2;
                                    this.d = i6;
                                    this.e = i4;
                                    this.f = (byte) 3;
                                    gpaVar.c(arrayList2, this);
                                    return r13Var;
                                }
                                int i10 = i7 + (i7 >> 1) + 1;
                                if (i10 > 20) {
                                    i10 = 20;
                                }
                                q2aVar2 = new q2a(q2aVar2.d, q2aVar2.c == 0 ? Arrays.copyOf(objArr, i10) : q2aVar2.toArray(new Object[i10]));
                            }
                            z = z2;
                        }
                    } else if (b2 == 4) {
                        i4 = this.e;
                        i5 = this.d;
                        q2aVar = (q2a) this.b;
                        wjf.b(obj);
                        q2aVar.g();
                    } else {
                        if (b2 != 5) {
                            wzb.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                    }
                    if (q2aVar.d > 20) {
                        ArrayList arrayList3 = new ArrayList(q2aVar);
                        this.h = gpaVar;
                        this.b = q2aVar;
                        this.c = null;
                        this.d = i5;
                        this.e = i4;
                        this.f = (byte) 4;
                        gpaVar.c(arrayList3, this);
                        return r13Var;
                    }
                    if (!q2aVar.isEmpty()) {
                        this.h = null;
                        this.b = null;
                        this.c = null;
                        this.d = i5;
                        this.e = i4;
                        this.f = (byte) 5;
                        gpaVar.c(q2aVar, this);
                        return r13Var;
                    }
                    return fsc.a;
                }
                wjf.b(obj);
                return fsc.a;
            }
            b = 1;
            i = this.e;
            int i11 = this.d;
            Iterator it3 = this.c;
            wjf.b(obj);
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
                    this.h = gpaVar;
                    this.b = arrayList;
                    this.c = it;
                    this.d = i3;
                    this.e = i2;
                    this.f = b;
                    gpaVar.c(arrayList, this);
                    return r13Var;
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
            gpaVar.c(arrayList, this);
            return r13Var;
        }
        return fsc.a;
    }
}
