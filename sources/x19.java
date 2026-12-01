// default package

import android.os.SystemClock;
import org.telegram.tgnet.RequestTimeDelegate;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x19 implements RequestTimeDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uja b;

    public /* synthetic */ x19(uja ujaVar, byte b) {
        this.a = b;
        this.b = ujaVar;
    }

    @Override // org.telegram.tgnet.RequestTimeDelegate
    public final void run(final long j) {
        byte b = this.a;
        final uja ujaVar = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                gl.d3(new Runnable() { // from class: y19
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        long j2 = j;
                        uja ujaVar2 = ujaVar;
                        switch (b3) {
                            case 0:
                                ujaVar2.e = SystemClock.elapsedRealtime();
                                ujaVar2.c = false;
                                if (j2 == -1) {
                                    ujaVar2.d = false;
                                    ujaVar2.b = 0L;
                                } else {
                                    ujaVar2.b = j2;
                                    ujaVar2.d = true;
                                }
                                nr7.e().k(nr7.E4, ujaVar2);
                                break;
                            default:
                                ujaVar2.e = SystemClock.elapsedRealtime();
                                ujaVar2.c = false;
                                if (j2 == -1) {
                                    ujaVar2.d = false;
                                    ujaVar2.b = 0L;
                                } else {
                                    ujaVar2.b = j2;
                                    ujaVar2.d = true;
                                }
                                nr7.e().k(nr7.E4, ujaVar2);
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 1;
                gl.d3(new Runnable() { // from class: y19
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        long j2 = j;
                        uja ujaVar2 = ujaVar;
                        switch (b32) {
                            case 0:
                                ujaVar2.e = SystemClock.elapsedRealtime();
                                ujaVar2.c = false;
                                if (j2 == -1) {
                                    ujaVar2.d = false;
                                    ujaVar2.b = 0L;
                                } else {
                                    ujaVar2.b = j2;
                                    ujaVar2.d = true;
                                }
                                nr7.e().k(nr7.E4, ujaVar2);
                                break;
                            default:
                                ujaVar2.e = SystemClock.elapsedRealtime();
                                ujaVar2.c = false;
                                if (j2 == -1) {
                                    ujaVar2.d = false;
                                    ujaVar2.b = 0L;
                                } else {
                                    ujaVar2.b = j2;
                                    ujaVar2.d = true;
                                }
                                nr7.e().k(nr7.E4, ujaVar2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
