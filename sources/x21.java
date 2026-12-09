// default package

import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import java.util.WeakHashMap;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class x21 extends Dialog {
    public final w21 a;
    public final WindowManager.LayoutParams b;

    public x21(Context context, zz zzVar) {
        super(context);
        bm.T(getWindow());
        w21 w21Var = new w21(this, context);
        this.a = w21Var;
        setContentView(w21Var, new ViewGroup.LayoutParams(-1, -1));
        lh0 lh0Var = new lh0(this, (byte) 18);
        WeakHashMap weakHashMap = aqc.a;
        spc.i(w21Var, lh0Var);
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            w21Var.setSystemUiVisibility(1792);
        } else {
            w21Var.setSystemUiVisibility(1280);
        }
        w21Var.setTag(R.id.bulletin_delegate_tag, new ez(zzVar, (byte) 3));
        try {
            Window window = getWindow();
            window.setWindowAnimations(R.style.DialogNoAnimation);
            window.setBackgroundDrawable(null);
            WindowManager.LayoutParams attributes = window.getAttributes();
            this.b = attributes;
            attributes.width = -1;
            attributes.height = -1;
            attributes.gravity = 51;
            attributes.dimAmount = 0.0f;
            attributes.format = -3;
            attributes.flags = ((attributes.flags & (-3)) | (-1946091240)) & (-1025);
            if (i >= 28) {
                attributes.layoutInDisplayCutoutMode = 1;
            }
            window.setAttributes(attributes);
            bm.l3(this, bm.B(nwb.x0(null, nwb.a7, false)) > 0.721f);
        } catch (Exception unused) {
        }
    }

    public static w21 a(Context context) {
        return new x21(context, null).a;
    }

    @Override // android.app.Dialog
    public final void show() {
        if (bm.N1(getContext())) {
            super.show();
        }
    }
}
