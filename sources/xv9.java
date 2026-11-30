// default package

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class xv9 extends lx2 implements pn4 {
    public final pn4 a;
    public final xx2 b;
    public final int c;
    public xx2 d;
    public kx2 e;

    public xv9(pn4 pn4Var, xx2 xx2Var) {
        super(hq2.c, g34.a);
        this.a = pn4Var;
        this.b = xx2Var;
        this.c = ((Number) xx2Var.fold(0, new hn2((byte) 5))).intValue();
    }

    @Override // pn4
    public final Object c(Object obj, kx2 kx2Var) {
        try {
            Object d = d(kx2Var, obj);
            return d == gy2.a ? d : edc.a;
        } catch (Throwable th) {
            this.d = new hr3(kx2Var.getContext(), th);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0193 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(kx2 kx2Var, Object obj) {
        List list;
        Comparable comparable;
        String str;
        xx2 context = kx2Var.getContext();
        yue.a(context);
        xx2 xx2Var = this.d;
        if (xx2Var != context) {
            int i = 0;
            if (xx2Var instanceof hr3) {
                String str2 = "\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + ((hr3) xx2Var).b + ", but then emission attempt of value '" + obj + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ";
                h76 h76Var = new h76(str2);
                if (h76Var.hasNext()) {
                    Object next = h76Var.next();
                    if (h76Var.hasNext()) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(next);
                        while (h76Var.hasNext()) {
                            arrayList.add(h76Var.next());
                        }
                        list = arrayList;
                    } else {
                        list = dm2.a(next);
                    }
                } else {
                    list = j34.a;
                }
                List list2 = list;
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : list2) {
                    if (!bhb.h((String) obj2)) {
                        arrayList2.add(obj2);
                    }
                }
                ArrayList arrayList3 = new ArrayList(em2.c(arrayList2, 10));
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
                    if ((i != 0 && i != size2) || !bhb.h(str4)) {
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
                            qja.h(se4.o(intValue, "Requested character count ", " is less than zero."));
                        }
                    }
                    str = null;
                    if (str == null) {
                    }
                    i = i4;
                }
                StringBuilder sb = new StringBuilder(length2);
                cm2.e(arrayList4, sb, "\n", "", "", "...", null);
                throw new IllegalStateException(sb.toString().toString());
            }
            if (((Number) context.fold(0, new kt4() { // from class: aw9
                /* JADX WARN: Code restructure failed: missing block: B:26:0x002e, code lost:
                
                    if (r4 != null) goto L15;
                 */
                @Override // kt4
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object invoke(Object obj5, Object obj6) {
                    int intValue2 = ((Integer) obj5).intValue();
                    vx2 vx2Var = (vx2) obj6;
                    wx2 key = vx2Var.getKey();
                    vx2 vx2Var2 = xv9.this.b.get(key);
                    if (key != sh5.c) {
                        if (vx2Var != vx2Var2) {
                            intValue2 = TLObject.FLAG_31;
                        }
                        intValue2++;
                    } else {
                        ix5 ix5Var = (ix5) vx2Var2;
                        ix5 ix5Var2 = (ix5) vx2Var;
                        while (true) {
                            if (ix5Var2 != null) {
                                if (ix5Var2 == ix5Var || !(ix5Var2 instanceof ay9)) {
                                    break;
                                }
                                gh2 gh2Var = (gh2) ex.a.getObjectVolatile((ay9) ix5Var2, wx5.a);
                                ix5Var2 = gh2Var != null ? gh2Var.getParent() : null;
                            } else {
                                ix5Var2 = null;
                                break;
                            }
                        }
                        if (ix5Var2 != ix5Var) {
                            throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + ix5Var2 + ", expected child of " + ix5Var + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
                        }
                    }
                    return Integer.valueOf(intValue2);
                }
            })).intValue() != this.c) {
                throw new IllegalStateException(("Flow invariant is violated:\n\t\tFlow was collected in " + this.b + ",\n\t\tbut emission happened in " + context + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
            }
            this.d = context;
        }
        this.e = kx2Var;
        mt4 mt4Var = zv9.a;
        pn4 pn4Var = this.a;
        pn4Var.getClass();
        Object a = mt4Var.a(pn4Var, obj, this);
        if (!xt5.a(a, gy2.a)) {
            this.e = null;
        }
        return a;
    }

    @Override // qf0, hy2
    public final hy2 getCallerFrame() {
        kx2 kx2Var = this.e;
        if (kx2Var instanceof hy2) {
            return (hy2) kx2Var;
        }
        return null;
    }

    @Override // lx2, kx2
    public final xx2 getContext() {
        xx2 xx2Var = this.d;
        return xx2Var == null ? g34.a : xx2Var;
    }

    @Override // qf0
    public final StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // qf0
    public final Object invokeSuspend(Object obj) {
        Throwable a = yh9.a(obj);
        if (a != null) {
            this.d = new hr3(getContext(), a);
        }
        kx2 kx2Var = this.e;
        if (kx2Var != null) {
            kx2Var.resumeWith(obj);
        }
        return gy2.a;
    }
}
