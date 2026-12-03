// default package

import android.util.SparseArray;
import java.util.ArrayList;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class wt7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eu7 b;
    public final /* synthetic */ LongSparseIntArray c;
    public final /* synthetic */ ArrayList d;

    public /* synthetic */ wt7(eu7 eu7Var, LongSparseIntArray longSparseIntArray, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = eu7Var;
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
        zl6 zl6Var;
        ArrayList arrayList2;
        ArrayList arrayList3;
        zl6 zl6Var2;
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
                eu7 eu7Var = this.b;
                zl6 zl6Var3 = eu7Var.c;
                ArrayList arrayList6 = eu7Var.b;
                zl6 zl6Var4 = eu7Var.r;
                ArrayList arrayList7 = eu7Var.a;
                zl6 zl6Var5 = eu7Var.f;
                int i4 = eu7Var.J;
                eu7Var.getAccountInstance().d();
                int i5 = 0;
                while (i5 < longSparseIntArray.size()) {
                    long keyAt = longSparseIntArray.keyAt(i5);
                    Integer num3 = (Integer) zl6Var5.f(keyAt);
                    int i6 = longSparseIntArray.get(keyAt);
                    if (uh3.y(keyAt)) {
                        TLRPC.Chat M0 = eu7Var.getMessagesController().M0(Long.valueOf(-keyAt));
                        int i7 = (M0 == null || M0.min || ne2.r0(M0) || ne2.Y(M0)) ? 0 : i6;
                        if (M0 != null) {
                            z = M0.forum;
                            i = i7;
                            if (z) {
                                int o = eu7Var.o(keyAt, 0L);
                                if (o == -1) {
                                    j = 0;
                                    z2 = eu7Var.x(keyAt, null, false, false);
                                } else {
                                    j = 0;
                                    if (o == 2) {
                                        z2 = false;
                                    }
                                }
                                if (eu7Var.L && !z2 && (num = (Integer) zl6Var4.f(keyAt)) != null && num.intValue() != 0) {
                                    i = num.intValue();
                                    z2 = true;
                                }
                                if (i == 0) {
                                    eu7Var.e.l(keyAt);
                                }
                                if (i < 0) {
                                    if (num3 != null) {
                                        i = num3.intValue() + i;
                                    }
                                    arrayList = arrayList6;
                                    zl6Var = zl6Var4;
                                    arrayList2 = arrayList7;
                                    i5++;
                                    arrayList7 = arrayList2;
                                    arrayList6 = arrayList;
                                    zl6Var4 = zl6Var;
                                }
                                if ((!z2 || i == 0) && num3 != null) {
                                    u2 = eu7Var.getMessagesController().u2(keyAt);
                                    int i8 = eu7Var.J;
                                    if (u2) {
                                        eu7Var.J = i8 - (num3.intValue() > 0 ? 1 : 0);
                                    } else {
                                        eu7Var.J = i8 - num3.intValue();
                                    }
                                }
                                if (i == 0) {
                                    zl6Var5.l(keyAt);
                                    zl6Var4.l(keyAt);
                                    int i9 = 0;
                                    while (i9 < arrayList7.size()) {
                                        s87 s87Var = (s87) arrayList7.get(i9);
                                        TLRPC.Message message = s87Var.k;
                                        if (message.from_scheduled || s87.B0(message) != keyAt || s87Var.J) {
                                            arrayList3 = arrayList6;
                                            zl6Var2 = zl6Var4;
                                            arrayList4 = arrayList7;
                                        } else {
                                            if (eu7.y(s87Var)) {
                                                eu7Var.K--;
                                            }
                                            arrayList7.remove(i9);
                                            i9--;
                                            arrayList6.remove(s87Var);
                                            arrayList3 = arrayList6;
                                            zl6Var2 = zl6Var4;
                                            long j3 = s87Var.k.peer_id.channel_id;
                                            long j4 = j3 != j ? -j3 : j;
                                            SparseArray sparseArray = (SparseArray) zl6Var3.f(j4);
                                            arrayList4 = arrayList7;
                                            if (sparseArray != null) {
                                                sparseArray.remove(s87Var.e1());
                                                if (sparseArray.size() == 0) {
                                                    zl6Var3.l(j4);
                                                }
                                            }
                                            arrayList5.add(s87Var);
                                        }
                                        i9++;
                                        arrayList7 = arrayList4;
                                        arrayList6 = arrayList3;
                                        zl6Var4 = zl6Var2;
                                    }
                                    arrayList = arrayList6;
                                    zl6Var = zl6Var4;
                                    arrayList2 = arrayList7;
                                    i5++;
                                    arrayList7 = arrayList2;
                                    arrayList6 = arrayList;
                                    zl6Var4 = zl6Var;
                                } else {
                                    arrayList = arrayList6;
                                    zl6Var = zl6Var4;
                                    arrayList2 = arrayList7;
                                    if (z2) {
                                        if (!eu7Var.getMessagesController().n2(keyAt)) {
                                            boolean u22 = eu7Var.getMessagesController().u2(keyAt);
                                            int i10 = eu7Var.J;
                                            if (u22) {
                                                eu7Var.J = i10 + (i > 0 ? 1 : 0);
                                            } else {
                                                eu7Var.J = i10 + i;
                                            }
                                        }
                                        zl6Var5.k(keyAt, Integer.valueOf(i));
                                    }
                                    i5++;
                                    arrayList7 = arrayList2;
                                    arrayList6 = arrayList;
                                    zl6Var4 = zl6Var;
                                }
                            } else {
                                j = 0;
                            }
                            z2 = true;
                            if (eu7Var.L) {
                                i = num.intValue();
                                z2 = true;
                            }
                            if (i == 0) {
                            }
                            if (i < 0) {
                            }
                            if (!z2) {
                            }
                            u2 = eu7Var.getMessagesController().u2(keyAt);
                            int i82 = eu7Var.J;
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
                    if (eu7Var.L) {
                    }
                    if (i == 0) {
                    }
                    if (i < 0) {
                    }
                    if (!z2) {
                    }
                    u2 = eu7Var.getMessagesController().u2(keyAt);
                    int i822 = eu7Var.J;
                    if (u2) {
                    }
                    if (i == 0) {
                    }
                }
                ArrayList arrayList8 = arrayList6;
                if (!arrayList5.isEmpty()) {
                    ol.d3(new tt7(eu7Var, arrayList5, (byte) 3));
                }
                if (i4 != eu7Var.J) {
                    if (eu7Var.L) {
                        eu7Var.Q(eu7Var.M > eu7Var.getConnectionsManager().getCurrentTime());
                    } else {
                        arrayList8.clear();
                        eu7Var.Z(eu7Var.L);
                    }
                    ol.d3(new xt7(eu7Var, zl6Var5.m(), (byte) 2));
                }
                eu7Var.L = false;
                if (eu7Var.S) {
                    eu7Var.S(eu7Var.t());
                    break;
                }
                break;
            default:
                eu7 eu7Var2 = this.b;
                ArrayList arrayList9 = eu7Var2.b;
                zl6 zl6Var6 = eu7Var2.c;
                ArrayList arrayList10 = eu7Var2.a;
                zl6 zl6Var7 = eu7Var2.f;
                int i11 = eu7Var2.J;
                eu7Var2.getAccountInstance().d();
                Integer num4 = 0;
                int i12 = 0;
                while (i12 < longSparseIntArray.size()) {
                    long keyAt2 = longSparseIntArray.keyAt(i12);
                    long j5 = -keyAt2;
                    long j6 = longSparseIntArray.get(keyAt2);
                    Integer num5 = (Integer) zl6Var7.f(j5);
                    Integer num6 = num5 == null ? num4 : num5;
                    Integer num7 = num4;
                    Integer num8 = num6;
                    int i13 = 0;
                    while (i13 < arrayList10.size()) {
                        s87 s87Var2 = (s87) arrayList10.get(i13);
                        int i14 = i13;
                        if (s87.B0(s87Var2.k) == j5) {
                            i2 = i12;
                            j2 = j6;
                            if (s87Var2.e1() <= j2) {
                                SparseArray sparseArray2 = (SparseArray) zl6Var6.f(j5);
                                if (sparseArray2 != null) {
                                    sparseArray2.remove(s87Var2.e1());
                                    if (sparseArray2.size() == 0) {
                                        zl6Var6.l(j5);
                                    }
                                }
                                arrayList9.remove(s87Var2);
                                arrayList10.remove(s87Var2);
                                i3 = i14 - 1;
                                if (eu7.y(s87Var2)) {
                                    eu7Var2.K--;
                                }
                                arrayList5.add(s87Var2);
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
                        eu7Var2.e.l(j5);
                        num2 = num7;
                    } else {
                        num2 = num8;
                    }
                    if (!num2.equals(num6)) {
                        if (!eu7Var2.getMessagesController().n2(j5)) {
                            boolean u23 = eu7Var2.getMessagesController().u2(j5);
                            int i16 = eu7Var2.J;
                            if (u23) {
                                int i17 = i16 - (num6.intValue() > 0 ? 1 : 0);
                                eu7Var2.J = i17;
                                eu7Var2.J = i17 + (num2.intValue() > 0 ? 1 : 0);
                            } else {
                                int intValue = i16 - num6.intValue();
                                eu7Var2.J = intValue;
                                eu7Var2.J = num2.intValue() + intValue;
                            }
                        }
                        zl6Var7.k(j5, num2);
                    }
                    if (num2.intValue() == 0) {
                        zl6Var7.l(j5);
                        eu7Var2.r.l(j5);
                    }
                    i12 = i15 + 1;
                    num4 = num7;
                }
                if (arrayList5.isEmpty()) {
                    ol.d3(new tt7(eu7Var2, arrayList5, (byte) 4));
                }
                if (i11 != eu7Var2.J) {
                    if (eu7Var2.L) {
                        eu7Var2.Q(eu7Var2.M > eu7Var2.getConnectionsManager().getCurrentTime());
                    } else {
                        arrayList9.clear();
                        eu7Var2.Z(eu7Var2.L);
                    }
                    ol.d3(new xt7(eu7Var2, zl6Var7.m(), (byte) 3));
                }
                eu7Var2.L = false;
                if (eu7Var2.S) {
                    eu7Var2.S(eu7Var2.t());
                    break;
                }
                break;
        }
    }
}
