// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class y74 extends FrameLayout implements hrd {
    public int a;
    public boolean b;
    public final FrameLayout c;
    public final /* synthetic */ j94 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y74(j94 j94Var, Context context) {
        super(context);
        this.d = j94Var;
        psd psdVar = qsd.a;
        ip ipVar = new ip(getContext(), false, false, false);
        ipVar.b(0.3f, 250L, d93.h);
        ipVar.setTextSize(an.M(14.0f));
        ipVar.setTypeface(an.o());
        int i = ord.Bi;
        krd krdVar = j94Var.d2;
        qsd.U(ipVar, i, krdVar);
        ipVar.setGravity(17);
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.c = frameLayout;
        frameLayout.setBackground(grd.e(j94Var.x(ord.xi), 8.0f));
        frameLayout.addView(ipVar, tzg.e(-1, -2, 17));
        addView(frameLayout, tzg.c(-1.0f, -1));
        n19 n19Var = new n19(krdVar, getContext(), false);
        n19Var.setIcon(R.raw.unlock_icon);
        addView(n19Var, tzg.c(-1.0f, -1));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        setPadding(an.M(6.0f), an.M(11.0f), an.M(6.0f), an.M(11.0f));
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + getPaddingTop() + an.M(44.0f), TLObject.FLAG_30));
    }

    @Override // hrd
    public final void updateColors() {
        try {
            int x = this.d.x(ord.xi);
            FrameLayout frameLayout = this.c;
            if (frameLayout != null && (x != this.a || this.b != ord.I.o())) {
                this.b = ord.I.o();
                this.a = x;
                ord.G1(frameLayout.getBackground(), x, false);
                ord.G1(frameLayout.getBackground(), grd.b(x), true);
                frameLayout.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override // hrd
    public final void addColorKeys(HashSet hashSet) {
    }
}
