// default package

import java.util.concurrent.ConcurrentLinkedQueue;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class yl6 {
    public final yj5 a;
    public boolean c;
    public volatile boolean d;
    public Thread e;
    public final ConcurrentLinkedQueue b = new ConcurrentLinkedQueue();
    public long f = 1;

    public yl6(yj5 yj5Var) {
        this.a = yj5Var;
    }

    public static boolean a() {
        return DictationAsr.a0() && cq7.g1().getBoolean("asr_live_captions", false);
    }
}
