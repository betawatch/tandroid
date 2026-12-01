// default package

import java.util.concurrent.ConcurrentLinkedQueue;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class yb6 {
    public final oa5 a;
    public boolean c;
    public volatile boolean d;
    public Thread e;
    public final ConcurrentLinkedQueue b = new ConcurrentLinkedQueue();
    public long f = 1;

    public yb6(oa5 oa5Var) {
        this.a = oa5Var;
    }

    public static boolean a() {
        return DictationAsr.G() && fg7.e1().getBoolean("asr_live_captions", false);
    }
}
