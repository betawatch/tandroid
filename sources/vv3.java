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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class vv3 extends ImageView {
    public int a;
    public FrameLayout b;
    public boolean c;
    public boolean d;
    public boolean e;
    public ql2 f;
    public asb h;
    public uv3 n;
    public aqb r;
    public sv3 s;
    public Uri w;
    public boolean x;
    public boolean y;

    public final void a() {
        asb asbVar = this.h;
        int i = Build.VERSION.SDK_INT;
        if ((i <= 28 || g31.b) && getContext().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            Activity X = cm.X(getContext());
            if (X != null) {
                X.requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, v18.x1);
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
                    pj4.g(e, true);
                }
                this.w = null;
            }
        }
        this.c = true;
        uv3 uv3Var = this.n;
        if (uv3Var != null) {
            uv3Var.a();
            this.n = null;
        }
        sv3 sv3Var = this.s;
        if (sv3Var != null) {
            sv3Var.a(true);
            this.s = null;
        }
        if (asbVar != null) {
            this.e = true;
            asbVar.a(new pv3(this, (byte) 0));
        }
        d();
        if (asbVar == null) {
            b();
        }
    }

    public final void b() {
        aqb aqbVar;
        if (!this.e || (aqbVar = this.r) == null) {
            return;
        }
        byte b = 0;
        this.e = false;
        byte b2 = 1;
        if (aqbVar.D()) {
            this.d = true;
            uv3 uv3Var = new uv3(getContext());
            this.n = uv3Var;
            uv3Var.setOnCancelListener(new pv3(this, (byte) 1));
            this.b.addView(this.n);
            File t0 = cm.t0(false);
            this.s = new sv3(this.a, this.r, t0, new qv3(this, t0, b), new rv3(this, (byte) 0), new pv3(this, (byte) 2));
        } else {
            this.d = false;
            File r0 = cm.r0("png", false);
            if (r0 == null) {
                this.n.b(R.raw.error, 3500, on6.N0("UnknownError"));
                this.c = false;
                d();
                return;
            }
            Utilities.i.b(new qv3(this, r0, b2));
        }
        d();
    }

    public final void c(String str) {
        uv3 uv3Var = this.n;
        if (uv3Var != null) {
            uv3Var.a();
            this.n = null;
        }
        uv3 uv3Var2 = new uv3(getContext());
        this.n = uv3Var2;
        uv3Var2.b(R.raw.error, 3500, str);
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
                cm.P3(this, this.f);
            } else {
                cm.O3(this, R.drawable.media_download);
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

    public void setEntry(aqb aqbVar) {
        this.w = null;
        this.r = aqbVar;
        sv3 sv3Var = this.s;
        if (sv3Var != null) {
            sv3Var.a(true);
            this.s = null;
        }
        uv3 uv3Var = this.n;
        if (uv3Var != null) {
            uv3Var.a();
            this.n = null;
        }
        if (aqbVar == null) {
            this.c = false;
            d();
        }
    }
}
