// default package

import java.util.Locale;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class vvc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dwc b;

    public /* synthetic */ vvc(dwc dwcVar, byte b) {
        this.a = b;
        this.b = dwcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        dwc dwcVar = this.b;
        switch (b) {
            case 0:
                if (dwcVar.c == 2) {
                    if (dwcVar.y != 0) {
                        StringBuilder sb = new StringBuilder("VoiceLive: self-check ok: chunks=");
                        sb.append(dwcVar.y);
                        sb.append(" in=");
                        sb.append(dwcVar.w);
                        sb.append("B out=");
                        sb.append(dwcVar.x);
                        sb.append("B (ratio ");
                        sb.append(dwcVar.x > 0 ? String.format(Locale.US, "%.2f", Double.valueOf(dwcVar.w / dwcVar.x)) : "-");
                        sb.append(", expect 3.00 at 48 kHz) source=");
                        gp9.s(dwcVar.F == 2 ? "AudioRecorderV2" : "none", sb);
                        break;
                    } else {
                        lf4.l("VoiceLive: SELF-CHECK FAILED: no PCM from the recorder tap 1.5 s after lock (neither MediaController nor AudioCapture fed it)");
                        break;
                    }
                }
                break;
            case 1:
                if (dwcVar.c == 2) {
                    dwcVar.u();
                    break;
                }
                break;
            case 2:
                dwcVar.t();
                hw1 hw1Var = dwcVar.b.a.E3;
                if (hw1Var != null) {
                    hw1Var.presentFragment(new zwa());
                    break;
                }
                break;
            default:
                boolean z = dwcVar.c == 4;
                dwcVar.i("field send preview", false);
                uvc uvcVar = dwcVar.L;
                if (uvcVar != null) {
                    am.g3(new xvc(dwcVar, uvcVar, b2), z ? 470L : 60L);
                    break;
                }
                break;
        }
    }
}
