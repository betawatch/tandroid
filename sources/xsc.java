// default package

import android.util.Log;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final class xsc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ btc b;

    public /* synthetic */ xsc(btc btcVar, byte b) {
        this.a = b;
        this.b = btcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        btc btcVar = this.b;
        switch (b) {
            case 0:
                if (btcVar.c == 3) {
                    if (btcVar.b.c()) {
                        gl.e3(this, 300L);
                        break;
                    } else {
                        btcVar.k("draft gone", true);
                        break;
                    }
                }
                break;
            case 1:
                float[] fArr = btcVar.W;
                if (btcVar.c == 4) {
                    if (btcVar.b.b(fArr)) {
                        float f = fArr[0];
                        float f2 = fArr[1];
                        boolean z = fArr[2] > 0.5f;
                        if (Math.abs(f - btcVar.Q) > 5.0E-4f || Math.abs(f2 - btcVar.R) > 5.0E-4f || z != btcVar.U) {
                            if (z && !btcVar.U) {
                                btcVar.S = btcVar.Q;
                                btcVar.T = btcVar.R;
                            }
                            if (z != btcVar.U) {
                                StringBuilder sb = new StringBuilder("field: trim ");
                                sb.append(z ? "drag" : "release");
                                sb.append(" l=");
                                sb.append(f);
                                sb.append(" r=");
                                sb.append(f2);
                                sb.append(" total=");
                                sb.append(btcVar.P);
                                sb.append(" frozen=");
                                sb.append(btcVar.g0 != null);
                                Log.d("VoiceLive", sb.toString());
                            }
                            btcVar.Q = f;
                            btcVar.R = f2;
                            btcVar.U = z;
                            btcVar.q();
                            if (!z) {
                                int i = 0;
                                for (boolean z2 : btcVar.j(btcVar.b(), btcVar.Q, btcVar.R)) {
                                    if (z2) {
                                        i++;
                                    }
                                }
                                StringBuilder l = nm9.l(i, "field: trim applied, ", " of ");
                                l.append(btcVar.b().size());
                                l.append(" words cut, text ");
                                l.append(btcVar.n.length());
                                l.append(" chars");
                                Log.d("VoiceLive", l.toString());
                            }
                        }
                    }
                    gl.e3(this, 50L);
                    break;
                }
                break;
            default:
                if (btcVar.c != 0) {
                    btcVar.u();
                    if (btcVar.c != 0) {
                        gl.e3(this, 250L);
                        break;
                    }
                }
                break;
        }
    }
}
