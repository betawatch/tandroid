// default package

import android.os.SystemClock;
import android.text.TextUtils;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ycc implements ip3 {
    public final /* synthetic */ Integer a;
    public final /* synthetic */ ab7 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;

    public ycc(Integer num, ab7 ab7Var, int i, long j, long j2) {
        this.a = num;
        this.b = ab7Var;
        this.c = i;
        this.d = j;
        this.e = j2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ip3
    public final void a(String str, int[] iArr, boolean z) {
        if (z) {
            HashMap hashMap = adc.U;
            Integer num = this.a;
            hashMap.remove(num);
            adc.T.remove(num);
        }
        ab7 ab7Var = this.b;
        if (str == null) {
            adc.r(ab7Var);
            return;
        }
        TLRPC.Message message = ab7Var.k;
        if (z) {
            bm.g3(new bf(ab7Var, message, str, iArr, this.c, this.d, (byte) 7), Math.max(0L, 350 - (SystemClock.elapsedRealtime() - this.e)));
            return;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        message.voiceTranscription = str;
        message.voiceTranscriptionWords = iArr;
        message.voiceTranscriptionLocal = true;
        message.voiceTranscriptionFinal = false;
        message.voiceTranscriptionOpen = true;
        adc.u(ab7Var);
        rv7.f(this.c).k(rv7.C1, ab7Var, null, null, Boolean.TRUE, Boolean.FALSE);
    }

    public final void b(boolean z, String str, long j, long j2) {
        ud1 ud1Var;
        ab7 ab7Var = this.b;
        Integer valueOf = Integer.valueOf(adc.v(ab7Var));
        if (!z) {
            adc.q(valueOf);
            return;
        }
        if (adc.T.containsKey(valueOf)) {
            adc.V.put(valueOf, ab7Var);
            ud1 ud1Var2 = adc.W;
            if (ud1Var2 == null) {
                e S = LaunchActivity.S();
                if (S == null || S.getContext() == null) {
                    return;
                }
                ud1 ud1Var3 = new ud1(S, str, new gxa((byte) 11));
                adc.W = ud1Var3;
                ud1Var = ud1Var3;
            } else {
                ud1Var = ud1Var2;
            }
            ud1Var.i(j, j2, true);
        }
    }
}
