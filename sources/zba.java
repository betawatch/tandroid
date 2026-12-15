// default package

import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class zba implements View.OnKeyListener {
    public boolean a;
    public final /* synthetic */ HashSet b;
    public final /* synthetic */ Runnable c;
    public final /* synthetic */ cca d;

    public zba(cca ccaVar, HashSet hashSet, Runnable runnable) {
        this.d = ccaVar;
        this.b = hashSet;
        this.c = runnable;
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        cca ccaVar = this.d;
        ArrayList arrayList = ccaVar.e;
        if (i == 67) {
            if (keyEvent.getAction() == 0) {
                this.a = ccaVar.b.length() == 0;
                return false;
            }
            if (keyEvent.getAction() == 1 && this.a && !arrayList.isEmpty()) {
                ccaVar.a((lj5) o40.h(1, arrayList), this.b, this.c);
                return true;
            }
        }
        return false;
    }
}
