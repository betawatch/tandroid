// default package

import android.animation.ValueAnimator;
import android.app.Dialog;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.os.Build;
import android.os.Bundle;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import org.telegram.messenger.beta.R;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class wb5 extends Dialog {
    public final vn4 a;
    public final sb b;
    public Bitmap c;
    public Paint d;
    public BitmapShader e;
    public final Matrix f;
    public float h;
    public ValueAnimator n;
    public boolean r;

    public wb5(LaunchActivity launchActivity, sb sbVar) {
        super(launchActivity, R.style.TransparentDialog);
        this.f = new Matrix();
        this.b = sbVar;
        sbVar.setVisibility(4);
        gl.k2(new a65(this, sbVar, (byte) 6), 14.0f);
        vn4 vn4Var = new vn4(this, launchActivity, sbVar);
        this.a = vn4Var;
        vn4Var.setOnClickListener(new ri3(this, (byte) 27));
    }

    public final void a(float f, vb5 vb5Var) {
        ValueAnimator valueAnimator = this.n;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.n = null;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.h, f);
        this.n = ofFloat;
        ofFloat.addUpdateListener(new dh4((Object) this, (byte) 9));
        this.n.addListener(new nm4(this, f, vb5Var, (byte) 1));
        this.n.setDuration(420L);
        this.n.setInterpolator(q53.h);
        this.n.start();
    }

    public final /* synthetic */ void b() {
        super.dismiss();
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        if (this.r) {
            return;
        }
        this.r = true;
        a(0.0f, new vb5(this, (byte) 0));
        try {
            WindowManager.LayoutParams attributes = getWindow().getAttributes();
            attributes.flags |= 16;
            getWindow().setAttributes(attributes);
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(R.style.DialogNoAnimation);
        setContentView(this.a, new ViewGroup.LayoutParams(-1, -1));
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = nr7.D1;
        attributes.dimAmount = 0.0f;
        int i = attributes.flags & (-3);
        attributes.softInputMode = 48;
        attributes.flags = (-2013069056) | i;
        boolean z = r11.a;
        attributes.flags = i | (-2013060864);
        gl.g2();
        attributes.flags |= 1152;
        if (Build.VERSION.SDK_INT >= 28) {
            attributes.layoutInDisplayCutoutMode = 1;
        }
        window.setAttributes(attributes);
    }

    @Override // android.app.Dialog
    public final void show() {
        super.show();
        a(1.0f, null);
        gl.e3(new vb5(this, (byte) 1), 16L);
    }
}
