// default package

import android.os.SystemClock;
import org.telegram.tgnet.RequestTimeDelegate;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xe9 implements RequestTimeDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xxa b;

    public /* synthetic */ xe9(xxa xxaVar, byte b) {
        this.a = b;
        this.b = xxaVar;
    }

    @Override // org.telegram.tgnet.RequestTimeDelegate
    public final void run(final long j) {
        byte b = this.a;
        final xxa xxaVar = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                cn.g3(new Runnable() { // from class: ye9
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        long j2 = j;
                        xxa xxaVar2 = xxaVar;
                        switch (b3) {
                            case 0:
                                xxaVar2.e = SystemClock.elapsedRealtime();
                                xxaVar2.c = false;
                                if (j2 == -1) {
                                    xxaVar2.d = false;
                                    xxaVar2.b = 0L;
                                } else {
                                    xxaVar2.b = j2;
                                    xxaVar2.d = true;
                                }
                                j38.e().k(j38.K4, xxaVar2);
                                break;
                            default:
                                xxaVar2.e = SystemClock.elapsedRealtime();
                                xxaVar2.c = false;
                                if (j2 == -1) {
                                    xxaVar2.d = false;
                                    xxaVar2.b = 0L;
                                } else {
                                    xxaVar2.b = j2;
                                    xxaVar2.d = true;
                                }
                                j38.e().k(j38.K4, xxaVar2);
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 1;
                cn.g3(new Runnable() { // from class: ye9
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        long j2 = j;
                        xxa xxaVar2 = xxaVar;
                        switch (b32) {
                            case 0:
                                xxaVar2.e = SystemClock.elapsedRealtime();
                                xxaVar2.c = false;
                                if (j2 == -1) {
                                    xxaVar2.d = false;
                                    xxaVar2.b = 0L;
                                } else {
                                    xxaVar2.b = j2;
                                    xxaVar2.d = true;
                                }
                                j38.e().k(j38.K4, xxaVar2);
                                break;
                            default:
                                xxaVar2.e = SystemClock.elapsedRealtime();
                                xxaVar2.c = false;
                                if (j2 == -1) {
                                    xxaVar2.d = false;
                                    xxaVar2.b = 0L;
                                } else {
                                    xxaVar2.b = j2;
                                    xxaVar2.d = true;
                                }
                                j38.e().k(j38.K4, xxaVar2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
