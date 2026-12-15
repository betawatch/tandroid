// default package

import java.util.Locale;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class wxc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fyc b;

    public /* synthetic */ wxc(fyc fycVar, byte b) {
        this.a = b;
        this.b = fycVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        fyc fycVar = this.b;
        switch (b) {
            case 0:
                fycVar.i(true);
                break;
            case 1:
                if (fycVar.c == 2) {
                    if (fycVar.y != 0) {
                        StringBuilder sb = new StringBuilder("VoiceLive: self-check ok: chunks=");
                        sb.append(fycVar.y);
                        sb.append(" in=");
                        sb.append(fycVar.w);
                        sb.append("B out=");
                        sb.append(fycVar.x);
                        sb.append("B (ratio ");
                        sb.append(fycVar.x > 0 ? String.format(Locale.US, "%.2f", Double.valueOf(fycVar.w / fycVar.x)) : "-");
                        sb.append(", expect 3.00 at 48 kHz) source=");
                        ps9.r(fycVar.F == 2 ? "AudioRecorderV2" : "none", sb);
                        break;
                    } else {
                        bg4.l("VoiceLive: SELF-CHECK FAILED: no PCM from the recorder tap 1.5 s after lock (neither MediaController nor AudioCapture fed it)");
                        break;
                    }
                }
                break;
            case 2:
                if (fycVar.c == 2) {
                    fycVar.x();
                    break;
                }
                break;
            case 3:
                fycVar.v();
                gw1 gw1Var = fycVar.b.a.E3;
                if (gw1Var != null) {
                    gw1Var.presentFragment(new lya());
                    break;
                }
                break;
            default:
                boolean z = fycVar.c == 4;
                fycVar.j("field send preview", false);
                vxc vxcVar = fycVar.O;
                if (vxcVar != null) {
                    bm.g3(new xxc(fycVar, vxcVar, b2), z ? 470L : 60L);
                    break;
                }
                break;
        }
    }
}
