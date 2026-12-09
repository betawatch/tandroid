// default package

import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public class vbd extends scf {
    public final WindowInsetsController a;
    public final Window b;

    public vbd(Window window, sm9 sm9Var) {
        this.a = window.getInsetsController();
        this.b = window;
    }

    @Override // scf
    public final void a() {
        this.a.hide(519);
    }

    @Override // scf
    public boolean b() {
        this.a.setSystemBarsAppearance(0, 0);
        return (this.a.getSystemBarsAppearance() & 16) != 0;
    }

    @Override // scf
    public boolean c() {
        this.a.setSystemBarsAppearance(0, 0);
        return (this.a.getSystemBarsAppearance() & 8) != 0;
    }

    @Override // scf
    public final void d() {
        i(16);
        this.a.setSystemBarsAppearance(0, 16);
    }

    @Override // scf
    public final void e(boolean z) {
        if (z) {
            h(TLObject.FLAG_13);
            this.a.setSystemBarsAppearance(8, 8);
        } else {
            i(TLObject.FLAG_13);
            this.a.setSystemBarsAppearance(0, 8);
        }
    }

    @Override // scf
    public void f() {
        this.b.getDecorView().setTag(356039078, 2);
        i(2048);
        h(TLObject.FLAG_12);
    }

    @Override // scf
    public final void g() {
        this.a.show(519);
    }

    public final void h(int i) {
        View decorView = this.b.getDecorView();
        decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | i);
    }

    public final void i(int i) {
        View decorView = this.b.getDecorView();
        decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() & (~i));
    }
}
