// default package

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class wr9 extends jw2 implements an4 {
    public final an4 a;
    public final uw2 b;
    public final int c;
    public uw2 d;
    public iw2 e;

    public wr9(an4 an4Var, uw2 uw2Var) {
        super(ip2.c, j24.a);
        this.a = an4Var;
        this.b = uw2Var;
        this.c = ((Number) uw2Var.fold(0, new km2((byte) 5))).intValue();
    }

    @Override // an4
    public final Object c(Object obj, iw2 iw2Var) {
        try {
            Object d = d(iw2Var, obj);
            return d == dx2.a ? d : egf.a;
        } catch (Throwable th) {
            this.d = new lr3(iw2Var.getContext(), th);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0193 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(iw2 iw2Var, Object obj) {
        List list;
        Comparable comparable;
        String str;
        uw2 context = iw2Var.getContext();
        r1i.a(context);
        uw2 uw2Var = this.d;
        if (uw2Var != context) {
            int i = 0;
            if (uw2Var instanceof lr3) {
                String str2 = "\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + ((lr3) uw2Var).b + ", but then emission attempt of value '" + obj + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ";
                k66 k66Var = new k66(str2);
                if (k66Var.hasNext()) {
                    Object next = k66Var.next();
                    if (k66Var.hasNext()) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(next);
                        while (k66Var.hasNext()) {
                            arrayList.add(k66Var.next());
                        }
                        list = arrayList;
                    } else {
                        list = el2.a(next);
                    }
                } else {
                    list = m24.a;
                }
                List list2 = list;
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : list2) {
                    if (!qab.h((String) obj2)) {
                        arrayList2.add(obj2);
                    }
                }
                ArrayList arrayList3 = new ArrayList(fl2.c(arrayList2, 10));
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
                    if ((i != 0 && i != size2) || !qab.h(str4)) {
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
                            d7a.n(vd4.q(intValue, "Requested character count ", " is less than zero."));
                        }
                    }
                    str = null;
                    if (str == null) {
                    }
                    i = i4;
                }
                StringBuilder sb = new StringBuilder(length2);
                dl2.e(arrayList4, sb, "\n", "", "", "...", null);
                throw new IllegalStateException(sb.toString().toString());
            }
            if (((Number) context.fold(0, new bt4() { // from class: zr9
                /* JADX WARN: Code restructure failed: missing block: B:26:0x002e, code lost:
                
                    if (r4 != null) goto L15;
                 */
                @Override // bt4
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object invoke(Object obj5, Object obj6) {
                    int intValue2 = ((Integer) obj5).intValue();
                    sw2 sw2Var = (sw2) obj6;
                    tw2 key = sw2Var.getKey();
                    sw2 sw2Var2 = wr9.this.b.get(key);
                    if (key != qh7.c) {
                        if (sw2Var != sw2Var2) {
                            intValue2 = TLObject.FLAG_31;
                        }
                        intValue2++;
                    } else {
                        vw5 vw5Var = (vw5) sw2Var2;
                        vw5 vw5Var2 = (vw5) sw2Var;
                        while (true) {
                            if (vw5Var2 != null) {
                                if (vw5Var2 == vw5Var || !(vw5Var2 instanceof cu9)) {
                                    break;
                                }
                                kg2 kg2Var = (kg2) iy.a.getObjectVolatile((cu9) vw5Var2, jx5.a);
                                vw5Var2 = kg2Var != null ? kg2Var.getParent() : null;
                            } else {
                                vw5Var2 = null;
                                break;
                            }
                        }
                        if (vw5Var2 != vw5Var) {
                            throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + vw5Var2 + ", expected child of " + vw5Var + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
                        }
                    }
                    return Integer.valueOf(intValue2);
                }
            })).intValue() != this.c) {
                throw new IllegalStateException(("Flow invariant is violated:\n\t\tFlow was collected in " + this.b + ",\n\t\tbut emission happened in " + context + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
            }
            this.d = context;
        }
        this.e = iw2Var;
        dt4 dt4Var = yr9.a;
        an4 an4Var = this.a;
        an4Var.getClass();
        Object a = dt4Var.a(an4Var, obj, this);
        if (!mt5.a(a, dx2.a)) {
            this.e = null;
        }
        return a;
    }

    @Override // hh0, ex2
    public final ex2 getCallerFrame() {
        iw2 iw2Var = this.e;
        if (iw2Var instanceof ex2) {
            return (ex2) iw2Var;
        }
        return null;
    }

    @Override // jw2, iw2
    public final uw2 getContext() {
        uw2 uw2Var = this.d;
        return uw2Var == null ? j24.a : uw2Var;
    }

    @Override // hh0
    public final StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // hh0
    public final Object invokeSuspend(Object obj) {
        Throwable a = ue9.a(obj);
        if (a != null) {
            this.d = new lr3(getContext(), a);
        }
        iw2 iw2Var = this.e;
        if (iw2Var != null) {
            iw2Var.resumeWith(obj);
        }
        return dx2.a;
    }
}
