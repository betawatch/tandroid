// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class x74 extends FrameLayout implements ypd {
    public int a;
    public boolean b;
    public final FrameLayout c;
    public final /* synthetic */ i94 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x74(i94 i94Var, Context context) {
        super(context);
        this.d = i94Var;
        grd grdVar = hrd.a;
        ip ipVar = new ip(getContext(), false, false, false);
        ipVar.b(0.3f, 250L, c93.h);
        ipVar.setTextSize(an.M(14.0f));
        ipVar.setTypeface(an.o());
        int i = fqd.Bi;
        bqd bqdVar = i94Var.d2;
        hrd.U(ipVar, i, bqdVar);
        ipVar.setGravity(17);
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.c = frameLayout;
        frameLayout.setBackground(xpd.e(i94Var.x(fqd.xi), 8.0f));
        frameLayout.addView(ipVar, hyg.e(-1, -2, 17));
        addView(frameLayout, hyg.c(-1.0f, -1));
        n09 n09Var = new n09(bqdVar, getContext(), false);
        n09Var.setIcon(R.raw.unlock_icon);
        addView(n09Var, hyg.c(-1.0f, -1));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        setPadding(an.M(6.0f), an.M(11.0f), an.M(6.0f), an.M(11.0f));
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + getPaddingTop() + an.M(44.0f), TLObject.FLAG_30));
    }

    @Override // ypd
    public final void updateColors() {
        try {
            int x = this.d.x(fqd.xi);
            FrameLayout frameLayout = this.c;
            if (frameLayout != null && (x != this.a || this.b != fqd.I.o())) {
                this.b = fqd.I.o();
                this.a = x;
                fqd.G1(frameLayout.getBackground(), x, false);
                fqd.G1(frameLayout.getBackground(), xpd.b(x), true);
                frameLayout.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }
}
