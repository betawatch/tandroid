// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class w92 extends lf0 {
    public final v92 H;
    public final /* synthetic */ e I;
    public final /* synthetic */ boolean J;
    public final /* synthetic */ ewb K;
    public final /* synthetic */ aa2 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w92(aa2 aa2Var, Context context, e eVar, boolean z, ewb ewbVar) {
        super(context);
        this.L = aa2Var;
        this.I = eVar;
        this.J = z;
        this.K = ewbVar;
        this.H = new v92(this);
    }

    @Override // lf0, android.view.View
    public final void onDraw(Canvas canvas) {
        long j;
        aa2 aa2Var = this.L;
        if (!aa2Var.b || this.e != null) {
            super.onDraw(canvas);
            return;
        }
        v92 v92Var = this.H;
        v92Var.F.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        v92Var.a = true;
        v92Var.v = true;
        v92Var.J = this.K;
        Integer num = aa2Var.c;
        if (num != null) {
            v92Var.z = num.intValue();
        }
        hw1 hw1Var = aa2Var.H;
        if (hw1Var != null) {
            j = hw1Var.a();
        } else {
            e eVar = this.I;
            j = eVar instanceof z7c ? -((z7c) eVar).a : 0L;
        }
        cfb.h(j, canvas, this.a, v92Var);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (!this.J || !getImageReceiver().E()) {
            accessibilityNodeInfo.setVisibleToUser(false);
        } else {
            accessibilityNodeInfo.setText(jh6.M0(2131754793, null));
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, jh6.M0(2131747475, null)));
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
