// default package

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class vua extends hl9 implements ov4 {
    public Object b;
    public Iterator c;
    public int d;
    public int e;
    public byte f;
    public /* synthetic */ Object h;
    public final /* synthetic */ Iterator n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vua(Iterator it, bz2 bz2Var) {
        super(2, bz2Var);
        this.n = it;
    }

    @Override // tg0
    public final bz2 create(Object obj, bz2 bz2Var) {
        vua vuaVar = new vua(this.n, bz2Var);
        vuaVar.h = obj;
        return vuaVar;
    }

    @Override // ov4
    public final Object invoke(Object obj, Object obj2) {
        return ((vua) create((lfa) obj, (bz2) obj2)).invokeSuspend(chc.a);
    }

    @Override // tg0
    public final Object invokeSuspend(Object obj) {
        byte b;
        int i;
        int i2;
        ArrayList arrayList;
        Iterator it;
        int i3;
        int i4;
        int i5;
        ut9 ut9Var;
        lfa lfaVar = (lfa) this.h;
        byte b2 = this.f;
        boolean z = true;
        xz2 xz2Var = xz2.a;
        if (b2 == 0) {
            b = 1;
            i6f.b(obj);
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
                        ut9 ut9Var2 = (ut9) this.b;
                        i6f.b(obj);
                        ut9Var2.i();
                        while (true) {
                            int i7 = ut9Var2.b;
                            Object[] objArr = ut9Var2.a;
                            if (!it2.hasNext()) {
                                i5 = i6;
                                ut9Var = ut9Var2;
                                break;
                            }
                            Object next = it2.next();
                            boolean z2 = z;
                            if (ut9Var2.h() == i7) {
                                fpb.c("ring buffer is full");
                                return null;
                            }
                            int i8 = ut9Var2.c;
                            int i9 = ut9Var2.d;
                            objArr[(i8 + i9) % i7] = next;
                            ut9Var2.d = i9 + 1;
                            if (ut9Var2.h() == i7) {
                                if (ut9Var2.d >= 20) {
                                    ArrayList arrayList2 = new ArrayList(ut9Var2);
                                    this.h = lfaVar;
                                    this.b = ut9Var2;
                                    this.c = it2;
                                    this.d = i6;
                                    this.e = i4;
                                    this.f = (byte) 3;
                                    lfaVar.c(arrayList2, this);
                                    return xz2Var;
                                }
                                int i10 = i7 + (i7 >> 1) + 1;
                                if (i10 > 20) {
                                    i10 = 20;
                                }
                                ut9Var2 = new ut9(ut9Var2.d, ut9Var2.c == 0 ? Arrays.copyOf(objArr, i10) : ut9Var2.toArray(new Object[i10]));
                            }
                            z = z2;
                        }
                    } else if (b2 == 4) {
                        i4 = this.e;
                        i5 = this.d;
                        ut9Var = (ut9) this.b;
                        i6f.b(obj);
                        ut9Var.i();
                    } else {
                        if (b2 != 5) {
                            fpb.c("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                    }
                    if (ut9Var.d > 20) {
                        ArrayList arrayList3 = new ArrayList(ut9Var);
                        this.h = lfaVar;
                        this.b = ut9Var;
                        this.c = null;
                        this.d = i5;
                        this.e = i4;
                        this.f = (byte) 4;
                        lfaVar.c(arrayList3, this);
                        return xz2Var;
                    }
                    if (!ut9Var.isEmpty()) {
                        this.h = null;
                        this.b = null;
                        this.c = null;
                        this.d = i5;
                        this.e = i4;
                        this.f = (byte) 5;
                        lfaVar.c(ut9Var, this);
                        return xz2Var;
                    }
                    return chc.a;
                }
                i6f.b(obj);
                return chc.a;
            }
            b = 1;
            i = this.e;
            int i11 = this.d;
            Iterator it3 = this.c;
            i6f.b(obj);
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
                    this.h = lfaVar;
                    this.b = arrayList;
                    this.c = it;
                    this.d = i3;
                    this.e = i2;
                    this.f = b;
                    lfaVar.c(arrayList, this);
                    return xz2Var;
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
            lfaVar.c(arrayList, this);
            return xz2Var;
        }
        return chc.a;
    }
}
