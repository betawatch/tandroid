// default package

import android.util.SparseArray;
import java.util.ArrayList;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class wy7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dz7 b;
    public final /* synthetic */ LongSparseIntArray c;
    public final /* synthetic */ ArrayList d;

    public /* synthetic */ wy7(dz7 dz7Var, LongSparseIntArray longSparseIntArray, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = dz7Var;
        this.c = longSparseIntArray;
        this.d = arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x01ff A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0228 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:120:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01df  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        boolean z;
        long j;
        boolean z2;
        boolean z22;
        ArrayList arrayList;
        sp6 sp6Var;
        ArrayList arrayList2;
        ArrayList arrayList3;
        sp6 sp6Var2;
        ArrayList arrayList4;
        Integer num;
        Integer num2;
        int i2;
        long j2;
        int i3;
        byte b = this.a;
        ArrayList arrayList5 = this.d;
        LongSparseIntArray longSparseIntArray = this.c;
        switch (b) {
            case 0:
                dz7 dz7Var = this.b;
                sp6 sp6Var3 = dz7Var.c;
                ArrayList arrayList6 = dz7Var.b;
                sp6 sp6Var4 = dz7Var.r;
                ArrayList arrayList7 = dz7Var.a;
                sp6 sp6Var5 = dz7Var.f;
                int i4 = dz7Var.M;
                dz7Var.getAccountInstance().d();
                int i5 = 0;
                while (i5 < longSparseIntArray.size()) {
                    long keyAt = longSparseIntArray.keyAt(i5);
                    Integer num3 = (Integer) sp6Var5.f(keyAt);
                    int i6 = longSparseIntArray.get(keyAt);
                    if (gj3.y(keyAt)) {
                        bxb O0 = dz7Var.getMessagesController().O0(Long.valueOf(-keyAt));
                        int i7 = (O0 == null || O0.min || qe2.r0(O0) || qe2.Y(O0)) ? 0 : i6;
                        if (O0 != null) {
                            z = O0.forum;
                            i = i7;
                            if (z) {
                                int o = dz7Var.o(keyAt, 0L);
                                if (o == -1) {
                                    j = 0;
                                    z2 = dz7Var.x(keyAt, null, false, false);
                                } else {
                                    j = 0;
                                    if (o == 2) {
                                        z2 = false;
                                    }
                                }
                                if (dz7Var.O && !z2 && (num = (Integer) sp6Var4.f(keyAt)) != null && num.intValue() != 0) {
                                    i = num.intValue();
                                    z2 = true;
                                }
                                if (i == 0) {
                                    dz7Var.e.l(keyAt);
                                }
                                if (i < 0) {
                                    if (num3 != null) {
                                        i = num3.intValue() + i;
                                    }
                                    arrayList = arrayList6;
                                    sp6Var = sp6Var4;
                                    arrayList2 = arrayList7;
                                    i5++;
                                    arrayList7 = arrayList2;
                                    arrayList6 = arrayList;
                                    sp6Var4 = sp6Var;
                                }
                                if ((!z2 || i == 0) && num3 != null) {
                                    z22 = dz7Var.getMessagesController().z2(keyAt);
                                    int i8 = dz7Var.M;
                                    if (z22) {
                                        dz7Var.M = i8 - (num3.intValue() > 0 ? 1 : 0);
                                    } else {
                                        dz7Var.M = i8 - num3.intValue();
                                    }
                                }
                                if (i == 0) {
                                    sp6Var5.l(keyAt);
                                    sp6Var4.l(keyAt);
                                    int i9 = 0;
                                    while (i9 < arrayList7.size()) {
                                        dc7 dc7Var = (dc7) arrayList7.get(i9);
                                        TLRPC.Message message = dc7Var.k;
                                        if (message.from_scheduled || dc7.E0(message) != keyAt || dc7Var.J) {
                                            arrayList3 = arrayList6;
                                            sp6Var2 = sp6Var4;
                                            arrayList4 = arrayList7;
                                        } else {
                                            if (dz7.y(dc7Var)) {
                                                dz7Var.N--;
                                            }
                                            arrayList7.remove(i9);
                                            i9--;
                                            arrayList6.remove(dc7Var);
                                            arrayList3 = arrayList6;
                                            sp6Var2 = sp6Var4;
                                            long j3 = dc7Var.k.peer_id.channel_id;
                                            long j4 = j3 != j ? -j3 : j;
                                            SparseArray sparseArray = (SparseArray) sp6Var3.f(j4);
                                            arrayList4 = arrayList7;
                                            if (sparseArray != null) {
                                                sparseArray.remove(dc7Var.j1());
                                                if (sparseArray.size() == 0) {
                                                    sp6Var3.l(j4);
                                                }
                                            }
                                            arrayList5.add(dc7Var);
                                        }
                                        i9++;
                                        arrayList7 = arrayList4;
                                        arrayList6 = arrayList3;
                                        sp6Var4 = sp6Var2;
                                    }
                                    arrayList = arrayList6;
                                    sp6Var = sp6Var4;
                                    arrayList2 = arrayList7;
                                    i5++;
                                    arrayList7 = arrayList2;
                                    arrayList6 = arrayList;
                                    sp6Var4 = sp6Var;
                                } else {
                                    arrayList = arrayList6;
                                    sp6Var = sp6Var4;
                                    arrayList2 = arrayList7;
                                    if (z2) {
                                        if (!dz7Var.getMessagesController().r2(keyAt)) {
                                            boolean z23 = dz7Var.getMessagesController().z2(keyAt);
                                            int i10 = dz7Var.M;
                                            if (z23) {
                                                dz7Var.M = i10 + (i > 0 ? 1 : 0);
                                            } else {
                                                dz7Var.M = i10 + i;
                                            }
                                        }
                                        sp6Var5.k(keyAt, Integer.valueOf(i));
                                    }
                                    i5++;
                                    arrayList7 = arrayList2;
                                    arrayList6 = arrayList;
                                    sp6Var4 = sp6Var;
                                }
                            } else {
                                j = 0;
                            }
                            z2 = true;
                            if (dz7Var.O) {
                                i = num.intValue();
                                z2 = true;
                            }
                            if (i == 0) {
                            }
                            if (i < 0) {
                            }
                            if (!z2) {
                            }
                            z22 = dz7Var.getMessagesController().z2(keyAt);
                            int i82 = dz7Var.M;
                            if (z22) {
                            }
                            if (i == 0) {
                            }
                        } else {
                            i = i7;
                        }
                    } else {
                        i = i6;
                    }
                    z = false;
                    if (z) {
                    }
                    z2 = true;
                    if (dz7Var.O) {
                    }
                    if (i == 0) {
                    }
                    if (i < 0) {
                    }
                    if (!z2) {
                    }
                    z22 = dz7Var.getMessagesController().z2(keyAt);
                    int i822 = dz7Var.M;
                    if (z22) {
                    }
                    if (i == 0) {
                    }
                }
                ArrayList arrayList8 = arrayList6;
                if (!arrayList5.isEmpty()) {
                    nm.h3(new ty7(dz7Var, arrayList5, (byte) 3));
                }
                if (i4 != dz7Var.M) {
                    if (dz7Var.O) {
                        dz7Var.Q(dz7Var.P > dz7Var.getConnectionsManager().getCurrentTime());
                    } else {
                        arrayList8.clear();
                        dz7Var.Z(dz7Var.O);
                    }
                    nm.h3(new xy7(dz7Var, sp6Var5.m(), (byte) 2));
                }
                dz7Var.O = false;
                if (dz7Var.V) {
                    dz7Var.S(dz7Var.t());
                    break;
                }
                break;
            default:
                dz7 dz7Var2 = this.b;
                ArrayList arrayList9 = dz7Var2.b;
                sp6 sp6Var6 = dz7Var2.c;
                ArrayList arrayList10 = dz7Var2.a;
                sp6 sp6Var7 = dz7Var2.f;
                int i11 = dz7Var2.M;
                dz7Var2.getAccountInstance().d();
                Integer num4 = 0;
                int i12 = 0;
                while (i12 < longSparseIntArray.size()) {
                    long keyAt2 = longSparseIntArray.keyAt(i12);
                    long j5 = -keyAt2;
                    long j6 = longSparseIntArray.get(keyAt2);
                    Integer num5 = (Integer) sp6Var7.f(j5);
                    Integer num6 = num5 == null ? num4 : num5;
                    Integer num7 = num4;
                    Integer num8 = num6;
                    int i13 = 0;
                    while (i13 < arrayList10.size()) {
                        dc7 dc7Var2 = (dc7) arrayList10.get(i13);
                        int i14 = i13;
                        if (dc7.E0(dc7Var2.k) == j5) {
                            i2 = i12;
                            j2 = j6;
                            if (dc7Var2.j1() <= j2) {
                                SparseArray sparseArray2 = (SparseArray) sp6Var6.f(j5);
                                if (sparseArray2 != null) {
                                    sparseArray2.remove(dc7Var2.j1());
                                    if (sparseArray2.size() == 0) {
                                        sp6Var6.l(j5);
                                    }
                                }
                                arrayList9.remove(dc7Var2);
                                arrayList10.remove(dc7Var2);
                                i3 = i14 - 1;
                                if (dz7.y(dc7Var2)) {
                                    dz7Var2.N--;
                                }
                                arrayList5.add(dc7Var2);
                                num8 = Integer.valueOf(num8.intValue() - 1);
                                i13 = i3 + 1;
                                i12 = i2;
                                j6 = j2;
                            }
                        } else {
                            i2 = i12;
                            j2 = j6;
                        }
                        i3 = i14;
                        i13 = i3 + 1;
                        i12 = i2;
                        j6 = j2;
                    }
                    int i15 = i12;
                    if (num8.intValue() <= 0) {
                        dz7Var2.e.l(j5);
                        num2 = num7;
                    } else {
                        num2 = num8;
                    }
                    if (!num2.equals(num6)) {
                        if (!dz7Var2.getMessagesController().r2(j5)) {
                            boolean z24 = dz7Var2.getMessagesController().z2(j5);
                            int i16 = dz7Var2.M;
                            if (z24) {
                                int i17 = i16 - (num6.intValue() > 0 ? 1 : 0);
                                dz7Var2.M = i17;
                                dz7Var2.M = i17 + (num2.intValue() > 0 ? 1 : 0);
                            } else {
                                int intValue = i16 - num6.intValue();
                                dz7Var2.M = intValue;
                                dz7Var2.M = num2.intValue() + intValue;
                            }
                        }
                        sp6Var7.k(j5, num2);
                    }
                    if (num2.intValue() == 0) {
                        sp6Var7.l(j5);
                        dz7Var2.r.l(j5);
                    }
                    i12 = i15 + 1;
                    num4 = num7;
                }
                if (arrayList5.isEmpty()) {
                    nm.h3(new ty7(dz7Var2, arrayList5, (byte) 4));
                }
                if (i11 != dz7Var2.M) {
                    if (dz7Var2.O) {
                        dz7Var2.Q(dz7Var2.P > dz7Var2.getConnectionsManager().getCurrentTime());
                    } else {
                        arrayList9.clear();
                        dz7Var2.Z(dz7Var2.O);
                    }
                    nm.h3(new xy7(dz7Var2, sp6Var7.m(), (byte) 3));
                }
                dz7Var2.O = false;
                if (dz7Var2.V) {
                    dz7Var2.S(dz7Var2.t());
                    break;
                }
                break;
        }
    }
}
