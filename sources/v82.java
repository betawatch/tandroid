// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class v82 extends un9 {
    public final /* synthetic */ byte i3;
    public final /* synthetic */ ChatAttachAlertPhotoLayout j3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v82(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, Context context, z6c z6cVar, byte b) {
        super(context, z6cVar);
        this.i3 = b;
        this.j3 = chatAttachAlertPhotoLayout;
    }

    @Override // un9
    public final void Q0(Canvas canvas, RectF rectF, long j) {
        switch (this.i3) {
            case 1:
                boolean z = ChatAttachAlertPhotoLayout.T1;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.j3;
                if (chatAttachAlertPhotoLayout.C0()) {
                    int itemDecorationCount = getItemDecorationCount();
                    for (int i = 0; i < itemDecorationCount; i++) {
                        Object b0 = b0(i);
                        if (b0 instanceof fv5) {
                            ((fv5) b0).e(canvas, rectF);
                        }
                    }
                    chatAttachAlertPhotoLayout.e1.a(canvas, rectF, j);
                    break;
                } else {
                    super.Q0(canvas, rectF, j);
                    break;
                }
            default:
                super.Q0(canvas, rectF, j);
                break;
        }
    }

    @Override // un9, fv5
    public final void a(txb txbVar, RectF rectF) {
        switch (this.i3) {
            case 1:
                boolean z = ChatAttachAlertPhotoLayout.T1;
                if (!this.j3.C0()) {
                    super.a(txbVar, rectF);
                    break;
                } else {
                    txbVar.b = true;
                    break;
                }
            default:
                super.a(txbVar, rectF);
                break;
        }
    }

    @Override // un9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.i3) {
            case 1:
                super.dispatchDraw(canvas);
                gi5 gi5Var = this.j3.e1;
                if (gi5Var != null) {
                    gi5Var.a(canvas, null, getDrawingTime());
                    break;
                }
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // un9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        switch (this.i3) {
            case 1:
                gi5 gi5Var = this.j3.e1;
                if (gi5Var == null || gi5Var.d || !gi5Var.b.g() || !(view.getLayoutParams() instanceof ho9)) {
                    break;
                }
                break;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // un9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        switch (this.i3) {
            case 1:
                if (motionEvent.getAction() != 0 || motionEvent.getY() >= this.j3.d.i3.b[0] - cn.M(80.0f)) {
                    break;
                }
                break;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // un9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.i3) {
            case 1:
                super.onLayout(z, i, i2, i3, i4);
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.j3;
                ci5 ci5Var = chatAttachAlertPhotoLayout.d1;
                if (ci5Var != null) {
                    ci5Var.i();
                }
                chatAttachAlertPhotoLayout.W0();
                PhotoViewer.r0().t();
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
        }
    }

    @Override // un9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.i3) {
            case 1:
                if (motionEvent.getAction() != 0 || motionEvent.getY() >= this.j3.d.i3.b[0] - cn.M(80.0f)) {
                    break;
                }
                break;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // un9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        switch (this.i3) {
            case 0:
                if (!this.j3.Y0) {
                    super.requestLayout();
                    break;
                }
                break;
            default:
                super.requestLayout();
                break;
        }
    }
}
