// default package

import android.content.Context;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class w54 extends r64 {
    public final /* synthetic */ e I0;
    public final /* synthetic */ boolean J0;
    public final /* synthetic */ i84 K0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w54(i84 i84Var, Context context, f6c f6cVar, e eVar, boolean z) {
        super(i84Var, context, f6cVar);
        this.K0 = i84Var;
        this.I0 = eVar;
        this.J0 = z;
    }

    @Override // nba
    public final void j() {
        x54 x54Var = this.K0.G0;
        if (x54Var != null) {
            x54Var.invalidate();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // nba
    public final void o(int i, int i2) {
        i84 i84Var = this.K0;
        rz3 rz3Var = i84Var.i2;
        int i3 = i84Var.I1;
        int i4 = i - i3;
        int i5 = i2 - i3;
        int i6 = i84Var.g1;
        l47 d0 = l47.d0(i6);
        ArrayList arrayList = i84Var.h1;
        arrayList.add(i5, (TLRPC.TL_messages_stickerSet) arrayList.remove(i4));
        byte b = 0;
        Collections.sort(d0.t0(0), new i11(this, (byte) 4));
        ArrayList arrayList2 = i84Var.H2;
        if (arrayList2 != null) {
            arrayList2.clear();
            i84Var.H2.addAll(arrayList);
        }
        i84Var.B();
        cm.r(rz3Var);
        cm.g3(rz3Var, 1500L);
        l47 d02 = l47.d0(i6);
        d02.b0[0] = l47.s(d02.K[0]);
        TLRPC.TL_messages_reorderStickerSets tL_messages_reorderStickerSets = new TLRPC.TL_messages_reorderStickerSets();
        tL_messages_reorderStickerSets.masks = false;
        tL_messages_reorderStickerSets.emojis = false;
        for (int i7 = i84Var.i0; i7 < arrayList.size(); i7 = mke.f(i7, 1, ((TLRPC.TL_messages_stickerSet) arrayList.get(i7)).set.id, tL_messages_reorderStickerSets.order)) {
        }
        ConnectionsManager.getInstance(i6).sendRequest(tL_messages_reorderStickerSets, new hi2(b));
        v18 f = v18.f(i6);
        byte b2 = 2;
        f.k(v18.z0, 0, Boolean.TRUE);
        i84Var.X(true);
        if (hwa.W) {
            hwa.N();
            e eVar = this.I0;
            if (eVar != null) {
                d51.b0(eVar).L(R.raw.filter_reorder, on6.M0(2131751296, null), on6.M0(2131751295, null), on6.N0("Settings"), new sh0(eVar, b2)).j();
                return;
            }
            FrameLayout frameLayout = i84Var.r;
            if (frameLayout != null) {
                new d51(frameLayout, i84Var.d2).I(R.raw.filter_reorder, on6.M0(2131751296, null), on6.M0(2131751295, null)).j();
            }
        }
    }

    @Override // nba
    public final void p() {
        i84 i84Var = this.K0;
        i84Var.Y();
        x54 x54Var = i84Var.G0;
        if (x54Var != null) {
            x54Var.invalidate();
        }
        invalidate();
        j74 j74Var = i84Var.x1;
        if (j74Var != null) {
            j74Var.t();
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        if (getTranslationY() != f) {
            super.setTranslationY(f);
            if (this.J0) {
                return;
            }
            this.K0.B0.invalidate();
        }
    }
}
