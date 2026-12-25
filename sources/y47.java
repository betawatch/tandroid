// default package

import android.content.SharedPreferences;
import android.graphics.Bitmap;
import java.io.File;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import org.telegram.messenger.MrzRecognizer;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class y47 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ Object b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ byte e;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ y47(i57 i57Var, boolean z, int i, ArrayList arrayList) {
        this.b = i57Var;
        this.c = z;
        this.e = i;
        this.d = arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x0106, code lost:
    
        if (r2 != null) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0118 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x012d A[SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        char c;
        int i;
        int min;
        int i2;
        Bitmap H;
        int i3;
        int i4;
        TLRPC.PhotoSize U;
        nv7 nv7Var;
        RandomAccessFile randomAccessFile;
        boolean z;
        boolean z2;
        nv7 i5;
        nv7 j;
        byte b = this.a;
        boolean z3 = this.c;
        byte b2 = this.e;
        ArrayList arrayList = this.d;
        Object obj = this.b;
        boolean z4 = false;
        switch (b) {
            case 0:
                i57 i57Var = (i57) obj;
                SharedPreferences.Editor edit = cq7.w1(i57Var.currentAccount).e4.edit();
                if (z3) {
                    i57Var.n0 = false;
                    i57Var.o0 = true;
                    edit.putLong("lastGifLoadTime", System.currentTimeMillis()).apply();
                } else {
                    i57Var.k0[b2] = false;
                    i57Var.l0[b2] = true;
                    if (b2 == 0) {
                        edit.putLong("lastStickersLoadTime", System.currentTimeMillis()).apply();
                    } else if (b2 == 1) {
                        edit.putLong("lastStickersLoadTimeMask", System.currentTimeMillis()).apply();
                    } else if (b2 == 3) {
                        edit.putLong("lastStickersLoadTimeGreet", System.currentTimeMillis()).apply();
                    } else if (b2 == 5) {
                        edit.putLong("lastStickersLoadTimeEmojiPacks", System.currentTimeMillis()).apply();
                    } else if (b2 == 7) {
                        edit.putLong("lastStickersLoadTimePremiumStickers", System.currentTimeMillis()).apply();
                    } else {
                        edit.putLong("lastStickersLoadTimeFavs", System.currentTimeMillis()).apply();
                    }
                }
                if (arrayList != null) {
                    if (z3) {
                        i57Var.m0 = arrayList;
                    } else {
                        i57Var.j0[b2] = arrayList;
                    }
                    if (b2 == 3) {
                        i57Var.q1();
                    }
                    i57Var.getNotificationCenter().k(89, Boolean.valueOf(z3), Integer.valueOf(b2));
                    break;
                }
                break;
            case 1:
                i57 i57Var2 = (i57) obj;
                if (z3) {
                    i57Var2.m0 = arrayList;
                    i57Var2.n0 = false;
                    c = 1;
                    i57Var2.o0 = true;
                } else {
                    c = 1;
                    i57Var2.j0[b2] = arrayList;
                    i57Var2.k0[b2] = false;
                    i57Var2.l0[b2] = true;
                }
                if (b2 == 3) {
                    i57Var2.q1();
                }
                v28 notificationCenter = i57Var2.getNotificationCenter();
                Boolean valueOf = Boolean.valueOf(z3);
                Integer valueOf2 = Integer.valueOf(b2);
                Object[] objArr = new Object[2];
                objArr[0] = valueOf;
                objArr[c] = valueOf2;
                notificationCenter.k(89, objArr);
                i57Var2.Z0(z3, false, false, b2);
                break;
            default:
                wg8 wg8Var = (wg8) obj;
                byte b3 = wg8Var.W0;
                i = 4;
                min = Math.min((b3 == 0 || b3 == 4) ? 20 : 1, arrayList.size());
                i2 = 0;
                boolean z5 = false;
                while (i2 < min) {
                    dpa dpaVar = (dpa) arrayList.get(i2);
                    H = sz5.H(dpaVar.c, dpaVar.a, 2048.0f, 2048.0f, z4);
                    if (H == null || (U = sz5.U(H, 2048.0f, 2048.0f, 89, v28.q5, v28.q5)) == null) {
                        i3 = i;
                        i4 = min;
                    } else {
                        TLRPC.TL_secureFile tL_secureFile = new TLRPC.TL_secureFile();
                        i3 = i;
                        i4 = min;
                        tL_secureFile.dc_id = (int) U.location.volume_id;
                        tL_secureFile.id = r0.local_id;
                        tL_secureFile.date = (int) (System.currentTimeMillis() / 1000);
                        dg8 dg8Var = wg8Var.F1;
                        dg8Var.getClass();
                        StringBuilder sb = new StringBuilder();
                        sb.append(mk4.B(i3));
                        sb.append("/");
                        sb.append(tL_secureFile.dc_id);
                        sb.append("_");
                        String q = jz6.q(sb, tL_secureFile.id, ".jpg");
                        wg8 wg8Var2 = dg8Var.d;
                        byte[] bArr = new byte[(int) new File(q).length()];
                        nv7Var = null;
                        try {
                            randomAccessFile = new RandomAccessFile(q, "rws");
                            try {
                                randomAccessFile.readFully(bArr);
                            } catch (Exception unused) {
                            }
                        } catch (Exception unused2) {
                            randomAccessFile = null;
                        }
                        pq2 l1 = wg8Var2.l1(bArr);
                        try {
                            randomAccessFile.seek(0L);
                            randomAccessFile.write((byte[]) l1.d);
                            randomAccessFile.close();
                        } catch (Exception unused3) {
                        }
                        ufa ufaVar = new ufa((vfa) l1.f, tL_secureFile, q, (byte[]) l1.e, (byte[]) l1.b);
                        ufaVar.i = b2;
                        cn.g3(new hk4((Object) wg8Var, (Object) ufaVar, (int) b2, (byte) 13));
                        if (z3 && !z5) {
                            try {
                                z2 = wg8Var.J.type instanceof TLRPC.TL_secureValueTypeDriverLicense;
                                if (!z2 || (j = MrzRecognizer.i(H)) == null) {
                                    try {
                                        j = MrzRecognizer.j(H);
                                        break;
                                    } catch (Exception unused4) {
                                        break;
                                    }
                                }
                                nv7Var = j;
                                if (nv7Var == null) {
                                    try {
                                        cn.g3(new t18(wg8Var, nv7Var, (byte) 20));
                                        z5 = true;
                                    } catch (Throwable th) {
                                        th = th;
                                        z = true;
                                        z5 = true;
                                        rk4.g(th, z);
                                        i2++;
                                        z4 = false;
                                        i = i3;
                                        min = i4;
                                    }
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                z = true;
                            }
                        }
                    }
                    i2++;
                    z4 = false;
                    i = i3;
                    min = i4;
                }
                xwa.z();
                break;
        }
        return;
        if (!z2 && (i5 = MrzRecognizer.i(H)) != null) {
            nv7Var = i5;
        }
        if (nv7Var == null) {
        }
        i2++;
        z4 = false;
        i = i3;
        min = i4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ y47(i57 i57Var, boolean z, ArrayList arrayList, int i) {
        this.b = i57Var;
        this.c = z;
        this.d = arrayList;
        this.e = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ y47(wg8 wg8Var, ArrayList arrayList, int i, boolean z) {
        this.b = wg8Var;
        this.d = arrayList;
        this.e = i;
        this.c = z;
    }
}
