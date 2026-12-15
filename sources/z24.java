// default package

import android.content.Context;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class z24 extends u34 {
    public final /* synthetic */ e F0;
    public final /* synthetic */ boolean G0;
    public final /* synthetic */ m54 H0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z24(m54 m54Var, Context context, rxb rxbVar, e eVar, boolean z) {
        super(m54Var, context, rxbVar);
        this.H0 = m54Var;
        this.F0 = eVar;
        this.G0 = z;
    }

    @Override // r3a
    public final void j() {
        a34 a34Var = this.H0.D0;
        if (a34Var != null) {
            a34Var.invalidate();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // r3a
    public final void o(int i, int i2) {
        m54 m54Var = this.H0;
        bx3 bx3Var = m54Var.g2;
        int i3 = m54Var.F1;
        int i4 = i - i3;
        int i5 = i2 - i3;
        int i6 = m54Var.d1;
        my6 d0 = my6.d0(i6);
        ArrayList arrayList = m54Var.e1;
        arrayList.add(i5, (TLRPC.TL_messages_stickerSet) arrayList.remove(i4));
        byte b = 0;
        Collections.sort(d0.t0(0), new s01(this, (byte) 4));
        ArrayList arrayList2 = m54Var.F2;
        if (arrayList2 != null) {
            arrayList2.clear();
            m54Var.F2.addAll(arrayList);
        }
        m54Var.C();
        bm.r(bx3Var);
        bm.g3(bx3Var, 1500L);
        my6 d02 = my6.d0(i6);
        d02.Y[0] = my6.s(d02.H[0]);
        TLRPC.TL_messages_reorderStickerSets tL_messages_reorderStickerSets = new TLRPC.TL_messages_reorderStickerSets();
        tL_messages_reorderStickerSets.masks = false;
        tL_messages_reorderStickerSets.emojis = false;
        for (int i7 = m54Var.f0; i7 < arrayList.size(); i7 = s9f.c(i7, 1, ((TLRPC.TL_messages_stickerSet) arrayList.get(i7)).set.id, tL_messages_reorderStickerSets.order)) {
        }
        ConnectionsManager.getInstance(i6).sendRequest(tL_messages_reorderStickerSets, new eh2(b));
        ov7 f = ov7.f(i6);
        byte b2 = 2;
        f.k(ov7.z0, 0, Boolean.TRUE);
        m54Var.Y(true);
        if (doa.W) {
            doa.N();
            e eVar = this.F0;
            if (eVar != null) {
                m41.b0(eVar).L(R.raw.filter_reorder, fi6.M0(2131751296, null), fi6.M0(2131751295, null), fi6.N0("Settings"), new hh0(eVar, b2)).j();
                return;
            }
            FrameLayout frameLayout = m54Var.r;
            if (frameLayout != null) {
                new m41(frameLayout, m54Var.a2).I(R.raw.filter_reorder, fi6.M0(2131751296, null), fi6.M0(2131751295, null)).j();
            }
        }
    }

    @Override // r3a
    public final void p() {
        m54 m54Var = this.H0;
        m54Var.Z();
        a34 a34Var = m54Var.D0;
        if (a34Var != null) {
            a34Var.invalidate();
        }
        invalidate();
        n44 n44Var = m54Var.u1;
        if (n44Var != null) {
            n44Var.t();
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        if (getTranslationY() != f) {
            super.setTranslationY(f);
            if (this.G0) {
                return;
            }
            this.H0.y0.invalidate();
        }
    }
}
