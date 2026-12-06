// default package

import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ys7 {
    public static final ys7[] g = new ys7[4];
    public final int a;
    public boolean c;
    public boolean d;
    public xs7 f;
    public final wu4 b = new wu4(64, 0.75f, true, (byte) 2);
    public final ArrayList e = new ArrayList();

    public ys7(int i) {
        this.a = i;
    }

    public static ys7 b(int i) {
        ys7[] ys7VarArr = g;
        if (ys7VarArr[i] == null) {
            ys7VarArr[i] = new ys7(i);
        }
        return ys7VarArr[i];
    }

    public final File a() {
        return new File(a.h(), to9.l(new StringBuilder("news_translations_"), this.a, ".dat"));
    }

    public final void c(Runnable runnable) {
        if (this.c) {
            if (runnable != null) {
                runnable.run();
            }
        } else {
            if (runnable != null) {
                this.e.add(runnable);
            }
            if (this.d) {
                return;
            }
            this.d = true;
            Utilities.e.b(new xs7(this, (byte) 1));
        }
    }
}
