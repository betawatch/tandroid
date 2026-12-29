// default package

import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class vca implements View.OnKeyListener {
    public boolean a;
    public final /* synthetic */ HashSet b;
    public final /* synthetic */ Runnable c;
    public final /* synthetic */ yca d;

    public vca(yca ycaVar, HashSet hashSet, Runnable runnable) {
        this.d = ycaVar;
        this.b = hashSet;
        this.c = runnable;
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        yca ycaVar = this.d;
        ArrayList arrayList = ycaVar.e;
        if (i == 67) {
            if (keyEvent.getAction() == 0) {
                this.a = ycaVar.b.length() == 0;
                return false;
            }
            if (keyEvent.getAction() == 1 && this.a && !arrayList.isEmpty()) {
                ycaVar.a((rj5) h50.g(1, arrayList), this.b, this.c);
                return true;
            }
        }
        return false;
    }
}
