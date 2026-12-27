// default package

import android.app.Activity;
import android.net.Uri;
import android.os.Build;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.io.File;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class ww3 extends ImageView {
    public int a;
    public FrameLayout b;
    public boolean c;
    public boolean d;
    public boolean e;
    public lm2 f;
    public vtb h;
    public vw3 n;
    public urb r;
    public tw3 s;
    public Uri w;
    public boolean x;
    public boolean y;

    public final void a() {
        vtb vtbVar = this.h;
        int i = Build.VERSION.SDK_INT;
        if ((i <= 28 || a41.b) && getContext().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            Activity X = an.X(getContext());
            if (X != null) {
                X.requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, e38.x1);
                return;
            }
            return;
        }
        if (this.c || this.r == null) {
            return;
        }
        if (this.w != null) {
            if (i >= 30) {
                getContext().getContentResolver().delete(this.w, null);
                this.w = null;
            } else if (i < 29) {
                try {
                    new File(this.w.toString()).delete();
                } catch (Exception e) {
                    mk4.g(e, true);
                }
                this.w = null;
            }
        }
        this.c = true;
        vw3 vw3Var = this.n;
        if (vw3Var != null) {
            vw3Var.a();
            this.n = null;
        }
        tw3 tw3Var = this.s;
        if (tw3Var != null) {
            tw3Var.a(true);
            this.s = null;
        }
        if (vtbVar != null) {
            this.e = true;
            vtbVar.a(new qw3(this, (byte) 0));
        }
        d();
        if (vtbVar == null) {
            b();
        }
    }

    public final void b() {
        urb urbVar;
        if (!this.e || (urbVar = this.r) == null) {
            return;
        }
        byte b = 0;
        this.e = false;
        byte b2 = 1;
        if (urbVar.D()) {
            this.d = true;
            vw3 vw3Var = new vw3(getContext());
            this.n = vw3Var;
            vw3Var.setOnCancelListener(new qw3(this, (byte) 1));
            this.b.addView(this.n);
            File t0 = an.t0(false);
            this.s = new tw3(this.a, this.r, t0, new rw3(this, t0, b), new sw3(this, (byte) 0), new qw3(this, (byte) 2));
        } else {
            this.d = false;
            File r0 = an.r0("png", false);
            if (r0 == null) {
                this.n.b(R.raw.error, 3500, qo6.N0("UnknownError"));
                this.c = false;
                d();
                return;
            }
            Utilities.i.b(new rw3(this, r0, b2));
        }
        d();
    }

    public final void c(String str) {
        vw3 vw3Var = this.n;
        if (vw3Var != null) {
            vw3Var.a();
            this.n = null;
        }
        vw3 vw3Var2 = new vw3(getContext());
        this.n = vw3Var2;
        vw3Var2.b(R.raw.error, 3500, str);
        this.b.addView(this.n);
    }

    public final void d() {
        boolean z = this.x;
        boolean z2 = this.c;
        boolean z3 = false;
        if (z != (z2 && !this.d)) {
            boolean z4 = z2 && !this.d;
            this.x = z4;
            if (z4) {
                an.R3(this, this.f);
            } else {
                an.Q3(this, R.drawable.media_download);
            }
        }
        if (this.y != (this.c && this.d)) {
            clearAnimation();
            ViewPropertyAnimator animate = animate();
            if (this.c && this.d) {
                z3 = true;
            }
            this.y = z3;
            animate.alpha(z3 ? 0.4f : 1.0f).start();
        }
    }

    public void setEntry(urb urbVar) {
        this.w = null;
        this.r = urbVar;
        tw3 tw3Var = this.s;
        if (tw3Var != null) {
            tw3Var.a(true);
            this.s = null;
        }
        vw3 vw3Var = this.n;
        if (vw3Var != null) {
            vw3Var.a();
            this.n = null;
        }
        if (urbVar == null) {
            this.c = false;
            d();
        }
    }
}
