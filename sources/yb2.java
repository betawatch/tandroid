// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class yb2 extends yg0 {
    public final xb2 K;
    public final /* synthetic */ e L;
    public final /* synthetic */ boolean M;
    public final /* synthetic */ z6c N;
    public final /* synthetic */ cc2 O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yb2(cc2 cc2Var, Context context, e eVar, boolean z, z6c z6cVar) {
        super(context);
        this.O = cc2Var;
        this.L = eVar;
        this.M = z;
        this.N = z6cVar;
        this.K = new xb2(this);
    }

    @Override // yg0, android.view.View
    public final void onDraw(Canvas canvas) {
        long j;
        cc2 cc2Var = this.O;
        if (!cc2Var.b || this.e != null) {
            super.onDraw(canvas);
            return;
        }
        xb2 xb2Var = this.K;
        xb2Var.F.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        xb2Var.a = true;
        xb2Var.v = true;
        xb2Var.J = this.N;
        Integer num = cc2Var.c;
        if (num != null) {
            xb2Var.z = num.intValue();
        }
        wx1 wx1Var = cc2Var.K;
        if (wx1Var != null) {
            j = wx1Var.a();
        } else {
            e eVar = this.L;
            j = eVar instanceof gjc ? -((gjc) eVar).a : 0L;
        }
        lpb.h(j, canvas, this.a, xb2Var);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (!this.M || !getImageReceiver().D()) {
            accessibilityNodeInfo.setVisibleToUser(false);
        } else {
            accessibilityNodeInfo.setText(uo6.M0(2131754793, null));
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, uo6.M0(2131747382, null)));
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.O.b && this.K.a(this, motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }
}
