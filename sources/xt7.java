// default package

import android.util.SparseArray;
import java.util.ArrayList;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final /* synthetic */ class xt7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fu7 b;
    public final /* synthetic */ LongSparseIntArray c;
    public final /* synthetic */ ArrayList d;

    public /* synthetic */ xt7(fu7 fu7Var, LongSparseIntArray longSparseIntArray, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = fu7Var;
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
        boolean u2;
        ArrayList arrayList;
        am6 am6Var;
        ArrayList arrayList2;
        ArrayList arrayList3;
        am6 am6Var2;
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
                fu7 fu7Var = this.b;
                am6 am6Var3 = fu7Var.c;
                ArrayList arrayList6 = fu7Var.b;
                am6 am6Var4 = fu7Var.r;
                ArrayList arrayList7 = fu7Var.a;
                am6 am6Var5 = fu7Var.f;
                int i4 = fu7Var.J;
                fu7Var.getAccountInstance().d();
                int i5 = 0;
                while (i5 < longSparseIntArray.size()) {
                    long keyAt = longSparseIntArray.keyAt(i5);
                    Integer num3 = (Integer) am6Var5.f(keyAt);
                    int i6 = longSparseIntArray.get(keyAt);
                    if (uh3.y(keyAt)) {
                        TLRPC.Chat M0 = fu7Var.getMessagesController().M0(Long.valueOf(-keyAt));
                        int i7 = (M0 == null || M0.min || ne2.r0(M0) || ne2.Y(M0)) ? 0 : i6;
                        if (M0 != null) {
                            z = M0.forum;
                            i = i7;
                            if (z) {
                                int o = fu7Var.o(keyAt, 0L);
                                if (o == -1) {
                                    j = 0;
                                    z2 = fu7Var.x(keyAt, null, false, false);
                                } else {
                                    j = 0;
                                    if (o == 2) {
                                        z2 = false;
                                    }
                                }
                                if (fu7Var.L && !z2 && (num = (Integer) am6Var4.f(keyAt)) != null && num.intValue() != 0) {
                                    i = num.intValue();
                                    z2 = true;
                                }
                                if (i == 0) {
                                    fu7Var.e.l(keyAt);
                                }
                                if (i < 0) {
                                    if (num3 != null) {
                                        i = num3.intValue() + i;
                                    }
                                    arrayList = arrayList6;
                                    am6Var = am6Var4;
                                    arrayList2 = arrayList7;
                                    i5++;
                                    arrayList7 = arrayList2;
                                    arrayList6 = arrayList;
                                    am6Var4 = am6Var;
                                }
                                if ((!z2 || i == 0) && num3 != null) {
                                    u2 = fu7Var.getMessagesController().u2(keyAt);
                                    int i8 = fu7Var.J;
                                    if (u2) {
                                        fu7Var.J = i8 - (num3.intValue() > 0 ? 1 : 0);
                                    } else {
                                        fu7Var.J = i8 - num3.intValue();
                                    }
                                }
                                if (i == 0) {
                                    am6Var5.l(keyAt);
                                    am6Var4.l(keyAt);
                                    int i9 = 0;
                                    while (i9 < arrayList7.size()) {
                                        t87 t87Var = (t87) arrayList7.get(i9);
                                        TLRPC.Message message = t87Var.k;
                                        if (message.from_scheduled || t87.B0(message) != keyAt || t87Var.J) {
                                            arrayList3 = arrayList6;
                                            am6Var2 = am6Var4;
                                            arrayList4 = arrayList7;
                                        } else {
                                            if (fu7.y(t87Var)) {
                                                fu7Var.K--;
                                            }
                                            arrayList7.remove(i9);
                                            i9--;
                                            arrayList6.remove(t87Var);
                                            arrayList3 = arrayList6;
                                            am6Var2 = am6Var4;
                                            long j3 = t87Var.k.peer_id.channel_id;
                                            long j4 = j3 != j ? -j3 : j;
                                            SparseArray sparseArray = (SparseArray) am6Var3.f(j4);
                                            arrayList4 = arrayList7;
                                            if (sparseArray != null) {
                                                sparseArray.remove(t87Var.e1());
                                                if (sparseArray.size() == 0) {
                                                    am6Var3.l(j4);
                                                }
                                            }
                                            arrayList5.add(t87Var);
                                        }
                                        i9++;
                                        arrayList7 = arrayList4;
                                        arrayList6 = arrayList3;
                                        am6Var4 = am6Var2;
                                    }
                                    arrayList = arrayList6;
                                    am6Var = am6Var4;
                                    arrayList2 = arrayList7;
                                    i5++;
                                    arrayList7 = arrayList2;
                                    arrayList6 = arrayList;
                                    am6Var4 = am6Var;
                                } else {
                                    arrayList = arrayList6;
                                    am6Var = am6Var4;
                                    arrayList2 = arrayList7;
                                    if (z2) {
                                        if (!fu7Var.getMessagesController().n2(keyAt)) {
                                            boolean u22 = fu7Var.getMessagesController().u2(keyAt);
                                            int i10 = fu7Var.J;
                                            if (u22) {
                                                fu7Var.J = i10 + (i > 0 ? 1 : 0);
                                            } else {
                                                fu7Var.J = i10 + i;
                                            }
                                        }
                                        am6Var5.k(keyAt, Integer.valueOf(i));
                                    }
                                    i5++;
                                    arrayList7 = arrayList2;
                                    arrayList6 = arrayList;
                                    am6Var4 = am6Var;
                                }
                            } else {
                                j = 0;
                            }
                            z2 = true;
                            if (fu7Var.L) {
                                i = num.intValue();
                                z2 = true;
                            }
                            if (i == 0) {
                            }
                            if (i < 0) {
                            }
                            if (!z2) {
                            }
                            u2 = fu7Var.getMessagesController().u2(keyAt);
                            int i82 = fu7Var.J;
                            if (u2) {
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
                    if (fu7Var.L) {
                    }
                    if (i == 0) {
                    }
                    if (i < 0) {
                    }
                    if (!z2) {
                    }
                    u2 = fu7Var.getMessagesController().u2(keyAt);
                    int i822 = fu7Var.J;
                    if (u2) {
                    }
                    if (i == 0) {
                    }
                }
                ArrayList arrayList8 = arrayList6;
                if (!arrayList5.isEmpty()) {
                    ol.d3(new ut7(fu7Var, arrayList5, (byte) 3));
                }
                if (i4 != fu7Var.J) {
                    if (fu7Var.L) {
                        fu7Var.Q(fu7Var.M > fu7Var.getConnectionsManager().getCurrentTime());
                    } else {
                        arrayList8.clear();
                        fu7Var.Z(fu7Var.L);
                    }
                    ol.d3(new yt7(fu7Var, am6Var5.m(), (byte) 2));
                }
                fu7Var.L = false;
                if (fu7Var.S) {
                    fu7Var.S(fu7Var.t());
                    break;
                }
                break;
            default:
                fu7 fu7Var2 = this.b;
                ArrayList arrayList9 = fu7Var2.b;
                am6 am6Var6 = fu7Var2.c;
                ArrayList arrayList10 = fu7Var2.a;
                am6 am6Var7 = fu7Var2.f;
                int i11 = fu7Var2.J;
                fu7Var2.getAccountInstance().d();
                Integer num4 = 0;
                int i12 = 0;
                while (i12 < longSparseIntArray.size()) {
                    long keyAt2 = longSparseIntArray.keyAt(i12);
                    long j5 = -keyAt2;
                    long j6 = longSparseIntArray.get(keyAt2);
                    Integer num5 = (Integer) am6Var7.f(j5);
                    Integer num6 = num5 == null ? num4 : num5;
                    Integer num7 = num4;
                    Integer num8 = num6;
                    int i13 = 0;
                    while (i13 < arrayList10.size()) {
                        t87 t87Var2 = (t87) arrayList10.get(i13);
                        int i14 = i13;
                        if (t87.B0(t87Var2.k) == j5) {
                            i2 = i12;
                            j2 = j6;
                            if (t87Var2.e1() <= j2) {
                                SparseArray sparseArray2 = (SparseArray) am6Var6.f(j5);
                                if (sparseArray2 != null) {
                                    sparseArray2.remove(t87Var2.e1());
                                    if (sparseArray2.size() == 0) {
                                        am6Var6.l(j5);
                                    }
                                }
                                arrayList9.remove(t87Var2);
                                arrayList10.remove(t87Var2);
                                i3 = i14 - 1;
                                if (fu7.y(t87Var2)) {
                                    fu7Var2.K--;
                                }
                                arrayList5.add(t87Var2);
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
                        fu7Var2.e.l(j5);
                        num2 = num7;
                    } else {
                        num2 = num8;
                    }
                    if (!num2.equals(num6)) {
                        if (!fu7Var2.getMessagesController().n2(j5)) {
                            boolean u23 = fu7Var2.getMessagesController().u2(j5);
                            int i16 = fu7Var2.J;
                            if (u23) {
                                int i17 = i16 - (num6.intValue() > 0 ? 1 : 0);
                                fu7Var2.J = i17;
                                fu7Var2.J = i17 + (num2.intValue() > 0 ? 1 : 0);
                            } else {
                                int intValue = i16 - num6.intValue();
                                fu7Var2.J = intValue;
                                fu7Var2.J = num2.intValue() + intValue;
                            }
                        }
                        am6Var7.k(j5, num2);
                    }
                    if (num2.intValue() == 0) {
                        am6Var7.l(j5);
                        fu7Var2.r.l(j5);
                    }
                    i12 = i15 + 1;
                    num4 = num7;
                }
                if (arrayList5.isEmpty()) {
                    ol.d3(new ut7(fu7Var2, arrayList5, (byte) 4));
                }
                if (i11 != fu7Var2.J) {
                    if (fu7Var2.L) {
                        fu7Var2.Q(fu7Var2.M > fu7Var2.getConnectionsManager().getCurrentTime());
                    } else {
                        arrayList9.clear();
                        fu7Var2.Z(fu7Var2.L);
                    }
                    ol.d3(new yt7(fu7Var2, am6Var7.m(), (byte) 3));
                }
                fu7Var2.L = false;
                if (fu7Var2.S) {
                    fu7Var2.S(fu7Var2.t());
                    break;
                }
                break;
        }
    }
}
