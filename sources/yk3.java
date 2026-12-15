// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import org.telegram.messenger.beta.R;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class yk3 extends i02 {
    public final /* synthetic */ Object A0;
    public final /* synthetic */ byte z0 = 0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yk3(rr9 rr9Var, Context context, cyb cybVar) {
        super(R.drawable.send_plane_24, cybVar, context, true);
        this.A0 = rr9Var;
    }

    @Override // i02
    public final boolean b() {
        switch (this.z0) {
            case 0:
            case 1:
                return false;
            case 2:
                return ((wp9) this.A0).j0();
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
                if (((wp9) obj).M0 || this.w > 0) {
                    break;
                }
                break;
            case 3:
                if (((rr9) obj).a0 || this.w > 0) {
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
                int i = gyb.ig;
                Drawable[] drawableArr = PhotoViewer.f9;
                return ((PhotoViewer) obj).y0(i);
            case 4:
                return gyb.u0(gyb.M5, ((wna) obj).H0);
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
                accessibilityNodeInfo.setText(ki6.G(((om3) this.A0).K2.size(), "AccDescrShareInChats", new Object[0]));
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
    public yk3(wp9 wp9Var, Context context, int i, cyb cybVar) {
        super(i, cybVar, context, true);
        this.A0 = wp9Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yk3(wna wnaVar, Context context, cyb cybVar) {
        super(R.drawable.send_plane_24, cybVar, context, false);
        this.A0 = wnaVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yk3(om3 om3Var, Context context, cyb cybVar) {
        super(R.drawable.send_plane_24, cybVar, context, false);
        this.A0 = om3Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yk3(PhotoViewer photoViewer, Context context, cyb cybVar) {
        super(R.drawable.send_plane_24, cybVar, context, false);
        this.A0 = photoViewer;
    }
}
