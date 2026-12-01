// default package

import android.util.Log;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class vsc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zsc b;

    public /* synthetic */ vsc(zsc zscVar, byte b) {
        this.a = b;
        this.b = zscVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zsc zscVar = this.b;
        switch (b) {
            case 0:
                if (zscVar.c == 3) {
                    if (zscVar.b.c()) {
                        gl.e3(this, 300L);
                        break;
                    } else {
                        zscVar.k("draft gone", true);
                        break;
                    }
                }
                break;
            case 1:
                float[] fArr = zscVar.W;
                if (zscVar.c == 4) {
                    if (zscVar.b.b(fArr)) {
                        float f = fArr[0];
                        float f2 = fArr[1];
                        boolean z = fArr[2] > 0.5f;
                        if (Math.abs(f - zscVar.Q) > 5.0E-4f || Math.abs(f2 - zscVar.R) > 5.0E-4f || z != zscVar.U) {
                            if (z && !zscVar.U) {
                                zscVar.S = zscVar.Q;
                                zscVar.T = zscVar.R;
                            }
                            if (z != zscVar.U) {
                                StringBuilder sb = new StringBuilder("field: trim ");
                                sb.append(z ? "drag" : "release");
                                sb.append(" l=");
                                sb.append(f);
                                sb.append(" r=");
                                sb.append(f2);
                                sb.append(" total=");
                                sb.append(zscVar.P);
                                sb.append(" frozen=");
                                sb.append(zscVar.g0 != null);
                                Log.d("VoiceLive", sb.toString());
                            }
                            zscVar.Q = f;
                            zscVar.R = f2;
                            zscVar.U = z;
                            zscVar.q();
                            if (!z) {
                                int i = 0;
                                for (boolean z2 : zscVar.j(zscVar.b(), zscVar.Q, zscVar.R)) {
                                    if (z2) {
                                        i++;
                                    }
                                }
                                StringBuilder l = mm9.l(i, "field: trim applied, ", " of ");
                                l.append(zscVar.b().size());
                                l.append(" words cut, text ");
                                l.append(zscVar.n.length());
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
                if (zscVar.c != 0) {
                    zscVar.u();
                    if (zscVar.c != 0) {
                        gl.e3(this, 250L);
                        break;
                    }
                }
                break;
        }
    }
}
