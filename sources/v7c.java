// default package

import android.os.SystemClock;
import android.text.TextUtils;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class v7c implements sn3 {
    public final /* synthetic */ Integer a;
    public final /* synthetic */ a87 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;

    public v7c(Integer num, a87 a87Var, int i, long j, long j2) {
        this.a = num;
        this.b = a87Var;
        this.c = i;
        this.d = j;
        this.e = j2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // sn3
    public final void a(String str, int[] iArr, boolean z) {
        if (z) {
            HashMap hashMap = x7c.U;
            Integer num = this.a;
            hashMap.remove(num);
            x7c.T.remove(num);
        }
        a87 a87Var = this.b;
        if (str == null) {
            x7c.r(a87Var);
            return;
        }
        TLRPC.Message message = a87Var.k;
        if (z) {
            gl.e3(new ge(a87Var, message, str, iArr, this.c, this.d, (byte) 6), Math.max(0L, 350 - (SystemClock.elapsedRealtime() - this.e)));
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
        x7c.u(a87Var);
        nr7.f(this.c).k(nr7.A1, a87Var, null, null, Boolean.TRUE, Boolean.FALSE);
    }

    public final void b(boolean z, String str, long j, long j2) {
        uc1 uc1Var;
        a87 a87Var = this.b;
        Integer valueOf = Integer.valueOf(x7c.v(a87Var));
        if (!z) {
            x7c.q(valueOf);
            return;
        }
        if (x7c.T.containsKey(valueOf)) {
            x7c.V.put(valueOf, a87Var);
            uc1 uc1Var2 = x7c.W;
            if (uc1Var2 == null) {
                e S = LaunchActivity.S();
                if (S == null || S.getContext() == null) {
                    return;
                }
                uc1 uc1Var3 = new uc1(S, str, new nxa((byte) 9));
                x7c.W = uc1Var3;
                uc1Var = uc1Var3;
            } else {
                uc1Var = uc1Var2;
            }
            uc1Var.h(j, j2, true);
        }
    }
}
