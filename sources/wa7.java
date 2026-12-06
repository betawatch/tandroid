// default package

import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class wa7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kb7 b;
    public final /* synthetic */ EditText c;

    public /* synthetic */ wa7(kb7 kb7Var, EditText editText, byte b) {
        this.a = b;
        this.b = kb7Var;
        this.c = editText;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        EditText editText = this.c;
        kb7 kb7Var = this.b;
        switch (b) {
            case 0:
                byte b2 = 1;
                if (!kb7Var.t0) {
                    try {
                        Window window = kb7Var.getWindow();
                        WindowManager.LayoutParams attributes = window.getAttributes();
                        attributes.flags &= -131073;
                        window.setAttributes(attributes);
                        kb7Var.t0 = true;
                    } catch (Exception e) {
                        if4.g(e, true);
                    }
                }
                ul.f3(new wa7(kb7Var, editText, b2), 100L);
                break;
            default:
                ul.G3(editText);
                if (kb7Var.W != null) {
                    kb7Var.b(kb7Var.r0);
                    kb7Var.X.setScaleX(kb7Var.W.getScaleX());
                    kb7Var.X.setScaleY(kb7Var.W.getScaleY());
                    break;
                }
                break;
        }
    }
}
