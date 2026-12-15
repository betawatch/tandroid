// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import org.telegram.messenger.beta.R;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class yk3 extends i02 {
    public final /* synthetic */ Object A0;
    public final /* synthetic */ byte z0 = 0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yk3(pr9 pr9Var, Context context, ayb aybVar) {
        super(R.drawable.send_plane_24, aybVar, context, true);
        this.A0 = pr9Var;
    }

    @Override // i02
    public final boolean b() {
        switch (this.z0) {
            case 0:
            case 1:
                return false;
            case 2:
                return ((up9) this.A0).j0();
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
                if (((up9) obj).M0 || this.w > 0) {
                    break;
                }
                break;
            case 3:
                if (((pr9) obj).a0 || this.w > 0) {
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
                int i = eyb.ig;
                Drawable[] drawableArr = PhotoViewer.f9;
                return ((PhotoViewer) obj).y0(i);
            case 4:
                return eyb.u0(eyb.M5, ((una) obj).H0);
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
                accessibilityNodeInfo.setText(ii6.G(((om3) this.A0).K2.size(), "AccDescrShareInChats", new Object[0]));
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
    public yk3(up9 up9Var, Context context, int i, ayb aybVar) {
        super(i, aybVar, context, true);
        this.A0 = up9Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yk3(una unaVar, Context context, ayb aybVar) {
        super(R.drawable.send_plane_24, aybVar, context, false);
        this.A0 = unaVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yk3(om3 om3Var, Context context, ayb aybVar) {
        super(R.drawable.send_plane_24, aybVar, context, false);
        this.A0 = om3Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yk3(PhotoViewer photoViewer, Context context, ayb aybVar) {
        super(R.drawable.send_plane_24, aybVar, context, false);
        this.A0 = photoViewer;
    }
}
