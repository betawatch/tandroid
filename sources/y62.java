// default package

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class y62 extends ye9 {
    public final /* synthetic */ byte g3;
    public final /* synthetic */ ChatAttachAlertPhotoLayout h3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y62(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, Context context, ewb ewbVar, byte b) {
        super(context, ewbVar);
        this.g3 = b;
        this.h3 = chatAttachAlertPhotoLayout;
    }

    @Override // ye9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        switch (this.g3) {
            case 1:
                if (motionEvent.getAction() != 0 || motionEvent.getY() >= this.h3.d.f3.b[0] - am.M(80.0f)) {
                    break;
                }
                break;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // ye9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.g3) {
            case 1:
                super.onLayout(z, i, i2, i3, i4);
                PhotoViewer.r0().s();
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
        }
    }

    @Override // ye9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.g3) {
            case 1:
                if (motionEvent.getAction() != 0 || motionEvent.getY() >= this.h3.d.f3.b[0] - am.M(80.0f)) {
                    break;
                }
                break;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // ye9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        switch (this.g3) {
            case 0:
                if (!this.h3.V0) {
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
