// default package

import android.util.SparseArray;
import java.util.ArrayList;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class vq7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dr7 b;
    public final /* synthetic */ LongSparseIntArray c;
    public final /* synthetic */ ArrayList d;

    public /* synthetic */ vq7(dr7 dr7Var, LongSparseIntArray longSparseIntArray, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = dr7Var;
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
        boolean v2;
        ArrayList arrayList;
        ej6 ej6Var;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ej6 ej6Var2;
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
                dr7 dr7Var = this.b;
                ej6 ej6Var3 = dr7Var.c;
                ArrayList arrayList6 = dr7Var.b;
                ej6 ej6Var4 = dr7Var.r;
                ArrayList arrayList7 = dr7Var.a;
                ej6 ej6Var5 = dr7Var.f;
                int i4 = dr7Var.J;
                dr7Var.getAccountInstance().d();
                int i5 = 0;
                while (i5 < longSparseIntArray.size()) {
                    long keyAt = longSparseIntArray.keyAt(i5);
                    Integer num3 = (Integer) ej6Var5.f(keyAt);
                    int i6 = longSparseIntArray.get(keyAt);
                    if (fg3.y(keyAt)) {
                        TLRPC.Chat M0 = dr7Var.getMessagesController().M0(Long.valueOf(-keyAt));
                        int i7 = (M0 == null || M0.min || fd2.r0(M0) || fd2.Y(M0)) ? 0 : i6;
                        if (M0 != null) {
                            z = M0.forum;
                            i = i7;
                            if (z) {
                                int o = dr7Var.o(keyAt, 0L);
                                if (o == -1) {
                                    j = 0;
                                    z2 = dr7Var.x(keyAt, null, false, false);
                                } else {
                                    j = 0;
                                    if (o == 2) {
                                        z2 = false;
                                    }
                                }
                                if (dr7Var.L && !z2 && (num = (Integer) ej6Var4.f(keyAt)) != null && num.intValue() != 0) {
                                    i = num.intValue();
                                    z2 = true;
                                }
                                if (i == 0) {
                                    dr7Var.e.l(keyAt);
                                }
                                if (i < 0) {
                                    if (num3 != null) {
                                        i = num3.intValue() + i;
                                    }
                                    arrayList = arrayList6;
                                    ej6Var = ej6Var4;
                                    arrayList2 = arrayList7;
                                    i5++;
                                    arrayList7 = arrayList2;
                                    arrayList6 = arrayList;
                                    ej6Var4 = ej6Var;
                                }
                                if ((!z2 || i == 0) && num3 != null) {
                                    v2 = dr7Var.getMessagesController().v2(keyAt);
                                    int i8 = dr7Var.J;
                                    if (v2) {
                                        dr7Var.J = i8 - (num3.intValue() > 0 ? 1 : 0);
                                    } else {
                                        dr7Var.J = i8 - num3.intValue();
                                    }
                                }
                                if (i == 0) {
                                    ej6Var5.l(keyAt);
                                    ej6Var4.l(keyAt);
                                    int i9 = 0;
                                    while (i9 < arrayList7.size()) {
                                        y57 y57Var = (y57) arrayList7.get(i9);
                                        TLRPC.Message message = y57Var.k;
                                        if (message.from_scheduled || y57.B0(message) != keyAt || y57Var.J) {
                                            arrayList3 = arrayList6;
                                            ej6Var2 = ej6Var4;
                                            arrayList4 = arrayList7;
                                        } else {
                                            if (dr7.y(y57Var)) {
                                                dr7Var.K--;
                                            }
                                            arrayList7.remove(i9);
                                            i9--;
                                            arrayList6.remove(y57Var);
                                            arrayList3 = arrayList6;
                                            ej6Var2 = ej6Var4;
                                            long j3 = y57Var.k.peer_id.channel_id;
                                            long j4 = j3 != j ? -j3 : j;
                                            SparseArray sparseArray = (SparseArray) ej6Var3.f(j4);
                                            arrayList4 = arrayList7;
                                            if (sparseArray != null) {
                                                sparseArray.remove(y57Var.e1());
                                                if (sparseArray.size() == 0) {
                                                    ej6Var3.l(j4);
                                                }
                                            }
                                            arrayList5.add(y57Var);
                                        }
                                        i9++;
                                        arrayList7 = arrayList4;
                                        arrayList6 = arrayList3;
                                        ej6Var4 = ej6Var2;
                                    }
                                    arrayList = arrayList6;
                                    ej6Var = ej6Var4;
                                    arrayList2 = arrayList7;
                                    i5++;
                                    arrayList7 = arrayList2;
                                    arrayList6 = arrayList;
                                    ej6Var4 = ej6Var;
                                } else {
                                    arrayList = arrayList6;
                                    ej6Var = ej6Var4;
                                    arrayList2 = arrayList7;
                                    if (z2) {
                                        if (!dr7Var.getMessagesController().n2(keyAt)) {
                                            boolean v22 = dr7Var.getMessagesController().v2(keyAt);
                                            int i10 = dr7Var.J;
                                            if (v22) {
                                                dr7Var.J = i10 + (i > 0 ? 1 : 0);
                                            } else {
                                                dr7Var.J = i10 + i;
                                            }
                                        }
                                        ej6Var5.k(keyAt, Integer.valueOf(i));
                                    }
                                    i5++;
                                    arrayList7 = arrayList2;
                                    arrayList6 = arrayList;
                                    ej6Var4 = ej6Var;
                                }
                            } else {
                                j = 0;
                            }
                            z2 = true;
                            if (dr7Var.L) {
                                i = num.intValue();
                                z2 = true;
                            }
                            if (i == 0) {
                            }
                            if (i < 0) {
                            }
                            if (!z2) {
                            }
                            v2 = dr7Var.getMessagesController().v2(keyAt);
                            int i82 = dr7Var.J;
                            if (v2) {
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
                    if (dr7Var.L) {
                    }
                    if (i == 0) {
                    }
                    if (i < 0) {
                    }
                    if (!z2) {
                    }
                    v2 = dr7Var.getMessagesController().v2(keyAt);
                    int i822 = dr7Var.J;
                    if (v2) {
                    }
                    if (i == 0) {
                    }
                }
                ArrayList arrayList8 = arrayList6;
                if (!arrayList5.isEmpty()) {
                    gl.d3(new sq7(dr7Var, arrayList5, (byte) 3));
                }
                if (i4 != dr7Var.J) {
                    if (dr7Var.L) {
                        dr7Var.Q(dr7Var.M > dr7Var.getConnectionsManager().getCurrentTime());
                    } else {
                        arrayList8.clear();
                        dr7Var.Z(dr7Var.L);
                    }
                    gl.d3(new wq7(dr7Var, ej6Var5.m(), (byte) 2));
                }
                dr7Var.L = false;
                if (dr7Var.S) {
                    dr7Var.S(dr7Var.t());
                    break;
                }
                break;
            default:
                dr7 dr7Var2 = this.b;
                ArrayList arrayList9 = dr7Var2.b;
                ej6 ej6Var6 = dr7Var2.c;
                ArrayList arrayList10 = dr7Var2.a;
                ej6 ej6Var7 = dr7Var2.f;
                int i11 = dr7Var2.J;
                dr7Var2.getAccountInstance().d();
                Integer num4 = 0;
                int i12 = 0;
                while (i12 < longSparseIntArray.size()) {
                    long keyAt2 = longSparseIntArray.keyAt(i12);
                    long j5 = -keyAt2;
                    long j6 = longSparseIntArray.get(keyAt2);
                    Integer num5 = (Integer) ej6Var7.f(j5);
                    Integer num6 = num5 == null ? num4 : num5;
                    Integer num7 = num4;
                    Integer num8 = num6;
                    int i13 = 0;
                    while (i13 < arrayList10.size()) {
                        y57 y57Var2 = (y57) arrayList10.get(i13);
                        int i14 = i13;
                        if (y57.B0(y57Var2.k) == j5) {
                            i2 = i12;
                            j2 = j6;
                            if (y57Var2.e1() <= j2) {
                                SparseArray sparseArray2 = (SparseArray) ej6Var6.f(j5);
                                if (sparseArray2 != null) {
                                    sparseArray2.remove(y57Var2.e1());
                                    if (sparseArray2.size() == 0) {
                                        ej6Var6.l(j5);
                                    }
                                }
                                arrayList9.remove(y57Var2);
                                arrayList10.remove(y57Var2);
                                i3 = i14 - 1;
                                if (dr7.y(y57Var2)) {
                                    dr7Var2.K--;
                                }
                                arrayList5.add(y57Var2);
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
                        dr7Var2.e.l(j5);
                        num2 = num7;
                    } else {
                        num2 = num8;
                    }
                    if (!num2.equals(num6)) {
                        if (!dr7Var2.getMessagesController().n2(j5)) {
                            boolean v23 = dr7Var2.getMessagesController().v2(j5);
                            int i16 = dr7Var2.J;
                            if (v23) {
                                int i17 = i16 - (num6.intValue() > 0 ? 1 : 0);
                                dr7Var2.J = i17;
                                dr7Var2.J = i17 + (num2.intValue() > 0 ? 1 : 0);
                            } else {
                                int intValue = i16 - num6.intValue();
                                dr7Var2.J = intValue;
                                dr7Var2.J = num2.intValue() + intValue;
                            }
                        }
                        ej6Var7.k(j5, num2);
                    }
                    if (num2.intValue() == 0) {
                        ej6Var7.l(j5);
                        dr7Var2.r.l(j5);
                    }
                    i12 = i15 + 1;
                    num4 = num7;
                }
                if (arrayList5.isEmpty()) {
                    gl.d3(new sq7(dr7Var2, arrayList5, (byte) 4));
                }
                if (i11 != dr7Var2.J) {
                    if (dr7Var2.L) {
                        dr7Var2.Q(dr7Var2.M > dr7Var2.getConnectionsManager().getCurrentTime());
                    } else {
                        arrayList9.clear();
                        dr7Var2.Z(dr7Var2.L);
                    }
                    gl.d3(new wq7(dr7Var2, ej6Var7.m(), (byte) 3));
                }
                dr7Var2.L = false;
                if (dr7Var2.S) {
                    dr7Var2.S(dr7Var2.t());
                    break;
                }
                break;
        }
    }
}
