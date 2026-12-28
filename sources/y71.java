// default package

import android.text.TextUtils;
import android.util.LongSparseArray;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Collections;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y71 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s81 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ ArrayList e;
    public final /* synthetic */ w81 f;

    public /* synthetic */ y71(s81 s81Var, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, w81 w81Var, byte b) {
        this.a = b;
        this.b = s81Var;
        this.c = arrayList;
        this.d = arrayList2;
        this.e = arrayList3;
        this.f = w81Var;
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
        m81 m81Var;
        boolean z2 = true;
        switch (this.a) {
            case 0:
                s81 s81Var = this.b;
                ArrayList arrayList = this.c;
                ArrayList arrayList2 = this.d;
                ArrayList arrayList3 = this.e;
                w81 w81Var = this.f;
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
                        s81Var.getMessagesStorage().n0(arrayList, arrayList4, false);
                    } catch (Exception e2) {
                        e = e2;
                        tg4.g(e, true);
                        if (!arrayList2.isEmpty()) {
                        }
                        i2 = i;
                        while (i2 < arrayList3.size()) {
                        }
                        Collections.sort(arrayList3, new ua((byte) 12));
                        nm.h3(new y71(s81Var, arrayList4, arrayList5, arrayList3, w81Var, (byte) 1));
                        return;
                    }
                }
                if (!arrayList2.isEmpty()) {
                    try {
                        s81Var.getMessagesStorage().S(TextUtils.join(",", arrayList2), arrayList5);
                    } catch (Exception e3) {
                        tg4.g(e3, true);
                    }
                }
                i2 = i;
                while (i2 < arrayList3.size()) {
                    if (((l81) arrayList3.get(i2)).c <= 0) {
                        arrayList3.remove(i2);
                        i2--;
                    }
                    i2++;
                }
                Collections.sort(arrayList3, new ua((byte) 12));
                nm.h3(new y71(s81Var, arrayList4, arrayList5, arrayList3, w81Var, (byte) 1));
            default:
                s81 s81Var2 = this.b;
                ArrayList arrayList6 = this.c;
                ArrayList arrayList7 = this.d;
                ArrayList arrayList8 = this.e;
                w81 w81Var2 = this.f;
                s81Var2.getMessagesController().q4(arrayList6, true);
                s81Var2.getMessagesController().j4(arrayList7, true);
                boolean z3 = false;
                l81 l81Var = null;
                int i3 = 0;
                while (i3 < arrayList8.size()) {
                    l81 l81Var2 = (l81) arrayList8.get(i3);
                    if (s81Var2.getMessagesController().f2(l81Var2.a) == null) {
                        l81Var2.a = Long.MAX_VALUE;
                        if (l81Var != null) {
                            SparseArray sparseArray = l81Var.d;
                            int i4 = 0;
                            while (true) {
                                SparseArray sparseArray2 = l81Var2.d;
                                if (i4 < sparseArray2.size()) {
                                    int keyAt = sparseArray2.keyAt(i4);
                                    m81 m81Var2 = (m81) sparseArray2.valueAt(i4);
                                    m81 m81Var3 = (m81) sparseArray.get(keyAt, z3);
                                    if (m81Var3 == null) {
                                        m81Var = new m81();
                                        sparseArray.put(keyAt, m81Var);
                                    } else {
                                        m81Var = m81Var3;
                                    }
                                    m81Var2.getClass();
                                    m81Var.a += m81Var2.a;
                                    l81Var.c += m81Var2.a;
                                    m81Var.b.addAll(m81Var2.b);
                                    i4++;
                                    z2 = z2;
                                    z3 = false;
                                } else {
                                    boolean z4 = z2;
                                    l81Var.b += l81Var2.b;
                                    arrayList8.remove(i3);
                                    i3--;
                                    z = z4 ? 1 : 0;
                                    r15 = z4;
                                }
                            }
                        } else {
                            r15 = z2;
                            l81Var = l81Var2;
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
                w81Var2.b = arrayList8;
                LongSparseArray longSparseArray = w81Var2.c;
                longSparseArray.clear();
                int size = arrayList8.size();
                int i5 = 0;
                while (i5 < size) {
                    Object obj = arrayList8.get(i5);
                    i5++;
                    l81 l81Var3 = (l81) obj;
                    longSparseArray.put(l81Var3.a, l81Var3);
                }
                if (!s81.l0) {
                    s81Var2.h0 = w81Var2;
                    d81 d81Var = s81Var2.Q;
                    if (d81Var != null) {
                        d81Var.setCacheModel(w81Var2);
                    }
                    s81Var2.I0(z5);
                    s81Var2.G0();
                    if (s81Var2.b0 != null && !s81Var2.O && System.currentTimeMillis() - s81Var2.e0 > 120) {
                        f81 f81Var = s81Var2.b0;
                        long j = s81Var2.K;
                        boolean z6 = j > 0;
                        long j2 = s81Var2.L;
                        float f = 0.0f;
                        float f2 = j2 <= 0 ? 0.0f : j / j2;
                        if (s81Var2.M > 0 && j2 > 0) {
                            f = (j2 - r8) / j2;
                        }
                        f81Var.b(f2, f, z6);
                        break;
                    }
                }
                break;
        }
    }
}
