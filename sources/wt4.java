// default package

import android.os.Trace;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.Iterator;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class wt4 implements ViewTreeObserver.OnDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ View b;

    public /* synthetic */ wt4(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                ((yt4) view).e.incrementAndGet();
                return;
            default:
                bd bdVar = (bd) view;
                Trace.beginSection("OnDraw");
                try {
                    Iterator it = ((ed9) bdVar.b).iterator();
                    while (it.hasNext()) {
                        ((b35) it.next()).a();
                    }
                    return;
                } finally {
                    Trace.endSection();
                    bdVar.forceLayout();
                }
        }
    }
}
