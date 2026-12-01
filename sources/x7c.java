// default package

import android.os.SystemClock;
import android.text.TextUtils;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class x7c implements rn3 {
    public final /* synthetic */ Integer a;
    public final /* synthetic */ z77 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;

    public x7c(Integer num, z77 z77Var, int i, long j, long j2) {
        this.a = num;
        this.b = z77Var;
        this.c = i;
        this.d = j;
        this.e = j2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // rn3
    public final void a(String str, int[] iArr, boolean z) {
        if (z) {
            HashMap hashMap = z7c.U;
            Integer num = this.a;
            hashMap.remove(num);
            z7c.T.remove(num);
        }
        z77 z77Var = this.b;
        if (str == null) {
            z7c.r(z77Var);
            return;
        }
        TLRPC.Message message = z77Var.k;
        if (z) {
            gl.e3(new ge(z77Var, message, str, iArr, this.c, this.d, (byte) 6), Math.max(0L, 350 - (SystemClock.elapsedRealtime() - this.e)));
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
        z7c.u(z77Var);
        or7.f(this.c).k(or7.A1, z77Var, null, null, Boolean.TRUE, Boolean.FALSE);
    }

    public final void b(boolean z, String str, long j, long j2) {
        uc1 uc1Var;
        z77 z77Var = this.b;
        Integer valueOf = Integer.valueOf(z7c.v(z77Var));
        if (!z) {
            z7c.q(valueOf);
            return;
        }
        if (z7c.T.containsKey(valueOf)) {
            z7c.V.put(valueOf, z77Var);
            uc1 uc1Var2 = z7c.W;
            if (uc1Var2 == null) {
                e S = LaunchActivity.S();
                if (S == null || S.getContext() == null) {
                    return;
                }
                uc1 uc1Var3 = new uc1(S, str, new oxa((byte) 9));
                z7c.W = uc1Var3;
                uc1Var = uc1Var3;
            } else {
                uc1Var = uc1Var2;
            }
            uc1Var.h(j, j2, true);
        }
    }
}
