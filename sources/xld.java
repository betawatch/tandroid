// default package

import android.content.Context;
import java.lang.ref.ReferenceQueue;
import java.util.Set;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final /* synthetic */ class xld implements wr2, uie, cu3 {
    public final /* synthetic */ byte a;

    public /* synthetic */ xld(byte b) {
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
                                        if ((((i6 + or7.w1) + (i2 << 28)) >> 30) == 0) {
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
                                i2 = qrf.a(bArr, i4, i);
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
                            i2 = qrf.a(bArr, i4, i);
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
                set.add(new txd(rj2Var, referenceQueue, set, rvVar));
                Thread thread = new Thread(new ewd(referenceQueue, set, (byte) 16), "MlKitCleaner");
                thread.setDaemon(true);
                thread.start();
                return rj2Var;
        }
    }

    @Override // cu3
    public final bd0 a(Context context, String str, bu3 bu3Var) {
        bd0 bd0Var = new bd0();
        bd0Var.a = bu3Var.b(context, str);
        int i = 1;
        int a = bu3Var.a(context, str, true);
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

    @Override // uie
    public final ele zzb(Class cls) {
        throw new IllegalStateException("This should never be called.");
    }

    @Override // uie
    public final boolean zzc(Class cls) {
        return false;
    }
}
