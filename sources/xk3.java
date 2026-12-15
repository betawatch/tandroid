// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import org.telegram.messenger.beta.R;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class xk3 extends i02 {
    public final /* synthetic */ Object A0;
    public final /* synthetic */ byte z0 = 3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xk3(lr9 lr9Var, Context context, rxb rxbVar) {
        super(R.drawable.send_plane_24, rxbVar, context, true);
        this.A0 = lr9Var;
    }

    @Override // i02
    public final boolean b() {
        switch (this.z0) {
            case 0:
            case 1:
                return false;
            case 2:
                return ((pp9) this.A0).j0();
            default:
                return super.b();
        }
    }

    @Override // i02
    public final boolean f() {
        byte b = this.z0;
        Object obj = this.A0;
        switch (b) {
            case 2:
                if (((pp9) obj).M0 || this.w > 0) {
                    break;
                }
                break;
            case 3:
                if (((lr9) obj).a0 || this.w > 0) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // i02
    public final int getFillColor() {
        byte b = this.z0;
        Object obj = this.A0;
        switch (b) {
            case 1:
                int i = vxb.ig;
                Drawable[] drawableArr = PhotoViewer.f9;
                return ((PhotoViewer) obj).y0(i);
            case 4:
                return vxb.u0(vxb.M5, ((qna) obj).H0);
            default:
                return super.getFillColor();
        }
    }

    @Override // i02
    public final boolean j() {
        switch (this.z0) {
            case 0:
            case 1:
            case 4:
                return true;
            case 2:
            case 3:
            default:
                return super.j();
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        switch (this.z0) {
            case 0:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setText(fi6.G(((nm3) this.A0).K2.size(), "AccDescrShareInChats", new Object[0]));
                accessibilityNodeInfo.setClassName(Button.class.getName());
                accessibilityNodeInfo.setLongClickable(true);
                accessibilityNodeInfo.setClickable(true);
                break;
            default:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xk3(pp9 pp9Var, Context context, int i, rxb rxbVar) {
        super(i, rxbVar, context, true);
        this.A0 = pp9Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xk3(qna qnaVar, Context context, rxb rxbVar) {
        super(R.drawable.send_plane_24, rxbVar, context, false);
        this.A0 = qnaVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xk3(nm3 nm3Var, Context context, rxb rxbVar) {
        super(R.drawable.send_plane_24, rxbVar, context, false);
        this.A0 = nm3Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xk3(PhotoViewer photoViewer, Context context, rxb rxbVar) {
        super(R.drawable.send_plane_24, rxbVar, context, false);
        this.A0 = photoViewer;
    }
}
