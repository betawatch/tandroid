// default package

import android.os.SystemClock;
import org.telegram.tgnet.RequestTimeDelegate;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y19 implements RequestTimeDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vja b;

    public /* synthetic */ y19(vja vjaVar, byte b) {
        this.a = b;
        this.b = vjaVar;
    }

    @Override // org.telegram.tgnet.RequestTimeDelegate
    public final void run(final long j) {
        byte b = this.a;
        final vja vjaVar = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                gl.d3(new Runnable() { // from class: z19
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        long j2 = j;
                        vja vjaVar2 = vjaVar;
                        switch (b3) {
                            case 0:
                                vjaVar2.e = SystemClock.elapsedRealtime();
                                vjaVar2.c = false;
                                if (j2 == -1) {
                                    vjaVar2.d = false;
                                    vjaVar2.b = 0L;
                                } else {
                                    vjaVar2.b = j2;
                                    vjaVar2.d = true;
                                }
                                or7.e().k(or7.E4, vjaVar2);
                                break;
                            default:
                                vjaVar2.e = SystemClock.elapsedRealtime();
                                vjaVar2.c = false;
                                if (j2 == -1) {
                                    vjaVar2.d = false;
                                    vjaVar2.b = 0L;
                                } else {
                                    vjaVar2.b = j2;
                                    vjaVar2.d = true;
                                }
                                or7.e().k(or7.E4, vjaVar2);
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 1;
                gl.d3(new Runnable() { // from class: z19
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        long j2 = j;
                        vja vjaVar2 = vjaVar;
                        switch (b32) {
                            case 0:
                                vjaVar2.e = SystemClock.elapsedRealtime();
                                vjaVar2.c = false;
                                if (j2 == -1) {
                                    vjaVar2.d = false;
                                    vjaVar2.b = 0L;
                                } else {
                                    vjaVar2.b = j2;
                                    vjaVar2.d = true;
                                }
                                or7.e().k(or7.E4, vjaVar2);
                                break;
                            default:
                                vjaVar2.e = SystemClock.elapsedRealtime();
                                vjaVar2.c = false;
                                if (j2 == -1) {
                                    vjaVar2.d = false;
                                    vjaVar2.b = 0L;
                                } else {
                                    vjaVar2.b = j2;
                                    vjaVar2.d = true;
                                }
                                or7.e().k(or7.E4, vjaVar2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
