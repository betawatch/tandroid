// default package

import android.app.Activity;
import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class wce extends e11 {
    public static final /* synthetic */ int W1 = 0;
    public final long R1;
    public final kt9 S1;
    public final vce T1;
    public final vce U1;
    public zb V1;

    public wce(Activity activity, int i, long j, kt9 kt9Var, bqd bqdVar) {
        super(2, bqdVar, (Context) activity, false);
        vce vceVar = new vce(this, true);
        this.T1 = vceVar;
        this.U1 = new vce(this, false);
        this.a = i;
        this.R1 = j;
        this.S1 = kt9Var;
        D();
        this.B1 = an.M(6.0f);
        this.C1 = an.M(-18.0f);
        float f = this.v0 / an.p;
        this.n1.y().a(1, R.drawable.msg_close).setContentDescription(oo6.M0(2131751964, null));
        this.n1.setActionBarMenuOnItemClick(new t39(this, (byte) 25));
        ph5 ph5Var = new ph5(3);
        ph5Var.O = new rt0(this, (byte) 20);
        this.m1.setLayoutManager(ph5Var);
        this.m1.setPadding(an.M(8.0f) + this.v0, 0, an.M(8.0f) + this.v0, an.M(80.0f));
        this.m1.setItemSelectorColorProvider(new mvd((byte) 14));
        this.m1.setOnItemClickListener(new tjd((Object) this, (byte) 15));
        this.m1.l(new obb(this, (byte) 10));
        FrameLayout frameLayout = new FrameLayout(activity);
        hrd.h(fqd.b5, bqdVar, frameLayout);
        y71 y71Var = new y71(bqdVar, activity, true);
        y71Var.setRoundRadius(24);
        y71Var.i(oo6.M0(2131747396, null), false, true);
        y71Var.setOnClickListener(new w5e(this, (byte) 2));
        float f2 = f + 14.0f;
        frameLayout.addView(y71Var, hyg.d(-1, 48.0f, q28.D1, f2, 16.0f, f2, 16.0f));
        this.b.addView(frameLayout, hyg.e(-1, -2, 87));
        this.V1.O(false);
        vceVar.a();
    }

    @Override // e11
    public final on9 C0(pn9 pn9Var) {
        zb zbVar = new zb(this, pn9Var, getContext(), this.a, new thb(this, (byte) 12), this.K0, (byte) 6);
        this.V1 = zbVar;
        return zbVar;
    }

    @Override // e11
    public final CharSequence F0() {
        return oo6.M0(2131749253, null);
    }

    public final void U0() {
        int i = 0;
        while (true) {
            pn9 pn9Var = this.m1;
            if (i >= pn9Var.getChildCount()) {
                return;
            }
            if (pn9Var.getChildAt(i) instanceof ht4) {
                vce vceVar = this.T1;
                if (vceVar.e) {
                    vceVar = this.U1;
                }
                vceVar.a();
                return;
            }
            i++;
        }
    }

    @Override // d01, android.app.Dialog, android.content.DialogInterface, si0
    public final void dismiss() {
        vce vceVar = this.T1;
        if (vceVar.f >= 0) {
            ConnectionsManager.getInstance(vceVar.g.a).cancelRequest(vceVar.f, true);
            vceVar.f = -1;
        }
        vce vceVar2 = this.U1;
        if (vceVar2.f >= 0) {
            ConnectionsManager.getInstance(vceVar2.g.a).cancelRequest(vceVar2.f, true);
            vceVar2.f = -1;
        }
        super.dismiss();
    }
}
