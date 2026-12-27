// default package

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class y9a extends q13 implements dv4 {
    public final dv4 a;
    public final c23 b;
    public final int c;
    public c23 d;
    public p13 e;

    public y9a(dv4 dv4Var, c23 c23Var) {
        super(iu2.c, p94.a);
        this.a = dv4Var;
        this.b = c23Var;
        this.c = ((Number) c23Var.fold(0, new ir2((byte) 5))).intValue();
    }

    @Override // dv4
    public final Object c(Object obj, p13 p13Var) {
        try {
            Object d = d(p13Var, obj);
            return d == l23.a ? d : rde.a;
        } catch (Throwable th) {
            this.d = new lx3(p13Var.getContext(), th);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0193 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(p13 p13Var, Object obj) {
        List list;
        Comparable comparable;
        String str;
        c23 context = p13Var.getContext();
        xyg.a(context);
        c23 c23Var = this.d;
        if (c23Var != context) {
            int i = 0;
            if (c23Var instanceof lx3) {
                String str2 = "\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + ((lx3) c23Var).b + ", but then emission attempt of value '" + obj + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ";
                ai6 ai6Var = new ai6(str2);
                if (ai6Var.hasNext()) {
                    Object next = ai6Var.next();
                    if (ai6Var.hasNext()) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(next);
                        while (ai6Var.hasNext()) {
                            arrayList.add(ai6Var.next());
                        }
                        list = arrayList;
                    } else {
                        list = cq2.a(next);
                    }
                } else {
                    list = s94.a;
                }
                List list2 = list;
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : list2) {
                    if (!wwb.h((String) obj2)) {
                        arrayList2.add(obj2);
                    }
                }
                ArrayList arrayList3 = new ArrayList(dq2.c(arrayList2, 10));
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
                    if ((i != 0 && i != size2) || !wwb.h(str4)) {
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
                            oga.p(kl4.p(intValue, "Requested character count ", " is less than zero."));
                        }
                    }
                    str = null;
                    if (str == null) {
                    }
                    i = i4;
                }
                StringBuilder sb = new StringBuilder(length2);
                bq2.e(arrayList4, sb, "\n", "", "", "...", null);
                throw new IllegalStateException(sb.toString().toString());
            }
            if (((Number) context.fold(0, new k15() { // from class: baa
                /* JADX WARN: Code restructure failed: missing block: B:26:0x002e, code lost:
                
                    if (r4 != null) goto L15;
                 */
                @Override // k15
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object invoke(Object obj5, Object obj6) {
                    int intValue2 = ((Integer) obj5).intValue();
                    a23 a23Var = (a23) obj6;
                    b23 key = a23Var.getKey();
                    a23 a23Var2 = y9a.this.b.get(key);
                    if (key != ju7.b) {
                        if (a23Var != a23Var2) {
                            intValue2 = TLObject.FLAG_31;
                        }
                        intValue2++;
                    } else {
                        z76 z76Var = (z76) a23Var2;
                        z76 z76Var2 = (z76) a23Var;
                        while (true) {
                            if (z76Var2 != null) {
                                if (z76Var2 == z76Var || !(z76Var2 instanceof fca)) {
                                    break;
                                }
                                el2 el2Var = (el2) cz.a.getObjectVolatile((fca) z76Var2, n86.a);
                                z76Var2 = el2Var != null ? el2Var.getParent() : null;
                            } else {
                                z76Var2 = null;
                                break;
                            }
                        }
                        if (z76Var2 != z76Var) {
                            throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + z76Var2 + ", expected child of " + z76Var + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
                        }
                    }
                    return Integer.valueOf(intValue2);
                }
            })).intValue() != this.c) {
                throw new IllegalStateException(("Flow invariant is violated:\n\t\tFlow was collected in " + this.b + ",\n\t\tbut emission happened in " + context + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
            }
            this.d = context;
        }
        this.e = p13Var;
        m15 m15Var = aaa.a;
        dv4 dv4Var = this.a;
        dv4Var.getClass();
        Object a = m15Var.a(dv4Var, obj, this);
        if (!i46.a(a, l23.a)) {
            this.e = null;
        }
        return a;
    }

    @Override // hi0, m23
    public final m23 getCallerFrame() {
        p13 p13Var = this.e;
        if (p13Var instanceof m23) {
            return (m23) p13Var;
        }
        return null;
    }

    @Override // q13, p13
    public final c23 getContext() {
        c23 c23Var = this.d;
        return c23Var == null ? p94.a : c23Var;
    }

    @Override // hi0
    public final StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // hi0
    public final Object invokeSuspend(Object obj) {
        Throwable a = pv9.a(obj);
        if (a != null) {
            this.d = new lx3(getContext(), a);
        }
        p13 p13Var = this.e;
        if (p13Var != null) {
            p13Var.resumeWith(obj);
        }
        return l23.a;
    }
}
