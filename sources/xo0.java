// default package

import java.io.File;
import org.telegram.messenger.ShortcutResultReceiver;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class xo0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xjf b;

    public /* synthetic */ xo0(xjf xjfVar, byte b) {
        this.a = b;
        this.b = xjfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        xjf xjfVar = this.b;
        switch (b) {
            case 0:
                xjfVar.a(null);
                break;
            case 1:
                xjfVar.a(null);
                break;
            case 2:
                pm.h3(new xo0(xjfVar, b2));
                break;
            case 3:
                b81.l0 = false;
                long v0 = b81.v0(sc4.k(4), 5);
                long v02 = b81.v0(sc4.k(4), 4);
                long v03 = b81.v0(sc4.k(100), 0) + b81.v0(sc4.k(0), 0);
                long v04 = b81.v0(sc4.k(101), 0) + b81.v0(sc4.k(2), 0);
                long v05 = b81.v0(sc4.k(5), 1) + b81.v0(sc4.k(3), 1);
                long v06 = b81.v0(sc4.k(5), 2) + b81.v0(sc4.k(3), 2);
                long v07 = b81.v0(sc4.k(4), 3) + b81.v0(new File(sc4.k(4), "acache"), 0);
                long v08 = b81.v0(sc4.k(1), 0);
                long v09 = b81.v0(sc4.k(6), 0);
                long v010 = b81.v0(pm.R0(), 1);
                boolean z = i21.a;
                long j = v0 + v02 + v04 + v08 + v03 + v05 + v06 + v07 + v09 + v010;
                b81.n0 = Long.valueOf(j);
                b81.m0 = System.currentTimeMillis();
                if (!b81.l0) {
                    pm.h3(new pg(xjfVar, j, (byte) 1));
                    break;
                }
                break;
            case 4:
                if (xjfVar != null) {
                    xjfVar.a(null);
                    break;
                }
                break;
            case 5:
                if (xjfVar != null) {
                    xjfVar.a(null);
                    break;
                }
                break;
            case 6:
                if (xjfVar != null) {
                    xjfVar.a(null);
                    break;
                }
                break;
            case 7:
                if (xjfVar != null) {
                    xjfVar.a(null);
                    break;
                }
                break;
            case 8:
                if (xjfVar != null) {
                    xjfVar.a(null);
                    break;
                }
                break;
            case 9:
                xjfVar.a(null);
                break;
            case 10:
                if (xjfVar != null) {
                    xjfVar.a(null);
                    break;
                }
                break;
            case 11:
                if (xjfVar != null) {
                    xjfVar.a(null);
                    break;
                }
                break;
            case 12:
                int i = ShortcutResultReceiver.a;
                xjfVar.a(Boolean.TRUE);
                break;
            case 13:
                xjfVar.a(1);
                break;
            case 14:
                xjfVar.a(LaunchActivity.T());
                break;
            case 15:
                xjfVar.a("Wallet engine is closed");
                break;
            case 16:
                xjfVar.a(null);
                break;
            default:
                xjfVar.a(null);
                break;
        }
    }
}
