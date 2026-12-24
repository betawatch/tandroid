// default package

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class z2a extends oz2 implements kq4 {
    public final kq4 a;
    public final a03 b;
    public final int c;
    public a03 d;
    public nz2 e;

    public z2a(kq4 kq4Var, a03 a03Var) {
        super(gs2.c, t54.a);
        this.a = kq4Var;
        this.b = a03Var;
        this.c = ((Number) a03Var.fold(0, new hp2((byte) 5))).intValue();
    }

    @Override // kq4
    public final Object c(Object obj, nz2 nz2Var) {
        try {
            Object d = d(nz2Var, obj);
            return d == j03.a ? d : emc.a;
        } catch (Throwable th) {
            this.d = new xt3(nz2Var.getContext(), th);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0193 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(nz2 nz2Var, Object obj) {
        List list;
        Comparable comparable;
        String str;
        a03 context = nz2Var.getContext();
        x4f.a(context);
        a03 a03Var = this.d;
        if (a03Var != context) {
            int i = 0;
            if (a03Var instanceof xt3) {
                String str2 = "\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + ((xt3) a03Var).b + ", but then emission attempt of value '" + obj + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ";
                fc6 fc6Var = new fc6(str2);
                if (fc6Var.hasNext()) {
                    Object next = fc6Var.next();
                    if (fc6Var.hasNext()) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(next);
                        while (fc6Var.hasNext()) {
                            arrayList.add(fc6Var.next());
                        }
                        list = arrayList;
                    } else {
                        list = do2.a(next);
                    }
                } else {
                    list = w54.a;
                }
                List list2 = list;
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : list2) {
                    if (!jpb.h((String) obj2)) {
                        arrayList2.add(obj2);
                    }
                }
                ArrayList arrayList3 = new ArrayList(eo2.c(arrayList2, 10));
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj3 = arrayList2.get(i2);
                    i2++;
                    String str3 = (String) obj3;
                    int length = str3.length();
                    int i3 = 0;
                    while (true) {
                        if (i3 >= length) {
                            i3 = -1;
                            break;
                        }
                        char charAt = str3.charAt(i3);
                        if (!Character.isWhitespace(charAt) && !Character.isSpaceChar(charAt)) {
                            break;
                        }
                        i3++;
                    }
                    if (i3 == -1) {
                        i3 = str3.length();
                    }
                    arrayList3.add(Integer.valueOf(i3));
                }
                Iterator it = arrayList3.iterator();
                if (it.hasNext()) {
                    comparable = (Comparable) it.next();
                    while (it.hasNext()) {
                        Comparable comparable2 = (Comparable) it.next();
                        if (comparable.compareTo(comparable2) > 0) {
                            comparable = comparable2;
                        }
                    }
                } else {
                    comparable = null;
                }
                Integer num = (Integer) comparable;
                int intValue = num != null ? num.intValue() : 0;
                int length2 = str2.length();
                list.size();
                int size2 = list.size() - 1;
                ArrayList arrayList4 = new ArrayList();
                for (Object obj4 : list2) {
                    int i4 = i + 1;
                    if (i < 0) {
                        throw new ArithmeticException("Index overflow has happened.");
                    }
                    String str4 = (String) obj4;
                    if ((i != 0 && i != size2) || !jpb.h(str4)) {
                        str4.getClass();
                        if (intValue >= 0) {
                            int length3 = str4.length();
                            if (intValue <= length3) {
                                length3 = intValue;
                            }
                            str = str4.substring(length3);
                            if (str == null) {
                                arrayList4.add(str);
                            }
                            i = i4;
                        } else {
                            ila.j(ho4.n(intValue, "Requested character count ", " is less than zero."));
                        }
                    }
                    str = null;
                    if (str == null) {
                    }
                    i = i4;
                }
                StringBuilder sb = new StringBuilder(length2);
                co2.e(arrayList4, sb, "\n", "", "", "...", null);
                throw new IllegalStateException(sb.toString().toString());
            }
            if (((Number) context.fold(0, new ow4() { // from class: c3a
                /* JADX WARN: Code restructure failed: missing block: B:26:0x002e, code lost:
                
                    if (r4 != null) goto L15;
                 */
                @Override // ow4
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object invoke(Object obj5, Object obj6) {
                    int intValue2 = ((Integer) obj5).intValue();
                    yz2 yz2Var = (yz2) obj6;
                    zz2 key = yz2Var.getKey();
                    yz2 yz2Var2 = z2a.this.b.get(key);
                    if (key != nm5.c) {
                        if (yz2Var != yz2Var2) {
                            intValue2 = TLObject.FLAG_31;
                        }
                        intValue2++;
                    } else {
                        f26 f26Var = (f26) yz2Var2;
                        f26 f26Var2 = (f26) yz2Var;
                        while (true) {
                            if (f26Var2 != null) {
                                if (f26Var2 == f26Var || !(f26Var2 instanceof d5a)) {
                                    break;
                                }
                                hj2 hj2Var = (hj2) cy.a.getObjectVolatile((d5a) f26Var2, t26.a);
                                f26Var2 = hj2Var != null ? hj2Var.getParent() : null;
                            } else {
                                f26Var2 = null;
                                break;
                            }
                        }
                        if (f26Var2 != f26Var) {
                            throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + f26Var2 + ", expected child of " + f26Var + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
                        }
                    }
                    return Integer.valueOf(intValue2);
                }
            })).intValue() != this.c) {
                throw new IllegalStateException(("Flow invariant is violated:\n\t\tFlow was collected in " + this.b + ",\n\t\tbut emission happened in " + context + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
            }
            this.d = context;
        }
        this.e = nz2Var;
        qw4 qw4Var = b3a.a;
        kq4 kq4Var = this.a;
        kq4Var.getClass();
        Object a = qw4Var.a(kq4Var, obj, this);
        if (!ry5.a(a, j03.a)) {
            this.e = null;
        }
        return a;
    }

    @Override // yg0, k03
    public final k03 getCallerFrame() {
        nz2 nz2Var = this.e;
        if (nz2Var instanceof k03) {
            return (k03) nz2Var;
        }
        return null;
    }

    @Override // oz2, nz2
    public final a03 getContext() {
        a03 a03Var = this.d;
        return a03Var == null ? t54.a : a03Var;
    }

    @Override // yg0
    public final StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        Throwable a = bp9.a(obj);
        if (a != null) {
            this.d = new xt3(getContext(), a);
        }
        nz2 nz2Var = this.e;
        if (nz2Var != null) {
            nz2Var.resumeWith(obj);
        }
        return j03.a;
    }
}
