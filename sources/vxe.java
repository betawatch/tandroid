// default package

import android.os.SystemClock;
import android.text.TextUtils;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class vxe implements wp3 {
    public final /* synthetic */ Integer a;
    public final /* synthetic */ xa7 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;

    public vxe(Integer num, xa7 xa7Var, int i, long j, long j2) {
        this.a = num;
        this.b = xa7Var;
        this.c = i;
        this.d = j;
        this.e = j2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // wp3
    public final void a(String str, int[] iArr, boolean z) {
        if (z) {
            HashMap hashMap = xxe.V;
            Integer num = this.a;
            hashMap.remove(num);
            xxe.U.remove(num);
        }
        xa7 xa7Var = this.b;
        if (str == null) {
            xxe.r(xa7Var);
            return;
        }
        TLRPC.Message message = xa7Var.k;
        if (z) {
            nm.i3(new tf(xa7Var, message, str, iArr, this.c, this.d, (byte) 7), Math.max(0L, 350 - (SystemClock.elapsedRealtime() - this.e)));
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
        xxe.u(xa7Var);
        yv7.f(this.c).k(yv7.C1, xa7Var, null, null, Boolean.TRUE, Boolean.FALSE);
    }

    public final void b(boolean z, String str, long j, long j2) {
        wd1 wd1Var;
        xa7 xa7Var = this.b;
        Integer valueOf = Integer.valueOf(xxe.v(xa7Var));
        if (!z) {
            xxe.q(valueOf);
            return;
        }
        if (xxe.U.containsKey(valueOf)) {
            xxe.W.put(valueOf, xa7Var);
            wd1 wd1Var2 = xxe.X;
            if (wd1Var2 == null) {
                e T = LaunchActivity.T();
                if (T == null || T.getContext() == null) {
                    return;
                }
                wd1 wd1Var3 = new wd1(T, str, new u0b((byte) 9));
                xxe.X = wd1Var3;
                wd1Var = wd1Var3;
            } else {
                wd1Var = wd1Var2;
            }
            wd1Var.h(j, j2, true);
        }
    }
}
