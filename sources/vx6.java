// default package

import android.content.SharedPreferences;
import android.graphics.Bitmap;
import java.io.File;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import org.telegram.messenger.MrzRecognizer;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class vx6 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ Object b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ byte e;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ vx6(dy6 dy6Var, boolean z, int i, ArrayList arrayList) {
        this.b = dy6Var;
        this.c = z;
        this.e = i;
        this.d = arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x010a, code lost:
    
        if (r2 != null) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x011c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0130 A[SYNTHETIC] */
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
        boolean z;
        TLRPC.PhotoSize U;
        eo7 eo7Var;
        RandomAccessFile randomAccessFile;
        boolean z2;
        boolean z3;
        eo7 i5;
        eo7 j;
        byte b = this.a;
        boolean z4 = this.c;
        byte b2 = this.e;
        ArrayList arrayList = this.d;
        Object obj = this.b;
        boolean z5 = false;
        switch (b) {
            case 0:
                dy6 dy6Var = (dy6) obj;
                SharedPreferences.Editor edit = xi7.s1(dy6Var.currentAccount).b4.edit();
                if (z4) {
                    dy6Var.k0 = false;
                    dy6Var.l0 = true;
                    edit.putLong("lastGifLoadTime", System.currentTimeMillis()).apply();
                } else {
                    dy6Var.h0[b2] = false;
                    dy6Var.i0[b2] = true;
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
                    if (z4) {
                        dy6Var.j0 = arrayList;
                    } else {
                        dy6Var.g0[b2] = arrayList;
                    }
                    if (b2 == 3) {
                        dy6Var.p1();
                    }
                    dy6Var.getNotificationCenter().k(89, Boolean.valueOf(z4), Integer.valueOf(b2));
                    break;
                }
                break;
            case 1:
                dy6 dy6Var2 = (dy6) obj;
                if (z4) {
                    dy6Var2.j0 = arrayList;
                    dy6Var2.k0 = false;
                    c = 1;
                    dy6Var2.l0 = true;
                } else {
                    c = 1;
                    dy6Var2.g0[b2] = arrayList;
                    dy6Var2.h0[b2] = false;
                    dy6Var2.i0[b2] = true;
                }
                if (b2 == 3) {
                    dy6Var2.p1();
                }
                dv7 notificationCenter = dy6Var2.getNotificationCenter();
                Boolean valueOf = Boolean.valueOf(z4);
                Integer valueOf2 = Integer.valueOf(b2);
                Object[] objArr = new Object[2];
                objArr[0] = valueOf;
                objArr[c] = valueOf2;
                notificationCenter.k(89, objArr);
                dy6Var2.Y0(z4, false, false, b2);
                break;
            default:
                w88 w88Var = (w88) obj;
                byte b3 = w88Var.T0;
                i = 4;
                min = Math.min((b3 == 0 || b3 == 4) ? 20 : 1, arrayList.size());
                i2 = 0;
                boolean z6 = false;
                while (i2 < min) {
                    pfa pfaVar = (pfa) arrayList.get(i2);
                    H = vs5.H(pfaVar.c, pfaVar.a, 2048.0f, 2048.0f, z5);
                    if (H == null || (U = vs5.U(H, 2048.0f, 2048.0f, 89, dv7.q5, dv7.q5)) == null) {
                        i3 = i;
                        i4 = min;
                        z = z4;
                    } else {
                        TLRPC.TL_secureFile tL_secureFile = new TLRPC.TL_secureFile();
                        i3 = i;
                        i4 = min;
                        tL_secureFile.dc_id = (int) U.location.volume_id;
                        tL_secureFile.id = r0.local_id;
                        tL_secureFile.date = (int) (System.currentTimeMillis() / 1000);
                        e88 e88Var = w88Var.C1;
                        e88Var.getClass();
                        StringBuilder sb = new StringBuilder();
                        sb.append(hf4.A(i3));
                        sb.append("/");
                        sb.append(tL_secureFile.dc_id);
                        sb.append("_");
                        String p = j07.p(sb, tL_secureFile.id, ".jpg");
                        w88 w88Var2 = e88Var.d;
                        byte[] bArr = new byte[(int) new File(p).length()];
                        eo7Var = null;
                        try {
                            randomAccessFile = new RandomAccessFile(p, "rws");
                            try {
                                randomAccessFile.readFully(bArr);
                            } catch (Exception unused) {
                            }
                        } catch (Exception unused2) {
                            randomAccessFile = null;
                        }
                        ao2 d1 = w88Var2.d1(bArr);
                        z = z4;
                        try {
                            randomAccessFile.seek(0L);
                            randomAccessFile.write((byte[]) d1.d);
                            randomAccessFile.close();
                        } catch (Exception unused3) {
                        }
                        l6a l6aVar = new l6a((m6a) d1.f, tL_secureFile, p, (byte[]) d1.e, (byte[]) d1.b);
                        l6aVar.i = b2;
                        bm.f3(new cf4((Object) w88Var, (Object) l6aVar, (int) b2, (byte) 13));
                        if (z && !z6) {
                            try {
                                z3 = w88Var.G.type instanceof TLRPC.TL_secureValueTypeDriverLicense;
                                if (!z3 || (j = MrzRecognizer.i(H)) == null) {
                                    try {
                                        j = MrzRecognizer.j(H);
                                        break;
                                    } catch (Exception unused4) {
                                        break;
                                    }
                                }
                                eo7Var = j;
                                if (eo7Var == null) {
                                    try {
                                        bm.f3(new y38(w88Var, eo7Var, (byte) 7));
                                        z6 = true;
                                    } catch (Throwable th) {
                                        th = th;
                                        z2 = true;
                                        z6 = true;
                                        mf4.g(th, z2);
                                        i2++;
                                        i = i3;
                                        min = i4;
                                        z4 = z;
                                        z5 = false;
                                    }
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                z2 = true;
                            }
                        }
                    }
                    i2++;
                    i = i3;
                    min = i4;
                    z4 = z;
                    z5 = false;
                }
                bna.x();
                break;
        }
        return;
        if (!z3 && (i5 = MrzRecognizer.i(H)) != null) {
            eo7Var = i5;
        }
        if (eo7Var == null) {
        }
        i2++;
        i = i3;
        min = i4;
        z4 = z;
        z5 = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ vx6(dy6 dy6Var, boolean z, ArrayList arrayList, int i) {
        this.b = dy6Var;
        this.c = z;
        this.d = arrayList;
        this.e = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ vx6(w88 w88Var, ArrayList arrayList, int i, boolean z) {
        this.b = w88Var;
        this.d = arrayList;
        this.e = i;
        this.c = z;
    }
}
