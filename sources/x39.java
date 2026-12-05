// default package

import android.os.SystemClock;
import org.telegram.tgnet.RequestTimeDelegate;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x39 implements RequestTimeDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sla b;

    public /* synthetic */ x39(sla slaVar, byte b) {
        this.a = b;
        this.b = slaVar;
    }

    @Override // org.telegram.tgnet.RequestTimeDelegate
    public final void run(final long j) {
        byte b = this.a;
        final sla slaVar = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                pl.e3(new Runnable() { // from class: y39
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        long j2 = j;
                        sla slaVar2 = slaVar;
                        switch (b3) {
                            case 0:
                                slaVar2.e = SystemClock.elapsedRealtime();
                                slaVar2.c = false;
                                if (j2 == -1) {
                                    slaVar2.d = false;
                                    slaVar2.b = 0L;
                                } else {
                                    slaVar2.b = j2;
                                    slaVar2.d = true;
                                }
                                rt7.e().k(rt7.G4, slaVar2);
                                break;
                            default:
                                slaVar2.e = SystemClock.elapsedRealtime();
                                slaVar2.c = false;
                                if (j2 == -1) {
                                    slaVar2.d = false;
                                    slaVar2.b = 0L;
                                } else {
                                    slaVar2.b = j2;
                                    slaVar2.d = true;
                                }
                                rt7.e().k(rt7.G4, slaVar2);
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 1;
                pl.e3(new Runnable() { // from class: y39
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        long j2 = j;
                        sla slaVar2 = slaVar;
                        switch (b32) {
                            case 0:
                                slaVar2.e = SystemClock.elapsedRealtime();
                                slaVar2.c = false;
                                if (j2 == -1) {
                                    slaVar2.d = false;
                                    slaVar2.b = 0L;
                                } else {
                                    slaVar2.b = j2;
                                    slaVar2.d = true;
                                }
                                rt7.e().k(rt7.G4, slaVar2);
                                break;
                            default:
                                slaVar2.e = SystemClock.elapsedRealtime();
                                slaVar2.c = false;
                                if (j2 == -1) {
                                    slaVar2.d = false;
                                    slaVar2.b = 0L;
                                } else {
                                    slaVar2.b = j2;
                                    slaVar2.d = true;
                                }
                                rt7.e().k(rt7.G4, slaVar2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
