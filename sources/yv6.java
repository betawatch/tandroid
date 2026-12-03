// default package

import android.content.SharedPreferences;
import android.graphics.Bitmap;
import java.io.File;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import org.telegram.messenger.MrzRecognizer;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class yv6 implements Runnable {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ Object b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ byte e;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ yv6(gw6 gw6Var, boolean z, int i, ArrayList arrayList) {
        this.b = gw6Var;
        this.c = z;
        this.e = i;
        this.d = arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x0100, code lost:
    
        if (r2 == null) goto L31;
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0112 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0127 A[SYNTHETIC] */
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
        gm7 gm7Var;
        gm7 i3;
        byte b = this.a;
        boolean z3 = this.c;
        byte b2 = this.e;
        ArrayList arrayList = this.d;
        Object obj = this.b;
        boolean z4 = false;
        switch (b) {
            case 0:
                gw6 gw6Var = (gw6) obj;
                SharedPreferences.Editor edit = yg7.s1(gw6Var.currentAccount).Z3.edit();
                if (z3) {
                    gw6Var.k0 = false;
                    gw6Var.l0 = true;
                    edit.putLong("lastGifLoadTime", System.currentTimeMillis()).apply();
                } else {
                    gw6Var.h0[b2] = false;
                    gw6Var.i0[b2] = true;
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
                        gw6Var.j0 = arrayList;
                    } else {
                        gw6Var.g0[b2] = arrayList;
                    }
                    if (b2 == 3) {
                        gw6Var.p1();
                    }
                    gw6Var.getNotificationCenter().k(87, Boolean.valueOf(z3), Integer.valueOf(b2));
                    break;
                }
                break;
            case 1:
                gw6 gw6Var2 = (gw6) obj;
                if (z3) {
                    gw6Var2.j0 = arrayList;
                    gw6Var2.k0 = false;
                    c = 1;
                    gw6Var2.l0 = true;
                } else {
                    c = 1;
                    gw6Var2.g0[b2] = arrayList;
                    gw6Var2.h0[b2] = false;
                    gw6Var2.i0[b2] = true;
                }
                if (b2 == 3) {
                    gw6Var2.p1();
                }
                ds7 notificationCenter = gw6Var2.getNotificationCenter();
                Boolean valueOf = Boolean.valueOf(z3);
                Integer valueOf2 = Integer.valueOf(b2);
                Object[] objArr = new Object[2];
                objArr[0] = valueOf;
                objArr[c] = valueOf2;
                notificationCenter.k(87, objArr);
                gw6Var2.Y0(z3, false, false, b2);
                break;
            default:
                a68 a68Var = (a68) obj;
                byte b3 = a68Var.T0;
                i = 4;
                int min = Math.min((b3 == 0 || b3 == 4) ? 20 : 1, arrayList.size());
                i2 = 0;
                boolean z5 = false;
                while (i2 < min) {
                    bda bdaVar = (bda) arrayList.get(i2);
                    H = br5.H(bdaVar.c, bdaVar.a, 2048.0f, 2048.0f, z4);
                    if (H != null && (U = br5.U(H, 2048.0f, 2048.0f, 89, ds7.q5, ds7.q5)) != null) {
                        TLRPC.TL_secureFile tL_secureFile = new TLRPC.TL_secureFile();
                        tL_secureFile.dc_id = (int) U.location.volume_id;
                        tL_secureFile.id = r0.local_id;
                        tL_secureFile.date = (int) (System.currentTimeMillis() / 1000);
                        h58 h58Var = a68Var.C1;
                        h58Var.getClass();
                        StringBuilder sb = new StringBuilder();
                        sb.append(pe4.A(i));
                        sb.append("/");
                        sb.append(tL_secureFile.dc_id);
                        sb.append("_");
                        String p = my6.p(sb, tL_secureFile.id, ".jpg");
                        a68 a68Var2 = h58Var.d;
                        byte[] bArr = new byte[(int) new File(p).length()];
                        try {
                            randomAccessFile = new RandomAccessFile(p, "rws");
                            try {
                                randomAccessFile.readFully(bArr);
                            } catch (Exception unused) {
                            }
                        } catch (Exception unused2) {
                            randomAccessFile = null;
                        }
                        rn2 d1 = a68Var2.d1(bArr);
                        try {
                            randomAccessFile.seek(0L);
                            randomAccessFile.write((byte[]) d1.d);
                            randomAccessFile.close();
                        } catch (Exception unused3) {
                        }
                        y3a y3aVar = new y3a((z3a) d1.f, tL_secureFile, p, (byte[]) d1.e, (byte[]) d1.b);
                        y3aVar.i = b2;
                        ol.d3(new ke4((Object) a68Var, (Object) y3aVar, (int) b2, (byte) 13));
                        if (z3 && !z5) {
                            try {
                                z2 = a68Var.G.type instanceof TLRPC.TL_secureValueTypeDriverLicense;
                                if (!z2 || (gm7Var = MrzRecognizer.i(H)) == null) {
                                    try {
                                        gm7Var = MrzRecognizer.j(H);
                                        break;
                                    } catch (Exception unused4) {
                                        break;
                                    }
                                }
                                if (gm7Var == null) {
                                    try {
                                        ol.d3(new rp7(a68Var, gm7Var, (byte) 25));
                                        z5 = true;
                                    } catch (Throwable th) {
                                        th = th;
                                        z = true;
                                        z5 = true;
                                        ue4.g(th, z);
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
                lka.x();
                break;
        }
        return;
        gm7Var = (z2 || (i3 = MrzRecognizer.i(H)) == null) ? null : i3;
        if (gm7Var == null) {
        }
        i2++;
        i = 4;
        z4 = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ yv6(gw6 gw6Var, boolean z, ArrayList arrayList, int i) {
        this.b = gw6Var;
        this.c = z;
        this.d = arrayList;
        this.e = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ yv6(a68 a68Var, ArrayList arrayList, int i, boolean z) {
        this.b = a68Var;
        this.d = arrayList;
        this.e = i;
        this.c = z;
    }
}
