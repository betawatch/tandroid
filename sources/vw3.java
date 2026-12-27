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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class vw3 extends ImageView {
    public int a;
    public FrameLayout b;
    public boolean c;
    public boolean d;
    public boolean e;
    public km2 f;
    public wsb h;
    public uw3 n;
    public vqb r;
    public sw3 s;
    public Uri w;
    public boolean x;
    public boolean y;

    public final void a() {
        wsb wsbVar = this.h;
        int i = Build.VERSION.SDK_INT;
        if ((i <= 28 || z31.b) && getContext().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            Activity X = an.X(getContext());
            if (X != null) {
                X.requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, q28.x1);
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
                    lk4.g(e, true);
                }
                this.w = null;
            }
        }
        this.c = true;
        uw3 uw3Var = this.n;
        if (uw3Var != null) {
            uw3Var.a();
            this.n = null;
        }
        sw3 sw3Var = this.s;
        if (sw3Var != null) {
            sw3Var.a(true);
            this.s = null;
        }
        if (wsbVar != null) {
            this.e = true;
            wsbVar.a(new pw3(this, (byte) 0));
        }
        d();
        if (wsbVar == null) {
            b();
        }
    }

    public final void b() {
        vqb vqbVar;
        if (!this.e || (vqbVar = this.r) == null) {
            return;
        }
        byte b = 0;
        this.e = false;
        byte b2 = 1;
        if (vqbVar.D()) {
            this.d = true;
            uw3 uw3Var = new uw3(getContext());
            this.n = uw3Var;
            uw3Var.setOnCancelListener(new pw3(this, (byte) 1));
            this.b.addView(this.n);
            File t0 = an.t0(false);
            this.s = new sw3(this.a, this.r, t0, new qw3(this, t0, b), new rw3(this, (byte) 0), new pw3(this, (byte) 2));
        } else {
            this.d = false;
            File r0 = an.r0("png", false);
            if (r0 == null) {
                this.n.b(R.raw.error, 3500, oo6.N0("UnknownError"));
                this.c = false;
                d();
                return;
            }
            Utilities.i.b(new qw3(this, r0, b2));
        }
        d();
    }

    public final void c(String str) {
        uw3 uw3Var = this.n;
        if (uw3Var != null) {
            uw3Var.a();
            this.n = null;
        }
        uw3 uw3Var2 = new uw3(getContext());
        this.n = uw3Var2;
        uw3Var2.b(R.raw.error, 3500, str);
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

    public void setEntry(vqb vqbVar) {
        this.w = null;
        this.r = vqbVar;
        sw3 sw3Var = this.s;
        if (sw3Var != null) {
            sw3Var.a(true);
            this.s = null;
        }
        uw3 uw3Var = this.n;
        if (uw3Var != null) {
            uw3Var.a();
            this.n = null;
        }
        if (vqbVar == null) {
            this.c = false;
            d();
        }
    }
}
