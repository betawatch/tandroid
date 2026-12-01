// default package

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class zw9 extends ey2 implements no4 {
    public final no4 a;
    public final qy2 b;
    public final int c;
    public qy2 d;
    public dy2 e;

    public zw9(no4 no4Var, qy2 qy2Var) {
        super(ar2.c, d44.a);
        this.a = no4Var;
        this.b = qy2Var;
        this.c = ((Number) qy2Var.fold(0, new ao2((byte) 5))).intValue();
    }

    @Override // no4
    public final Object c(Object obj, dy2 dy2Var) {
        try {
            Object d = d(dy2Var, obj);
            return d == zy2.a ? d : jec.a;
        } catch (Throwable th) {
            this.d = new cs3(dy2Var.getContext(), th);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0193 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(dy2 dy2Var, Object obj) {
        List list;
        Comparable comparable;
        String str;
        qy2 context = dy2Var.getContext();
        ewe.a(context);
        qy2 qy2Var = this.d;
        if (qy2Var != context) {
            int i = 0;
            if (qy2Var instanceof cs3) {
                String str2 = "\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + ((cs3) qy2Var).b + ", but then emission attempt of value '" + obj + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ";
                e86 e86Var = new e86(str2);
                if (e86Var.hasNext()) {
                    Object next = e86Var.next();
                    if (e86Var.hasNext()) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(next);
                        while (e86Var.hasNext()) {
                            arrayList.add(e86Var.next());
                        }
                        list = arrayList;
                    } else {
                        list = wm2.a(next);
                    }
                } else {
                    list = g44.a;
                }
                List list2 = list;
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : list2) {
                    if (!gib.h((String) obj2)) {
                        arrayList2.add(obj2);
                    }
                }
                ArrayList arrayList3 = new ArrayList(xm2.c(arrayList2, 10));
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
                    if ((i != 0 && i != size2) || !gib.h(str4)) {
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
                            vka.i(of4.o(intValue, "Requested character count ", " is less than zero."));
                        }
                    }
                    str = null;
                    if (str == null) {
                    }
                    i = i4;
                }
                StringBuilder sb = new StringBuilder(length2);
                vm2.e(arrayList4, sb, "\n", "", "", "...", null);
                throw new IllegalStateException(sb.toString().toString());
            }
            if (((Number) context.fold(0, new hu4() { // from class: cx9
                /* JADX WARN: Code restructure failed: missing block: B:26:0x002e, code lost:
                
                    if (r4 != null) goto L15;
                 */
                @Override // hu4
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object invoke(Object obj5, Object obj6) {
                    int intValue2 = ((Integer) obj5).intValue();
                    oy2 oy2Var = (oy2) obj6;
                    py2 key = oy2Var.getKey();
                    oy2 oy2Var2 = zw9.this.b.get(key);
                    if (key != qi5.c) {
                        if (oy2Var != oy2Var2) {
                            intValue2 = TLObject.FLAG_31;
                        }
                        intValue2++;
                    } else {
                        hy5 hy5Var = (hy5) oy2Var2;
                        hy5 hy5Var2 = (hy5) oy2Var;
                        while (true) {
                            if (hy5Var2 != null) {
                                if (hy5Var2 == hy5Var || !(hy5Var2 instanceof cz9)) {
                                    break;
                                }
                                zh2 zh2Var = (zh2) dx.a.getObjectVolatile((cz9) hy5Var2, vy5.a);
                                hy5Var2 = zh2Var != null ? zh2Var.getParent() : null;
                            } else {
                                hy5Var2 = null;
                                break;
                            }
                        }
                        if (hy5Var2 != hy5Var) {
                            throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + hy5Var2 + ", expected child of " + hy5Var + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
                        }
                    }
                    return Integer.valueOf(intValue2);
                }
            })).intValue() != this.c) {
                throw new IllegalStateException(("Flow invariant is violated:\n\t\tFlow was collected in " + this.b + ",\n\t\tbut emission happened in " + context + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
            }
            this.d = context;
        }
        this.e = dy2Var;
        ju4 ju4Var = bx9.a;
        no4 no4Var = this.a;
        no4Var.getClass();
        Object a = ju4Var.a(no4Var, obj, this);
        if (!vu5.a(a, zy2.a)) {
            this.e = null;
        }
        return a;
    }

    @Override // ag0, az2
    public final az2 getCallerFrame() {
        dy2 dy2Var = this.e;
        if (dy2Var instanceof az2) {
            return (az2) dy2Var;
        }
        return null;
    }

    @Override // ey2, dy2
    public final qy2 getContext() {
        qy2 qy2Var = this.d;
        return qy2Var == null ? d44.a : qy2Var;
    }

    @Override // ag0
    public final StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // ag0
    public final Object invokeSuspend(Object obj) {
        Throwable a = cj9.a(obj);
        if (a != null) {
            this.d = new cs3(getContext(), a);
        }
        dy2 dy2Var = this.e;
        if (dy2Var != null) {
            dy2Var.resumeWith(obj);
        }
        return zy2.a;
    }
}
