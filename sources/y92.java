// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class y92 extends lf0 {
    public final x92 H;
    public final /* synthetic */ e I;
    public final /* synthetic */ boolean J;
    public final /* synthetic */ iwb K;
    public final /* synthetic */ ca2 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y92(ca2 ca2Var, Context context, e eVar, boolean z, iwb iwbVar) {
        super(context);
        this.L = ca2Var;
        this.I = eVar;
        this.J = z;
        this.K = iwbVar;
        this.H = new x92(this);
    }

    @Override // lf0, android.view.View
    public final void onDraw(Canvas canvas) {
        long j;
        ca2 ca2Var = this.L;
        if (!ca2Var.b || this.e != null) {
            super.onDraw(canvas);
            return;
        }
        x92 x92Var = this.H;
        x92Var.F.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        x92Var.a = true;
        x92Var.v = true;
        x92Var.J = this.K;
        Integer num = ca2Var.c;
        if (num != null) {
            x92Var.z = num.intValue();
        }
        kw1 kw1Var = ca2Var.H;
        if (kw1Var != null) {
            j = kw1Var.a();
        } else {
            e eVar = this.I;
            j = eVar instanceof f8c ? -((f8c) eVar).a : 0L;
        }
        hfb.h(j, canvas, this.a, x92Var);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (!this.J || !getImageReceiver().E()) {
            accessibilityNodeInfo.setVisibleToUser(false);
        } else {
            accessibilityNodeInfo.setText(kh6.M0(2131754793, null));
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, kh6.M0(2131747483, null)));
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.L.b && this.H.a(this, motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }
}
