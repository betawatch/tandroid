// default package

import android.content.Context;
import java.lang.ref.ReferenceQueue;
import java.util.Set;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class wld implements wr2, tie, du3 {
    public final /* synthetic */ byte a;

    public /* synthetic */ wld(byte b) {
        this.a = b;
    }

    public static boolean b(int i, byte[] bArr) {
        int i2;
        int i3 = 0;
        while (true) {
            if (i3 >= i) {
                break;
            }
            if (bArr[i3] >= 0) {
                i3++;
            } else {
                while (i3 < i) {
                    int i4 = i3 + 1;
                    i2 = bArr[i3];
                    if (i2 < 0) {
                        if (i2 >= -32) {
                            if (i2 >= -16) {
                                if (i4 < i - 2) {
                                    int i5 = i3 + 2;
                                    int i6 = bArr[i4];
                                    if (i6 <= -65) {
                                        if ((((i6 + nr7.w1) + (i2 << 28)) >> 30) == 0) {
                                            int i7 = i3 + 3;
                                            if (bArr[i5] <= 65471) {
                                                i3 += 4;
                                                if (bArr[i7] > 65471) {
                                                }
                                            }
                                        }
                                    }
                                    i2 = -1;
                                    break;
                                }
                                i2 = prf.a(bArr, i4, i);
                                break;
                            }
                            if (i4 < i - 1) {
                                int i8 = i3 + 2;
                                char c = bArr[i4];
                                if (c <= 65471 && ((i2 != -32 || c >= 65440) && (i2 != -19 || c < 65440))) {
                                    i3 += 3;
                                    if (bArr[i8] > 65471) {
                                    }
                                }
                                i2 = -1;
                                break;
                            }
                            i2 = prf.a(bArr, i4, i);
                            break;
                        }
                        if (i4 < i) {
                            if (i2 >= -62) {
                                i3 += 2;
                                if (bArr[i4] > 65471) {
                                }
                            }
                            i2 = -1;
                            break;
                        }
                        break;
                    }
                    i3 = i4;
                }
            }
        }
        i2 = 0;
        return i2 == 0;
    }

    @Override // wr2
    public final Object X(dn2 dn2Var) {
        switch (this.a) {
            case 0:
                return new xj7();
            default:
                rj2 rj2Var = new rj2();
                rv rvVar = new rv((byte) 15);
                ReferenceQueue referenceQueue = rj2Var.a;
                Set set = rj2Var.b;
                set.add(new sxd(rj2Var, referenceQueue, set, rvVar));
                Thread thread = new Thread(new dwd(referenceQueue, set, (byte) 16), "MlKitCleaner");
                thread.setDaemon(true);
                thread.start();
                return rj2Var;
        }
    }

    @Override // du3
    public final bd0 a(Context context, String str, cu3 cu3Var) {
        bd0 bd0Var = new bd0();
        bd0Var.a = cu3Var.b(context, str);
        int i = 1;
        int a = cu3Var.a(context, str, true);
        bd0Var.b = a;
        int i2 = bd0Var.a;
        if (i2 == 0) {
            i2 = 0;
            if (a == 0) {
                i = 0;
                bd0Var.c = i;
                return bd0Var;
            }
        }
        if (a < i2) {
            i = -1;
        }
        bd0Var.c = i;
        return bd0Var;
    }

    @Override // tie
    public final dle zzb(Class cls) {
        throw new IllegalStateException("This should never be called.");
    }

    @Override // tie
    public final boolean zzc(Class cls) {
        return false;
    }
}
