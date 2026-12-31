// default package

import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class v6a implements View.OnKeyListener {
    public boolean a;
    public final /* synthetic */ HashSet b;
    public final /* synthetic */ Runnable c;
    public final /* synthetic */ y6a d;

    public v6a(y6a y6aVar, HashSet hashSet, Runnable runnable) {
        this.d = y6aVar;
        this.b = hashSet;
        this.c = runnable;
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        y6a y6aVar = this.d;
        ArrayList arrayList = y6aVar.e;
        if (i == 67) {
            if (keyEvent.getAction() == 0) {
                this.a = y6aVar.b.length() == 0;
                return false;
            }
            if (keyEvent.getAction() == 1 && this.a && !arrayList.isEmpty()) {
                y6aVar.a((sg5) c50.g(1, arrayList), this.b, this.c);
                return true;
            }
        }
        return false;
    }
}
