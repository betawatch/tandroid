// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class z92 implements m42 {
    public final /* synthetic */ e a;
    public final /* synthetic */ ege b;
    public final /* synthetic */ y61 c;

    public z92(y61 y61Var, ege egeVar, e eVar) {
        this.a = eVar;
        this.b = egeVar;
        this.c = y61Var;
    }

    @Override // m42
    public final boolean I() {
        return false;
    }

    @Override // m42
    public final void I0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        y61 y61Var = this.c;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = y61Var.s1;
        ege egeVar = this.b;
        if (i == 15) {
            e eVar = this.a;
            dl.d0(eVar.getContext(), eVar.getResourceProvider(), null, null, new y92(egeVar, (byte) 0), null);
        } else if (i == 7 || i == 8) {
            HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            if (selectedPhotosOrder.size() > 0) {
                Object obj = selectedPhotos.get(selectedPhotosOrder.get(0));
                woa woaVar = new woa();
                if (obj instanceof f17) {
                    f17 f17Var = (f17) obj;
                    String str = f17Var.h;
                    if (str != null) {
                        woaVar.c = str;
                    } else {
                        woaVar.c = f17Var.I;
                    }
                    woaVar.e = f17Var.c;
                    woaVar.f = f17Var.g;
                    woaVar.k = f17Var.s;
                    woaVar.p = f17Var.d();
                    woaVar.z = f17Var.m;
                    woaVar.q = true;
                    woaVar.o = f17Var.b;
                    CharSequence charSequence = f17Var.a;
                    woaVar.d = charSequence != null ? charSequence.toString() : null;
                    woaVar.i = f17Var.n;
                    woaVar.j = f17Var.r;
                    woaVar.h = f17Var.x;
                    woaVar.v = f17Var.S;
                    woaVar.y = f17Var;
                } else if (obj instanceof j17) {
                    j17 j17Var = (j17) obj;
                    String str2 = j17Var.h;
                    if (str2 != null) {
                        woaVar.c = str2;
                    } else {
                        woaVar.l = j17Var;
                    }
                    woaVar.e = j17Var.c;
                    woaVar.f = j17Var.g;
                    woaVar.k = j17Var.s;
                    CharSequence charSequence2 = j17Var.I;
                    woaVar.d = charSequence2 != null ? charSequence2.toString() : null;
                    woaVar.i = j17Var.n;
                    woaVar.j = j17Var.r;
                    woaVar.h = j17Var.x;
                    TLRPC.BotInlineResult botInlineResult = j17Var.N;
                    if (botInlineResult != null && j17Var.H) {
                        woaVar.m = botInlineResult;
                        woaVar.n = j17Var.O;
                    }
                    System.currentTimeMillis();
                }
                egeVar.a(new zw8(woaVar));
            }
        }
        y61Var.V(true);
    }

    @Override // m42
    public final boolean J0() {
        return false;
    }

    @Override // m42
    public final void s(o1 o1Var) {
        q28.f(this.a.getCurrentAccount()).d(o1Var);
    }

    @Override // m42
    public final void N() {
    }

    @Override // m42
    public final void l0() {
    }

    @Override // m42
    public final void D0(TLRPC.User user) {
    }

    @Override // m42
    public final void y0(Object obj) {
    }

    @Override // m42
    public final void z0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
