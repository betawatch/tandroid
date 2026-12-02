// default package

import java.util.concurrent.ConcurrentLinkedQueue;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class yb6 {
    public final na5 a;
    public boolean c;
    public volatile boolean d;
    public Thread e;
    public final ConcurrentLinkedQueue b = new ConcurrentLinkedQueue();
    public long f = 1;

    public yb6(na5 na5Var) {
        this.a = na5Var;
    }

    public static boolean a() {
        return DictationAsr.G() && fg7.e1().getBoolean("asr_live_captions", false);
    }
}
