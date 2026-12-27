// default package

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class z8a extends p13 implements cv4 {
    public final cv4 a;
    public final b23 b;
    public final int c;
    public b23 d;
    public o13 e;

    public z8a(cv4 cv4Var, b23 b23Var) {
        super(hu2.c, o94.a);
        this.a = cv4Var;
        this.b = b23Var;
        this.c = ((Number) b23Var.fold(0, new hr2((byte) 5))).intValue();
    }

    @Override // cv4
    public final Object c(Object obj, o13 o13Var) {
        try {
            Object d = d(o13Var, obj);
            return d == k23.a ? d : fce.a;
        } catch (Throwable th) {
            this.d = new kx3(o13Var.getContext(), th);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0193 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(o13 o13Var, Object obj) {
        List list;
        Comparable comparable;
        String str;
        b23 context = o13Var.getContext();
        pxg.a(context);
        b23 b23Var = this.d;
        if (b23Var != context) {
            int i = 0;
            if (b23Var instanceof kx3) {
                String str2 = "\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + ((kx3) b23Var).b + ", but then emission attempt of value '" + obj + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ";
                yh6 yh6Var = new yh6(str2);
                if (yh6Var.hasNext()) {
                    Object next = yh6Var.next();
                    if (yh6Var.hasNext()) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(next);
                        while (yh6Var.hasNext()) {
                            arrayList.add(yh6Var.next());
                        }
                        list = arrayList;
                    } else {
                        list = bq2.a(next);
                    }
                } else {
                    list = r94.a;
                }
                List list2 = list;
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : list2) {
                    if (!yvb.h((String) obj2)) {
                        arrayList2.add(obj2);
                    }
                }
                ArrayList arrayList3 = new ArrayList(cq2.d(arrayList2, 10));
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
                    if ((i != 0 && i != size2) || !yvb.h(str4)) {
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
                            pfa.p(jl4.p(intValue, "Requested character count ", " is less than zero."));
                        }
                    }
                    str = null;
                    if (str == null) {
                    }
                    i = i4;
                }
                StringBuilder sb = new StringBuilder(length2);
                aq2.f(arrayList4, sb, "\n", "", "", "...", null);
                throw new IllegalStateException(sb.toString().toString());
            }
            if (((Number) context.fold(0, new j15() { // from class: c9a
                /* JADX WARN: Code restructure failed: missing block: B:26:0x002e, code lost:
                
                    if (r4 != null) goto L15;
                 */
                @Override // j15
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object invoke(Object obj5, Object obj6) {
                    int intValue2 = ((Integer) obj5).intValue();
                    z13 z13Var = (z13) obj6;
                    a23 key = z13Var.getKey();
                    z13 z13Var2 = z8a.this.b.get(key);
                    if (key != vt7.b) {
                        if (z13Var != z13Var2) {
                            intValue2 = TLObject.FLAG_31;
                        }
                        intValue2++;
                    } else {
                        x76 x76Var = (x76) z13Var2;
                        x76 x76Var2 = (x76) z13Var;
                        while (true) {
                            if (x76Var2 != null) {
                                if (x76Var2 == x76Var || !(x76Var2 instanceof gba)) {
                                    break;
                                }
                                dl2 dl2Var = (dl2) cz.a.getObjectVolatile((gba) x76Var2, l86.a);
                                x76Var2 = dl2Var != null ? dl2Var.getParent() : null;
                            } else {
                                x76Var2 = null;
                                break;
                            }
                        }
                        if (x76Var2 != x76Var) {
                            throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + x76Var2 + ", expected child of " + x76Var + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
                        }
                    }
                    return Integer.valueOf(intValue2);
                }
            })).intValue() != this.c) {
                throw new IllegalStateException(("Flow invariant is violated:\n\t\tFlow was collected in " + this.b + ",\n\t\tbut emission happened in " + context + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
            }
            this.d = context;
        }
        this.e = o13Var;
        l15 l15Var = b9a.a;
        cv4 cv4Var = this.a;
        cv4Var.getClass();
        Object a = l15Var.a(cv4Var, obj, this);
        if (!g46.a(a, k23.a)) {
            this.e = null;
        }
        return a;
    }

    @Override // hi0, l23
    public final l23 getCallerFrame() {
        o13 o13Var = this.e;
        if (o13Var instanceof l23) {
            return (l23) o13Var;
        }
        return null;
    }

    @Override // p13, o13
    public final b23 getContext() {
        b23 b23Var = this.d;
        return b23Var == null ? o94.a : b23Var;
    }

    @Override // hi0
    public final StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // hi0
    public final Object invokeSuspend(Object obj) {
        Throwable a = qu9.a(obj);
        if (a != null) {
            this.d = new kx3(getContext(), a);
        }
        o13 o13Var = this.e;
        if (o13Var != null) {
            o13Var.resumeWith(obj);
        }
        return k23.a;
    }
}
