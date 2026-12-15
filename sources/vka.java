// default package

import android.content.Context;
import android.widget.LinearLayout;
import java.util.HashSet;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class vka extends LinearLayout implements oxb {
    public final rxb a;
    public final dd6 b;
    public final dd6 c;
    public final o61 d;
    public final o61 e;

    public vka(Context context, rxb rxbVar) {
        super(context);
        this.a = rxbVar;
        setOrientation(1);
        int i = vxb.A6;
        dd6 a = abf.a(context, 15.0f, i, true, rxbVar);
        this.b = a;
        a.setGravity(17);
        addView(a, x2f.t(-1, -2, 55, 32, 20, 32, 0));
        dd6 a2 = abf.a(context, 13.0f, i, false, rxbVar);
        this.c = a2;
        a2.setGravity(17);
        addView(a2, x2f.s(-1, -2, 55, 32.0f, 9.33f, 32.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        o61 i2 = c4c.i(24, rxbVar, context, true);
        this.d = i2;
        o61 i3 = c4c.i(24, rxbVar, context, true);
        this.e = i3;
        linearLayout.addView(i2, x2f.q(0, 42, 1.0f, ov7.w1, 0, 0, 12, 0));
        linearLayout.addView(i3, x2f.q(0, 42, 1.0f, ov7.w1, 0, 0, 0, 0));
        addView(linearLayout, x2f.t(-1, -2, 55, 24, 18, 24, 16));
    }

    @Override // oxb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(vxb.A6));
    }

    @Override // oxb
    public final void updateColors() {
        int i = vxb.A6;
        rxb rxbVar = this.a;
        this.b.setTextColor(vxb.u0(i, rxbVar));
        this.c.setTextColor(vxb.u0(i, rxbVar));
    }
}
