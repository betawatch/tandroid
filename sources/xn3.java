// default package

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class xn3 implements jic {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ xn3(ao3 ao3Var, boolean[] zArr, long j, yn3 yn3Var) {
        this.c = ao3Var;
        this.d = zArr;
        this.b = j;
        this.e = yn3Var;
    }

    @Override // jic
    public final void a(Object obj, Object obj2) {
        TLRPC.TL_textWithEntities tL_textWithEntities;
        byte b = this.a;
        long j = this.b;
        Object obj3 = this.e;
        Object obj4 = this.c;
        Object obj5 = this.d;
        switch (b) {
            case 0:
                boolean[] zArr = (boolean[]) obj5;
                yn3 yn3Var = (yn3) obj3;
                TLRPC.TL_composedMessageWithAI tL_composedMessageWithAI = (TLRPC.TL_composedMessageWithAI) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                ((ao3) obj4).b = -1;
                if (!zArr[0]) {
                    zArr[0] = true;
                    if (tL_composedMessageWithAI != null && (tL_textWithEntities = tL_composedMessageWithAI.result_text) != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
                        ol.e3(new ui3(yn3Var, tL_composedMessageWithAI, (byte) 12), Math.max(0L, 900 - (System.currentTimeMillis() - j)));
                        break;
                    } else {
                        yn3Var.c(tL_error, null);
                        break;
                    }
                }
                break;
            case 1:
                hw6 hw6Var = (hw6) obj4;
                TL_aicompose.inputAiComposeStyle inputaicomposestyle = (TL_aicompose.inputAiComposeStyle) obj5;
                TL_aicompose.inputAiComposeStyle inputaicomposestyle2 = (TL_aicompose.inputAiComposeStyle) obj3;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (tL_error2 != null) {
                    ve4.d("aicompose.setChatStyle failed: " + tL_error2.text);
                    hw6Var.k();
                    if (hw6.j((TL_aicompose.inputAiComposeStyle) hw6Var.r1.f(j), inputaicomposestyle)) {
                        hw6Var.G1(j, inputaicomposestyle2);
                        break;
                    }
                }
                break;
            case 2:
                q0b q0bVar = (q0b) obj4;
                pd pdVar = (pd) obj5;
                k05 k05Var = (k05) obj3;
                TL_stars.starGiftDepositPayload stargiftdepositpayload = (TL_stars.starGiftDepositPayload) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (stargiftdepositpayload != null) {
                    gw5 gw5Var = new gw5(q0bVar, new boolean[1], pdVar, k05Var, this.b, stargiftdepositpayload);
                    kca kcaVar = new kca((Object) new Runnable[]{c.D(q0bVar.a).j(stargiftdepositpayload, new me7(kcaVar, gw5Var, (byte) 10))}, (Object) gw5Var, (byte) 17);
                    ol.e3(kcaVar, 5000L);
                    break;
                } else {
                    pdVar.dismiss();
                    new b41(k05Var.c, q0bVar.H0).g0(tL_error3, false);
                    break;
                }
            default:
                boolean[] zArr2 = (boolean[]) obj5;
                he7 he7Var = (he7) obj4;
                j7d j7dVar = (j7d) obj3;
                TLRPC.TL_messages_botWidgetQueryAnswer tL_messages_botWidgetQueryAnswer = (TLRPC.TL_messages_botWidgetQueryAnswer) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    ol.r(he7Var);
                    if (tL_messages_botWidgetQueryAnswer == null) {
                        String str = tL_error4 != null ? tL_error4.text : "";
                        j7dVar.b("WIDGET_RESPONSE_TIMEOUT".equals(str) ? 1 : (str == null || !str.startsWith("FLOOD_WAIT")) ? 3 : 2, null, j);
                        break;
                    } else {
                        j7dVar.b(0, c7d.D(tL_messages_botWidgetQueryAnswer.result), j);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ xn3(hw6 hw6Var, long j, TL_aicompose.inputAiComposeStyle inputaicomposestyle, TL_aicompose.inputAiComposeStyle inputaicomposestyle2) {
        this.c = hw6Var;
        this.b = j;
        this.d = inputaicomposestyle;
        this.e = inputaicomposestyle2;
    }

    public /* synthetic */ xn3(q0b q0bVar, pd pdVar, k05 k05Var, long j) {
        this.c = q0bVar;
        this.d = pdVar;
        this.e = k05Var;
        this.b = j;
    }

    public /* synthetic */ xn3(boolean[] zArr, he7 he7Var, j7d j7dVar, long j) {
        this.d = zArr;
        this.c = he7Var;
        this.e = j7dVar;
        this.b = j;
    }
}
