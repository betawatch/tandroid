// default package

import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import java.util.WeakHashMap;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class x21 extends Dialog {
    public final w21 a;
    public final WindowManager.LayoutParams b;

    public x21(Context context, yz yzVar) {
        super(context);
        am.T(getWindow());
        w21 w21Var = new w21(this, context);
        this.a = w21Var;
        setContentView(w21Var, new ViewGroup.LayoutParams(-1, -1));
        mh0 mh0Var = new mh0(this, (byte) 18);
        WeakHashMap weakHashMap = qpc.a;
        ipc.i(w21Var, mh0Var);
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            w21Var.setSystemUiVisibility(1792);
        } else {
            w21Var.setSystemUiVisibility(1280);
        }
        w21Var.setTag(R.id.bulletin_delegate_tag, new cz(yzVar, (byte) 3));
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
            am.l3(this, am.B(jwb.x0(null, jwb.a7, false)) > 0.721f);
        } catch (Exception unused) {
        }
    }

    public static w21 a(Context context) {
        return new x21(context, null).a;
    }

    @Override // android.app.Dialog
    public final void show() {
        if (am.N1(getContext())) {
            super.show();
        }
    }
}
