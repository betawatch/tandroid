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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class vt3 extends ImageView {
    public int a;
    public FrameLayout b;
    public boolean c;
    public boolean d;
    public boolean e;
    public yj2 f;
    public dkb h;
    public ut3 n;
    public fib r;
    public st3 s;
    public Uri w;
    public boolean x;
    public boolean y;

    public final void a() {
        dkb dkbVar = this.h;
        int i = Build.VERSION.SDK_INT;
        if ((i <= 28 || z21.b) && getContext().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            Activity X = nm.X(getContext());
            if (X != null) {
                X.requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, ex7.x1);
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
                    ug4.g(e, true);
                }
                this.w = null;
            }
        }
        this.c = true;
        ut3 ut3Var = this.n;
        if (ut3Var != null) {
            ut3Var.a();
            this.n = null;
        }
        st3 st3Var = this.s;
        if (st3Var != null) {
            st3Var.a(true);
            this.s = null;
        }
        if (dkbVar != null) {
            this.e = true;
            dkbVar.a(new pt3(this, (byte) 0));
        }
        d();
        if (dkbVar == null) {
            b();
        }
    }

    public final void b() {
        fib fibVar;
        if (!this.e || (fibVar = this.r) == null) {
            return;
        }
        byte b = 0;
        this.e = false;
        byte b2 = 1;
        if (fibVar.D()) {
            this.d = true;
            ut3 ut3Var = new ut3(getContext());
            this.n = ut3Var;
            ut3Var.setOnCancelListener(new pt3(this, (byte) 1));
            this.b.addView(this.n);
            File t0 = nm.t0(false);
            this.s = new st3(this.a, this.r, t0, new qt3(this, t0, b), new rt3(this, (byte) 0), new pt3(this, (byte) 2));
        } else {
            this.d = false;
            File r0 = nm.r0("png", false);
            if (r0 == null) {
                this.n.b(R.raw.error, 3500, fj6.N0("UnknownError"));
                this.c = false;
                d();
                return;
            }
            Utilities.i.b(new qt3(this, r0, b2));
        }
        d();
    }

    public final void c(String str) {
        ut3 ut3Var = this.n;
        if (ut3Var != null) {
            ut3Var.a();
            this.n = null;
        }
        ut3 ut3Var2 = new ut3(getContext());
        this.n = ut3Var2;
        ut3Var2.b(R.raw.error, 3500, str);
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
                nm.R3(this, this.f);
            } else {
                nm.Q3(this, R.drawable.media_download);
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

    public void setEntry(fib fibVar) {
        this.w = null;
        this.r = fibVar;
        st3 st3Var = this.s;
        if (st3Var != null) {
            st3Var.a(true);
            this.s = null;
        }
        ut3 ut3Var = this.n;
        if (ut3Var != null) {
            ut3Var.a();
            this.n = null;
        }
        if (fibVar == null) {
            this.c = false;
            d();
        }
    }
}
