// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class zvc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dwc b;

    public /* synthetic */ zvc(dwc dwcVar, byte b) {
        this.a = b;
        this.b = dwcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dwc dwcVar = this.b;
        switch (b) {
            case 0:
                if (dwcVar.c == 3) {
                    if (dwcVar.b.c()) {
                        am.g3(this, 300L);
                        break;
                    } else {
                        dwcVar.i("draft gone", true);
                        break;
                    }
                }
                break;
            case 1:
                float[] fArr = dwcVar.W;
                if (dwcVar.c == 4) {
                    if (dwcVar.b.b(fArr)) {
                        float f = fArr[0];
                        float f2 = fArr[1];
                        boolean z = fArr[2] > 0.5f;
                        if (Math.abs(f - dwcVar.Q) > 5.0E-4f || Math.abs(f2 - dwcVar.R) > 5.0E-4f || z != dwcVar.U) {
                            if (z && !dwcVar.U) {
                                dwcVar.S = dwcVar.Q;
                                dwcVar.T = dwcVar.R;
                            }
                            if (z != dwcVar.U) {
                                StringBuilder sb = new StringBuilder("VoiceLive: field: trim ");
                                sb.append(z ? "drag" : "release");
                                sb.append(" l=");
                                sb.append(f);
                                sb.append(" r=");
                                sb.append(f2);
                                sb.append(" total=");
                                sb.append(dwcVar.P);
                                sb.append(" frozen=");
                                sb.append(dwcVar.g0 != null);
                                lf4.b(sb.toString());
                            }
                            dwcVar.Q = f;
                            dwcVar.R = f2;
                            dwcVar.U = z;
                            dwcVar.p();
                            if (!z) {
                                int i = 0;
                                for (boolean z2 : dwcVar.h(dwcVar.b(), dwcVar.Q, dwcVar.R)) {
                                    if (z2) {
                                        i++;
                                    }
                                }
                                StringBuilder m = gp9.m(i, "VoiceLive: field: trim applied, ", " of ");
                                m.append(dwcVar.b().size());
                                m.append(" words cut, text ");
                                m.append(dwcVar.n.length());
                                m.append(" chars");
                                lf4.b(m.toString());
                            }
                        }
                    }
                    am.g3(this, 50L);
                    break;
                }
                break;
            default:
                if (dwcVar.c != 0) {
                    dwcVar.t();
                    if (dwcVar.c != 0) {
                        am.g3(this, 250L);
                        break;
                    }
                }
                break;
        }
    }
}
