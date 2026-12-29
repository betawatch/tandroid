// default package

import android.text.TextUtils;
import android.util.LongSparseArray;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Collections;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class z71 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t81 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ ArrayList e;
    public final /* synthetic */ x81 f;

    public /* synthetic */ z71(t81 t81Var, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, x81 x81Var, byte b) {
        this.a = b;
        this.b = t81Var;
        this.c = arrayList;
        this.d = arrayList2;
        this.e = arrayList3;
        this.f = x81Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:73:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0155 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v16 */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r15v8, types: [int] */
    /* JADX WARN: Type inference failed for: r15v9 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        int i2;
        ?? r15;
        boolean z;
        n81 n81Var;
        boolean z2 = true;
        switch (this.a) {
            case 0:
                t81 t81Var = this.b;
                ArrayList arrayList = this.c;
                ArrayList arrayList2 = this.d;
                ArrayList arrayList3 = this.e;
                x81 x81Var = this.f;
                ArrayList arrayList4 = new ArrayList();
                ArrayList arrayList5 = new ArrayList();
                if (arrayList.isEmpty()) {
                    i = 0;
                } else {
                    try {
                        i = 0;
                    } catch (Exception e) {
                        e = e;
                        i = 0;
                    }
                    try {
                        t81Var.getMessagesStorage().o0(arrayList, arrayList4, false);
                    } catch (Exception e2) {
                        e = e2;
                        ug4.g(e, true);
                        if (!arrayList2.isEmpty()) {
                        }
                        i2 = i;
                        while (i2 < arrayList3.size()) {
                        }
                        Collections.sort(arrayList3, new ua((byte) 12));
                        nm.h3(new z71(t81Var, arrayList4, arrayList5, arrayList3, x81Var, (byte) 1));
                        return;
                    }
                }
                if (!arrayList2.isEmpty()) {
                    try {
                        t81Var.getMessagesStorage().T(TextUtils.join(",", arrayList2), arrayList5);
                    } catch (Exception e3) {
                        ug4.g(e3, true);
                    }
                }
                i2 = i;
                while (i2 < arrayList3.size()) {
                    if (((m81) arrayList3.get(i2)).c <= 0) {
                        arrayList3.remove(i2);
                        i2--;
                    }
                    i2++;
                }
                Collections.sort(arrayList3, new ua((byte) 12));
                nm.h3(new z71(t81Var, arrayList4, arrayList5, arrayList3, x81Var, (byte) 1));
            default:
                t81 t81Var2 = this.b;
                ArrayList arrayList6 = this.c;
                ArrayList arrayList7 = this.d;
                ArrayList arrayList8 = this.e;
                x81 x81Var2 = this.f;
                t81Var2.getMessagesController().o4(arrayList6, true);
                t81Var2.getMessagesController().h4(arrayList7, true);
                boolean z3 = false;
                m81 m81Var = null;
                int i3 = 0;
                while (i3 < arrayList8.size()) {
                    m81 m81Var2 = (m81) arrayList8.get(i3);
                    if (t81Var2.getMessagesController().f2(m81Var2.a) == null) {
                        m81Var2.a = Long.MAX_VALUE;
                        if (m81Var != null) {
                            SparseArray sparseArray = m81Var.d;
                            int i4 = 0;
                            while (true) {
                                SparseArray sparseArray2 = m81Var2.d;
                                if (i4 < sparseArray2.size()) {
                                    int keyAt = sparseArray2.keyAt(i4);
                                    n81 n81Var2 = (n81) sparseArray2.valueAt(i4);
                                    n81 n81Var3 = (n81) sparseArray.get(keyAt, z3);
                                    if (n81Var3 == null) {
                                        n81Var = new n81();
                                        sparseArray.put(keyAt, n81Var);
                                    } else {
                                        n81Var = n81Var3;
                                    }
                                    n81Var2.getClass();
                                    n81Var.a += n81Var2.a;
                                    m81Var.c += n81Var2.a;
                                    n81Var.b.addAll(n81Var2.b);
                                    i4++;
                                    z2 = z2;
                                    z3 = false;
                                } else {
                                    boolean z4 = z2;
                                    m81Var.b += m81Var2.b;
                                    arrayList8.remove(i3);
                                    i3--;
                                    z = z4 ? 1 : 0;
                                    r15 = z4;
                                }
                            }
                        } else {
                            r15 = z2;
                            m81Var = m81Var2;
                            z = false;
                        }
                        if (z) {
                            Collections.sort(arrayList8, new ua((byte) 12));
                        }
                    } else {
                        r15 = z2;
                    }
                    i3 += r15;
                    z2 = r15;
                    z3 = false;
                }
                boolean z5 = z2;
                x81Var2.b = arrayList8;
                LongSparseArray longSparseArray = x81Var2.c;
                longSparseArray.clear();
                int size = arrayList8.size();
                int i5 = 0;
                while (i5 < size) {
                    Object obj = arrayList8.get(i5);
                    i5++;
                    m81 m81Var3 = (m81) obj;
                    longSparseArray.put(m81Var3.a, m81Var3);
                }
                if (!t81.l0) {
                    t81Var2.h0 = x81Var2;
                    e81 e81Var = t81Var2.Q;
                    if (e81Var != null) {
                        e81Var.setCacheModel(x81Var2);
                    }
                    t81Var2.I0(z5);
                    t81Var2.G0();
                    if (t81Var2.b0 != null && !t81Var2.O && System.currentTimeMillis() - t81Var2.e0 > 120) {
                        g81 g81Var = t81Var2.b0;
                        long j = t81Var2.K;
                        boolean z6 = j > 0;
                        long j2 = t81Var2.L;
                        float f = 0.0f;
                        float f2 = j2 <= 0 ? 0.0f : j / j2;
                        if (t81Var2.M > 0 && j2 > 0) {
                            f = (j2 - r8) / j2;
                        }
                        g81Var.b(f2, f, z6);
                        break;
                    }
                }
                break;
        }
    }
}
