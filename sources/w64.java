// default package

import android.content.Context;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class w64 extends r74 {
    public final /* synthetic */ e I0;
    public final /* synthetic */ boolean J0;
    public final /* synthetic */ i94 K0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w64(i94 i94Var, Context context, bqd bqdVar, e eVar, boolean z) {
        super(i94Var, context, bqdVar);
        this.K0 = i94Var;
        this.I0 = eVar;
        this.J0 = z;
    }

    @Override // uba
    public final void j() {
        x64 x64Var = this.K0.G0;
        if (x64Var != null) {
            x64Var.invalidate();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // uba
    public final void o(int i, int i2) {
        i94 i94Var = this.K0;
        t04 t04Var = i94Var.i2;
        int i3 = i94Var.I1;
        int i4 = i - i3;
        int i5 = i2 - i3;
        int i6 = i94Var.g1;
        c57 e0 = c57.e0(i6);
        ArrayList arrayList = i94Var.h1;
        arrayList.add(i5, (TLRPC.TL_messages_stickerSet) arrayList.remove(i4));
        byte b = 0;
        Collections.sort(e0.u0(0), new b21(this, (byte) 4));
        ArrayList arrayList2 = i94Var.H2;
        if (arrayList2 != null) {
            arrayList2.clear();
            i94Var.H2.addAll(arrayList);
        }
        i94Var.B();
        an.r(t04Var);
        an.i3(t04Var, 1500L);
        c57 e02 = c57.e0(i6);
        e02.b0[0] = c57.t(e02.K[0]);
        j8d j8dVar = new j8d();
        j8dVar.masks = false;
        j8dVar.emojis = false;
        for (int i7 = i94Var.i0; i7 < arrayList.size(); i7 = vsf.f(i7, 1, ((TLRPC.TL_messages_stickerSet) arrayList.get(i7)).set.id, j8dVar.order)) {
        }
        ConnectionsManager.getInstance(i6).sendRequest(j8dVar, new bj2(b));
        q28 f = q28.f(i6);
        byte b2 = 2;
        f.k(q28.z0, 0, Boolean.TRUE);
        i94Var.X(true);
        if (pwa.V) {
            pwa.P();
            e eVar = this.I0;
            if (eVar != null) {
                w51.b0(eVar).L(R.raw.filter_reorder, oo6.M0(2131751260, null), oo6.M0(2131751259, null), oo6.N0("Settings"), new qi0(eVar, b2)).j();
                return;
            }
            FrameLayout frameLayout = i94Var.r;
            if (frameLayout != null) {
                new w51(frameLayout, i94Var.d2).I(R.raw.filter_reorder, oo6.M0(2131751260, null), oo6.M0(2131751259, null)).j();
            }
        }
    }

    @Override // uba
    public final void p() {
        i94 i94Var = this.K0;
        i94Var.Y();
        x64 x64Var = i94Var.G0;
        if (x64Var != null) {
            x64Var.invalidate();
        }
        invalidate();
        j84 j84Var = i94Var.x1;
        if (j84Var != null) {
            j84Var.t();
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
