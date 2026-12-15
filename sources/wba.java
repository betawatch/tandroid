// default package

import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class wba implements View.OnKeyListener {
    public boolean a;
    public final /* synthetic */ HashSet b;
    public final /* synthetic */ Runnable c;
    public final /* synthetic */ zba d;

    public wba(zba zbaVar, HashSet hashSet, Runnable runnable) {
        this.d = zbaVar;
        this.b = hashSet;
        this.c = runnable;
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        zba zbaVar = this.d;
        ArrayList arrayList = zbaVar.e;
        if (i == 67) {
            if (keyEvent.getAction() == 0) {
                this.a = zbaVar.b.length() == 0;
                return false;
            }
            if (keyEvent.getAction() == 1 && this.a && !arrayList.isEmpty()) {
                zbaVar.a((ij5) o40.h(1, arrayList), this.b, this.c);
                return true;
            }
        }
        return false;
    }
}
