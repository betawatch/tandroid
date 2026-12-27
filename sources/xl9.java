// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class xl9 extends e11 {
    public final ArrayList R1;
    public final ArrayList S1;
    public final TLRPC.Chat T1;
    public final wc5 U1;
    public wl9 V1;
    public sl9 W1;

    public xl9(e eVar, hoc hocVar, TLRPC.Chat chat) {
        super(eVar, false);
        this.R1 = new ArrayList();
        this.S1 = new ArrayList();
        this.t1 = 0.3f;
        this.T1 = chat;
        ArrayList<TL_stories.TL_myBoost> arrayList = hocVar.my_boosts;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            TL_stories.TL_myBoost tL_myBoost = arrayList.get(i);
            i++;
            TL_stories.TL_myBoost tL_myBoost2 = tL_myBoost;
            TLRPC.Peer peer = tL_myBoost2.peer;
            if (peer != null && cm3.n(peer) != (-chat.id)) {
                this.S1.add(tL_myBoost2);
            }
        }
        vt0 vt0Var = new vt0(getContext(), this.K0, this.m1);
        vt0Var.setClickable(true);
        vt0Var.setOrientation(1);
        vt0Var.setPadding(an.M(8.0f), an.M(8.0f), an.M(8.0f), an.M(8.0f));
        hrd.h(fqd.b5, this.K0, vt0Var);
        wc5 wc5Var = new wc5(getContext(), this.K0);
        this.U1 = wc5Var;
        wc5Var.k();
        wc5Var.setCounterColor(-6785796);
        wc5Var.setOnClickListener(new o59(this, chat, (byte) 6));
        vt0Var.addView(wc5Var, hyg.r(-1, 48, 87));
        ViewGroup viewGroup = this.b;
        int i2 = this.v0;
        viewGroup.addView(vt0Var, hyg.f(-2.0f, -1, 87, i2, 0, i2, 0));
        pn9 pn9Var = this.m1;
        int i3 = this.v0;
        pn9Var.setPadding(i3, 0, i3, an.M(64.0f));
        this.m1.setOnItemClickListener(new k0(this, chat, (byte) 20));
        D();
        S0();
        U0(false);
        p51.a(this.c, new rl9());
    }

    @Override // e11
    public final on9 C0(pn9 pn9Var) {
        return new tl9(this);
    }

    @Override // e11
    public final CharSequence F0() {
        return oo6.M0(2131753276, null);
    }

    public final void U0(boolean z) {
        wc5 wc5Var = this.U1;
        wc5Var.setShowZero(false);
        ArrayList arrayList = this.R1;
        if (arrayList.size() > 1) {
            wc5Var.i(oo6.M0(2131753271, null), z, true);
        } else {
            wc5Var.i(oo6.M0(2131753276, null), z, true);
        }
        wc5Var.c(arrayList.size(), z);
        wc5Var.setEnabled(arrayList.size() > 0);
    }

    @Override // d01
    public final void j0() {
        this.W1.start();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.W1 = new sl9(this);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.W1.cancel();
    }
}
