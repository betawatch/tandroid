// default package

import android.os.SystemClock;
import org.telegram.tgnet.RequestTimeDelegate;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class yd9 implements RequestTimeDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wwa b;

    public /* synthetic */ yd9(wwa wwaVar, byte b) {
        this.a = b;
        this.b = wwaVar;
    }

    @Override // org.telegram.tgnet.RequestTimeDelegate
    public final void run(final long j) {
        byte b = this.a;
        final wwa wwaVar = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                cn.g3(new Runnable() { // from class: zd9
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        long j2 = j;
                        wwa wwaVar2 = wwaVar;
                        switch (b3) {
                            case 0:
                                wwaVar2.e = SystemClock.elapsedRealtime();
                                wwaVar2.c = false;
                                if (j2 == -1) {
                                    wwaVar2.d = false;
                                    wwaVar2.b = 0L;
                                } else {
                                    wwaVar2.b = j2;
                                    wwaVar2.d = true;
                                }
                                v28.e().k(v28.K4, wwaVar2);
                                break;
                            default:
                                wwaVar2.e = SystemClock.elapsedRealtime();
                                wwaVar2.c = false;
                                if (j2 == -1) {
                                    wwaVar2.d = false;
                                    wwaVar2.b = 0L;
                                } else {
                                    wwaVar2.b = j2;
                                    wwaVar2.d = true;
                                }
                                v28.e().k(v28.K4, wwaVar2);
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 1;
                cn.g3(new Runnable() { // from class: zd9
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        long j2 = j;
                        wwa wwaVar2 = wwaVar;
                        switch (b32) {
                            case 0:
                                wwaVar2.e = SystemClock.elapsedRealtime();
                                wwaVar2.c = false;
                                if (j2 == -1) {
                                    wwaVar2.d = false;
                                    wwaVar2.b = 0L;
                                } else {
                                    wwaVar2.b = j2;
                                    wwaVar2.d = true;
                                }
                                v28.e().k(v28.K4, wwaVar2);
                                break;
                            default:
                                wwaVar2.e = SystemClock.elapsedRealtime();
                                wwaVar2.c = false;
                                if (j2 == -1) {
                                    wwaVar2.d = false;
                                    wwaVar2.b = 0L;
                                } else {
                                    wwaVar2.b = j2;
                                    wwaVar2.d = true;
                                }
                                v28.e().k(v28.K4, wwaVar2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
