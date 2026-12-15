// default package

import java.util.Locale;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zxc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hyc b;

    public /* synthetic */ zxc(hyc hycVar, byte b) {
        this.a = b;
        this.b = hycVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 2;
        hyc hycVar = this.b;
        switch (b) {
            case 0:
                hycVar.i(true);
                break;
            case 1:
                if (hycVar.c == 2) {
                    if (hycVar.y != 0) {
                        StringBuilder sb = new StringBuilder("VoiceLive: self-check ok: chunks=");
                        sb.append(hycVar.y);
                        sb.append(" in=");
                        sb.append(hycVar.w);
                        sb.append("B out=");
                        sb.append(hycVar.x);
                        sb.append("B (ratio ");
                        sb.append(hycVar.x > 0 ? String.format(Locale.US, "%.2f", Double.valueOf(hycVar.w / hycVar.x)) : "-");
                        sb.append(", expect 3.00 at 48 kHz) source=");
                        qs9.r(hycVar.F == 2 ? "AudioRecorderV2" : "none", sb);
                        break;
                    } else {
                        cg4.l("VoiceLive: SELF-CHECK FAILED: no PCM from the recorder tap 1.5 s after lock (neither MediaController nor AudioCapture fed it)");
                        break;
                    }
                }
                break;
            case 2:
                if (hycVar.c == 2) {
                    hycVar.x();
                    break;
                }
                break;
            case 3:
                hycVar.v();
                gw1 gw1Var = hycVar.b.a.E3;
                if (gw1Var != null) {
                    gw1Var.presentFragment(new mya());
                    break;
                }
                break;
            default:
                boolean z = hycVar.c == 4;
                hycVar.j("field send preview", false);
                yxc yxcVar = hycVar.O;
                if (yxcVar != null) {
                    bm.g3(new iwc(hycVar, yxcVar, b2), z ? 470L : 60L);
                    break;
                }
                break;
        }
    }
}
