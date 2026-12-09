// default package

import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class waa implements View.OnKeyListener {
    public boolean a;
    public final /* synthetic */ HashSet b;
    public final /* synthetic */ Runnable c;
    public final /* synthetic */ zaa d;

    public waa(zaa zaaVar, HashSet hashSet, Runnable runnable) {
        this.d = zaaVar;
        this.b = hashSet;
        this.c = runnable;
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        zaa zaaVar = this.d;
        ArrayList arrayList = zaaVar.e;
        if (i == 67) {
            if (keyEvent.getAction() == 0) {
                this.a = zaaVar.b.length() == 0;
                return false;
            }
            if (keyEvent.getAction() == 1 && this.a && !arrayList.isEmpty()) {
                zaaVar.a((mi5) k10.g(1, arrayList), this.b, this.c);
                return true;
            }
        }
        return false;
    }
}
