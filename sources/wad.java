// default package

import java.util.Locale;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class wad implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ebd b;

    public /* synthetic */ wad(ebd ebdVar, byte b) {
        this.a = b;
        this.b = ebdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ebd ebdVar = this.b;
        switch (b) {
            case 0:
                ebdVar.h(true);
                break;
            case 1:
                if (ebdVar.c == 2) {
                    if (ebdVar.y != 0) {
                        StringBuilder sb = new StringBuilder("VoiceLive: self-check ok: chunks=");
                        sb.append(ebdVar.y);
                        sb.append(" in=");
                        sb.append(ebdVar.w);
                        sb.append("B out=");
                        sb.append(ebdVar.x);
                        sb.append("B (ratio ");
                        sb.append(ebdVar.x > 0 ? String.format(Locale.US, "%.2f", Double.valueOf(ebdVar.w / ebdVar.x)) : "-");
                        sb.append(", expect 3.00 at 48 kHz) source=");
                        dg9.s(ebdVar.I == 2 ? "AudioRecorderV2" : "none", sb);
                        break;
                    } else {
                        tk4.l("VoiceLive: SELF-CHECK FAILED: no PCM from the recorder tap 1.5 s after lock (neither MediaController nor AudioCapture fed it)");
                        break;
                    }
                }
                break;
            case 2:
                if (ebdVar.c == 2) {
                    ebdVar.x();
                    break;
                }
                break;
            case 3:
                ebdVar.v();
                yx1 yx1Var = ebdVar.b.a.H3;
                if (yx1Var != null) {
                    yx1Var.presentFragment(new g8b());
                    break;
                }
                break;
            default:
                byte b2 = 4;
                boolean z = ebdVar.c == 4;
                ebdVar.j("field send preview", false);
                vad vadVar = ebdVar.R;
                if (vadVar != null) {
                    cn.h3(new a9d(ebdVar, vadVar, b2), z ? 470L : 60L);
                    break;
                }
                break;
        }
    }
}
