// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import org.telegram.messenger.beta.R;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class yk3 extends i02 {
    public final /* synthetic */ Object A0;
    public final /* synthetic */ byte z0 = 0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yk3(or9 or9Var, Context context, yxb yxbVar) {
        super(R.drawable.send_plane_24, yxbVar, context, true);
        this.A0 = or9Var;
    }

    @Override // i02
    public final boolean b() {
        switch (this.z0) {
            case 0:
            case 1:
                return false;
            case 2:
                return ((tp9) this.A0).j0();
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
                if (((tp9) obj).M0 || this.w > 0) {
                    break;
                }
                break;
            case 3:
                if (((or9) obj).a0 || this.w > 0) {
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
                int i = cyb.ig;
                Drawable[] drawableArr = PhotoViewer.f9;
                return ((PhotoViewer) obj).y0(i);
            case 4:
                return cyb.u0(cyb.M5, ((tna) obj).H0);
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
                accessibilityNodeInfo.setText(hi6.G(((om3) this.A0).K2.size(), "AccDescrShareInChats", new Object[0]));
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
    public yk3(tp9 tp9Var, Context context, int i, yxb yxbVar) {
        super(i, yxbVar, context, true);
        this.A0 = tp9Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yk3(tna tnaVar, Context context, yxb yxbVar) {
        super(R.drawable.send_plane_24, yxbVar, context, false);
        this.A0 = tnaVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yk3(om3 om3Var, Context context, yxb yxbVar) {
        super(R.drawable.send_plane_24, yxbVar, context, false);
        this.A0 = om3Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yk3(PhotoViewer photoViewer, Context context, yxb yxbVar) {
        super(R.drawable.send_plane_24, yxbVar, context, false);
        this.A0 = photoViewer;
    }
}
