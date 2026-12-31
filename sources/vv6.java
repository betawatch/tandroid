// default package

import android.content.SharedPreferences;
import android.graphics.Bitmap;
import java.io.File;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import org.telegram.messenger.MrzRecognizer;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class vv6 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ Object b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ byte e;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ vv6(cw6 cw6Var, boolean z, int i, ArrayList arrayList) {
        this.b = cw6Var;
        this.c = z;
        this.e = i;
        this.d = arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x0107, code lost:
    
        if (r2 == null) goto L34;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0119 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x012e A[SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        char c;
        int i;
        int i2;
        Bitmap H;
        TLRPC.PhotoSize U;
        RandomAccessFile randomAccessFile;
        boolean z;
        boolean z2;
        sl7 sl7Var;
        sl7 i3;
        byte b = this.a;
        boolean z3 = this.c;
        byte b2 = this.e;
        ArrayList arrayList = this.d;
        Object obj = this.b;
        boolean z4 = false;
        switch (b) {
            case 0:
                cw6 cw6Var = (cw6) obj;
                SharedPreferences.Editor edit = gg7.w1(cw6Var.currentAccount).e4.edit();
                if (z3) {
                    cw6Var.n0 = false;
                    cw6Var.o0 = true;
                    edit.putLong("lastGifLoadTime", System.currentTimeMillis()).apply();
                } else {
                    cw6Var.k0[b2] = false;
                    cw6Var.l0[b2] = true;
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
                        cw6Var.m0 = arrayList;
                    } else {
                        cw6Var.j0[b2] = arrayList;
                    }
                    if (b2 == 3) {
                        cw6Var.q1();
                    }
                    cw6Var.getNotificationCenter().k(89, Boolean.valueOf(z3), Integer.valueOf(b2));
                    break;
                }
                break;
            case 1:
                cw6 cw6Var2 = (cw6) obj;
                if (z3) {
                    cw6Var2.m0 = arrayList;
                    cw6Var2.n0 = false;
                    c = 1;
                    cw6Var2.o0 = true;
                } else {
                    c = 1;
                    cw6Var2.j0[b2] = arrayList;
                    cw6Var2.k0[b2] = false;
                    cw6Var2.l0[b2] = true;
                }
                if (b2 == 3) {
                    cw6Var2.q1();
                }
                ws7 notificationCenter = cw6Var2.getNotificationCenter();
                Boolean valueOf = Boolean.valueOf(z3);
                Integer valueOf2 = Integer.valueOf(b2);
                Object[] objArr = new Object[2];
                objArr[0] = valueOf;
                objArr[c] = valueOf2;
                notificationCenter.k(89, objArr);
                cw6Var2.Z0(z3, false, false, b2);
                break;
            default:
                x68 x68Var = (x68) obj;
                byte b3 = x68Var.W0;
                i = 4;
                int min = Math.min((b3 == 0 || b3 == 4) ? 20 : 1, arrayList.size());
                i2 = 0;
                boolean z5 = false;
                while (i2 < min) {
                    gba gbaVar = (gba) arrayList.get(i2);
                    H = sq5.H(gbaVar.c, gbaVar.a, 2048.0f, 2048.0f, z4);
                    if (H != null && (U = sq5.U(H, 2048.0f, 2048.0f, 89, ws7.q5, ws7.q5)) != null) {
                        stc stcVar = new stc();
                        stcVar.dc_id = (int) U.location.volume_id;
                        stcVar.id = r0.local_id;
                        stcVar.date = (int) (System.currentTimeMillis() / 1000);
                        a01 a01Var = x68Var.F1;
                        a01Var.getClass();
                        StringBuilder sb = new StringBuilder();
                        sb.append(le4.B(i));
                        sb.append("/");
                        sb.append(stcVar.dc_id);
                        sb.append("_");
                        String r = zo6.r(sb, stcVar.id, ".jpg");
                        x68 x68Var2 = (x68) a01Var.e;
                        byte[] bArr = new byte[(int) new File(r).length()];
                        try {
                            randomAccessFile = new RandomAccessFile(r, "rws");
                            try {
                                randomAccessFile.readFully(bArr);
                            } catch (Exception unused) {
                            }
                        } catch (Exception unused2) {
                            randomAccessFile = null;
                        }
                        hm2 l1 = x68Var2.l1(bArr);
                        try {
                            randomAccessFile.seek(0L);
                            randomAccessFile.write((byte[]) l1.d);
                            randomAccessFile.close();
                        } catch (Exception unused3) {
                        }
                        m2a m2aVar = new m2a((n2a) l1.f, stcVar, r, (byte[]) l1.e, (byte[]) l1.b);
                        m2aVar.i = b2;
                        pm.h3(new he4((Object) x68Var, (Object) m2aVar, (int) b2, (byte) 13));
                        if (z3 && !z5) {
                            try {
                                z2 = x68Var.J.type == suc.c;
                                if (!z2 || (sl7Var = MrzRecognizer.i(H)) == null) {
                                    try {
                                        sl7Var = MrzRecognizer.j(H);
                                        break;
                                    } catch (Exception unused4) {
                                        break;
                                    }
                                }
                                if (sl7Var == null) {
                                    try {
                                        pm.h3(new dr7(x68Var, sl7Var, (byte) 25));
                                        z5 = true;
                                    } catch (Throwable th) {
                                        th = th;
                                        z = true;
                                        z5 = true;
                                        qe4.g(th, z);
                                        i2++;
                                        i = 4;
                                        z4 = false;
                                    }
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                z = true;
                            }
                        }
                    }
                    i2++;
                    i = 4;
                    z4 = false;
                }
                oia.z();
                break;
        }
        return;
        sl7Var = (z2 || (i3 = MrzRecognizer.i(H)) == null) ? null : i3;
        if (sl7Var == null) {
        }
        i2++;
        i = 4;
        z4 = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ vv6(cw6 cw6Var, boolean z, ArrayList arrayList, int i) {
        this.b = cw6Var;
        this.c = z;
        this.d = arrayList;
        this.e = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ vv6(x68 x68Var, ArrayList arrayList, int i, boolean z) {
        this.b = x68Var;
        this.d = arrayList;
        this.e = i;
        this.c = z;
    }
}
