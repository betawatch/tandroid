// default package

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class zu9 extends gy2 implements qn4 {
    public final qn4 a;
    public final sy2 b;
    public final int c;
    public sy2 d;
    public fy2 e;

    public zu9(qn4 qn4Var, sy2 sy2Var) {
        super(dr2.c, z34.a);
        this.a = qn4Var;
        this.b = sy2Var;
        this.c = ((Number) sy2Var.fold(0, new eo2((byte) 5))).intValue();
    }

    @Override // qn4
    public final Object c(Object obj, fy2 fy2Var) {
        try {
            Object d = d(fy2Var, obj);
            return d == bz2.a ? d : icc.a;
        } catch (Throwable th) {
            this.d = new bs3(fy2Var.getContext(), th);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0193 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(fy2 fy2Var, Object obj) {
        List list;
        Comparable comparable;
        String str;
        sy2 context = fy2Var.getContext();
        qte.a(context);
        sy2 sy2Var = this.d;
        if (sy2Var != context) {
            int i = 0;
            if (sy2Var instanceof bs3) {
                String str2 = "\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + ((bs3) sy2Var).b + ", but then emission attempt of value '" + obj + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ";
                y66 y66Var = new y66(str2);
                if (y66Var.hasNext()) {
                    Object next = y66Var.next();
                    if (y66Var.hasNext()) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(next);
                        while (y66Var.hasNext()) {
                            arrayList.add(y66Var.next());
                        }
                        list = arrayList;
                    } else {
                        list = an2.a(next);
                    }
                } else {
                    list = c44.a;
                }
                List list2 = list;
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : list2) {
                    if (!egb.h((String) obj2)) {
                        arrayList2.add(obj2);
                    }
                }
                ArrayList arrayList3 = new ArrayList(bn2.c(arrayList2, 10));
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
                    if ((i != 0 && i != size2) || !egb.h(str4)) {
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
                            vpa.c(te4.n(intValue, "Requested character count ", " is less than zero."));
                        }
                    }
                    str = null;
                    if (str == null) {
                    }
                    i = i4;
                }
                StringBuilder sb = new StringBuilder(length2);
                zm2.e(arrayList4, sb, "\n", "", "", "...", null);
                throw new IllegalStateException(sb.toString().toString());
            }
            if (((Number) context.fold(0, new kt4() { // from class: cv9
                /* JADX WARN: Code restructure failed: missing block: B:26:0x002e, code lost:
                
                    if (r4 != null) goto L15;
                 */
                @Override // kt4
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object invoke(Object obj5, Object obj6) {
                    int intValue2 = ((Integer) obj5).intValue();
                    qy2 qy2Var = (qy2) obj6;
                    ry2 key = qy2Var.getKey();
                    qy2 qy2Var2 = zu9.this.b.get(key);
                    if (key != jh5.c) {
                        if (qy2Var != qy2Var2) {
                            intValue2 = TLObject.FLAG_31;
                        }
                        intValue2++;
                    } else {
                        ax5 ax5Var = (ax5) qy2Var2;
                        ax5 ax5Var2 = (ax5) qy2Var;
                        while (true) {
                            if (ax5Var2 != null) {
                                if (ax5Var2 == ax5Var || !(ax5Var2 instanceof cx9)) {
                                    break;
                                }
                                ei2 ei2Var = (ei2) fy.a.getObjectVolatile((cx9) ax5Var2, ox5.a);
                                ax5Var2 = ei2Var != null ? ei2Var.getParent() : null;
                            } else {
                                ax5Var2 = null;
                                break;
                            }
                        }
                        if (ax5Var2 != ax5Var) {
                            throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + ax5Var2 + ", expected child of " + ax5Var + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
                        }
                    }
                    return Integer.valueOf(intValue2);
                }
            })).intValue() != this.c) {
                throw new IllegalStateException(("Flow invariant is violated:\n\t\tFlow was collected in " + this.b + ",\n\t\tbut emission happened in " + context + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
            }
            this.d = context;
        }
        this.e = fy2Var;
        mt4 mt4Var = bv9.a;
        qn4 qn4Var = this.a;
        qn4Var.getClass();
        Object a = mt4Var.a(qn4Var, obj, this);
        if (!pt5.a(a, bz2.a)) {
            this.e = null;
        }
        return a;
    }

    @Override // qg0, cz2
    public final cz2 getCallerFrame() {
        fy2 fy2Var = this.e;
        if (fy2Var instanceof cz2) {
            return (cz2) fy2Var;
        }
        return null;
    }

    @Override // gy2, fy2
    public final sy2 getContext() {
        sy2 sy2Var = this.d;
        return sy2Var == null ? z34.a : sy2Var;
    }

    @Override // qg0
    public final StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // qg0
    public final Object invokeSuspend(Object obj) {
        Throwable a = bh9.a(obj);
        if (a != null) {
            this.d = new bs3(getContext(), a);
        }
        fy2 fy2Var = this.e;
        if (fy2Var != null) {
            fy2Var.resumeWith(obj);
        }
        return bz2.a;
    }
}
