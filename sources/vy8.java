// default package

import android.os.SystemClock;
import org.telegram.tgnet.RequestTimeDelegate;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class vy8 implements RequestTimeDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xda b;

    public /* synthetic */ vy8(xda xdaVar, byte b) {
        this.a = b;
        this.b = xdaVar;
    }

    @Override // org.telegram.tgnet.RequestTimeDelegate
    public final void run(final long j) {
        byte b = this.a;
        final xda xdaVar = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                pm.h3(new Runnable() { // from class: wy8
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        long j2 = j;
                        xda xdaVar2 = xdaVar;
                        switch (b3) {
                            case 0:
                                xdaVar2.e = SystemClock.elapsedRealtime();
                                xdaVar2.c = false;
                                if (j2 == -1) {
                                    xdaVar2.d = false;
                                    xdaVar2.b = 0L;
                                } else {
                                    xdaVar2.b = j2;
                                    xdaVar2.d = true;
                                }
                                jq7.e().k(jq7.K4, xdaVar2);
                                break;
                            default:
                                xdaVar2.e = SystemClock.elapsedRealtime();
                                xdaVar2.c = false;
                                if (j2 == -1) {
                                    xdaVar2.d = false;
                                    xdaVar2.b = 0L;
                                } else {
                                    xdaVar2.b = j2;
                                    xdaVar2.d = true;
                                }
                                jq7.e().k(jq7.K4, xdaVar2);
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 1;
                pm.h3(new Runnable() { // from class: wy8
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        long j2 = j;
                        xda xdaVar2 = xdaVar;
                        switch (b32) {
                            case 0:
                                xdaVar2.e = SystemClock.elapsedRealtime();
                                xdaVar2.c = false;
                                if (j2 == -1) {
                                    xdaVar2.d = false;
                                    xdaVar2.b = 0L;
                                } else {
                                    xdaVar2.b = j2;
                                    xdaVar2.d = true;
                                }
                                jq7.e().k(jq7.K4, xdaVar2);
                                break;
                            default:
                                xdaVar2.e = SystemClock.elapsedRealtime();
                                xdaVar2.c = false;
                                if (j2 == -1) {
                                    xdaVar2.d = false;
                                    xdaVar2.b = 0L;
                                } else {
                                    xdaVar2.b = j2;
                                    xdaVar2.d = true;
                                }
                                jq7.e().k(jq7.K4, xdaVar2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
