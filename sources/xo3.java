// default package

import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xo3 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ float[] b;
    public final /* synthetic */ jp3 c;
    public final /* synthetic */ rcc d;
    public final /* synthetic */ boolean[] e;

    public /* synthetic */ xo3(float[] fArr, jp3 jp3Var, rcc rccVar, boolean[] zArr) {
        this.b = fArr;
        this.c = jp3Var;
        this.d = rccVar;
        this.e = zArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                final boolean[] zArr = this.e;
                final jp3 jp3Var = this.c;
                final rcc rccVar = this.d;
                final float[] fArr = this.b;
                hp3[] hp3VarArr = DictationAsr.a;
                if (!zArr[0]) {
                    if (jp3Var != null) {
                        hp3 hp3Var = (hp3) jp3Var.b;
                        final Runnable[] runnableArr = {null};
                        if (!DictationAsr.G(hp3Var) && !DictationAsr.B(hp3Var) && !DictationAsr.Z(hp3Var)) {
                            wf7 wf7Var = new wf7(runnableArr, zArr, jp3Var, rccVar, xp3.t(jp3Var.s()), new long[2]);
                            runnableArr[0] = wf7Var;
                            DictationAsr.j(wf7Var);
                        }
                        DictationAsr.z0(hp3Var, false, new ip3() { // from class: ap3
                            @Override // ip3
                            public final void a(boolean z) {
                                Runnable[] runnableArr2 = runnableArr;
                                rcc rccVar2 = rccVar;
                                boolean[] zArr2 = zArr;
                                jp3 jp3Var2 = jp3Var;
                                float[] fArr2 = fArr;
                                hp3[] hp3VarArr2 = DictationAsr.a;
                                Runnable runnable = runnableArr2[0];
                                if (runnable != null) {
                                    DictationAsr.f0(runnable);
                                    runnableArr2[0] = null;
                                    rccVar2.b(false, null, 0L, 0L);
                                }
                                if (zArr2[0]) {
                                    return;
                                }
                                if (z) {
                                    new Thread(new xo3(fArr2, jp3Var2, rccVar2, zArr2), "DictationAsrFile").start();
                                    return;
                                }
                                if (!DictationAsr.Z((hp3) jp3Var2.b)) {
                                    rccVar2.a(null, null, true);
                                    return;
                                }
                                String s = jp3Var2.s();
                                HashMap hashMap = tcc.U;
                                Integer num = rccVar2.a;
                                hashMap.remove(num);
                                tcc.T.remove(num);
                                tcc.s(rccVar2.b, s);
                            }
                        });
                        break;
                    } else {
                        xa7 xa7Var = rccVar.b;
                        Integer valueOf = Integer.valueOf(tcc.v(xa7Var));
                        int i = xa7Var.K1;
                        tcc.q(valueOf);
                        tcc.T.remove(valueOf);
                        tcc.U.remove(valueOf);
                        HashMap hashMap = tcc.Q;
                        if (hashMap != null) {
                            hashMap.remove(valueOf);
                        }
                        if (o21.a) {
                            zf4.b("local transcription of msg_id=" + xa7Var.f1() + ": unknown language, no words");
                        }
                        TLRPC.Message message = xa7Var.k;
                        message.voiceTranscription = "";
                        message.voiceTranscriptionWords = null;
                        message.voiceTranscriptionLocal = true;
                        message.voiceTranscriptionFinal = true;
                        message.voiceTranscriptionOpen = true;
                        message.voiceTranscriptionId = 0L;
                        tcc.u(xa7Var);
                        ov7 f = ov7.f(i);
                        Boolean bool = Boolean.TRUE;
                        f.k(ov7.C1, xa7Var, null, null, bool, bool);
                        break;
                    }
                }
                break;
            default:
                float[] fArr2 = this.b;
                jp3 jp3Var2 = this.c;
                rcc rccVar2 = this.d;
                boolean[] zArr2 = this.e;
                try {
                    DictationAsr.t0(fArr2, jp3Var2, rccVar2, zArr2, true);
                    break;
                } catch (Throwable th) {
                    zf4.e("Dictation: tinyasr: transcription failed", th);
                    bm.f3(new wo3(zArr2, rccVar2, (byte) 1));
                }
        }
    }

    public /* synthetic */ xo3(boolean[] zArr, jp3 jp3Var, rcc rccVar, float[] fArr) {
        this.e = zArr;
        this.c = jp3Var;
        this.d = rccVar;
        this.b = fArr;
    }
}
