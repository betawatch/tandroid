// default package

import android.view.View;
import android.widget.FrameLayout;
import j$.util.Objects;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class y11 implements View.OnLayoutChangeListener {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ h31 b;

    public y11(h31 h31Var, boolean z) {
        this.b = h31Var;
        this.a = z;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        d21 d21Var;
        h31 h31Var = this.b;
        l21 l21Var = h31Var.e;
        l21Var.removeOnLayoutChangeListener(this);
        if (h31Var.m) {
            l21Var.onShow();
            e eVar = h31Var.g;
            boolean z = this.a;
            if (z && (eVar instanceof onc)) {
                eVar = ((onc) eVar).c0();
            }
            FrameLayout frameLayout = h31Var.h;
            if (eVar == null || (d21Var = eVar.getBulletinDelegate()) == null) {
                if (frameLayout != null) {
                    Object tag = frameLayout.getTag(R.id.bulletin_delegate_tag);
                    if (tag instanceof d21) {
                        d21Var = (d21) tag;
                    }
                }
                d21Var = null;
            }
            h31Var.q = d21Var;
            byte b = 1;
            if (d21Var == null && eVar != null) {
                d21Var = new jg0(eVar, b);
                h31Var.q = d21Var;
            }
            uua uuaVar = h31Var.d;
            if (uuaVar == null || !uuaVar.f) {
                h31Var.p = d21Var != null ? d21Var.e(h31Var.a) : 0;
            }
            d21 d21Var2 = h31Var.q;
            if (d21Var2 != null) {
                d21Var2.g(h31Var);
            }
            if (eVar != null) {
                eVar.setupBulletinGlass(h31Var);
            }
            if (fg7.e1().getBoolean("view_animations", true) && !h31Var.t) {
                if (l21Var != null && h31Var.r == null) {
                    h31Var.r = l21Var.createTransition();
                }
                l21Var.transitionRunningEnter = true;
                l21Var.delegate = h31Var.q;
                l21Var.invalidate();
                k21 k21Var = h31Var.r;
                Objects.requireNonNull(l21Var);
                k21Var.c(l21Var, new v11(l21Var, (byte) 1), new gs0(this, (byte) 11), new w52((byte) 2, this, z));
                return;
            }
            d21 d21Var3 = h31Var.q;
            l21Var.delegate = d21Var3;
            if (d21Var3 != null && !z) {
                d21Var3.b(l21Var.getHeight());
            }
            h31Var.l();
            l21Var.onEnterTransitionStart();
            l21Var.onEnterTransitionEnd();
            if (h31Var.v) {
                h31Var.i(true);
            }
        }
    }
}
